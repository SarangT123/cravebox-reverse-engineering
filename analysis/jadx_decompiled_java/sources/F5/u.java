package F5;

import B5.f;
import com.facebook.react.uimanager.events.PointerEventHelper;
import kotlin.KotlinNothingValueException;
import kotlinx.serialization.MissingFieldException;
import m5.AbstractC1715h;
import z5.InterfaceC2162a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class u extends C5.a implements C5.e, C5.c {

    /* renamed from: a, reason: collision with root package name */
    private final E5.b f1234a;

    /* renamed from: b, reason: collision with root package name */
    private final A f1235b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0315a f1236c;

    /* renamed from: d, reason: collision with root package name */
    private final G5.b f1237d;

    /* renamed from: e, reason: collision with root package name */
    private int f1238e;

    /* renamed from: f, reason: collision with root package name */
    private a f1239f;

    /* renamed from: g, reason: collision with root package name */
    private final E5.d f1240g;

    /* renamed from: h, reason: collision with root package name */
    private final m f1241h;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public String f1242a;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1243a;

        static {
            int[] iArr = new int[A.values().length];
            try {
                iArr[A.f1198p.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[A.f1199q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[A.f1200r.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[A.f1197o.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f1243a = iArr;
        }
    }

    public u(E5.b json, A mode, AbstractC0315a lexer, B5.d descriptor, a aVar) {
        kotlin.jvm.internal.m.f(json, "json");
        kotlin.jvm.internal.m.f(mode, "mode");
        kotlin.jvm.internal.m.f(lexer, "lexer");
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        this.f1234a = json;
        this.f1235b = mode;
        this.f1236c = lexer;
        this.f1237d = json.d();
        this.f1238e = -1;
        this.f1239f = aVar;
        E5.d dVarC = json.c();
        this.f1240g = dVarC;
        this.f1241h = dVarC.j() ? null : new m(descriptor);
    }

    private final void A(B5.d dVar) {
        while (d(dVar) != -1) {
        }
    }

    private final boolean B(a aVar, String str) {
        return false;
    }

    private final void t() {
        if (this.f1236c.C() != 4) {
            return;
        }
        AbstractC0315a.v(this.f1236c, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final boolean u(B5.d dVar, int i6) {
        String strD;
        E5.b bVar = this.f1234a;
        boolean zJ = dVar.j(i6);
        B5.d dVarI = dVar.i(i6);
        if (zJ && !dVarI.c() && this.f1236c.K(true)) {
            return true;
        }
        if (!kotlin.jvm.internal.m.b(dVarI.e(), f.b.f201a) || ((dVarI.c() && this.f1236c.K(false)) || (strD = this.f1236c.D(this.f1240g.q())) == null)) {
            return false;
        }
        int iH = p.h(dVarI, bVar, strD);
        boolean z6 = !bVar.c().j() && dVarI.c();
        if (iH == -3 && (zJ || z6)) {
            this.f1236c.n();
            return true;
        }
        return false;
    }

    private final int v() {
        boolean zJ = this.f1236c.J();
        if (!this.f1236c.e()) {
            if (!zJ || this.f1234a.c().d()) {
                return -1;
            }
            n.e(this.f1236c, "array");
            throw new KotlinNothingValueException();
        }
        int i6 = this.f1238e;
        if (i6 != -1 && !zJ) {
            AbstractC0315a.v(this.f1236c, "Expected end of the array or comma", 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
        int i7 = i6 + 1;
        this.f1238e = i7;
        return i7;
    }

    private final int w() {
        int i6 = this.f1238e;
        boolean zJ = false;
        boolean z6 = i6 % 2 != 0;
        if (!z6) {
            this.f1236c.k(':');
        } else if (i6 != -1) {
            zJ = this.f1236c.J();
        }
        if (!this.f1236c.e()) {
            if (!zJ || this.f1234a.c().d()) {
                return -1;
            }
            n.f(this.f1236c, null, 1, null);
            throw new KotlinNothingValueException();
        }
        if (z6) {
            if (this.f1238e == -1) {
                AbstractC0315a abstractC0315a = this.f1236c;
                int i7 = abstractC0315a.f1205a;
                if (zJ) {
                    AbstractC0315a.v(abstractC0315a, "Unexpected leading comma", i7, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            } else {
                AbstractC0315a abstractC0315a2 = this.f1236c;
                boolean z7 = zJ;
                int i8 = abstractC0315a2.f1205a;
                if (!z7) {
                    AbstractC0315a.v(abstractC0315a2, "Expected comma after the key-value pair", i8, null, 4, null);
                    throw new KotlinNothingValueException();
                }
            }
        }
        int i9 = this.f1238e + 1;
        this.f1238e = i9;
        return i9;
    }

    private final int x(B5.d dVar) {
        int iH;
        boolean zJ;
        boolean zJ2 = this.f1236c.J();
        while (true) {
            boolean z6 = true;
            if (!this.f1236c.e()) {
                if (zJ2 && !this.f1234a.c().d()) {
                    n.f(this.f1236c, null, 1, null);
                    throw new KotlinNothingValueException();
                }
                m mVar = this.f1241h;
                if (mVar != null) {
                    return mVar.d();
                }
                return -1;
            }
            String strY = y();
            this.f1236c.k(':');
            iH = p.h(dVar, this.f1234a, strY);
            if (iH == -3) {
                zJ = false;
            } else {
                if (!this.f1240g.g() || !u(dVar, iH)) {
                    break;
                }
                zJ = this.f1236c.J();
                z6 = false;
            }
            zJ2 = z6 ? z(strY) : zJ;
        }
        m mVar2 = this.f1241h;
        if (mVar2 != null) {
            mVar2.c(iH);
        }
        return iH;
    }

    private final String y() {
        return this.f1240g.q() ? this.f1236c.q() : this.f1236c.i();
    }

    private final boolean z(String str) {
        if (this.f1240g.k() || B(this.f1239f, str)) {
            this.f1236c.F(this.f1240g.q());
        } else {
            this.f1236c.y(str);
        }
        return this.f1236c.J();
    }

    @Override // C5.c
    public void a(B5.d descriptor) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        if (this.f1234a.c().k() && descriptor.f() == 0) {
            A(descriptor);
        }
        if (this.f1236c.J() && !this.f1234a.c().d()) {
            n.e(this.f1236c, PointerEventHelper.POINTER_TYPE_UNKNOWN);
            throw new KotlinNothingValueException();
        }
        this.f1236c.k(this.f1235b.f1204n);
        this.f1236c.f1206b.b();
    }

    @Override // C5.e
    public C5.c b(B5.d descriptor) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        A aB = B.b(this.f1234a, descriptor);
        this.f1236c.f1206b.c(descriptor);
        this.f1236c.k(aB.f1203m);
        t();
        int i6 = b.f1243a[aB.ordinal()];
        return (i6 == 1 || i6 == 2 || i6 == 3) ? new u(this.f1234a, aB, this.f1236c, descriptor, this.f1239f) : (this.f1235b == aB && this.f1234a.c().j()) ? this : new u(this.f1234a, aB, this.f1236c, descriptor, this.f1239f);
    }

    @Override // C5.e
    public boolean c() {
        return this.f1236c.g();
    }

    @Override // C5.c
    public int d(B5.d descriptor) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        int i6 = b.f1243a[this.f1235b.ordinal()];
        int iV = i6 != 2 ? i6 != 4 ? v() : x(descriptor) : w();
        if (this.f1235b != A.f1199q) {
            this.f1236c.f1206b.g(iV);
        }
        return iV;
    }

    @Override // C5.a, C5.e
    public int f() {
        long jL = this.f1236c.l();
        int i6 = (int) jL;
        if (jL == i6) {
            return i6;
        }
        AbstractC0315a.v(this.f1236c, "Failed to parse int for input '" + jL + '\'', 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    @Override // C5.a, C5.c
    public Object i(B5.d descriptor, int i6, InterfaceC2162a deserializer, Object obj) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        kotlin.jvm.internal.m.f(deserializer, "deserializer");
        boolean z6 = this.f1235b == A.f1199q && (i6 & 1) == 0;
        if (z6) {
            this.f1236c.f1206b.d();
        }
        Object objI = super.i(descriptor, i6, deserializer, obj);
        if (z6) {
            this.f1236c.f1206b.f(objI);
        }
        return objI;
    }

    @Override // C5.e
    public Void j() {
        return null;
    }

    @Override // C5.a, C5.e
    public String k() {
        return this.f1240g.q() ? this.f1236c.q() : this.f1236c.n();
    }

    @Override // C5.a, C5.e
    public Object l(InterfaceC2162a deserializer) {
        kotlin.jvm.internal.m.f(deserializer, "deserializer");
        try {
            return deserializer.e(this);
        } catch (MissingFieldException e6) {
            String message = e6.getMessage();
            kotlin.jvm.internal.m.c(message);
            if (AbstractC1715h.N(message, "at path", false, 2, null)) {
                throw e6;
            }
            throw new MissingFieldException(e6.a(), e6.getMessage() + " at path: " + this.f1236c.f1206b.a(), e6);
        }
    }

    @Override // C5.a, C5.e
    public long m() {
        return this.f1236c.l();
    }

    @Override // C5.e
    public boolean n() {
        m mVar = this.f1241h;
        return ((mVar != null ? mVar.b() : false) || AbstractC0315a.L(this.f1236c, false, 1, null)) ? false : true;
    }

    @Override // C5.e
    public double r() throws NumberFormatException {
        AbstractC0315a abstractC0315a = this.f1236c;
        String strP = abstractC0315a.p();
        try {
            double d6 = Double.parseDouble(strP);
            if (this.f1234a.c().b()) {
                return d6;
            }
            if (!Double.isInfinite(d6) && !Double.isNaN(d6)) {
                return d6;
            }
            n.i(this.f1236c, Double.valueOf(d6));
            throw new KotlinNothingValueException();
        } catch (IllegalArgumentException unused) {
            AbstractC0315a.v(abstractC0315a, "Failed to parse type 'double' for input '" + strP + '\'', 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }
}
