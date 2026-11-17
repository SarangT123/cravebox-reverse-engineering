package N5;

import H5.E;
import H5.x;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h extends E {

    /* renamed from: m, reason: collision with root package name */
    private final String f3453m;

    /* renamed from: n, reason: collision with root package name */
    private final long f3454n;

    /* renamed from: o, reason: collision with root package name */
    private final W5.j f3455o;

    public h(String str, long j6, W5.j source) {
        m.f(source, "source");
        this.f3453m = str;
        this.f3454n = j6;
        this.f3455o = source;
    }

    @Override // H5.E
    public long contentLength() {
        return this.f3454n;
    }

    @Override // H5.E
    public x contentType() {
        String str = this.f3453m;
        if (str != null) {
            return x.f2367g.c(str);
        }
        return null;
    }

    @Override // H5.E
    public W5.j source() {
        return this.f3455o;
    }
}
