package s5;

import X4.i;
import kotlin.jvm.functions.Function2;
import o5.t0;
import t5.y;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class q {
    public static final void b(final C1923n c1923n, X4.i iVar) {
        if (((Number) iVar.j0(0, new Function2() { // from class: s5.p
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(q.c(c1923n, ((Integer) obj).intValue(), (i.b) obj2));
            }
        })).intValue() == c1923n.f17305o) {
            return;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + c1923n.f17304n + ",\n\t\tbut emission happened in " + iVar + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int c(C1923n c1923n, int i6, i.b bVar) {
        i.c key = bVar.getKey();
        i.b bVarF = c1923n.f17304n.f(key);
        if (key != t0.f16820k) {
            return bVar != bVarF ? androidx.customview.widget.a.INVALID_ID : i6 + 1;
        }
        t0 t0Var = (t0) bVarF;
        kotlin.jvm.internal.m.d(bVar, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        t0 t0VarD = d((t0) bVar, t0Var);
        if (t0VarD == t0Var) {
            return t0Var == null ? i6 : i6 + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + t0VarD + ", expected child of " + t0Var + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }

    public static final t0 d(t0 t0Var, t0 t0Var2) {
        while (t0Var != null) {
            if (t0Var == t0Var2 || !(t0Var instanceof y)) {
                return t0Var;
            }
            t0Var = ((y) t0Var).X();
        }
        return null;
    }
}
