// Menu de opções gráficas dentro do jogo (menu_opcoes.h).
#include "menu_opcoes.h"
#include "gxm_overlay.h"
#include "gxm_vk.h"
#include "vitart.h"
#include "pbr.h"
#ifdef _WIN32
#include <windows.h>
#endif

#include <atomic>
#include <cstdio>
#include <mutex>

namespace gvk::vkb {
int upscale_mode();
float upscale_sharpness();
void set_upscale(int modo, float nitidez);
} // namespace gvk::vkb

namespace vt {
extern std::atomic<bool> g_pincel_on;
extern std::atomic<int> g_limite_fps; // hle_sys.cpp: 30 = o jogo a 60, metade dos quadros vai à tela // hle_gxm.cpp: sombreado de pincel dos personagens
std::string aviso_painel(); // notice.cpp (Android)
void texpack_set_enabled(bool on); // hle_gxm.cpp: pack de texturas HD (o cache de texturas é refeito)
bool texpack_available();
} // namespace vt

namespace vt::menu {
namespace {
// bits do SceCtrlData
constexpr uint32_t kSelect = 0x1, kStart = 0x8, kCima = 0x10, kDireita = 0x20, kBaixo = 0x40, kEsquerda = 0x80,
                   kCirculo = 0x2000, kCruz = 0x4000;
enum Item { kResolucao, kAmpliacao, kNitidez, kProporcao, kDesfoque, kPincel, kTexHd, kLimite, kFps, kContorno, kFechar, kItens };

std::mutex g_m;
std::atomic<bool> g_aberto{false}, g_pedido{false};
int g_sel = 0;
uint32_t g_versao = 1;
bool g_fps = false;
bool g_texhd = true; // texturas HD do pack (texpack_vita3k/<jogo>), quando instalado
std::atomic<bool> g_contorno{false}; // contorno de tinta (cel shading) do jogo: games/<jogo> lê por contorno()
bool g_espera_soltar = false; // botões que abriram/fecharam ainda apertados: o jogo não os vê

// 0 "desativada": a imagem só é esticada pelo hardware (filtro linear), sem passe extra; o mais leve
const char *kModos[] = {"Desativada", "Pixel", "FSR"};

// grava só a opção que mudou (a resolução "automática" não vira número fixo sem o jogador pedir)
void salva(int item) {
    static const char *ids[] = {"desativada", "pixel", "fsr"};
    if (item == kResolucao) ini_set("resolucao", std::to_string(gvk::render_scale()));
    if (item == kAmpliacao) ini_set("ampliacao", ids[gvk::vkb::upscale_mode()]);
    if (item == kNitidez) ini_set("nitidez", std::to_string((int)(gvk::vkb::upscale_sharpness() * 100 + 0.5f)));
    if (item == kFps) ini_set("fps", g_fps ? "1" : "0");
    if (item == kContorno) ini_set("contorno", g_contorno ? "1" : "0");
    if (item == kDesfoque) ini_set("desfoque", pbr::desfoque() ? "1" : "0");
    if (item == kPincel) ini_set("pincel", g_pincel_on ? "1" : "0");
    if (item == kLimite) ini_set("fps_limite", g_limite_fps == 30 ? "30" : "60");
    if (item == kTexHd) ini_set("texturas_hd", g_texhd ? "1" : "0");
}

void ajusta(int item, int dir) {
    switch (item) {
    case kResolucao: {
        const int s = (int)gvk::render_scale() + dir;
        if (s >= 1 && s <= 4) gvk::set_render_scale((uint32_t)s);
        break;
    }
    case kAmpliacao: gvk::vkb::set_upscale((gvk::vkb::upscale_mode() + 3 + dir) % 3, gvk::vkb::upscale_sharpness()); break;
    case kNitidez: {
        float n = gvk::vkb::upscale_sharpness() + 0.1f * dir;
        n = n < 0 ? 0 : n > 1 ? 1 : n;
        gvk::vkb::set_upscale(gvk::vkb::upscale_mode(), n);
        break;
    }
    case kProporcao: gvk::set_proporcao(gvk::proporcao() + dir); return; // set_proporcao já grava no ini
    case kDesfoque: pbr::set_desfoque(!pbr::desfoque()); break;
    case kPincel: g_pincel_on = !g_pincel_on; break;
    case kLimite: g_limite_fps = g_limite_fps == 30 ? 60 : 30; break;
    case kTexHd: g_texhd = !g_texhd, texpack_set_enabled(g_texhd); break;
    case kFps: g_fps = !g_fps, gvk::ovl::set_fps_counter(g_fps); break;
    case kContorno: g_contorno = !g_contorno, pbr::set_contorno(g_contorno); break;
    default: return;
    }
    salva(item);
}

bool tecla_f1() {
#ifdef _WIN32
    return (GetAsyncKeyState(VK_F1) & 0x8000) != 0 && gvk::has_focus();
#else
    return false;
#endif
}
} // namespace

bool aberto() { return g_aberto; }
bool contorno() { return g_contorno; }
void abrir() { g_pedido = true; }
std::atomic<int> g_dispensa{0}; // leituras do controle até a cruz que fecha a janela de versão do jogo
void abrir_do_jogo() { g_dispensa = 45, g_pedido = true; }

// O toque chega na thread da interface do Android: aqui ele só fica anotado e quem aplica é filtra(), na thread do
// jogo, como os botões. Aplicar aqui travava (ANR): ajusta() segurando g_m esperava o renderizador, e o renderizador,
// com a trava dele, esperava g_m para desenhar o painel.
std::atomic<int> g_toque{-1}; // item * 4 + (acao + 1), -1 = nada
void toque(int item, int acao) {
    if (item >= 0 && item < kItens && acao >= -1 && acao <= 1) g_toque = item * 4 + (acao + 1);
}

void aplica_salvas() {
    g_fps = ini_flag("fps", false);
    g_contorno = ini_flag("contorno", true); // contorno de tinta do pós, ligado por padrão (o passe do próprio jogo saía com listras)
    pbr::set_contorno(g_contorno);
    pbr::set_desfoque(ini_flag("desfoque", true)); // o fundo desfocado da versão de PS3: ligado por padrão
    g_pincel_on = ini_flag("pincel", true);        // os traços de tinta nos músculos da versão de PS3
    g_texhd = ini_flag("texturas_hd", true), texpack_set_enabled(g_texhd);
    if (const char *e = getenv("VITART_FPS_LIMITE")) g_limite_fps = std::atoi(e) == 30 ? 30 : 60;
    else g_limite_fps = ini_str("fps_limite", "60") == "30" ? 30 : 60;
    gvk::ovl::set_fps_counter(g_fps);
}

// Com g_m preso só se decide; a opção pedida (p_item/p_dir) é aplicada por filtra() já sem g_m: ajusta chama o
// renderizador (resolução, ampliação, proporção...) e o renderizador, com a trava dele, espera g_m para desenhar o
// painel (painel()). Aplicar com g_m preso travava o jogo (main parada no sceCtrlPeek, a fila do display no
// sceDisplaySetFrameBuf).
static uint32_t filtra_trancado(uint32_t b, int &p_item, int &p_dir) {
    static uint32_t antes = 0;
    static bool f1_antes = false;
    const bool f1 = tecla_f1();
    const uint32_t novo = b & ~antes; // apertados agora
    antes = b;
    const bool f1_novo = f1 && !f1_antes;
    f1_antes = f1;
    const bool combo = (b & (kSelect | kStart)) == (kSelect | kStart) && (novo & (kSelect | kStart));
    if (!g_aberto) {
        if (g_pedido.exchange(false) || f1_novo || combo) {
            g_aberto = true, g_sel = 0, g_versao++;
            g_espera_soltar = b != 0;
            return 0;
        }
        if (g_espera_soltar) {
            if (b) return 0;
            g_espera_soltar = false;
        }
        return b;
    }
    g_pedido = false;
    if (const int t = g_toque.exchange(-1); t >= 0) { // toque no painel (anotado por toque())
        const int item = t / 4, acao = t % 4 - 1;
        if (item == kFechar) {
            if (acao == 0 || g_sel == kFechar) g_aberto = false, g_espera_soltar = b != 0;
        } else if (acao != 0) p_item = item, p_dir = acao;
        else if (g_sel == item) p_item = item, p_dir = 1;
        g_sel = item, g_versao++;
        if (!g_aberto) return 0;
    }
    // aberto pelo menu do jogo: a janela de versão por trás recebe uma cruz (4 leituras) e fecha
    uint32_t pro_jogo = 0;
    if (const int d = g_dispensa.load(); d > 0) {
        g_dispensa = d - 1;
        if (d <= 4) pro_jogo = kCruz;
    }
    if (g_espera_soltar) { // o que abriu ainda está apertado: espera soltar antes de navegar
        if (b & (kSelect | kStart | kCruz)) return pro_jogo;
        g_espera_soltar = false;
    }
    bool fechar = f1_novo || combo || (novo & kCirculo) || (novo & kStart);
    if (novo & kCima) g_sel = (g_sel + kItens - 1) % kItens, g_versao++;
    if (novo & kBaixo) g_sel = (g_sel + 1) % kItens, g_versao++;
    if (novo & (kEsquerda | kDireita)) p_item = g_sel, p_dir = (novo & kDireita) ? 1 : -1;
    if (novo & kCruz) {
        if (g_sel == kFechar) fechar = true;
        else p_item = g_sel, p_dir = 1;
    }
    if (fechar) {
        g_aberto = false, g_versao++;
        g_espera_soltar = b != 0;
    }
    return pro_jogo;
}

uint32_t filtra(uint32_t b) {
    int item = -1, dir = 0;
    uint32_t r;
    {
        std::lock_guard<std::mutex> lk(g_m);
        r = filtra_trancado(b, item, dir);
    }
    if (item >= 0) {
        ajusta(item, dir); // sem g_m (ver filtra_trancado)
        std::lock_guard<std::mutex> lk(g_m);
        g_versao++;
    }
    return r;
}

Painel painel() {
    std::lock_guard<std::mutex> lk(g_m);
    Painel p;
    p.titulo = "GRÁFICOS";
    const uint32_t s = gvk::render_scale();
    char b[64];
    std::snprintf(b, sizeof b, "%ux  (%u x %u)", s, 960 * s, 544 * s);
    p.nomes = {"Resolução interna", "Ampliação para a tela", "Nitidez do FSR", "Proporção da tela", "Desfoque de fundo", "Sombreado de pincel", "Texturas HD", "Limite de FPS", "Contador de FPS", "Contorno (cel shading)", "Fechar"};
    p.valores = {b, kModos[gvk::vkb::upscale_mode()], std::to_string((int)(gvk::vkb::upscale_sharpness() * 100 + 0.5f)) + "%",
                 gvk::proporcao_nome(gvk::proporcao()), pbr::desfoque() ? "Ligado" : "Desligado", g_pincel_on ? "Ligado" : "Desligado", !texpack_available() ? "Sem pack" : g_texhd ? "Ligadas" : "Desligadas", g_limite_fps == 30 ? "30" : "60", g_fps ? "Ligado" : "Desligado", g_contorno ? "Ligado" : "Desligado", ""};
    p.dicas = {"Quantas vezes a resolução do Vita o jogo é desenhado. Mais alto = mais nítido e mais pesado.",
               "Desativada: sem processamento, a mais leve (celulares fracos). Pixel: sem filtro. FSR: bordas nítidas, mais pesada.",
               "Força do realce do FSR (só vale com a ampliação FSR e a tela maior que a resolução interna).",
               "Original (a do Vita); nativas (tela do aparelho, 18:9 a 21:9): a luta desenhada mais larga; 4:3, Esticada ou Preencher.",
               "Profundidade de campo como na versão de PS3: o cenário ao fundo desfocado, os lutadores nítidos.",
               "Traços de tinta nos vincos dos músculos e das roupas, como na versão de PS3.",
               "Texturas em alta resolução do pack (pasta texpack_vita3k do jogo, nos dados). Sem o pack, ficam as do Vita.",
               "30: o jogo desenha 30 quadros e roda a lógica duas vezes em cada um, na velocidade normal (aparelhos que não seguram 60).",
               "Mostra os quadros por segundo no canto da tela.",
               "Contorno de tinta em volta dos lutadores, como no cel shading da versão de PS3.",
               "Volta ao menu (também com círculo ou START)."};
    p.sel = g_sel;
    p.versao = g_versao;
#ifdef __ANDROID__
    p.aviso = vt::aviso_painel(); // notice.cpp: aviso anti-reupload (ou de adulteração se a assinatura não bater)
#endif
    return p;
}

} // namespace vt::menu
