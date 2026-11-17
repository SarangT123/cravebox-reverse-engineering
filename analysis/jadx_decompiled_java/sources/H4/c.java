package H4;

import java.util.concurrent.Callable;
import u4.w;
import w4.AbstractC2033a;
import y4.EnumC2135d;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c extends u4.s {

    /* renamed from: m, reason: collision with root package name */
    final Callable f1933m;

    public c(Callable callable) {
        this.f1933m = callable;
    }

    @Override // u4.s
    protected void B(u4.u uVar) {
        try {
            ((w) AbstractC2161b.e(this.f1933m.call(), "The singleSupplier returned a null SingleSource")).d(uVar);
        } catch (Throwable th) {
            AbstractC2033a.a(th);
            EnumC2135d.o(th, uVar);
        }
    }
}
