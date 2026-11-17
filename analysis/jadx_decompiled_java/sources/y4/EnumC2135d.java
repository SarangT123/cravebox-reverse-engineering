package y4;

import u4.InterfaceC1984c;
import u4.q;
import u4.u;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC2135d implements A4.c {
    INSTANCE,
    NEVER;

    public static void i(q qVar) {
        qVar.c(INSTANCE);
        qVar.b();
    }

    public static void m(Throwable th, InterfaceC1984c interfaceC1984c) {
        interfaceC1984c.c(INSTANCE);
        interfaceC1984c.onError(th);
    }

    public static void n(Throwable th, q qVar) {
        qVar.c(INSTANCE);
        qVar.onError(th);
    }

    public static void o(Throwable th, u uVar) {
        uVar.c(INSTANCE);
        uVar.onError(th);
    }

    @Override // v4.InterfaceC2005c
    public boolean e() {
        return this == INSTANCE;
    }

    @Override // A4.h
    public boolean isEmpty() {
        return true;
    }

    @Override // A4.d
    public int j(int i6) {
        return i6 & 2;
    }

    @Override // A4.h
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // A4.h
    public Object poll() {
        return null;
    }

    @Override // A4.h
    public void clear() {
    }

    @Override // v4.InterfaceC2005c
    public void dispose() {
    }
}
