package H3;

import D5.f;
import D5.t;
import D5.y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.UnknownFieldException;
import z5.InterfaceC2163b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h {
    public static final b Companion = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final Boolean f1888a;

    /* renamed from: b, reason: collision with root package name */
    private final Double f1889b;

    /* renamed from: c, reason: collision with root package name */
    private final Integer f1890c;

    /* renamed from: d, reason: collision with root package name */
    private final Integer f1891d;

    /* renamed from: e, reason: collision with root package name */
    private final Long f1892e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class a implements D5.f {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1893a;
        private static final B5.d descriptor;

        static {
            a aVar = new a();
            f1893a = aVar;
            t tVar = new t("com.google.firebase.sessions.settings.SessionConfigs", aVar, 5);
            tVar.p("sessionsEnabled", false);
            tVar.p("sessionSamplingRate", false);
            tVar.p("sessionTimeoutSeconds", false);
            tVar.p("cacheDurationSeconds", false);
            tVar.p("cacheUpdatedTimeSeconds", false);
            descriptor = tVar;
        }

        private a() {
        }

        @Override // z5.InterfaceC2163b, z5.InterfaceC2164c, z5.InterfaceC2162a
        public final B5.d a() {
            return descriptor;
        }

        @Override // D5.f
        public InterfaceC2163b[] b() {
            return f.a.a(this);
        }

        @Override // D5.f
        public final InterfaceC2163b[] c() {
            InterfaceC2163b interfaceC2163bA = A5.a.a(D5.b.f512a);
            InterfaceC2163b interfaceC2163bA2 = A5.a.a(D5.d.f514a);
            D5.g gVar = D5.g.f522a;
            return new InterfaceC2163b[]{interfaceC2163bA, interfaceC2163bA2, A5.a.a(gVar), A5.a.a(gVar), A5.a.a(D5.j.f525a)};
        }

        @Override // z5.InterfaceC2162a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final h e(C5.e decoder) {
            int i6;
            Boolean bool;
            Double d6;
            Integer num;
            Integer num2;
            Long l6;
            kotlin.jvm.internal.m.f(decoder, "decoder");
            B5.d dVar = descriptor;
            C5.c cVarB = decoder.b(dVar);
            Boolean bool2 = null;
            if (cVarB.p()) {
                Boolean bool3 = (Boolean) cVarB.o(dVar, 0, D5.b.f512a, null);
                Double d7 = (Double) cVarB.o(dVar, 1, D5.d.f514a, null);
                D5.g gVar = D5.g.f522a;
                Integer num3 = (Integer) cVarB.o(dVar, 2, gVar, null);
                bool = bool3;
                num2 = (Integer) cVarB.o(dVar, 3, gVar, null);
                l6 = (Long) cVarB.o(dVar, 4, D5.j.f525a, null);
                num = num3;
                d6 = d7;
                i6 = 31;
            } else {
                boolean z6 = true;
                int i7 = 0;
                Double d8 = null;
                Integer num4 = null;
                Integer num5 = null;
                Long l7 = null;
                while (z6) {
                    int iD = cVarB.d(dVar);
                    if (iD == -1) {
                        z6 = false;
                    } else if (iD == 0) {
                        bool2 = (Boolean) cVarB.o(dVar, 0, D5.b.f512a, bool2);
                        i7 |= 1;
                    } else if (iD == 1) {
                        d8 = (Double) cVarB.o(dVar, 1, D5.d.f514a, d8);
                        i7 |= 2;
                    } else if (iD == 2) {
                        num4 = (Integer) cVarB.o(dVar, 2, D5.g.f522a, num4);
                        i7 |= 4;
                    } else if (iD == 3) {
                        num5 = (Integer) cVarB.o(dVar, 3, D5.g.f522a, num5);
                        i7 |= 8;
                    } else {
                        if (iD != 4) {
                            throw new UnknownFieldException(iD);
                        }
                        l7 = (Long) cVarB.o(dVar, 4, D5.j.f525a, l7);
                        i7 |= 16;
                    }
                }
                i6 = i7;
                bool = bool2;
                d6 = d8;
                num = num4;
                num2 = num5;
                l6 = l7;
            }
            cVarB.a(dVar);
            return new h(i6, bool, d6, num, num2, l6, null);
        }

        @Override // z5.InterfaceC2164c
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final void d(C5.f encoder, h value) {
            kotlin.jvm.internal.m.f(encoder, "encoder");
            kotlin.jvm.internal.m.f(value, "value");
            B5.d dVar = descriptor;
            C5.d dVarB = encoder.b(dVar);
            h.f(value, dVarB, dVar);
            dVarB.a(dVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
        private b() {
        }

        public final InterfaceC2163b serializer() {
            return a.f1893a;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ h(int i6, Boolean bool, Double d6, Integer num, Integer num2, Long l6, y yVar) {
        if (31 != (i6 & 31)) {
            D5.o.a(i6, 31, a.f1893a.a());
        }
        this.f1888a = bool;
        this.f1889b = d6;
        this.f1890c = num;
        this.f1891d = num2;
        this.f1892e = l6;
    }

    public static final /* synthetic */ void f(h hVar, C5.d dVar, B5.d dVar2) {
        dVar.g(dVar2, 0, D5.b.f512a, hVar.f1888a);
        dVar.g(dVar2, 1, D5.d.f514a, hVar.f1889b);
        D5.g gVar = D5.g.f522a;
        dVar.g(dVar2, 2, gVar, hVar.f1890c);
        dVar.g(dVar2, 3, gVar, hVar.f1891d);
        dVar.g(dVar2, 4, D5.j.f525a, hVar.f1892e);
    }

    public final Integer a() {
        return this.f1891d;
    }

    public final Long b() {
        return this.f1892e;
    }

    public final Double c() {
        return this.f1889b;
    }

    public final Integer d() {
        return this.f1890c;
    }

    public final Boolean e() {
        return this.f1888a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.m.b(this.f1888a, hVar.f1888a) && kotlin.jvm.internal.m.b(this.f1889b, hVar.f1889b) && kotlin.jvm.internal.m.b(this.f1890c, hVar.f1890c) && kotlin.jvm.internal.m.b(this.f1891d, hVar.f1891d) && kotlin.jvm.internal.m.b(this.f1892e, hVar.f1892e);
    }

    public int hashCode() {
        Boolean bool = this.f1888a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Double d6 = this.f1889b;
        int iHashCode2 = (iHashCode + (d6 == null ? 0 : d6.hashCode())) * 31;
        Integer num = this.f1890c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f1891d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l6 = this.f1892e;
        return iHashCode4 + (l6 != null ? l6.hashCode() : 0);
    }

    public String toString() {
        return "SessionConfigs(sessionsEnabled=" + this.f1888a + ", sessionSamplingRate=" + this.f1889b + ", sessionTimeoutSeconds=" + this.f1890c + ", cacheDurationSeconds=" + this.f1891d + ", cacheUpdatedTimeSeconds=" + this.f1892e + ')';
    }

    public h(Boolean bool, Double d6, Integer num, Integer num2, Long l6) {
        this.f1888a = bool;
        this.f1889b = d6;
        this.f1890c = num;
        this.f1891d = num2;
        this.f1892e = l6;
    }
}
