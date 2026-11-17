package F3;

import E3.V;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1168a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static V f1169b;

    private a() {
    }

    public static final void b() {
        try {
            if (f1169b == null) {
                f1168a.c(V.f712a.a());
            }
            a aVar = f1168a;
            if (aVar.a().a()) {
                aVar.a().b();
            }
        } catch (Exception unused) {
        }
    }

    public final V a() {
        V v6 = f1169b;
        if (v6 != null) {
            return v6;
        }
        m.t("sharedSessionRepository");
        return null;
    }

    public final void c(V v6) {
        m.f(v6, "<set-?>");
        f1169b = v6;
    }
}
