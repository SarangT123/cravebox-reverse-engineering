package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0604t;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0608x implements InterfaceC0607w {
    C0608x() {
    }

    static AbstractC0604t.b d(Object obj, long j6) {
        return (AbstractC0604t.b) f0.z(obj, j6);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0607w
    public void a(Object obj, Object obj2, long j6) {
        AbstractC0604t.b bVarD = d(obj, j6);
        AbstractC0604t.b bVarD2 = d(obj2, j6);
        int size = bVarD.size();
        int size2 = bVarD2.size();
        if (size > 0 && size2 > 0) {
            if (!bVarD.u()) {
                bVarD = bVarD.k(size2 + size);
            }
            bVarD.addAll(bVarD2);
        }
        if (size > 0) {
            bVarD2 = bVarD;
        }
        f0.O(obj, j6, bVarD2);
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0607w
    public void b(Object obj, long j6) {
        d(obj, j6).h();
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC0607w
    public List c(Object obj, long j6) {
        AbstractC0604t.b bVarD = d(obj, j6);
        if (bVarD.u()) {
            return bVarD;
        }
        int size = bVarD.size();
        AbstractC0604t.b bVarK = bVarD.k(size == 0 ? 10 : size * 2);
        f0.O(obj, j6, bVarK);
        return bVarK;
    }
}
