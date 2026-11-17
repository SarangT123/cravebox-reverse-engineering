package l0;

import android.os.Environment;
import com.facebook.common.file.FileUtils;
import j0.C1594b;
import j0.InterfaceC1593a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import k0.InterfaceC1619a;
import l0.f;
import p0.AbstractC1796a;
import p0.InterfaceC1797b;
import q0.AbstractC1825k;
import q0.C1817c;
import x0.C2039d;
import x0.InterfaceC2036a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: l0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1652a implements l0.f {

    /* renamed from: f, reason: collision with root package name */
    private static final Class f16186f = C1652a.class;

    /* renamed from: g, reason: collision with root package name */
    static final long f16187g = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a, reason: collision with root package name */
    private final File f16188a;

    /* renamed from: b, reason: collision with root package name */
    private final boolean f16189b;

    /* renamed from: c, reason: collision with root package name */
    private final File f16190c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC1619a f16191d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC2036a f16192e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: l0.a$a, reason: collision with other inner class name */
    private class C0243a implements InterfaceC1797b {

        /* renamed from: a, reason: collision with root package name */
        private final List f16193a;

        @Override // p0.InterfaceC1797b
        public void a(File file) {
            c cVarU = C1652a.this.u(file);
            if (cVarU == null || cVarU.f16199a != ".cnt") {
                return;
            }
            this.f16193a.add(new b(cVarU.f16200b, file));
        }

        public List d() {
            return Collections.unmodifiableList(this.f16193a);
        }

        private C0243a() {
            this.f16193a = new ArrayList();
        }

        @Override // p0.InterfaceC1797b
        public void b(File file) {
        }

        @Override // p0.InterfaceC1797b
        public void c(File file) {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: l0.a$b */
    static class b implements f.a {

        /* renamed from: a, reason: collision with root package name */
        private final String f16195a;

        /* renamed from: b, reason: collision with root package name */
        private final C1594b f16196b;

        /* renamed from: c, reason: collision with root package name */
        private long f16197c;

        /* renamed from: d, reason: collision with root package name */
        private long f16198d;

        @Override // l0.f.a
        public long a() {
            if (this.f16198d < 0) {
                this.f16198d = this.f16196b.d().lastModified();
            }
            return this.f16198d;
        }

        public C1594b b() {
            return this.f16196b;
        }

        @Override // l0.f.a
        public long f() {
            if (this.f16197c < 0) {
                this.f16197c = this.f16196b.size();
            }
            return this.f16197c;
        }

        @Override // l0.f.a
        public String getId() {
            return this.f16195a;
        }

        private b(String str, File file) {
            AbstractC1825k.g(file);
            this.f16195a = (String) AbstractC1825k.g(str);
            this.f16196b = C1594b.b(file);
            this.f16197c = -1L;
            this.f16198d = -1L;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: l0.a$c */
    private static class c {

        /* renamed from: a, reason: collision with root package name */
        public final String f16199a;

        /* renamed from: b, reason: collision with root package name */
        public final String f16200b;

        public static c b(File file) {
            String strS;
            String name = file.getName();
            int iLastIndexOf = name.lastIndexOf(46);
            if (iLastIndexOf <= 0 || (strS = C1652a.s(name.substring(iLastIndexOf))) == null) {
                return null;
            }
            String strSubstring = name.substring(0, iLastIndexOf);
            if (strS.equals(".tmp")) {
                int iLastIndexOf2 = strSubstring.lastIndexOf(46);
                if (iLastIndexOf2 <= 0) {
                    return null;
                }
                strSubstring = strSubstring.substring(0, iLastIndexOf2);
            }
            return new c(strS, strSubstring);
        }

        public File a(File file) {
            return File.createTempFile(this.f16200b + ".", ".tmp", file);
        }

        public String c(String str) {
            return str + File.separator + this.f16200b + this.f16199a;
        }

        public String toString() {
            return this.f16199a + "(" + this.f16200b + ")";
        }

        private c(String str, String str2) {
            this.f16199a = str;
            this.f16200b = str2;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: l0.a$d */
    private static class d extends IOException {
        public d(long j6, long j7) {
            super("File was not written completely. Expected: " + j6 + ", found: " + j7);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: l0.a$e */
    class e implements f.b {

        /* renamed from: a, reason: collision with root package name */
        private final String f16201a;

        /* renamed from: b, reason: collision with root package name */
        final File f16202b;

        public e(String str, File file) {
            this.f16201a = str;
            this.f16202b = file;
        }

        @Override // l0.f.b
        public boolean a() {
            return !this.f16202b.exists() || this.f16202b.delete();
        }

        @Override // l0.f.b
        public InterfaceC1593a b(Object obj) {
            return d(obj, C1652a.this.f16192e.now());
        }

        @Override // l0.f.b
        public void c(k0.j jVar, Object obj) throws IOException {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(this.f16202b);
                try {
                    C1817c c1817c = new C1817c(fileOutputStream);
                    jVar.a(c1817c);
                    c1817c.flush();
                    long jF = c1817c.f();
                    fileOutputStream.close();
                    if (this.f16202b.length() != jF) {
                        throw new d(jF, this.f16202b.length());
                    }
                } catch (Throwable th) {
                    fileOutputStream.close();
                    throw th;
                }
            } catch (FileNotFoundException e6) {
                C1652a.this.f16191d.a(InterfaceC1619a.EnumC0239a.WRITE_UPDATE_FILE_NOT_FOUND, C1652a.f16186f, "updateResource", e6);
                throw e6;
            }
        }

        public InterfaceC1593a d(Object obj, long j6) throws FileUtils.RenameException {
            File fileQ = C1652a.this.q(this.f16201a);
            try {
                FileUtils.b(this.f16202b, fileQ);
                if (fileQ.exists()) {
                    fileQ.setLastModified(j6);
                }
                return C1594b.b(fileQ);
            } catch (FileUtils.RenameException e6) {
                Throwable cause = e6.getCause();
                C1652a.this.f16191d.a(cause != null ? !(cause instanceof FileUtils.ParentDirNotFoundException) ? cause instanceof FileNotFoundException ? InterfaceC1619a.EnumC0239a.WRITE_RENAME_FILE_TEMPFILE_NOT_FOUND : InterfaceC1619a.EnumC0239a.WRITE_RENAME_FILE_OTHER : InterfaceC1619a.EnumC0239a.WRITE_RENAME_FILE_TEMPFILE_PARENT_NOT_FOUND : InterfaceC1619a.EnumC0239a.WRITE_RENAME_FILE_OTHER, C1652a.f16186f, "commit", e6);
                throw e6;
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: l0.a$f */
    private class f implements InterfaceC1797b {

        /* renamed from: a, reason: collision with root package name */
        private boolean f16204a;

        private boolean d(File file) {
            c cVarU = C1652a.this.u(file);
            if (cVarU == null) {
                return false;
            }
            String str = cVarU.f16199a;
            if (str == ".tmp") {
                return e(file);
            }
            AbstractC1825k.i(str == ".cnt");
            return true;
        }

        private boolean e(File file) {
            return file.lastModified() > C1652a.this.f16192e.now() - C1652a.f16187g;
        }

        @Override // p0.InterfaceC1797b
        public void a(File file) {
            if (this.f16204a && d(file)) {
                return;
            }
            file.delete();
        }

        @Override // p0.InterfaceC1797b
        public void b(File file) {
            if (this.f16204a || !file.equals(C1652a.this.f16190c)) {
                return;
            }
            this.f16204a = true;
        }

        @Override // p0.InterfaceC1797b
        public void c(File file) {
            if (!C1652a.this.f16188a.equals(file) && !this.f16204a) {
                file.delete();
            }
            if (this.f16204a && file.equals(C1652a.this.f16190c)) {
                this.f16204a = false;
            }
        }

        private f() {
        }
    }

    public C1652a(File file, int i6, InterfaceC1619a interfaceC1619a) {
        AbstractC1825k.g(file);
        this.f16188a = file;
        this.f16189b = y(file, interfaceC1619a);
        this.f16190c = new File(file, x(i6));
        this.f16191d = interfaceC1619a;
        B();
        this.f16192e = C2039d.a();
    }

    private boolean A(String str, boolean z6) {
        File fileQ = q(str);
        boolean zExists = fileQ.exists();
        if (z6 && zExists) {
            fileQ.setLastModified(this.f16192e.now());
        }
        return zExists;
    }

    private void B() {
        if (this.f16188a.exists()) {
            if (this.f16190c.exists()) {
                return;
            } else {
                AbstractC1796a.b(this.f16188a);
            }
        }
        try {
            FileUtils.a(this.f16190c);
        } catch (FileUtils.CreateDirectoryException unused) {
            this.f16191d.a(InterfaceC1619a.EnumC0239a.WRITE_CREATE_DIR, f16186f, "version directory could not be created: " + this.f16190c, null);
        }
    }

    private long p(File file) {
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.delete()) {
            return length;
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String s(String str) {
        if (".cnt".equals(str)) {
            return ".cnt";
        }
        if (".tmp".equals(str)) {
            return ".tmp";
        }
        return null;
    }

    private String t(String str) {
        c cVar = new c(".cnt", str);
        return cVar.c(w(cVar.f16200b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public c u(File file) {
        c cVarB = c.b(file);
        if (cVarB != null && v(cVarB.f16200b).equals(file.getParentFile())) {
            return cVarB;
        }
        return null;
    }

    private File v(String str) {
        return new File(w(str));
    }

    private String w(String str) {
        return this.f16190c + File.separator + String.valueOf(Math.abs(str.hashCode() % 100));
    }

    static String x(int i6) {
        return String.format(null, "%s.ols%d.%d", "v2", 100, Integer.valueOf(i6));
    }

    private static boolean y(File file, InterfaceC1619a interfaceC1619a) throws IOException {
        String canonicalPath;
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory == null) {
                return false;
            }
            String string = externalStorageDirectory.toString();
            try {
                canonicalPath = file.getCanonicalPath();
            } catch (IOException e6) {
                e = e6;
                canonicalPath = null;
            }
            try {
                return canonicalPath.contains(string);
            } catch (IOException e7) {
                e = e7;
                interfaceC1619a.a(InterfaceC1619a.EnumC0239a.OTHER, f16186f, "failed to read folder to check if external: " + canonicalPath, e);
                return false;
            }
        } catch (Exception e8) {
            interfaceC1619a.a(InterfaceC1619a.EnumC0239a.OTHER, f16186f, "failed to get the external storage directory!", e8);
            return false;
        }
    }

    private void z(File file, String str) throws FileUtils.CreateDirectoryException {
        try {
            FileUtils.a(file);
        } catch (FileUtils.CreateDirectoryException e6) {
            this.f16191d.a(InterfaceC1619a.EnumC0239a.WRITE_CREATE_DIR, f16186f, str, e6);
            throw e6;
        }
    }

    @Override // l0.f
    public void a() {
        AbstractC1796a.a(this.f16188a);
    }

    @Override // l0.f
    public long b(f.a aVar) {
        return p(((b) aVar).b().d());
    }

    @Override // l0.f
    public void c() {
        AbstractC1796a.c(this.f16188a, new f());
    }

    @Override // l0.f
    public f.b d(String str, Object obj) throws IOException {
        c cVar = new c(".tmp", str);
        File fileV = v(cVar.f16200b);
        if (!fileV.exists()) {
            z(fileV, "insert");
        }
        try {
            return new e(str, cVar.a(fileV));
        } catch (IOException e6) {
            this.f16191d.a(InterfaceC1619a.EnumC0239a.WRITE_CREATE_TEMPFILE, f16186f, "insert", e6);
            throw e6;
        }
    }

    @Override // l0.f
    public boolean e(String str, Object obj) {
        return A(str, true);
    }

    @Override // l0.f
    public boolean f(String str, Object obj) {
        return A(str, false);
    }

    @Override // l0.f
    public InterfaceC1593a g(String str, Object obj) {
        File fileQ = q(str);
        if (!fileQ.exists()) {
            return null;
        }
        fileQ.setLastModified(this.f16192e.now());
        return C1594b.c(fileQ);
    }

    @Override // l0.f
    public boolean isExternal() {
        return this.f16189b;
    }

    File q(String str) {
        return new File(t(str));
    }

    @Override // l0.f
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public List h() {
        C0243a c0243a = new C0243a();
        AbstractC1796a.c(this.f16190c, c0243a);
        return c0243a.d();
    }

    @Override // l0.f
    public long remove(String str) {
        return p(q(str));
    }
}
