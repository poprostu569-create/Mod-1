#!/usr/bin/env bash
set -euo pipefail

git switch complete-guns

git add \
  .github/workflows/build.yml \
  src/main/java/com/example/mod1/GunItem.java \
  src/main/java/com/example/mod1/ModItems.java \
  src/main/java/com/example/mod1/Mod1.java \
  src/main/resources \
  README.md

git diff --cached --check

if git diff --cached --quiet; then
  echo "Brak zmian do wypchnięcia. Sprawdź, czy pliki zostały zapisane."
  exit 1
fi

git commit -m "Add weapons mod and JAR build workflow"
git push -u origin complete-gunschmod +x push-and-build.sh
./push-and-build.sh
