package Z1;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class S extends T {

    /* renamed from: f, reason: collision with root package name */
    private final Callable f6015f;

    /* synthetic */ S(Callable callable, byte[] bArr) {
        super(false, 1, 5, null, null, -1L, null);
        this.f6015f = callable;
    }

    @Override // Z1.T
    final String a() {
        try {
            return (String) this.f6015f.call();
        } catch (Exception e6) {
            throw new RuntimeException(e6);
        }
    }
}
