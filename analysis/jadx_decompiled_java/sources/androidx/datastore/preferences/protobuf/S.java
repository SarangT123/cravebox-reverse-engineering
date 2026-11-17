package androidx.datastore.preferences.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class S {

    /* renamed from: c, reason: collision with root package name */
    private static final S f8357c = new S();

    /* renamed from: d, reason: collision with root package name */
    static boolean f8358d = false;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f8360b = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    private final X f8359a = new C0610z();

    private S() {
    }

    public static S a() {
        return f8357c;
    }

    public W b(Class cls, W w6) {
        AbstractC0604t.b(cls, "messageType");
        AbstractC0604t.b(w6, "schema");
        return (W) this.f8360b.putIfAbsent(cls, w6);
    }

    public W c(Class cls) {
        W wB;
        AbstractC0604t.b(cls, "messageType");
        W wA = (W) this.f8360b.get(cls);
        return (wA != null || (wB = b(cls, (wA = this.f8359a.a(cls)))) == null) ? wA : wB;
    }

    public W d(Object obj) {
        return c(obj.getClass());
    }
}
