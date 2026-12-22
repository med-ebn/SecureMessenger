#!/usr/bin/env bash
set -eu
cd -- "$(dirname -- "$0")"
for tool in java mvn; do
    if ! command -v "$tool" >/dev/null; then
        echo "Missing $tool. On Kali install the desktop JDK and Maven with:"
        echo "sudo apt update && sudo apt install default-jdk maven"
        exit 1
    fi
done
if [ -z "${DISPLAY:-}${WAYLAND_DISPLAY:-}" ]; then
    echo "Run this script in a terminal on the Linux desktop."
    exit 1
fi
mvn -version
exec mvn clean javafx:run
