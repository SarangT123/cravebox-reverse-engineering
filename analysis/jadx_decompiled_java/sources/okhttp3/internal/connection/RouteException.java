package okhttp3.internal.connection;

import S4.a;
import java.io.IOException;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class RouteException extends RuntimeException {

    /* renamed from: m, reason: collision with root package name */
    private IOException f16847m;

    /* renamed from: n, reason: collision with root package name */
    private final IOException f16848n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RouteException(IOException firstConnectException) {
        super(firstConnectException);
        m.f(firstConnectException, "firstConnectException");
        this.f16848n = firstConnectException;
        this.f16847m = firstConnectException;
    }

    public final void a(IOException e6) {
        m.f(e6, "e");
        a.a(this.f16848n, e6);
        this.f16847m = e6;
    }

    public final IOException b() {
        return this.f16848n;
    }

    public final IOException c() {
        return this.f16847m;
    }
}
