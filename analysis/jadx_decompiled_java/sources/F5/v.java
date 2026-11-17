package F5;

import z5.InterfaceC2164c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class v extends C5.b implements E5.e {

    /* renamed from: a, reason: collision with root package name */
    private final g f1244a;

    /* renamed from: b, reason: collision with root package name */
    private final E5.b f1245b;

    /* renamed from: c, reason: collision with root package name */
    private final A f1246c;

    /* renamed from: d, reason: collision with root package name */
    private final E5.e[] f1247d;

    /* renamed from: e, reason: collision with root package name */
    private final G5.b f1248e;

    /* renamed from: f, reason: collision with root package name */
    private final E5.d f1249f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1250g;

    /* renamed from: h, reason: collision with root package name */
    private String f1251h;

    /* renamed from: i, reason: collision with root package name */
    private String f1252i;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1253a;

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
            f1253a = iArr;
        }
    }

    public v(g composer, E5.b json, A mode, E5.e[] eVarArr) {
        kotlin.jvm.internal.m.f(composer, "composer");
        kotlin.jvm.internal.m.f(json, "json");
        kotlin.jvm.internal.m.f(mode, "mode");
        this.f1244a = composer;
        this.f1245b = json;
        this.f1246c = mode;
        this.f1247d = eVarArr;
        this.f1248e = m().d();
        this.f1249f = m().c();
        int iOrdinal = mode.ordinal();
        if (eVarArr != null) {
            E5.e eVar = eVarArr[iOrdinal];
            if (eVar == null && eVar == this) {
                return;
            }
            eVarArr[iOrdinal] = this;
        }
    }

    private final void u(String str, String str2) {
        this.f1244a.c();
        r(str);
        this.f1244a.e(':');
        this.f1244a.m();
        r(str2);
    }

    @Override // C5.d
    public void a(B5.d descriptor) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        if (this.f1246c.f1204n != 0) {
            this.f1244a.n();
            this.f1244a.d();
            this.f1244a.e(this.f1246c.f1204n);
        }
    }

    @Override // C5.f
    public C5.d b(B5.d descriptor) {
        E5.e eVar;
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        A aB = B.b(m(), descriptor);
        char c6 = aB.f1203m;
        if (c6 != 0) {
            this.f1244a.e(c6);
            this.f1244a.b();
        }
        String str = this.f1251h;
        if (str != null) {
            String strA = this.f1252i;
            if (strA == null) {
                strA = descriptor.a();
            }
            u(str, strA);
            this.f1251h = null;
            this.f1252i = null;
        }
        if (this.f1246c == aB) {
            return this;
        }
        E5.e[] eVarArr = this.f1247d;
        return (eVarArr == null || (eVar = eVarArr[aB.ordinal()]) == null) ? new v(this.f1244a, m(), aB, this.f1247d) : eVar;
    }

    @Override // C5.f
    public void c() {
        this.f1244a.i("null");
    }

    @Override // C5.f
    public void e(double d6) {
        if (this.f1250g) {
            r(String.valueOf(d6));
        } else {
            this.f1244a.f(d6);
        }
        if (this.f1249f.b()) {
            return;
        }
        if (Double.isInfinite(d6) || Double.isNaN(d6)) {
            throw n.a(Double.valueOf(d6), this.f1244a.f1216a.toString());
        }
    }

    @Override // C5.f
    public void f(boolean z6) {
        if (this.f1250g) {
            r(String.valueOf(z6));
        } else {
            this.f1244a.j(z6);
        }
    }

    @Override // C5.b, C5.d
    public void g(B5.d descriptor, int i6, InterfaceC2164c serializer, Object obj) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        kotlin.jvm.internal.m.f(serializer, "serializer");
        if (obj != null || this.f1249f.j()) {
            super.g(descriptor, i6, serializer, obj);
        }
    }

    @Override // C5.d
    public boolean h(B5.d descriptor, int i6) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        return this.f1249f.i();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    @Override // C5.b, C5.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void j(z5.InterfaceC2164c r3, java.lang.Object r4) {
        /*
            r2 = this;
            java.lang.String r0 = "serializer"
            kotlin.jvm.internal.m.f(r3, r0)
            E5.b r0 = r2.m()
            E5.d r0 = r0.c()
            boolean r0 = r0.p()
            if (r0 == 0) goto L17
            r3.d(r2, r4)
            return
        L17:
            E5.b r0 = r2.m()
            E5.d r0 = r0.c()
            E5.a r0 = r0.f()
            int[] r1 = F5.t.a.f1233a
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L5f
            r1 = 2
            if (r0 == r1) goto L5f
            r1 = 3
            if (r0 != r1) goto L59
            B5.d r0 = r3.a()
            B5.f r0 = r0.e()
            B5.g$a r1 = B5.g.a.f202a
            boolean r1 = kotlin.jvm.internal.m.b(r0, r1)
            if (r1 != 0) goto L4c
            B5.g$d r1 = B5.g.d.f205a
            boolean r0 = kotlin.jvm.internal.m.b(r0, r1)
            if (r0 == 0) goto L5f
        L4c:
            B5.d r0 = r3.a()
            E5.b r1 = r2.m()
            java.lang.String r0 = F5.t.a(r0, r1)
            goto L60
        L59:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L5f:
            r0 = 0
        L60:
            if (r0 == 0) goto L6e
            B5.d r1 = r3.a()
            java.lang.String r1 = r1.a()
            r2.f1251h = r0
            r2.f1252i = r1
        L6e:
            r3.d(r2, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: F5.v.j(z5.c, java.lang.Object):void");
    }

    @Override // E5.e
    public E5.b m() {
        return this.f1245b;
    }

    @Override // C5.b, C5.f
    public void n(int i6) {
        if (this.f1250g) {
            r(String.valueOf(i6));
        } else {
            this.f1244a.g(i6);
        }
    }

    @Override // C5.b, C5.f
    public void q(long j6) {
        if (this.f1250g) {
            r(String.valueOf(j6));
        } else {
            this.f1244a.h(j6);
        }
    }

    @Override // C5.b, C5.f
    public void r(String value) {
        kotlin.jvm.internal.m.f(value, "value");
        this.f1244a.k(value);
    }

    @Override // C5.b
    public boolean s(B5.d descriptor, int i6) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        int i7 = a.f1253a[this.f1246c.ordinal()];
        if (i7 != 1) {
            boolean z6 = false;
            if (i7 != 2) {
                if (i7 != 3) {
                    if (!this.f1244a.a()) {
                        this.f1244a.e(',');
                    }
                    this.f1244a.c();
                    r(p.g(descriptor, m(), i6));
                    this.f1244a.e(':');
                    this.f1244a.m();
                } else {
                    if (i6 == 0) {
                        this.f1250g = true;
                    }
                    if (i6 == 1) {
                        this.f1244a.e(',');
                        this.f1244a.m();
                        this.f1250g = false;
                    }
                }
            } else if (this.f1244a.a()) {
                this.f1250g = true;
                this.f1244a.c();
            } else {
                if (i6 % 2 == 0) {
                    this.f1244a.e(',');
                    this.f1244a.c();
                    z6 = true;
                } else {
                    this.f1244a.e(':');
                    this.f1244a.m();
                }
                this.f1250g = z6;
            }
        } else {
            if (!this.f1244a.a()) {
                this.f1244a.e(',');
            }
            this.f1244a.c();
        }
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public v(l output, E5.b json, A mode, E5.e[] modeReuseCache) {
        this(i.a(output, json), json, mode, modeReuseCache);
        kotlin.jvm.internal.m.f(output, "output");
        kotlin.jvm.internal.m.f(json, "json");
        kotlin.jvm.internal.m.f(mode, "mode");
        kotlin.jvm.internal.m.f(modeReuseCache, "modeReuseCache");
    }
}
