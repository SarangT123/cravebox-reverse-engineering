package N;

import S4.v;
import androidx.concurrent.futures.c;
import com.google.common.util.concurrent.d;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.n;
import o5.S;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a extends n implements Function1 {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ c.a f3350n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ S f3351o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c.a aVar, S s6) {
            super(1);
            this.f3350n = aVar;
            this.f3351o = s6;
        }

        public final void b(Throwable th) {
            if (th == null) {
                this.f3350n.b(this.f3351o.k());
            } else if (th instanceof CancellationException) {
                this.f3350n.c();
            } else {
                this.f3350n.e(th);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object d(Object obj) {
            b((Throwable) obj);
            return v.f4429a;
        }
    }

    public static final d b(final S s6, final Object obj) {
        m.f(s6, "<this>");
        d dVarA = c.a(new c.InterfaceC0147c() { // from class: N.a
            @Override // androidx.concurrent.futures.c.InterfaceC0147c
            public final Object a(c.a aVar) {
                return b.d(s6, obj, aVar);
            }
        });
        m.e(dVarA, "getFuture { completer ->…      }\n        tag\n    }");
        return dVarA;
    }

    public static /* synthetic */ d c(S s6, Object obj, int i6, Object obj2) {
        if ((i6 & 1) != 0) {
            obj = "Deferred.asListenableFuture";
        }
        return b(s6, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object d(S this_asListenableFuture, Object obj, c.a completer) {
        m.f(this_asListenableFuture, "$this_asListenableFuture");
        m.f(completer, "completer");
        this_asListenableFuture.R(new a(completer, this_asListenableFuture));
        return obj;
    }
}
