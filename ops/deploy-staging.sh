#!/usr/bin/env bash
set -euo pipefail

BASE_DIR="${BASE_DIR:-/opt/hospitalmithra-v2}"
ENV_FILE="${ENV_FILE:-$BASE_DIR/staging.env}"

test -f "$ENV_FILE" || { echo "Missing $ENV_FILE" >&2; exit 1; }

cd "$BASE_DIR"
docker compose --env-file "$ENV_FILE" -f compose.yml pull api
docker compose --env-file "$ENV_FILE" -f compose.yml up -d db api
docker compose --env-file "$ENV_FILE" -f compose.yml ps
