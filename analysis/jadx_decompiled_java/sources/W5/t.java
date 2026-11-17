package W5;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import m5.AbstractC1715h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract /* synthetic */ class t {

    /* renamed from: a, reason: collision with root package name */
    private static final Logger f5325a = Logger.getLogger("okio.Okio");

    public static final C b(File file) {
        kotlin.jvm.internal.m.f(file, "<this>");
        return s.g(new FileOutputStream(file, true));
    }

    public static final boolean c(AssertionError assertionError) {
        kotlin.jvm.internal.m.f(assertionError, "<this>");
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? AbstractC1715h.N(message, "getsockname failed", false, 2, null) : false) {
                return true;
            }
        }
        return false;
    }

    public static final C d(File file, boolean z6) {
        kotlin.jvm.internal.m.f(file, "<this>");
        return s.g(new FileOutputStream(file, z6));
    }

    public static final C e(OutputStream outputStream) {
        kotlin.jvm.internal.m.f(outputStream, "<this>");
        return new w(outputStream, new F());
    }

    public static final C f(Socket socket) throws IOException {
        kotlin.jvm.internal.m.f(socket, "<this>");
        D d6 = new D(socket);
        OutputStream outputStream = socket.getOutputStream();
        kotlin.jvm.internal.m.e(outputStream, "getOutputStream()");
        return d6.z(new w(outputStream, d6));
    }

    public static /* synthetic */ C g(File file, boolean z6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z6 = false;
        }
        return s.f(file, z6);
    }

    public static final E h(File file) {
        kotlin.jvm.internal.m.f(file, "<this>");
        return new r(new FileInputStream(file), F.f5268e);
    }

    public static final E i(InputStream inputStream) {
        kotlin.jvm.internal.m.f(inputStream, "<this>");
        return new r(inputStream, new F());
    }

    public static final E j(Socket socket) throws IOException {
        kotlin.jvm.internal.m.f(socket, "<this>");
        D d6 = new D(socket);
        InputStream inputStream = socket.getInputStream();
        kotlin.jvm.internal.m.e(inputStream, "getInputStream()");
        return d6.A(new r(inputStream, d6));
    }
}
