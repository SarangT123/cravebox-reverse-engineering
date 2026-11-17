package H5;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class I {
    public abstract void onClosed(H h6, int i6, String str);

    public void onClosing(H webSocket, int i6, String reason) {
        kotlin.jvm.internal.m.f(webSocket, "webSocket");
        kotlin.jvm.internal.m.f(reason, "reason");
    }

    public abstract void onFailure(H h6, Throwable th, D d6);

    public void onMessage(H webSocket, W5.k bytes) {
        kotlin.jvm.internal.m.f(webSocket, "webSocket");
        kotlin.jvm.internal.m.f(bytes, "bytes");
    }

    public abstract void onMessage(H h6, String str);

    public abstract void onOpen(H h6, D d6);
}
