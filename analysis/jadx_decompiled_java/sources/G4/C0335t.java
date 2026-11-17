package G4;

import java.util.concurrent.Callable;
import w4.AbstractC2033a;
import y4.EnumC2135d;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: G4.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0335t extends u4.l {

    /* renamed from: m, reason: collision with root package name */
    final Callable f1745m;

    public C0335t(Callable callable) {
        this.f1745m = callable;
    }

    @Override // u4.l
    public void n0(u4.q qVar) {
        try {
            th = (Throwable) AbstractC2161b.e(this.f1745m.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th) {
            th = th;
            AbstractC2033a.a(th);
        }
        EnumC2135d.n(th, qVar);
    }
}
