package W1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private int f5046a = 1;

    public b a(Object obj) {
        this.f5046a = (this.f5046a * 31) + (obj == null ? 0 : obj.hashCode());
        return this;
    }

    public int b() {
        return this.f5046a;
    }

    public final b c(boolean z6) {
        this.f5046a = (this.f5046a * 31) + (z6 ? 1 : 0);
        return this;
    }
}
