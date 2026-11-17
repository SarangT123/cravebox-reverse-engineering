package g4;

import f4.InterfaceC1470a;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: g4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C1486a implements Map.Entry {

    /* renamed from: m, reason: collision with root package name */
    private final String f15421m;

    /* renamed from: n, reason: collision with root package name */
    private final C1489d f15422n;

    C1486a(String str, C1489d c1489d) {
        this.f15421m = str;
        this.f15422n = c1489d;
    }

    @Override // java.util.Map.Entry
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public String getKey() {
        return this.f15421m;
    }

    @Override // java.util.Map.Entry
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public InterfaceC1470a getValue() {
        return (InterfaceC1470a) this.f15422n.get();
    }

    @Override // java.util.Map.Entry
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC1470a setValue(InterfaceC1470a interfaceC1470a) {
        throw new UnsupportedOperationException("Not implemented");
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1486a)) {
            return false;
        }
        C1486a c1486a = (C1486a) obj;
        return this.f15421m.equals(c1486a.getKey()) && this.f15422n.equals(c1486a.f15422n);
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return (this.f15421m.hashCode() * 31) + this.f15422n.hashCode();
    }
}
