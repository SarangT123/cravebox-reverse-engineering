package y5;

import S4.k;
import S4.l;
import S4.v;
import X4.e;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.functions.Function1;
import o5.C1777n;
import o5.InterfaceC1773l;
import y2.AbstractC2124j;
import y2.C2116b;
import y2.InterfaceC2119e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements InterfaceC2119e {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ InterfaceC1773l f18176a;

        a(InterfaceC1773l interfaceC1773l) {
            this.f18176a = interfaceC1773l;
        }

        @Override // y2.InterfaceC2119e
        public final void a(AbstractC2124j abstractC2124j) {
            Exception excI = abstractC2124j.i();
            if (excI != null) {
                InterfaceC1773l interfaceC1773l = this.f18176a;
                k.a aVar = k.f4417m;
                interfaceC1773l.resumeWith(k.a(l.a(excI)));
            } else {
                if (abstractC2124j.l()) {
                    InterfaceC1773l.a.a(this.f18176a, null, 1, null);
                    return;
                }
                InterfaceC1773l interfaceC1773l2 = this.f18176a;
                k.a aVar2 = k.f4417m;
                interfaceC1773l2.resumeWith(k.a(abstractC2124j.j()));
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: y5.b$b, reason: collision with other inner class name */
    static final class C0280b implements Function1 {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ C2116b f18177m;

        C0280b(C2116b c2116b) {
            this.f18177m = c2116b;
        }

        public final void b(Throwable th) {
            this.f18177m.a();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object d(Object obj) {
            b((Throwable) obj);
            return v.f4429a;
        }
    }

    public static final Object a(AbstractC2124j abstractC2124j, e eVar) {
        return b(abstractC2124j, null, eVar);
    }

    private static final Object b(AbstractC2124j abstractC2124j, C2116b c2116b, e eVar) throws Exception {
        if (!abstractC2124j.m()) {
            C1777n c1777n = new C1777n(Y4.b.c(eVar), 1);
            c1777n.E();
            abstractC2124j.b(ExecutorC2136a.f18175m, new a(c1777n));
            if (c2116b != null) {
                c1777n.e(new C0280b(c2116b));
            }
            Object objY = c1777n.y();
            if (objY == Y4.b.e()) {
                h.c(eVar);
            }
            return objY;
        }
        Exception excI = abstractC2124j.i();
        if (excI != null) {
            throw excI;
        }
        if (!abstractC2124j.l()) {
            return abstractC2124j.j();
        }
        throw new CancellationException("Task " + abstractC2124j + " was cancelled normally.");
    }
}
