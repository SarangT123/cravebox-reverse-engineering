package kotlin.coroutines.jvm.internal;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c implements X4.e {

    /* renamed from: m, reason: collision with root package name */
    public static final c f16145m = new c();

    private c() {
    }

    @Override // X4.e
    public X4.i getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // X4.e
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
