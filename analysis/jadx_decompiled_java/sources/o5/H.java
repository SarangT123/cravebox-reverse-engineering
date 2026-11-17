package o5;

import X4.f;
import X4.i;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o5.H;
import t5.AbstractC1946k;
import t5.C1942g;
import t5.C1945j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class H extends X4.a implements X4.f {

    /* renamed from: n, reason: collision with root package name */
    public static final a f16752n = new a(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a extends X4.b {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final H d(i.b bVar) {
            if (bVar instanceof H) {
                return (H) bVar;
            }
            return null;
        }

        private a() {
            super(X4.f.f5473a, new Function1() { // from class: o5.G
                @Override // kotlin.jvm.functions.Function1
                public final Object d(Object obj) {
                    return H.a.d((i.b) obj);
                }
            });
        }
    }

    public H() {
        super(X4.f.f5473a);
    }

    public static /* synthetic */ H z0(H h6, int i6, String str, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: limitedParallelism");
        }
        if ((i7 & 2) != 0) {
            str = null;
        }
        return h6.y0(i6, str);
    }

    @Override // X4.f
    public final X4.e M(X4.e eVar) {
        return new C1942g(this, eVar);
    }

    @Override // X4.a, X4.i.b, X4.i
    public i.b f(i.c cVar) {
        return f.a.a(this, cVar);
    }

    @Override // X4.a, X4.i
    public X4.i g0(i.c cVar) {
        return f.a.b(this, cVar);
    }

    @Override // X4.f
    public final void p0(X4.e eVar) {
        kotlin.jvm.internal.m.d(eVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        ((C1942g) eVar).t();
    }

    public String toString() {
        return O.a(this) + '@' + O.b(this);
    }

    public abstract void w0(X4.i iVar, Runnable runnable);

    public boolean x0(X4.i iVar) {
        return true;
    }

    public H y0(int i6, String str) {
        AbstractC1946k.a(i6);
        return new C1945j(this, i6, str);
    }
}
