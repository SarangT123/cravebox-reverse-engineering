package C5;

import kotlin.jvm.internal.m;
import z5.InterfaceC2162a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface c {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public static int a(c cVar, B5.d descriptor) {
            m.f(descriptor, "descriptor");
            return -1;
        }

        public static boolean b(c cVar) {
            return false;
        }

        public static /* synthetic */ Object c(c cVar, B5.d dVar, int i6, InterfaceC2162a interfaceC2162a, Object obj, int i7, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
            }
            if ((i7 & 8) != 0) {
                obj = null;
            }
            return cVar.i(dVar, i6, interfaceC2162a, obj);
        }
    }

    void a(B5.d dVar);

    int d(B5.d dVar);

    String e(B5.d dVar, int i6);

    int g(B5.d dVar, int i6);

    int h(B5.d dVar);

    Object i(B5.d dVar, int i6, InterfaceC2162a interfaceC2162a, Object obj);

    Object o(B5.d dVar, int i6, InterfaceC2162a interfaceC2162a, Object obj);

    boolean p();

    long q(B5.d dVar, int i6);
}
