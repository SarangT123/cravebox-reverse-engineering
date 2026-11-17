package D5;

import B5.c;
import z5.InterfaceC2163b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class z implements InterfaceC2163b {

    /* renamed from: a, reason: collision with root package name */
    public static final z f558a = new z();

    /* renamed from: b, reason: collision with root package name */
    private static final B5.d f559b = new w("kotlin.String", c.e.f196a);

    private z() {
    }

    @Override // z5.InterfaceC2163b, z5.InterfaceC2164c, z5.InterfaceC2162a
    public B5.d a() {
        return f559b;
    }

    @Override // z5.InterfaceC2162a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public String e(C5.e decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        return decoder.k();
    }

    @Override // z5.InterfaceC2164c
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void d(C5.f encoder, String value) {
        kotlin.jvm.internal.m.f(encoder, "encoder");
        kotlin.jvm.internal.m.f(value, "value");
        encoder.r(value);
    }
}
