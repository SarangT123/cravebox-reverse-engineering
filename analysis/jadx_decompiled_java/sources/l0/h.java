package l0;

import com.facebook.common.file.FileUtils;
import j0.InterfaceC1593a;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import k0.InterfaceC1619a;
import l0.f;
import p0.AbstractC1796a;
import q0.AbstractC1825k;
import q0.InterfaceC1828n;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class h implements f {

    /* renamed from: f, reason: collision with root package name */
    private static final Class f16259f = h.class;

    /* renamed from: a, reason: collision with root package name */
    private final int f16260a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1828n f16261b;

    /* renamed from: c, reason: collision with root package name */
    private final String f16262c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC1619a f16263d;

    /* renamed from: e, reason: collision with root package name */
    volatile a f16264e = new a(null, null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        public final f f16265a;

        /* renamed from: b, reason: collision with root package name */
        public final File f16266b;

        a(File file, f fVar) {
            this.f16265a = fVar;
            this.f16266b = file;
        }
    }

    public h(int i6, InterfaceC1828n interfaceC1828n, String str, InterfaceC1619a interfaceC1619a) {
        this.f16260a = i6;
        this.f16263d = interfaceC1619a;
        this.f16261b = interfaceC1828n;
        this.f16262c = str;
    }

    private void j() throws FileUtils.CreateDirectoryException {
        File file = new File((File) this.f16261b.get(), this.f16262c);
        i(file);
        this.f16264e = new a(file, new C1652a(file, this.f16260a, this.f16263d));
    }

    private boolean m() {
        File file;
        a aVar = this.f16264e;
        return aVar.f16265a == null || (file = aVar.f16266b) == null || !file.exists();
    }

    @Override // l0.f
    public void a() {
        l().a();
    }

    @Override // l0.f
    public long b(f.a aVar) {
        return l().b(aVar);
    }

    @Override // l0.f
    public void c() {
        try {
            l().c();
        } catch (IOException e6) {
            AbstractC1855a.j(f16259f, "purgeUnexpectedResources", e6);
        }
    }

    @Override // l0.f
    public f.b d(String str, Object obj) {
        return l().d(str, obj);
    }

    @Override // l0.f
    public boolean e(String str, Object obj) {
        return l().e(str, obj);
    }

    @Override // l0.f
    public boolean f(String str, Object obj) {
        return l().f(str, obj);
    }

    @Override // l0.f
    public InterfaceC1593a g(String str, Object obj) {
        return l().g(str, obj);
    }

    @Override // l0.f
    public Collection h() {
        return l().h();
    }

    void i(File file) throws FileUtils.CreateDirectoryException {
        try {
            FileUtils.a(file);
            AbstractC1855a.a(f16259f, "Created cache directory %s", file.getAbsolutePath());
        } catch (FileUtils.CreateDirectoryException e6) {
            this.f16263d.a(InterfaceC1619a.EnumC0239a.WRITE_CREATE_DIR, f16259f, "createRootDirectoryIfNecessary", e6);
            throw e6;
        }
    }

    @Override // l0.f
    public boolean isExternal() {
        try {
            return l().isExternal();
        } catch (IOException unused) {
            return false;
        }
    }

    void k() {
        if (this.f16264e.f16265a == null || this.f16264e.f16266b == null) {
            return;
        }
        AbstractC1796a.b(this.f16264e.f16266b);
    }

    synchronized f l() {
        try {
            if (m()) {
                k();
                j();
            }
        } catch (Throwable th) {
            throw th;
        }
        return (f) AbstractC1825k.g(this.f16264e.f16265a);
    }

    @Override // l0.f
    public long remove(String str) {
        return l().remove(str);
    }
}
