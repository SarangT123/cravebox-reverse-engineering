package W5;

import T4.AbstractC0384i;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: h, reason: collision with root package name */
    public static final a f5339h = new a(null);

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f5340a;

    /* renamed from: b, reason: collision with root package name */
    public int f5341b;

    /* renamed from: c, reason: collision with root package name */
    public int f5342c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f5343d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f5344e;

    /* renamed from: f, reason: collision with root package name */
    public z f5345f;

    /* renamed from: g, reason: collision with root package name */
    public z f5346g;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public z() {
        this.f5340a = new byte[8192];
        this.f5344e = true;
        this.f5343d = false;
    }

    public final void a() {
        int i6;
        z zVar = this.f5346g;
        if (zVar == this) {
            throw new IllegalStateException("cannot compact");
        }
        kotlin.jvm.internal.m.c(zVar);
        if (zVar.f5344e) {
            int i7 = this.f5342c - this.f5341b;
            z zVar2 = this.f5346g;
            kotlin.jvm.internal.m.c(zVar2);
            int i8 = 8192 - zVar2.f5342c;
            z zVar3 = this.f5346g;
            kotlin.jvm.internal.m.c(zVar3);
            if (zVar3.f5343d) {
                i6 = 0;
            } else {
                z zVar4 = this.f5346g;
                kotlin.jvm.internal.m.c(zVar4);
                i6 = zVar4.f5341b;
            }
            if (i7 > i8 + i6) {
                return;
            }
            z zVar5 = this.f5346g;
            kotlin.jvm.internal.m.c(zVar5);
            g(zVar5, i7);
            b();
            A.b(this);
        }
    }

    public final z b() {
        z zVar = this.f5345f;
        if (zVar == this) {
            zVar = null;
        }
        z zVar2 = this.f5346g;
        kotlin.jvm.internal.m.c(zVar2);
        zVar2.f5345f = this.f5345f;
        z zVar3 = this.f5345f;
        kotlin.jvm.internal.m.c(zVar3);
        zVar3.f5346g = this.f5346g;
        this.f5345f = null;
        this.f5346g = null;
        return zVar;
    }

    public final z c(z segment) {
        kotlin.jvm.internal.m.f(segment, "segment");
        segment.f5346g = this;
        segment.f5345f = this.f5345f;
        z zVar = this.f5345f;
        kotlin.jvm.internal.m.c(zVar);
        zVar.f5346g = segment;
        this.f5345f = segment;
        return segment;
    }

    public final z d() {
        this.f5343d = true;
        return new z(this.f5340a, this.f5341b, this.f5342c, true, false);
    }

    public final z e(int i6) {
        z zVarC;
        if (i6 <= 0 || i6 > this.f5342c - this.f5341b) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i6 >= 1024) {
            zVarC = d();
        } else {
            zVarC = A.c();
            byte[] bArr = this.f5340a;
            byte[] bArr2 = zVarC.f5340a;
            int i7 = this.f5341b;
            AbstractC0384i.g(bArr, bArr2, 0, i7, i7 + i6, 2, null);
        }
        zVarC.f5342c = zVarC.f5341b + i6;
        this.f5341b += i6;
        z zVar = this.f5346g;
        kotlin.jvm.internal.m.c(zVar);
        zVar.c(zVarC);
        return zVarC;
    }

    public final z f() {
        byte[] bArr = this.f5340a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        kotlin.jvm.internal.m.e(bArrCopyOf, "copyOf(this, size)");
        return new z(bArrCopyOf, this.f5341b, this.f5342c, false, true);
    }

    public final void g(z sink, int i6) {
        kotlin.jvm.internal.m.f(sink, "sink");
        if (!sink.f5344e) {
            throw new IllegalStateException("only owner can write");
        }
        int i7 = sink.f5342c;
        if (i7 + i6 > 8192) {
            if (sink.f5343d) {
                throw new IllegalArgumentException();
            }
            int i8 = sink.f5341b;
            if ((i7 + i6) - i8 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.f5340a;
            AbstractC0384i.g(bArr, bArr, 0, i8, i7, 2, null);
            sink.f5342c -= sink.f5341b;
            sink.f5341b = 0;
        }
        byte[] bArr2 = this.f5340a;
        byte[] bArr3 = sink.f5340a;
        int i9 = sink.f5342c;
        int i10 = this.f5341b;
        AbstractC0384i.e(bArr2, bArr3, i9, i10, i10 + i6);
        sink.f5342c += i6;
        this.f5341b += i6;
    }

    public z(byte[] data, int i6, int i7, boolean z6, boolean z7) {
        kotlin.jvm.internal.m.f(data, "data");
        this.f5340a = data;
        this.f5341b = i6;
        this.f5342c = i7;
        this.f5343d = z6;
        this.f5344e = z7;
    }
}
