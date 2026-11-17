package X2;

import androidx.privacysandbox.ads.adservices.measurement.k;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.C2116b;
import y2.C2125k;
import y2.InterfaceC2117c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final Executor f5444a = new k();

    public static /* synthetic */ AbstractC2124j a(C2125k c2125k, AtomicBoolean atomicBoolean, C2116b c2116b, AbstractC2124j abstractC2124j) {
        if (abstractC2124j.n()) {
            c2125k.e(abstractC2124j.j());
        } else if (abstractC2124j.i() != null) {
            c2125k.d(abstractC2124j.i());
        } else if (atomicBoolean.getAndSet(true)) {
            c2116b.a();
        }
        return AbstractC2127m.e(null);
    }

    public static AbstractC2124j b(AbstractC2124j abstractC2124j, AbstractC2124j abstractC2124j2) {
        final C2116b c2116b = new C2116b();
        final C2125k c2125k = new C2125k(c2116b.b());
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        InterfaceC2117c interfaceC2117c = new InterfaceC2117c() { // from class: X2.a
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j3) {
                return b.a(c2125k, atomicBoolean, c2116b, abstractC2124j3);
            }
        };
        Executor executor = f5444a;
        abstractC2124j.h(executor, interfaceC2117c);
        abstractC2124j2.h(executor, interfaceC2117c);
        return c2125k.a();
    }
}
