package T3;

import java.io.IOException;
import java.io.Writer;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class m {
    public static void a(R3.g gVar, Z3.c cVar) {
        U3.m.f4739V.d(cVar, gVar);
    }

    public static Writer b(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new b(appendable);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class b extends Writer {

        /* renamed from: m, reason: collision with root package name */
        private final Appendable f4568m;

        /* renamed from: n, reason: collision with root package name */
        private final a f4569n = new a();

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        private static class a implements CharSequence {

            /* renamed from: m, reason: collision with root package name */
            private char[] f4570m;

            /* renamed from: n, reason: collision with root package name */
            private String f4571n;

            private a() {
            }

            void a(char[] cArr) {
                this.f4570m = cArr;
                this.f4571n = null;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i6) {
                return this.f4570m[i6];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f4570m.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i6, int i7) {
                return new String(this.f4570m, i6, i7 - i6);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.f4571n == null) {
                    this.f4571n = new String(this.f4570m);
                }
                return this.f4571n;
            }
        }

        b(Appendable appendable) {
            this.f4568m = appendable;
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i6, int i7) throws IOException {
            this.f4569n.a(cArr);
            this.f4568m.append(this.f4569n, i6, i7 + i6);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) throws IOException {
            this.f4568m.append(charSequence);
            return this;
        }

        @Override // java.io.Writer
        public void write(int i6) throws IOException {
            this.f4568m.append((char) i6);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i6, int i7) throws IOException {
            this.f4568m.append(charSequence, i6, i7);
            return this;
        }

        @Override // java.io.Writer
        public void write(String str, int i6, int i7) throws IOException {
            Objects.requireNonNull(str);
            this.f4568m.append(str, i6, i7 + i6);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }
    }
}
