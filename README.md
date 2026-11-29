# PicBinder Auto

🇧🇷 [Português](#português) · 🇺🇸 [English](#english)

---

## Português

### O que é

O **PicBinder Auto** digitaliza **várias páginas seguidas, sem tocar na tela**.

O [PicBinder][playstore] (e outros apps) usa o scanner de documentos do Google (ML Kit
Document Scanner). Nele, depois de cada foto, é preciso tocar em **“Adicionar página”** para
continuar. O PicBinder Auto faz esse toque por você sempre que a tela de revisão aparece, até
chegar ao número de páginas escolhido. Você só vira as páginas.

> 📲 **Baixe o PicBinder na Play Store:** [PicBinder][playstore]

### Duas formas de usar

| Pasta | O que é | Para quem |
|---|---|---|
| [`android/`](android/) | App Android **PicBinder Auto** (serviço de acessibilidade) | Quem quer tudo no celular |
| [`script/`](script/) | Script Python **picbinder_auto.py**, pelo `adb` | Quem prefere controlar pelo computador |

O APK pronto fica em **Releases**. Instruções detalhadas estão no README de cada pasta.

> **Memória:** o scanner do Google guarda todas as páginas na memória RAM até o fim. Com
> muitas páginas em celulares com pouca RAM, o Android pode fechar o scanner e as páginas
> se perdem. Digitalize documentos longos em partes.

### ☕ Apoie o projeto

Se o PicBinder Auto te ajudou, considere me pagar um café:

<a href="https://buymeacoffee.com/alexandreafz"><img src="https://cdn.buymeacoffee.com/buttons/v2/default-yellow.png" alt="Me pague um café" height="60" width="217"></a>

**Autor:** Alexandre Ferreira — [github.com/alexandreafz](https://github.com/alexandreafz) ·
<picbinder.app@gmail.com>

**Licença:** [MIT](LICENSE). Não é afiliado nem endossado pelo Google. Android e Google Play
são marcas do Google LLC.

---

## English

### What it is

**PicBinder Auto** scans **many pages in a row, hands-free**.

[PicBinder][playstore] (and other apps) uses Google’s document scanner (ML Kit Document
Scanner). After each photo you have to tap **“Add page”** to keep going. PicBinder Auto taps
it for you whenever the review screen appears, up to the page count you chose. You just turn
the pages.

> 📲 **Get PicBinder on Google Play:** [PicBinder][playstore]

### Two ways to use it

| Folder | What it is | For whom |
|---|---|---|
| [`android/`](android/) | Android app **PicBinder Auto** (accessibility service) | Everything on the phone |
| [`script/`](script/) | Python script **picbinder_auto.py**, over `adb` | Control from a computer |

The ready-to-install APK is in **Releases**. Detailed instructions are in each folder’s README.

> **Memory:** Google’s scanner keeps every page in RAM until the end. With many pages on
> phones with little RAM, Android may close the scanner and the pages are lost. Scan long
> documents in parts.

### ☕ Support the project

If PicBinder Auto helped you, consider buying me a coffee:

<a href="https://buymeacoffee.com/alexandreafz"><img src="https://cdn.buymeacoffee.com/buttons/v2/default-yellow.png" alt="Buy me a coffee" height="60" width="217"></a>

**Author:** Alexandre Ferreira — [github.com/alexandreafz](https://github.com/alexandreafz) ·
<picbinder.app@gmail.com>

**License:** [MIT](LICENSE). Not affiliated with or endorsed by Google. Android and Google Play
are trademarks of Google LLC.

<!-- TODO: substitua pelo link real da Play Store / replace with the real Play Store link -->
[playstore]: https://play.google.com/store/apps/details?id=LINK_DO_PICBINDER_AQUI
