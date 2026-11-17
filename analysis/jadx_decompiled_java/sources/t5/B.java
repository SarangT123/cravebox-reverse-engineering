package t5;

import S4.k;
import a.C0486a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class B {

    /* renamed from: a, reason: collision with root package name */
    private static final StackTraceElement f17370a = new C0486a().a();

    /* renamed from: b, reason: collision with root package name */
    private static final String f17371b;

    /* renamed from: c, reason: collision with root package name */
    private static final String f17372c;

    static {
        Object objA;
        Object objA2;
        try {
            k.a aVar = S4.k.f4417m;
            objA = S4.k.a(kotlin.coroutines.jvm.internal.a.class.getCanonicalName());
        } catch (Throwable th) {
            k.a aVar2 = S4.k.f4417m;
            objA = S4.k.a(S4.l.a(th));
        }
        if (S4.k.b(objA) != null) {
            objA = "kotlin.coroutines.jvm.internal.BaseContinuationImpl";
        }
        f17371b = (String) objA;
        try {
            objA2 = S4.k.a(B.class.getCanonicalName());
        } catch (Throwable th2) {
            k.a aVar3 = S4.k.f4417m;
            objA2 = S4.k.a(S4.l.a(th2));
        }
        if (S4.k.b(objA2) != null) {
            objA2 = "kotlinx.coroutines.internal.StackTraceRecoveryKt";
        }
        f17372c = (String) objA2;
    }

    public static final Throwable a(Throwable th) {
        return th;
    }
}
