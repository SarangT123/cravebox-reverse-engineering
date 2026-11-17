package E3;

import D5.f;
import E3.C0312x;
import E3.J;
import E3.Y;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.UnknownFieldException;
import z5.InterfaceC2163b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class G {
    public static final b Companion = new b(null);

    /* renamed from: d, reason: collision with root package name */
    private static final InterfaceC2163b[] f656d = {null, null, new D5.i(D5.z.f558a, C0312x.a.f866a)};

    /* renamed from: a, reason: collision with root package name */
    private final J f657a;

    /* renamed from: b, reason: collision with root package name */
    private final Y f658b;

    /* renamed from: c, reason: collision with root package name */
    private final Map f659c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class a implements D5.f {

        /* renamed from: a, reason: collision with root package name */
        public static final a f660a;
        private static final B5.d descriptor;

        static {
            a aVar = new a();
            f660a = aVar;
            D5.t tVar = new D5.t("com.google.firebase.sessions.SessionData", aVar, 3);
            tVar.p("sessionDetails", false);
            tVar.p("backgroundTime", true);
            tVar.p("processDataMap", true);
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
            return new InterfaceC2163b[]{J.a.f667a, A5.a.a(Y.a.f764a), A5.a.a(G.f656d[2])};
        }

        @Override // z5.InterfaceC2162a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final G e(C5.e decoder) {
            int i6;
            J j6;
            Y y6;
            Map map;
            kotlin.jvm.internal.m.f(decoder, "decoder");
            B5.d dVar = descriptor;
            C5.c cVarB = decoder.b(dVar);
            InterfaceC2163b[] interfaceC2163bArr = G.f656d;
            J j7 = null;
            if (cVarB.p()) {
                J j8 = (J) cVarB.i(dVar, 0, J.a.f667a, null);
                Y y7 = (Y) cVarB.o(dVar, 1, Y.a.f764a, null);
                map = (Map) cVarB.o(dVar, 2, interfaceC2163bArr[2], null);
                j6 = j8;
                i6 = 7;
                y6 = y7;
            } else {
                boolean z6 = true;
                int i7 = 0;
                Y y8 = null;
                Map map2 = null;
                while (z6) {
                    int iD = cVarB.d(dVar);
                    if (iD == -1) {
                        z6 = false;
                    } else if (iD == 0) {
                        j7 = (J) cVarB.i(dVar, 0, J.a.f667a, j7);
                        i7 |= 1;
                    } else if (iD == 1) {
                        y8 = (Y) cVarB.o(dVar, 1, Y.a.f764a, y8);
                        i7 |= 2;
                    } else {
                        if (iD != 2) {
                            throw new UnknownFieldException(iD);
                        }
                        map2 = (Map) cVarB.o(dVar, 2, interfaceC2163bArr[2], map2);
                        i7 |= 4;
                    }
                }
                i6 = i7;
                j6 = j7;
                y6 = y8;
                map = map2;
            }
            cVarB.a(dVar);
            return new G(i6, j6, y6, map, (D5.y) null);
        }

        @Override // z5.InterfaceC2164c
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final void d(C5.f encoder, G value) {
            kotlin.jvm.internal.m.f(encoder, "encoder");
            kotlin.jvm.internal.m.f(value, "value");
            B5.d dVar = descriptor;
            C5.d dVarB = encoder.b(dVar);
            G.g(value, dVarB, dVar);
            dVarB.a(dVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
        private b() {
        }

        public final InterfaceC2163b serializer() {
            return a.f660a;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ G(int i6, J j6, Y y6, Map map, D5.y yVar) {
        if (1 != (i6 & 1)) {
            D5.o.a(i6, 1, a.f660a.a());
        }
        this.f657a = j6;
        if ((i6 & 2) == 0) {
            this.f658b = null;
        } else {
            this.f658b = y6;
        }
        if ((i6 & 4) == 0) {
            this.f659c = null;
        } else {
            this.f659c = map;
        }
    }

    public static /* synthetic */ G c(G g6, J j6, Y y6, Map map, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            j6 = g6.f657a;
        }
        if ((i6 & 2) != 0) {
            y6 = g6.f658b;
        }
        if ((i6 & 4) != 0) {
            map = g6.f659c;
        }
        return g6.b(j6, y6, map);
    }

    public static final /* synthetic */ void g(G g6, C5.d dVar, B5.d dVar2) {
        InterfaceC2163b[] interfaceC2163bArr = f656d;
        dVar.d(dVar2, 0, J.a.f667a, g6.f657a);
        if (dVar.h(dVar2, 1) || g6.f658b != null) {
            dVar.g(dVar2, 1, Y.a.f764a, g6.f658b);
        }
        if (!dVar.h(dVar2, 2) && g6.f659c == null) {
            return;
        }
        dVar.g(dVar2, 2, interfaceC2163bArr[2], g6.f659c);
    }

    public final G b(J sessionDetails, Y y6, Map map) {
        kotlin.jvm.internal.m.f(sessionDetails, "sessionDetails");
        return new G(sessionDetails, y6, map);
    }

    public final Y d() {
        return this.f658b;
    }

    public final Map e() {
        return this.f659c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g6 = (G) obj;
        return kotlin.jvm.internal.m.b(this.f657a, g6.f657a) && kotlin.jvm.internal.m.b(this.f658b, g6.f658b) && kotlin.jvm.internal.m.b(this.f659c, g6.f659c);
    }

    public final J f() {
        return this.f657a;
    }

    public int hashCode() {
        int iHashCode = this.f657a.hashCode() * 31;
        Y y6 = this.f658b;
        int iHashCode2 = (iHashCode + (y6 == null ? 0 : y6.hashCode())) * 31;
        Map map = this.f659c;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "SessionData(sessionDetails=" + this.f657a + ", backgroundTime=" + this.f658b + ", processDataMap=" + this.f659c + ')';
    }

    public G(J sessionDetails, Y y6, Map map) {
        kotlin.jvm.internal.m.f(sessionDetails, "sessionDetails");
        this.f657a = sessionDetails;
        this.f658b = y6;
        this.f659c = map;
    }

    public /* synthetic */ G(J j6, Y y6, Map map, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, (i6 & 2) != 0 ? null : y6, (i6 & 4) != 0 ? null : map);
    }
}
