package l1;

import Z0.z;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f implements d {

    /* renamed from: a, reason: collision with root package name */
    private final int f16282a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f16283b;

    /* renamed from: c, reason: collision with root package name */
    private final d f16284c;

    /* renamed from: d, reason: collision with root package name */
    private final Integer f16285d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f16286e;

    public f(int i6, boolean z6, d dVar, Integer num, boolean z7) {
        this.f16282a = i6;
        this.f16283b = z6;
        this.f16284c = dVar;
        this.f16285d = num;
        this.f16286e = z7;
    }

    private final InterfaceC1656c a(U0.c cVar, boolean z6) {
        d dVar = this.f16284c;
        if (dVar != null) {
            return dVar.createImageTranscoder(cVar, z6);
        }
        return null;
    }

    private final InterfaceC1656c b(U0.c cVar, boolean z6) {
        Integer num = this.f16285d;
        if (num == null) {
            return null;
        }
        if (num != null && num.intValue() == 0) {
            return c(cVar, z6);
        }
        if (num == null || num.intValue() != 1) {
            throw new IllegalArgumentException("Invalid ImageTranscoderType");
        }
        return d(cVar, z6);
    }

    private final InterfaceC1656c c(U0.c cVar, boolean z6) {
        return com.facebook.imagepipeline.nativecode.f.a(this.f16282a, this.f16283b, this.f16286e).createImageTranscoder(cVar, z6);
    }

    private final InterfaceC1656c d(U0.c cVar, boolean z6) {
        InterfaceC1656c interfaceC1656cCreateImageTranscoder = new h(this.f16282a).createImageTranscoder(cVar, z6);
        m.e(interfaceC1656cCreateImageTranscoder, "createImageTranscoder(...)");
        return interfaceC1656cCreateImageTranscoder;
    }

    @Override // l1.d
    public InterfaceC1656c createImageTranscoder(U0.c imageFormat, boolean z6) {
        m.f(imageFormat, "imageFormat");
        InterfaceC1656c interfaceC1656cA = a(imageFormat, z6);
        if (interfaceC1656cA == null) {
            interfaceC1656cA = b(imageFormat, z6);
        }
        if (interfaceC1656cA == null && z.a()) {
            interfaceC1656cA = c(imageFormat, z6);
        }
        return interfaceC1656cA == null ? d(imageFormat, z6) : interfaceC1656cA;
    }
}
