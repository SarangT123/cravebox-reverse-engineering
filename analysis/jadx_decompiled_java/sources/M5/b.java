package M5;

import H5.l;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    private int f3246a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f3247b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f3248c;

    /* renamed from: d, reason: collision with root package name */
    private final List f3249d;

    public b(List connectionSpecs) {
        m.f(connectionSpecs, "connectionSpecs");
        this.f3249d = connectionSpecs;
    }

    private final boolean c(SSLSocket sSLSocket) {
        int size = this.f3249d.size();
        for (int i6 = this.f3246a; i6 < size; i6++) {
            if (((l) this.f3249d.get(i6)).e(sSLSocket)) {
                return true;
            }
        }
        return false;
    }

    public final l a(SSLSocket sslSocket) throws UnknownServiceException, CloneNotSupportedException {
        l lVar;
        m.f(sslSocket, "sslSocket");
        int i6 = this.f3246a;
        int size = this.f3249d.size();
        while (true) {
            if (i6 >= size) {
                lVar = null;
                break;
            }
            lVar = (l) this.f3249d.get(i6);
            if (lVar.e(sslSocket)) {
                this.f3246a = i6 + 1;
                break;
            }
            i6++;
        }
        if (lVar != null) {
            this.f3247b = c(sslSocket);
            lVar.c(sslSocket, this.f3248c);
            return lVar;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unable to find acceptable protocols. isFallback=");
        sb.append(this.f3248c);
        sb.append(',');
        sb.append(" modes=");
        sb.append(this.f3249d);
        sb.append(',');
        sb.append(" supported protocols=");
        String[] enabledProtocols = sslSocket.getEnabledProtocols();
        m.c(enabledProtocols);
        String string = Arrays.toString(enabledProtocols);
        m.e(string, "java.util.Arrays.toString(this)");
        sb.append(string);
        throw new UnknownServiceException(sb.toString());
    }

    public final boolean b(IOException e6) {
        m.f(e6, "e");
        this.f3248c = true;
        if (!this.f3247b || (e6 instanceof ProtocolException) || (e6 instanceof InterruptedIOException)) {
            return false;
        }
        return (((e6 instanceof SSLHandshakeException) && (e6.getCause() instanceof CertificateException)) || (e6 instanceof SSLPeerUnverifiedException) || !(e6 instanceof SSLException)) ? false : true;
    }
}
