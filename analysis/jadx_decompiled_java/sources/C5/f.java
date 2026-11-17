package C5;

import kotlin.jvm.internal.m;
import z5.InterfaceC2164c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface f {
    d b(B5.d dVar);

    void c();

    void e(double d6);

    void f(boolean z6);

    void j(InterfaceC2164c interfaceC2164c, Object obj);

    void k();

    void n(int i6);

    d p(B5.d dVar, int i6);

    void q(long j6);

    void r(String str);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public static d a(f fVar, B5.d descriptor, int i6) {
            m.f(descriptor, "descriptor");
            return fVar.b(descriptor);
        }

        public static void c(f fVar, InterfaceC2164c serializer, Object obj) {
            m.f(serializer, "serializer");
            if (serializer.a().c()) {
                fVar.j(serializer, obj);
            } else if (obj == null) {
                fVar.c();
            } else {
                fVar.k();
                fVar.j(serializer, obj);
            }
        }

        public static void b(f fVar) {
        }
    }
}
