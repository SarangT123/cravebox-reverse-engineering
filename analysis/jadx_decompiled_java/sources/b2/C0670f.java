package b2;

import android.app.Activity;
import androidx.fragment.app.AbstractActivityC0620j;
import c2.AbstractC0733p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0670f {

    /* renamed from: a, reason: collision with root package name */
    private final Object f9478a;

    public C0670f(Activity activity) {
        AbstractC0733p.m(activity, "Activity must not be null");
        this.f9478a = activity;
    }

    public final boolean a() {
        return this.f9478a instanceof AbstractActivityC0620j;
    }

    public final boolean b() {
        return this.f9478a instanceof Activity;
    }

    public final Activity c() {
        return (Activity) this.f9478a;
    }

    public final AbstractActivityC0620j d() {
        return (AbstractActivityC0620j) this.f9478a;
    }
}
