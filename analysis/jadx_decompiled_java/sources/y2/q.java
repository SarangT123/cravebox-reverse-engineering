package y2;

import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class q implements InterfaceC2130p {

    /* renamed from: a, reason: collision with root package name */
    private final Object f18135a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private final int f18136b;

    /* renamed from: c, reason: collision with root package name */
    private final C2112L f18137c;

    /* renamed from: d, reason: collision with root package name */
    private int f18138d;

    /* renamed from: e, reason: collision with root package name */
    private int f18139e;

    /* renamed from: f, reason: collision with root package name */
    private int f18140f;

    /* renamed from: g, reason: collision with root package name */
    private Exception f18141g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f18142h;

    public q(int i6, C2112L c2112l) {
        this.f18136b = i6;
        this.f18137c = c2112l;
    }

    private final void c() {
        int i6 = this.f18138d + this.f18139e + this.f18140f;
        int i7 = this.f18136b;
        if (i6 == i7) {
            if (this.f18141g == null) {
                if (this.f18142h) {
                    this.f18137c.u();
                    return;
                } else {
                    this.f18137c.q(null);
                    return;
                }
            }
            C2112L c2112l = this.f18137c;
            int i8 = this.f18139e;
            StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 8 + String.valueOf(i7).length() + 24);
            sb.append(i8);
            sb.append(" out of ");
            sb.append(i7);
            sb.append(" underlying tasks failed");
            c2112l.s(new ExecutionException(sb.toString(), this.f18141g));
        }
    }

    @Override // y2.InterfaceC2121g
    public final void a(Object obj) {
        synchronized (this.f18135a) {
            this.f18138d++;
            c();
        }
    }

    @Override // y2.InterfaceC2118d
    public final void b() {
        synchronized (this.f18135a) {
            this.f18140f++;
            this.f18142h = true;
            c();
        }
    }

    @Override // y2.InterfaceC2120f
    public final void onFailure(Exception exc) {
        synchronized (this.f18135a) {
            this.f18139e++;
            this.f18141g = exc;
            c();
        }
    }
}
