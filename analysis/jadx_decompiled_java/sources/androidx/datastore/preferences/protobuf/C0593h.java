package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import androidx.datastore.preferences.protobuf.h0;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.views.text.TextAttributeProps;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0593h implements V {

    /* renamed from: a, reason: collision with root package name */
    private final AbstractC0592g f8461a;

    /* renamed from: b, reason: collision with root package name */
    private int f8462b;

    /* renamed from: c, reason: collision with root package name */
    private int f8463c;

    /* renamed from: d, reason: collision with root package name */
    private int f8464d = 0;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.h$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8465a;

        static {
            int[] iArr = new int[h0.b.values().length];
            f8465a = iArr;
            try {
                iArr[h0.b.f8484v.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8465a[h0.b.f8488z.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8465a[h0.b.f8477o.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8465a[h0.b.f8471B.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8465a[h0.b.f8483u.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8465a[h0.b.f8482t.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8465a[h0.b.f8478p.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8465a[h0.b.f8481s.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8465a[h0.b.f8479q.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8465a[h0.b.f8487y.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8465a[h0.b.f8472C.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8465a[h0.b.f8473D.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f8465a[h0.b.f8474E.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f8465a[h0.b.f8475F.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f8465a[h0.b.f8485w.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f8465a[h0.b.f8470A.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f8465a[h0.b.f8480r.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    private C0593h(AbstractC0592g abstractC0592g) {
        AbstractC0592g abstractC0592g2 = (AbstractC0592g) AbstractC0604t.b(abstractC0592g, "input");
        this.f8461a = abstractC0592g2;
        abstractC0592g2.f8441d = this;
    }

    public static C0593h O(AbstractC0592g abstractC0592g) {
        C0593h c0593h = abstractC0592g.f8441d;
        return c0593h != null ? c0593h : new C0593h(abstractC0592g);
    }

    private void P(Object obj, W w6, C0597l c0597l) {
        int i6 = this.f8463c;
        this.f8463c = h0.c(h0.a(this.f8462b), 4);
        try {
            w6.b(obj, this, c0597l);
            if (this.f8462b == this.f8463c) {
            } else {
                throw InvalidProtocolBufferException.h();
            }
        } finally {
            this.f8463c = i6;
        }
    }

    private void Q(Object obj, W w6, C0597l c0597l) throws InvalidProtocolBufferException {
        int iD = this.f8461a.D();
        AbstractC0592g abstractC0592g = this.f8461a;
        if (abstractC0592g.f8438a >= abstractC0592g.f8439b) {
            throw InvalidProtocolBufferException.i();
        }
        int iM = abstractC0592g.m(iD);
        this.f8461a.f8438a++;
        w6.b(obj, this, c0597l);
        this.f8461a.a(0);
        r5.f8438a--;
        this.f8461a.l(iM);
    }

    private Object R(h0.b bVar, Class cls, C0597l c0597l) {
        switch (a.f8465a[bVar.ordinal()]) {
            case 1:
                return Boolean.valueOf(h());
            case 2:
                return C();
            case 3:
                return Double.valueOf(readDouble());
            case 4:
                return Integer.valueOf(r());
            case 5:
                return Integer.valueOf(g());
            case 6:
                return Long.valueOf(c());
            case 7:
                return Float.valueOf(readFloat());
            case 8:
                return Integer.valueOf(E());
            case 9:
                return Long.valueOf(L());
            case 10:
                return U(cls, c0597l);
            case 11:
                return Integer.valueOf(H());
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                return Long.valueOf(i());
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                return Integer.valueOf(v());
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                return Long.valueOf(w());
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                return M();
            case 16:
                return Integer.valueOf(k());
            case 17:
                return Long.valueOf(b());
            default:
                throw new IllegalArgumentException("unsupported field type.");
        }
    }

    private Object S(W w6, C0597l c0597l) {
        Object objH = w6.h();
        P(objH, w6, c0597l);
        w6.c(objH);
        return objH;
    }

    private Object T(W w6, C0597l c0597l) throws InvalidProtocolBufferException {
        Object objH = w6.h();
        Q(objH, w6, c0597l);
        w6.c(objH);
        return objH;
    }

    private void W(int i6) throws InvalidProtocolBufferException {
        if (this.f8461a.e() != i6) {
            throw InvalidProtocolBufferException.m();
        }
    }

    private void X(int i6) throws InvalidProtocolBufferException.InvalidWireTypeException {
        if (h0.b(this.f8462b) != i6) {
            throw InvalidProtocolBufferException.e();
        }
    }

    private void Y(int i6) throws InvalidProtocolBufferException {
        if ((i6 & 3) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    private void Z(int i6) throws InvalidProtocolBufferException {
        if ((i6 & 7) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void A(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(list, false);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void B(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        V(list, true);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public AbstractC0591f C() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(2);
        return this.f8461a.o();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void D(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = h0.b(this.f8462b);
        if (iB == 2) {
            int iD = this.f8461a.D();
            Y(iD);
            int iE = this.f8461a.e() + iD;
            do {
                list.add(Float.valueOf(this.f8461a.t()));
            } while (this.f8461a.e() < iE);
            return;
        }
        if (iB != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(Float.valueOf(this.f8461a.t()));
            if (this.f8461a.f()) {
                return;
            } else {
                iC = this.f8461a.C();
            }
        } while (iC == this.f8462b);
        this.f8464d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public int E() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f8461a.u();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void F(List list, W w6, C0597l c0597l) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iC;
        if (h0.b(this.f8462b) != 3) {
            throw InvalidProtocolBufferException.e();
        }
        int i6 = this.f8462b;
        do {
            list.add(S(w6, c0597l));
            if (this.f8461a.f() || this.f8464d != 0) {
                return;
            } else {
                iC = this.f8461a.C();
            }
        } while (iC == i6);
        this.f8464d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public boolean G() {
        int i6;
        if (this.f8461a.f() || (i6 = this.f8462b) == this.f8463c) {
            return false;
        }
        return this.f8461a.F(i6);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public int H() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(5);
        return this.f8461a.w();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void I(List list) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iC;
        if (h0.b(this.f8462b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(C());
            if (this.f8461a.f()) {
                return;
            } else {
                iC = this.f8461a.C();
            }
        } while (iC == this.f8462b);
        this.f8464d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void J(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = h0.b(this.f8462b);
        if (iB == 1) {
            do {
                list.add(Double.valueOf(this.f8461a.p()));
                if (this.f8461a.f()) {
                    return;
                } else {
                    iC = this.f8461a.C();
                }
            } while (iC == this.f8462b);
            this.f8464d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD = this.f8461a.D();
        Z(iD);
        int iE = this.f8461a.e() + iD;
        do {
            list.add(Double.valueOf(this.f8461a.p()));
        } while (this.f8461a.e() < iE);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void K(List list, W w6, C0597l c0597l) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iC;
        if (h0.b(this.f8462b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int i6 = this.f8462b;
        do {
            list.add(T(w6, c0597l));
            if (this.f8461a.f() || this.f8464d != 0) {
                return;
            } else {
                iC = this.f8461a.C();
            }
        } while (iC == i6);
        this.f8464d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public long L() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f8461a.v();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public String M() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(2);
        return this.f8461a.B();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void N(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = h0.b(this.f8462b);
        if (iB == 1) {
            do {
                list.add(Long.valueOf(this.f8461a.s()));
                if (this.f8461a.f()) {
                    return;
                } else {
                    iC = this.f8461a.C();
                }
            } while (iC == this.f8462b);
            this.f8464d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD = this.f8461a.D();
        Z(iD);
        int iE = this.f8461a.e() + iD;
        do {
            list.add(Long.valueOf(this.f8461a.s()));
        } while (this.f8461a.e() < iE);
    }

    public Object U(Class cls, C0597l c0597l) throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(2);
        return T(S.a().c(cls), c0597l);
    }

    public void V(List list, boolean z6) throws InvalidProtocolBufferException.InvalidWireTypeException {
        int iC;
        if (h0.b(this.f8462b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(z6 ? M() : y());
            if (this.f8461a.f()) {
                return;
            } else {
                iC = this.f8461a.C();
            }
        } while (iC == this.f8462b);
        this.f8464d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void a(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = h0.b(this.f8462b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f8461a.y()));
                if (this.f8461a.f()) {
                    return;
                } else {
                    iC = this.f8461a.C();
                }
            } while (iC == this.f8462b);
            this.f8464d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f8461a.e() + this.f8461a.D();
        do {
            list.add(Integer.valueOf(this.f8461a.y()));
        } while (this.f8461a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public long b() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f8461a.E();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public long c() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(1);
        return this.f8461a.s();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void d(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = h0.b(this.f8462b);
        if (iB == 2) {
            int iD = this.f8461a.D();
            Y(iD);
            int iE = this.f8461a.e() + iD;
            do {
                list.add(Integer.valueOf(this.f8461a.w()));
            } while (this.f8461a.e() < iE);
            return;
        }
        if (iB != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(Integer.valueOf(this.f8461a.w()));
            if (this.f8461a.f()) {
                return;
            } else {
                iC = this.f8461a.C();
            }
        } while (iC == this.f8462b);
        this.f8464d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void e(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = h0.b(this.f8462b);
        if (iB == 0) {
            do {
                list.add(Long.valueOf(this.f8461a.z()));
                if (this.f8461a.f()) {
                    return;
                } else {
                    iC = this.f8461a.C();
                }
            } while (iC == this.f8462b);
            this.f8464d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f8461a.e() + this.f8461a.D();
        do {
            list.add(Long.valueOf(this.f8461a.z()));
        } while (this.f8461a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void f(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = h0.b(this.f8462b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f8461a.D()));
                if (this.f8461a.f()) {
                    return;
                } else {
                    iC = this.f8461a.C();
                }
            } while (iC == this.f8462b);
            this.f8464d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f8461a.e() + this.f8461a.D();
        do {
            list.add(Integer.valueOf(this.f8461a.D()));
        } while (this.f8461a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public int g() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(5);
        return this.f8461a.r();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public boolean h() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f8461a.n();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public long i() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(1);
        return this.f8461a.x();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void j(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = h0.b(this.f8462b);
        if (iB == 0) {
            do {
                list.add(Long.valueOf(this.f8461a.E()));
                if (this.f8461a.f()) {
                    return;
                } else {
                    iC = this.f8461a.C();
                }
            } while (iC == this.f8462b);
            this.f8464d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f8461a.e() + this.f8461a.D();
        do {
            list.add(Long.valueOf(this.f8461a.E()));
        } while (this.f8461a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public int k() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f8461a.D();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void l(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = h0.b(this.f8462b);
        if (iB == 0) {
            do {
                list.add(Long.valueOf(this.f8461a.v()));
                if (this.f8461a.f()) {
                    return;
                } else {
                    iC = this.f8461a.C();
                }
            } while (iC == this.f8462b);
            this.f8464d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f8461a.e() + this.f8461a.D();
        do {
            list.add(Long.valueOf(this.f8461a.v()));
        } while (this.f8461a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void m(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = h0.b(this.f8462b);
        if (iB == 1) {
            do {
                list.add(Long.valueOf(this.f8461a.x()));
                if (this.f8461a.f()) {
                    return;
                } else {
                    iC = this.f8461a.C();
                }
            } while (iC == this.f8462b);
            this.f8464d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD = this.f8461a.D();
        Z(iD);
        int iE = this.f8461a.e() + iD;
        do {
            list.add(Long.valueOf(this.f8461a.x()));
        } while (this.f8461a.e() < iE);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void n(Object obj, W w6, C0597l c0597l) throws InvalidProtocolBufferException {
        X(2);
        Q(obj, w6, c0597l);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void o(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = h0.b(this.f8462b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f8461a.u()));
                if (this.f8461a.f()) {
                    return;
                } else {
                    iC = this.f8461a.C();
                }
            } while (iC == this.f8462b);
            this.f8464d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f8461a.e() + this.f8461a.D();
        do {
            list.add(Integer.valueOf(this.f8461a.u()));
        } while (this.f8461a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void p(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = h0.b(this.f8462b);
        if (iB == 0) {
            do {
                list.add(Integer.valueOf(this.f8461a.q()));
                if (this.f8461a.f()) {
                    return;
                } else {
                    iC = this.f8461a.C();
                }
            } while (iC == this.f8462b);
            this.f8464d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f8461a.e() + this.f8461a.D();
        do {
            list.add(Integer.valueOf(this.f8461a.q()));
        } while (this.f8461a.e() < iE);
        W(iE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x005e, code lost:
    
        r8.put(r2, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0061, code lost:
    
        r7.f8461a.l(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0066, code lost:
    
        return;
     */
    @Override // androidx.datastore.preferences.protobuf.V
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void q(java.util.Map r8, androidx.datastore.preferences.protobuf.A.a r9, androidx.datastore.preferences.protobuf.C0597l r10) throws androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException {
        /*
            r7 = this;
            r0 = 2
            r7.X(r0)
            androidx.datastore.preferences.protobuf.g r1 = r7.f8461a
            int r1 = r1.D()
            androidx.datastore.preferences.protobuf.g r2 = r7.f8461a
            int r1 = r2.m(r1)
            java.lang.Object r2 = r9.f8309b
            java.lang.Object r3 = r9.f8311d
        L14:
            int r4 = r7.z()     // Catch: java.lang.Throwable -> L3a
            r5 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r5) goto L5e
            androidx.datastore.preferences.protobuf.g r5 = r7.f8461a     // Catch: java.lang.Throwable -> L3a
            boolean r5 = r5.f()     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L26
            goto L5e
        L26:
            r5 = 1
            java.lang.String r6 = "Unable to parse map entry."
            if (r4 == r5) goto L49
            if (r4 == r0) goto L3c
            boolean r4 = r7.G()     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            if (r4 == 0) goto L34
            goto L14
        L34:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r4 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            r4.<init>(r6)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            throw r4     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
        L3a:
            r8 = move-exception
            goto L67
        L3c:
            androidx.datastore.preferences.protobuf.h0$b r4 = r9.f8310c     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Object r5 = r9.f8311d     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Class r5 = r5.getClass()     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            java.lang.Object r3 = r7.R(r4, r5, r10)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            goto L14
        L49:
            androidx.datastore.preferences.protobuf.h0$b r4 = r9.f8308a     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            r5 = 0
            java.lang.Object r2 = r7.R(r4, r5, r5)     // Catch: java.lang.Throwable -> L3a androidx.datastore.preferences.protobuf.InvalidProtocolBufferException.InvalidWireTypeException -> L51
            goto L14
        L51:
            boolean r4 = r7.G()     // Catch: java.lang.Throwable -> L3a
            if (r4 == 0) goto L58
            goto L14
        L58:
            androidx.datastore.preferences.protobuf.InvalidProtocolBufferException r8 = new androidx.datastore.preferences.protobuf.InvalidProtocolBufferException     // Catch: java.lang.Throwable -> L3a
            r8.<init>(r6)     // Catch: java.lang.Throwable -> L3a
            throw r8     // Catch: java.lang.Throwable -> L3a
        L5e:
            r8.put(r2, r3)     // Catch: java.lang.Throwable -> L3a
            androidx.datastore.preferences.protobuf.g r8 = r7.f8461a
            r8.l(r1)
            return
        L67:
            androidx.datastore.preferences.protobuf.g r9 = r7.f8461a
            r9.l(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.C0593h.q(java.util.Map, androidx.datastore.preferences.protobuf.A$a, androidx.datastore.preferences.protobuf.l):void");
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public int r() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f8461a.q();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public double readDouble() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(1);
        return this.f8461a.p();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public float readFloat() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(5);
        return this.f8461a.t();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void s(Object obj, W w6, C0597l c0597l) throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(3);
        P(obj, w6, c0597l);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public int t() {
        return this.f8462b;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void u(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = h0.b(this.f8462b);
        if (iB == 2) {
            int iD = this.f8461a.D();
            Y(iD);
            int iE = this.f8461a.e() + iD;
            do {
                list.add(Integer.valueOf(this.f8461a.r()));
            } while (this.f8461a.e() < iE);
            return;
        }
        if (iB != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(Integer.valueOf(this.f8461a.r()));
            if (this.f8461a.f()) {
                return;
            } else {
                iC = this.f8461a.C();
            }
        } while (iC == this.f8462b);
        this.f8464d = iC;
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public int v() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f8461a.y();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public long w() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(0);
        return this.f8461a.z();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public void x(List list) throws InvalidProtocolBufferException {
        int iC;
        int iB = h0.b(this.f8462b);
        if (iB == 0) {
            do {
                list.add(Boolean.valueOf(this.f8461a.n()));
                if (this.f8461a.f()) {
                    return;
                } else {
                    iC = this.f8461a.C();
                }
            } while (iC == this.f8462b);
            this.f8464d = iC;
            return;
        }
        if (iB != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iE = this.f8461a.e() + this.f8461a.D();
        do {
            list.add(Boolean.valueOf(this.f8461a.n()));
        } while (this.f8461a.e() < iE);
        W(iE);
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public String y() throws InvalidProtocolBufferException.InvalidWireTypeException {
        X(2);
        return this.f8461a.A();
    }

    @Override // androidx.datastore.preferences.protobuf.V
    public int z() {
        int i6 = this.f8464d;
        if (i6 != 0) {
            this.f8462b = i6;
            this.f8464d = 0;
        } else {
            this.f8462b = this.f8461a.C();
        }
        int i7 = this.f8462b;
        return (i7 == 0 || i7 == this.f8463c) ? ViewDefaults.NUMBER_OF_LINES : h0.a(i7);
    }
}
