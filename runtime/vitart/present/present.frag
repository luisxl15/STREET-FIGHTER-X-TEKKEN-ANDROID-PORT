#version 450
// A imagem de origem (o quadro do jogo na composição; a imagem já montada na apresentação) no viewport
layout(set = 0, binding = 0) uniform sampler2D img;
layout(location = 0) in vec2 uv;
layout(location = 0) out vec4 cor;
// textureLod no nível 0: com o quadro do jogo maior que a área na tela (resolução 2x num celular de 720p) a composição
// reduz a imagem com filtro linear, e o driver antigo da Adreno 619 (512.530) escolhia um nível que não existe pela
// derivada: tela preta em "Desativada" e "FSR" (que nem amplia quando a imagem já é maior), só "Pixel" aparecia.
void main() { cor = vec4(textureLod(img, uv, 0.0).rgb, 1.0); }
