package E3;

import D5.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.UnknownFieldException;
import z5.InterfaceC2163b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class J {
    public static final b Companion = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final String f663a;

    /* renamed from: b, reason: collision with root package name */
    private final String f664b;

    /* renamed from: c, reason: collision with root package name */
    private final int f665c;

    /* renamed from: d, reason: collision with root package name */
    private final long f666d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class a implements D5.f {

        /* renamed from: a, reason: collision with root package name */
        public static final a f667a;
        private static final B5.d descriptor;

        static {
            a aVar = new a();
            f667a = aVar;
            D5.t tVar = new D5.t("com.google.firebase.sessions.SessionDetails", aVar, 4);
            tVar.p("sessionId", false);
            tVar.p("firstSessionId", false);
            tVar.p("sessionIndex", false);
            tVar.p("sessionStartTimestampUs", false);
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
            D5.z zVar = D5.z.f558a;
            return new InterfaceC2163b[]{zVar, zVar, D5.g.f522a, D5.j.f525a};
        }

        @Override // z5.InterfaceC2162a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final J e(C5.e decoder) {
            String strE;
            int i6;
            int iG;
            String str;
            long jQ;
            kotlin.jvm.internal.m.f(decoder, "decoder");
            B5.d dVar = descriptor;
            C5.c cVarB = decoder.b(dVar);
            if (cVarB.p()) {
                strE = cVarB.e(dVar, 0);
                String strE2 = cVarB.e(dVar, 1);
                i6 = 15;
                iG = cVarB.g(dVar, 2);
                str = strE2;
                jQ = cVarB.q(dVar, 3);
            } else {
                strE = null;
                String strE3 = null;
                boolean z6 = true;
                long jQ2 = 0;
                int i7 = 0;
                int iG2 = 0;
                while (z6) {
                    int iD = cVarB.d(dVar);
                    if (iD == -1) {
                        z6 = false;
                    } else if (iD == 0) {
                        strE = cVarB.e(dVar, 0);
                        i7 |= 1;
                    } else if (iD == 1) {
                        strE3 = cVarB.e(dVar, 1);
                        i7 |= 2;
                    } else if (iD == 2) {
                        iG2 = cVarB.g(dVar, 2);
                        i7 |= 4;
                    } else {
                        if (iD != 3) {
                            throw new UnknownFieldException(iD);
                        }
                        jQ2 = cVarB.q(dVar, 3);
                        i7 |= 8;
                    }
                }
                i6 = i7;
                iG = iG2;
                str = strE3;
                jQ = jQ2;
            }
            String str2 = strE;
            cVarB.a(dVar);
            return new J(i6, str2, str, iG, jQ, null);
        }

        @Override // z5.InterfaceC2164c
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final void d(C5.f encoder, J value) {
            kotlin.jvm.internal.m.f(encoder, "encoder");
            kotlin.jvm.internal.m.f(value, "value");
            B5.d dVar = descriptor;
            C5.d dVarB = encoder.b(dVar);
            J.e(value, dVarB, dVar);
            dVarB.a(dVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
        private b() {
        }

        public final InterfaceC2163b serializer() {
            return a.f667a;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ J(int i6, String str, String str2, int i7, long j6, D5.y yVar) {
        if (15 != (i6 & 15)) {
            D5.o.a(i6, 15, a.f667a.a());
        }
        this.f663a = str;
        this.f664b = str2;
        this.f665c = i7;
        this.f666d = j6;
    }

    public static final /* synthetic */ void e(J j6, C5.d dVar, B5.d dVar2) {
        dVar.l(dVar2, 0, j6.f663a);
        dVar.l(dVar2, 1, j6.f664b);
        dVar.i(dVar2, 2, j6.f665c);
        dVar.o(dVar2, 3, j6.f666d);
    }

    public final String a() {
        return this.f664b;
    }

    public final String b() {
        return this.f663a;
    }

    public final int c() {
        return this.f665c;
    }

    public final long d() {
        return this.f666d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof J)) {
            return false;
        }
        J j6 = (J) obj;
        return kotlin.jvm.internal.m.b(this.f663a, j6.f663a) && kotlin.jvm.internal.m.b(this.f664b, j6.f664b) && this.f665c == j6.f665c && this.f666d == j6.f666d;
    }

    public int hashCode() {
        return (((((this.f663a.hashCode() * 31) + this.f664b.hashCode()) * 31) + Integer.hashCode(this.f665c)) * 31) + Long.hashCode(this.f666d);
    }

    public String toString() {
        return "SessionDetails(sessionId=" + this.f663a + ", firstSessionId=" + this.f664b + ", sessionIndex=" + this.f665c + ", sessionStartTimestampUs=" + this.f666d + ')';
    }

    public J(String sessionId, String firstSessionId, int i6, long j6) {
        kotlin.jvm.internal.m.f(sessionId, "sessionId");
        kotlin.jvm.internal.m.f(firstSessionId, "firstSessionId");
        this.f663a = sessionId;
        this.f664b = firstSessionId;
        this.f665c = i6;
        this.f666d = j6;
    }
}
