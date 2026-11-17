package k;

import java.util.HashMap;
import java.util.Map;
import k.C1618b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: k.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1617a extends C1618b {

    /* renamed from: q, reason: collision with root package name */
    private final HashMap f15989q = new HashMap();

    public boolean contains(Object obj) {
        return this.f15989q.containsKey(obj);
    }

    @Override // k.C1618b
    protected C1618b.c d(Object obj) {
        return (C1618b.c) this.f15989q.get(obj);
    }

    @Override // k.C1618b
    public Object l(Object obj, Object obj2) {
        C1618b.c cVarD = d(obj);
        if (cVarD != null) {
            return cVarD.f15995n;
        }
        this.f15989q.put(obj, i(obj, obj2));
        return null;
    }

    @Override // k.C1618b
    public Object m(Object obj) {
        Object objM = super.m(obj);
        this.f15989q.remove(obj);
        return objM;
    }

    public Map.Entry n(Object obj) {
        if (contains(obj)) {
            return ((C1618b.c) this.f15989q.get(obj)).f15997p;
        }
        return null;
    }
}
