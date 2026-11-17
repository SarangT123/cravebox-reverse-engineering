package m4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m4.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1707j {

    /* renamed from: a, reason: collision with root package name */
    private final n f16457a;

    /* renamed from: b, reason: collision with root package name */
    private final String[][] f16458b;

    C1707j(n nVar, String[][] strArr) {
        this.f16457a = nVar;
        this.f16458b = strArr;
    }

    public boolean a() {
        boolean zA = true;
        for (String[] strArr : this.f16458b) {
            zA &= this.f16457a.a(strArr);
        }
        return zA;
    }
}
