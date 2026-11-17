package E3;

import D5.f;
import com.facebook.react.views.progressbar.ProgressBarContainerView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.UnknownFieldException;
import n5.AbstractC1733c;
import n5.C1731a;
import n5.EnumC1734d;
import z5.InterfaceC2163b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class Y {
    public static final b Companion = new b(null);

    /* renamed from: a, reason: collision with root package name */
    private final long f761a;

    /* renamed from: b, reason: collision with root package name */
    private final long f762b;

    /* renamed from: c, reason: collision with root package name */
    private final long f763c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class a implements D5.f {

        /* renamed from: a, reason: collision with root package name */
        public static final a f764a;
        private static final B5.d descriptor;

        static {
            a aVar = new a();
            f764a = aVar;
            D5.t tVar = new D5.t("com.google.firebase.sessions.Time", aVar, 3);
            tVar.p("ms", false);
            tVar.p("us", true);
            tVar.p("seconds", true);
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
            D5.j jVar = D5.j.f525a;
            return new InterfaceC2163b[]{jVar, jVar, jVar};
        }

        @Override // z5.InterfaceC2162a
        /* renamed from: f, reason: merged with bridge method [inline-methods] */
        public final Y e(C5.e decoder) {
            int i6;
            long jQ;
            long j6;
            long j7;
            kotlin.jvm.internal.m.f(decoder, "decoder");
            B5.d dVar = descriptor;
            C5.c cVarB = decoder.b(dVar);
            if (cVarB.p()) {
                long jQ2 = cVarB.q(dVar, 0);
                long jQ3 = cVarB.q(dVar, 1);
                jQ = cVarB.q(dVar, 2);
                i6 = 7;
                j6 = jQ2;
                j7 = jQ3;
            } else {
                long jQ4 = 0;
                boolean z6 = true;
                int i7 = 0;
                long jQ5 = 0;
                long jQ6 = 0;
                while (z6) {
                    int iD = cVarB.d(dVar);
                    if (iD == -1) {
                        z6 = false;
                    } else if (iD == 0) {
                        jQ5 = cVarB.q(dVar, 0);
                        i7 |= 1;
                    } else if (iD == 1) {
                        jQ6 = cVarB.q(dVar, 1);
                        i7 |= 2;
                    } else {
                        if (iD != 2) {
                            throw new UnknownFieldException(iD);
                        }
                        jQ4 = cVarB.q(dVar, 2);
                        i7 |= 4;
                    }
                }
                i6 = i7;
                jQ = jQ4;
                j6 = jQ5;
                j7 = jQ6;
            }
            cVarB.a(dVar);
            return new Y(i6, j6, j7, jQ, null);
        }

        @Override // z5.InterfaceC2164c
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final void d(C5.f encoder, Y value) {
            kotlin.jvm.internal.m.f(encoder, "encoder");
            kotlin.jvm.internal.m.f(value, "value");
            B5.d dVar = descriptor;
            C5.d dVarB = encoder.b(dVar);
            Y.d(value, dVarB, dVar);
            dVarB.a(dVar);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
        private b() {
        }

        public final InterfaceC2163b serializer() {
            return a.f764a;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ Y(int i6, long j6, long j7, long j8, D5.y yVar) {
        if (1 != (i6 & 1)) {
            D5.o.a(i6, 1, a.f764a.a());
        }
        this.f761a = j6;
        this.f762b = (i6 & 2) == 0 ? ProgressBarContainerView.MAX_PROGRESS * j6 : j7;
        if ((i6 & 4) == 0) {
            this.f763c = j6 / ProgressBarContainerView.MAX_PROGRESS;
        } else {
            this.f763c = j8;
        }
    }

    public static final /* synthetic */ void d(Y y6, C5.d dVar, B5.d dVar2) {
        dVar.o(dVar2, 0, y6.f761a);
        if (dVar.h(dVar2, 1) || y6.f762b != y6.f761a * ProgressBarContainerView.MAX_PROGRESS) {
            dVar.o(dVar2, 1, y6.f762b);
        }
        if (!dVar.h(dVar2, 2) && y6.f763c == y6.f761a / ProgressBarContainerView.MAX_PROGRESS) {
            return;
        }
        dVar.o(dVar2, 2, y6.f763c);
    }

    public final long a() {
        return this.f763c;
    }

    public final long b() {
        return this.f762b;
    }

    public final long c(Y time) {
        kotlin.jvm.internal.m.f(time, "time");
        C1731a.C0249a c0249a = C1731a.f16709n;
        return AbstractC1733c.i(this.f761a - time.f761a, EnumC1734d.f16718p);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Y) && this.f761a == ((Y) obj).f761a;
    }

    public int hashCode() {
        return Long.hashCode(this.f761a);
    }

    public String toString() {
        return "Time(ms=" + this.f761a + ')';
    }

    public Y(long j6) {
        this.f761a = j6;
        long j7 = ProgressBarContainerView.MAX_PROGRESS;
        this.f762b = j6 * j7;
        this.f763c = j6 / j7;
    }
}
