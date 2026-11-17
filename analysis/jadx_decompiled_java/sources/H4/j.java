package H4;

import java.util.concurrent.Callable;
import w4.AbstractC2033a;
import y4.EnumC2135d;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j extends u4.s {

    /* renamed from: m, reason: collision with root package name */
    final Callable f1961m;

    public j(Callable callable) {
        this.f1961m = callable;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        try {
            th = (Throwable) AbstractC2161b.e(this.f1961m.call(), "Callable returned null throwable. Null values are generally not allowed in 2.x operators and sources.");
        } catch (Throwable th) {
            th = th;
            AbstractC2033a.a(th);
        }
        EnumC2135d.o(th, uVar);
    }
}
