package okhttp3.internal.http2;

import P5.a;
import java.io.IOException;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class StreamResetException extends IOException {

    /* renamed from: m, reason: collision with root package name */
    public final a f16849m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreamResetException(a errorCode) {
        super("stream was reset: " + errorCode);
        m.f(errorCode, "errorCode");
        this.f16849m = errorCode;
    }
}
