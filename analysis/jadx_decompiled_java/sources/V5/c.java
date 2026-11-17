package V5;

import W5.C0432h;
import W5.E;
import W5.q;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c implements Closeable {

    /* renamed from: m, reason: collision with root package name */
    private final C0432h f4851m;

    /* renamed from: n, reason: collision with root package name */
    private final Inflater f4852n;

    /* renamed from: o, reason: collision with root package name */
    private final q f4853o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f4854p;

    public c(boolean z6) {
        this.f4854p = z6;
        C0432h c0432h = new C0432h();
        this.f4851m = c0432h;
        Inflater inflater = new Inflater(true);
        this.f4852n = inflater;
        this.f4853o = new q((E) c0432h, inflater);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f4853o.close();
    }

    public final void f(C0432h buffer) throws DataFormatException, IOException {
        m.f(buffer, "buffer");
        if (!(this.f4851m.size() == 0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f4854p) {
            this.f4852n.reset();
        }
        this.f4851m.C(buffer);
        this.f4851m.writeInt(65535);
        long bytesRead = this.f4852n.getBytesRead() + this.f4851m.size();
        do {
            this.f4853o.f(buffer, Long.MAX_VALUE);
        } while (this.f4852n.getBytesRead() < bytesRead);
    }
}
