package J5;

import H5.B;
import H5.C0342a;
import H5.C0349h;
import H5.D;
import H5.F;
import H5.InterfaceC0343b;
import H5.o;
import H5.q;
import H5.u;
import T4.AbstractC0390o;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b implements InterfaceC0343b {

    /* renamed from: d, reason: collision with root package name */
    private final q f2770d;

    public b(q defaultDns) {
        m.f(defaultDns, "defaultDns");
        this.f2770d = defaultDns;
    }

    private final InetAddress b(Proxy proxy, u uVar, q qVar) {
        Proxy.Type type = proxy.type();
        if (type != null && a.f2769a[type.ordinal()] == 1) {
            return (InetAddress) AbstractC0390o.M(qVar.a(uVar.h()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        if (socketAddressAddress == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
        }
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        m.e(address, "(address() as InetSocketAddress).address");
        return address;
    }

    @Override // H5.InterfaceC0343b
    public B a(F f6, D response) {
        Proxy proxy;
        q qVarC;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        C0342a c0342aA;
        m.f(response, "response");
        List<C0349h> listD = response.D();
        B bP0 = response.p0();
        u uVarP = bP0.p();
        boolean z6 = response.F() == 407;
        if (f6 == null || (proxy = f6.b()) == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (C0349h c0349h : listD) {
            if (AbstractC1715h.w("Basic", c0349h.c(), true)) {
                if (f6 == null || (c0342aA = f6.a()) == null || (qVarC = c0342aA.c()) == null) {
                    qVarC = this.f2770d;
                }
                if (z6) {
                    SocketAddress socketAddressAddress = proxy.address();
                    if (socketAddressAddress == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
                    }
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    m.e(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, b(proxy, uVarP, qVarC), inetSocketAddress.getPort(), uVarP.p(), c0349h.b(), c0349h.c(), uVarP.r(), Authenticator.RequestorType.PROXY);
                } else {
                    String strH = uVarP.h();
                    m.e(proxy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(strH, b(proxy, uVarP, qVarC), uVarP.l(), uVarP.p(), c0349h.b(), c0349h.c(), uVarP.r(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z6 ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    m.e(userName, "auth.userName");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    m.e(password, "auth.password");
                    return bP0.m().e(str, o.a(userName, new String(password), c0349h.a())).b();
                }
            }
        }
        return null;
    }

    public /* synthetic */ b(q qVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? q.f2328a : qVar);
    }
}
