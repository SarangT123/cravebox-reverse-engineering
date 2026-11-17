package H5;

import T4.AbstractC0390o;
import g5.InterfaceC1490a;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: e, reason: collision with root package name */
    public static final a f2332e = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Lazy f2333a;

    /* renamed from: b, reason: collision with root package name */
    private final G f2334b;

    /* renamed from: c, reason: collision with root package name */
    private final C0350i f2335c;

    /* renamed from: d, reason: collision with root package name */
    private final List f2336d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: H5.s$a$a, reason: collision with other inner class name */
        static final class C0051a extends kotlin.jvm.internal.n implements InterfaceC1490a {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ List f2337n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0051a(List list) {
                super(0);
                this.f2337n = list;
            }

            @Override // g5.InterfaceC1490a
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke() {
                return this.f2337n;
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        static final class b extends kotlin.jvm.internal.n implements InterfaceC1490a {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ List f2338n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(List list) {
                super(0);
                this.f2338n = list;
            }

            @Override // g5.InterfaceC1490a
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke() {
                return this.f2338n;
            }
        }

        private a() {
        }

        private final List c(Certificate[] certificateArr) {
            return certificateArr != null ? I5.c.t((Certificate[]) Arrays.copyOf(certificateArr, certificateArr.length)) : AbstractC0390o.i();
        }

        public final s a(G tlsVersion, C0350i cipherSuite, List peerCertificates, List localCertificates) {
            kotlin.jvm.internal.m.f(tlsVersion, "tlsVersion");
            kotlin.jvm.internal.m.f(cipherSuite, "cipherSuite");
            kotlin.jvm.internal.m.f(peerCertificates, "peerCertificates");
            kotlin.jvm.internal.m.f(localCertificates, "localCertificates");
            return new s(tlsVersion, cipherSuite, I5.c.R(localCertificates), new C0051a(I5.c.R(peerCertificates)));
        }

        public final s b(SSLSession handshake) throws IOException {
            List listI;
            kotlin.jvm.internal.m.f(handshake, "$this$handshake");
            String cipherSuite = handshake.getCipherSuite();
            if (cipherSuite == null) {
                throw new IllegalStateException("cipherSuite == null");
            }
            int iHashCode = cipherSuite.hashCode();
            if (iHashCode == 1019404634 ? cipherSuite.equals("TLS_NULL_WITH_NULL_NULL") : iHashCode == 1208658923 && cipherSuite.equals("SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == " + cipherSuite);
            }
            C0350i c0350iB = C0350i.f2263s1.b(cipherSuite);
            String protocol = handshake.getProtocol();
            if (protocol == null) {
                throw new IllegalStateException("tlsVersion == null");
            }
            if (kotlin.jvm.internal.m.b("NONE", protocol)) {
                throw new IOException("tlsVersion == NONE");
            }
            G gA = G.f2074t.a(protocol);
            try {
                listI = c(handshake.getPeerCertificates());
            } catch (SSLPeerUnverifiedException unused) {
                listI = AbstractC0390o.i();
            }
            return new s(gA, c0350iB, c(handshake.getLocalCertificates()), new b(listI));
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends kotlin.jvm.internal.n implements InterfaceC1490a {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ InterfaceC1490a f2339n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC1490a interfaceC1490a) {
            super(0);
            this.f2339n = interfaceC1490a;
        }

        @Override // g5.InterfaceC1490a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            try {
                return (List) this.f2339n.invoke();
            } catch (SSLPeerUnverifiedException unused) {
                return AbstractC0390o.i();
            }
        }
    }

    public s(G tlsVersion, C0350i cipherSuite, List localCertificates, InterfaceC1490a peerCertificatesFn) {
        kotlin.jvm.internal.m.f(tlsVersion, "tlsVersion");
        kotlin.jvm.internal.m.f(cipherSuite, "cipherSuite");
        kotlin.jvm.internal.m.f(localCertificates, "localCertificates");
        kotlin.jvm.internal.m.f(peerCertificatesFn, "peerCertificatesFn");
        this.f2334b = tlsVersion;
        this.f2335c = cipherSuite;
        this.f2336d = localCertificates;
        this.f2333a = S4.f.b(new b(peerCertificatesFn));
    }

    private final String b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        kotlin.jvm.internal.m.e(type, "type");
        return type;
    }

    public final C0350i a() {
        return this.f2335c;
    }

    public final List c() {
        return this.f2336d;
    }

    public final List d() {
        return (List) this.f2333a.getValue();
    }

    public final G e() {
        return this.f2334b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return sVar.f2334b == this.f2334b && kotlin.jvm.internal.m.b(sVar.f2335c, this.f2335c) && kotlin.jvm.internal.m.b(sVar.d(), d()) && kotlin.jvm.internal.m.b(sVar.f2336d, this.f2336d);
    }

    public int hashCode() {
        return ((((((527 + this.f2334b.hashCode()) * 31) + this.f2335c.hashCode()) * 31) + d().hashCode()) * 31) + this.f2336d.hashCode();
    }

    public String toString() {
        List listD = d();
        ArrayList arrayList = new ArrayList(AbstractC0390o.q(listD, 10));
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(b((Certificate) it.next()));
        }
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("Handshake{");
        sb.append("tlsVersion=");
        sb.append(this.f2334b);
        sb.append(' ');
        sb.append("cipherSuite=");
        sb.append(this.f2335c);
        sb.append(' ');
        sb.append("peerCertificates=");
        sb.append(string);
        sb.append(' ');
        sb.append("localCertificates=");
        List list = this.f2336d;
        ArrayList arrayList2 = new ArrayList(AbstractC0390o.q(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(b((Certificate) it2.next()));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }
}
