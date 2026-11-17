package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.A;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class D implements C {
    D() {
    }

    private static int i(int i6, Object obj, Object obj2) {
        B b6 = (B) obj;
        A a6 = (A) obj2;
        int iA = 0;
        if (b6.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : b6.entrySet()) {
            iA += a6.a(i6, entry.getKey(), entry.getValue());
        }
        return iA;
    }

    private static B j(Object obj, Object obj2) {
        B bM = (B) obj;
        B b6 = (B) obj2;
        if (!b6.isEmpty()) {
            if (!bM.j()) {
                bM = bM.m();
            }
            bM.l(b6);
        }
        return bM;
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public Object b(Object obj) {
        ((B) obj).k();
        return obj;
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public A.a c(Object obj) {
        return ((A) obj).c();
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public Map d(Object obj) {
        return (B) obj;
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public Object e(Object obj) {
        return B.d().m();
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public int f(int i6, Object obj, Object obj2) {
        return i(i6, obj, obj2);
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public boolean g(Object obj) {
        return !((B) obj).j();
    }

    @Override // androidx.datastore.preferences.protobuf.C
    public Map h(Object obj) {
        return (B) obj;
    }
}
