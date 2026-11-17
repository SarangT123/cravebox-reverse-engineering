package X4;

import X4.f;
import X4.i;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface i {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public static i b(i iVar, i context) {
            m.f(context, "context");
            return context == j.f5475m ? iVar : (i) context.j0(iVar, new Function2() { // from class: X4.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return i.a.c((i) obj, (i.b) obj2);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static i c(i acc, b element) {
            m.f(acc, "acc");
            m.f(element, "element");
            i iVarG0 = acc.g0(element.getKey());
            j jVar = j.f5475m;
            if (iVarG0 == jVar) {
                return element;
            }
            f.b bVar = f.f5473a;
            f fVar = (f) iVarG0.f(bVar);
            if (fVar == null) {
                return new d(iVarG0, element);
            }
            i iVarG02 = iVarG0.g0(bVar);
            return iVarG02 == jVar ? new d(element, fVar) : new d(new d(iVarG02, element), fVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface b extends i {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class a {
            public static Object a(b bVar, Object obj, Function2 operation) {
                m.f(operation, "operation");
                return operation.invoke(obj, bVar);
            }

            public static b b(b bVar, c key) {
                m.f(key, "key");
                if (!m.b(bVar.getKey(), key)) {
                    return null;
                }
                m.d(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                return bVar;
            }

            public static i c(b bVar, c key) {
                m.f(key, "key");
                return m.b(bVar.getKey(), key) ? j.f5475m : bVar;
            }

            public static i d(b bVar, i context) {
                m.f(context, "context");
                return a.b(bVar, context);
            }
        }

        @Override // X4.i
        b f(c cVar);

        c getKey();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface c {
    }

    i Z(i iVar);

    b f(c cVar);

    i g0(c cVar);

    Object j0(Object obj, Function2 function2);
}
