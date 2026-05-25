#!/usr/bin/env bash
# Wraps `mvn deploy` to fail the build on wagon-git push rejections.
# The synergian/wagon-git extension (abandoned since 2015) logs `[rejected]`
# but still lets Maven exit 0, so we scrape the log to catch it.
#
# A single `mvn deploy` produces several wagon sessions (one per artifact:
# jar, pom, metadata, tests-jar, ...). Each session ends with its own
# `git push`. An early push rejection can be recovered by a later session
# that pulls, merges the locally-committed-but-unpushed work, and pushes
# again — so any intermediate `[rejected]` is fine as long as the LAST
# push succeeded. We only fail when that final push was rejected.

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

LAST_PUSH_LINE=$( { grep -n 'git push --progress origin' "$LOG" || true; } | tail -n 1 | cut -d: -f1 )
if [ -n "$LAST_PUSH_LINE" ]; then
  if tail -n +"$LAST_PUSH_LINE" "$LOG" \
      | grep -qE '\[rejected\]|\[remote rejected\]|failed to push some refs|Need to specify how to reconcile'; then
    printf '\nERROR: the final wagon-git push was rejected for %s\n' "$POM" >&2
    printf '       Some artifacts likely did not land in maven_repository.\n' >&2
    exit 1
  fi
fi
