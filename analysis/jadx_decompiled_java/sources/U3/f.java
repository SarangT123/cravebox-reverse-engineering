package U3;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f extends Z3.c {

    /* renamed from: B, reason: collision with root package name */
    private static final Writer f4670B = new a();

    /* renamed from: C, reason: collision with root package name */
    private static final R3.j f4671C = new R3.j("closed");

    /* renamed from: A, reason: collision with root package name */
    private R3.g f4672A;

    /* renamed from: y, reason: collision with root package name */
    private final List f4673y;

    /* renamed from: z, reason: collision with root package name */
    private String f4674z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends Writer {
        a() {
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i6, int i7) {
            throw new AssertionError();
        }
    }

    public f() {
        super(f4670B);
        this.f4673y = new ArrayList();
        this.f4672A = R3.h.f4256m;
    }

    private R3.g E0() {
        return (R3.g) this.f4673y.get(r0.size() - 1);
    }

    private void F0(R3.g gVar) {
        if (this.f4674z != null) {
            if (!gVar.i() || D()) {
                ((R3.i) E0()).n(this.f4674z, gVar);
            }
            this.f4674z = null;
            return;
        }
        if (this.f4673y.isEmpty()) {
            this.f4672A = gVar;
            return;
        }
        R3.g gVarE0 = E0();
        if (!(gVarE0 instanceof R3.f)) {
            throw new IllegalStateException();
        }
        ((R3.f) gVarE0).n(gVar);
    }

    @Override // Z3.c
    public Z3.c A0(String str) {
        if (str == null) {
            return W();
        }
        F0(new R3.j(str));
        return this;
    }

    @Override // Z3.c
    public Z3.c B0(boolean z6) {
        F0(new R3.j(Boolean.valueOf(z6)));
        return this;
    }

    public R3.g D0() {
        if (this.f4673y.isEmpty()) {
            return this.f4672A;
        }
        throw new IllegalStateException("Expected one JSON element but was " + this.f4673y);
    }

    @Override // Z3.c
    public Z3.c T(String str) {
        Objects.requireNonNull(str, "name == null");
        if (this.f4673y.isEmpty() || this.f4674z != null) {
            throw new IllegalStateException();
        }
        if (!(E0() instanceof R3.i)) {
            throw new IllegalStateException();
        }
        this.f4674z = str;
        return this;
    }

    @Override // Z3.c
    public Z3.c W() {
        F0(R3.h.f4256m);
        return this;
    }

    @Override // Z3.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f4673y.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        this.f4673y.add(f4671C);
    }

    @Override // Z3.c
    public Z3.c i() {
        R3.f fVar = new R3.f();
        F0(fVar);
        this.f4673y.add(fVar);
        return this;
    }

    @Override // Z3.c
    public Z3.c k() {
        R3.i iVar = new R3.i();
        F0(iVar);
        this.f4673y.add(iVar);
        return this;
    }

    @Override // Z3.c
    public Z3.c w0(double d6) {
        if (M() || !(Double.isNaN(d6) || Double.isInfinite(d6))) {
            F0(new R3.j(Double.valueOf(d6)));
            return this;
        }
        throw new IllegalArgumentException("JSON forbids NaN and infinities: " + d6);
    }

    @Override // Z3.c
    public Z3.c x() {
        if (this.f4673y.isEmpty() || this.f4674z != null) {
            throw new IllegalStateException();
        }
        if (!(E0() instanceof R3.f)) {
            throw new IllegalStateException();
        }
        this.f4673y.remove(r0.size() - 1);
        return this;
    }

    @Override // Z3.c
    public Z3.c x0(long j6) {
        F0(new R3.j(Long.valueOf(j6)));
        return this;
    }

    @Override // Z3.c
    public Z3.c y() {
        if (this.f4673y.isEmpty() || this.f4674z != null) {
            throw new IllegalStateException();
        }
        if (!(E0() instanceof R3.i)) {
            throw new IllegalStateException();
        }
        this.f4673y.remove(r0.size() - 1);
        return this;
    }

    @Override // Z3.c
    public Z3.c y0(Boolean bool) {
        if (bool == null) {
            return W();
        }
        F0(new R3.j(bool));
        return this;
    }

    @Override // Z3.c
    public Z3.c z0(Number number) {
        if (number == null) {
            return W();
        }
        if (!M()) {
            double dDoubleValue = number.doubleValue();
            if (Double.isNaN(dDoubleValue) || Double.isInfinite(dDoubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        F0(new R3.j(number));
        return this;
    }

    @Override // Z3.c, java.io.Flushable
    public void flush() {
    }
}
