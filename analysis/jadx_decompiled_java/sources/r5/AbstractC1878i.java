package r5;

import q5.EnumC1853a;
import s5.C1916g;
import s5.InterfaceC1919j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: r5.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract /* synthetic */ class AbstractC1878i {
    public static final InterfaceC1872c a(InterfaceC1872c interfaceC1872c, int i6, EnumC1853a enumC1853a) {
        if (i6 < 0 && i6 != -2 && i6 != -1) {
            throw new IllegalArgumentException(("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was " + i6).toString());
        }
        if (i6 == -1 && enumC1853a != EnumC1853a.f17010m) {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i6 == -1) {
            enumC1853a = EnumC1853a.f17011n;
            i6 = 0;
        }
        int i7 = i6;
        EnumC1853a enumC1853a2 = enumC1853a;
        if (interfaceC1872c instanceof InterfaceC1919j) {
            return InterfaceC1919j.a.a((InterfaceC1919j) interfaceC1872c, null, i7, enumC1853a2, 1, null);
        }
        return new C1916g(interfaceC1872c, null, i7, enumC1853a2, 2, null);
    }

    public static /* synthetic */ InterfaceC1872c b(InterfaceC1872c interfaceC1872c, int i6, EnumC1853a enumC1853a, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i6 = -2;
        }
        if ((i7 & 2) != 0) {
            enumC1853a = EnumC1853a.f17010m;
        }
        return AbstractC1874e.a(interfaceC1872c, i6, enumC1853a);
    }

    public static final InterfaceC1872c c(InterfaceC1872c interfaceC1872c) {
        return b(interfaceC1872c, -1, null, 2, null);
    }
}
