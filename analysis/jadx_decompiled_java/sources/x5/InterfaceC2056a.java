package x5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: x5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC2056a {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: x5.a$a, reason: collision with other inner class name */
    public static final class C0267a {
        public static /* synthetic */ boolean a(InterfaceC2056a interfaceC2056a, Object obj, int i6, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryLock");
            }
            if ((i6 & 1) != 0) {
                obj = null;
            }
            return interfaceC2056a.b(obj);
        }

        public static /* synthetic */ void b(InterfaceC2056a interfaceC2056a, Object obj, int i6, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unlock");
            }
            if ((i6 & 1) != 0) {
                obj = null;
            }
            interfaceC2056a.d(obj);
        }
    }

    Object a(Object obj, X4.e eVar);

    boolean b(Object obj);

    boolean c();

    void d(Object obj);
}
