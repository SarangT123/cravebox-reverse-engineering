package androidx.core.view;

import android.view.MotionEvent;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class V {

    /* renamed from: a, reason: collision with root package name */
    private final float[] f8093a = new float[20];

    /* renamed from: b, reason: collision with root package name */
    private final long[] f8094b = new long[20];

    /* renamed from: c, reason: collision with root package name */
    private float f8095c = 0.0f;

    /* renamed from: d, reason: collision with root package name */
    private int f8096d = 0;

    /* renamed from: e, reason: collision with root package name */
    private int f8097e = 0;

    V() {
    }

    private void b() {
        this.f8096d = 0;
        this.f8095c = 0.0f;
    }

    private float e() {
        long[] jArr;
        long j6;
        int i6 = this.f8096d;
        if (i6 < 2) {
            return 0.0f;
        }
        int i7 = this.f8097e;
        int i8 = ((i7 + 20) - (i6 - 1)) % 20;
        long j7 = this.f8094b[i7];
        while (true) {
            jArr = this.f8094b;
            j6 = jArr[i8];
            if (j7 - j6 <= 100) {
                break;
            }
            this.f8096d--;
            i8 = (i8 + 1) % 20;
        }
        int i9 = this.f8096d;
        if (i9 < 2) {
            return 0.0f;
        }
        if (i9 == 2) {
            int i10 = (i8 + 1) % 20;
            if (j6 == jArr[i10]) {
                return 0.0f;
            }
            return this.f8093a[i10] / (r2 - j6);
        }
        float fAbs = 0.0f;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f8096d - 1; i12++) {
            int i13 = i12 + i8;
            long[] jArr2 = this.f8094b;
            long j8 = jArr2[i13 % 20];
            int i14 = (i13 + 1) % 20;
            if (jArr2[i14] != j8) {
                i11++;
                float f6 = f(fAbs);
                float f7 = this.f8093a[i14] / (this.f8094b[i14] - j8);
                fAbs += (f7 - f6) * Math.abs(f7);
                if (i11 == 1) {
                    fAbs *= 0.5f;
                }
            }
        }
        return f(fAbs);
    }

    private static float f(float f6) {
        return (f6 < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(f6) * 2.0f));
    }

    void a(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime();
        if (this.f8096d != 0 && eventTime - this.f8094b[this.f8097e] > 40) {
            b();
        }
        int i6 = (this.f8097e + 1) % 20;
        this.f8097e = i6;
        int i7 = this.f8096d;
        if (i7 != 20) {
            this.f8096d = i7 + 1;
        }
        this.f8093a[i6] = motionEvent.getAxisValue(26);
        this.f8094b[this.f8097e] = eventTime;
    }

    void c(int i6, float f6) {
        float fE = e() * i6;
        this.f8095c = fE;
        if (fE < (-Math.abs(f6))) {
            this.f8095c = -Math.abs(f6);
        } else if (this.f8095c > Math.abs(f6)) {
            this.f8095c = Math.abs(f6);
        }
    }

    float d(int i6) {
        if (i6 != 26) {
            return 0.0f;
        }
        return this.f8095c;
    }
}
