package O1;

import android.content.Context;
import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class X implements I1.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f3520a;

    /* renamed from: b, reason: collision with root package name */
    private final Provider f3521b;

    /* renamed from: c, reason: collision with root package name */
    private final Provider f3522c;

    public X(Provider provider, Provider provider2, Provider provider3) {
        this.f3520a = provider;
        this.f3521b = provider2;
        this.f3522c = provider3;
    }

    public static X a(Provider provider, Provider provider2, Provider provider3) {
        return new X(provider, provider2, provider3);
    }

    public static W c(Context context, String str, int i6) {
        return new W(context, str, i6);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public W get() {
        return c((Context) this.f3520a.get(), (String) this.f3521b.get(), ((Integer) this.f3522c.get()).intValue());
    }
}
