package H5;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class F {

    /* renamed from: a, reason: collision with root package name */
    private final C0342a f2065a;

    /* renamed from: b, reason: collision with root package name */
    private final Proxy f2066b;

    /* renamed from: c, reason: collision with root package name */
    private final InetSocketAddress f2067c;

    public F(C0342a address, Proxy proxy, InetSocketAddress socketAddress) {
        kotlin.jvm.internal.m.f(address, "address");
        kotlin.jvm.internal.m.f(proxy, "proxy");
        kotlin.jvm.internal.m.f(socketAddress, "socketAddress");
        this.f2065a = address;
        this.f2066b = proxy;
        this.f2067c = socketAddress;
    }

    public final C0342a a() {
        return this.f2065a;
    }

    public final Proxy b() {
        return this.f2066b;
    }

    public final boolean c() {
        return this.f2065a.k() != null && this.f2066b.type() == Proxy.Type.HTTP;
    }

    public final InetSocketAddress d() {
        return this.f2067c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof F)) {
            return false;
        }
        F f6 = (F) obj;
        return kotlin.jvm.internal.m.b(f6.f2065a, this.f2065a) && kotlin.jvm.internal.m.b(f6.f2066b, this.f2066b) && kotlin.jvm.internal.m.b(f6.f2067c, this.f2067c);
    }

    public int hashCode() {
        return ((((527 + this.f2065a.hashCode()) * 31) + this.f2066b.hashCode()) * 31) + this.f2067c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f2067c + '}';
    }
}
