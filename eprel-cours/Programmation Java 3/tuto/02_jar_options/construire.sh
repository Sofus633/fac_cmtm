#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
if [[ ! -f lib/gson.jar ]]; then
    echo 'Placez Gson dans lib/gson.jar avant de continuer.' >&2
    exit 1
fi
# Les dossiers de construction sont propres a ce tutoriel.
rm -rf build/classes build/fat
mkdir -p build/classes build/fat
javac -encoding UTF-8 -cp lib/gson.jar -d build/classes src/*.java
GSON_JAR="$(pwd)/lib/gson.jar"
(cd build/fat && jar --extract --file "$GSON_JAR")
# Evite de reutiliser manifestes, signatures et declarations de module
# de la dependance dans le nouveau JAR autonome.
rm -f build/fat/META-INF/MANIFEST.MF build/fat/module-info.class
find build/fat/META-INF -type f \( -iname '*.SF' -o -iname '*.RSA' -o -iname '*.DSA' -o -iname '*.EC' -o -name 'module-info.class' \) -delete
cp -R build/classes/. build/fat/
jar --create --file demo.jar --main-class Main -C build/fat .
echo 'JAR cree : demo.jar'
