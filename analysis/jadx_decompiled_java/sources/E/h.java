package E;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class h implements TransformationMethod {

    /* renamed from: m, reason: collision with root package name */
    private final TransformationMethod f588m;

    h(TransformationMethod transformationMethod) {
        this.f588m = transformationMethod;
    }

    public TransformationMethod a() {
        return this.f588m;
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f588m;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        return (charSequence == null || androidx.emoji2.text.f.c().e() != 1) ? charSequence : androidx.emoji2.text.f.c().p(charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View view, CharSequence charSequence, boolean z6, int i6, Rect rect) {
        TransformationMethod transformationMethod = this.f588m;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z6, i6, rect);
        }
    }
}
