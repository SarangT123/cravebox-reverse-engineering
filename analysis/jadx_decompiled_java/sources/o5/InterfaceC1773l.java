package o5;

import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: o5.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1773l extends X4.e {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: o5.l$a */
    public static final class a {
        public static /* synthetic */ boolean a(InterfaceC1773l interfaceC1773l, Throwable th, int i6, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i6 & 1) != 0) {
                th = null;
            }
            return interfaceC1773l.m(th);
        }
    }

    void e(Function1 function1);

    void j(Object obj, g5.o oVar);

    Object l(Object obj, Object obj2, g5.o oVar);

    boolean m(Throwable th);

    void o(H h6, Object obj);

    void q(Object obj);
}
