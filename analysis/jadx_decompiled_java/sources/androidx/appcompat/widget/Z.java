package androidx.appcompat.widget;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class Z {

    /* renamed from: a, reason: collision with root package name */
    private int f7584a = 0;

    /* renamed from: b, reason: collision with root package name */
    private int f7585b = 0;

    /* renamed from: c, reason: collision with root package name */
    private int f7586c = androidx.customview.widget.a.INVALID_ID;

    /* renamed from: d, reason: collision with root package name */
    private int f7587d = androidx.customview.widget.a.INVALID_ID;

    /* renamed from: e, reason: collision with root package name */
    private int f7588e = 0;

    /* renamed from: f, reason: collision with root package name */
    private int f7589f = 0;

    /* renamed from: g, reason: collision with root package name */
    private boolean f7590g = false;

    /* renamed from: h, reason: collision with root package name */
    private boolean f7591h = false;

    Z() {
    }

    public int a() {
        return this.f7590g ? this.f7584a : this.f7585b;
    }

    public int b() {
        return this.f7584a;
    }

    public int c() {
        return this.f7585b;
    }

    public int d() {
        return this.f7590g ? this.f7585b : this.f7584a;
    }

    public void e(int i6, int i7) {
        this.f7591h = false;
        if (i6 != Integer.MIN_VALUE) {
            this.f7588e = i6;
            this.f7584a = i6;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f7589f = i7;
            this.f7585b = i7;
        }
    }

    public void f(boolean z6) {
        if (z6 == this.f7590g) {
            return;
        }
        this.f7590g = z6;
        if (!this.f7591h) {
            this.f7584a = this.f7588e;
            this.f7585b = this.f7589f;
            return;
        }
        if (z6) {
            int i6 = this.f7587d;
            if (i6 == Integer.MIN_VALUE) {
                i6 = this.f7588e;
            }
            this.f7584a = i6;
            int i7 = this.f7586c;
            if (i7 == Integer.MIN_VALUE) {
                i7 = this.f7589f;
            }
            this.f7585b = i7;
            return;
        }
        int i8 = this.f7586c;
        if (i8 == Integer.MIN_VALUE) {
            i8 = this.f7588e;
        }
        this.f7584a = i8;
        int i9 = this.f7587d;
        if (i9 == Integer.MIN_VALUE) {
            i9 = this.f7589f;
        }
        this.f7585b = i9;
    }

    public void g(int i6, int i7) {
        this.f7586c = i6;
        this.f7587d = i7;
        this.f7591h = true;
        if (this.f7590g) {
            if (i7 != Integer.MIN_VALUE) {
                this.f7584a = i7;
            }
            if (i6 != Integer.MIN_VALUE) {
                this.f7585b = i6;
                return;
            }
            return;
        }
        if (i6 != Integer.MIN_VALUE) {
            this.f7584a = i6;
        }
        if (i7 != Integer.MIN_VALUE) {
            this.f7585b = i7;
        }
    }
}
