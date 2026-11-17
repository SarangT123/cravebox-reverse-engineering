package h1;

import android.graphics.Bitmap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class u implements InterfaceC1512i {

    /* renamed from: a, reason: collision with root package name */
    protected final InterfaceC1498B f15500a = new C1513j();

    /* renamed from: b, reason: collision with root package name */
    private final int f15501b;

    /* renamed from: c, reason: collision with root package name */
    private int f15502c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC1503G f15503d;

    /* renamed from: e, reason: collision with root package name */
    private int f15504e;

    public u(int i6, int i7, InterfaceC1503G interfaceC1503G, t0.d dVar) {
        this.f15501b = i6;
        this.f15502c = i7;
        this.f15503d = interfaceC1503G;
        if (dVar != null) {
            dVar.a(this);
        }
    }

    private Bitmap e(int i6) {
        this.f15503d.a(i6);
        return Bitmap.createBitmap(1, i6, Bitmap.Config.ALPHA_8);
    }

    private synchronized void h(int i6) {
        Bitmap bitmap;
        while (this.f15504e > i6 && (bitmap = (Bitmap) this.f15500a.pop()) != null) {
            int iA = this.f15500a.a(bitmap);
            this.f15504e -= iA;
            this.f15503d.e(iA);
        }
    }

    @Override // t0.f
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public synchronized Bitmap get(int i6) {
        try {
            int i7 = this.f15504e;
            int i8 = this.f15501b;
            if (i7 > i8) {
                h(i8);
            }
            Bitmap bitmap = (Bitmap) this.f15500a.get(i6);
            if (bitmap == null) {
                return e(i6);
            }
            int iA = this.f15500a.a(bitmap);
            this.f15504e -= iA;
            this.f15503d.b(iA);
            return bitmap;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // t0.f, u0.g
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void release(Bitmap bitmap) {
        int iA = this.f15500a.a(bitmap);
        if (iA <= this.f15502c) {
            this.f15503d.g(iA);
            this.f15500a.put(bitmap);
            synchronized (this) {
                this.f15504e += iA;
            }
        }
    }
}
