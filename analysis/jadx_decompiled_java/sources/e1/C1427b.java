package e1;

import android.graphics.Bitmap;
import com.facebook.imageutils.BitmapUtil;
import q0.AbstractC1825k;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e1.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1427b extends AbstractC1426a implements InterfaceC1430e {

    /* renamed from: u, reason: collision with root package name */
    private static boolean f15255u = false;

    /* renamed from: p, reason: collision with root package name */
    private AbstractC1951a f15256p;

    /* renamed from: q, reason: collision with root package name */
    private volatile Bitmap f15257q;

    /* renamed from: r, reason: collision with root package name */
    private final o f15258r;

    /* renamed from: s, reason: collision with root package name */
    private final int f15259s;

    /* renamed from: t, reason: collision with root package name */
    private final int f15260t;

    protected C1427b(Bitmap bitmap, u0.g gVar, o oVar, int i6, int i7) {
        this.f15257q = (Bitmap) AbstractC1825k.g(bitmap);
        this.f15256p = AbstractC1951a.h0(this.f15257q, (u0.g) AbstractC1825k.g(gVar));
        this.f15258r = oVar;
        this.f15259s = i6;
        this.f15260t = i7;
    }

    private synchronized AbstractC1951a Z() {
        AbstractC1951a abstractC1951a;
        abstractC1951a = this.f15256p;
        this.f15256p = null;
        this.f15257q = null;
        return abstractC1951a;
    }

    private static int e0(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getHeight();
    }

    private static int g0(Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getWidth();
    }

    public static boolean h0() {
        return f15255u;
    }

    @Override // e1.AbstractC1426a, e1.InterfaceC1429d
    public o L() {
        return this.f15258r;
    }

    @Override // e1.InterfaceC1428c
    public Bitmap S() {
        return this.f15257q;
    }

    @Override // e1.InterfaceC1429d, e1.l
    public int b() {
        int i6;
        return (this.f15259s % 180 != 0 || (i6 = this.f15260t) == 5 || i6 == 7) ? g0(this.f15257q) : e0(this.f15257q);
    }

    @Override // e1.InterfaceC1429d, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC1951a abstractC1951aZ = Z();
        if (abstractC1951aZ != null) {
            abstractC1951aZ.close();
        }
    }

    @Override // e1.InterfaceC1429d, e1.l
    public int e() {
        int i6;
        return (this.f15259s % 180 != 0 || (i6 = this.f15260t) == 5 || i6 == 7) ? e0(this.f15257q) : g0(this.f15257q);
    }

    @Override // e1.InterfaceC1429d
    public synchronized boolean isClosed() {
        return this.f15256p == null;
    }

    @Override // e1.InterfaceC1429d
    public int l0() {
        return BitmapUtil.getSizeInBytes(this.f15257q);
    }

    @Override // e1.InterfaceC1430e
    public int q() {
        return this.f15259s;
    }

    @Override // e1.InterfaceC1430e
    public int v0() {
        return this.f15260t;
    }

    protected C1427b(AbstractC1951a abstractC1951a, o oVar, int i6, int i7) {
        AbstractC1951a abstractC1951a2 = (AbstractC1951a) AbstractC1825k.g(abstractC1951a.M());
        this.f15256p = abstractC1951a2;
        this.f15257q = (Bitmap) abstractC1951a2.V();
        this.f15258r = oVar;
        this.f15259s = i6;
        this.f15260t = i7;
    }
}
