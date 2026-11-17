package Z1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class P {

    /* renamed from: a, reason: collision with root package name */
    private String f6009a = null;

    /* renamed from: b, reason: collision with root package name */
    private Boolean f6010b = null;

    /* renamed from: c, reason: collision with root package name */
    private Boolean f6011c = null;

    /* synthetic */ P(byte[] bArr) {
    }

    final P a(String str) {
        this.f6009a = str;
        return this;
    }

    final P b(boolean z6) {
        this.f6010b = Boolean.valueOf(z6);
        return this;
    }

    final P c(boolean z6) {
        this.f6011c = Boolean.valueOf(z6);
        return this;
    }

    final Q d() {
        Boolean bool = this.f6010b;
        if (bool == null) {
            throw new IllegalStateException("allowTestKeys must be set");
        }
        if (this.f6011c != null) {
            return new Q(this.f6009a, bool.booleanValue(), false, false, this.f6011c.booleanValue(), false, null);
        }
        throw new IllegalStateException("isGoogleOrPlatformOnly must be set");
    }
}
