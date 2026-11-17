package z2;

import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: z2.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C2152j implements InterfaceC2155m {

    /* renamed from: a, reason: collision with root package name */
    private Context f18190a;

    /* synthetic */ C2152j(AbstractC2151i abstractC2151i) {
    }

    @Override // z2.InterfaceC2155m
    public final C2154l a() {
        B2.n.a(this.f18190a, Context.class);
        return new C2154l(this.f18190a, null);
    }

    public final C2152j b(Context context) {
        context.getClass();
        this.f18190a = context;
        return this;
    }
}
