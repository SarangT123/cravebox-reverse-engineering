package e1;

import android.graphics.ColorSpace;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imageutils.BitmapUtil;
import com.facebook.imageutils.HeifExifUtil;
import com.facebook.imageutils.ImageMetaData;
import com.facebook.imageutils.JfifUtil;
import com.facebook.imageutils.WebpUtil;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import q0.AbstractC1825k;
import q0.InterfaceC1828n;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: e1.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1435j implements Closeable {

    /* renamed from: z, reason: collision with root package name */
    private static boolean f15263z;

    /* renamed from: m, reason: collision with root package name */
    private final AbstractC1951a f15264m;

    /* renamed from: n, reason: collision with root package name */
    private final InterfaceC1828n f15265n;

    /* renamed from: o, reason: collision with root package name */
    private U0.c f15266o;

    /* renamed from: p, reason: collision with root package name */
    private int f15267p;

    /* renamed from: q, reason: collision with root package name */
    private int f15268q;

    /* renamed from: r, reason: collision with root package name */
    private int f15269r;

    /* renamed from: s, reason: collision with root package name */
    private int f15270s;

    /* renamed from: t, reason: collision with root package name */
    private int f15271t;

    /* renamed from: u, reason: collision with root package name */
    private int f15272u;

    /* renamed from: v, reason: collision with root package name */
    private Y0.b f15273v;

    /* renamed from: w, reason: collision with root package name */
    private ColorSpace f15274w;

    /* renamed from: x, reason: collision with root package name */
    private String f15275x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f15276y;

    public C1435j(AbstractC1951a abstractC1951a) {
        this.f15266o = U0.c.f4639d;
        this.f15267p = -1;
        this.f15268q = 0;
        this.f15269r = -1;
        this.f15270s = -1;
        this.f15271t = 1;
        this.f15272u = -1;
        AbstractC1825k.b(Boolean.valueOf(AbstractC1951a.Z(abstractC1951a)));
        this.f15264m = abstractC1951a.clone();
        this.f15265n = null;
    }

    private void Z() {
        U0.c cVarD = U0.e.d(M());
        this.f15266o = cVarD;
        S4.j jVarW0 = U0.b.b(cVarD) ? w0() : p0().getDimensions();
        if (cVarD == U0.b.f4623b && this.f15267p == -1) {
            if (jVarW0 != null) {
                int orientation = JfifUtil.getOrientation(M());
                this.f15268q = orientation;
                this.f15267p = JfifUtil.getAutoRotateAngleFromOrientation(orientation);
                return;
            }
            return;
        }
        if (cVarD == U0.b.f4633l && this.f15267p == -1) {
            int orientation2 = HeifExifUtil.getOrientation(M());
            this.f15268q = orientation2;
            this.f15267p = JfifUtil.getAutoRotateAngleFromOrientation(orientation2);
        } else if (this.f15267p == -1) {
            this.f15267p = 0;
        }
    }

    public static boolean g0(C1435j c1435j) {
        return c1435j.f15267p >= 0 && c1435j.f15269r >= 0 && c1435j.f15270s >= 0;
    }

    public static C1435j h(C1435j c1435j) {
        if (c1435j != null) {
            return c1435j.f();
        }
        return null;
    }

    public static void i(C1435j c1435j) {
        if (c1435j != null) {
            c1435j.close();
        }
    }

    public static boolean i0(C1435j c1435j) {
        return c1435j != null && c1435j.h0();
    }

    private void n0() {
        if (this.f15269r < 0 || this.f15270s < 0) {
            j0();
        }
    }

    private ImageMetaData p0() throws Throwable {
        InputStream inputStreamM;
        try {
            inputStreamM = M();
        } catch (Throwable th) {
            th = th;
            inputStreamM = null;
        }
        try {
            ImageMetaData imageMetaDataDecodeDimensionsAndColorSpace = BitmapUtil.decodeDimensionsAndColorSpace(inputStreamM);
            this.f15274w = imageMetaDataDecodeDimensionsAndColorSpace.getColorSpace();
            S4.j dimensions = imageMetaDataDecodeDimensionsAndColorSpace.getDimensions();
            if (dimensions != null) {
                this.f15269r = ((Integer) dimensions.a()).intValue();
                this.f15270s = ((Integer) dimensions.b()).intValue();
            }
            if (inputStreamM != null) {
                try {
                    inputStreamM.close();
                } catch (IOException unused) {
                }
            }
            return imageMetaDataDecodeDimensionsAndColorSpace;
        } catch (Throwable th2) {
            th = th2;
            if (inputStreamM != null) {
                try {
                    inputStreamM.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    private S4.j w0() {
        InputStream inputStreamM = M();
        if (inputStreamM == null) {
            return null;
        }
        S4.j size = WebpUtil.getSize(inputStreamM);
        if (size != null) {
            this.f15269r = ((Integer) size.a()).intValue();
            this.f15270s = ((Integer) size.b()).intValue();
        }
        return size;
    }

    public void A0(U0.c cVar) {
        this.f15266o = cVar;
    }

    public void B0(int i6) {
        this.f15267p = i6;
    }

    public void C0(int i6) {
        this.f15271t = i6;
    }

    public String D(int i6) {
        AbstractC1951a abstractC1951aT = t();
        if (abstractC1951aT == null) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        int iMin = Math.min(V(), i6);
        byte[] bArr = new byte[iMin];
        try {
            PooledByteBuffer pooledByteBuffer = (PooledByteBuffer) abstractC1951aT.V();
            if (pooledByteBuffer == null) {
                return PointerEventHelper.POINTER_TYPE_UNKNOWN;
            }
            pooledByteBuffer.g(0, bArr, 0, iMin);
            abstractC1951aT.close();
            StringBuilder sb = new StringBuilder(iMin * 2);
            for (int i7 = 0; i7 < iMin; i7++) {
                sb.append(String.format("%02X", Byte.valueOf(bArr[i7])));
            }
            return sb.toString();
        } finally {
            abstractC1951aT.close();
        }
    }

    public void D0(String str) {
        this.f15275x = str;
    }

    public void E0(int i6) {
        this.f15269r = i6;
    }

    public U0.c F() {
        n0();
        return this.f15266o;
    }

    public InputStream M() {
        InterfaceC1828n interfaceC1828n = this.f15265n;
        if (interfaceC1828n != null) {
            return (InputStream) interfaceC1828n.get();
        }
        AbstractC1951a abstractC1951aR = AbstractC1951a.R(this.f15264m);
        if (abstractC1951aR == null) {
            return null;
        }
        try {
            return new t0.i((PooledByteBuffer) abstractC1951aR.V());
        } finally {
            AbstractC1951a.T(abstractC1951aR);
        }
    }

    public InputStream R() {
        return (InputStream) AbstractC1825k.g(M());
    }

    public int T() {
        return this.f15271t;
    }

    public int V() {
        AbstractC1951a abstractC1951a = this.f15264m;
        return (abstractC1951a == null || abstractC1951a.V() == null) ? this.f15272u : ((PooledByteBuffer) this.f15264m.V()).size();
    }

    public String W() {
        return this.f15275x;
    }

    protected boolean Y() {
        return this.f15276y;
    }

    public int b() {
        n0();
        return this.f15270s;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC1951a.T(this.f15264m);
    }

    public int e() {
        n0();
        return this.f15269r;
    }

    public boolean e0(int i6) {
        U0.c cVar = this.f15266o;
        if ((cVar != U0.b.f4623b && cVar != U0.b.f4634m) || this.f15265n != null) {
            return true;
        }
        AbstractC1825k.g(this.f15264m);
        PooledByteBuffer pooledByteBuffer = (PooledByteBuffer) this.f15264m.V();
        return i6 >= 2 && pooledByteBuffer.d(i6 + (-2)) == -1 && pooledByteBuffer.d(i6 - 1) == -39;
    }

    public C1435j f() {
        C1435j c1435j;
        InterfaceC1828n interfaceC1828n = this.f15265n;
        if (interfaceC1828n != null) {
            c1435j = new C1435j(interfaceC1828n, this.f15272u);
        } else {
            AbstractC1951a abstractC1951aR = AbstractC1951a.R(this.f15264m);
            if (abstractC1951aR == null) {
                c1435j = null;
            } else {
                try {
                    c1435j = new C1435j(abstractC1951aR);
                } finally {
                    AbstractC1951a.T(abstractC1951aR);
                }
            }
        }
        if (c1435j != null) {
            c1435j.k(this);
        }
        return c1435j;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean h0() {
        /*
            r1 = this;
            monitor-enter(r1)
            u0.a r0 = r1.f15264m     // Catch: java.lang.Throwable -> L10
            boolean r0 = u0.AbstractC1951a.Z(r0)     // Catch: java.lang.Throwable -> L10
            if (r0 != 0) goto L12
            q0.n r0 = r1.f15265n     // Catch: java.lang.Throwable -> L10
            if (r0 == 0) goto Le
            goto L12
        Le:
            r0 = 0
            goto L13
        L10:
            r0 = move-exception
            goto L15
        L12:
            r0 = 1
        L13:
            monitor-exit(r1)
            return r0
        L15:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: e1.C1435j.h0():boolean");
    }

    public void j0() {
        if (!f15263z) {
            Z();
        } else {
            if (this.f15276y) {
                return;
            }
            Z();
            this.f15276y = true;
        }
    }

    public void k(C1435j c1435j) {
        this.f15266o = c1435j.F();
        this.f15269r = c1435j.e();
        this.f15270s = c1435j.b();
        this.f15267p = c1435j.q();
        this.f15268q = c1435j.v0();
        this.f15271t = c1435j.T();
        this.f15272u = c1435j.V();
        this.f15273v = c1435j.x();
        this.f15274w = c1435j.y();
        this.f15276y = c1435j.Y();
    }

    public int q() {
        n0();
        return this.f15267p;
    }

    public AbstractC1951a t() {
        return AbstractC1951a.R(this.f15264m);
    }

    public int v0() {
        n0();
        return this.f15268q;
    }

    public Y0.b x() {
        return this.f15273v;
    }

    public void x0(Y0.b bVar) {
        this.f15273v = bVar;
    }

    public ColorSpace y() {
        n0();
        return this.f15274w;
    }

    public void y0(int i6) {
        this.f15268q = i6;
    }

    public void z0(int i6) {
        this.f15270s = i6;
    }

    public C1435j(InterfaceC1828n interfaceC1828n) {
        this.f15266o = U0.c.f4639d;
        this.f15267p = -1;
        this.f15268q = 0;
        this.f15269r = -1;
        this.f15270s = -1;
        this.f15271t = 1;
        this.f15272u = -1;
        AbstractC1825k.g(interfaceC1828n);
        this.f15264m = null;
        this.f15265n = interfaceC1828n;
    }

    public C1435j(InterfaceC1828n interfaceC1828n, int i6) {
        this(interfaceC1828n);
        this.f15272u = i6;
    }
}
