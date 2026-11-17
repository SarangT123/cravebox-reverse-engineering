package W4;

import java.util.Comparator;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class f implements Comparator {

    /* renamed from: m, reason: collision with root package name */
    public static final f f5258m = new f();

    private f() {
    }

    @Override // java.util.Comparator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Comparable a6, Comparable b6) {
        m.f(a6, "a");
        m.f(b6, "b");
        return b6.compareTo(a6);
    }

    @Override // java.util.Comparator
    public final Comparator reversed() {
        return e.f5257m;
    }
}
