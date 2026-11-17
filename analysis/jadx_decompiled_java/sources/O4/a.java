package O4;

import M4.d;
import java.util.concurrent.atomic.AtomicReference;
import u4.q;
import v4.InterfaceC2005c;
import y4.EnumC2134c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a implements q, InterfaceC2005c {

    /* renamed from: m, reason: collision with root package name */
    final AtomicReference f3566m = new AtomicReference();

    @Override // u4.q
    public final void c(InterfaceC2005c interfaceC2005c) {
        if (d.c(this.f3566m, interfaceC2005c, getClass())) {
            a();
        }
    }

    @Override // v4.InterfaceC2005c
    public final void dispose() {
        EnumC2134c.i(this.f3566m);
    }

    @Override // v4.InterfaceC2005c
    public final boolean e() {
        return this.f3566m.get() == EnumC2134c.DISPOSED;
    }

    protected void a() {
    }
}
