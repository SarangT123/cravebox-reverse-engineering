package W5;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class D extends C0430f {

    /* renamed from: o, reason: collision with root package name */
    private final Socket f5266o;

    public D(Socket socket) {
        kotlin.jvm.internal.m.f(socket, "socket");
        this.f5266o = socket;
    }

    @Override // W5.C0430f
    protected void B() throws IOException {
        try {
            this.f5266o.close();
        } catch (AssertionError e6) {
            if (!s.e(e6)) {
                throw e6;
            }
            t.f5325a.log(Level.WARNING, "Failed to close timed out socket " + this.f5266o, (Throwable) e6);
        } catch (Exception e7) {
            t.f5325a.log(Level.WARNING, "Failed to close timed out socket " + this.f5266o, (Throwable) e7);
        }
    }

    @Override // W5.C0430f
    protected IOException x(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }
}
