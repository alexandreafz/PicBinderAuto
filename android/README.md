# PicBinder Auto — app Android / Android app

🇧🇷 [Português](#português) · 🇺🇸 [English](#english)

---

## Português

App Android que toca sozinho em **“Adicionar página”** no scanner de documentos do Google
(ML Kit Document Scanner, usado pelo PicBinder e por outros apps), para digitalizar várias
páginas seguidas sem tocar na tela. A interface segue o idioma do celular (português ou inglês).

### Como usar
1. Instale o APK da [última versão](https://github.com/alexandreafz/PicBinderAuto/releases/latest) e abra o **PicBinder Auto**.
2. Toque em **“1. Ligar o serviço de acessibilidade”** e ligue *PicBinder Auto* em
   Acessibilidade → Apps instalados (o Android pede confirmação).
3. Escolha quantas páginas, os segundos de espera entre elas (tempo para trocar a folha) e se
   quer tocar em **“Avançar”** no fim; toque em **“2. Iniciar”**.
4. Abra o scanner (no PicBinder, um botão no modo *Scanner*), deixe o celular parado num
   suporte com a **Captura automática** ligada e vá trocando as folhas.

Ele para sozinho no número de páginas, quando o scanner não deixa adicionar mais, ou ao
tocar em **“Parar”**. A engrenagem ⚙ abre os Ajustes: sobre, licença, GitHub, apoio e versão.

### Privacidade
O serviço de acessibilidade só recebe eventos do Google Play services (o scanner), só age
com a automação ligada e não coleta, guarda nem envia nada. O app não pede acesso à internet.

### Compilar
Crie o `local.properties` com `sdk.dir=/caminho/do/Android/Sdk` (ou abra a pasta no Android
Studio) e rode:
```
./gradlew assembleRelease
adb install -r app/build/outputs/apk/release/app-release.apk
```
Requer o Android SDK (compileSdk 36) e o JDK 17. Funciona no Android 8.0 ou mais novo.

---

## English

Android app that automatically taps **“Add page”** in Google’s document scanner (ML Kit
Document Scanner, used by PicBinder and other apps), to scan many pages in a row without
touching the screen. The interface follows the phone’s language (English or Portuguese).

### How to use
1. Install the APK from the [latest release](https://github.com/alexandreafz/PicBinderAuto/releases/latest) and open **PicBinder Auto**.
2. Tap **“1. Turn on the accessibility service”** and enable *PicBinder Auto* under
   Accessibility → Installed apps (Android asks you to confirm).
3. Choose the number of pages, the seconds to wait between them (time to change the sheet)
   and whether to tap **“Next”** at the end; tap **“2. Start”**.
4. Open the scanner (in PicBinder, a button in *Scanner* mode), keep the phone still on a
   stand with **Auto capture** on, and keep changing the sheets.

It stops by itself at the page count, when the scanner won’t add more pages, or when you tap
**“Stop”**. The ⚙ gear opens Settings: about, license, GitHub, support and version.

### Privacy
The accessibility service only receives events from Google Play services (the scanner), only
acts while automation is on, and collects, stores or sends nothing. The app has no internet
permission.

### Build
Create `local.properties` with `sdk.dir=/path/to/Android/Sdk` (or open the folder in Android
Studio) and run:
```
./gradlew assembleRelease
adb install -r app/build/outputs/apk/release/app-release.apk
```
Requires the Android SDK (compileSdk 36) and JDK 17. Runs on Android 8.0 or newer.

---

### ☕ Apoie o projeto / Support the project

<a href="https://buymeacoffee.com/alexandreafz"><img src="https://cdn.buymeacoffee.com/buttons/v2/default-yellow.png" alt="Buy me a coffee" height="60" width="217"></a>

**Autor / Author:** Alexandre Ferreira — [github.com/alexandreafz](https://github.com/alexandreafz) ·
<picbinder.app@gmail.com>

**Licença / License:** [MIT](LICENSE). Não é afiliado ao Google. / Not affiliated with Google.
