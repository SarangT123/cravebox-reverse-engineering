package C5;

import C5.c;
import kotlin.jvm.internal.m;
import z5.InterfaceC2162a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a implements e, c {
    @Override // C5.c
    public final String e(B5.d descriptor, int i6) {
        m.f(descriptor, "descriptor");
        return k();
    }

    @Override // C5.e
    public abstract int f();

    @Override // C5.c
    public final int g(B5.d descriptor, int i6) {
        m.f(descriptor, "descriptor");
        return f();
    }

    @Override // C5.c
    public int h(B5.d dVar) {
        return c.a.a(this, dVar);
    }

    @Override // C5.c
    public Object i(B5.d descriptor, int i6, InterfaceC2162a deserializer, Object obj) {
        m.f(descriptor, "descriptor");
        m.f(deserializer, "deserializer");
        return s(deserializer, obj);
    }

    @Override // C5.e
    public abstract String k();

    @Override // C5.e
    public abstract Object l(InterfaceC2162a interfaceC2162a);

    @Override // C5.e
    public abstract long m();

    @Override // C5.c
    public final Object o(B5.d descriptor, int i6, InterfaceC2162a deserializer, Object obj) {
        m.f(descriptor, "descriptor");
        m.f(deserializer, "deserializer");
        return (deserializer.a().c() || n()) ? s(deserializer, obj) : j();
    }

    @Override // C5.c
    public boolean p() {
        return c.a.b(this);
    }

    @Override // C5.c
    public final long q(B5.d descriptor, int i6) {
        m.f(descriptor, "descriptor");
        return m();
    }

    public Object s(InterfaceC2162a deserializer, Object obj) {
        m.f(deserializer, "deserializer");
        return l(deserializer);
    }
}
