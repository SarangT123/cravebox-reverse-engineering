package m4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class p {

    /* renamed from: a, reason: collision with root package name */
    private final n f16468a;

    /* renamed from: b, reason: collision with root package name */
    private final String[][] f16469b;

    p(n nVar, String[][] strArr) {
        this.f16468a = nVar;
        this.f16469b = strArr;
    }

    public boolean a() {
        boolean zA = true;
        for (String[] strArr : this.f16469b) {
            zA &= this.f16468a.a(strArr);
        }
        return zA;
    }
}
