package Y1;

import android.os.Looper;
import android.os.Message;
import p2.HandlerC1804f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class i extends HandlerC1804f {

    /* renamed from: b, reason: collision with root package name */
    final /* synthetic */ c f5551b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    i(c cVar, Looper looper) {
        super(looper);
        this.f5551b = cVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        c.g(this.f5551b, message);
    }
}
