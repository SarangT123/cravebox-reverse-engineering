package H5;

import W5.C0432h;
import com.facebook.react.uimanager.ViewDefaults;
import d5.AbstractC1418b;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.C1711d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class E implements Closeable {
    public static final b Companion = new b(null);
    private Reader reader;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a extends Reader {

        /* renamed from: m, reason: collision with root package name */
        private boolean f2058m;

        /* renamed from: n, reason: collision with root package name */
        private Reader f2059n;

        /* renamed from: o, reason: collision with root package name */
        private final W5.j f2060o;

        /* renamed from: p, reason: collision with root package name */
        private final Charset f2061p;

        public a(W5.j source, Charset charset) {
            kotlin.jvm.internal.m.f(source, "source");
            kotlin.jvm.internal.m.f(charset, "charset");
            this.f2060o = source;
            this.f2061p = charset;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f2058m = true;
            Reader reader = this.f2059n;
            if (reader != null) {
                reader.close();
            } else {
                this.f2060o.close();
            }
        }

        @Override // java.io.Reader
        public int read(char[] cbuf, int i6, int i7) throws IOException {
            kotlin.jvm.internal.m.f(cbuf, "cbuf");
            if (this.f2058m) {
                throw new IOException("Stream closed");
            }
            Reader inputStreamReader = this.f2059n;
            if (inputStreamReader == null) {
                inputStreamReader = new InputStreamReader(this.f2060o.u0(), I5.c.G(this.f2060o, this.f2061p));
                this.f2059n = inputStreamReader;
            }
            return inputStreamReader.read(cbuf, i6, i7);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class a extends E {

            /* renamed from: m, reason: collision with root package name */
            final /* synthetic */ W5.j f2062m;

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ x f2063n;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ long f2064o;

            a(W5.j jVar, x xVar, long j6) {
                this.f2062m = jVar;
                this.f2063n = xVar;
                this.f2064o = j6;
            }

            @Override // H5.E
            public long contentLength() {
                return this.f2064o;
            }

            @Override // H5.E
            public x contentType() {
                return this.f2063n;
            }

            @Override // H5.E
            public W5.j source() {
                return this.f2062m;
            }
        }

        private b() {
        }

        public static /* synthetic */ E i(b bVar, byte[] bArr, x xVar, int i6, Object obj) {
            if ((i6 & 1) != 0) {
                xVar = null;
            }
            return bVar.h(bArr, xVar);
        }

        public final E a(x xVar, long j6, W5.j content) {
            kotlin.jvm.internal.m.f(content, "content");
            return e(content, xVar, j6);
        }

        public final E b(x xVar, W5.k content) {
            kotlin.jvm.internal.m.f(content, "content");
            return f(content, xVar);
        }

        public final E c(x xVar, String content) {
            kotlin.jvm.internal.m.f(content, "content");
            return g(content, xVar);
        }

        public final E d(x xVar, byte[] content) {
            kotlin.jvm.internal.m.f(content, "content");
            return h(content, xVar);
        }

        public final E e(W5.j asResponseBody, x xVar, long j6) {
            kotlin.jvm.internal.m.f(asResponseBody, "$this$asResponseBody");
            return new a(asResponseBody, xVar, j6);
        }

        public final E f(W5.k toResponseBody, x xVar) {
            kotlin.jvm.internal.m.f(toResponseBody, "$this$toResponseBody");
            return e(new C0432h().E(toResponseBody), xVar, toResponseBody.C());
        }

        public final E g(String toResponseBody, x xVar) {
            kotlin.jvm.internal.m.f(toResponseBody, "$this$toResponseBody");
            Charset charset = C1711d.f16504b;
            if (xVar != null) {
                Charset charsetD = x.d(xVar, null, 1, null);
                if (charsetD == null) {
                    xVar = x.f2367g.c(xVar + "; charset=utf-8");
                } else {
                    charset = charsetD;
                }
            }
            C0432h c0432hQ0 = new C0432h().Q0(toResponseBody, charset);
            return e(c0432hQ0, xVar, c0432hQ0.size());
        }

        public final E h(byte[] toResponseBody, x xVar) {
            kotlin.jvm.internal.m.f(toResponseBody, "$this$toResponseBody");
            return e(new C0432h().write(toResponseBody), xVar, toResponseBody.length);
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final E create(x xVar, long j6, W5.j jVar) {
        return Companion.a(xVar, j6, jVar);
    }

    private final Charset f() {
        Charset charsetC;
        x xVarContentType = contentType();
        return (xVarContentType == null || (charsetC = xVarContentType.c(C1711d.f16504b)) == null) ? C1711d.f16504b : charsetC;
    }

    public final InputStream byteStream() {
        return source().u0();
    }

    public final W5.k byteString() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > ViewDefaults.NUMBER_OF_LINES) {
            throw new IOException("Cannot buffer entire body for content length: " + jContentLength);
        }
        W5.j jVarSource = source();
        try {
            W5.k kVarP = jVarSource.P();
            AbstractC1418b.a(jVarSource, null);
            int iC = kVarP.C();
            if (jContentLength == -1 || jContentLength == iC) {
                return kVarP;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + iC + ") disagree");
        } finally {
        }
    }

    public final byte[] bytes() throws IOException {
        long jContentLength = contentLength();
        if (jContentLength > ViewDefaults.NUMBER_OF_LINES) {
            throw new IOException("Cannot buffer entire body for content length: " + jContentLength);
        }
        W5.j jVarSource = source();
        try {
            byte[] bArrO = jVarSource.o();
            AbstractC1418b.a(jVarSource, null);
            int length = bArrO.length;
            if (jContentLength == -1 || jContentLength == length) {
                return bArrO;
            }
            throw new IOException("Content-Length (" + jContentLength + ") and stream length (" + length + ") disagree");
        } finally {
        }
    }

    public final Reader charStream() {
        Reader reader = this.reader;
        if (reader != null) {
            return reader;
        }
        a aVar = new a(source(), f());
        this.reader = aVar;
        return aVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        I5.c.j(source());
    }

    public abstract long contentLength();

    public abstract x contentType();

    public abstract W5.j source();

    public final String string() throws IOException {
        W5.j jVarSource = source();
        try {
            String strJ = jVarSource.J(I5.c.G(jVarSource, f()));
            AbstractC1418b.a(jVarSource, null);
            return strJ;
        } finally {
        }
    }

    public static final E create(x xVar, W5.k kVar) {
        return Companion.b(xVar, kVar);
    }

    public static final E create(x xVar, String str) {
        return Companion.c(xVar, str);
    }

    public static final E create(x xVar, byte[] bArr) {
        return Companion.d(xVar, bArr);
    }

    public static final E create(W5.j jVar, x xVar, long j6) {
        return Companion.e(jVar, xVar, j6);
    }

    public static final E create(W5.k kVar, x xVar) {
        return Companion.f(kVar, xVar);
    }

    public static final E create(String str, x xVar) {
        return Companion.g(str, xVar);
    }

    public static final E create(byte[] bArr, x xVar) {
        return Companion.h(bArr, xVar);
    }
}
