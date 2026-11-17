package K5;

import W5.C;
import W5.C0432h;
import W5.m;
import java.io.EOFException;
import java.io.IOException;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class e extends m {

    /* renamed from: n, reason: collision with root package name */
    private boolean f2917n;

    /* renamed from: o, reason: collision with root package name */
    private final Function1 f2918o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(C delegate, Function1 onException) {
        super(delegate);
        kotlin.jvm.internal.m.f(delegate, "delegate");
        kotlin.jvm.internal.m.f(onException, "onException");
        this.f2918o = onException;
    }

    @Override // W5.m, W5.C, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f2917n) {
            return;
        }
        try {
            super.close();
        } catch (IOException e6) {
            this.f2917n = true;
            this.f2918o.d(e6);
        }
    }

    @Override // W5.m, W5.C, java.io.Flushable
    public void flush() {
        if (this.f2917n) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e6) {
            this.f2917n = true;
            this.f2918o.d(e6);
        }
    }

    @Override // W5.m, W5.C
    public void r(C0432h source, long j6) throws EOFException {
        kotlin.jvm.internal.m.f(source, "source");
        if (this.f2917n) {
            source.skip(j6);
            return;
        }
        try {
            super.r(source, j6);
        } catch (IOException e6) {
            this.f2917n = true;
            this.f2918o.d(e6);
        }
    }
}
