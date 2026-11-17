package K;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final Class f2776a;

    /* renamed from: b, reason: collision with root package name */
    private final Function1 f2777b;

    public f(Class clazz, Function1 initializer) {
        m.f(clazz, "clazz");
        m.f(initializer, "initializer");
        this.f2776a = clazz;
        this.f2777b = initializer;
    }

    public final Class a() {
        return this.f2776a;
    }

    public final Function1 b() {
        return this.f2777b;
    }
}
