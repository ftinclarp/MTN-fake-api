package mtn.fakeapi;

/**
 * MTN-fake-api-1.7.10 — placeholder for the versioned compatibility-shim layer. Early stub:
 * real hardcoded adapters (1.7.10 API mirrors that must exist without the relocated classes)
 * are expected to land here in later passes. Kept trivial on purpose.
 */
public final class Shims {

    /** The game version this fake-api side targets (the layer/transformer/fake-api trio is versioned). */
    public static final String VERSION = "1.7.10";

    private Shims() {}

    /** Marker call a host can use once real shims are wired; currently always the stub answer. */
    public static boolean isApiStub() {
        return true;
    }
}
