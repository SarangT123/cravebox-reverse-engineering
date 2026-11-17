package W5;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* loaded from: classes.dex */
public abstract class s {
    public static final C a(File file) {
        return t.b(file);
    }

    public static final C b() {
        return u.a();
    }

    public static final i c(C c6) {
        return u.b(c6);
    }

    public static final j d(E e6) {
        return u.c(e6);
    }

    public static final boolean e(AssertionError assertionError) {
        return t.c(assertionError);
    }

    public static final C f(File file, boolean z6) {
        return t.d(file, z6);
    }

    public static final C g(OutputStream outputStream) {
        return t.e(outputStream);
    }

    public static final C h(Socket socket) {
        return t.f(socket);
    }

    public static final E j(File file) {
        return t.h(file);
    }

    public static final E k(InputStream inputStream) {
        return t.i(inputStream);
    }

    public static final E l(Socket socket) {
        return t.j(socket);
    }
}
