package k4;

import com.polidea.rxandroidble2.exceptions.BleScanException;
import m4.C1694F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class t implements s {

    /* renamed from: a, reason: collision with root package name */
    final C1694F f16119a;

    /* renamed from: b, reason: collision with root package name */
    final m4.w f16120b;

    public t(C1694F c1694f, m4.w wVar) {
        this.f16119a = c1694f;
        this.f16120b = wVar;
    }

    @Override // k4.s
    public void a(boolean z6) {
        if (!this.f16119a.b()) {
            throw new BleScanException(2);
        }
        if (!this.f16119a.c()) {
            throw new BleScanException(1);
        }
        if (!this.f16120b.b()) {
            throw new BleScanException(3);
        }
        if (z6 && !this.f16120b.a()) {
            throw new BleScanException(4);
        }
    }
}
