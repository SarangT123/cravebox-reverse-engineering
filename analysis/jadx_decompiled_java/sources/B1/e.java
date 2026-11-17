package B1;

import com.facebook.soloader.D;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class e implements h {

    /* renamed from: a, reason: collision with root package name */
    private final h[] f112a;

    /* renamed from: b, reason: collision with root package name */
    private int f113b = 0;

    public e(h... hVarArr) {
        this.f112a = hVarArr;
    }

    @Override // B1.h
    public boolean a(UnsatisfiedLinkError unsatisfiedLinkError, D[] dArr) {
        int i6;
        h[] hVarArr;
        do {
            i6 = this.f113b;
            hVarArr = this.f112a;
            if (i6 >= hVarArr.length) {
                return false;
            }
            this.f113b = i6 + 1;
        } while (!hVarArr[i6].a(unsatisfiedLinkError, dArr));
        return true;
    }
}
