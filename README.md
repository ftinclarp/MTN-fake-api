# MTN-fake-api-1.7.10 (stub — early)

Versioned (`1.7.10`) compatibility-shim jar for the 4-jar target architecture
(MTN-REARCH-001). Known to be **early**: it currently contains only a placeholder class
(`mtn.fakeapi.Shims`) and a version marker. Hardcoded adapters — e.g. things that must mirror
1.7.10 API surface without loading the real relocated classes — should land here, versioned
alongside MTN-layer-1.7.10 / MTN-transformer-1.7.10.

Build: `./gradlew jar` (jar: `build/libs/mtn-fake-api-1.7.10.jar`).
See `../Mod-Transmuder-Next/RUNNING_SETUP.md` for how the four jars are wired into the host run.
