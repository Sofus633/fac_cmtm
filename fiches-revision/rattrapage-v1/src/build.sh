#!/bin/bash
cd /workspace/rattrapage-fiches/src
for f in "$@"; do python3 fixtitles.py $f.tex; xelatex -interaction=nonstopmode $f.tex >/tmp/$f.log 2>&1; xelatex -interaction=nonstopmode $f.tex >/tmp/$f.log 2>&1; echo "$f exit=$? $(pdfinfo $f.pdf 2>/dev/null| grep Pages)"; grep -E -A3 '^!' /tmp/$f.log | head -12; grep 'Missing character' /tmp/$f.log | sort | uniq -c; done
