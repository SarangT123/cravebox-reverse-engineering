package M0;

import java.util.Arrays;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private a f3185a = a.BITMAP_ONLY;

    /* renamed from: b, reason: collision with root package name */
    private boolean f3186b = false;

    /* renamed from: c, reason: collision with root package name */
    private float[] f3187c = null;

    /* renamed from: d, reason: collision with root package name */
    private int f3188d = 0;

    /* renamed from: e, reason: collision with root package name */
    private float f3189e = 0.0f;

    /* renamed from: f, reason: collision with root package name */
    private int f3190f = 0;

    /* renamed from: g, reason: collision with root package name */
    private float f3191g = 0.0f;

    /* renamed from: h, reason: collision with root package name */
    private boolean f3192h = false;

    /* renamed from: i, reason: collision with root package name */
    private boolean f3193i = false;

    /* renamed from: j, reason: collision with root package name */
    private boolean f3194j = false;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum a {
        OVERLAY_COLOR,
        BITMAP_ONLY
    }

    public static e a(float f6) {
        return new e().p(f6);
    }

    private float[] e() {
        if (this.f3187c == null) {
            this.f3187c = new float[8];
        }
        return this.f3187c;
    }

    public int b() {
        return this.f3190f;
    }

    public float c() {
        return this.f3189e;
    }

    public float[] d() {
        return this.f3187c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f3186b == eVar.f3186b && this.f3188d == eVar.f3188d && Float.compare(eVar.f3189e, this.f3189e) == 0 && this.f3190f == eVar.f3190f && Float.compare(eVar.f3191g, this.f3191g) == 0 && this.f3185a == eVar.f3185a && this.f3192h == eVar.f3192h && this.f3193i == eVar.f3193i) {
            return Arrays.equals(this.f3187c, eVar.f3187c);
        }
        return false;
    }

    public int f() {
        return this.f3188d;
    }

    public float g() {
        return this.f3191g;
    }

    public boolean h() {
        return this.f3193i;
    }

    public int hashCode() {
        a aVar = this.f3185a;
        int iHashCode = (((aVar != null ? aVar.hashCode() : 0) * 31) + (this.f3186b ? 1 : 0)) * 31;
        float[] fArr = this.f3187c;
        int iHashCode2 = (((iHashCode + (fArr != null ? Arrays.hashCode(fArr) : 0)) * 31) + this.f3188d) * 31;
        float f6 = this.f3189e;
        int iFloatToIntBits = (((iHashCode2 + (f6 != 0.0f ? Float.floatToIntBits(f6) : 0)) * 31) + this.f3190f) * 31;
        float f7 = this.f3191g;
        return ((((iFloatToIntBits + (f7 != 0.0f ? Float.floatToIntBits(f7) : 0)) * 31) + (this.f3192h ? 1 : 0)) * 31) + (this.f3193i ? 1 : 0);
    }

    public boolean i() {
        return this.f3194j;
    }

    public boolean j() {
        return this.f3186b;
    }

    public a k() {
        return this.f3185a;
    }

    public boolean l() {
        return this.f3192h;
    }

    public e m(int i6) {
        this.f3190f = i6;
        return this;
    }

    public e n(float f6) {
        AbstractC1825k.c(f6 >= 0.0f, "the border width cannot be < 0");
        this.f3189e = f6;
        return this;
    }

    public e o(float f6, float f7, float f8, float f9) {
        float[] fArrE = e();
        fArrE[1] = f6;
        fArrE[0] = f6;
        fArrE[3] = f7;
        fArrE[2] = f7;
        fArrE[5] = f8;
        fArrE[4] = f8;
        fArrE[7] = f9;
        fArrE[6] = f9;
        return this;
    }

    public e p(float f6) {
        Arrays.fill(e(), f6);
        return this;
    }

    public e q(int i6) {
        this.f3188d = i6;
        this.f3185a = a.OVERLAY_COLOR;
        return this;
    }

    public e r(float f6) {
        AbstractC1825k.c(f6 >= 0.0f, "the padding cannot be < 0");
        this.f3191g = f6;
        return this;
    }

    public e s(boolean z6) {
        this.f3193i = z6;
        return this;
    }

    public e t(boolean z6) {
        this.f3186b = z6;
        return this;
    }

    public e u(a aVar) {
        this.f3185a = aVar;
        return this;
    }
}
