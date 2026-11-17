package p5;

import S4.v;
import X4.i;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import o5.InterfaceC1773l;
import o5.U;
import o5.Z;
import o5.v0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: p5.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1810d extends AbstractC1811e implements U {

    /* renamed from: o, reason: collision with root package name */
    private final Handler f16919o;

    /* renamed from: p, reason: collision with root package name */
    private final String f16920p;

    /* renamed from: q, reason: collision with root package name */
    private final boolean f16921q;

    /* renamed from: r, reason: collision with root package name */
    private final C1810d f16922r;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: p5.d$a */
    public static final class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ InterfaceC1773l f16923m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ C1810d f16924n;

        public a(InterfaceC1773l interfaceC1773l, C1810d c1810d) {
            this.f16923m = interfaceC1773l;
            this.f16924n = c1810d;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f16923m.o(this.f16924n, v.f4429a);
        }
    }

    private C1810d(Handler handler, String str, boolean z6) {
        super(null);
        this.f16919o = handler;
        this.f16920p = str;
        this.f16921q = z6;
        this.f16922r = z6 ? this : new C1810d(handler, str, true);
    }

    private final void D0(i iVar, Runnable runnable) {
        v0.c(iVar, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        Z.b().w0(iVar, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final v F0(C1810d c1810d, Runnable runnable, Throwable th) {
        c1810d.f16919o.removeCallbacks(runnable);
        return v.f4429a;
    }

    @Override // o5.C0
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public C1810d A0() {
        return this.f16922r;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1810d)) {
            return false;
        }
        C1810d c1810d = (C1810d) obj;
        return c1810d.f16919o == this.f16919o && c1810d.f16921q == this.f16921q;
    }

    public int hashCode() {
        return System.identityHashCode(this.f16919o) ^ (this.f16921q ? 1231 : 1237);
    }

    @Override // o5.U
    public void n0(long j6, InterfaceC1773l interfaceC1773l) {
        final a aVar = new a(interfaceC1773l, this);
        if (this.f16919o.postDelayed(aVar, j5.d.g(j6, 4611686018427387903L))) {
            interfaceC1773l.e(new Function1() { // from class: p5.c
                @Override // kotlin.jvm.functions.Function1
                public final Object d(Object obj) {
                    return C1810d.F0(this.f16917m, aVar, (Throwable) obj);
                }
            });
        } else {
            D0(interfaceC1773l.getContext(), aVar);
        }
    }

    @Override // o5.H
    public String toString() {
        String strB0 = B0();
        if (strB0 != null) {
            return strB0;
        }
        String string = this.f16920p;
        if (string == null) {
            string = this.f16919o.toString();
        }
        if (!this.f16921q) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // o5.H
    public void w0(i iVar, Runnable runnable) {
        if (this.f16919o.post(runnable)) {
            return;
        }
        D0(iVar, runnable);
    }

    @Override // o5.H
    public boolean x0(i iVar) {
        return (this.f16921q && m.b(Looper.myLooper(), this.f16919o.getLooper())) ? false : true;
    }

    public /* synthetic */ C1810d(Handler handler, String str, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(handler, (i6 & 2) != 0 ? null : str);
    }

    public C1810d(Handler handler, String str) {
        this(handler, str, false);
    }
}
