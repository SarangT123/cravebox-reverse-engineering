package K5;

import S4.v;
import W5.C;
import W5.E;
import W5.i;
import W5.j;
import W5.s;
import d5.AbstractC1418b;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.n;
import m5.AbstractC1715h;
import m5.C1714g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d implements Closeable, Flushable {

    /* renamed from: A, reason: collision with root package name */
    private long f2870A;

    /* renamed from: B, reason: collision with root package name */
    private final L5.d f2871B;

    /* renamed from: C, reason: collision with root package name */
    private final e f2872C;

    /* renamed from: D, reason: collision with root package name */
    private final Q5.a f2873D;

    /* renamed from: E, reason: collision with root package name */
    private final File f2874E;

    /* renamed from: F, reason: collision with root package name */
    private final int f2875F;

    /* renamed from: G, reason: collision with root package name */
    private final int f2876G;

    /* renamed from: m, reason: collision with root package name */
    private long f2877m;

    /* renamed from: n, reason: collision with root package name */
    private final File f2878n;

    /* renamed from: o, reason: collision with root package name */
    private final File f2879o;

    /* renamed from: p, reason: collision with root package name */
    private final File f2880p;

    /* renamed from: q, reason: collision with root package name */
    private long f2881q;

    /* renamed from: r, reason: collision with root package name */
    private i f2882r;

    /* renamed from: s, reason: collision with root package name */
    private final LinkedHashMap f2883s;

    /* renamed from: t, reason: collision with root package name */
    private int f2884t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f2885u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f2886v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f2887w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f2888x;

    /* renamed from: y, reason: collision with root package name */
    private boolean f2889y;

    /* renamed from: z, reason: collision with root package name */
    private boolean f2890z;

    /* renamed from: S, reason: collision with root package name */
    public static final a f2869S = new a(null);

    /* renamed from: H, reason: collision with root package name */
    public static final String f2858H = "journal";

    /* renamed from: I, reason: collision with root package name */
    public static final String f2859I = "journal.tmp";

    /* renamed from: J, reason: collision with root package name */
    public static final String f2860J = "journal.bkp";

    /* renamed from: K, reason: collision with root package name */
    public static final String f2861K = "libcore.io.DiskLruCache";

    /* renamed from: L, reason: collision with root package name */
    public static final String f2862L = "1";

    /* renamed from: M, reason: collision with root package name */
    public static final long f2863M = -1;

    /* renamed from: N, reason: collision with root package name */
    public static final C1714g f2864N = new C1714g("[a-z0-9_-]{1,120}");

    /* renamed from: O, reason: collision with root package name */
    public static final String f2865O = "CLEAN";

    /* renamed from: P, reason: collision with root package name */
    public static final String f2866P = "DIRTY";

    /* renamed from: Q, reason: collision with root package name */
    public static final String f2867Q = "REMOVE";

    /* renamed from: R, reason: collision with root package name */
    public static final String f2868R = "READ";

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public final class b {

        /* renamed from: a, reason: collision with root package name */
        private final boolean[] f2891a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f2892b;

        /* renamed from: c, reason: collision with root package name */
        private final c f2893c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f2894d;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        static final class a extends n implements Function1 {

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ int f2896o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(int i6) {
                super(1);
                this.f2896o = i6;
            }

            public final void b(IOException it) {
                m.f(it, "it");
                synchronized (b.this.f2894d) {
                    b.this.c();
                    v vVar = v.f4429a;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object d(Object obj) {
                b((IOException) obj);
                return v.f4429a;
            }
        }

        public b(d dVar, c entry) {
            m.f(entry, "entry");
            this.f2894d = dVar;
            this.f2893c = entry;
            this.f2891a = entry.g() ? null : new boolean[dVar.g0()];
        }

        public final void a() {
            synchronized (this.f2894d) {
                try {
                    if (this.f2892b) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (m.b(this.f2893c.b(), this)) {
                        this.f2894d.M(this, false);
                    }
                    this.f2892b = true;
                    v vVar = v.f4429a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void b() {
            synchronized (this.f2894d) {
                try {
                    if (this.f2892b) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (m.b(this.f2893c.b(), this)) {
                        this.f2894d.M(this, true);
                    }
                    this.f2892b = true;
                    v vVar = v.f4429a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final void c() {
            if (m.b(this.f2893c.b(), this)) {
                if (this.f2894d.f2886v) {
                    this.f2894d.M(this, false);
                } else {
                    this.f2893c.q(true);
                }
            }
        }

        public final c d() {
            return this.f2893c;
        }

        public final boolean[] e() {
            return this.f2891a;
        }

        public final C f(int i6) {
            synchronized (this.f2894d) {
                if (this.f2892b) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!m.b(this.f2893c.b(), this)) {
                    return s.b();
                }
                if (!this.f2893c.g()) {
                    boolean[] zArr = this.f2891a;
                    m.c(zArr);
                    zArr[i6] = true;
                }
                try {
                    return new K5.e(this.f2894d.e0().b((File) this.f2893c.c().get(i6)), new a(i6));
                } catch (FileNotFoundException unused) {
                    return s.b();
                }
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public final class c {

        /* renamed from: a, reason: collision with root package name */
        private final long[] f2897a;

        /* renamed from: b, reason: collision with root package name */
        private final List f2898b;

        /* renamed from: c, reason: collision with root package name */
        private final List f2899c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f2900d;

        /* renamed from: e, reason: collision with root package name */
        private boolean f2901e;

        /* renamed from: f, reason: collision with root package name */
        private b f2902f;

        /* renamed from: g, reason: collision with root package name */
        private int f2903g;

        /* renamed from: h, reason: collision with root package name */
        private long f2904h;

        /* renamed from: i, reason: collision with root package name */
        private final String f2905i;

        /* renamed from: j, reason: collision with root package name */
        final /* synthetic */ d f2906j;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class a extends W5.n {

            /* renamed from: m, reason: collision with root package name */
            private boolean f2907m;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ E f2909o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(E e6, E e7) {
                super(e7);
                this.f2909o = e6;
            }

            @Override // W5.n, W5.E, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                super.close();
                if (this.f2907m) {
                    return;
                }
                this.f2907m = true;
                synchronized (c.this.f2906j) {
                    try {
                        c.this.n(r1.f() - 1);
                        if (c.this.f() == 0 && c.this.i()) {
                            c cVar = c.this;
                            cVar.f2906j.z0(cVar);
                        }
                        v vVar = v.f4429a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public c(d dVar, String key) {
            m.f(key, "key");
            this.f2906j = dVar;
            this.f2905i = key;
            this.f2897a = new long[dVar.g0()];
            this.f2898b = new ArrayList();
            this.f2899c = new ArrayList();
            StringBuilder sb = new StringBuilder(key);
            sb.append('.');
            int length = sb.length();
            int iG0 = dVar.g0();
            for (int i6 = 0; i6 < iG0; i6++) {
                sb.append(i6);
                this.f2898b.add(new File(dVar.Z(), sb.toString()));
                sb.append(".tmp");
                this.f2899c.add(new File(dVar.Z(), sb.toString()));
                sb.setLength(length);
            }
        }

        private final Void j(List list) throws IOException {
            throw new IOException("unexpected journal line: " + list);
        }

        private final E k(int i6) {
            E eA = this.f2906j.e0().a((File) this.f2898b.get(i6));
            if (this.f2906j.f2886v) {
                return eA;
            }
            this.f2903g++;
            return new a(eA, eA);
        }

        public final List a() {
            return this.f2898b;
        }

        public final b b() {
            return this.f2902f;
        }

        public final List c() {
            return this.f2899c;
        }

        public final String d() {
            return this.f2905i;
        }

        public final long[] e() {
            return this.f2897a;
        }

        public final int f() {
            return this.f2903g;
        }

        public final boolean g() {
            return this.f2900d;
        }

        public final long h() {
            return this.f2904h;
        }

        public final boolean i() {
            return this.f2901e;
        }

        public final void l(b bVar) {
            this.f2902f = bVar;
        }

        public final void m(List strings) throws IOException {
            m.f(strings, "strings");
            if (strings.size() != this.f2906j.g0()) {
                j(strings);
                throw new KotlinNothingValueException();
            }
            try {
                int size = strings.size();
                for (int i6 = 0; i6 < size; i6++) {
                    this.f2897a[i6] = Long.parseLong((String) strings.get(i6));
                }
            } catch (NumberFormatException unused) {
                j(strings);
                throw new KotlinNothingValueException();
            }
        }

        public final void n(int i6) {
            this.f2903g = i6;
        }

        public final void o(boolean z6) {
            this.f2900d = z6;
        }

        public final void p(long j6) {
            this.f2904h = j6;
        }

        public final void q(boolean z6) {
            this.f2901e = z6;
        }

        public final C0063d r() throws IOException {
            d dVar = this.f2906j;
            if (I5.c.f2532h && !Thread.holdsLock(dVar)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                m.e(threadCurrentThread, "Thread.currentThread()");
                sb.append(threadCurrentThread.getName());
                sb.append(" MUST hold lock on ");
                sb.append(dVar);
                throw new AssertionError(sb.toString());
            }
            if (!this.f2900d) {
                return null;
            }
            if (!this.f2906j.f2886v && (this.f2902f != null || this.f2901e)) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            long[] jArr = (long[]) this.f2897a.clone();
            int i6 = 0;
            try {
                int iG0 = this.f2906j.g0();
                for (int i7 = 0; i7 < iG0; i7++) {
                    arrayList.add(k(i7));
                }
                return new C0063d(this.f2906j, this.f2905i, this.f2904h, arrayList, jArr);
            } catch (FileNotFoundException unused) {
                int size = arrayList.size();
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    I5.c.j((E) obj);
                }
                try {
                    this.f2906j.z0(this);
                } catch (IOException unused2) {
                }
                return null;
            }
        }

        public final void s(i writer) {
            m.f(writer, "writer");
            for (long j6 : this.f2897a) {
                writer.writeByte(32).q0(j6);
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: K5.d$d, reason: collision with other inner class name */
    public final class C0063d implements Closeable {

        /* renamed from: m, reason: collision with root package name */
        private final String f2910m;

        /* renamed from: n, reason: collision with root package name */
        private final long f2911n;

        /* renamed from: o, reason: collision with root package name */
        private final List f2912o;

        /* renamed from: p, reason: collision with root package name */
        private final long[] f2913p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ d f2914q;

        public C0063d(d dVar, String key, long j6, List sources, long[] lengths) {
            m.f(key, "key");
            m.f(sources, "sources");
            m.f(lengths, "lengths");
            this.f2914q = dVar;
            this.f2910m = key;
            this.f2911n = j6;
            this.f2912o = sources;
            this.f2913p = lengths;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            Iterator it = this.f2912o.iterator();
            while (it.hasNext()) {
                I5.c.j((E) it.next());
            }
        }

        public final b f() {
            return this.f2914q.T(this.f2910m, this.f2911n);
        }

        public final E h(int i6) {
            return (E) this.f2912o.get(i6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class e extends L5.a {
        e(String str) {
            super(str, false, 2, null);
        }

        @Override // L5.a
        public long f() {
            synchronized (d.this) {
                if (!d.this.f2887w || d.this.Y()) {
                    return -1L;
                }
                try {
                    d.this.B0();
                } catch (IOException unused) {
                    d.this.f2889y = true;
                }
                try {
                    if (d.this.i0()) {
                        d.this.x0();
                        d.this.f2884t = 0;
                    }
                } catch (IOException unused2) {
                    d.this.f2890z = true;
                    d.this.f2882r = s.c(s.b());
                }
                return -1L;
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class f extends n implements Function1 {
        f() {
            super(1);
        }

        public final void b(IOException it) {
            m.f(it, "it");
            d dVar = d.this;
            if (!I5.c.f2532h || Thread.holdsLock(dVar)) {
                d.this.f2885u = true;
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("Thread ");
            Thread threadCurrentThread = Thread.currentThread();
            m.e(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            sb.append(" MUST hold lock on ");
            sb.append(dVar);
            throw new AssertionError(sb.toString());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object d(Object obj) {
            b((IOException) obj);
            return v.f4429a;
        }
    }

    public d(Q5.a fileSystem, File directory, int i6, int i7, long j6, L5.e taskRunner) {
        m.f(fileSystem, "fileSystem");
        m.f(directory, "directory");
        m.f(taskRunner, "taskRunner");
        this.f2873D = fileSystem;
        this.f2874E = directory;
        this.f2875F = i6;
        this.f2876G = i7;
        this.f2877m = j6;
        this.f2883s = new LinkedHashMap(0, 0.75f, true);
        this.f2871B = taskRunner.i();
        this.f2872C = new e(I5.c.f2533i + " Cache");
        if (!(j6 > 0)) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (!(i7 > 0)) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        this.f2878n = new File(directory, f2858H);
        this.f2879o = new File(directory, f2859I);
        this.f2880p = new File(directory, f2860J);
    }

    private final boolean A0() {
        for (c toEvict : this.f2883s.values()) {
            if (!toEvict.i()) {
                m.e(toEvict, "toEvict");
                z0(toEvict);
                return true;
            }
        }
        return false;
    }

    private final void C0(String str) {
        if (f2864N.a(str)) {
            return;
        }
        throw new IllegalArgumentException(("keys must match regex [a-z0-9_-]{1,120}: \"" + str + '\"').toString());
    }

    private final synchronized void F() {
        if (this.f2888x) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public static /* synthetic */ b V(d dVar, String str, long j6, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            j6 = f2863M;
        }
        return dVar.T(str, j6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean i0() {
        int i6 = this.f2884t;
        return i6 >= 2000 && i6 >= this.f2883s.size();
    }

    private final i j0() {
        return s.c(new K5.e(this.f2873D.g(this.f2878n), new f()));
    }

    private final void n0() {
        this.f2873D.f(this.f2879o);
        Iterator it = this.f2883s.values().iterator();
        while (it.hasNext()) {
            Object next = it.next();
            m.e(next, "i.next()");
            c cVar = (c) next;
            int i6 = 0;
            if (cVar.b() == null) {
                int i7 = this.f2876G;
                while (i6 < i7) {
                    this.f2881q += cVar.e()[i6];
                    i6++;
                }
            } else {
                cVar.l(null);
                int i8 = this.f2876G;
                while (i6 < i8) {
                    this.f2873D.f((File) cVar.a().get(i6));
                    this.f2873D.f((File) cVar.c().get(i6));
                    i6++;
                }
                it.remove();
            }
        }
    }

    private final void p0() throws IOException {
        j jVarD = s.d(this.f2873D.a(this.f2878n));
        try {
            String strU = jVarD.U();
            String strU2 = jVarD.U();
            String strU3 = jVarD.U();
            String strU4 = jVarD.U();
            String strU5 = jVarD.U();
            if (!m.b(f2861K, strU) || !m.b(f2862L, strU2) || !m.b(String.valueOf(this.f2875F), strU3) || !m.b(String.valueOf(this.f2876G), strU4) || strU5.length() > 0) {
                throw new IOException("unexpected journal header: [" + strU + ", " + strU2 + ", " + strU4 + ", " + strU5 + ']');
            }
            int i6 = 0;
            while (true) {
                try {
                    w0(jVarD.U());
                    i6++;
                } catch (EOFException unused) {
                    this.f2884t = i6 - this.f2883s.size();
                    if (jVarD.p()) {
                        this.f2882r = j0();
                    } else {
                        x0();
                    }
                    v vVar = v.f4429a;
                    AbstractC1418b.a(jVarD, null);
                    return;
                }
            }
        } finally {
        }
    }

    private final void w0(String str) throws IOException {
        String strSubstring;
        int iW = AbstractC1715h.W(str, ' ', 0, false, 6, null);
        if (iW == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i6 = iW + 1;
        int iW2 = AbstractC1715h.W(str, ' ', i6, false, 4, null);
        if (iW2 == -1) {
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring = str.substring(i6);
            m.e(strSubstring, "(this as java.lang.String).substring(startIndex)");
            String str2 = f2867Q;
            if (iW == str2.length() && AbstractC1715h.H(str, str2, false, 2, null)) {
                this.f2883s.remove(strSubstring);
                return;
            }
        } else {
            if (str == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            strSubstring = str.substring(i6, iW2);
            m.e(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        c cVar = (c) this.f2883s.get(strSubstring);
        if (cVar == null) {
            cVar = new c(this, strSubstring);
            this.f2883s.put(strSubstring, cVar);
        }
        if (iW2 != -1) {
            String str3 = f2865O;
            if (iW == str3.length() && AbstractC1715h.H(str, str3, false, 2, null)) {
                int i7 = iW2 + 1;
                if (str == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                String strSubstring2 = str.substring(i7);
                m.e(strSubstring2, "(this as java.lang.String).substring(startIndex)");
                List listY0 = AbstractC1715h.y0(strSubstring2, new char[]{' '}, false, 0, 6, null);
                cVar.o(true);
                cVar.l(null);
                cVar.m(listY0);
                return;
            }
        }
        if (iW2 == -1) {
            String str4 = f2866P;
            if (iW == str4.length() && AbstractC1715h.H(str, str4, false, 2, null)) {
                cVar.l(new b(this, cVar));
                return;
            }
        }
        if (iW2 == -1) {
            String str5 = f2868R;
            if (iW == str5.length() && AbstractC1715h.H(str, str5, false, 2, null)) {
                return;
            }
        }
        throw new IOException("unexpected journal line: " + str);
    }

    public final void B0() {
        while (this.f2881q > this.f2877m) {
            if (!A0()) {
                return;
            }
        }
        this.f2889y = false;
    }

    public final synchronized void M(b editor, boolean z6) {
        m.f(editor, "editor");
        c cVarD = editor.d();
        if (!m.b(cVarD.b(), editor)) {
            throw new IllegalStateException("Check failed.");
        }
        if (z6 && !cVarD.g()) {
            int i6 = this.f2876G;
            for (int i7 = 0; i7 < i6; i7++) {
                boolean[] zArrE = editor.e();
                m.c(zArrE);
                if (!zArrE[i7]) {
                    editor.a();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i7);
                }
                if (!this.f2873D.d((File) cVarD.c().get(i7))) {
                    editor.a();
                    return;
                }
            }
        }
        int i8 = this.f2876G;
        for (int i9 = 0; i9 < i8; i9++) {
            File file = (File) cVarD.c().get(i9);
            if (!z6 || cVarD.i()) {
                this.f2873D.f(file);
            } else if (this.f2873D.d(file)) {
                File file2 = (File) cVarD.a().get(i9);
                this.f2873D.e(file, file2);
                long j6 = cVarD.e()[i9];
                long jH = this.f2873D.h(file2);
                cVarD.e()[i9] = jH;
                this.f2881q = (this.f2881q - j6) + jH;
            }
        }
        cVarD.l(null);
        if (cVarD.i()) {
            z0(cVarD);
            return;
        }
        this.f2884t++;
        i iVar = this.f2882r;
        m.c(iVar);
        if (cVarD.g() || z6) {
            cVarD.o(true);
            iVar.H(f2865O).writeByte(32);
            iVar.H(cVarD.d());
            cVarD.s(iVar);
            iVar.writeByte(10);
            if (z6) {
                long j7 = this.f2870A;
                this.f2870A = 1 + j7;
                cVarD.p(j7);
            }
        } else {
            this.f2883s.remove(cVarD.d());
            iVar.H(f2867Q).writeByte(32);
            iVar.H(cVarD.d());
            iVar.writeByte(10);
        }
        iVar.flush();
        if (this.f2881q > this.f2877m || i0()) {
            L5.d.j(this.f2871B, this.f2872C, 0L, 2, null);
        }
    }

    public final void R() {
        close();
        this.f2873D.c(this.f2874E);
    }

    public final synchronized b T(String key, long j6) {
        m.f(key, "key");
        h0();
        F();
        C0(key);
        c cVar = (c) this.f2883s.get(key);
        if (j6 != f2863M && (cVar == null || cVar.h() != j6)) {
            return null;
        }
        if ((cVar != null ? cVar.b() : null) != null) {
            return null;
        }
        if (cVar != null && cVar.f() != 0) {
            return null;
        }
        if (!this.f2889y && !this.f2890z) {
            i iVar = this.f2882r;
            m.c(iVar);
            iVar.H(f2866P).writeByte(32).H(key).writeByte(10);
            iVar.flush();
            if (this.f2885u) {
                return null;
            }
            if (cVar == null) {
                cVar = new c(this, key);
                this.f2883s.put(key, cVar);
            }
            b bVar = new b(this, cVar);
            cVar.l(bVar);
            return bVar;
        }
        L5.d.j(this.f2871B, this.f2872C, 0L, 2, null);
        return null;
    }

    public final synchronized C0063d W(String key) {
        m.f(key, "key");
        h0();
        F();
        C0(key);
        c cVar = (c) this.f2883s.get(key);
        if (cVar == null) {
            return null;
        }
        m.e(cVar, "lruEntries[key] ?: return null");
        C0063d c0063dR = cVar.r();
        if (c0063dR == null) {
            return null;
        }
        this.f2884t++;
        i iVar = this.f2882r;
        m.c(iVar);
        iVar.H(f2868R).writeByte(32).H(key).writeByte(10);
        if (i0()) {
            L5.d.j(this.f2871B, this.f2872C, 0L, 2, null);
        }
        return c0063dR;
    }

    public final boolean Y() {
        return this.f2888x;
    }

    public final File Z() {
        return this.f2874E;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        b bVarB;
        try {
            if (this.f2887w && !this.f2888x) {
                Collection collectionValues = this.f2883s.values();
                m.e(collectionValues, "lruEntries.values");
                Object[] array = collectionValues.toArray(new c[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
                for (c cVar : (c[]) array) {
                    if (cVar.b() != null && (bVarB = cVar.b()) != null) {
                        bVarB.c();
                    }
                }
                B0();
                i iVar = this.f2882r;
                m.c(iVar);
                iVar.close();
                this.f2882r = null;
                this.f2888x = true;
                return;
            }
            this.f2888x = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final Q5.a e0() {
        return this.f2873D;
    }

    @Override // java.io.Flushable
    public synchronized void flush() {
        if (this.f2887w) {
            F();
            B0();
            i iVar = this.f2882r;
            m.c(iVar);
            iVar.flush();
        }
    }

    public final int g0() {
        return this.f2876G;
    }

    public final synchronized void h0() {
        try {
            if (I5.c.f2532h && !Thread.holdsLock(this)) {
                StringBuilder sb = new StringBuilder();
                sb.append("Thread ");
                Thread threadCurrentThread = Thread.currentThread();
                m.e(threadCurrentThread, "Thread.currentThread()");
                sb.append(threadCurrentThread.getName());
                sb.append(" MUST hold lock on ");
                sb.append(this);
                throw new AssertionError(sb.toString());
            }
            if (this.f2887w) {
                return;
            }
            if (this.f2873D.d(this.f2880p)) {
                if (this.f2873D.d(this.f2878n)) {
                    this.f2873D.f(this.f2880p);
                } else {
                    this.f2873D.e(this.f2880p, this.f2878n);
                }
            }
            this.f2886v = I5.c.C(this.f2873D, this.f2880p);
            if (this.f2873D.d(this.f2878n)) {
                try {
                    p0();
                    n0();
                    this.f2887w = true;
                    return;
                } catch (IOException e6) {
                    R5.j.f4344c.g().k("DiskLruCache " + this.f2874E + " is corrupt: " + e6.getMessage() + ", removing", 5, e6);
                    try {
                        R();
                        this.f2888x = false;
                    } catch (Throwable th) {
                        this.f2888x = false;
                        throw th;
                    }
                }
            }
            x0();
            this.f2887w = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void x0() {
        try {
            i iVar = this.f2882r;
            if (iVar != null) {
                iVar.close();
            }
            i iVarC = s.c(this.f2873D.b(this.f2879o));
            try {
                iVarC.H(f2861K).writeByte(10);
                iVarC.H(f2862L).writeByte(10);
                iVarC.q0(this.f2875F).writeByte(10);
                iVarC.q0(this.f2876G).writeByte(10);
                iVarC.writeByte(10);
                for (c cVar : this.f2883s.values()) {
                    if (cVar.b() != null) {
                        iVarC.H(f2866P).writeByte(32);
                        iVarC.H(cVar.d());
                        iVarC.writeByte(10);
                    } else {
                        iVarC.H(f2865O).writeByte(32);
                        iVarC.H(cVar.d());
                        cVar.s(iVarC);
                        iVarC.writeByte(10);
                    }
                }
                v vVar = v.f4429a;
                AbstractC1418b.a(iVarC, null);
                if (this.f2873D.d(this.f2878n)) {
                    this.f2873D.e(this.f2878n, this.f2880p);
                }
                this.f2873D.e(this.f2879o, this.f2878n);
                this.f2873D.f(this.f2880p);
                this.f2882r = j0();
                this.f2885u = false;
                this.f2890z = false;
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean y0(String key) {
        m.f(key, "key");
        h0();
        F();
        C0(key);
        c cVar = (c) this.f2883s.get(key);
        if (cVar == null) {
            return false;
        }
        m.e(cVar, "lruEntries[key] ?: return false");
        boolean zZ0 = z0(cVar);
        if (zZ0 && this.f2881q <= this.f2877m) {
            this.f2889y = false;
        }
        return zZ0;
    }

    public final boolean z0(c entry) {
        i iVar;
        m.f(entry, "entry");
        if (!this.f2886v) {
            if (entry.f() > 0 && (iVar = this.f2882r) != null) {
                iVar.H(f2866P);
                iVar.writeByte(32);
                iVar.H(entry.d());
                iVar.writeByte(10);
                iVar.flush();
            }
            if (entry.f() > 0 || entry.b() != null) {
                entry.q(true);
                return true;
            }
        }
        b bVarB = entry.b();
        if (bVarB != null) {
            bVarB.c();
        }
        int i6 = this.f2876G;
        for (int i7 = 0; i7 < i6; i7++) {
            this.f2873D.f((File) entry.a().get(i7));
            this.f2881q -= entry.e()[i7];
            entry.e()[i7] = 0;
        }
        this.f2884t++;
        i iVar2 = this.f2882r;
        if (iVar2 != null) {
            iVar2.H(f2867Q);
            iVar2.writeByte(32);
            iVar2.H(entry.d());
            iVar2.writeByte(10);
        }
        this.f2883s.remove(entry.d());
        if (i0()) {
            L5.d.j(this.f2871B, this.f2872C, 0L, 2, null);
        }
        return true;
    }
}
