package D5;

import T4.AbstractC0384i;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    private static final a f516e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final long[] f517f = new long[0];

    /* renamed from: a, reason: collision with root package name */
    private final B5.d f518a;

    /* renamed from: b, reason: collision with root package name */
    private final Function2 f519b;

    /* renamed from: c, reason: collision with root package name */
    private long f520c;

    /* renamed from: d, reason: collision with root package name */
    private final long[] f521d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public e(B5.d descriptor, Function2 readIfAbsent) {
        kotlin.jvm.internal.m.f(descriptor, "descriptor");
        kotlin.jvm.internal.m.f(readIfAbsent, "readIfAbsent");
        this.f518a = descriptor;
        this.f519b = readIfAbsent;
        int iF = descriptor.f();
        if (iF <= 64) {
            this.f520c = iF != 64 ? (-1) << iF : 0L;
            this.f521d = f517f;
        } else {
            this.f520c = 0L;
            this.f521d = e(iF);
        }
    }

    private final void b(int i6) {
        int i7 = (i6 >>> 6) - 1;
        long[] jArr = this.f521d;
        jArr[i7] = jArr[i7] | (1 << (i6 & 63));
    }

    private final int c() {
        int length = this.f521d.length;
        int i6 = 0;
        while (i6 < length) {
            int i7 = i6 + 1;
            int i8 = i7 * 64;
            long j6 = this.f521d[i6];
            while (j6 != -1) {
                int iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j6);
                j6 |= 1 << iNumberOfTrailingZeros;
                int i9 = iNumberOfTrailingZeros + i8;
                if (((Boolean) this.f519b.invoke(this.f518a, Integer.valueOf(i9))).booleanValue()) {
                    this.f521d[i6] = j6;
                    return i9;
                }
            }
            this.f521d[i6] = j6;
            i6 = i7;
        }
        return -1;
    }

    private final long[] e(int i6) {
        long[] jArr = new long[(i6 - 1) >>> 6];
        if ((i6 & 63) != 0) {
            jArr[AbstractC0384i.v(jArr)] = (-1) << i6;
        }
        return jArr;
    }

    public final void a(int i6) {
        if (i6 < 64) {
            this.f520c |= 1 << i6;
        } else {
            b(i6);
        }
    }

    public final int d() {
        int iNumberOfTrailingZeros;
        int iF = this.f518a.f();
        do {
            long j6 = this.f520c;
            if (j6 == -1) {
                if (iF > 64) {
                    return c();
                }
                return -1;
            }
            iNumberOfTrailingZeros = Long.numberOfTrailingZeros(~j6);
            this.f520c |= 1 << iNumberOfTrailingZeros;
        } while (!((Boolean) this.f519b.invoke(this.f518a, Integer.valueOf(iNumberOfTrailingZeros))).booleanValue());
        return iNumberOfTrailingZeros;
    }
}
