#!/usr/bin/env node

import fs from "node:fs";
import os from "node:os";
import path from "node:path";
import { fileURLToPath } from "node:url";

const scriptDir = path.dirname(fileURLToPath(import.meta.url));
const root = path.resolve(scriptDir, "..");
const identity = String(process.env.DROIDTRAIL_CODESIGN_IDENTITY_SHA1 || "").trim().toUpperCase();
const profile = String(process.env.DROIDTRAIL_NOTARY_PROFILE || "DroidTrailNotary").trim();

if (!/^[A-F0-9]{40}$/.test(identity)) {
  throw new Error("Set DROIDTRAIL_CODESIGN_IDENTITY_SHA1 to the exact Developer ID SHA-1.");
}
if (!/^[A-Za-z0-9._-]+$/.test(profile)) {
  throw new Error("DROIDTRAIL_NOTARY_PROFILE contains unsupported characters.");
}

const configDir = path.join(os.homedir(), ".config", "droidtrail");
const binDir = path.join(os.homedir(), ".local", "bin");
const configPath = path.join(configDir, "release.env");
const commandPath = path.join(binDir, "droidtrail-release");

fs.mkdirSync(configDir, { recursive: true, mode: 0o700 });
fs.mkdirSync(binDir, { recursive: true, mode: 0o755 });
fs.writeFileSync(configPath, [
  `DROIDTRAIL_REPOSITORY='${root.replaceAll("'", "'\\''")}'`,
  `DROIDTRAIL_CODESIGN_IDENTITY_SHA1='${identity}'`,
  `DROIDTRAIL_NOTARY_PROFILE='${profile}'`,
  "",
].join("\n"), { mode: 0o600 });

fs.writeFileSync(commandPath, `#!/bin/sh
set -eu
CONFIG="\${XDG_CONFIG_HOME:-$HOME/.config}/droidtrail/release.env"
if [ ! -r "$CONFIG" ]; then
  echo "DroidTrail release config is missing: $CONFIG" >&2
  exit 1
fi
. "$CONFIG"
export DROIDTRAIL_CODESIGN_IDENTITY_SHA1 DROIDTRAIL_NOTARY_PROFILE
exec /usr/bin/env node "$DROIDTRAIL_REPOSITORY/scripts/package-and-notarize-mac.mjs" "$@"
`, { mode: 0o755 });

process.stdout.write(`${JSON.stringify({
  success: true,
  command: commandPath,
  config: configPath,
  repository: root,
  signingIdentitySha1: identity,
  keychainProfile: profile,
}, null, 2)}\n`);
