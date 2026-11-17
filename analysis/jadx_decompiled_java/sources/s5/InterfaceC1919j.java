package s5;

import q5.EnumC1853a;
import r5.InterfaceC1872c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s5.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1919j extends InterfaceC1872c {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: s5.j$a */
    public static final class a {
        public static /* synthetic */ InterfaceC1872c a(InterfaceC1919j interfaceC1919j, X4.i iVar, int i6, EnumC1853a enumC1853a, int i7, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i7 & 1) != 0) {
                iVar = X4.j.f5475m;
            }
            if ((i7 & 2) != 0) {
                i6 = -3;
            }
            if ((i7 & 4) != 0) {
                enumC1853a = EnumC1853a.f17010m;
            }
            return interfaceC1919j.a(iVar, i6, enumC1853a);
        }
    }

    InterfaceC1872c a(X4.i iVar, int i6, EnumC1853a enumC1853a);
}
