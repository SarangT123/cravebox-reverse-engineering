package c2;

import Z1.C0460b;
import Z1.C0462d;
import Z1.C0469k;
import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0720c {

    /* renamed from: A, reason: collision with root package name */
    private boolean f9590A;

    /* renamed from: B, reason: collision with root package name */
    private volatile f0 f9591B;

    /* renamed from: C, reason: collision with root package name */
    protected AtomicInteger f9592C;

    /* renamed from: a, reason: collision with root package name */
    private int f9593a;

    /* renamed from: b, reason: collision with root package name */
    private long f9594b;

    /* renamed from: c, reason: collision with root package name */
    private long f9595c;

    /* renamed from: d, reason: collision with root package name */
    private int f9596d;

    /* renamed from: e, reason: collision with root package name */
    private long f9597e;

    /* renamed from: f, reason: collision with root package name */
    private volatile String f9598f;

    /* renamed from: g, reason: collision with root package name */
    o0 f9599g;

    /* renamed from: h, reason: collision with root package name */
    private final Context f9600h;

    /* renamed from: i, reason: collision with root package name */
    private final Looper f9601i;

    /* renamed from: j, reason: collision with root package name */
    private final AbstractC0725h f9602j;

    /* renamed from: k, reason: collision with root package name */
    private final C0469k f9603k;

    /* renamed from: l, reason: collision with root package name */
    final Handler f9604l;

    /* renamed from: m, reason: collision with root package name */
    private final Object f9605m;

    /* renamed from: n, reason: collision with root package name */
    private final Object f9606n;

    /* renamed from: o, reason: collision with root package name */
    private InterfaceC0729l f9607o;

    /* renamed from: p, reason: collision with root package name */
    protected InterfaceC0196c f9608p;

    /* renamed from: q, reason: collision with root package name */
    private IInterface f9609q;

    /* renamed from: r, reason: collision with root package name */
    private final ArrayList f9610r;

    /* renamed from: s, reason: collision with root package name */
    private c0 f9611s;

    /* renamed from: t, reason: collision with root package name */
    private int f9612t;

    /* renamed from: u, reason: collision with root package name */
    private final a f9613u;

    /* renamed from: v, reason: collision with root package name */
    private final b f9614v;

    /* renamed from: w, reason: collision with root package name */
    private final int f9615w;

    /* renamed from: x, reason: collision with root package name */
    private final String f9616x;

    /* renamed from: y, reason: collision with root package name */
    private volatile String f9617y;

    /* renamed from: z, reason: collision with root package name */
    private C0460b f9618z;

    /* renamed from: E, reason: collision with root package name */
    private static final C0462d[] f9589E = new C0462d[0];

    /* renamed from: D, reason: collision with root package name */
    public static final String[] f9588D = {"service_esmobile", "service_googleme"};

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: c2.c$a */
    public interface a {
        void g(int i6);

        void h(Bundle bundle);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: c2.c$b */
    public interface b {
        void a(C0460b c0460b);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: c2.c$c, reason: collision with other inner class name */
    public interface InterfaceC0196c {
        void a(C0460b c0460b);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: c2.c$d */
    protected class d implements InterfaceC0196c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC0720c f9619a;

        public d(AbstractC0720c abstractC0720c) {
            Objects.requireNonNull(abstractC0720c);
            this.f9619a = abstractC0720c;
        }

        @Override // c2.AbstractC0720c.InterfaceC0196c
        public final void a(C0460b c0460b) {
            if (c0460b.m()) {
                AbstractC0720c abstractC0720c = this.f9619a;
                abstractC0720c.b(null, abstractC0720c.C());
            } else {
                AbstractC0720c abstractC0720c2 = this.f9619a;
                if (abstractC0720c2.e0() != null) {
                    abstractC0720c2.e0().a(c0460b);
                }
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: c2.c$e */
    public interface e {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected AbstractC0720c(Context context, Looper looper, int i6, a aVar, b bVar, String str) {
        AbstractC0725h abstractC0725hA = AbstractC0725h.a(context);
        C0469k c0469kF = C0469k.f();
        AbstractC0733p.l(aVar);
        AbstractC0733p.l(bVar);
        this(context, looper, abstractC0725hA, c0469kF, i6, aVar, bVar, str);
    }

    private final void i0(int i6, IInterface iInterface) {
        o0 o0Var;
        AbstractC0733p.a((i6 == 4) == (iInterface != null));
        synchronized (this.f9605m) {
            try {
                this.f9612t = i6;
                this.f9609q = iInterface;
                Bundle bundle = null;
                if (i6 == 1) {
                    c0 c0Var = this.f9611s;
                    if (c0Var != null) {
                        AbstractC0725h abstractC0725h = this.f9602j;
                        String strA = this.f9599g.a();
                        AbstractC0733p.l(strA);
                        abstractC0725h.d(strA, this.f9599g.b(), 4225, c0Var, T(), this.f9599g.c());
                        this.f9611s = null;
                    }
                } else if (i6 == 2 || i6 == 3) {
                    c0 c0Var2 = this.f9611s;
                    if (c0Var2 != null && (o0Var = this.f9599g) != null) {
                        String strA2 = o0Var.a();
                        String strB = o0Var.b();
                        StringBuilder sb = new StringBuilder(String.valueOf(strA2).length() + 70 + String.valueOf(strB).length());
                        sb.append("Calling connect() while still connected, missing disconnect() for ");
                        sb.append(strA2);
                        sb.append(" on ");
                        sb.append(strB);
                        Log.e("GmsClient", sb.toString());
                        AbstractC0725h abstractC0725h2 = this.f9602j;
                        String strA3 = this.f9599g.a();
                        AbstractC0733p.l(strA3);
                        abstractC0725h2.d(strA3, this.f9599g.b(), 4225, c0Var2, T(), this.f9599g.c());
                        this.f9592C.incrementAndGet();
                    }
                    c0 c0Var3 = new c0(this, this.f9592C.get());
                    this.f9611s = c0Var3;
                    o0 o0Var2 = (this.f9612t != 3 || B() == null) ? new o0(G(), F(), false, 4225, I()) : new o0(y().getPackageName(), B(), true, 4225, false);
                    this.f9599g = o0Var2;
                    if (o0Var2.c() && l() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f9599g.a())));
                    }
                    AbstractC0725h abstractC0725h3 = this.f9602j;
                    String strA4 = this.f9599g.a();
                    AbstractC0733p.l(strA4);
                    C0460b c0460bC = abstractC0725h3.c(new j0(strA4, this.f9599g.b(), 4225, this.f9599g.c()), c0Var3, T(), w());
                    if (!c0460bC.m()) {
                        String strA5 = this.f9599g.a();
                        String strB2 = this.f9599g.b();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strA5).length() + 34 + String.valueOf(strB2).length());
                        sb2.append("unable to connect to service: ");
                        sb2.append(strA5);
                        sb2.append(" on ");
                        sb2.append(strB2);
                        Log.w("GmsClient", sb2.toString());
                        int iE = c0460bC.e() == -1 ? 16 : c0460bC.e();
                        if (c0460bC.i() != null) {
                            bundle = new Bundle();
                            bundle.putParcelable("pendingIntent", c0460bC.i());
                        }
                        U(iE, bundle, this.f9592C.get());
                    }
                } else if (i6 == 4) {
                    AbstractC0733p.l(iInterface);
                    K(iInterface);
                }
            } finally {
            }
        }
    }

    protected Bundle A() {
        return new Bundle();
    }

    protected String B() {
        return null;
    }

    protected Set C() {
        return Collections.EMPTY_SET;
    }

    public final IInterface D() {
        IInterface iInterface;
        synchronized (this.f9605m) {
            try {
                if (this.f9612t == 5) {
                    throw new DeadObjectException();
                }
                r();
                iInterface = this.f9609q;
                AbstractC0733p.m(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    protected abstract String E();

    protected abstract String F();

    protected String G() {
        return "com.google.android.gms";
    }

    public C0722e H() {
        f0 f0Var = this.f9591B;
        if (f0Var == null) {
            return null;
        }
        return f0Var.f9665p;
    }

    protected boolean I() {
        return l() >= 211700000;
    }

    public boolean J() {
        return this.f9591B != null;
    }

    protected void K(IInterface iInterface) {
        this.f9595c = System.currentTimeMillis();
    }

    protected void L(C0460b c0460b) {
        this.f9596d = c0460b.e();
        this.f9597e = System.currentTimeMillis();
    }

    protected void M(int i6) {
        this.f9593a = i6;
        this.f9594b = System.currentTimeMillis();
    }

    protected void N(int i6, IBinder iBinder, Bundle bundle, int i7) {
        d0 d0Var = new d0(this, i6, iBinder, bundle);
        Handler handler = this.f9604l;
        handler.sendMessage(handler.obtainMessage(1, i7, -1, d0Var));
    }

    public boolean O() {
        return false;
    }

    public void P(String str) {
        this.f9617y = str;
    }

    public void Q(int i6) {
        int i7 = this.f9592C.get();
        Handler handler = this.f9604l;
        handler.sendMessage(handler.obtainMessage(6, i7, i6));
    }

    protected void R(InterfaceC0196c interfaceC0196c, int i6, PendingIntent pendingIntent) {
        AbstractC0733p.m(interfaceC0196c, "Connection progress callbacks cannot be null.");
        this.f9608p = interfaceC0196c;
        int i7 = this.f9592C.get();
        Handler handler = this.f9604l;
        handler.sendMessage(handler.obtainMessage(3, i7, i6, pendingIntent));
    }

    public boolean S() {
        return false;
    }

    protected final String T() {
        String str = this.f9616x;
        return str == null ? this.f9600h.getClass().getName() : str;
    }

    protected final void U(int i6, Bundle bundle, int i7) {
        e0 e0Var = new e0(this, i6, bundle);
        Handler handler = this.f9604l;
        handler.sendMessage(handler.obtainMessage(7, i7, -1, e0Var));
    }

    final /* synthetic */ void V(f0 f0Var) {
        this.f9591B = f0Var;
        if (S()) {
            C0722e c0722e = f0Var.f9665p;
            C0734q.b().c(c0722e == null ? null : c0722e.m());
        }
    }

    final /* synthetic */ void W(int i6, IInterface iInterface) {
        i0(i6, null);
    }

    final /* synthetic */ boolean X(int i6, int i7, IInterface iInterface) {
        synchronized (this.f9605m) {
            try {
                if (this.f9612t != i6) {
                    return false;
                }
                i0(i7, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ void Y(int i6) {
        int i7;
        int i8;
        synchronized (this.f9605m) {
            i7 = this.f9612t;
        }
        if (i7 == 3) {
            this.f9590A = true;
            i8 = 5;
        } else {
            i8 = 4;
        }
        Handler handler = this.f9604l;
        handler.sendMessage(handler.obtainMessage(i8, this.f9592C.get(), 16));
    }

    final /* synthetic */ boolean Z() throws ClassNotFoundException {
        if (this.f9590A || TextUtils.isEmpty(E()) || TextUtils.isEmpty(B())) {
            return false;
        }
        try {
            Class.forName(E());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public void a(e eVar) {
        eVar.a();
    }

    final /* synthetic */ Object a0() {
        return this.f9606n;
    }

    public void b(InterfaceC0727j interfaceC0727j, Set set) {
        Bundle bundleA = A();
        String str = Build.VERSION.SDK_INT < 31 ? this.f9617y : this.f9617y;
        int i6 = this.f9615w;
        int i7 = C0469k.f6040a;
        Scope[] scopeArr = C0723f.f9646A;
        Bundle bundle = new Bundle();
        C0462d[] c0462dArr = C0723f.f9647B;
        C0723f c0723f = new C0723f(6, i6, i7, null, null, scopeArr, bundle, null, c0462dArr, c0462dArr, true, 0, false, str);
        c0723f.f9651p = this.f9600h.getPackageName();
        c0723f.f9654s = bundleA;
        if (set != null) {
            c0723f.f9653r = (Scope[]) set.toArray(new Scope[0]);
        }
        if (o()) {
            Account accountU = u();
            if (accountU == null) {
                accountU = new Account("<<default account>>", "com.google");
            }
            c0723f.f9655t = accountU;
            if (interfaceC0727j != null) {
                c0723f.f9652q = interfaceC0727j.asBinder();
            }
        } else if (O()) {
            c0723f.f9655t = u();
        }
        c0723f.f9656u = f9589E;
        c0723f.f9657v = v();
        if (S()) {
            c0723f.f9660y = true;
        }
        try {
            synchronized (this.f9606n) {
                try {
                    InterfaceC0729l interfaceC0729l = this.f9607o;
                    if (interfaceC0729l != null) {
                        interfaceC0729l.z(new b0(this, this.f9592C.get()), c0723f);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } finally {
                }
            }
        } catch (DeadObjectException e6) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e6);
            Q(3);
        } catch (RemoteException e7) {
            e = e7;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            N(8, null, null, this.f9592C.get());
        } catch (SecurityException e8) {
            throw e8;
        } catch (RuntimeException e9) {
            e = e9;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            N(8, null, null, this.f9592C.get());
        }
    }

    final /* synthetic */ void b0(InterfaceC0729l interfaceC0729l) {
        this.f9607o = interfaceC0729l;
    }

    final /* synthetic */ ArrayList c0() {
        return this.f9610r;
    }

    public void d(String str) {
        this.f9598f = str;
        g();
    }

    final /* synthetic */ a d0() {
        return this.f9613u;
    }

    public boolean e() {
        boolean z6;
        synchronized (this.f9605m) {
            int i6 = this.f9612t;
            z6 = true;
            if (i6 != 2 && i6 != 3) {
                z6 = false;
            }
        }
        return z6;
    }

    final /* synthetic */ b e0() {
        return this.f9614v;
    }

    public String f() {
        o0 o0Var;
        if (!h() || (o0Var = this.f9599g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return o0Var.b();
    }

    final /* synthetic */ C0460b f0() {
        return this.f9618z;
    }

    public void g() {
        this.f9592C.incrementAndGet();
        ArrayList arrayList = this.f9610r;
        synchronized (arrayList) {
            try {
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    ((a0) arrayList.get(i6)).d();
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f9606n) {
            this.f9607o = null;
        }
        i0(1, null);
    }

    final /* synthetic */ void g0(C0460b c0460b) {
        this.f9618z = c0460b;
    }

    public boolean h() {
        boolean z6;
        synchronized (this.f9605m) {
            z6 = this.f9612t == 4;
        }
        return z6;
    }

    final /* synthetic */ boolean h0() {
        return this.f9590A;
    }

    public boolean j() {
        return true;
    }

    public void k(InterfaceC0196c interfaceC0196c) {
        AbstractC0733p.m(interfaceC0196c, "Connection progress callbacks cannot be null.");
        this.f9608p = interfaceC0196c;
        i0(2, null);
    }

    public abstract int l();

    public final C0462d[] m() {
        f0 f0Var = this.f9591B;
        if (f0Var == null) {
            return null;
        }
        return f0Var.f9663n;
    }

    public String n() {
        return this.f9598f;
    }

    public boolean o() {
        return false;
    }

    public void q() {
        int iH = this.f9603k.h(this.f9600h, l());
        if (iH == 0) {
            k(new d(this));
        } else {
            i0(1, null);
            R(new d(this), iH, null);
        }
    }

    protected final void r() {
        if (!h()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    protected abstract IInterface s(IBinder iBinder);

    protected boolean t() {
        return false;
    }

    public Account u() {
        return null;
    }

    public C0462d[] v() {
        return f9589E;
    }

    protected Executor w() {
        return null;
    }

    public Bundle x() {
        return null;
    }

    public final Context y() {
        return this.f9600h;
    }

    public int z() {
        return this.f9615w;
    }

    protected AbstractC0720c(Context context, Looper looper, AbstractC0725h abstractC0725h, C0469k c0469k, int i6, a aVar, b bVar, String str) {
        this.f9598f = null;
        this.f9605m = new Object();
        this.f9606n = new Object();
        this.f9610r = new ArrayList();
        this.f9612t = 1;
        this.f9618z = null;
        this.f9590A = false;
        this.f9591B = null;
        this.f9592C = new AtomicInteger(0);
        AbstractC0733p.m(context, "Context must not be null");
        this.f9600h = context;
        AbstractC0733p.m(looper, "Looper must not be null");
        this.f9601i = looper;
        AbstractC0733p.m(abstractC0725h, "Supervisor must not be null");
        this.f9602j = abstractC0725h;
        AbstractC0733p.m(c0469k, "API availability must not be null");
        this.f9603k = c0469k;
        this.f9604l = new Z(this, looper);
        this.f9615w = i6;
        this.f9613u = aVar;
        this.f9614v = bVar;
        this.f9616x = str;
    }
}
