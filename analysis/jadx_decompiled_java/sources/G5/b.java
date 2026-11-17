package G5;

import T4.AbstractC0390o;
import java.util.List;
import k5.InterfaceC1643c;
import kotlin.jvm.internal.DefaultConstructorMarker;
import z5.InterfaceC2163b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {
    public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ InterfaceC2163b b(b bVar, InterfaceC1643c interfaceC1643c, List list, int i6, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
        }
        if ((i6 & 2) != 0) {
            list = AbstractC0390o.i();
        }
        return bVar.a(interfaceC1643c, list);
    }

    public abstract InterfaceC2163b a(InterfaceC1643c interfaceC1643c, List list);

    private b() {
    }
}
