#!/usr/bin/env python3
# Licença / License: MIT (veja / see LICENSE). Copyright (c) 2026 Alexandre Ferreira.
# Autor / Author: Alexandre Ferreira — https://github.com/alexandreafz/alexandreafz
"""picbinder_auto.py — PicBinder Auto (script)

PT: Com o scanner de documentos do Google aberto no celular (por exemplo, um botão no
    modo Scanner do PicBinder), toca em "Adicionar página" sempre que a tela de revisão
    aparece, até o número de páginas pedido, pelo adb.
EN: With Google's document scanner open on the phone (for example, a Scanner-mode button
    in PicBinder), taps "Add page" every time the review screen shows up, up to the
    requested page count, over adb.

    python3 picbinder_auto.py 30                 # até 30 páginas / up to 30 pages
    python3 picbinder_auto.py 30 --intervalo 8   # 8 s para trocar a folha / 8 s to change the sheet
    python3 picbinder_auto.py 30 --avancar       # toca em "Avançar" no fim / tap "Next" at the end
    python3 picbinder_auto.py 10 --serial ABC123 # se houver mais de um aparelho / if several devices

O idioma das mensagens segue o do computador (LANG). / Messages follow the computer's language (LANG).
"""
import argparse
import html
import locale
import os
import re
import subprocess
import sys
import time

# Textos da tela do scanner do Google (seguem o idioma do Google Play services).
# Scanner screen labels (they follow the Google Play services language).
ADICIONAR = ('Adicionar página', 'Add page', 'Agregar página', 'Ajouter une page',
             'Seite hinzufügen')
AVANCAR = ('Avançar', 'Next', 'Siguiente', 'Suivant', 'Weiter')
TOTAL = re.compile(r'(?:Página|Page|Seite)\s+\d+\s+(?:de|of|von|sur)\s+(\d+)', re.I)


def _idioma():
    lang = os.environ.get('LC_ALL') or os.environ.get('LC_MESSAGES') or os.environ.get('LANG') or ''
    if not lang:
        try:
            lang = locale.getlocale()[0] or ''
        except Exception:
            lang = ''
    return 'pt' if lang.lower().startswith('pt') else 'en'


MSG = {
    'pt': {
        'desc': 'Digitaliza várias páginas no scanner de documentos do Google, pelo adb.',
        'paginas': 'quantas páginas no total',
        'intervalo': 'segundos de espera antes de pedir cada nova página (tempo para trocar a folha)',
        'avancar': 'tocar em "Avançar" no fim (salva o PDF)',
        'serial': 'número de série do celular (adb devices), se houver mais de um',
        'sem_adb': 'Celular não encontrado pelo adb. Ligue o cabo (ou a depuração sem fio).',
        'inicio': 'Alvo: {n} páginas. Abra o scanner no celular (Ctrl+C para parar).',
        'paginas_agora': 'páginas: {n}',
        'parado_90': 'Nada mudou em 90 s: o scanner fechou ou parou de capturar. Parando.',
        'chegou': 'Chegou a {n} páginas.',
        'limite': 'O scanner não deixa adicionar mais páginas (limite em {n}).',
        'sem_volta': 'A captura não voltou para a revisão em 60 s. Parando.',
        'ctrlc': 'Parado (Ctrl+C).',
        'avancou': 'Toquei em "Avançar": o app vai montar e salvar o PDF.',
        'sem_avancar': 'Não achei o botão "Avançar".',
    },
    'en': {
        'desc': "Scans many pages in Google's document scanner, over adb.",
        'paginas': 'total number of pages',
        'intervalo': 'seconds to wait before asking for each new page (time to change the sheet)',
        'avancar': 'tap "Next" at the end (saves the PDF)',
        'serial': 'phone serial number (adb devices), if there is more than one',
        'sem_adb': 'Phone not found by adb. Connect the cable (or wireless debugging).',
        'inicio': 'Target: {n} pages. Open the scanner on the phone (Ctrl+C to stop).',
        'paginas_agora': 'pages: {n}',
        'parado_90': 'Nothing changed for 90 s: the scanner closed or stopped capturing. Stopping.',
        'chegou': 'Reached {n} pages.',
        'limite': "The scanner won't add more pages (limit at {n}).",
        'sem_volta': "The capture didn't return to the review screen in 60 s. Stopping.",
        'ctrlc': 'Stopped (Ctrl+C).',
        'avancou': 'Tapped "Next": the app will build and save the PDF.',
        'sem_avancar': 'Could not find the "Next" button.',
    },
}
T = MSG[_idioma()]


class Adb:
    def __init__(self, serial=None):
        self.base = ['adb'] + (['-s', serial] if serial else [])

    def run(self, *args):
        r = subprocess.run(self.base + list(args), capture_output=True, text=True)
        return r.stdout

    def tela(self):
        """Lista de (texto, [x1, y1, x2, y2]) da tela atual. / (label, bounds) on screen."""
        x = self.run('exec-out', 'uiautomator', 'dump', '/dev/tty')
        itens = []
        for n in re.findall(r'<node [^>]*>', x):
            md = re.search(r'content-desc="([^"]*)"', n)
            mt = re.search(r' text="([^"]*)"', n)
            mb = re.search(r'bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"', n)
            rotulo = html.unescape((md.group(1) if md else '') or (mt.group(1) if mt else ''))
            if rotulo and mb:
                itens.append((rotulo, [int(v) for v in mb.groups()]))
        return itens

    def tocar(self, b):
        self.run('shell', 'input', 'tap', str((b[0] + b[2]) // 2), str((b[1] + b[3]) // 2))


def achar(itens, prefixos):
    for rotulo, b in itens:
        if any(rotulo.startswith(p) for p in prefixos) and b[2] > b[0]:
            return b
    return None


def total_de_paginas(itens):
    for rotulo, _ in itens:
        m = TOTAL.search(rotulo)
        if m:
            return int(m.group(1))
    return None


def main():
    ap = argparse.ArgumentParser(description=T['desc'])
    ap.add_argument('paginas', type=int, help=T['paginas'])
    ap.add_argument('--intervalo', '--delay', type=float, default=0, help=T['intervalo'])
    ap.add_argument('--avancar', '--next', action='store_true', help=T['avancar'])
    ap.add_argument('--serial', help=T['serial'])
    a = ap.parse_args()
    adb = Adb(a.serial)

    if 'device' not in adb.run('get-state'):
        sys.exit(T['sem_adb'])
    print(T['inicio'].format(n=a.paginas))

    ultimo = None
    sem_mudar = time.time()
    try:
        while True:
            itens = adb.tela()
            total = total_de_paginas(itens)
            if total is None:
                # Câmera do scanner (capturando) ou outra tela: só espera.
                if time.time() - sem_mudar > 90:
                    print(T['parado_90'])
                    break
                time.sleep(1.5)
                continue
            if total != ultimo:
                print(time.strftime('%H:%M:%S'), T['paginas_agora'].format(n=total))
                ultimo, sem_mudar = total, time.time()
            if total >= a.paginas:
                print(T['chegou'].format(n=total))
                break
            adicionar = achar(itens, ADICIONAR)
            if not adicionar:
                print(T['limite'].format(n=total))
                break
            if a.intervalo:
                time.sleep(a.intervalo)
            adb.tocar(adicionar)
            # Espera a próxima captura voltar para a revisão. / Wait for the next capture.
            for _ in range(40):
                time.sleep(1.5)
                t = total_de_paginas(adb.tela())
                if t is not None and t != total:
                    break
            else:
                print(T['sem_volta'])
                break
    except KeyboardInterrupt:
        print('\n' + T['ctrlc'])
        return

    if a.avancar:
        b = achar(adb.tela(), AVANCAR)
        if b:
            adb.tocar(b)
            print(T['avancou'])
        else:
            print(T['sem_avancar'])


if __name__ == '__main__':
    main()
