package b2;

import b2.ComponentCallbacks2C0667c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0687w implements ComponentCallbacks2C0667c.a {

    /* renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0669e f9505a;

    C0687w(C0669e c0669e) {
        this.f9505a = c0669e;
    }

    @Override // b2.ComponentCallbacks2C0667c.a
    public final void a(boolean z6) {
        C0669e c0669e = this.f9505a;
        c0669e.f9474n.sendMessage(c0669e.f9474n.obtainMessage(1, Boolean.valueOf(z6)));
    }
}
