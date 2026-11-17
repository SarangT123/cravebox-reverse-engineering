package e1;

import com.facebook.react.uimanager.ViewDefaults;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class n implements o {

    /* renamed from: d, reason: collision with root package name */
    public static final o f15282d = d(ViewDefaults.NUMBER_OF_LINES, true, true);

    /* renamed from: a, reason: collision with root package name */
    int f15283a;

    /* renamed from: b, reason: collision with root package name */
    boolean f15284b;

    /* renamed from: c, reason: collision with root package name */
    boolean f15285c;

    private n(int i6, boolean z6, boolean z7) {
        this.f15283a = i6;
        this.f15284b = z6;
        this.f15285c = z7;
    }

    public static o d(int i6, boolean z6, boolean z7) {
        return new n(i6, z6, z7);
    }

    @Override // e1.o
    public boolean a() {
        return this.f15285c;
    }

    @Override // e1.o
    public boolean b() {
        return this.f15284b;
    }

    @Override // e1.o
    public int c() {
        return this.f15283a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f15283a == nVar.f15283a && this.f15284b == nVar.f15284b && this.f15285c == nVar.f15285c;
    }

    public int hashCode() {
        return (this.f15283a ^ (this.f15284b ? 4194304 : 0)) ^ (this.f15285c ? 8388608 : 0);
    }
}
