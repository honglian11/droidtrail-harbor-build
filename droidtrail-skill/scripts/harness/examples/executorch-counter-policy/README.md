# ExecuTorch counter policy PoC

No signed model package is bundled. To run the offline counter scenario, provide a
compatible package with `manifest.json`, `manifest.sig`, and `model.pte`. Its manifest
must match the DroidTrail model schema and its signature must use a trusted key.

The counter policy maps outputs 1, 2, and 3 to a typed click on the demo's increment
button and output 4 to `done`. The verification engine still requires counter value
`3` and status `Completed` before returning `passed`.
