package M5;

import H5.C0342a;
import H5.F;
import H5.InterfaceC0346e;
import H5.r;
import H5.u;
import T4.AbstractC0390o;
import g5.InterfaceC1490a;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: i, reason: collision with root package name */
    public static final a f3334i = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private List f3335a;

    /* renamed from: b, reason: collision with root package name */
    private int f3336b;

    /* renamed from: c, reason: collision with root package name */
    private List f3337c;

    /* renamed from: d, reason: collision with root package name */
    private final List f3338d;

    /* renamed from: e, reason: collision with root package name */
    private final C0342a f3339e;

    /* renamed from: f, reason: collision with root package name */
    private final i f3340f;

    /* renamed from: g, reason: collision with root package name */
    private final InterfaceC0346e f3341g;

    /* renamed from: h, reason: collision with root package name */
    private final r f3342h;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        public final String a(InetSocketAddress socketHost) {
            m.f(socketHost, "$this$socketHost");
            InetAddress address = socketHost.getAddress();
            if (address != null) {
                String hostAddress = address.getHostAddress();
                m.e(hostAddress, "address.hostAddress");
                return hostAddress;
            }
            String hostName = socketHost.getHostName();
            m.e(hostName, "hostName");
            return hostName;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private int f3343a;

        /* renamed from: b, reason: collision with root package name */
        private final List f3344b;

        public b(List routes) {
            m.f(routes, "routes");
            this.f3344b = routes;
        }

        public final List a() {
            return this.f3344b;
        }

        public final boolean b() {
            return this.f3343a < this.f3344b.size();
        }

        public final F c() {
            if (!b()) {
                throw new NoSuchElementException();
            }
            List list = this.f3344b;
            int i6 = this.f3343a;
            this.f3343a = i6 + 1;
            return (F) list.get(i6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c extends n implements InterfaceC1490a {

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ Proxy f3346o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ u f3347p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Proxy proxy, u uVar) {
            super(0);
            this.f3346o = proxy;
            this.f3347p = uVar;
        }

        @Override // g5.InterfaceC1490a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            Proxy proxy = this.f3346o;
            if (proxy != null) {
                return AbstractC0390o.d(proxy);
            }
            URI uriQ = this.f3347p.q();
            if (uriQ.getHost() == null) {
                return I5.c.t(Proxy.NO_PROXY);
            }
            List<Proxy> listSelect = j.this.f3339e.i().select(uriQ);
            return (listSelect == null || listSelect.isEmpty()) ? I5.c.t(Proxy.NO_PROXY) : I5.c.R(listSelect);
        }
    }

    public j(C0342a address, i routeDatabase, InterfaceC0346e call, r eventListener) {
        m.f(address, "address");
        m.f(routeDatabase, "routeDatabase");
        m.f(call, "call");
        m.f(eventListener, "eventListener");
        this.f3339e = address;
        this.f3340f = routeDatabase;
        this.f3341g = call;
        this.f3342h = eventListener;
        this.f3335a = AbstractC0390o.i();
        this.f3337c = AbstractC0390o.i();
        this.f3338d = new ArrayList();
        g(address.l(), address.g());
    }

    private final boolean c() {
        return this.f3336b < this.f3335a.size();
    }

    private final Proxy e() throws SocketException, UnknownHostException {
        if (c()) {
            List list = this.f3335a;
            int i6 = this.f3336b;
            this.f3336b = i6 + 1;
            Proxy proxy = (Proxy) list.get(i6);
            f(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.f3339e.l().h() + "; exhausted proxy configurations: " + this.f3335a);
    }

    private final void f(Proxy proxy) throws SocketException, UnknownHostException {
        String strH;
        int iL;
        ArrayList arrayList = new ArrayList();
        this.f3337c = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strH = this.f3339e.l().h();
            iL = this.f3339e.l().l();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                throw new IllegalArgumentException(("Proxy.address() is not an InetSocketAddress: " + socketAddressAddress.getClass()).toString());
            }
            InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
            strH = f3334i.a(inetSocketAddress);
            iL = inetSocketAddress.getPort();
        }
        if (1 > iL || 65535 < iL) {
            throw new SocketException("No route to " + strH + ':' + iL + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(strH, iL));
            return;
        }
        this.f3342h.n(this.f3341g, strH);
        List listA = this.f3339e.c().a(strH);
        if (listA.isEmpty()) {
            throw new UnknownHostException(this.f3339e.c() + " returned no addresses for " + strH);
        }
        this.f3342h.m(this.f3341g, strH, listA);
        Iterator it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(new InetSocketAddress((InetAddress) it.next(), iL));
        }
    }

    private final void g(u uVar, Proxy proxy) {
        c cVar = new c(proxy, uVar);
        this.f3342h.p(this.f3341g, uVar);
        List listInvoke = cVar.invoke();
        this.f3335a = listInvoke;
        this.f3336b = 0;
        this.f3342h.o(this.f3341g, uVar, listInvoke);
    }

    public final boolean b() {
        return c() || !this.f3338d.isEmpty();
    }

    public final b d() {
        if (!b()) {
            throw new NoSuchElementException();
        }
        ArrayList arrayList = new ArrayList();
        while (c()) {
            Proxy proxyE = e();
            Iterator it = this.f3337c.iterator();
            while (it.hasNext()) {
                F f6 = new F(this.f3339e, proxyE, (InetSocketAddress) it.next());
                if (this.f3340f.c(f6)) {
                    this.f3338d.add(f6);
                } else {
                    arrayList.add(f6);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            AbstractC0390o.t(arrayList, this.f3338d);
            this.f3338d.clear();
        }
        return new b(arrayList);
    }
}
