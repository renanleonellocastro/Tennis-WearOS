#!/bin/sh
# Fetches the web viewer of the Tennis repository at one pinned commit, so the
# viewer contract test decodes share links with the viewer's own JavaScript.
# Usage: scripts/fetch-viewer.sh <commit> <folder>
set -eu
commit="$1"
folder="$2"
mkdir -p "$folder"
if [ "$(git -C "$folder" rev-parse HEAD 2>/dev/null)" = "$commit" ]; then
  exit 0
fi
[ -d "$folder/.git" ] || git -C "$folder" init --quiet
git -C "$folder" fetch --quiet --depth 1 https://github.com/renanleonellocastro/Tennis.git "$commit"
git -C "$folder" checkout --quiet --force FETCH_HEAD
