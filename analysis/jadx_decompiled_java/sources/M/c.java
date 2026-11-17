package M;

import android.content.Context;
import android.util.Log;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f3155a = new c();

    private c() {
    }

    public final Object a(Context context, String tag, Function1 manager) {
        m.f(context, "context");
        m.f(tag, "tag");
        m.f(manager, "manager");
        try {
            return manager.d(context);
        } catch (NoClassDefFoundError unused) {
            Log.d(tag, "Unable to find adservices code, check manifest for uses-library tag, versionS=" + b.f3152a.b());
            return null;
        }
    }
}
