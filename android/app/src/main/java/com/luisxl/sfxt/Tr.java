package com.luisxl.sfxt;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

// Os textos da interface no idioma do Android. A chave é o texto em
// português; en/es/fr/de/it têm tradução e qualquer outro idioma cai no inglês.
final class Tr {
    private static final Map<String, String[]> T = new HashMap<>();
    private static final int IDX = indice(Locale.getDefault().getLanguage());

    private static int indice(String l) {
        switch (l) {
            case "pt": return -1;
            case "es": return 1;
            case "fr": return 2;
            case "de": return 3;
            case "it": return 4;
            default: return 0;
        }
    }

    // o idioma do Android no código do Vita (SceSystemParamLang), para o padrão do jogo e dos troféus
    static int codigoVita() {
        switch (Locale.getDefault().getLanguage()) {
            case "pt": return 17;
            case "es": return 3;
            case "fr": return 2;
            case "de": return 4;
            case "it": return 5;
            case "ru": return 8;
            case "ja": return 0;
            default: return 1;
        }
    }

    static String t(String pt) {
        if (IDX < 0 || pt == null) return pt;
        String[] v = T.get(pt);
        return v == null ? pt : v[IDX];
    }

    private static void p(String pt, String en, String es, String fr, String de, String it) {
        T.put(pt, new String[]{en, es, fr, de, it});
    }

    static {
        p("Jogar", "Play", "Jugar", "Jouer", "Spielen", "Gioca");
        p("Permitir acesso", "Allow access", "Permitir acceso", "Autoriser l'accès", "Zugriff erlauben", "Consenti l'accesso");
        p("Controles na tela", "On-screen controls", "Controles en pantalla", "Commandes tactiles", "Bildschirmsteuerung", "Comandi su schermo");
        p("Apoie o projeto", "Support the project", "Apoya el proyecto", "Soutenez le projet", "Projekt unterstützen", "Sostieni il progetto");
        p("Troféus", "Trophies", "Trofeos", "Trophées", "Trophäen", "Trofei");
        p("Idioma: ", "Language: ", "Idioma: ", "Langue : ", "Sprache: ", "Lingua: ");
        p("Driver de vídeo", "Graphics driver", "Controlador de vídeo", "Pilote graphique", "Grafiktreiber", "Driver video");
        p("O jogo lê a pasta do PC no armazenamento do celular: permita o acesso aos arquivos", "The game reads the PC folder from the phone storage: allow access to files", "El juego lee la carpeta del PC en el almacenamiento del móvil: permite el acceso a los archivos", "Le jeu lit le dossier du PC dans le stockage du téléphone : autorisez l'accès aux fichiers", "Das Spiel liest den PC-Ordner aus dem Telefonspeicher: Dateizugriff erlauben", "Il gioco legge la cartella del PC nella memoria del telefono: consenti l'accesso ai file");
        p("Falta ", "Missing ", "Falta ", "Manquant : ", "Es fehlt ", "Manca ");
        p("a pasta ", "the folder ", "la carpeta ", "le dossier ", "der Ordner ", "la cartella ");
        p("Voltar", "Back", "Volver", "Retour", "Zurück", "Indietro");
        p("Selecionar", "Select", "Seleccionar", "Choisir", "Auswählen", "Seleziona");
        p("Abrir", "Open", "Abrir", "Ouvrir", "Öffnen", "Apri");
        p("Em uso", "In use", "En uso", "Utilisé", "Aktiv", "In uso");
        p("Drivers novos da pasta drivers instalados", "New drivers from the drivers folder installed", "Instalados los controladores nuevos de la carpeta drivers", "Nouveaux pilotes du dossier drivers installés", "Neue Treiber aus dem Ordner drivers installiert", "Installati i nuovi driver della cartella drivers");
        p("Sem seletor de arquivos: copie o .zip para a pasta drivers do jogo", "No file picker: copy the .zip into the game's drivers folder", "Sin selector de archivos: copia el .zip a la carpeta drivers del juego", "Pas de sélecteur de fichiers : copiez le .zip dans le dossier drivers du jeu", "Keine Dateiauswahl: Kopiere die .zip in den Ordner drivers des Spiels", "Nessun selettore di file: copia lo .zip nella cartella drivers del gioco");
        p("Instalado e em uso no próximo jogo: ", "Installed, used from the next game: ", "Instalado y en uso en el próximo juego: ", "Installé, utilisé à la prochaine partie : ", "Installiert, aktiv ab dem nächsten Spiel: ", "Installato, in uso dalla prossima partita: ");
        p("Não instalou: ", "Not installed: ", "No se instaló: ", "Non installé : ", "Nicht installiert: ", "Non installato: ");
        p("Não foi possível abrir o link", "Could not open the link", "No se pudo abrir el enlace", "Impossible d'ouvrir le lien", "Link konnte nicht geöffnet werden", "Impossibile aprire il link");
        p("Port feito e mantido exclusivamente por Luis Santos \"DESANTA\"", "Port made and maintained exclusively by Luis Santos \"DESANTA\"", "Port hecho y mantenido exclusivamente por Luis Santos \"DESANTA\"", "Portage réalisé et maintenu exclusivement par Luis Santos \"DESANTA\"", "Portierung erstellt und gepflegt ausschließlich von Luis Santos \"DESANTA\"", "Port realizzato e mantenuto esclusivamente da Luis Santos \"DESANTA\"");
        p("Se você baixou em qualquer outro lugar fora do repositório oficial do GitHub, CUIDADO: pode conter vírus!", "If you downloaded this anywhere other than the official GitHub repository, BEWARE: it may contain viruses!", "Si lo descargaste en cualquier otro lugar fuera del repositorio oficial de GitHub, ¡CUIDADO: puede contener virus!", "Si vous l'avez téléchargé ailleurs que sur le dépôt officiel GitHub, ATTENTION : il peut contenir des virus !", "Wenn du es irgendwo anders als im offiziellen GitHub-Repository heruntergeladen hast, VORSICHT: Es kann Viren enthalten!", "Se l'hai scaricato da qualsiasi posto diverso dal repository ufficiale di GitHub, ATTENZIONE: può contenere virus!");
        p("Não confie em APKVISION e em canais do YouTube que disponibilizam links com propagandas em sites duvidosos.", "Do not trust APKVISION or YouTube channels that share links full of ads on shady sites.", "No confíes en APKVISION ni en canales de YouTube que comparten enlaces con publicidad en sitios dudosos.", "Ne faites pas confiance à APKVISION ni aux chaînes YouTube qui partagent des liens pleins de pubs vers des sites douteux.", "Vertraue weder APKVISION noch YouTube-Kanälen, die Links mit Werbung auf zweifelhaften Seiten verbreiten.", "Non fidarti di APKVISION né dei canali YouTube che condividono link pieni di pubblicità su siti dubbi.");
        p("Toque para continuar", "Tap to continue", "Toca para continuar", "Touchez pour continuer", "Tippen zum Fortfahren", "Tocca per continuare");
        p("O port é gratuito e feito por uma pessoa só. Se ele te divertiu, ajude a mantê-lo vivo.", "The port is free and made by a single person. If you had fun, help keep it alive.", "El port es gratuito y lo hace una sola persona. Si te divirtió, ayuda a mantenerlo vivo.", "Le portage est gratuit et fait par une seule personne. S'il vous a plu, aidez-le à rester en vie.", "Die Portierung ist kostenlos und von einer einzigen Person gemacht. Wenn sie dir Spaß gemacht hat, hilf, sie am Leben zu halten.", "Il port è gratuito e fatto da una sola persona. Se ti ha divertito, aiuta a tenerlo vivo.");
        p("Pix na hora; a sua mensagem aparece na live", "Instant Pix (Brazil); your message shows up on the live stream", "Pix al instante (Brasil); tu mensaje aparece en el directo", "Pix instantané (Brésil) ; votre message s'affiche pendant le live", "Sofort per Pix (Brasilien); deine Nachricht erscheint im Livestream", "Pix immediato (Brasile); il tuo messaggio appare in live");
        p("Cartão ou saldo do PayPal, de qualquer país", "Card or PayPal balance, from any country", "Tarjeta o saldo de PayPal, desde cualquier país", "Carte ou solde PayPal, depuis n'importe quel pays", "Karte oder PayPal-Guthaben, aus jedem Land", "Carta o saldo PayPal, da qualsiasi paese");
        p("Ou leia o QR code com outro aparelho", "Or scan the QR code with another device", "O escanea el código QR con otro dispositivo", "Ou scannez le QR code avec un autre appareil", "Oder scanne den QR-Code mit einem anderen Gerät", "Oppure inquadra il QR code con un altro dispositivo");
        p("Troféus de ", "Trophies of ", "Trofeos de ", "Trophées de ", "Trophäen von ", "Trofei di ");
        p(" zerados neste celular (o antigo ficou em unlocked.txt.bak)", " reset on this phone (the old file is unlocked.txt.bak)", " reiniciados en este móvil (el anterior quedó en unlocked.txt.bak)", " réinitialisés sur ce téléphone (l'ancien est dans unlocked.txt.bak)", " auf diesem Telefon zurückgesetzt (die alte Datei ist unlocked.txt.bak)", " azzerati su questo telefono (il vecchio è in unlocked.txt.bak)");
        p("Não deu para zerar", "Could not reset", "No se pudo reiniciar", "Réinitialisation impossible", "Zurücksetzen fehlgeschlagen", "Impossibile azzerare");
        p(" de ", " of ", " de ", " sur ", " von ", " di ");
        p("Toque de novo para zerar", "Tap again to reset", "Toca de nuevo para reiniciar", "Touchez à nouveau pour réinitialiser", "Erneut tippen zum Zurücksetzen", "Tocca di nuovo per azzerare");
        p("Zerar troféus", "Reset trophies", "Reiniciar trofeos", "Réinitialiser les trophées", "Trophäen zurücksetzen", "Azzera trofei");
        p("Ganho", "Earned", "Obtenido", "Obtenu", "Erhalten", "Ottenuto");
        p("Bronze", "Bronze", "Bronce", "Bronze", "Bronze", "Bronzo");
        p("Prata", "Silver", "Plata", "Argent", "Silber", "Argento");
        p("Ouro", "Gold", "Oro", "Or", "Gold", "Oro");
        p("Platina", "Platinum", "Platino", "Platine", "Platin", "Platino");
        p("Troféu oculto", "Hidden trophy", "Trofeo oculto", "Trophée caché", "Verborgene Trophäe", "Trofeo nascosto");
        p("Continue jogando para descobrir", "Keep playing to find out", "Sigue jugando para descubrirlo", "Continuez à jouer pour le découvrir", "Spiele weiter, um es herauszufinden", "Continua a giocare per scoprirlo");
        p("Idioma", "Language", "Idioma", "Langue", "Sprache", "Lingua");
        p("O jogo usa o idioma se tiver os textos dele; os troféus também", "The game uses the language if it has its texts; trophies too", "El juego usa el idioma si tiene sus textos; los trofeos también", "Le jeu utilise la langue s'il en a les textes ; les trophées aussi", "Das Spiel nutzt die Sprache, wenn es die Texte hat; Trophäen auch", "Il gioco usa la lingua se ne ha i testi; anche i trofei");
        p("Jogo e troféus", "Game and trophies", "Juego y trofeos", "Jeu et trophées", "Spiel und Trophäen", "Gioco e trofei");
        p("Jogo (os troféus ficam em inglês)", "Game (trophies stay in English)", "Juego (los trofeos quedan en inglés)", "Jeu (les trophées restent en anglais)", "Spiel (Trophäen bleiben auf Englisch)", "Gioco (i trofei restano in inglese)");
        p("Tela", "Screen", "Pantalla", "Écran", "Bildschirm", "Schermo");
        p("Este celular é ", "This phone is ", "Este móvil es ", "Ce téléphone est en ", "Dieses Telefon ist ", "Questo telefono è ");
        p(" (vale na próxima abertura do jogo)", " (applies the next time the game starts)", " (se aplica la próxima vez que abras el juego)", " (appliqué au prochain lancement du jeu)", " (gilt beim nächsten Spielstart)", " (vale al prossimo avvio del gioco)");
        p("Automático", "Automatic", "Automático", "Automatique", "Automatisch", "Automatico");
        p("Escolhe o driver certo para a ", "Picks the right driver for the ", "Elige el controlador adecuado para la ", "Choisit le bon pilote pour la ", "Wählt den passenden Treiber für die ", "Sceglie il driver giusto per la ");
        p("Driver do aparelho", "Device driver", "Controlador del dispositivo", "Pilote de l'appareil", "Gerätetreiber", "Driver del dispositivo");
        p("O driver Vulkan que veio no celular", "The Vulkan driver that came with the phone", "El controlador Vulkan que vino con el móvil", "Le pilote Vulkan fourni avec le téléphone", "Der Vulkan-Treiber, der mit dem Telefon kam", "Il driver Vulkan fornito con il telefono");
        p("Recomendado  ·  ", "Recommended  ·  ", "Recomendado  ·  ", "Recommandé  ·  ", "Empfohlen  ·  ", "Consigliato  ·  ");
        p("  ·  instalado", "  ·  installed", "  ·  instalado", "  ·  installé", "  ·  installiert", "  ·  installato");
        p("  ·  baixa ao escolher", "  ·  downloads when chosen", "  ·  se descarga al elegirlo", "  ·  téléchargé au choix", "  ·  wird bei Auswahl geladen", "  ·  si scarica quando lo scegli");
        p("Turnip que vem no app, funciona sem internet", "Turnip bundled with the app, works offline", "Turnip incluido en la app, funciona sin internet", "Turnip inclus dans l'appli, fonctionne hors ligne", "Turnip in der App enthalten, funktioniert offline", "Turnip incluso nell'app, funziona offline");
        p("Importado", "Imported", "Importado", "Importé", "Importiert", "Importato");
        p("Importar pacote .zip", "Import .zip package", "Importar paquete .zip", "Importer un paquet .zip", ".zip-Paket importieren", "Importa pacchetto .zip");
        p("Pacote .zip de driver (AdrenoTools); ou copie o .zip para a pasta drivers do jogo", "Driver .zip package (AdrenoTools); or copy the .zip into the game's drivers folder", "Paquete .zip de controlador (AdrenoTools); o copia el .zip a la carpeta drivers del juego", "Paquet .zip de pilote (AdrenoTools) ; ou copiez le .zip dans le dossier drivers du jeu", "Treiber-.zip-Paket (AdrenoTools); oder kopiere die .zip in den Ordner drivers des Spiels", "Pacchetto .zip del driver (AdrenoTools); oppure copia lo .zip nella cartella drivers del gioco");
        p("Procurar atualizações", "Check for updates", "Buscar actualizaciones", "Rechercher des mises à jour", "Nach Updates suchen", "Cerca aggiornamenti");
        p("A lista de drivers ainda não foi baixada", "The driver list has not been downloaded yet", "La lista de controladores aún no se ha descargado", "La liste des pilotes n'a pas encore été téléchargée", "Die Treiberliste wurde noch nicht geladen", "L'elenco dei driver non è ancora stato scaricato");
        p("Última consulta: ", "Last check: ", "Última consulta: ", "Dernière vérification : ", "Letzte Prüfung: ", "Ultimo controllo: ");
        p("Remover o driver em uso", "Remove the driver in use", "Quitar el controlador en uso", "Supprimer le pilote utilisé", "Aktiven Treiber entfernen", "Rimuovi il driver in uso");
        p("Apaga ", "Deletes ", "Borra ", "Supprime ", "Löscht ", "Elimina ");
        p(" e volta ao automático", " and goes back to automatic", " y vuelve al automático", " et revient à l'automatique", " und kehrt zu Automatisch zurück", " e torna all'automatico");
        p("Procurando os drivers mais novos…", "Looking for the newest drivers…", "Buscando los controladores más nuevos…", "Recherche des pilotes les plus récents…", "Suche nach den neuesten Treibern…", "Ricerca dei driver più recenti…");
        p("Não deu para consultar: ", "Could not check: ", "No se pudo consultar: ", "Vérification impossible : ", "Prüfung fehlgeschlagen: ", "Impossibile controllare: ");
        p("Em uso no próximo jogo: ", "Used from the next game: ", "En uso en el próximo juego: ", "Utilisé à la prochaine partie : ", "Aktiv ab dem nächsten Spiel: ", "In uso dalla prossima partita: ");
        p("Verificando os drivers…", "Checking the drivers…", "Comprobando los controladores…", "Vérification des pilotes…", "Treiber werden geprüft…", "Verifica dei driver…");
        p(" (embutido)", " (bundled)", " (incluido)", " (intégré)", " (integriert)", " (incluso)");
        p("o pacote não tem meta.json", "the package has no meta.json", "el paquete no tiene meta.json", "le paquet n'a pas de meta.json", "das Paket hat keine meta.json", "il pacchetto non ha meta.json");
        p("meta.json ilegível (", "unreadable meta.json (", "meta.json ilegible (", "meta.json illisible (", "meta.json unlesbar (", "meta.json illeggibile (");
        p("é um driver de Linux (para o Proton), não do Android", "it is a Linux driver (for Proton), not an Android one", "es un controlador de Linux (para Proton), no de Android", "c'est un pilote Linux (pour Proton), pas Android", "das ist ein Linux-Treiber (für Proton), kein Android-Treiber", "è un driver Linux (per Proton), non Android");
        p("é um driver de Wayland, não do Android", "it is a Wayland driver, not an Android one", "es un controlador de Wayland, no de Android", "c'est un pilote Wayland, pas Android", "das ist ein Wayland-Treiber, kein Android-Treiber", "è un driver Wayland, non Android");
        p("o meta.json não diz o libraryName", "meta.json does not give the libraryName", "el meta.json no indica el libraryName", "le meta.json n'indique pas le libraryName", "die meta.json nennt keinen libraryName", "il meta.json non indica il libraryName");
        p("o pacote não tem ", "the package does not have ", "el paquete no tiene ", "le paquet n'a pas ", "das Paket enthält nicht ", "il pacchetto non ha ");
        p(" não é uma biblioteca ARM64", " is not an ARM64 library", " no es una biblioteca ARM64", " n'est pas une bibliothèque ARM64", " ist keine ARM64-Bibliothek", " non è una libreria ARM64");
        p(" é de Linux (glibc), não do Android", " is for Linux (glibc), not Android", " es de Linux (glibc), no de Android", " est pour Linux (glibc), pas Android", " ist für Linux (glibc), nicht Android", " è per Linux (glibc), non Android");
        p("PowerVR: a tela usa o driver do aparelho", "PowerVR: the screen uses the device driver", "PowerVR: la pantalla usa el controlador del dispositivo", "PowerVR : l'écran utilise le pilote de l'appareil", "PowerVR: Der Bildschirm nutzt den Gerätetreiber", "PowerVR: lo schermo usa il driver del dispositivo");
        p(": a tela usa o driver do aparelho (o PanVK do lado Android trava o gralloc do Mali)", ": the screen uses the device driver (PanVK's Android side locks up Mali's gralloc)", ": la pantalla usa el controlador del dispositivo (la parte Android de PanVK bloquea el gralloc del Mali)", " : l'écran utilise le pilote de l'appareil (la partie Android de PanVK bloque le gralloc du Mali)", ": Der Bildschirm nutzt den Gerätetreiber (die Android-Seite von PanVK blockiert Malis gralloc)", ": lo schermo usa il driver del dispositivo (la parte Android di PanVK blocca il gralloc del Mali)");
        p(" não abriu o jogo em ", " did not start the game in ", " no abrió el juego en ", " n'a pas lancé le jeu en ", " hat das Spiel nicht gestartet in ", " non ha avviato il gioco in ");
        p(" tentativas: voltou o driver anterior", " attempts: the previous driver is back", " intentos: volvió el controlador anterior", " tentatives : retour au pilote précédent", " Versuchen: vorheriger Treiber wiederhergestellt", " tentativi: è tornato il driver precedente");
        p("Nenhum driver a definir para ", "No driver to set for ", "Ningún controlador que definir para ", "Aucun pilote à définir pour ", "Kein Treiber festzulegen für ", "Nessun driver da impostare per ");
        p(": a tela usa o driver do aparelho", ": the screen uses the device driver", ": la pantalla usa el controlador del dispositivo", " : l'écran utilise le pilote de l'appareil", ": Der Bildschirm nutzt den Gerätetreiber", ": lo schermo usa il driver del dispositivo");
        p("Em dia (a consulta falhou: ", "Up to date (the check failed: ", "Al día (la consulta falló: ", "À jour (la vérification a échoué : ", "Aktuell (Prüfung fehlgeschlagen: ", "Aggiornato (il controllo non è riuscito: ");
        p("Em dia: ", "Up to date: ", "Al día: ", "À jour : ", "Aktuell: ", "Aggiornato: ");
        p("O RADV do Xclipse não está publicado agora: a tela usa o driver do aparelho", "The Xclipse RADV is not published right now: the screen uses the device driver", "El RADV de Xclipse no está publicado ahora: la pantalla usa el controlador del dispositivo", "Le RADV pour Xclipse n'est pas publié pour l'instant : l'écran utilise le pilote de l'appareil", "Das Xclipse-RADV ist gerade nicht veröffentlicht: Der Bildschirm nutzt den Gerätetreiber", "Il RADV per Xclipse ora non è pubblicato: lo schermo usa il driver del dispositivo");
        p("Não deu para consultar (", "Could not check (", "No se pudo consultar (", "Vérification impossible (", "Prüfung fehlgeschlagen (", "Impossibile controllare (");
        p("O driver recomendado ainda não foi publicado", "The recommended driver has not been published yet", "El controlador recomendado aún no se ha publicado", "Le pilote recommandé n'est pas encore publié", "Der empfohlene Treiber ist noch nicht veröffentlicht", "Il driver consigliato non è ancora stato pubblicato");
        p("; usando ", "; using ", "; usando ", " ; utilisation de ", "; verwendet wird ", "; in uso ");
        p("Pulando ", "Skipping ", "Saltando ", "Ignoré : ", "Übersprungen: ", "Salto ");
        p(", que falhou antes; usando ", ", which failed before; using ", ", que falló antes; usando ", ", qui a échoué avant ; utilisation de ", ", das vorher fehlschlug; verwendet wird ", ", che ha fallito prima; in uso ");
        p("Baixando ", "Downloading ", "Descargando ", "Téléchargement de ", "Lade ", "Download di ");
        p("Atualizado para ", "Updated to ", "Actualizado a ", "Mis à jour vers ", "Aktualisiert auf ", "Aggiornato a ");
        p("Usando ", "Using ", "Usando ", "Utilisation de ", "Verwendet: ", "In uso ");
        p(" (em teste até o jogo abrir)", " (on trial until the game starts)", " (a prueba hasta que el juego abra)", " (à l'essai jusqu'au lancement du jeu)", " (im Test, bis das Spiel startet)", " (in prova finché il gioco non si avvia)");
        p("não criou ", "could not create ", "no se pudo crear ", "impossible de créer ", "konnte nicht erstellen: ", "impossibile creare ");
        p("Não é um driver AdrenoTools: ", "Not an AdrenoTools driver: ", "No es un controlador AdrenoTools: ", "Ce n'est pas un pilote AdrenoTools : ", "Kein AdrenoTools-Treiber: ", "Non è un driver AdrenoTools: ");
        p("não moveu para ", "could not move to ", "no se pudo mover a ", "impossible de déplacer vers ", "konnte nicht verschieben nach ", "impossibile spostare in ");
        p("o manifest.json do pacote não tem a metade android", "the package manifest.json has no android half", "el manifest.json del paquete no tiene la parte android", "le manifest.json du paquet n'a pas la partie android", "die manifest.json des Pakets hat keinen Android-Teil", "il manifest.json del pacchetto non ha la parte android");
        p("pacote grande demais", "package too large", "paquete demasiado grande", "paquet trop volumineux", "Paket zu groß", "pacchetto troppo grande");
        p("Não baixou: ", "Download failed: ", "No se descargó: ", "Échec du téléchargement : ", "Download fehlgeschlagen: ", "Download non riuscito: ");
        p("nenhuma fonte respondeu", "no source answered", "ninguna fuente respondió", "aucune source n'a répondu", "keine Quelle hat geantwortet", "nessuna fonte ha risposto");
        p(" (teste)", " (test)", " (prueba)", " (test)", " (Test)", " (test)");
        p("8 Gen 2 no One UI", "8 Gen 2 on One UI", "8 Gen 2 en One UI", "8 Gen 2 sous One UI", "8 Gen 2 unter One UI", "8 Gen 2 su One UI");
        p("todas as Adreno", "all Adreno", "todas las Adreno", "toutes les Adreno", "alle Adreno", "tutte le Adreno");
        p("Android + Linux · todas as Adreno", "Android + Linux · all Adreno", "Android + Linux · todas las Adreno", "Android + Linux · toutes les Adreno", "Android + Linux · alle Adreno", "Android + Linux · tutte le Adreno");
        p("Turnip · todas as Adreno", "Turnip · all Adreno", "Turnip · todas las Adreno", "Turnip · toutes les Adreno", "Turnip · alle Adreno", "Turnip · tutte le Adreno");
        p("Banners-Turnip · Adreno 710/720/722 (teste)", "Banners-Turnip · Adreno 710/720/722 (test)", "Banners-Turnip · Adreno 710/720/722 (prueba)", "Banners-Turnip · Adreno 710/720/722 (test)", "Banners-Turnip · Adreno 710/720/722 (Test)", "Banners-Turnip · Adreno 710/720/722 (test)");
        p("Banners-Turnip · 8 Gen 2 no One UI", "Banners-Turnip · 8 Gen 2 on One UI", "Banners-Turnip · 8 Gen 2 en One UI", "Banners-Turnip · 8 Gen 2 sous One UI", "Banners-Turnip · 8 Gen 2 unter One UI", "Banners-Turnip · 8 Gen 2 su One UI");
        p("GPU que não é Adreno", "Non-Adreno GPU", "GPU que no es Adreno", "GPU non Adreno", "GPU, die keine Adreno ist", "GPU non Adreno");
        p("esta GPU", "this GPU", "esta GPU", "ce GPU", "diese GPU", "questa GPU");
        p(" (pelo chip ", " (from the chip ", " (por el chip ", " (d'après la puce ", " (laut Chip ", " (dal chip ");
        p(" no APK", " in the APK", " en el APK", " dans l'APK", " im APK", " nell'APK");
        p("Cristal", "Crystal", "Cristal", "Cristal", "Kristall", "Cristallo");
        p("Minimalista", "Minimal", "Minimalista", "Minimaliste", "Minimalistisch", "Minimalista");
        p("Escolher pasta", "Choose folder", "Elegir carpeta", "Choisir le dossier", "Ordner wählen", "Scegli cartella");
        p("Pasta do jogo: ", "Game folder: ", "Carpeta del juego: ", "Dossier du jeu : ", "Spielordner: ", "Cartella del gioco: ");
        p("Essa pasta não tem: ", "That folder is missing: ", "A esa carpeta le falta: ", "Il manque dans ce dossier : ", "Diesem Ordner fehlt: ", "In questa cartella manca: ");
        p("Não deu para usar essa pasta", "Could not use that folder", "No se pudo usar esa carpeta", "Impossible d'utiliser ce dossier", "Dieser Ordner kann nicht verwendet werden", "Impossibile usare quella cartella");
        p("Sem seletor de pastas neste celular", "No folder picker on this phone", "Este móvil no tiene selector de carpetas", "Pas de sélecteur de dossiers sur ce téléphone", "Keine Ordnerauswahl auf diesem Telefon", "Nessun selettore di cartelle su questo telefono");
        p("Texturas HD", "HD textures", "Texturas HD", "Textures HD", "HD-Texturen", "Texture HD");
        p(" texturas em data/texpack_vita3k/sfxt  ·  liga e desliga no menu do jogo", " textures in data/texpack_vita3k/sfxt  ·  toggle them in the game menu", " texturas en data/texpack_vita3k/sfxt  ·  se activan en el menú del juego", " textures dans data/texpack_vita3k/sfxt  ·  activables dans le menu du jeu", " Texturen in data/texpack_vita3k/sfxt  ·  im Spielmenü ein- und ausschalten", " texture in data/texpack_vita3k/sfxt  ·  si attivano nel menu del gioco");
        p("4:3", "4:3", "4:3", "4:3", "4:3", "4:3");
        p("A imagem do jogo sem distorção, com faixas pretas nas laterais", "The game image undistorted, with black bars on the sides", "La imagen del juego sin distorsión, con franjas negras a los lados", "L'image du jeu sans déformation, avec des bandes noires sur les côtés", "Das Spielbild unverzerrt, mit schwarzen Balken an den Seiten", "L'immagine del gioco senza distorsione, con bande nere ai lati");
        p("Arraste os controles  ·  toque no ≡ para terminar", "Drag the controls  ·  tap ≡ to finish", "Arrastra los controles  ·  toca ≡ para terminar", "Faites glisser les commandes  ·  touchez ≡ pour terminer", "Steuerung ziehen  ·  ≡ antippen zum Beenden", "Trascina i controlli  ·  tocca ≡ per finire");
        p("Capcom  ·  2012  ·  PS Vita", "Capcom  ·  2012  ·  PS Vita", "Capcom  ·  2012  ·  PS Vita", "Capcom  ·  2012  ·  PS Vita", "Capcom  ·  2012  ·  PS Vita", "Capcom  ·  2012  ·  PS Vita");
        p("Cruz", "Cross", "Cruceta", "Croix", "Steuerkreuz", "Croce");
        p("Direcional   ", "D-pad   ", "Dirección   ", "Direction   ", "Richtung   ", "Direzione   ");
        p("Flutuante", "Floating", "Flotante", "Flottant", "Schwebend", "Fluttuante");
        p("Instaladas", "Installed", "Instaladas", "Installées", "Installiert", "Installate");
        p("Mais estreita, como numa TV antiga", "Narrower, like an old TV", "Más estrecha, como en una TV antigua", "Plus étroite, comme une vieille TV", "Schmaler, wie ein alter Fernseher", "Più stretta, come una vecchia TV");
        p("Nenhum troféu encontrado em game/PCSE00005/sce_sys/trophy", "No trophies found in game/PCSE00005/sce_sys/trophy", "No se encontraron trofeos en game/PCSE00005/sce_sys/trophy", "Aucun trophée trouvé dans game/PCSE00005/sce_sys/trophy", "Keine Trophäen in game/PCSE00005/sce_sys/trophy gefunden", "Nessun trofeo trovato in game/PCSE00005/sce_sys/trophy");
        p("Neon", "Neon", "Neón", "Néon", "Neon", "Neon");
        p("Não instaladas: copie o pack do Vita3K para data/texpack_vita3k/sfxt", "Not installed: copy the Vita3K pack to data/texpack_vita3k/sfxt", "No instaladas: copia el pack de Vita3K a data/texpack_vita3k/sfxt", "Non installées : copiez le pack Vita3K dans data/texpack_vita3k/sfxt", "Nicht installiert: kopiere das Vita3K-Pack nach data/texpack_vita3k/sfxt", "Non installate: copia il pack di Vita3K in data/texpack_vita3k/sfxt");
        p("OK", "OK", "OK", "OK", "OK", "OK");
        p("Ocupa a tela inteira sem distorcer, cortando as bordas", "Fills the whole screen without distortion, cropping the edges", "Ocupa toda la pantalla sin distorsionar, recortando los bordes", "Remplit tout l'écran sans déformer, en coupant les bords", "Füllt den ganzen Bildschirm unverzerrt, die Ränder werden abgeschnitten", "Riempie lo schermo senza distorcere, tagliando i bordi");
        p("Ocupa a tela inteira; a imagem fica mais larga", "Fills the whole screen; the image gets wider", "Ocupa toda la pantalla; la imagen se ensancha", "Remplit tout l'écran ; l'image s'élargit", "Füllt den ganzen Bildschirm; das Bild wird breiter", "Riempie tutto lo schermo; l'immagine si allarga");
        p("Opções gráficas", "Graphics options", "Opciones gráficas", "Options graphiques", "Grafikoptionen", "Opzioni grafiche");
        p("Original (Vita)", "Original (Vita)", "Original (Vita)", "Originale (Vita)", "Original (Vita)", "Originale (Vita)");
        p("Preencher (corta em cima e embaixo)", "Fill (crops top and bottom)", "Rellenar (recorta arriba y abajo)", "Remplir (coupe en haut et en bas)", "Füllen (oben und unten beschnitten)", "Riempi (taglia sopra e sotto)");
        p("Proporção: ", "Aspect ratio: ", "Proporción: ", "Format : ", "Seitenverhältnis: ", "Proporzioni: ");
        p("Prévia dos controles: o ≡ no alto abre as opções", "Controls preview: the ≡ at the top opens the options", "Vista previa de los controles: el ≡ de arriba abre las opciones", "Aperçu des commandes : le ≡ en haut ouvre les options", "Steuerungsvorschau: das ≡ oben öffnet die Optionen", "Anteprima dei controlli: il ≡ in alto apre le opzioni");
        p("Tela cheia (esticada)", "Full screen (stretched)", "Pantalla completa (estirada)", "Plein écran (étiré)", "Vollbild (gestreckt)", "Schermo intero (allungato)");
        p("VOLTAR", "BACK", "VOLVER", "RETOUR", "ZURÜCK", "INDIETRO");
        p("Tela do aparelho (nativa)", "Device screen (native)", "Pantalla del aparato (nativa)", "Écran de l'appareil (natif)", "Gerätebildschirm (nativ)", "Schermo del dispositivo (nativo)");
        p("Na luta o jogo desenha na largura desta tela, com mais cenário dos lados", "In fights the game renders at this screen's width, showing more of the stage", "En la pelea el juego dibuja al ancho de esta pantalla, con más escenario a los lados", "En combat le jeu s'affiche à la largeur de cet écran, avec plus de décor sur les côtés", "Im Kampf rendert das Spiel in der Breite dieses Bildschirms, mit mehr Kulisse an den Seiten", "Nei combattimenti il gioco disegna alla larghezza di questo schermo, con più scenario ai lati");
        p("18:9 (nativa)", "18:9 (native)", "18:9 (nativa)", "18:9 (natif)", "18:9 (nativ)", "18:9 (nativo)");
        p("19,5:9 (nativa)", "19.5:9 (native)", "19,5:9 (nativa)", "19,5:9 (natif)", "19,5:9 (nativ)", "19,5:9 (nativo)");
        p("20:9 (nativa)", "20:9 (native)", "20:9 (nativa)", "20:9 (natif)", "20:9 (nativ)", "20:9 (nativo)");
        p("21:9 (nativa)", "21:9 (native)", "21:9 (nativa)", "21:9 (natif)", "21:9 (nativ)", "21:9 (nativo)");
        p("Na luta o jogo desenha mais largo, com mais cenário dos lados", "In fights the game renders wider, showing more of the stage", "En la pelea el juego dibuja más ancho, con más escenario a los lados", "En combat le jeu s'affiche plus large, avec plus de décor sur les côtés", "Im Kampf rendert das Spiel breiter, mit mehr Kulisse an den Seiten", "Nei combattimenti il gioco disegna più largo, con più scenario ai lati");
        p("  ·  vale na próxima abertura do jogo", "  ·  applies the next time the game starts", "  ·  se aplica la próxima vez que abras el juego", "  ·  appliqué au prochain lancement du jeu", "  ·  gilt beim nächsten Spielstart", "  ·  vale al prossimo avvio del gioco");
        p("Copie a pasta \"", "Copy the \"", "Copia la carpeta \"", "Copiez le dossier \"", "Kopiere den Ordner \"", "Copia la cartella \"");
        p("Importar driver", "Import driver", "Importar driver", "Importer un pilote", "Treiber importieren", "Importa driver");
        p("Tela: proporção e texturas HD", "Screen: aspect ratio and HD textures", "Pantalla: proporción y texturas HD", "Écran : format et textures HD", "Bildschirm: Seitenverhältnis und HD-Texturen", "Schermo: proporzioni e texture HD");
        p("Todos já ganhos (vieram do PC): zere para ganhá-los de novo e ver o aviso no jogo", "All already earned (they came from the PC): reset them to earn them again and see the in-game banner", "Todos ya obtenidos (vinieron del PC): reinícialos para ganarlos otra vez y ver el aviso en el juego", "Tous déjà obtenus (venus du PC) : réinitialisez-les pour les regagner et voir l'annonce en jeu", "Alle schon erhalten (vom PC übernommen): Setze sie zurück, um sie erneut zu verdienen und die Meldung im Spiel zu sehen", "Tutti già ottenuti (arrivati dal PC): azzerali per riottenerli e vedere l'avviso nel gioco");
        p("\" do PC para o celular  ·  falta: ", "\" folder from the PC to the phone  ·  missing: ", "\" del PC al móvil  ·  falta: ", "\" du PC vers le téléphone  ·  manquant : ", "\" vom PC auf das Telefon  ·  fehlt: ", "\" dal PC al telefono  ·  manca: ");
        p("Troféu desbloqueado", "Trophy unlocked", "Trofeo desbloqueado", "Trophée débloqué", "Trophäe freigeschaltet", "Trofeo sbloccato");
        p(": a tela usa o driver do aparelho (o Turnip deixa a tela preta nesta GPU)", ": the screen uses the device driver (Turnip gives a black screen on this GPU)", ": la pantalla usa el driver del dispositivo (Turnip deja la pantalla negra en esta GPU)", " : l'écran utilise le pilote de l'appareil (Turnip donne un écran noir sur ce GPU)", ": der Bildschirm nutzt den Gerätetreiber (Turnip zeigt auf dieser GPU ein schwarzes Bild)", ": lo schermo usa il driver del dispositivo (Turnip dà schermo nero su questa GPU)");
        p("Voltar ao lançador", "Back to launcher", "Volver al lanzador", "Retour au lanceur", "Zurück zum Launcher", "Torna al launcher");
        p("Desfazer", "Undo", "Deshacer", "Annuler", "Rückgängig", "Annulla");
        p("Continuar", "Resume", "Continuar", "Reprendre", "Fortsetzen", "Riprendi");
        p("Opacidade   ", "Opacity   ", "Opacidad   ", "Opacité   ", "Deckkraft   ", "Opacità   ");
        p("Tamanho   ", "Size   ", "Tamaño   ", "Taille   ", "Größe   ", "Dimensione   ");
        p("Vibração   ", "Vibration   ", "Vibración   ", "Vibration   ", "Vibration   ", "Vibrazione   ");
        p("Visual   ", "Style   ", "Estilo   ", "Style   ", "Stil   ", "Stile   ");
        p("ligada", "on", "activada", "activée", "an", "attiva");
        p("desligada", "off", "desactivada", "désactivée", "aus", "disattiva");
        p("Mostrar controles", "Show controls", "Mostrar controles", "Afficher les commandes", "Steuerung anzeigen", "Mostra comandi");
        p("Esconder controles", "Hide controls", "Ocultar controles", "Masquer les commandes", "Steuerung ausblenden", "Nascondi comandi");
        p("Mudar posições", "Move controls", "Cambiar posiciones", "Déplacer les commandes", "Positionen ändern", "Sposta comandi");
        p("Posições originais", "Default positions", "Posiciones originales", "Positions d'origine", "Standardpositionen", "Posizioni originali");
        p("Sair do jogo", "Quit game", "Salir del juego", "Quitter le jeu", "Spiel beenden", "Esci dal gioco");
        // atualização pelas releases
        p("Versão ", "Version ", "Versión ", "Version ", "Version ", "Versione ");
        p("  ·  buscar atualizações", "  ·  check for updates", "  ·  buscar actualizaciones", "  ·  rechercher des mises à jour", "  ·  nach Updates suchen", "  ·  cerca aggiornamenti");
        p("Já estou buscando atualizações", "Already checking for updates", "Ya estoy buscando actualizaciones", "Recherche de mises à jour déjà en cours", "Suche bereits nach Updates", "Sto già cercando aggiornamenti");
        p(": buscando atualizações...", ": checking for updates...", ": buscando actualizaciones...", " : recherche de mises à jour...", ": suche nach Updates...", ": cerco aggiornamenti...");
        p("não deu para verificar", "could not check", "no se pudo verificar", "vérification impossible", "Prüfung nicht möglich", "impossibile verificare");
        p(": não deu para verificar (", ": could not check (", ": no se pudo verificar (", " : vérification impossible (", ": Prüfung nicht möglich (", ": impossibile verificare (");
        p("atualizado", "up to date", "actualizado", "à jour", "aktuell", "aggiornato");
        p(": já é a mais nova", ": already the latest", ": ya es la más nueva", " : déjà la plus récente", ": bereits die neueste", ": è già la più recente");
        p("versão nova ", "new version ", "versión nueva ", "nouvelle version ", "neue Version ", "nuova versione ");
        p("Versão nova ", "New version ", "Versión nueva ", "Nouvelle version ", "Neue Version ", "Nuova versione ");
        p(": permita instalar apps deste app e toque de novo em Atualizações", ": allow this app to install apps and tap Updates again", ": permite instalar apps desde esta app y toca de nuevo en Actualizaciones", " : autorisez cette appli à installer des applis et touchez à nouveau Mises à jour", ": erlaube dieser App, Apps zu installieren, und tippe erneut auf Updates", ": consenti a questa app di installare app e tocca di nuovo Aggiornamenti");
        p("Baixando a atualização ", "Downloading update ", "Descargando la actualización ", "Téléchargement de la mise à jour ", "Lade Update ", "Scarico l'aggiornamento ");
        p("A atualização não instalou: ", "The update did not install: ", "La actualización no se instaló: ", "La mise à jour ne s'est pas installée : ", "Das Update wurde nicht installiert: ", "L'aggiornamento non si è installato: ");
        p("a atualização falhou", "the update failed", "la actualización falló", "la mise à jour a échoué", "das Update ist fehlgeschlagen", "l'aggiornamento non è riuscito");
        p("A atualização falhou: ", "The update failed: ", "La actualización falló: ", "La mise à jour a échoué : ", "Das Update ist fehlgeschlagen: ", "L'aggiornamento non è riuscito: ");
        p("nenhuma versão publicada para baixar", "no published version to download", "no hay versión publicada para descargar", "aucune version publiée à télécharger", "keine veröffentlichte Version zum Herunterladen", "nessuna versione pubblicata da scaricare");
        p("sem conexão com o GitHub", "no connection to GitHub", "sin conexión con GitHub", "pas de connexion à GitHub", "keine Verbindung zu GitHub", "nessuna connessione a GitHub");
        p("download incompleto", "incomplete download", "descarga incompleta", "téléchargement incomplet", "unvollständiger Download", "download incompleto");
        // mods
        p("Desligar todos", "Turn all off", "Desactivar todos", "Tout désactiver", "Alle ausschalten", "Disattiva tutti");
        p("Nenhum mod ligado: o jogo abre como o original", "No mod on: the game starts as the original", "Ningún mod activo: el juego abre como el original", "Aucun mod activé : le jeu démarre comme l'original", "Kein Mod aktiv: das Spiel startet wie das Original", "Nessun mod attivo: il gioco si avvia come l'originale");
        p("Desliga os ", "Turns off the ", "Desactiva los ", "Désactive les ", "Schaltet die ", "Disattiva i ");
        p(" mods ligados (os arquivos ficam; dá para ligar de novo um por um)", " mods that are on (the files stay; you can turn them on again one by one)", " mods activos (los archivos se quedan; puedes activarlos de nuevo uno por uno)", " mods activés (les fichiers restent ; vous pouvez les réactiver un par un)", " aktiven Mods aus (die Dateien bleiben; du kannst sie einzeln wieder einschalten)", " mod attivi (i file restano; puoi riattivarli uno per uno)");
        p("Nenhum mod estava ligado", "No mod was on", "Ningún mod estaba activo", "Aucun mod n'était activé", "Kein Mod war aktiv", "Nessun mod era attivo");
        p(" mods desligados (vale na próxima abertura do jogo)", " mods turned off (applies the next time the game starts)", " mods desactivados (se aplica la próxima vez que abras el juego)", " mods désactivés (appliqué au prochain lancement du jeu)", " Mods ausgeschaltet (gilt beim nächsten Spielstart)", " mod disattivati (vale al prossimo avvio del gioco)");
        // pacotes extras das releases
        p("Espere o download terminar", "Wait for the download to finish", "Espera a que termine la descarga", "Attendez la fin du téléchargement", "Warte, bis der Download fertig ist", "Attendi la fine del download");
        p("Ache a pasta do jogo antes", "Find the game folder first", "Encuentra primero la carpeta del juego", "Trouvez d'abord le dossier du jeu", "Finde zuerst den Spielordner", "Trova prima la cartella del gioco");
        p("Procurando ", "Looking for ", "Buscando ", "Recherche de ", "Suche ", "Cerco ");
        p("falta espaço: precisa de ", "not enough space: needs ", "falta espacio: necesita ", "espace insuffisant : il faut ", "zu wenig Speicher: benötigt ", "spazio insufficiente: servono ");
        p(", livres ", ", free ", ", libres ", ", libres ", ", frei ", ", liberi ");
        p(" instalado: ", " installed: ", " instalado: ", " installé : ", " installiert: ", " installato: ");
        p(" arquivos novos (", " new files (", " archivos nuevos (", " nouveaux fichiers (", " neue Dateien (", " file nuovi (");
        p(" não instalou: ", " did not install: ", " no se instaló: ", " ne s'est pas installé : ", " wurde nicht installiert: ", " non si è installato: ");
        p(" (toque de novo para continuar de onde parou)", " (tap again to resume where it stopped)", " (toca de nuevo para seguir donde se quedó)", " (touchez à nouveau pour reprendre où il s'est arrêté)", " (tippe erneut, um dort weiterzumachen, wo es aufgehört hat)", " (tocca di nuovo per riprendere da dove si è fermato)");
        p("Texturas HD já instaladas; liga e desliga no menu do jogo", "HD textures already installed; toggle them in the game menu", "Texturas HD ya instaladas; se activan en el menú del juego", "Textures HD déjà installées ; activables dans le menu du jeu", "HD-Texturen bereits installiert; im Spielmenü ein- und ausschalten", "Texture HD già installate; si attivano nel menu del gioco");
        p("Texturas HD: quase 6 GB pela internet (use Wi-Fi). Toque de novo para baixar e instalar", "HD textures: almost 6 GB over the internet (use Wi-Fi). Tap again to download and install", "Texturas HD: casi 6 GB por internet (usa Wi-Fi). Toca de nuevo para descargar e instalar", "Textures HD : presque 6 Go par internet (utilisez le Wi-Fi). Touchez à nouveau pour télécharger et installer", "HD-Texturen: fast 6 GB über das Internet (WLAN nutzen). Erneut tippen zum Herunterladen und Installieren", "Texture HD: quasi 6 GB via internet (usa il Wi-Fi). Tocca di nuovo per scaricare e installare");
        p("O pack de mods já está instalado; ligue e desligue cada um aqui", "The mod pack is already installed; turn each one on and off here", "El pack de mods ya está instalado; activa y desactiva cada uno aquí", "Le pack de mods est déjà installé ; activez et désactivez chacun ici", "Das Mod-Paket ist bereits installiert; schalte hier jeden einzeln ein und aus", "Il pack di mod è già installato; attiva e disattiva ciascuno qui");
        p("Pack de mods", "Mod pack", "Pack de mods", "Pack de mods", "Mod-Paket", "Pack di mod");
        p("  ·  toque para conferir pelas releases", "  ·  tap to check against the releases", "  ·  toca para comprobar con las releases", "  ·  touchez pour vérifier avec les releases", "  ·  tippe zum Abgleich mit den Releases", "  ·  tocca per verificare con le release");
        p("Não instaladas: toque para baixar e instalar (quase 6 GB, use Wi-Fi)", "Not installed: tap to download and install (almost 6 GB, use Wi-Fi)", "No instaladas: toca para descargar e instalar (casi 6 GB, usa Wi-Fi)", "Non installées : touchez pour télécharger et installer (presque 6 Go, utilisez le Wi-Fi)", "Nicht installiert: tippe zum Herunterladen und Installieren (fast 6 GB, WLAN nutzen)", "Non installate: tocca per scaricare e installare (quasi 6 GB, usa il Wi-Fi)");
        p("Baixar o pack de mods", "Download the mod pack", "Descargar el pack de mods", "Télécharger le pack de mods", "Mod-Paket herunterladen", "Scarica il pack di mod");
        p("Já instalado (pasta mods/SFxT-Mods-Pack)", "Already installed (folder mods/SFxT-Mods-Pack)", "Ya instalado (carpeta mods/SFxT-Mods-Pack)", "Déjà installé (dossier mods/SFxT-Mods-Pack)", "Bereits installiert (Ordner mods/SFxT-Mods-Pack)", "Già installato (cartella mods/SFxT-Mods-Pack)");
        p("Roupas prontas das releases do projeto: baixa e instala aqui", "Ready-made costumes from the project releases: downloads and installs here", "Trajes listos de las releases del proyecto: se descargan e instalan aquí", "Costumes prêts des releases du projet : téléchargés et installés ici", "Fertige Kostüme aus den Projekt-Releases: werden hier geladen und installiert", "Costumi pronti dalle release del progetto: si scaricano e installano qui");
        p("Instalado", "Installed", "Instalado", "Installé", "Installiert", "Installato");
        p("o pacote ainda não está nas releases", "the package is not in the releases yet", "el paquete aún no está en las releases", "le paquet n'est pas encore dans les releases", "das Paket ist noch nicht in den Releases", "il pacchetto non è ancora nelle release");
        p("não deu para criar ", "could not create ", "no se pudo crear ", "impossible de créer ", "konnte nicht erstellen: ", "impossibile creare ");
        p("arquivo incompleto: ", "incomplete file: ", "archivo incompleto: ", "fichier incomplet : ", "unvollständige Datei: ", "file incompleto: ");
        p("não deu para gravar ", "could not write ", "no se pudo guardar ", "impossible d'écrire ", "konnte nicht schreiben: ", "impossibile scrivere ");
        p("zip com caminho fora da pasta", "zip with a path outside the folder", "zip con una ruta fuera de la carpeta", "zip avec un chemin hors du dossier", "Zip mit Pfad außerhalb des Ordners", "zip con un percorso fuori dalla cartella");
    }

    private Tr() {}
}
