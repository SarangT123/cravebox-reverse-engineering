package b2;

import Z1.C0460b;
import Z1.C0468j;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import c2.AbstractC0725h;
import c2.AbstractC0737u;
import c2.C0712G;
import c2.C0730m;
import c2.C0734q;
import c2.C0736t;
import c2.InterfaceC0738v;
import com.facebook.react.views.text.TextAttributeProps;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import m.C1680b;
import y2.AbstractC2124j;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0669e implements Handler.Callback {

    /* renamed from: p, reason: collision with root package name */
    public static final Status f9457p = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* renamed from: q, reason: collision with root package name */
    private static final Status f9458q = new Status(4, "The user must be signed in to make this API call.");

    /* renamed from: r, reason: collision with root package name */
    private static final Object f9459r = new Object();

    /* renamed from: s, reason: collision with root package name */
    private static C0669e f9460s;

    /* renamed from: c, reason: collision with root package name */
    private C0736t f9463c;

    /* renamed from: d, reason: collision with root package name */
    private InterfaceC0738v f9464d;

    /* renamed from: e, reason: collision with root package name */
    private final Context f9465e;

    /* renamed from: f, reason: collision with root package name */
    private final C0468j f9466f;

    /* renamed from: g, reason: collision with root package name */
    private final C0712G f9467g;

    /* renamed from: n, reason: collision with root package name */
    private final Handler f9474n;

    /* renamed from: o, reason: collision with root package name */
    private volatile boolean f9475o;

    /* renamed from: a, reason: collision with root package name */
    private long f9461a = 10000;

    /* renamed from: b, reason: collision with root package name */
    private boolean f9462b = false;

    /* renamed from: h, reason: collision with root package name */
    private final AtomicInteger f9468h = new AtomicInteger(1);

    /* renamed from: i, reason: collision with root package name */
    private final AtomicInteger f9469i = new AtomicInteger(0);

    /* renamed from: j, reason: collision with root package name */
    private final Map f9470j = new ConcurrentHashMap(5, 0.75f, 1);

    /* renamed from: k, reason: collision with root package name */
    private C0684t f9471k = null;

    /* renamed from: l, reason: collision with root package name */
    private final Set f9472l = new C1680b();

    /* renamed from: m, reason: collision with root package name */
    private final Set f9473m = new C1680b();

    private C0669e(Context context, Looper looper, C0468j c0468j) {
        this.f9475o = true;
        this.f9465e = context;
        o2.h hVar = new o2.h(looper, this);
        this.f9474n = hVar;
        this.f9466f = c0468j;
        this.f9467g = new C0712G(c0468j);
        if (com.google.android.gms.common.util.i.a(context)) {
            this.f9475o = false;
        }
        hVar.sendMessage(hVar.obtainMessage(6));
    }

    public static void a() {
        synchronized (f9459r) {
            try {
                C0669e c0669e = f9460s;
                if (c0669e != null) {
                    c0669e.f9469i.incrementAndGet();
                    Handler handler = c0669e.f9474n;
                    handler.sendMessageAtFrontOfQueue(handler.obtainMessage(10));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status g(C0666b c0666b, C0460b c0460b) {
        return new Status(c0460b, "API: " + c0666b.b() + " is not available on this device. Connection failed with: " + String.valueOf(c0460b));
    }

    private final C0641B h(com.google.android.gms.common.api.b bVar) {
        Map map = this.f9470j;
        C0666b c0666bG = bVar.g();
        C0641B c0641b = (C0641B) map.get(c0666bG);
        if (c0641b == null) {
            c0641b = new C0641B(this, bVar);
            this.f9470j.put(c0666bG, c0641b);
        }
        if (c0641b.b()) {
            this.f9473m.add(c0666bG);
        }
        c0641b.E();
        return c0641b;
    }

    private final InterfaceC0738v i() {
        if (this.f9464d == null) {
            this.f9464d = AbstractC0737u.a(this.f9465e);
        }
        return this.f9464d;
    }

    private final void j() {
        C0736t c0736t = this.f9463c;
        if (c0736t != null) {
            if (c0736t.d() > 0 || e()) {
                i().a(c0736t);
            }
            this.f9463c = null;
        }
    }

    private final void k(C2125k c2125k, int i6, com.google.android.gms.common.api.b bVar) {
        C0651L c0651lB;
        if (i6 == 0 || (c0651lB = C0651L.b(this, i6, bVar.g())) == null) {
            return;
        }
        AbstractC2124j abstractC2124jA = c2125k.a();
        final Handler handler = this.f9474n;
        handler.getClass();
        abstractC2124jA.b(new Executor() { // from class: b2.v
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, c0651lB);
    }

    public static C0669e u(Context context) {
        C0669e c0669e;
        synchronized (f9459r) {
            try {
                if (f9460s == null) {
                    f9460s = new C0669e(context.getApplicationContext(), AbstractC0725h.b().getLooper(), C0468j.n());
                }
                c0669e = f9460s;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0669e;
    }

    public final void A(com.google.android.gms.common.api.b bVar, int i6, com.google.android.gms.common.api.internal.a aVar) {
        this.f9474n.sendMessage(this.f9474n.obtainMessage(4, new C0653N(new C0661W(i6, aVar), this.f9469i.get(), bVar)));
    }

    public final void B(com.google.android.gms.common.api.b bVar, int i6, AbstractC0680p abstractC0680p, C2125k c2125k, InterfaceC0678n interfaceC0678n) {
        k(c2125k, abstractC0680p.d(), bVar);
        this.f9474n.sendMessage(this.f9474n.obtainMessage(4, new C0653N(new C0662X(i6, abstractC0680p, c2125k, interfaceC0678n), this.f9469i.get(), bVar)));
    }

    final void C(C0730m c0730m, int i6, long j6, int i7) {
        this.f9474n.sendMessage(this.f9474n.obtainMessage(18, new C0652M(c0730m, i6, j6, i7)));
    }

    public final void D(C0460b c0460b, int i6) {
        if (f(c0460b, i6)) {
            return;
        }
        Handler handler = this.f9474n;
        handler.sendMessage(handler.obtainMessage(5, i6, 0, c0460b));
    }

    public final void E() {
        Handler handler = this.f9474n;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void F(com.google.android.gms.common.api.b bVar) {
        Handler handler = this.f9474n;
        handler.sendMessage(handler.obtainMessage(7, bVar));
    }

    public final void b(C0684t c0684t) {
        synchronized (f9459r) {
            try {
                if (this.f9471k != c0684t) {
                    this.f9471k = c0684t;
                    this.f9472l.clear();
                }
                this.f9472l.addAll(c0684t.t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void c(C0684t c0684t) {
        synchronized (f9459r) {
            try {
                if (this.f9471k == c0684t) {
                    this.f9471k = null;
                    this.f9472l.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final boolean e() {
        if (this.f9462b) {
            return false;
        }
        c2.r rVarA = C0734q.b().a();
        if (rVarA != null && !rVarA.f()) {
            return false;
        }
        int iA = this.f9467g.a(this.f9465e, 203400000);
        return iA == -1 || iA == 0;
    }

    final boolean f(C0460b c0460b, int i6) throws Resources.NotFoundException {
        return this.f9466f.y(this.f9465e, c0460b, i6);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i6 = message.what;
        C0641B c0641b = null;
        switch (i6) {
            case 1:
                this.f9461a = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f9474n.removeMessages(12);
                for (C0666b c0666b : this.f9470j.keySet()) {
                    Handler handler = this.f9474n;
                    handler.sendMessageDelayed(handler.obtainMessage(12, c0666b), this.f9461a);
                }
                return true;
            case 2:
                androidx.appcompat.app.y.a(message.obj);
                throw null;
            case 3:
                for (C0641B c0641b2 : this.f9470j.values()) {
                    c0641b2.D();
                    c0641b2.E();
                }
                return true;
            case 4:
            case 8:
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                C0653N c0653n = (C0653N) message.obj;
                C0641B c0641bH = (C0641B) this.f9470j.get(c0653n.f9419c.g());
                if (c0641bH == null) {
                    c0641bH = h(c0653n.f9419c);
                }
                if (!c0641bH.b() || this.f9469i.get() == c0653n.f9418b) {
                    c0641bH.F(c0653n.f9417a);
                } else {
                    c0653n.f9417a.a(f9457p);
                    c0641bH.K();
                }
                return true;
            case 5:
                int i7 = message.arg1;
                C0460b c0460b = (C0460b) message.obj;
                Iterator it = this.f9470j.values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        C0641B c0641b3 = (C0641B) it.next();
                        if (c0641b3.s() == i7) {
                            c0641b = c0641b3;
                        }
                    }
                }
                if (c0641b == null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i7 + " while trying to fail enqueued calls.", new Exception());
                } else if (c0460b.e() == 13) {
                    c0641b.f(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f9466f.e(c0460b.e()) + ": " + c0460b.f()));
                } else {
                    c0641b.f(g(c0641b.f9383c, c0460b));
                }
                return true;
            case 6:
                if (this.f9465e.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C0667c.c((Application) this.f9465e.getApplicationContext());
                    ComponentCallbacks2C0667c.b().a(new C0687w(this));
                    if (!ComponentCallbacks2C0667c.b().e(true)) {
                        this.f9461a = 300000L;
                    }
                }
                return true;
            case 7:
                h((com.google.android.gms.common.api.b) message.obj);
                return true;
            case 9:
                if (this.f9470j.containsKey(message.obj)) {
                    ((C0641B) this.f9470j.get(message.obj)).J();
                }
                return true;
            case 10:
                Iterator it2 = this.f9473m.iterator();
                while (it2.hasNext()) {
                    C0641B c0641b4 = (C0641B) this.f9470j.remove((C0666b) it2.next());
                    if (c0641b4 != null) {
                        c0641b4.K();
                    }
                }
                this.f9473m.clear();
                return true;
            case 11:
                if (this.f9470j.containsKey(message.obj)) {
                    ((C0641B) this.f9470j.get(message.obj)).L();
                }
                return true;
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                if (this.f9470j.containsKey(message.obj)) {
                    ((C0641B) this.f9470j.get(message.obj)).c();
                }
                return true;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                androidx.appcompat.app.y.a(message.obj);
                throw null;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                C0643D c0643d = (C0643D) message.obj;
                if (this.f9470j.containsKey(c0643d.f9394a)) {
                    C0641B.B((C0641B) this.f9470j.get(c0643d.f9394a), c0643d);
                }
                return true;
            case 16:
                C0643D c0643d2 = (C0643D) message.obj;
                if (this.f9470j.containsKey(c0643d2.f9394a)) {
                    C0641B.C((C0641B) this.f9470j.get(c0643d2.f9394a), c0643d2);
                }
                return true;
            case 17:
                j();
                return true;
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                C0652M c0652m = (C0652M) message.obj;
                if (c0652m.f9415c == 0) {
                    i().a(new C0736t(c0652m.f9414b, Arrays.asList(c0652m.f9413a)));
                } else {
                    C0736t c0736t = this.f9463c;
                    if (c0736t != null) {
                        List listE = c0736t.e();
                        if (c0736t.d() != c0652m.f9414b || (listE != null && listE.size() >= c0652m.f9416d)) {
                            this.f9474n.removeMessages(17);
                            j();
                        } else {
                            this.f9463c.f(c0652m.f9413a);
                        }
                    }
                    if (this.f9463c == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(c0652m.f9413a);
                        this.f9463c = new C0736t(c0652m.f9414b, arrayList);
                        Handler handler2 = this.f9474n;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), c0652m.f9415c);
                    }
                }
                return true;
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
                this.f9462b = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i6);
                return false;
        }
    }

    public final int l() {
        return this.f9468h.getAndIncrement();
    }

    final C0641B t(C0666b c0666b) {
        return (C0641B) this.f9470j.get(c0666b);
    }
}
