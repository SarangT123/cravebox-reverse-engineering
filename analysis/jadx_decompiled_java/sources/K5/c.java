package K5;

import H5.B;
import H5.C0345d;
import H5.D;
import H5.t;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: c, reason: collision with root package name */
    public static final a f2843c = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final B f2844a;

    /* renamed from: b, reason: collision with root package name */
    private final D f2845b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean a(H5.D r5, H5.B r6) {
            /*
                r4 = this;
                java.lang.String r0 = "response"
                kotlin.jvm.internal.m.f(r5, r0)
                java.lang.String r0 = "request"
                kotlin.jvm.internal.m.f(r6, r0)
                int r0 = r5.F()
                r1 = 200(0xc8, float:2.8E-43)
                r2 = 0
                if (r0 == r1) goto L65
                r1 = 410(0x19a, float:5.75E-43)
                if (r0 == r1) goto L65
                r1 = 414(0x19e, float:5.8E-43)
                if (r0 == r1) goto L65
                r1 = 501(0x1f5, float:7.02E-43)
                if (r0 == r1) goto L65
                r1 = 203(0xcb, float:2.84E-43)
                if (r0 == r1) goto L65
                r1 = 204(0xcc, float:2.86E-43)
                if (r0 == r1) goto L65
                r1 = 307(0x133, float:4.3E-43)
                if (r0 == r1) goto L3b
                r1 = 308(0x134, float:4.32E-43)
                if (r0 == r1) goto L65
                r1 = 404(0x194, float:5.66E-43)
                if (r0 == r1) goto L65
                r1 = 405(0x195, float:5.68E-43)
                if (r0 == r1) goto L65
                switch(r0) {
                    case 300: goto L65;
                    case 301: goto L65;
                    case 302: goto L3b;
                    default: goto L3a;
                }
            L3a:
                return r2
            L3b:
                java.lang.String r0 = "Expires"
                r1 = 2
                r3 = 0
                java.lang.String r0 = H5.D.W(r5, r0, r3, r1, r3)
                if (r0 != 0) goto L65
                H5.d r0 = r5.x()
                int r0 = r0.c()
                r1 = -1
                if (r0 != r1) goto L65
                H5.d r0 = r5.x()
                boolean r0 = r0.b()
                if (r0 != 0) goto L65
                H5.d r0 = r5.x()
                boolean r0 = r0.a()
                if (r0 != 0) goto L65
                return r2
            L65:
                H5.d r5 = r5.x()
                boolean r5 = r5.h()
                if (r5 != 0) goto L7b
                H5.d r5 = r6.f()
                boolean r5 = r5.h()
                if (r5 != 0) goto L7b
                r5 = 1
                return r5
            L7b:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: K5.c.a.a(H5.D, H5.B):boolean");
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private Date f2846a;

        /* renamed from: b, reason: collision with root package name */
        private String f2847b;

        /* renamed from: c, reason: collision with root package name */
        private Date f2848c;

        /* renamed from: d, reason: collision with root package name */
        private String f2849d;

        /* renamed from: e, reason: collision with root package name */
        private Date f2850e;

        /* renamed from: f, reason: collision with root package name */
        private long f2851f;

        /* renamed from: g, reason: collision with root package name */
        private long f2852g;

        /* renamed from: h, reason: collision with root package name */
        private String f2853h;

        /* renamed from: i, reason: collision with root package name */
        private int f2854i;

        /* renamed from: j, reason: collision with root package name */
        private final long f2855j;

        /* renamed from: k, reason: collision with root package name */
        private final B f2856k;

        /* renamed from: l, reason: collision with root package name */
        private final D f2857l;

        public b(long j6, B request, D d6) {
            m.f(request, "request");
            this.f2855j = j6;
            this.f2856k = request;
            this.f2857l = d6;
            this.f2854i = -1;
            if (d6 != null) {
                this.f2851f = d6.w0();
                this.f2852g = d6.n0();
                t tVarY = d6.Y();
                int size = tVarY.size();
                for (int i6 = 0; i6 < size; i6++) {
                    String strE = tVarY.e(i6);
                    String strL = tVarY.l(i6);
                    if (AbstractC1715h.w(strE, "Date", true)) {
                        this.f2846a = N5.c.a(strL);
                        this.f2847b = strL;
                    } else if (AbstractC1715h.w(strE, "Expires", true)) {
                        this.f2850e = N5.c.a(strL);
                    } else if (AbstractC1715h.w(strE, "Last-Modified", true)) {
                        this.f2848c = N5.c.a(strL);
                        this.f2849d = strL;
                    } else if (AbstractC1715h.w(strE, "ETag", true)) {
                        this.f2853h = strL;
                    } else if (AbstractC1715h.w(strE, "Age", true)) {
                        this.f2854i = I5.c.U(strL, -1);
                    }
                }
            }
        }

        private final long a() {
            Date date = this.f2846a;
            long jMax = date != null ? Math.max(0L, this.f2852g - date.getTime()) : 0L;
            int i6 = this.f2854i;
            if (i6 != -1) {
                jMax = Math.max(jMax, TimeUnit.SECONDS.toMillis(i6));
            }
            long j6 = this.f2852g;
            return jMax + (j6 - this.f2851f) + (this.f2855j - j6);
        }

        private final c c() {
            String str;
            if (this.f2857l == null) {
                return new c(this.f2856k, null);
            }
            if (this.f2856k.k() && this.f2857l.R() == null) {
                return new c(this.f2856k, null);
            }
            if (!c.f2843c.a(this.f2857l, this.f2856k)) {
                return new c(this.f2856k, null);
            }
            C0345d c0345dF = this.f2856k.f();
            if (c0345dF.g() || e(this.f2856k)) {
                return new c(this.f2856k, null);
            }
            C0345d c0345dX = this.f2857l.x();
            long jA = a();
            long jD = d();
            if (c0345dF.c() != -1) {
                jD = Math.min(jD, TimeUnit.SECONDS.toMillis(c0345dF.c()));
            }
            long millis = 0;
            long millis2 = c0345dF.e() != -1 ? TimeUnit.SECONDS.toMillis(c0345dF.e()) : 0L;
            if (!c0345dX.f() && c0345dF.d() != -1) {
                millis = TimeUnit.SECONDS.toMillis(c0345dF.d());
            }
            if (!c0345dX.g()) {
                long j6 = millis2 + jA;
                if (j6 < millis + jD) {
                    D.a aVarH0 = this.f2857l.h0();
                    if (j6 >= jD) {
                        aVarH0.a("Warning", "110 HttpURLConnection \"Response is stale\"");
                    }
                    if (jA > 86400000 && f()) {
                        aVarH0.a("Warning", "113 HttpURLConnection \"Heuristic expiration\"");
                    }
                    return new c(null, aVarH0.c());
                }
            }
            String str2 = this.f2853h;
            if (str2 != null) {
                str = "If-None-Match";
            } else {
                if (this.f2848c != null) {
                    str2 = this.f2849d;
                } else {
                    if (this.f2846a == null) {
                        return new c(this.f2856k, null);
                    }
                    str2 = this.f2847b;
                }
                str = "If-Modified-Since";
            }
            t.a aVarI = this.f2856k.i().i();
            m.c(str2);
            aVarI.c(str, str2);
            return new c(this.f2856k.m().f(aVarI.e()).b(), this.f2857l);
        }

        private final long d() {
            D d6 = this.f2857l;
            m.c(d6);
            if (d6.x().c() != -1) {
                return TimeUnit.SECONDS.toMillis(r0.c());
            }
            Date date = this.f2850e;
            if (date != null) {
                Date date2 = this.f2846a;
                long time = date.getTime() - (date2 != null ? date2.getTime() : this.f2852g);
                if (time > 0) {
                    return time;
                }
                return 0L;
            }
            if (this.f2848c != null && this.f2857l.p0().p().m() == null) {
                Date date3 = this.f2846a;
                long time2 = date3 != null ? date3.getTime() : this.f2851f;
                Date date4 = this.f2848c;
                m.c(date4);
                long time3 = time2 - date4.getTime();
                if (time3 > 0) {
                    return time3 / 10;
                }
            }
            return 0L;
        }

        private final boolean e(B b6) {
            return (b6.h("If-Modified-Since") == null && b6.h("If-None-Match") == null) ? false : true;
        }

        private final boolean f() {
            D d6 = this.f2857l;
            m.c(d6);
            return d6.x().c() == -1 && this.f2850e == null;
        }

        public final c b() {
            c cVarC = c();
            return (cVarC.b() == null || !this.f2856k.f().i()) ? cVarC : new c(null, null);
        }
    }

    public c(B b6, D d6) {
        this.f2844a = b6;
        this.f2845b = d6;
    }

    public final D a() {
        return this.f2845b;
    }

    public final B b() {
        return this.f2844a;
    }
}
