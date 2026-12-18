#!/bin/bash

set -e

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
INSTALL_DIR="$HOME/.local/share/task-cli"
BIN_DIR="$HOME/.local/bin"

mkdir -p "$INSTALL_DIR"
mkdir -p "$BIN_DIR"

install -m 644 \
  "$SCRIPT_DIR/target/task_tracker_java-1.0-SNAPSHOT.jar" \
  "$INSTALL_DIR/task-cli.jar"

install -m 755 \
  "$SCRIPT_DIR/task-cli" \
  "$BIN_DIR/task-cli"

echo "Task Tracker installed successfully!"

if [[ ":$PATH:" != *":$BIN_DIR:"* ]]; then
  echo "Add the following line to your ~/.bashrc:"
  echo 'export PATH="$HOME/.local/bin:$PATH"'
fi