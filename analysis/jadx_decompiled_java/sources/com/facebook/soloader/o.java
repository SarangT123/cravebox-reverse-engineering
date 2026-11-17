package com.facebook.soloader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class o implements w {

    /* renamed from: a, reason: collision with root package name */
    private final w f11089a;

    public o(w wVar) {
        this.f11089a = wVar;
    }

    @Override // com.facebook.soloader.w
    public void a(String str, int i6) {
        A1.b.j(this.f11089a, "load", i6);
        try {
            this.f11089a.a(str, i6);
            A1.b.i(null);
        } finally {
        }
    }
}
