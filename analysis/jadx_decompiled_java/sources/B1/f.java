package B1;

import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f implements i {

    /* renamed from: a, reason: collision with root package name */
    private final Context f114a;

    /* renamed from: b, reason: collision with root package name */
    private final a f115b;

    /* renamed from: c, reason: collision with root package name */
    private final int f116c;

    public f(Context context, int i6) {
        this.f114a = context;
        this.f116c = i6;
        a aVar = new a(5);
        this.f115b = aVar;
        aVar.a(context.getApplicationInfo().sourceDir);
    }

    @Override // B1.i
    public h get() {
        return new e(new g(this.f114a, this.f115b), new b(this.f114a, this.f115b), new l(), new c(this.f114a), new j(this.f116c), new d(), new k(), new l());
    }
}
