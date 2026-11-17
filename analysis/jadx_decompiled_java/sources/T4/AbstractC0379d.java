package T4;

import h5.InterfaceC1569a;
import java.util.AbstractCollection;
import java.util.Collection;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: T4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0379d extends AbstractCollection implements Collection, InterfaceC1569a {
    protected AbstractC0379d() {
    }

    public abstract int c();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return c();
    }
}
