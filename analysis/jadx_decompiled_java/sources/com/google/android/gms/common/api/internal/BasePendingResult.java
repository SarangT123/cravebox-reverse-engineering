package com.google.android.gms.common.api.internal;

import a2.c;
import a2.e;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import androidx.appcompat.app.y;
import c2.AbstractC0733p;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import o2.h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@KeepName
/* loaded from: classes.dex */
public abstract class BasePendingResult<R extends e> extends c {

    /* renamed from: m, reason: collision with root package name */
    static final ThreadLocal f11369m = new b();

    /* renamed from: b, reason: collision with root package name */
    protected final a f11371b;

    /* renamed from: c, reason: collision with root package name */
    protected final WeakReference f11372c;

    /* renamed from: g, reason: collision with root package name */
    private e f11376g;

    /* renamed from: h, reason: collision with root package name */
    private Status f11377h;

    /* renamed from: i, reason: collision with root package name */
    private volatile boolean f11378i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f11379j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f11380k;

    /* renamed from: a, reason: collision with root package name */
    private final Object f11370a = new Object();

    /* renamed from: d, reason: collision with root package name */
    private final CountDownLatch f11373d = new CountDownLatch(1);

    /* renamed from: e, reason: collision with root package name */
    private final ArrayList f11374e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private final AtomicReference f11375f = new AtomicReference();

    /* renamed from: l, reason: collision with root package name */
    private boolean f11381l = false;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a extends h {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i6 = message.what;
            if (i6 == 1) {
                Pair pair = (Pair) message.obj;
                y.a(pair.first);
                e eVar = (e) pair.second;
                try {
                    throw null;
                } catch (RuntimeException e6) {
                    BasePendingResult.j(eVar);
                    throw e6;
                }
            }
            if (i6 == 2) {
                ((BasePendingResult) message.obj).d(Status.f11341u);
                return;
            }
            Log.wtf("BasePendingResult", "Don't know how to handle message: " + i6, new Exception());
        }
    }

    protected BasePendingResult(com.google.android.gms.common.api.c cVar) {
        this.f11371b = new a(cVar != null ? cVar.c() : Looper.getMainLooper());
        this.f11372c = new WeakReference(cVar);
    }

    private final e g() {
        e eVar;
        synchronized (this.f11370a) {
            AbstractC0733p.p(!this.f11378i, "Result has already been consumed.");
            AbstractC0733p.p(e(), "Result is not ready.");
            eVar = this.f11376g;
            this.f11376g = null;
            this.f11378i = true;
        }
        y.a(this.f11375f.getAndSet(null));
        return (e) AbstractC0733p.l(eVar);
    }

    private final void h(e eVar) {
        this.f11376g = eVar;
        this.f11377h = eVar.c();
        this.f11373d.countDown();
        ArrayList arrayList = this.f11374e;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((c.a) arrayList.get(i6)).a(this.f11377h);
        }
        this.f11374e.clear();
    }

    @Override // a2.c
    public final void a(c.a aVar) {
        AbstractC0733p.b(aVar != null, "Callback cannot be null.");
        synchronized (this.f11370a) {
            try {
                if (e()) {
                    aVar.a(this.f11377h);
                } else {
                    this.f11374e.add(aVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a2.c
    public final e b(long j6, TimeUnit timeUnit) {
        if (j6 > 0) {
            AbstractC0733p.k("await must not be called on the UI thread when time is greater than zero.");
        }
        AbstractC0733p.p(!this.f11378i, "Result has already been consumed.");
        AbstractC0733p.p(true, "Cannot await if then() has been called.");
        try {
            if (!this.f11373d.await(j6, timeUnit)) {
                d(Status.f11341u);
            }
        } catch (InterruptedException unused) {
            d(Status.f11339s);
        }
        AbstractC0733p.p(e(), "Result is not ready.");
        return g();
    }

    protected abstract e c(Status status);

    public final void d(Status status) {
        synchronized (this.f11370a) {
            try {
                if (!e()) {
                    f(c(status));
                    this.f11380k = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean e() {
        return this.f11373d.getCount() == 0;
    }

    public final void f(e eVar) {
        synchronized (this.f11370a) {
            try {
                if (this.f11380k || this.f11379j) {
                    j(eVar);
                    return;
                }
                e();
                AbstractC0733p.p(!e(), "Results have already been set");
                AbstractC0733p.p(!this.f11378i, "Result has already been consumed");
                h(eVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i() {
        boolean z6 = true;
        if (!this.f11381l && !((Boolean) f11369m.get()).booleanValue()) {
            z6 = false;
        }
        this.f11381l = z6;
    }

    public static void j(e eVar) {
    }
}
