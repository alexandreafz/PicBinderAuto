# picbinder_auto.py

🇧🇷 [Português](#português) · 🇺🇸 [English](#english)

---

## Português

Script em Python que controla, pelo **adb**, o scanner de documentos do Google (ML Kit
Document Scanner, usado pelo PicBinder e por outros apps): toca em **“Adicionar página”**
sempre que a tela de revisão aparece, até o número de páginas pedido. As mensagens seguem o
idioma do computador (português ou inglês).

### Requisitos
- Python 3.8+ e o `adb` (Android SDK Platform-Tools) no PATH.
- Depuração USB (ou sem fio) ligada, celular desbloqueado.
- Scanner aberto, com a **Captura automática** ligada e o celular parado num suporte.

### Uso
```
python3 picbinder_auto.py 30                 # até 30 páginas
python3 picbinder_auto.py 30 --intervalo 8   # espera 8 s antes de cada nova página
python3 picbinder_auto.py 30 --avancar       # no fim toca em "Avançar" (salva o PDF)
python3 picbinder_auto.py 10 --serial ABC123 # se houver mais de um aparelho
```
Para sozinho no número de páginas, quando o scanner não deixa adicionar mais, se nada mudar
em 90 s, ou com **Ctrl+C**. Reconhece a tela do scanner em português, inglês, espanhol,
francês e alemão.

> **Memória:** o scanner guarda todas as páginas na RAM até o fim; com muitas páginas em
> celulares com pouca memória, o Android pode fechá-lo e as páginas se perdem.

---

## English

Python script that drives Google’s document scanner (ML Kit Document Scanner, used by
PicBinder and other apps) over **adb**: it taps **“Add page”** every time the review screen
appears, up to the requested page count. Messages follow the computer’s language (English or
Portuguese).

### Requirements
- Python 3.8+ and `adb` (Android SDK Platform-Tools) on the PATH.
- USB (or wireless) debugging on, phone unlocked.
- Scanner open, with **Auto capture** on and the phone still on a stand.

### Usage
```
python3 picbinder_auto.py 30             # up to 30 pages
python3 picbinder_auto.py 30 --delay 8   # wait 8 s before each new page
python3 picbinder_auto.py 30 --next      # tap "Next" at the end (saves the PDF)
python3 picbinder_auto.py 10 --serial ABC123  # if there is more than one device
```
It stops at the page count, when the scanner won’t add more pages, if nothing changes for
90 s, or with **Ctrl+C**. It recognizes the scanner screen in English, Portuguese, Spanish,
French and German.

> **Memory:** the scanner keeps every page in RAM until the end; with many pages on phones
> with little memory, Android may close it and the pages are lost.

---

### ☕ Apoie o projeto / Support the project

<a href="https://buymeacoffee.com/alexandreafz"><img src="https://cdn.buymeacoffee.com/buttons/v2/default-yellow.png" alt="Buy me a coffee" height="60" width="217"></a>

**Autor / Author:** Alexandre Ferreira — [github.com/alexandreafz/alexandreafz](https://github.com/alexandreafz/alexandreafz) ·
<picbinder.app@gmail.com>

**Licença / License:** [MIT](LICENSE). Não é afiliado ao Google. / Not affiliated with Google.
