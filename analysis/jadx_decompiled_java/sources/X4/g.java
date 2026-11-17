package X4;

import S4.k;
import S4.v;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class g {
    public static final void a(Function2 function2, Object obj, e completion) {
        m.f(function2, "<this>");
        m.f(completion, "completion");
        e eVarC = Y4.b.c(Y4.b.a(function2, obj, completion));
        k.a aVar = k.f4417m;
        eVarC.resumeWith(k.a(v.f4429a));
    }
}
