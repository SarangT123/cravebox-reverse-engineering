package androidx.fragment.app;

import android.view.View;
import java.util.ArrayList;
import m.C1679a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class G {

    /* renamed from: a, reason: collision with root package name */
    static final I f8848a = new H();

    /* renamed from: b, reason: collision with root package name */
    static final I f8849b = b();

    static void a(Fragment fragment, Fragment fragment2, boolean z6, C1679a c1679a, boolean z7) {
        if (z6) {
            fragment2.getEnterTransitionCallback();
        } else {
            fragment.getEnterTransitionCallback();
        }
    }

    private static I b() {
        try {
            return (I) Class.forName("androidx.transition.FragmentTransitionSupport").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    static void c(C1679a c1679a, C1679a c1679a2) {
        for (int size = c1679a.size() - 1; size >= 0; size--) {
            if (!c1679a2.containsKey((String) c1679a.l(size))) {
                c1679a.j(size);
            }
        }
    }

    static void d(ArrayList arrayList, int i6) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i6);
        }
    }
}
