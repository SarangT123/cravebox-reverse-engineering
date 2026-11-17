package W0;

import Z0.C0437a;
import h1.C1501E;
import h1.InterfaceC1512i;
import i1.f;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f5041a = new c();

    private c() {
    }

    public static final b a(C1501E poolFactory, f platformDecoder, C0437a closeableReferenceFactory) {
        m.f(poolFactory, "poolFactory");
        m.f(platformDecoder, "platformDecoder");
        m.f(closeableReferenceFactory, "closeableReferenceFactory");
        InterfaceC1512i interfaceC1512iB = poolFactory.b();
        m.e(interfaceC1512iB, "getBitmapPool(...)");
        return new a(interfaceC1512iB, closeableReferenceFactory);
    }
}
