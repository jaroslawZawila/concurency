
#!/usr/bin/env bash
#
# Compile-and-run helper for the concurrency learning repo.
#
# Usage:
#   ./run.sh phase1.RaceConditionDemo
#   ./run.sh phase3.MillionThreads
#
# Compiles every .java file under src/ into out/ with preview features
# enabled (Structured Concurrency is a preview API in JDK 26), then runs
# the fully-qualified class you name.

set -euo pipefail

MAIN_CLASS="${1:-}"
if [[ -z "$MAIN_CLASS" ]]; then
  echo "Usage: ./run.sh <fully.qualified.ClassName>"
  echo "Example: ./run.sh phase1.RaceConditionDemo"
  exit 1
fi

# --enable-preview requires --release to match the running JDK's major version.
JAVA_MAJOR="$(java -version 2>&1 | head -1 | grep -oE '[0-9]+' | head -1)"
if [[ "$JAVA_MAJOR" != "26" ]]; then
  echo "WARNING: 'java' on your PATH reports major version '$JAVA_MAJOR', not 26."
  echo "These exercises target JDK 26. Put JDK 26 first on your PATH, e.g.:"
  echo "    sdk use java 26-open      # if you use SDKMAN"
  echo "    export PATH=/path/to/jdk-26/bin:\$PATH"
  echo
fi

mkdir -p out
# Compile everything fresh each run — simple and good enough for a learning repo.
find src -name '*.java' -print0 | xargs -0 javac --release 26 --enable-preview -d out

java --enable-preview -cp out "$MAIN_CLASS"
