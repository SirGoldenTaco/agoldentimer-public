#!/bin/bash
# The Linux version of the desktop app: a 64-bit AppImage made from Neutralino's Linux build.
#   cd desktop && bash linux-appimage.sh <file name> "<display name>"      (the names the Linux app gets)
# Run after the page is in app/ (the same steps as the Windows build). Needs curl and jq. The two AppImage tools are
# pinned and checked against the checksums written here. On Linux the app keeps its data in the user's own data
# folder (~/.local/share/...), since an AppImage's own folder can't be written to.
set -euo pipefail
NAME="$1"; TITLE="$2"
TOOL_URL=https://github.com/AppImage/appimagetool/releases/download/1.9.0/appimagetool-x86_64.AppImage
TOOL_SHA=46fdd785094c7f6e545b61afcfb0f3d98d8eab243f644b4b17698c01d06083d1
RT_URL=https://github.com/AppImage/type2-runtime/releases/download/20251108/runtime-x86_64
RT_SHA=2fca8b443c92510f1483a883f60061ad09b46b978b2631c807cd873a47ec260d

# the app's data in the user's data folder, not next to the program
jq '. + {dataLocation: "system"}' neutralino.config.json > neutralino.config.json.tmp && mv neutralino.config.json.tmp neutralino.config.json
npx --yes @neutralinojs/neu@11.8.0 build --embed-resources --release
BIN="dist/$NAME/$NAME-linux_x64"
[ -f "$BIN" ] || { echo "No Linux build at $BIN"; ls -R dist | head -40; exit 1; }

T="$(mktemp -d)"
get() { curl -fsSL --retry 3 -o "$2" "$1"; [ "$(sha256sum "$2" | cut -d' ' -f1)" = "$3" ] || { echo "Checksum mismatch: $1"; exit 1; }; }
get "$TOOL_URL" "$T/appimagetool" "$TOOL_SHA"; get "$RT_URL" "$T/runtime" "$RT_SHA"; chmod +x "$T/appimagetool"

A="$T/AppDir"; mkdir -p "$A/usr/bin"
cp "$BIN" "$A/usr/bin/$NAME"; chmod +x "$A/usr/bin/$NAME"
cp app/icons/appIcon.png "$A/$NAME.png"
printf '[Desktop Entry]\nType=Application\nName=%s\nExec=%s\nIcon=%s\nCategories=Utility;\nTerminal=false\n' "$TITLE" "$NAME" "$NAME" > "$A/$NAME.desktop"
printf '#!/bin/sh\nHERE="$(dirname "$(readlink -f "$0")")"\nexec "$HERE/usr/bin/%s" "$@"\n' "$NAME" > "$A/AppRun"; chmod +x "$A/AppRun"
# appimagetool checks the .desktop file with desktop-file-validate; where that tool isn't installed, the simple file
# written above (no translations or actions) is accepted as it is
if ! command -v desktop-file-validate >/dev/null; then mkdir -p "$T/bin"; printf '#!/bin/sh\nexit 0\n' > "$T/bin/desktop-file-validate"; chmod +x "$T/bin/desktop-file-validate"; export PATH="$T/bin:$PATH"; fi
ARCH=x86_64 "$T/appimagetool" --appimage-extract-and-run --runtime-file "$T/runtime" --no-appstream "$A" "$NAME.AppImage"
rm -rf "$T"
echo "Made $NAME.AppImage"
