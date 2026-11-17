package c3;

import T2.j;
import W2.AbstractC0409j;
import android.content.Context;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    final String f9738a;

    /* renamed from: b, reason: collision with root package name */
    private final File f9739b;

    /* renamed from: c, reason: collision with root package name */
    private final File f9740c;

    /* renamed from: d, reason: collision with root package name */
    private final File f9741d;

    /* renamed from: e, reason: collision with root package name */
    private final File f9742e;

    /* renamed from: f, reason: collision with root package name */
    private final File f9743f;

    /* renamed from: g, reason: collision with root package name */
    private final File f9744g;

    public g(Context context) {
        String str;
        String strD = j.f4498a.e(context).d();
        this.f9738a = strD;
        File filesDir = context.getFilesDir();
        this.f9739b = filesDir;
        if (x()) {
            str = ".crashlytics.v3" + File.separator + w(strD);
        } else {
            str = ".com.google.firebase.crashlytics.files.v1";
        }
        File fileS = s(new File(filesDir, str));
        this.f9740c = fileS;
        this.f9741d = s(new File(fileS, "open-sessions"));
        this.f9742e = s(new File(fileS, "reports"));
        this.f9743f = s(new File(fileS, "priority-reports"));
        this.f9744g = s(new File(fileS, "native-reports"));
    }

    private void b(String str) {
        File file = new File(this.f9739b, str);
        if (file.exists() && u(file)) {
            T2.g.f().b("Deleted previous Crashlytics file system: " + file.getPath());
        }
    }

    private void c(final String str) {
        String[] list;
        if (!this.f9739b.exists() || (list = this.f9739b.list(new FilenameFilter() { // from class: c3.f
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return str2.startsWith(str);
            }
        })) == null) {
            return;
        }
        for (String str2 : list) {
            b(str2);
        }
    }

    private File p(String str) {
        return t(new File(this.f9741d, str));
    }

    private static synchronized File s(File file) {
        try {
            if (file.exists()) {
                if (file.isDirectory()) {
                    return file;
                }
                T2.g.f().b("Unexpected non-directory file: " + file + "; deleting file and creating new directory.");
                file.delete();
            }
            if (!file.mkdirs()) {
                T2.g.f().d("Could not create Crashlytics-specific directory: " + file);
            }
            return file;
        } catch (Throwable th) {
            throw th;
        }
    }

    private static File t(File file) {
        file.mkdirs();
        return file;
    }

    static boolean u(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                u(file2);
            }
        }
        return file.delete();
    }

    private static List v(Object[] objArr) {
        return objArr == null ? Collections.EMPTY_LIST : Arrays.asList(objArr);
    }

    static String w(String str) {
        return str.length() > 40 ? AbstractC0409j.A(str) : str.replaceAll("[^a-zA-Z0-9.]", "_");
    }

    private boolean x() {
        return !this.f9738a.isEmpty();
    }

    public void d() {
        b(".com.google.firebase.crashlytics");
        b(".com.google.firebase.crashlytics-ndk");
        if (x()) {
            b(".com.google.firebase.crashlytics.files.v1");
            c(".com.google.firebase.crashlytics.files.v2" + File.pathSeparator);
        }
    }

    public boolean e(String str) {
        return u(new File(this.f9741d, str));
    }

    public List f() {
        return v(this.f9741d.list());
    }

    public File g(String str) {
        return new File(this.f9740c, str);
    }

    public List h(FilenameFilter filenameFilter) {
        return v(this.f9740c.listFiles(filenameFilter));
    }

    public File i(String str) {
        return new File(this.f9744g, str);
    }

    public List j() {
        return v(this.f9744g.listFiles());
    }

    public File k(String str) {
        return t(new File(p(str), "native"));
    }

    public File l(String str) {
        return new File(this.f9743f, str);
    }

    public List m() {
        return v(this.f9743f.listFiles());
    }

    public File n(String str) {
        return new File(this.f9742e, str);
    }

    public List o() {
        return v(this.f9742e.listFiles());
    }

    public File q(String str, String str2) {
        return new File(p(str), str2);
    }

    public List r(String str, FilenameFilter filenameFilter) {
        return v(p(str).listFiles(filenameFilter));
    }
}
