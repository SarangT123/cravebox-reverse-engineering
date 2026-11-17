package F5;

import B5.g;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    private Object[] f1227a = new Object[8];

    /* renamed from: b, reason: collision with root package name */
    private int[] f1228b;

    /* renamed from: c, reason: collision with root package name */
    private int f1229c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final a f1230a = new a();

        private a() {
        }
    }

    public q() {
        int[] iArr = new int[8];
        for (int i6 = 0; i6 < 8; i6++) {
            iArr[i6] = -1;
        }
        this.f1228b = iArr;
        this.f1229c = -1;
    }

    private final void e() {
        int i6 = this.f1229c * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.f1227a, i6);
        kotlin.jvm.internal.m.e(objArrCopyOf, "copyOf(...)");
        this.f1227a = objArrCopyOf;
        int[] iArrCopyOf = Arrays.copyOf(this.f1228b, i6);
        kotlin.jvm.internal.m.e(iArrCopyOf, "copyOf(...)");
        this.f1228b = iArrCopyOf;
    }

    public final String a() {
        StringBuilder sb = new StringBuilder();
        sb.append("$");
        int i6 = this.f1229c + 1;
        for (int i7 = 0; i7 < i6; i7++) {
            Object obj = this.f1227a[i7];
            if (obj instanceof B5.d) {
                B5.d dVar = (B5.d) obj;
                if (!kotlin.jvm.internal.m.b(dVar.e(), g.b.f203a)) {
                    int i8 = this.f1228b[i7];
                    if (i8 >= 0) {
                        sb.append(".");
                        sb.append(dVar.g(i8));
                    }
                } else if (this.f1228b[i7] != -1) {
                    sb.append("[");
                    sb.append(this.f1228b[i7]);
                    sb.append("]");
                }
            } else if (obj != a.f1230a) {
                sb.append("[");
                sb.append("'");
                sb.append(obj);
                sb.append("'");
                sb.append("]");
            }
        }
        String string = sb.toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    public final void b() {
        int i6 = this.f1229c;
        int[] iArr = this.f1228b;
        if (iArr[i6] == -2) {
            iArr[i6] = -1;
            this.f1229c = i6 - 1;
        }
        int i7 = this.f1229c;
        if (i7 != -1) {
            this.f1229c = i7 - 1;
        }
    }

    public final void c(B5.d sd) {
        kotlin.jvm.internal.m.f(sd, "sd");
        int i6 = this.f1229c + 1;
        this.f1229c = i6;
        if (i6 == this.f1227a.length) {
            e();
        }
        this.f1227a[i6] = sd;
    }

    public final void d() {
        int[] iArr = this.f1228b;
        int i6 = this.f1229c;
        if (iArr[i6] == -2) {
            this.f1227a[i6] = a.f1230a;
        }
    }

    public final void f(Object obj) {
        int[] iArr = this.f1228b;
        int i6 = this.f1229c;
        if (iArr[i6] != -2) {
            int i7 = i6 + 1;
            this.f1229c = i7;
            if (i7 == this.f1227a.length) {
                e();
            }
        }
        Object[] objArr = this.f1227a;
        int i8 = this.f1229c;
        objArr[i8] = obj;
        this.f1228b[i8] = -2;
    }

    public final void g(int i6) {
        this.f1228b[this.f1229c] = i6;
    }

    public String toString() {
        return a();
    }
}
