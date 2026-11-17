package b2;

import android.os.Looper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0646G extends AbstractC0685u {

    /* renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.common.api.b f9404c;

    public C0646G(com.google.android.gms.common.api.b bVar) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.f9404c = bVar;
    }

    @Override // com.google.android.gms.common.api.c
    public final com.google.android.gms.common.api.internal.a a(com.google.android.gms.common.api.internal.a aVar) {
        return this.f9404c.e(aVar);
    }

    @Override // com.google.android.gms.common.api.c
    public final Looper c() {
        return this.f9404c.j();
    }
}
