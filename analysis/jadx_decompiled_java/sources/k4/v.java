package k4;

import com.polidea.rxandroidble2.exceptions.BleScanException;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class v implements s {

    /* renamed from: d, reason: collision with root package name */
    private static final long f16123d = TimeUnit.SECONDS.toMillis(30);

    /* renamed from: a, reason: collision with root package name */
    private final long[] f16124a = new long[5];

    /* renamed from: b, reason: collision with root package name */
    private final t f16125b;

    /* renamed from: c, reason: collision with root package name */
    private final u4.r f16126c;

    public v(t tVar, u4.r rVar) {
        this.f16125b = tVar;
        this.f16126c = rVar;
    }

    private int b() {
        long j6 = Long.MAX_VALUE;
        int i6 = -1;
        for (int i7 = 0; i7 < 5; i7++) {
            long j7 = this.f16124a[i7];
            if (j7 < j6) {
                i6 = i7;
                j6 = j7;
            }
        }
        return i6;
    }

    @Override // k4.s
    public void a(boolean z6) {
        this.f16125b.a(z6);
        int iB = b();
        long j6 = this.f16124a[iB];
        long jB = this.f16126c.b(TimeUnit.MILLISECONDS);
        long j7 = jB - j6;
        long j8 = f16123d;
        if (j7 < j8) {
            throw new BleScanException(2147483646, new Date(j6 + j8));
        }
        this.f16124a[iB] = jB;
    }
}
