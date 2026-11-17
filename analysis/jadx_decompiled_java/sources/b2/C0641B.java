package b2;

import Z1.C0460b;
import Z1.C0462d;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import c2.AbstractC0731n;
import c2.AbstractC0733p;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import m.C1679a;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0641B implements c.a, c.b {

    /* renamed from: b, reason: collision with root package name */
    private final a.f f9382b;

    /* renamed from: c, reason: collision with root package name */
    private final C0666b f9383c;

    /* renamed from: d, reason: collision with root package name */
    private final C0683s f9384d;

    /* renamed from: g, reason: collision with root package name */
    private final int f9387g;

    /* renamed from: h, reason: collision with root package name */
    private final BinderC0657S f9388h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f9389i;

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ C0669e f9393m;

    /* renamed from: a, reason: collision with root package name */
    private final Queue f9381a = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    private final Set f9385e = new HashSet();

    /* renamed from: f, reason: collision with root package name */
    private final Map f9386f = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    private final List f9390j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    private C0460b f9391k = null;

    /* renamed from: l, reason: collision with root package name */
    private int f9392l = 0;

    public C0641B(C0669e c0669e, com.google.android.gms.common.api.b bVar) {
        this.f9393m = c0669e;
        a.f fVarL = bVar.l(c0669e.f9474n.getLooper(), this);
        this.f9382b = fVarL;
        this.f9383c = bVar.g();
        this.f9384d = new C0683s();
        this.f9387g = bVar.k();
        if (fVarL.o()) {
            this.f9388h = bVar.m(c0669e.f9465e, c0669e.f9474n);
        } else {
            this.f9388h = null;
        }
    }

    static /* bridge */ /* synthetic */ void B(C0641B c0641b, C0643D c0643d) {
        if (c0641b.f9390j.contains(c0643d) && !c0641b.f9389i) {
            if (c0641b.f9382b.h()) {
                c0641b.j();
            } else {
                c0641b.E();
            }
        }
    }

    static /* bridge */ /* synthetic */ void C(C0641B c0641b, C0643D c0643d) {
        C0462d[] c0462dArrG;
        if (c0641b.f9390j.remove(c0643d)) {
            c0641b.f9393m.f9474n.removeMessages(15, c0643d);
            c0641b.f9393m.f9474n.removeMessages(16, c0643d);
            C0462d c0462d = c0643d.f9395b;
            ArrayList arrayList = new ArrayList(c0641b.f9381a.size());
            for (AbstractC0664Z abstractC0664Z : c0641b.f9381a) {
                if ((abstractC0664Z instanceof AbstractC0649J) && (c0462dArrG = ((AbstractC0649J) abstractC0664Z).g(c0641b)) != null && com.google.android.gms.common.util.b.b(c0462dArrG, c0462d)) {
                    arrayList.add(abstractC0664Z);
                }
            }
            int size = arrayList.size();
            for (int i6 = 0; i6 < size; i6++) {
                AbstractC0664Z abstractC0664Z2 = (AbstractC0664Z) arrayList.get(i6);
                c0641b.f9381a.remove(abstractC0664Z2);
                abstractC0664Z2.b(new UnsupportedApiCallException(c0462d));
            }
        }
    }

    private final C0462d d(C0462d[] c0462dArr) {
        if (c0462dArr != null && c0462dArr.length != 0) {
            C0462d[] c0462dArrM = this.f9382b.m();
            if (c0462dArrM == null) {
                c0462dArrM = new C0462d[0];
            }
            C1679a c1679a = new C1679a(c0462dArrM.length);
            for (C0462d c0462d : c0462dArrM) {
                c1679a.put(c0462d.e(), Long.valueOf(c0462d.f()));
            }
            for (C0462d c0462d2 : c0462dArr) {
                Long l6 = (Long) c1679a.get(c0462d2.e());
                if (l6 == null || l6.longValue() < c0462d2.f()) {
                    return c0462d2;
                }
            }
        }
        return null;
    }

    private final void e(C0460b c0460b) {
        Iterator it = this.f9385e.iterator();
        if (!it.hasNext()) {
            this.f9385e.clear();
            return;
        }
        androidx.appcompat.app.y.a(it.next());
        if (AbstractC0731n.a(c0460b, C0460b.f6023r)) {
            this.f9382b.f();
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(Status status) {
        AbstractC0733p.d(this.f9393m.f9474n);
        i(status, null, false);
    }

    private final void i(Status status, Exception exc, boolean z6) {
        AbstractC0733p.d(this.f9393m.f9474n);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f9381a.iterator();
        while (it.hasNext()) {
            AbstractC0664Z abstractC0664Z = (AbstractC0664Z) it.next();
            if (!z6 || abstractC0664Z.f9437a == 2) {
                if (status != null) {
                    abstractC0664Z.a(status);
                } else {
                    abstractC0664Z.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void j() {
        ArrayList arrayList = new ArrayList(this.f9381a);
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            AbstractC0664Z abstractC0664Z = (AbstractC0664Z) arrayList.get(i6);
            if (!this.f9382b.h()) {
                return;
            }
            if (p(abstractC0664Z)) {
                this.f9381a.remove(abstractC0664Z);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        D();
        e(C0460b.f6023r);
        o();
        Iterator it = this.f9386f.values().iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.y.a(it.next());
            throw null;
        }
        j();
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(int i6) {
        D();
        this.f9389i = true;
        this.f9384d.e(i6, this.f9382b.n());
        C0666b c0666b = this.f9383c;
        C0669e c0669e = this.f9393m;
        c0669e.f9474n.sendMessageDelayed(Message.obtain(c0669e.f9474n, 9, c0666b), 5000L);
        C0666b c0666b2 = this.f9383c;
        C0669e c0669e2 = this.f9393m;
        c0669e2.f9474n.sendMessageDelayed(Message.obtain(c0669e2.f9474n, 11, c0666b2), 120000L);
        this.f9393m.f9467g.c();
        Iterator it = this.f9386f.values().iterator();
        if (it.hasNext()) {
            androidx.appcompat.app.y.a(it.next());
            throw null;
        }
    }

    private final void m() {
        this.f9393m.f9474n.removeMessages(12, this.f9383c);
        C0666b c0666b = this.f9383c;
        C0669e c0669e = this.f9393m;
        c0669e.f9474n.sendMessageDelayed(c0669e.f9474n.obtainMessage(12, c0666b), this.f9393m.f9461a);
    }

    private final void n(AbstractC0664Z abstractC0664Z) {
        abstractC0664Z.d(this.f9384d, b());
        try {
            abstractC0664Z.c(this);
        } catch (DeadObjectException unused) {
            g(1);
            this.f9382b.d("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void o() {
        if (this.f9389i) {
            C0669e c0669e = this.f9393m;
            c0669e.f9474n.removeMessages(11, this.f9383c);
            C0669e c0669e2 = this.f9393m;
            c0669e2.f9474n.removeMessages(9, this.f9383c);
            this.f9389i = false;
        }
    }

    private final boolean p(AbstractC0664Z abstractC0664Z) throws Resources.NotFoundException {
        if (!(abstractC0664Z instanceof AbstractC0649J)) {
            n(abstractC0664Z);
            return true;
        }
        AbstractC0649J abstractC0649J = (AbstractC0649J) abstractC0664Z;
        C0462d c0462dD = d(abstractC0649J.g(this));
        if (c0462dD == null) {
            n(abstractC0664Z);
            return true;
        }
        Log.w("GoogleApiManager", this.f9382b.getClass().getName() + " could not execute call because it requires feature (" + c0462dD.e() + ", " + c0462dD.f() + ").");
        if (!this.f9393m.f9475o || !abstractC0649J.f(this)) {
            abstractC0649J.b(new UnsupportedApiCallException(c0462dD));
            return true;
        }
        C0643D c0643d = new C0643D(this.f9383c, c0462dD, null);
        int iIndexOf = this.f9390j.indexOf(c0643d);
        if (iIndexOf >= 0) {
            C0643D c0643d2 = (C0643D) this.f9390j.get(iIndexOf);
            this.f9393m.f9474n.removeMessages(15, c0643d2);
            C0669e c0669e = this.f9393m;
            c0669e.f9474n.sendMessageDelayed(Message.obtain(c0669e.f9474n, 15, c0643d2), 5000L);
            return false;
        }
        this.f9390j.add(c0643d);
        C0669e c0669e2 = this.f9393m;
        c0669e2.f9474n.sendMessageDelayed(Message.obtain(c0669e2.f9474n, 15, c0643d), 5000L);
        C0669e c0669e3 = this.f9393m;
        c0669e3.f9474n.sendMessageDelayed(Message.obtain(c0669e3.f9474n, 16, c0643d), 120000L);
        C0460b c0460b = new C0460b(2, null);
        if (q(c0460b)) {
            return false;
        }
        this.f9393m.f(c0460b, this.f9387g);
        return false;
    }

    private final boolean q(C0460b c0460b) {
        synchronized (C0669e.f9459r) {
            try {
                C0669e c0669e = this.f9393m;
                if (c0669e.f9471k == null || !c0669e.f9472l.contains(this.f9383c)) {
                    return false;
                }
                this.f9393m.f9471k.s(c0460b, this.f9387g);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final boolean r(boolean z6) {
        AbstractC0733p.d(this.f9393m.f9474n);
        if (!this.f9382b.h() || !this.f9386f.isEmpty()) {
            return false;
        }
        if (!this.f9384d.g()) {
            this.f9382b.d("Timing out service connection.");
            return true;
        }
        if (!z6) {
            return false;
        }
        m();
        return false;
    }

    public final void D() {
        AbstractC0733p.d(this.f9393m.f9474n);
        this.f9391k = null;
    }

    public final void E() {
        AbstractC0733p.d(this.f9393m.f9474n);
        if (this.f9382b.h() || this.f9382b.e()) {
            return;
        }
        try {
            C0669e c0669e = this.f9393m;
            int iB = c0669e.f9467g.b(c0669e.f9465e, this.f9382b);
            if (iB == 0) {
                C0669e c0669e2 = this.f9393m;
                a.f fVar = this.f9382b;
                C0645F c0645f = new C0645F(c0669e2, fVar, this.f9383c);
                if (fVar.o()) {
                    ((BinderC0657S) AbstractC0733p.l(this.f9388h)).h0(c0645f);
                }
                try {
                    this.f9382b.k(c0645f);
                    return;
                } catch (SecurityException e6) {
                    H(new C0460b(10), e6);
                    return;
                }
            }
            C0460b c0460b = new C0460b(iB, null);
            Log.w("GoogleApiManager", "The service for " + this.f9382b.getClass().getName() + " is not available: " + c0460b.toString());
            H(c0460b, null);
        } catch (IllegalStateException e7) {
            H(new C0460b(10), e7);
        }
    }

    public final void F(AbstractC0664Z abstractC0664Z) {
        AbstractC0733p.d(this.f9393m.f9474n);
        if (this.f9382b.h()) {
            if (p(abstractC0664Z)) {
                m();
                return;
            } else {
                this.f9381a.add(abstractC0664Z);
                return;
            }
        }
        this.f9381a.add(abstractC0664Z);
        C0460b c0460b = this.f9391k;
        if (c0460b == null || !c0460b.l()) {
            E();
        } else {
            H(this.f9391k, null);
        }
    }

    final void G() {
        this.f9392l++;
    }

    public final void H(C0460b c0460b, Exception exc) {
        AbstractC0733p.d(this.f9393m.f9474n);
        BinderC0657S binderC0657S = this.f9388h;
        if (binderC0657S != null) {
            binderC0657S.i0();
        }
        D();
        this.f9393m.f9467g.c();
        e(c0460b);
        if ((this.f9382b instanceof e2.e) && c0460b.e() != 24) {
            this.f9393m.f9462b = true;
            C0669e c0669e = this.f9393m;
            c0669e.f9474n.sendMessageDelayed(c0669e.f9474n.obtainMessage(19), 300000L);
        }
        if (c0460b.e() == 4) {
            f(C0669e.f9458q);
            return;
        }
        if (this.f9381a.isEmpty()) {
            this.f9391k = c0460b;
            return;
        }
        if (exc != null) {
            AbstractC0733p.d(this.f9393m.f9474n);
            i(null, exc, false);
            return;
        }
        if (!this.f9393m.f9475o) {
            f(C0669e.g(this.f9383c, c0460b));
            return;
        }
        i(C0669e.g(this.f9383c, c0460b), null, true);
        if (this.f9381a.isEmpty() || q(c0460b) || this.f9393m.f(c0460b, this.f9387g)) {
            return;
        }
        if (c0460b.e() == 18) {
            this.f9389i = true;
        }
        if (!this.f9389i) {
            f(C0669e.g(this.f9383c, c0460b));
            return;
        }
        C0669e c0669e2 = this.f9393m;
        c0669e2.f9474n.sendMessageDelayed(Message.obtain(c0669e2.f9474n, 9, this.f9383c), 5000L);
    }

    public final void I(C0460b c0460b) {
        AbstractC0733p.d(this.f9393m.f9474n);
        a.f fVar = this.f9382b;
        fVar.d("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(c0460b));
        H(c0460b, null);
    }

    public final void J() {
        AbstractC0733p.d(this.f9393m.f9474n);
        if (this.f9389i) {
            E();
        }
    }

    public final void K() {
        AbstractC0733p.d(this.f9393m.f9474n);
        f(C0669e.f9457p);
        this.f9384d.f();
        for (AbstractC0673i abstractC0673i : (AbstractC0673i[]) this.f9386f.keySet().toArray(new AbstractC0673i[0])) {
            F(new C0663Y(null, new C2125k()));
        }
        e(new C0460b(4));
        if (this.f9382b.h()) {
            this.f9382b.a(new C0640A(this));
        }
    }

    public final void L() {
        AbstractC0733p.d(this.f9393m.f9474n);
        if (this.f9389i) {
            o();
            C0669e c0669e = this.f9393m;
            f(c0669e.f9466f.g(c0669e.f9465e) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f9382b.d("Timing out connection while resuming.");
        }
    }

    @Override // b2.InterfaceC0675k
    public final void a(C0460b c0460b) {
        H(c0460b, null);
    }

    public final boolean b() {
        return this.f9382b.o();
    }

    public final boolean c() {
        return r(true);
    }

    @Override // b2.InterfaceC0668d
    public final void g(int i6) {
        if (Looper.myLooper() == this.f9393m.f9474n.getLooper()) {
            l(i6);
        } else {
            this.f9393m.f9474n.post(new RunnableC0689y(this, i6));
        }
    }

    @Override // b2.InterfaceC0668d
    public final void h(Bundle bundle) {
        if (Looper.myLooper() == this.f9393m.f9474n.getLooper()) {
            k();
        } else {
            this.f9393m.f9474n.post(new RunnableC0688x(this));
        }
    }

    public final int s() {
        return this.f9387g;
    }

    final int t() {
        return this.f9392l;
    }

    public final a.f v() {
        return this.f9382b;
    }

    public final Map x() {
        return this.f9386f;
    }
}
