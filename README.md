# PicBinder Auto

🇺🇸 [English](#english) · 🇧🇷 [Português](#português)

---

## English

### What it is

**PicBinder Auto** scans **many pages in a row, hands-free**.

[PicBinder][playstore] (and other apps) uses Google’s document scanner (ML Kit Document
Scanner). After each photo you have to tap **“Add page”** to keep going. PicBinder Auto taps
it for you whenever the review screen appears, up to the page count you chose. You just change
the sheets.

> 📲 **Get PicBinder on Google Play:** [PicBinder][playstore]

### Two ways to use it

| Folder | What it is | For whom |
|---|---|---|
| [`android/`](android/) | Android app **PicBinder Auto** (accessibility service) | Everything on the phone |
| [`script/`](script/) | Python script **picbinder_auto.py**, over `adb` | Control from a computer |

### 📥 Download the app (no building needed)

> [!WARNING]
> **The app uses Android’s accessibility service.** This permission is powerful: it lets an app
> see what’s on screen and tap on your behalf, which is why malicious apps abuse it too.
> PicBinder Auto only uses it on Google’s scanner screen, has no internet access and collects
> nothing (all the code is here for you to check). **Only install it if you understand what
> you are granting and trust where the APK came from** — download it only from this
> repository’s Releases page. If in doubt, don’t install it.

1. On your phone, open the [**latest release**][release] and download the `.apk` file under
   *Assets*.
2. Open the file and, if Android asks, allow it to **install unknown apps**.
3. If Play Protect warns you, tap **More details → Install anyway** (the app doesn’t come from
   the Play Store).
4. Open **PicBinder Auto** and follow the on-screen steps.

Requires Android 8.0 or newer. Detailed instructions are in each folder’s README.

> **Memory:** Google’s scanner keeps every page in RAM until the end. With many pages on
> phones with little RAM, Android may close the scanner and the pages are lost. Scan long
> documents in parts.

### Makeshift stand

You don’t need a special stand. In the photo below, the phone rests on the edge of a shelf,
camera facing down and sticking out a little, and the document sits on a stack of books right
underneath. With PicBinder Auto running, you just change the sheet after each shot.

<p align="center"><img src="docs/suporte-improvisado.jpg" alt="Phone resting on the edge of a shelf, camera facing down, photographing a document on a stack of books" width="420"></p>

Tips:

- Adjust the height of the stack so the whole sheet fits in the frame.
- Use diffuse light and keep the phone’s shadow off the page.
- If the phone slips, hold it in place with a heavy book on top or some tape.
- Set the seconds to wait between pages (default: 8 s) to how long it takes you to change the sheet.

### ☕ Support the project

If PicBinder Auto helped you, consider buying me a coffee:

<a href="https://buymeacoffee.com/alexandreafz"><img src="https://cdn.buymeacoffee.com/buttons/v2/default-yellow.png" alt="Buy me a coffee" height="60" width="217"></a>

**Author:** Alexandre Ferreira — [github.com/alexandreafz/alexandreafz](https://github.com/alexandreafz/alexandreafz) ·
<picbinder.app@gmail.com>

**See also:** [PicBinder](https://github.com/alexandreafz/picbinder), the photo app for Android ([app page](https://alexandreafz.github.io/picbinder/app/)), and
[PicBinder Photo Roster](https://github.com/alexandreafz/PicBinder-Carometro), class photo rosters in PDF (Windows and Linux)

**License:** [MIT](LICENSE). Not affiliated with or endorsed by Google. Android and Google Play
are trademarks of Google LLC.

---

## Português

### O que é

O **PicBinder Auto** digitaliza **várias páginas seguidas, sem tocar na tela**.

O [PicBinder][playstore] (e outros apps) usa o scanner de documentos do Google (ML Kit
Document Scanner). Nele, depois de cada foto, é preciso tocar em **“Adicionar página”** para
continuar. O PicBinder Auto faz esse toque por você sempre que a tela de revisão aparece, até
chegar ao número de páginas escolhido. Você só troca as folhas.

> 📲 **Baixe o PicBinder na Play Store:** [PicBinder][playstore]

### Duas formas de usar

| Pasta | O que é | Para quem |
|---|---|---|
| [`android/`](android/) | App Android **PicBinder Auto** (serviço de acessibilidade) | Quem quer tudo no celular |
| [`script/`](script/) | Script Python **picbinder_auto.py**, pelo `adb` | Quem prefere controlar pelo computador |

### 📥 Baixar o app (sem compilar)

> [!WARNING]
> **O app usa o serviço de acessibilidade do Android.** Essa permissão é poderosa: permite ver
> o conteúdo da tela e tocar nela no seu lugar, e por isso também é usada por apps maliciosos.
> O PicBinder Auto só a usa na tela do scanner do Google, não acessa a internet e não coleta
> nada (o código está todo aqui para conferir). **Só instale se você entende o que está
> autorizando e confia na origem do APK** — baixe apenas da página de Releases deste
> repositório. Na dúvida, não instale.

1. No celular, abra a [**última versão**][release] e baixe o arquivo `.apk` em *Assets*.
2. Abra o arquivo e, se o Android pedir, permita **instalar apps desconhecidos**.
3. Se o Play Protect avisar, toque em **Mais detalhes → Instalar mesmo assim** (o app não vem
   da Play Store).
4. Abra o **PicBinder Auto** e siga os passos na tela.

Requer Android 8.0 ou mais novo. Instruções detalhadas estão no README de cada pasta.

> **Memória:** o scanner do Google guarda todas as páginas na memória RAM até o fim. Com
> muitas páginas em celulares com pouca RAM, o Android pode fechar o scanner e as páginas
> se perdem. Digitalize documentos longos em partes.

### Suporte improvisado

Não precisa de suporte especial. Na foto abaixo, o celular fica na beirada de uma prateleira,
com a câmera para baixo e um pedaço para fora, e o documento fica numa pilha de livros logo
abaixo. Com o PicBinder Auto rodando, é só trocar a folha a cada foto.

<p align="center"><img src="docs/suporte-improvisado.jpg" alt="Celular apoiado na beirada de uma prateleira, câmera para baixo, fotografando um documento sobre uma pilha de livros" width="420"></p>

Dicas:

- Ajuste a altura da pilha para a folha inteira caber no enquadramento.
- Use luz difusa e evite que a sombra do celular caia sobre a página.
- Se o celular escorregar, prenda-o com um livro pesado por cima ou fita adesiva.
- Ajuste os segundos de espera entre páginas (padrão: 8 s) ao tempo que você leva para trocar a folha.

### ☕ Apoie o projeto

Se o PicBinder Auto te ajudou, considere me pagar um café:

<a href="https://buymeacoffee.com/alexandreafz"><img src="https://cdn.buymeacoffee.com/buttons/v2/default-yellow.png" alt="Me pague um café" height="60" width="217"></a>

**Autor:** Alexandre Ferreira — [github.com/alexandreafz/alexandreafz](https://github.com/alexandreafz/alexandreafz) ·
<picbinder.app@gmail.com>

**Veja também:** o [PicBinder](https://github.com/alexandreafz/picbinder), o app de fotos para Android ([página do app](https://alexandreafz.github.io/picbinder/app/)),
e o [PicBinder Carômetro](https://github.com/alexandreafz/PicBinder-Carometro), carômetros em PDF (Windows e Linux)

**Licença:** [MIT](LICENSE). Não é afiliado nem endossado pelo Google. Android e Google Play
são marcas do Google LLC.

[playstore]: https://play.google.com/store/apps/details?id=com.alexandre.picbinder
[release]: https://github.com/alexandreafz/PicBinderAuto/releases/latest
