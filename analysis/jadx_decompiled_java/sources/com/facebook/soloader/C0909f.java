package com.facebook.soloader;

import android.os.StrictMode;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.soloader.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0909f extends D {

    /* renamed from: a, reason: collision with root package name */
    protected final File f11064a;

    /* renamed from: b, reason: collision with root package name */
    protected int f11065b;

    /* renamed from: c, reason: collision with root package name */
    protected final List f11066c;

    public C0909f(File file, int i6) {
        this(file, i6, new String[0]);
    }

    @Override // com.facebook.soloader.D
    public String c() {
        return "DirectorySoSource";
    }

    @Override // com.facebook.soloader.D
    public int d(String str, int i6, StrictMode.ThreadPolicy threadPolicy) {
        return g(str, i6, this.f11064a, threadPolicy);
    }

    public File f(String str) {
        File file = new File(this.f11064a, str);
        if (file.exists()) {
            return file;
        }
        return null;
    }

    protected int g(String str, int i6, File file, StrictMode.ThreadPolicy threadPolicy) throws IOException {
        if (SoLoader.f11039b == null) {
            throw new IllegalStateException("SoLoader.init() not yet called");
        }
        if (this.f11066c.contains(str)) {
            p.a("SoLoader", str + " is on the denyList, skip loading from " + file.getCanonicalPath());
            return 0;
        }
        File fileF = f(str);
        if (fileF == null) {
            p.f("SoLoader", str + " file not found on " + file.getCanonicalPath());
            return 0;
        }
        String canonicalPath = fileF.getCanonicalPath();
        p.a("SoLoader", str + " file found at " + canonicalPath);
        if ((i6 & 1) != 0 && (this.f11065b & 2) != 0) {
            p.a("SoLoader", str + " loaded implicitly");
            return 2;
        }
        if ((this.f11065b & 1) != 0) {
            i iVar = new i(fileF);
            try {
                t.h(str, iVar, i6, threadPolicy);
                iVar.close();
            } catch (Throwable th) {
                try {
                    iVar.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            p.a("SoLoader", "Not resolving dependencies for " + str);
        }
        try {
            SoLoader.f11039b.a(canonicalPath, i6);
            return 1;
        } catch (UnsatisfiedLinkError e6) {
            throw C.b(str, e6);
        }
    }

    public void h() {
        this.f11065b |= 1;
    }

    @Override // com.facebook.soloader.D
    public String toString() {
        String name;
        try {
            name = String.valueOf(this.f11064a.getCanonicalPath());
        } catch (IOException unused) {
            name = this.f11064a.getName();
        }
        return c() + "[root = " + name + " flags = " + this.f11065b + ']';
    }

    public C0909f(File file, int i6, String[] strArr) {
        this.f11064a = file;
        this.f11065b = i6;
        this.f11066c = Arrays.asList(strArr);
    }
}
