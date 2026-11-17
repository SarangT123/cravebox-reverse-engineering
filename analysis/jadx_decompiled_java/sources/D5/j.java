package D5;

import B5.c;
import z5.InterfaceC2163b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j implements InterfaceC2163b {

    /* renamed from: a, reason: collision with root package name */
    public static final j f525a = new j();

    /* renamed from: b, reason: collision with root package name */
    private static final B5.d f526b = new w("kotlin.Long", c.d.f195a);

    private j() {
    }

    @Override // z5.InterfaceC2163b, z5.InterfaceC2164c, z5.InterfaceC2162a
    public B5.d a() {
        return f526b;
    }

    @Override // z5.InterfaceC2164c
    public /* bridge */ /* synthetic */ void d(C5.f fVar, Object obj) {
        g(fVar, ((Number) obj).longValue());
    }

    @Override // z5.InterfaceC2162a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Long e(C5.e decoder) {
        kotlin.jvm.internal.m.f(decoder, "decoder");
        return Long.valueOf(decoder.m());
    }

    public void g(C5.f encoder, long j6) {
        kotlin.jvm.internal.m.f(encoder, "encoder");
        encoder.q(j6);
    }
}
