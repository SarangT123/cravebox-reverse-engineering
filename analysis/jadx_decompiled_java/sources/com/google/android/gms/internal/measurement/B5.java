package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class B5 {

    /* renamed from: c, reason: collision with root package name */
    private static final B5 f11442c = new B5();

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f11443d = 0;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f11445b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private final F5 f11444a = new C1006k5();

    private B5() {
    }

    public static B5 a() {
        return f11442c;
    }

    public final E5 b(Class cls) {
        AbstractC0934c5.a(cls, "messageType");
        ConcurrentMap concurrentMap = this.f11445b;
        E5 e5A = (E5) concurrentMap.get(cls);
        if (e5A == null) {
            e5A = this.f11444a.a(cls);
            AbstractC0934c5.a(cls, "messageType");
            E5 e52 = (E5) concurrentMap.putIfAbsent(cls, e5A);
            if (e52 != null) {
                return e52;
            }
        }
        return e5A;
    }
}
