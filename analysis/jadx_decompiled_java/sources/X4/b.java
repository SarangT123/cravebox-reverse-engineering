package X4;

import X4.i;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b implements i.c {

    /* renamed from: m, reason: collision with root package name */
    private final Function1 f5469m;

    /* renamed from: n, reason: collision with root package name */
    private final i.c f5470n;

    public b(i.c baseKey, Function1 safeCast) {
        m.f(baseKey, "baseKey");
        m.f(safeCast, "safeCast");
        this.f5469m = safeCast;
        this.f5470n = baseKey instanceof b ? ((b) baseKey).f5470n : baseKey;
    }

    public final boolean a(i.c key) {
        m.f(key, "key");
        return key == this || this.f5470n == key;
    }

    public final i.b b(i.b element) {
        m.f(element, "element");
        return (i.b) this.f5469m.d(element);
    }
}
