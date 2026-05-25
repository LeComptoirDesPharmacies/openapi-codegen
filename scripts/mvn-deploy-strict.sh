#!/usr/bin/env bash
# Wraps `mvn deploy` to fail the build on wagon-git push rejections.
# The synergian/wagon-git extension (abandoned since 2015) logs `[rejected]`
# but still lets Maven exit 0, so we scrape the log to catch it.

set -euo pipefail

POM="${1:?Usage: $0 <pom.xml> [mvn args...]}"
shift

# Modern git needs an explicit reconciliation strategy for `git pull`,
# which wagon-git calls internally. Scoped to CI to keep dev machines clean.
if [ -n "${BITBUCKET_BUILD_NUMBER:-}" ] || [ -n "${CI:-}" ]; then
  git config --global pull.rebase false
fi

LOG="$(mktemp)"
trap 'rm -f "$LOG"' EXIT

mvn deploy -f "$POM" "$@" 2>&1 | tee "$LOG"

if grep -qE '\[rejected\]|non-fast-forward|failed to push some refs|Need to specify how to reconcile' "$LOG"; then
  printf '\nERROR: wagon-git push was rejected for %s\n' "$POM" >&2
  printf '       Maven said BUILD SUCCESS but nothing landed in maven_repository.\n' >&2
  exit 1
fi
