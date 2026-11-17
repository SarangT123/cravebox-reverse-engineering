package k4;

import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: k4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1636f {

    /* renamed from: a, reason: collision with root package name */
    private final r[] f16103a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f16104b;

    public C1636f(r... rVarArr) {
        boolean z6;
        this.f16103a = rVarArr;
        if (rVarArr == null || rVarArr.length == 0) {
            z6 = true;
        } else {
            z6 = false;
            for (r rVar : rVarArr) {
                if (!rVar.b()) {
                    break;
                }
            }
            z6 = true;
        }
        this.f16104b = z6;
    }

    public boolean a() {
        return this.f16104b;
    }

    public boolean b(q qVar) {
        r[] rVarArr = this.f16103a;
        if (rVarArr == null || rVarArr.length == 0) {
            return true;
        }
        for (r rVar : rVarArr) {
            if (rVar.a(qVar)) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "emulatedFilters=" + Arrays.toString(this.f16103a);
    }
}
