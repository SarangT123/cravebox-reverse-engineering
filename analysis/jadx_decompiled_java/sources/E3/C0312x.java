package E3;

import D5.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.UnknownFieldException;
import z5.InterfaceC2163b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: E3.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0312x {
    public static final b Companion = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final int f864a;

    /* renamed from: b, reason: collision with root package name */
    private final String f865b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: E3.x$a */
    public /* synthetic */ class a implements D5.f {

        /* renamed from: a, reason: collision with root package name */
        public static final a f866a;
        private static final B5.d descriptor;

        static {
            a aVar = new a();
            f866a = aVar;
            D5.t tVar = new D5.t("com.google.firebase.sessions.ProcessData", aVar, 2);
            tVar.p("pid", false);
            tVar.p("uuid", false);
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
            return new InterfaceC2163b[]{D5.g.f522a, D5.z.f558a};
        }

        @Override // z5.InterfaceC2162a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final C0312x e(C5.e decoder) {
            int iG;
            String strE;
            int i6;
            kotlin.jvm.internal.m.f(decoder, "decoder");
            B5.d dVar = descriptor;
            C5.c cVarB = decoder.b(dVar);
            D5.y yVar = null;
            if (cVarB.p()) {
                iG = cVarB.g(dVar, 0);
                strE = cVarB.e(dVar, 1);
                i6 = 3;
            } else {
                boolean z6 = true;
                iG = 0;
                int i7 = 0;
                String strE2 = null;
                while (z6) {
                    int iD = cVarB.d(dVar);
                    if (iD == -1) {
                        z6 = false;
                    } else if (iD == 0) {
                        iG = cVarB.g(dVar, 0);
                        i7 |= 1;
                    } else {
                        if (iD != 1) {
                            throw new UnknownFieldException(iD);
                        }
                        strE2 = cVarB.e(dVar, 1);
                        i7 |= 2;
                    }
                }
                strE = strE2;
                i6 = i7;
            }
            cVarB.a(dVar);
            return new C0312x(i6, iG, strE, yVar);
        }

        @Override // z5.InterfaceC2164c
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final void d(C5.f encoder, C0312x value) {
            kotlin.jvm.internal.m.f(encoder, "encoder");
            kotlin.jvm.internal.m.f(value, "value");
            B5.d dVar = descriptor;
            C5.d dVarB = encoder.b(dVar);
            C0312x.c(value, dVarB, dVar);
            dVarB.a(dVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: E3.x$b */
    public static final class b {
        private b() {
        }

        public final InterfaceC2163b serializer() {
            return a.f866a;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ C0312x(int i6, int i7, String str, D5.y yVar) {
        if (3 != (i6 & 3)) {
            D5.o.a(i6, 3, a.f866a.a());
        }
        this.f864a = i7;
        this.f865b = str;
    }

    public static final /* synthetic */ void c(C0312x c0312x, C5.d dVar, B5.d dVar2) {
        dVar.i(dVar2, 0, c0312x.f864a);
        dVar.l(dVar2, 1, c0312x.f865b);
    }

    public final int a() {
        return this.f864a;
    }

    public final String b() {
        return this.f865b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0312x)) {
            return false;
        }
        C0312x c0312x = (C0312x) obj;
        return this.f864a == c0312x.f864a && kotlin.jvm.internal.m.b(this.f865b, c0312x.f865b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f864a) * 31) + this.f865b.hashCode();
    }

    public String toString() {
        return "ProcessData(pid=" + this.f864a + ", uuid=" + this.f865b + ')';
    }

    public C0312x(int i6, String uuid) {
        kotlin.jvm.internal.m.f(uuid, "uuid");
        this.f864a = i6;
        this.f865b = uuid;
    }
}
