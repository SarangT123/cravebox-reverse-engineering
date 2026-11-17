package q2;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q2.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class HandlerC1845p extends Handler {

    /* renamed from: a, reason: collision with root package name */
    private final Looper f17005a;

    public HandlerC1845p(Looper looper) {
        super(looper);
        this.f17005a = Looper.getMainLooper();
    }

    public HandlerC1845p(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f17005a = Looper.getMainLooper();
    }
}
