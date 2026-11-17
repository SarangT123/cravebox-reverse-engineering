package D5;

import z5.InterfaceC2163b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class m implements InterfaceC2163b {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2163b f533a;

    /* renamed from: b, reason: collision with root package name */
    private final B5.d f534b;

    public m(InterfaceC2163b serializer) {
        kotlin.jvm.internal.m.f(serializer, "serializer");
        this.f533a = serializer;
        this.f534b = new x(serializer.a());
    }

    @Override // z5.InterfaceC2163b, z5.InterfaceC2164c, z5.InterfaceC2162a
    public B5.d a() {
        return this.f534b;
    }

    @Override // z5.InterfaceC2164c
    public void d(C5.f encoder, Object obj) {
        kotlin.jvm.internal.m.f(encoder, "encoder");
        if (obj == null) {
            encoder.c();
        } else {
            encoder.k();
            encoder.j(this.f533a, obj);
        }
    }

    @Override // z5.InterfaceC2162a
    public Object e(C5.e decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        return decoder.n() ? decoder.l(this.f533a) : decoder.j();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && m.class == obj.getClass() && kotlin.jvm.internal.m.b(this.f533a, ((m) obj).f533a);
    }

    public int hashCode() {
        return this.f533a.hashCode();
    }
}
