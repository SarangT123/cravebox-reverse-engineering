package H5;

import T4.AbstractC0390o;
import W5.k;
import g5.InterfaceC1490a;
import java.security.Principal;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: H5.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0348g {

    /* renamed from: a, reason: collision with root package name */
    private final Set f2148a;

    /* renamed from: b, reason: collision with root package name */
    private final U5.c f2149b;

    /* renamed from: d, reason: collision with root package name */
    public static final b f2147d = new b(null);

    /* renamed from: c, reason: collision with root package name */
    public static final C0348g f2146c = new a().a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: H5.g$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List f2150a = new ArrayList();

        /* JADX WARN: Multi-variable type inference failed */
        public final C0348g a() {
            return new C0348g(AbstractC0390o.j0(this.f2150a), null, 2, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: H5.g$b */
    public static final class b {
        private b() {
        }

        public final String a(Certificate certificate) {
            kotlin.jvm.internal.m.f(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
            }
            return "sha256/" + b((X509Certificate) certificate).i();
        }

        public final W5.k b(X509Certificate sha256Hash) {
            kotlin.jvm.internal.m.f(sha256Hash, "$this$sha256Hash");
            k.a aVar = W5.k.f5304p;
            PublicKey publicKey = sha256Hash.getPublicKey();
            kotlin.jvm.internal.m.e(publicKey, "publicKey");
            byte[] encoded = publicKey.getEncoded();
            kotlin.jvm.internal.m.e(encoded, "publicKey.encoded");
            return k.a.j(aVar, encoded, 0, 0, 3, null).B();
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: H5.g$c */
    static final class c extends kotlin.jvm.internal.n implements InterfaceC1490a {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ List f2152o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ String f2153p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(List list, String str) {
            super(0);
            this.f2152o = list;
            this.f2153p = str;
        }

        @Override // g5.InterfaceC1490a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            List<Certificate> listA;
            U5.c cVarD = C0348g.this.d();
            if (cVarD == null || (listA = cVarD.a(this.f2152o, this.f2153p)) == null) {
                listA = this.f2152o;
            }
            ArrayList arrayList = new ArrayList(AbstractC0390o.q(listA, 10));
            for (Certificate certificate : listA) {
                if (certificate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
                arrayList.add((X509Certificate) certificate);
            }
            return arrayList;
        }
    }

    public C0348g(Set pins, U5.c cVar) {
        kotlin.jvm.internal.m.f(pins, "pins");
        this.f2148a = pins;
        this.f2149b = cVar;
    }

    public final void a(String hostname, List peerCertificates) {
        kotlin.jvm.internal.m.f(hostname, "hostname");
        kotlin.jvm.internal.m.f(peerCertificates, "peerCertificates");
        b(hostname, new c(peerCertificates, hostname));
    }

    public final void b(String hostname, InterfaceC1490a cleanedPeerCertificatesFn) throws SSLPeerUnverifiedException {
        kotlin.jvm.internal.m.f(hostname, "hostname");
        kotlin.jvm.internal.m.f(cleanedPeerCertificatesFn, "cleanedPeerCertificatesFn");
        List listC = c(hostname);
        if (listC.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) cleanedPeerCertificatesFn.invoke();
        for (X509Certificate x509Certificate : list) {
            Iterator it = listC.iterator();
            if (it.hasNext()) {
                androidx.appcompat.app.y.a(it.next());
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb.append("\n    ");
            sb.append(f2147d.a(x509Certificate2));
            sb.append(": ");
            Principal subjectDN = x509Certificate2.getSubjectDN();
            kotlin.jvm.internal.m.e(subjectDN, "element.subjectDN");
            sb.append(subjectDN.getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(hostname);
        sb.append(":");
        Iterator it2 = listC.iterator();
        while (it2.hasNext()) {
            androidx.appcompat.app.y.a(it2.next());
            sb.append("\n    ");
            sb.append((Object) null);
        }
        String string = sb.toString();
        kotlin.jvm.internal.m.e(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    public final List c(String hostname) {
        kotlin.jvm.internal.m.f(hostname, "hostname");
        Set set = this.f2148a;
        List listI = AbstractC0390o.i();
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            return listI;
        }
        androidx.appcompat.app.y.a(it.next());
        throw null;
    }

    public final U5.c d() {
        return this.f2149b;
    }

    public final C0348g e(U5.c certificateChainCleaner) {
        kotlin.jvm.internal.m.f(certificateChainCleaner, "certificateChainCleaner");
        return kotlin.jvm.internal.m.b(this.f2149b, certificateChainCleaner) ? this : new C0348g(this.f2148a, certificateChainCleaner);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0348g)) {
            return false;
        }
        C0348g c0348g = (C0348g) obj;
        return kotlin.jvm.internal.m.b(c0348g.f2148a, this.f2148a) && kotlin.jvm.internal.m.b(c0348g.f2149b, this.f2149b);
    }

    public int hashCode() {
        int iHashCode = (1517 + this.f2148a.hashCode()) * 41;
        U5.c cVar = this.f2149b;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    public /* synthetic */ C0348g(Set set, U5.c cVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(set, (i6 & 2) != 0 ? null : cVar);
    }
}
