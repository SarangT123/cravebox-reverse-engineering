package androidx.activity;

import S4.v;
import g5.InterfaceC1490a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f6613a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1490a f6614b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f6615c;

    /* renamed from: d, reason: collision with root package name */
    private int f6616d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f6617e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6618f;

    /* renamed from: g, reason: collision with root package name */
    private final List f6619g;

    /* renamed from: h, reason: collision with root package name */
    private final Runnable f6620h;

    public k(Executor executor, InterfaceC1490a reportFullyDrawn) {
        kotlin.jvm.internal.m.f(executor, "executor");
        kotlin.jvm.internal.m.f(reportFullyDrawn, "reportFullyDrawn");
        this.f6613a = executor;
        this.f6614b = reportFullyDrawn;
        this.f6615c = new Object();
        this.f6619g = new ArrayList();
        this.f6620h = new Runnable() { // from class: androidx.activity.j
            @Override // java.lang.Runnable
            public final void run() {
                k.d(this.f6612m);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(k this$0) {
        kotlin.jvm.internal.m.f(this$0, "this$0");
        synchronized (this$0.f6615c) {
            try {
                this$0.f6617e = false;
                if (this$0.f6616d == 0 && !this$0.f6618f) {
                    this$0.f6614b.invoke();
                    this$0.b();
                }
                v vVar = v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b() {
        synchronized (this.f6615c) {
            try {
                this.f6618f = true;
                Iterator it = this.f6619g.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1490a) it.next()).invoke();
                }
                this.f6619g.clear();
                v vVar = v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z6;
        synchronized (this.f6615c) {
            z6 = this.f6618f;
        }
        return z6;
    }
}
