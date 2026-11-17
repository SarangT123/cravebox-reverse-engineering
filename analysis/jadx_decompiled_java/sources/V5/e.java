package V5;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: g, reason: collision with root package name */
    public static final a f4910g = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f4911a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f4912b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f4913c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f4914d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f4915e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f4916f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:28:0x008c A[PHI: r7 r9
          0x008c: PHI (r7v7 java.lang.Integer) = (r7v5 java.lang.Integer), (r7v5 java.lang.Integer), (r7v8 java.lang.Integer) binds: [B:47:0x00bb, B:44:0x00b2, B:27:0x008a] A[DONT_GENERATE, DONT_INLINE]
          0x008c: PHI (r9v8 java.lang.Integer) = (r9v5 java.lang.Integer), (r9v6 java.lang.Integer), (r9v5 java.lang.Integer) binds: [B:47:0x00bb, B:44:0x00b2, B:27:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final V5.e a(H5.t r21) {
            /*
                Method dump skipped, instructions count: 214
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: V5.e.a.a(H5.t):V5.e");
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public e(boolean z6, Integer num, boolean z7, Integer num2, boolean z8, boolean z9) {
        this.f4911a = z6;
        this.f4912b = num;
        this.f4913c = z7;
        this.f4914d = num2;
        this.f4915e = z8;
        this.f4916f = z9;
    }

    public final boolean a(boolean z6) {
        return z6 ? this.f4913c : this.f4915e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f4911a == eVar.f4911a && m.b(this.f4912b, eVar.f4912b) && this.f4913c == eVar.f4913c && m.b(this.f4914d, eVar.f4914d) && this.f4915e == eVar.f4915e && this.f4916f == eVar.f4916f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v6, types: [boolean] */
    public int hashCode() {
        boolean z6 = this.f4911a;
        ?? r02 = z6;
        if (z6) {
            r02 = 1;
        }
        int i6 = r02 * 31;
        Integer num = this.f4912b;
        int iHashCode = (i6 + (num != null ? num.hashCode() : 0)) * 31;
        ?? r22 = this.f4913c;
        int i7 = r22;
        if (r22 != 0) {
            i7 = 1;
        }
        int i8 = (iHashCode + i7) * 31;
        Integer num2 = this.f4914d;
        int iHashCode2 = (i8 + (num2 != null ? num2.hashCode() : 0)) * 31;
        ?? r23 = this.f4915e;
        int i9 = r23;
        if (r23 != 0) {
            i9 = 1;
        }
        int i10 = (iHashCode2 + i9) * 31;
        boolean z7 = this.f4916f;
        return i10 + (z7 ? 1 : z7 ? 1 : 0);
    }

    public String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.f4911a + ", clientMaxWindowBits=" + this.f4912b + ", clientNoContextTakeover=" + this.f4913c + ", serverMaxWindowBits=" + this.f4914d + ", serverNoContextTakeover=" + this.f4915e + ", unknownValues=" + this.f4916f + ")";
    }
}
