package X0;

import java.util.LinkedHashSet;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: X0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0436d {

    /* renamed from: a, reason: collision with root package name */
    private final int f5360a;

    /* renamed from: b, reason: collision with root package name */
    private final LinkedHashSet f5361b;

    public C0436d(int i6) {
        this.f5360a = i6;
        this.f5361b = new LinkedHashSet(i6);
    }

    public final synchronized boolean a(Object obj) {
        try {
            if (this.f5361b.size() == this.f5360a) {
                LinkedHashSet linkedHashSet = this.f5361b;
                linkedHashSet.remove(linkedHashSet.iterator().next());
            }
            this.f5361b.remove(obj);
        } catch (Throwable th) {
            throw th;
        }
        return this.f5361b.add(obj);
    }

    public final synchronized boolean b(Object obj) {
        return this.f5361b.contains(obj);
    }
}
