package O1;

import android.content.Context;
import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: O1.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0358h implements I1.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f3538a;

    public C0358h(Provider provider) {
        this.f3538a = provider;
    }

    public static C0358h a(Provider provider) {
        return new C0358h(provider);
    }

    public static String c(Context context) {
        return (String) I1.d.d(AbstractC0356f.b(context));
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c((Context) this.f3538a.get());
    }
}
