import sys, subprocess, pathlib
src = pathlib.Path(__file__).parent
css = (src/'style.css').read_text()
common = (src/'common.html').read_text()
for name, out in [a.split('=') for a in sys.argv[1:]]:
    body = (src/f'{name}.html').read_text().replace('{{COMMON}}', common)
    html = f'<!doctype html><html lang="fr"><head><meta charset="utf-8"><title>{out}</title><style>{css}</style></head><body>{body}</body></html>'
    h = src/f'_{name}_full.html'; h.write_text(html)
    pdf = src.parent/f'{out}.pdf'
    subprocess.run(['google-chrome','--headless=new','--no-sandbox','--disable-gpu','--no-pdf-header-footer',f'--print-to-pdf={pdf}',h.as_uri()],check=True,capture_output=True)
    pages = subprocess.run(['pdfinfo',str(pdf)],capture_output=True,text=True).stdout
    print(out, [l for l in pages.splitlines() if l.startswith('Pages')])
