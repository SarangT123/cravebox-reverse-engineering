package K4;

import L4.f;
import M4.g;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import u4.h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d extends AtomicInteger implements h, Z5.c {

    /* renamed from: m, reason: collision with root package name */
    final Z5.b f2831m;

    /* renamed from: n, reason: collision with root package name */
    final M4.b f2832n = new M4.b();

    /* renamed from: o, reason: collision with root package name */
    final AtomicLong f2833o = new AtomicLong();

    /* renamed from: p, reason: collision with root package name */
    final AtomicReference f2834p = new AtomicReference();

    /* renamed from: q, reason: collision with root package name */
    final AtomicBoolean f2835q = new AtomicBoolean();

    /* renamed from: r, reason: collision with root package name */
    volatile boolean f2836r;

    public d(Z5.b bVar) {
        this.f2831m = bVar;
    }

    @Override // Z5.b
    public void b() {
        this.f2836r = true;
        g.a(this.f2831m, this, this.f2832n);
    }

    @Override // Z5.c
    public void cancel() {
        if (this.f2836r) {
            return;
        }
        f.e(this.f2834p);
    }

    @Override // Z5.b
    public void d(Object obj) {
        g.e(this.f2831m, obj, this, this.f2832n);
    }

    @Override // u4.h, Z5.b
    public void f(Z5.c cVar) {
        if (this.f2835q.compareAndSet(false, true)) {
            this.f2831m.f(this);
            f.m(this.f2834p, this.f2833o, cVar);
        } else {
            cVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // Z5.c
    public void i(long j6) {
        if (j6 > 0) {
            f.j(this.f2834p, this.f2833o, j6);
            return;
        }
        cancel();
        onError(new IllegalArgumentException("§3.9 violated: positive request amount required but it was " + j6));
    }

    @Override // Z5.b
    public void onError(Throwable th) {
        this.f2836r = true;
        g.c(this.f2831m, th, this, this.f2832n);
    }
}
