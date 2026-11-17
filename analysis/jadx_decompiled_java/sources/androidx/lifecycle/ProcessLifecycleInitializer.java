package androidx.lifecycle;

import T4.AbstractC0390o;
import android.content.Context;
import androidx.lifecycle.t;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements Q.a {
    @Override // Q.a
    public List a() {
        return AbstractC0390o.i();
    }

    @Override // Q.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public l b(Context context) {
        kotlin.jvm.internal.m.f(context, "context");
        androidx.startup.a aVarE = androidx.startup.a.e(context);
        kotlin.jvm.internal.m.e(aVarE, "getInstance(context)");
        if (!aVarE.g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        C0633i.a(context);
        t.b bVar = t.f9183u;
        bVar.b(context);
        return bVar.a();
    }
}
