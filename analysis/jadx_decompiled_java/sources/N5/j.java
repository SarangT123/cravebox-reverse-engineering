package N5;

import H5.B;
import H5.C;
import H5.D;
import H5.F;
import H5.u;
import H5.v;
import H5.z;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.views.image.ReactImageView;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.C1714g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j implements v {

    /* renamed from: b, reason: collision with root package name */
    public static final a f3457b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final z f3458a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public j(z client) {
        m.f(client, "client");
        this.f3458a = client;
    }

    private final B a(D d6, String str) {
        String strW;
        u uVarO;
        if (!this.f3458a.w() || (strW = D.W(d6, "Location", null, 2, null)) == null || (uVarO = d6.p0().p().o(strW)) == null) {
            return null;
        }
        if (!m.b(uVarO.p(), d6.p0().p().p()) && !this.f3458a.z()) {
            return null;
        }
        B.a aVarM = d6.p0().m();
        if (f.b(str)) {
            int iF = d6.F();
            f fVar = f.f3443a;
            boolean z6 = fVar.d(str) || iF == 308 || iF == 307;
            if (!fVar.c(str) || iF == 308 || iF == 307) {
                aVarM.g(str, z6 ? d6.p0().e() : null);
            } else {
                aVarM.g("GET", null);
            }
            if (!z6) {
                aVarM.i("Transfer-Encoding");
                aVarM.i("Content-Length");
                aVarM.i("Content-Type");
            }
        }
        if (!I5.c.g(d6.p0().p(), uVarO)) {
            aVarM.i("Authorization");
        }
        return aVarM.l(uVarO).b();
    }

    private final B b(D d6, M5.c cVar) throws ProtocolException {
        M5.f fVarH;
        F fA = (cVar == null || (fVarH = cVar.h()) == null) ? null : fVarH.A();
        int iF = d6.F();
        String strL = d6.p0().l();
        if (iF != 307 && iF != 308) {
            if (iF == 401) {
                return this.f3458a.j().a(fA, d6);
            }
            if (iF == 421) {
                C cE = d6.p0().e();
                if ((cE != null && cE.isOneShot()) || cVar == null || !cVar.k()) {
                    return null;
                }
                cVar.h().y();
                return d6.p0();
            }
            if (iF == 503) {
                D dI0 = d6.i0();
                if ((dI0 == null || dI0.F() != 503) && f(d6, ViewDefaults.NUMBER_OF_LINES) == 0) {
                    return d6.p0();
                }
                return null;
            }
            if (iF == 407) {
                m.c(fA);
                if (fA.b().type() == Proxy.Type.HTTP) {
                    return this.f3458a.M().a(fA, d6);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iF == 408) {
                if (!this.f3458a.P()) {
                    return null;
                }
                C cE2 = d6.p0().e();
                if (cE2 != null && cE2.isOneShot()) {
                    return null;
                }
                D dI02 = d6.i0();
                if ((dI02 == null || dI02.F() != 408) && f(d6, 0) <= 0) {
                    return d6.p0();
                }
                return null;
            }
            switch (iF) {
                case ReactImageView.REMOTE_IMAGE_FADE_DURATION_MS /* 300 */:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        return a(d6, strL);
    }

    private final boolean c(IOException iOException, boolean z6) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        return iOException instanceof InterruptedIOException ? (iOException instanceof SocketTimeoutException) && !z6 : (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private final boolean d(IOException iOException, M5.e eVar, B b6, boolean z6) {
        if (this.f3458a.P()) {
            return !(z6 && e(iOException, b6)) && c(iOException, z6) && eVar.A();
        }
        return false;
    }

    private final boolean e(IOException iOException, B b6) {
        C cE = b6.e();
        return (cE != null && cE.isOneShot()) || (iOException instanceof FileNotFoundException);
    }

    private final int f(D d6, int i6) throws NumberFormatException {
        String strW = D.W(d6, "Retry-After", null, 2, null);
        if (strW == null) {
            return i6;
        }
        if (!new C1714g("\\d+").a(strW)) {
            return ViewDefaults.NUMBER_OF_LINES;
        }
        Integer numValueOf = Integer.valueOf(strW);
        m.e(numValueOf, "Integer.valueOf(header)");
        return numValueOf.intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0040, code lost:
    
        r7 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
    
        r0 = r1.p();
        r6 = b(r7, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        if (r6 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
    
        if (r0 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        if (r0.l() == false) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0057, code lost:
    
        r1.C();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        r1.k(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005d, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005e, code lost:
    
        r0 = r6.e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        if (r0 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        if (r0.isOneShot() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        r1.k(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        return r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
    
        r0 = r7.t();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        if (r0 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0074, code lost:
    
        I5.c.j(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0077, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007b, code lost:
    
        if (r8 > 20) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0098, code lost:
    
        throw new java.net.ProtocolException("Too many follow-up requests: " + r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0026, code lost:
    
        if (r7 == null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        r0 = r0.h0().o(r7.h0().b(null).c()).c();
     */
    @Override // H5.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public H5.D intercept(H5.v.a r11) {
        /*
            r10 = this;
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.m.f(r11, r0)
            N5.g r11 = (N5.g) r11
            H5.B r0 = r11.i()
            M5.e r1 = r11.d()
            java.util.List r2 = T4.AbstractC0390o.i()
            r3 = 0
            r4 = 0
            r5 = 1
            r8 = r3
            r7 = r4
        L18:
            r6 = r5
        L19:
            r1.j(r0, r6)
            boolean r6 = r1.t()     // Catch: java.lang.Throwable -> L42
            if (r6 != 0) goto Lcf
            H5.D r0 = r11.a(r0)     // Catch: java.lang.Throwable -> L42 java.io.IOException -> L99 okhttp3.internal.connection.RouteException -> Lb2
            if (r7 == 0) goto L40
            H5.D$a r0 = r0.h0()     // Catch: java.lang.Throwable -> L42
            H5.D$a r6 = r7.h0()     // Catch: java.lang.Throwable -> L42
            H5.D$a r6 = r6.b(r4)     // Catch: java.lang.Throwable -> L42
            H5.D r6 = r6.c()     // Catch: java.lang.Throwable -> L42
            H5.D$a r0 = r0.o(r6)     // Catch: java.lang.Throwable -> L42
            H5.D r0 = r0.c()     // Catch: java.lang.Throwable -> L42
        L40:
            r7 = r0
            goto L45
        L42:
            r11 = move-exception
            goto Ld7
        L45:
            M5.c r0 = r1.p()     // Catch: java.lang.Throwable -> L42
            H5.B r6 = r10.b(r7, r0)     // Catch: java.lang.Throwable -> L42
            if (r6 != 0) goto L5e
            if (r0 == 0) goto L5a
            boolean r11 = r0.l()     // Catch: java.lang.Throwable -> L42
            if (r11 == 0) goto L5a
            r1.C()     // Catch: java.lang.Throwable -> L42
        L5a:
            r1.k(r3)
            return r7
        L5e:
            H5.C r0 = r6.e()     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L6e
            boolean r0 = r0.isOneShot()     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L6e
            r1.k(r3)
            return r7
        L6e:
            H5.E r0 = r7.t()     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L77
            I5.c.j(r0)     // Catch: java.lang.Throwable -> L42
        L77:
            int r8 = r8 + 1
            r0 = 20
            if (r8 > r0) goto L82
            r1.k(r5)
            r0 = r6
            goto L18
        L82:
            java.net.ProtocolException r11 = new java.net.ProtocolException     // Catch: java.lang.Throwable -> L42
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L42
            r0.<init>()     // Catch: java.lang.Throwable -> L42
            java.lang.String r2 = "Too many follow-up requests: "
            r0.append(r2)     // Catch: java.lang.Throwable -> L42
            r0.append(r8)     // Catch: java.lang.Throwable -> L42
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L42
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L42
            throw r11     // Catch: java.lang.Throwable -> L42
        L99:
            r6 = move-exception
            boolean r9 = r6 instanceof okhttp3.internal.http2.ConnectionShutdownException     // Catch: java.lang.Throwable -> L42
            r9 = r9 ^ r5
            boolean r9 = r10.d(r6, r1, r0, r9)     // Catch: java.lang.Throwable -> L42
            if (r9 == 0) goto Lad
            java.util.List r2 = T4.AbstractC0390o.Y(r2, r6)     // Catch: java.lang.Throwable -> L42
        La7:
            r1.k(r5)
            r6 = r3
            goto L19
        Lad:
            java.lang.Throwable r11 = I5.c.X(r6, r2)     // Catch: java.lang.Throwable -> L42
            throw r11     // Catch: java.lang.Throwable -> L42
        Lb2:
            r6 = move-exception
            java.io.IOException r9 = r6.c()     // Catch: java.lang.Throwable -> L42
            boolean r9 = r10.d(r9, r1, r0, r3)     // Catch: java.lang.Throwable -> L42
            if (r9 == 0) goto Lc6
            java.io.IOException r6 = r6.b()     // Catch: java.lang.Throwable -> L42
            java.util.List r2 = T4.AbstractC0390o.Y(r2, r6)     // Catch: java.lang.Throwable -> L42
            goto La7
        Lc6:
            java.io.IOException r11 = r6.b()     // Catch: java.lang.Throwable -> L42
            java.lang.Throwable r11 = I5.c.X(r11, r2)     // Catch: java.lang.Throwable -> L42
            throw r11     // Catch: java.lang.Throwable -> L42
        Lcf:
            java.io.IOException r11 = new java.io.IOException     // Catch: java.lang.Throwable -> L42
            java.lang.String r0 = "Canceled"
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L42
            throw r11     // Catch: java.lang.Throwable -> L42
        Ld7:
            r1.k(r5)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: N5.j.intercept(H5.v$a):H5.D");
    }
}
