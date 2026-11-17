package C5;

import C5.f;
import kotlin.jvm.internal.m;
import z5.InterfaceC2164c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b implements f, d {
    @Override // C5.d
    public void d(B5.d descriptor, int i6, InterfaceC2164c serializer, Object obj) {
        m.f(descriptor, "descriptor");
        m.f(serializer, "serializer");
        if (s(descriptor, i6)) {
            j(serializer, obj);
        }
    }

    @Override // C5.d
    public void g(B5.d descriptor, int i6, InterfaceC2164c serializer, Object obj) {
        m.f(descriptor, "descriptor");
        m.f(serializer, "serializer");
        if (s(descriptor, i6)) {
            t(serializer, obj);
        }
    }

    @Override // C5.d
    public final void i(B5.d descriptor, int i6, int i7) {
        m.f(descriptor, "descriptor");
        if (s(descriptor, i6)) {
            n(i7);
        }
    }

    @Override // C5.f
    public abstract void j(InterfaceC2164c interfaceC2164c, Object obj);

    @Override // C5.f
    public void k() {
        f.a.b(this);
    }

    @Override // C5.d
    public final void l(B5.d descriptor, int i6, String value) {
        m.f(descriptor, "descriptor");
        m.f(value, "value");
        if (s(descriptor, i6)) {
            r(value);
        }
    }

    @Override // C5.f
    public abstract void n(int i6);

    @Override // C5.d
    public final void o(B5.d descriptor, int i6, long j6) {
        m.f(descriptor, "descriptor");
        if (s(descriptor, i6)) {
            q(j6);
        }
    }

    @Override // C5.f
    public d p(B5.d dVar, int i6) {
        return f.a.a(this, dVar, i6);
    }

    @Override // C5.f
    public abstract void q(long j6);

    @Override // C5.f
    public abstract void r(String str);

    public abstract boolean s(B5.d dVar, int i6);

    public void t(InterfaceC2164c interfaceC2164c, Object obj) {
        f.a.c(this, interfaceC2164c, obj);
    }
}
