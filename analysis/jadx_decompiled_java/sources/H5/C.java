package H5;

import d5.AbstractC1418b;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.C1711d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class C {
    public static final a Companion = new a(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: H5.C$a$a, reason: collision with other inner class name */
        public static final class C0045a extends C {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ File f2023a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ x f2024b;

            C0045a(File file, x xVar) {
                this.f2023a = file;
                this.f2024b = xVar;
            }

            @Override // H5.C
            public long contentLength() {
                return this.f2023a.length();
            }

            @Override // H5.C
            public x contentType() {
                return this.f2024b;
            }

            @Override // H5.C
            public void writeTo(W5.i sink) throws IOException {
                kotlin.jvm.internal.m.f(sink, "sink");
                W5.E eJ = W5.s.j(this.f2023a);
                try {
                    sink.C(eJ);
                    AbstractC1418b.a(eJ, null);
                } finally {
                }
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class b extends C {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ W5.k f2025a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ x f2026b;

            b(W5.k kVar, x xVar) {
                this.f2025a = kVar;
                this.f2026b = xVar;
            }

            @Override // H5.C
            public long contentLength() {
                return this.f2025a.C();
            }

            @Override // H5.C
            public x contentType() {
                return this.f2026b;
            }

            @Override // H5.C
            public void writeTo(W5.i sink) {
                kotlin.jvm.internal.m.f(sink, "sink");
                sink.E(this.f2025a);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class c extends C {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ byte[] f2027a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ x f2028b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ int f2029c;

            /* renamed from: d, reason: collision with root package name */
            final /* synthetic */ int f2030d;

            c(byte[] bArr, x xVar, int i6, int i7) {
                this.f2027a = bArr;
                this.f2028b = xVar;
                this.f2029c = i6;
                this.f2030d = i7;
            }

            @Override // H5.C
            public long contentLength() {
                return this.f2029c;
            }

            @Override // H5.C
            public x contentType() {
                return this.f2028b;
            }

            @Override // H5.C
            public void writeTo(W5.i sink) {
                kotlin.jvm.internal.m.f(sink, "sink");
                sink.write(this.f2027a, this.f2030d, this.f2029c);
            }
        }

        private a() {
        }

        public static /* synthetic */ C i(a aVar, x xVar, byte[] bArr, int i6, int i7, int i8, Object obj) {
            if ((i8 & 4) != 0) {
                i6 = 0;
            }
            if ((i8 & 8) != 0) {
                i7 = bArr.length;
            }
            return aVar.d(xVar, bArr, i6, i7);
        }

        public static /* synthetic */ C j(a aVar, byte[] bArr, x xVar, int i6, int i7, int i8, Object obj) {
            if ((i8 & 1) != 0) {
                xVar = null;
            }
            if ((i8 & 2) != 0) {
                i6 = 0;
            }
            if ((i8 & 4) != 0) {
                i7 = bArr.length;
            }
            return aVar.h(bArr, xVar, i6, i7);
        }

        public final C a(x xVar, W5.k content) {
            kotlin.jvm.internal.m.f(content, "content");
            return e(content, xVar);
        }

        public final C b(x xVar, File file) {
            kotlin.jvm.internal.m.f(file, "file");
            return f(file, xVar);
        }

        public final C c(x xVar, String content) {
            kotlin.jvm.internal.m.f(content, "content");
            return g(content, xVar);
        }

        public final C d(x xVar, byte[] content, int i6, int i7) {
            kotlin.jvm.internal.m.f(content, "content");
            return h(content, xVar, i6, i7);
        }

        public final C e(W5.k toRequestBody, x xVar) {
            kotlin.jvm.internal.m.f(toRequestBody, "$this$toRequestBody");
            return new b(toRequestBody, xVar);
        }

        public final C f(File asRequestBody, x xVar) {
            kotlin.jvm.internal.m.f(asRequestBody, "$this$asRequestBody");
            return new C0045a(asRequestBody, xVar);
        }

        public final C g(String toRequestBody, x xVar) {
            kotlin.jvm.internal.m.f(toRequestBody, "$this$toRequestBody");
            Charset charset = C1711d.f16504b;
            if (xVar != null) {
                Charset charsetD = x.d(xVar, null, 1, null);
                if (charsetD == null) {
                    xVar = x.f2367g.c(xVar + "; charset=utf-8");
                } else {
                    charset = charsetD;
                }
            }
            byte[] bytes = toRequestBody.getBytes(charset);
            kotlin.jvm.internal.m.e(bytes, "(this as java.lang.String).getBytes(charset)");
            return h(bytes, xVar, 0, bytes.length);
        }

        public final C h(byte[] toRequestBody, x xVar, int i6, int i7) {
            kotlin.jvm.internal.m.f(toRequestBody, "$this$toRequestBody");
            I5.c.i(toRequestBody.length, i6, i7);
            return new c(toRequestBody, xVar, i7, i6);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final C create(x xVar, W5.k kVar) {
        return Companion.a(xVar, kVar);
    }

    public abstract long contentLength();

    public abstract x contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(W5.i iVar);

    public static final C create(x xVar, File file) {
        return Companion.b(xVar, file);
    }

    public static final C create(x xVar, String str) {
        return Companion.c(xVar, str);
    }

    public static final C create(x xVar, byte[] bArr) {
        return a.i(Companion, xVar, bArr, 0, 0, 12, null);
    }

    public static final C create(x xVar, byte[] bArr, int i6) {
        return a.i(Companion, xVar, bArr, i6, 0, 8, null);
    }

    public static final C create(x xVar, byte[] bArr, int i6, int i7) {
        return Companion.d(xVar, bArr, i6, i7);
    }

    public static final C create(W5.k kVar, x xVar) {
        return Companion.e(kVar, xVar);
    }

    public static final C create(File file, x xVar) {
        return Companion.f(file, xVar);
    }

    public static final C create(String str, x xVar) {
        return Companion.g(str, xVar);
    }

    public static final C create(byte[] bArr) {
        return a.j(Companion, bArr, null, 0, 0, 7, null);
    }

    public static final C create(byte[] bArr, x xVar) {
        return a.j(Companion, bArr, xVar, 0, 0, 6, null);
    }

    public static final C create(byte[] bArr, x xVar, int i6) {
        return a.j(Companion, bArr, xVar, i6, 0, 4, null);
    }

    public static final C create(byte[] bArr, x xVar, int i6, int i7) {
        return Companion.h(bArr, xVar, i6, i7);
    }
}
