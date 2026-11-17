package q5;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.B;
import kotlinx.coroutines.internal.UndeliveredElementException;
import q5.k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class q extends e {

    /* renamed from: y, reason: collision with root package name */
    private final int f17069y;

    /* renamed from: z, reason: collision with root package name */
    private final EnumC1853a f17070z;

    public q(int i6, EnumC1853a enumC1853a, Function1 function1) {
        super(i6, function1);
        this.f17069y = i6;
        this.f17070z = enumC1853a;
        if (enumC1853a == EnumC1853a.f17010m) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + B.b(e.class).b() + " instead").toString());
        }
        if (i6 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i6 + " was specified").toString());
    }

    static /* synthetic */ Object d1(q qVar, Object obj, X4.e eVar) throws Throwable {
        UndeliveredElementException undeliveredElementExceptionC;
        Object objF1 = qVar.f1(obj, true);
        if (!(objF1 instanceof k.a)) {
            return S4.v.f4429a;
        }
        k.e(objF1);
        Function1 function1 = qVar.f17030n;
        if (function1 == null || (undeliveredElementExceptionC = t5.v.c(function1, obj, null, 2, null)) == null) {
            throw qVar.b0();
        }
        S4.a.a(undeliveredElementExceptionC, qVar.b0());
        throw undeliveredElementExceptionC;
    }

    private final Object e1(Object obj, boolean z6) {
        Function1 function1;
        UndeliveredElementException undeliveredElementExceptionC;
        Object objP = super.p(obj);
        if (k.i(objP) || k.h(objP)) {
            return objP;
        }
        if (!z6 || (function1 = this.f17030n) == null || (undeliveredElementExceptionC = t5.v.c(function1, obj, null, 2, null)) == null) {
            return k.f17059b.c(S4.v.f4429a);
        }
        throw undeliveredElementExceptionC;
    }

    private final Object f1(Object obj, boolean z6) {
        return this.f17070z == EnumC1853a.f17012o ? e1(obj, z6) : T0(obj);
    }

    @Override // q5.e, q5.v
    public Object a(Object obj, X4.e eVar) {
        return d1(this, obj, eVar);
    }

    @Override // q5.e, q5.v
    public Object p(Object obj) {
        return f1(obj, false);
    }

    @Override // q5.e
    protected boolean q0() {
        return this.f17070z == EnumC1853a.f17011n;
    }
}
