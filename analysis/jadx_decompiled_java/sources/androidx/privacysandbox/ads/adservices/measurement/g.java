package androidx.privacysandbox.ads.adservices.measurement;

import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g extends l {
    /* JADX WARN: Illegal instructions before constructor call */
    public g(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        Object systemService = context.getSystemService((Class<Object>) e.a());
        kotlin.jvm.internal.m.e(systemService, "context.getSystemService…ementManager::class.java)");
        super(f.a(systemService));
    }
}
