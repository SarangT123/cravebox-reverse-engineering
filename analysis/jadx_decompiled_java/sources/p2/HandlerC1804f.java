package p2;

import android.os.Handler;
import android.os.Looper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: p2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class HandlerC1804f extends Handler {

    /* renamed from: a, reason: collision with root package name */
    private final Looper f16864a;

    public HandlerC1804f(Looper looper) {
        super(looper);
        this.f16864a = Looper.getMainLooper();
    }

    public HandlerC1804f(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f16864a = Looper.getMainLooper();
    }
}
