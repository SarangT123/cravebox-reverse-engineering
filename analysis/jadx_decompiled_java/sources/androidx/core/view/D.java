package androidx.core.view;

import android.view.View;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface D {
    void onNestedPreScroll(View view, int i6, int i7, int[] iArr, int i8);

    void onNestedScroll(View view, int i6, int i7, int i8, int i9, int i10);

    void onNestedScrollAccepted(View view, View view2, int i6, int i7);

    boolean onStartNestedScroll(View view, View view2, int i6, int i7);

    void onStopNestedScroll(View view, int i6);
}
