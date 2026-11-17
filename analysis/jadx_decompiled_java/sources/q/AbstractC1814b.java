package q;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC1814b {
    static Handler a() {
        return Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
    }
}
