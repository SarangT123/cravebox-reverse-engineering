package D5;

import B5.c;
import z5.InterfaceC2163b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g implements InterfaceC2163b {

    /* renamed from: a, reason: collision with root package name */
    public static final g f522a = new g();

    /* renamed from: b, reason: collision with root package name */
    private static final B5.d f523b = new w("kotlin.Int", c.C0005c.f194a);

    private g() {
    }

    @Override // z5.InterfaceC2163b, z5.InterfaceC2164c, z5.InterfaceC2162a
    public B5.d a() {
        return f523b;
    }

    @Override // z5.InterfaceC2164c
    public /* bridge */ /* synthetic */ void d(C5.f fVar, Object obj) {
        g(fVar, ((Number) obj).intValue());
    }

    @Override // z5.InterfaceC2162a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Integer e(C5.e decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        return Integer.valueOf(decoder.f());
    }

    public void g(C5.f encoder, int i6) {
        kotlin.jvm.internal.m.f(encoder, "encoder");
        encoder.n(i6);
    }
}
