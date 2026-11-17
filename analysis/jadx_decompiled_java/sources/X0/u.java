package X0;

import q0.InterfaceC1826l;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class u implements x {

    /* renamed from: a, reason: collision with root package name */
    private final x f5402a;

    /* renamed from: b, reason: collision with root package name */
    private final z f5403b;

    public u(x xVar, z zVar) {
        this.f5402a = xVar;
        this.f5403b = zVar;
    }

    @Override // X0.x
    public void a(Object obj) {
        this.f5402a.a(obj);
    }

    @Override // X0.x
    public int b(InterfaceC1826l interfaceC1826l) {
        return this.f5402a.b(interfaceC1826l);
    }

    @Override // X0.x
    public boolean c(InterfaceC1826l interfaceC1826l) {
        return this.f5402a.c(interfaceC1826l);
    }

    @Override // X0.x
    public AbstractC1951a d(Object obj, AbstractC1951a abstractC1951a) {
        this.f5403b.c(obj);
        return this.f5402a.d(obj, abstractC1951a);
    }

    @Override // X0.x
    public AbstractC1951a get(Object obj) {
        AbstractC1951a abstractC1951a = this.f5402a.get(obj);
        if (abstractC1951a == null) {
            this.f5403b.b(obj);
            return abstractC1951a;
        }
        this.f5403b.a(obj);
        return abstractC1951a;
    }
}
