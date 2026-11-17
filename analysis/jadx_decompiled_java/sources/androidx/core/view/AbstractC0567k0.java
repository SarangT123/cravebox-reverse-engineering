package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.core.view.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0567k0 {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.k0$a */
    static class a {
        static void a(Window window, boolean z6) {
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z6 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.k0$b */
    static class b {
        static void a(Window window, boolean z6) {
            window.setDecorFitsSystemWindows(z6);
        }
    }

    public static void a(Window window, boolean z6) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.a(window, z6);
        } else {
            a.a(window, z6);
        }
    }
}
