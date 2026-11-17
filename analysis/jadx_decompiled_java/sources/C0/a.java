package C0;

import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f222a = new a();

    private a() {
    }

    @Override // C0.b
    public void a(B0.a tag, String message) {
        m.f(tag, "tag");
        m.f(message, "message");
    }

    @Override // C0.b
    public void b(B0.a tag, String message, Object... args) {
        m.f(tag, "tag");
        m.f(message, "message");
        m.f(args, "args");
    }

    @Override // C0.b
    public boolean c(B0.a tag) {
        m.f(tag, "tag");
        return false;
    }
}
