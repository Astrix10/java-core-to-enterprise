#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")/../.." && pwd)"
TEMP_DIR="$(mktemp -d)"
trap 'rm -rf "$TEMP_DIR"' EXIT

CHAPTERS=(
  "01-core-java-fundamentals/01-java-platform/examples"
  "02-object-oriented-programming/examples"
  "03-advanced-core-java/examples"
  "04-collections-framework/examples"
  "05-functional-programming/examples"
  "06-multithreading-concurrency/examples"
  "07-jvm-memory-management/examples"
  "08-java-io-and-nio/examples"
  "09-jdbc-and-database/examples/src"
  "14-java-web-security/examples"
)

for relative_dir in "${CHAPTERS[@]}"; do
    source_dir="$ROOT_DIR/$relative_dir"
    if [[ ! -d "$source_dir" ]]; then
        echo "SKIP: $relative_dir (directory not found)"
        continue
    fi

    mapfile -t sources < <(find "$source_dir" -type f -name '*.java' -print | sort)
    if (("${#sources[@]}" == 0)); then
        echo "SKIP: $relative_dir (no Java sources)"
        continue
    fi

    safe_name="$(echo "$relative_dir" | tr '/ ' '__')"
    output_dir="$TEMP_DIR/$safe_name"
    mkdir -p "$output_dir"
    echo "Compile: $relative_dir"
    javac --release 21 -Xlint:all -d "$output_dir" "${sources[@]}"
done

echo "All selected JDK-only Java example sources compiled successfully."
