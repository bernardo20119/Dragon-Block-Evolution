#!/bin/bash

OUTPUT="projeto.txt"

# limpa arquivo antigo
> "$OUTPUT"

echo "=== DRAGON BLOCK EVOLUTION - EXPORT LIMPO ===" >> "$OUTPUT"
echo "" >> "$OUTPUT"

# build.gradle
if [ -f "build.gradle" ]; then
    echo "=== ./build.gradle ===" >> "$OUTPUT"
    cat "build.gradle" >> "$OUTPUT"
    echo "" >> "$OUTPUT"
    echo "" >> "$OUTPUT"
fi

# somente arquivos de código (SEM binário)
find ./src -type f \( \
    -name "*.java" -o \
    -name "*.json" -o \
    -name "*.gradle" -o \
    -name "*.properties" -o \
    -name "*.txt" \
\) | while read file; do

    echo "=== $file ===" >> "$OUTPUT"
    cat "$file" >> "$OUTPUT"
    echo "" >> "$OUTPUT"
    echo "" >> "$OUTPUT"

done

echo "EXPORT FINALIZADO -> projeto.txt"
