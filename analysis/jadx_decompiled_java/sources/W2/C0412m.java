package W2;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: W2.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
class C0412m {

    /* renamed from: d, reason: collision with root package name */
    private static final FilenameFilter f5190d = new FilenameFilter() { // from class: W2.k
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("aqs.");
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private static final Comparator f5191e = new Comparator() { // from class: W2.l
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return Long.compare(((File) obj2).lastModified(), ((File) obj).lastModified());
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final c3.g f5192a;

    /* renamed from: b, reason: collision with root package name */
    private String f5193b = null;

    /* renamed from: c, reason: collision with root package name */
    private String f5194c = null;

    C0412m(c3.g gVar) {
        this.f5192a = gVar;
    }

    private static void d(c3.g gVar, String str, String str2) throws IOException {
        if (str == null || str2 == null) {
            return;
        }
        try {
            gVar.q(str, "aqs." + str2).createNewFile();
        } catch (IOException e6) {
            T2.g.f().l("Failed to persist App Quality Sessions session id.", e6);
        }
    }

    static String e(c3.g gVar, String str) {
        List listR = gVar.r(str, f5190d);
        if (!listR.isEmpty()) {
            return ((File) Collections.min(listR, f5191e)).getName().substring(4);
        }
        T2.g.f().k("Unable to read App Quality Sessions session id.");
        return null;
    }

    public synchronized String c(String str) {
        if (Objects.equals(this.f5193b, str)) {
            return this.f5194c;
        }
        return e(this.f5192a, str);
    }

    public synchronized void f(String str) {
        if (!Objects.equals(this.f5194c, str)) {
            d(this.f5192a, this.f5193b, str);
            this.f5194c = str;
        }
    }

    public synchronized void g(String str) {
        if (!Objects.equals(this.f5193b, str)) {
            d(this.f5192a, str, this.f5194c);
            this.f5193b = str;
        }
    }
}
