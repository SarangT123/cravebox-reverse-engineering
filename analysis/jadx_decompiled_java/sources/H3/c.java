package H3;

import android.content.Context;
import javax.inject.Provider;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c implements G3.b {

    /* renamed from: a, reason: collision with root package name */
    private final Provider f1853a;

    public c(Provider provider) {
        this.f1853a = provider;
    }

    public static c a(Provider provider) {
        return new c(provider);
    }

    public static b c(Context context) {
        return new b(context);
    }

    @Override // javax.inject.Provider
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public b get() {
        return c((Context) this.f1853a.get());
    }
}
