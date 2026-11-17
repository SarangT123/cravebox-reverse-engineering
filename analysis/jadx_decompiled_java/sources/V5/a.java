package V5;

import W5.C;
import W5.C0432h;
import W5.k;
import W5.l;
import d5.AbstractC1418b;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a implements Closeable {

    /* renamed from: m, reason: collision with root package name */
    private final C0432h f4846m;

    /* renamed from: n, reason: collision with root package name */
    private final Deflater f4847n;

    /* renamed from: o, reason: collision with root package name */
    private final l f4848o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f4849p;

    public a(boolean z6) {
        this.f4849p = z6;
        C0432h c0432h = new C0432h();
        this.f4846m = c0432h;
        Deflater deflater = new Deflater(-1, true);
        this.f4847n = deflater;
        this.f4848o = new l((C) c0432h, deflater);
    }

    private final boolean h(C0432h c0432h, k kVar) {
        return c0432h.n0(c0432h.size() - kVar.C(), kVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.f4848o.close();
    }

    public final void f(C0432h buffer) throws IOException {
        m.f(buffer, "buffer");
        if (!(this.f4846m.size() == 0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f4849p) {
            this.f4847n.reset();
        }
        this.f4848o.r(buffer, buffer.size());
        this.f4848o.flush();
        if (h(this.f4846m, b.f4850a)) {
            long size = this.f4846m.size() - 4;
            C0432h.a aVarX0 = C0432h.x0(this.f4846m, null, 1, null);
            try {
                aVarX0.i(size);
                AbstractC1418b.a(aVarX0, null);
            } finally {
            }
        } else {
            this.f4846m.writeByte(0);
        }
        C0432h c0432h = this.f4846m;
        buffer.r(c0432h, c0432h.size());
    }
}
