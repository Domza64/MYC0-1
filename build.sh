#!/bin/bash

set -euo pipefail

ROOT_DIR="$(cd "$(dirname "$0")" && pwd)"

echo "Building frontend..."

cd "$ROOT_DIR/frontend"
npm ci
npm run build

echo "Building backend and Docker image..."

cd "$ROOT_DIR"
mvn clean compile jib:dockerBuild

echo "Build completed!"
