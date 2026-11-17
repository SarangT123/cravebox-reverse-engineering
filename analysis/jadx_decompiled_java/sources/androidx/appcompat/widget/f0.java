package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class f0 extends Y {

    /* renamed from: b, reason: collision with root package name */
    private final WeakReference f7665b;

    public f0(Context context, Resources resources) {
        super(resources);
        this.f7665b = new WeakReference(context);
    }

    @Override // android.content.res.Resources
    public Drawable getDrawable(int i6) {
        Drawable drawableA = a(i6);
        Context context = (Context) this.f7665b.get();
        if (drawableA != null && context != null) {
            X.g().w(context, i6, drawableA);
        }
        return drawableA;
    }
}
