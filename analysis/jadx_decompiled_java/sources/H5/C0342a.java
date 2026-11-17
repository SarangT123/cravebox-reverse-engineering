package H5;

import H5.u;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: H5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0342a {

    /* renamed from: a, reason: collision with root package name */
    private final u f2076a;

    /* renamed from: b, reason: collision with root package name */
    private final List f2077b;

    /* renamed from: c, reason: collision with root package name */
    private final List f2078c;

    /* renamed from: d, reason: collision with root package name */
    private final q f2079d;

    /* renamed from: e, reason: collision with root package name */
    private final SocketFactory f2080e;

    /* renamed from: f, reason: collision with root package name */
    private final SSLSocketFactory f2081f;

    /* renamed from: g, reason: collision with root package name */
    private final HostnameVerifier f2082g;

    /* renamed from: h, reason: collision with root package name */
    private final C0348g f2083h;

    /* renamed from: i, reason: collision with root package name */
    private final InterfaceC0343b f2084i;

    /* renamed from: j, reason: collision with root package name */
    private final Proxy f2085j;

    /* renamed from: k, reason: collision with root package name */
    private final ProxySelector f2086k;

    public C0342a(String uriHost, int i6, q dns, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, C0348g c0348g, InterfaceC0343b proxyAuthenticator, Proxy proxy, List protocols, List connectionSpecs, ProxySelector proxySelector) {
        kotlin.jvm.internal.m.f(uriHost, "uriHost");
        kotlin.jvm.internal.m.f(dns, "dns");
        kotlin.jvm.internal.m.f(socketFactory, "socketFactory");
        kotlin.jvm.internal.m.f(proxyAuthenticator, "proxyAuthenticator");
        kotlin.jvm.internal.m.f(protocols, "protocols");
        kotlin.jvm.internal.m.f(connectionSpecs, "connectionSpecs");
        kotlin.jvm.internal.m.f(proxySelector, "proxySelector");
        this.f2079d = dns;
        this.f2080e = socketFactory;
        this.f2081f = sSLSocketFactory;
        this.f2082g = hostnameVerifier;
        this.f2083h = c0348g;
        this.f2084i = proxyAuthenticator;
        this.f2085j = proxy;
        this.f2086k = proxySelector;
        this.f2076a = new u.a().o(sSLSocketFactory != null ? "https" : "http").e(uriHost).k(i6).a();
        this.f2077b = I5.c.R(protocols);
        this.f2078c = I5.c.R(connectionSpecs);
    }

    public final C0348g a() {
        return this.f2083h;
    }

    public final List b() {
        return this.f2078c;
    }

    public final q c() {
        return this.f2079d;
    }

    public final boolean d(C0342a that) {
        kotlin.jvm.internal.m.f(that, "that");
        return kotlin.jvm.internal.m.b(this.f2079d, that.f2079d) && kotlin.jvm.internal.m.b(this.f2084i, that.f2084i) && kotlin.jvm.internal.m.b(this.f2077b, that.f2077b) && kotlin.jvm.internal.m.b(this.f2078c, that.f2078c) && kotlin.jvm.internal.m.b(this.f2086k, that.f2086k) && kotlin.jvm.internal.m.b(this.f2085j, that.f2085j) && kotlin.jvm.internal.m.b(this.f2081f, that.f2081f) && kotlin.jvm.internal.m.b(this.f2082g, that.f2082g) && kotlin.jvm.internal.m.b(this.f2083h, that.f2083h) && this.f2076a.l() == that.f2076a.l();
    }

    public final HostnameVerifier e() {
        return this.f2082g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C0342a)) {
            return false;
        }
        C0342a c0342a = (C0342a) obj;
        return kotlin.jvm.internal.m.b(this.f2076a, c0342a.f2076a) && d(c0342a);
    }

    public final List f() {
        return this.f2077b;
    }

    public final Proxy g() {
        return this.f2085j;
    }

    public final InterfaceC0343b h() {
        return this.f2084i;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.f2076a.hashCode()) * 31) + this.f2079d.hashCode()) * 31) + this.f2084i.hashCode()) * 31) + this.f2077b.hashCode()) * 31) + this.f2078c.hashCode()) * 31) + this.f2086k.hashCode()) * 31) + Objects.hashCode(this.f2085j)) * 31) + Objects.hashCode(this.f2081f)) * 31) + Objects.hashCode(this.f2082g)) * 31) + Objects.hashCode(this.f2083h);
    }

    public final ProxySelector i() {
        return this.f2086k;
    }

    public final SocketFactory j() {
        return this.f2080e;
    }

    public final SSLSocketFactory k() {
        return this.f2081f;
    }

    public final u l() {
        return this.f2076a;
    }

    public String toString() {
        StringBuilder sb;
        Object obj;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Address{");
        sb2.append(this.f2076a.h());
        sb2.append(':');
        sb2.append(this.f2076a.l());
        sb2.append(", ");
        if (this.f2085j != null) {
            sb = new StringBuilder();
            sb.append("proxy=");
            obj = this.f2085j;
        } else {
            sb = new StringBuilder();
            sb.append("proxySelector=");
            obj = this.f2086k;
        }
        sb.append(obj);
        sb2.append(sb.toString());
        sb2.append("}");
        return sb2.toString();
    }
}
