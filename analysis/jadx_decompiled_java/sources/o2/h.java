package o2;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class h extends Handler {

    /* renamed from: a, reason: collision with root package name */
    private final Looper f16738a;

    public h(Looper looper) {
        super(looper);
        this.f16738a = Looper.getMainLooper();
    }

    public h(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f16738a = Looper.getMainLooper();
    }
}
