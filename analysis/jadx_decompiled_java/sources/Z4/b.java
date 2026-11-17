package Z4;

import T4.AbstractC0378c;
import T4.AbstractC0384i;
import java.io.Serializable;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class b extends AbstractC0378c implements EnumEntries, Serializable {

    /* renamed from: n, reason: collision with root package name */
    private final Enum[] f6515n;

    public b(Enum[] entries) {
        m.f(entries, "entries");
        this.f6515n = entries;
    }

    @Override // T4.AbstractC0377b, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof Enum) {
            return f((Enum) obj);
        }
        return false;
    }

    @Override // T4.AbstractC0377b
    public int d() {
        return this.f6515n.length;
    }

    public boolean f(Enum element) {
        m.f(element, "element");
        return ((Enum) AbstractC0384i.x(this.f6515n, element.ordinal())) == element;
    }

    @Override // T4.AbstractC0378c, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public Enum get(int i6) {
        AbstractC0378c.f4585m.b(i6, this.f6515n.length);
        return this.f6515n[i6];
    }

    @Override // T4.AbstractC0378c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof Enum) {
            return l((Enum) obj);
        }
        return -1;
    }

    public int l(Enum element) {
        m.f(element, "element");
        int iOrdinal = element.ordinal();
        if (((Enum) AbstractC0384i.x(this.f6515n, iOrdinal)) == element) {
            return iOrdinal;
        }
        return -1;
    }

    @Override // T4.AbstractC0378c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof Enum) {
            return m((Enum) obj);
        }
        return -1;
    }

    public int m(Enum element) {
        m.f(element, "element");
        return indexOf(element);
    }
}
