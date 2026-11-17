package z1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: z1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2140a {

    /* renamed from: a, reason: collision with root package name */
    private static InterfaceC2141b f18187a;

    public static void a(InterfaceC2141b interfaceC2141b) {
        synchronized (AbstractC2140a.class) {
            try {
                if (f18187a != null) {
                    throw new IllegalStateException("Cannot re-initialize NativeLoader.");
                }
                f18187a = interfaceC2141b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void b(InterfaceC2141b interfaceC2141b) {
        if (c()) {
            return;
        }
        a(interfaceC2141b);
    }

    public static boolean c() {
        boolean z6;
        synchronized (AbstractC2140a.class) {
            z6 = f18187a != null;
        }
        return z6;
    }

    public static boolean d(String str) {
        return e(str, 0);
    }

    public static boolean e(String str, int i6) {
        InterfaceC2141b interfaceC2141b;
        synchronized (AbstractC2140a.class) {
            interfaceC2141b = f18187a;
            if (interfaceC2141b == null) {
                throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
            }
        }
        return interfaceC2141b.a(str, i6);
    }
}
