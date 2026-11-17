package H0;

import Q0.j;
import g1.AbstractC1476a;
import x0.InterfaceC2037b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a extends AbstractC1476a {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2037b f1816a;

    /* renamed from: b, reason: collision with root package name */
    private final j f1817b;

    public a(InterfaceC2037b interfaceC2037b, j jVar) {
        this.f1816a = interfaceC2037b;
        this.f1817b = jVar;
    }

    @Override // g1.InterfaceC1480e
    public void onRequestCancellation(String str) {
        this.f1817b.J(this.f1816a.now());
        this.f1817b.P(str);
    }

    @Override // g1.InterfaceC1480e
    public void onRequestFailure(com.facebook.imagepipeline.request.b bVar, String str, Throwable th, boolean z6) {
        this.f1817b.J(this.f1816a.now());
        this.f1817b.I(bVar);
        this.f1817b.P(str);
        this.f1817b.O(z6);
    }

    @Override // g1.InterfaceC1480e
    public void onRequestStart(com.facebook.imagepipeline.request.b bVar, Object obj, String str, boolean z6) {
        this.f1817b.K(this.f1816a.now());
        this.f1817b.I(bVar);
        this.f1817b.y(obj);
        this.f1817b.P(str);
        this.f1817b.O(z6);
    }

    @Override // g1.InterfaceC1480e
    public void onRequestSuccess(com.facebook.imagepipeline.request.b bVar, String str, boolean z6) {
        this.f1817b.J(this.f1816a.now());
        this.f1817b.I(bVar);
        this.f1817b.P(str);
        this.f1817b.O(z6);
    }
}
