package Q5;

import W5.C;
import W5.E;
import W5.s;
import W5.t;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface a {

    /* renamed from: b, reason: collision with root package name */
    public static final C0082a f4159b = new C0082a(null);

    /* renamed from: a, reason: collision with root package name */
    public static final a f4158a = new C0082a.C0083a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: Q5.a$a, reason: collision with other inner class name */
    public static final class C0082a {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: Q5.a$a$a, reason: collision with other inner class name */
        private static final class C0083a implements a {
            @Override // Q5.a
            public E a(File file) {
                m.f(file, "file");
                return s.j(file);
            }

            @Override // Q5.a
            public C b(File file) {
                m.f(file, "file");
                try {
                    return t.g(file, false, 1, null);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return t.g(file, false, 1, null);
                }
            }

            @Override // Q5.a
            public void c(File directory) throws IOException {
                m.f(directory, "directory");
                File[] fileArrListFiles = directory.listFiles();
                if (fileArrListFiles == null) {
                    throw new IOException("not a readable directory: " + directory);
                }
                for (File file : fileArrListFiles) {
                    m.e(file, "file");
                    if (file.isDirectory()) {
                        c(file);
                    }
                    if (!file.delete()) {
                        throw new IOException("failed to delete " + file);
                    }
                }
            }

            @Override // Q5.a
            public boolean d(File file) {
                m.f(file, "file");
                return file.exists();
            }

            @Override // Q5.a
            public void e(File from, File to) throws IOException {
                m.f(from, "from");
                m.f(to, "to");
                f(to);
                if (from.renameTo(to)) {
                    return;
                }
                throw new IOException("failed to rename " + from + " to " + to);
            }

            @Override // Q5.a
            public void f(File file) throws IOException {
                m.f(file, "file");
                if (file.delete() || !file.exists()) {
                    return;
                }
                throw new IOException("failed to delete " + file);
            }

            @Override // Q5.a
            public C g(File file) {
                m.f(file, "file");
                try {
                    return s.a(file);
                } catch (FileNotFoundException unused) {
                    file.getParentFile().mkdirs();
                    return s.a(file);
                }
            }

            @Override // Q5.a
            public long h(File file) {
                m.f(file, "file");
                return file.length();
            }

            public String toString() {
                return "FileSystem.SYSTEM";
            }
        }

        private C0082a() {
        }

        public /* synthetic */ C0082a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    E a(File file);

    C b(File file);

    void c(File file);

    boolean d(File file);

    void e(File file, File file2);

    void f(File file);

    C g(File file);

    long h(File file);
}
