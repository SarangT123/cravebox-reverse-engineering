package N5;

import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f3443a = new f();

    private f() {
    }

    public static final boolean b(String method) {
        m.f(method, "method");
        return (m.b(method, "GET") || m.b(method, "HEAD")) ? false : true;
    }

    public static final boolean e(String method) {
        m.f(method, "method");
        return m.b(method, "POST") || m.b(method, "PUT") || m.b(method, "PATCH") || m.b(method, "PROPPATCH") || m.b(method, "REPORT");
    }

    public final boolean a(String method) {
        m.f(method, "method");
        return m.b(method, "POST") || m.b(method, "PATCH") || m.b(method, "PUT") || m.b(method, "DELETE") || m.b(method, "MOVE");
    }

    public final boolean c(String method) {
        m.f(method, "method");
        return !m.b(method, "PROPFIND");
    }

    public final boolean d(String method) {
        m.f(method, "method");
        return m.b(method, "PROPFIND");
    }
}
