package T4;

import h5.InterfaceC1569a;
import java.util.AbstractList;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: T4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0380e extends AbstractList implements List, InterfaceC1569a {
    protected AbstractC0380e() {
    }

    public abstract int c();

    public abstract Object d(int i6);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i6) {
        return d(i6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return c();
    }
}
