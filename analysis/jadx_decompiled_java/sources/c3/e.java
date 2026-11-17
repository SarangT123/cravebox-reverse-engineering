package c3;

import W2.C0413n;
import W2.E;
import Y2.p;
import Z2.F;
import a3.C0508j;
import com.facebook.react.uimanager.events.PointerEventHelper;
import e3.InterfaceC1448j;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class e {

    /* renamed from: e, reason: collision with root package name */
    private static final Charset f9728e = Charset.forName("UTF-8");

    /* renamed from: f, reason: collision with root package name */
    private static final int f9729f = 15;

    /* renamed from: g, reason: collision with root package name */
    private static final C0508j f9730g = new C0508j();

    /* renamed from: h, reason: collision with root package name */
    private static final Comparator f9731h = new Comparator() { // from class: c3.a
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ((File) obj2).getName().compareTo(((File) obj).getName());
        }
    };

    /* renamed from: i, reason: collision with root package name */
    private static final FilenameFilter f9732i = new FilenameFilter() { // from class: c3.b
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith("event");
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private final AtomicInteger f9733a = new AtomicInteger(0);

    /* renamed from: b, reason: collision with root package name */
    private final g f9734b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1448j f9735c;

    /* renamed from: d, reason: collision with root package name */
    private final C0413n f9736d;

    public e(g gVar, InterfaceC1448j interfaceC1448j, C0413n c0413n) {
        this.f9734b = gVar;
        this.f9735c = interfaceC1448j;
        this.f9736d = c0413n;
    }

    private void A(String str, long j6) {
        boolean z6;
        List<File> listR = this.f9734b.r(str, f9732i);
        if (listR.isEmpty()) {
            T2.g.f().i("Session " + str + " has no events.");
            return;
        }
        Collections.sort(listR);
        ArrayList arrayList = new ArrayList();
        loop0: while (true) {
            z6 = false;
            for (File file : listR) {
                try {
                    arrayList.add(f9730g.j(y(file)));
                } catch (IOException e6) {
                    T2.g.f().l("Could not add event to report for " + file, e6);
                }
                if (z6 || s(file.getName())) {
                    z6 = true;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            B(this.f9734b.q(str, "report"), arrayList, j6, z6, p.l(str, this.f9734b), this.f9736d.d(str));
        } else {
            T2.g.f().k("Could not parse event files for session " + str);
        }
    }

    private void B(File file, List list, long j6, boolean z6, String str, String str2) {
        try {
            C0508j c0508j = f9730g;
            F fR = c0508j.L(y(file)).v(j6, z6, str).p(str2).r(list);
            F.e eVarN = fR.n();
            if (eVarN == null) {
                return;
            }
            T2.g.f().b("appQualitySessionId: " + str2);
            D(z6 ? this.f9734b.l(eVarN.i()) : this.f9734b.n(eVarN.i()), c0508j.M(fR));
        } catch (IOException e6) {
            T2.g.f().l("Could not synthesize final report file for " + file, e6);
        }
    }

    private int C(String str, int i6) {
        List listR = this.f9734b.r(str, new FilenameFilter() { // from class: c3.c
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                return e.t(file, str2);
            }
        });
        Collections.sort(listR, new Comparator() { // from class: c3.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return e.v((File) obj, (File) obj2);
            }
        });
        return f(listR, i6);
    }

    private static void D(File file, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f9728e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static void E(File file, String str, long j6) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f9728e);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(h(j6));
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private SortedSet e(String str) {
        this.f9734b.d();
        SortedSet sortedSetP = p();
        if (str != null) {
            sortedSetP.remove(str);
        }
        if (sortedSetP.size() > 8) {
            while (sortedSetP.size() > 8) {
                String str2 = (String) sortedSetP.last();
                T2.g.f().b("Removing session over cap: " + str2);
                this.f9734b.e(str2);
                sortedSetP.remove(str2);
            }
        }
        return sortedSetP;
    }

    private static int f(List list, int i6) {
        int size = list.size();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            File file = (File) it.next();
            if (size <= i6) {
                break;
            }
            g.u(file);
            size--;
        }
        return size;
    }

    private void g() {
        int i6 = this.f9735c.b().f15296a.f15308b;
        List listN = n();
        int size = listN.size();
        if (size <= i6) {
            return;
        }
        Iterator it = listN.subList(i6, size).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    private static long h(long j6) {
        return j6 * 1000;
    }

    private void j(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    private static String m(int i6, boolean z6) {
        return "event" + String.format(Locale.US, "%010d", Integer.valueOf(i6)) + (z6 ? "_" : PointerEventHelper.POINTER_TYPE_UNKNOWN);
    }

    private List n() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f9734b.m());
        arrayList.addAll(this.f9734b.j());
        Comparator comparator = f9731h;
        Collections.sort(arrayList, comparator);
        List listO = this.f9734b.o();
        Collections.sort(listO, comparator);
        arrayList.addAll(listO);
        return arrayList;
    }

    private static String o(String str) {
        return str.substring(0, f9729f);
    }

    private static boolean s(String str) {
        return str.startsWith("event") && str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean t(File file, String str) {
        return str.startsWith("event") && !str.endsWith("_");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int v(File file, File file2) {
        return o(file.getName()).compareTo(o(file2.getName()));
    }

    private static String y(File file) throws IOException {
        byte[] bArr = new byte[8192];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int i6 = fileInputStream.read(bArr);
                if (i6 <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f9728e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, i6);
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    private void z(File file, F.d dVar, String str, F.a aVar) {
        String strD = this.f9736d.d(str);
        try {
            C0508j c0508j = f9730g;
            D(this.f9734b.i(str), c0508j.M(c0508j.L(y(file)).u(dVar).q(aVar).p(strD)));
        } catch (IOException e6) {
            T2.g.f().l("Could not synthesize final native report file for " + file, e6);
        }
    }

    public void i() {
        j(this.f9734b.o());
        j(this.f9734b.m());
        j(this.f9734b.j());
    }

    public void k(String str, long j6) {
        for (String str2 : e(str)) {
            T2.g.f().i("Finalizing report for session " + str2);
            A(str2, j6);
            this.f9734b.e(str2);
        }
        g();
    }

    public void l(String str, F.d dVar, F.a aVar) {
        File fileQ = this.f9734b.q(str, "report");
        T2.g.f().b("Writing native session report for " + str + " to file: " + fileQ);
        z(fileQ, dVar, str, aVar);
    }

    public SortedSet p() {
        return new TreeSet(this.f9734b.f()).descendingSet();
    }

    public long q(String str) {
        return this.f9734b.q(str, "start-time").lastModified();
    }

    public boolean r() {
        return (this.f9734b.o().isEmpty() && this.f9734b.m().isEmpty() && this.f9734b.j().isEmpty()) ? false : true;
    }

    public List u() {
        List<File> listN = n();
        ArrayList arrayList = new ArrayList();
        for (File file : listN) {
            try {
                arrayList.add(E.a(f9730g.L(y(file)), file.getName(), file));
            } catch (IOException e6) {
                T2.g.f().l("Could not load report file " + file + "; deleting", e6);
                file.delete();
            }
        }
        return arrayList;
    }

    public void w(F.e.d dVar, String str, boolean z6) {
        int i6 = this.f9735c.b().f15296a.f15307a;
        try {
            D(this.f9734b.q(str, m(this.f9733a.getAndIncrement(), z6)), f9730g.k(dVar));
        } catch (IOException e6) {
            T2.g.f().l("Could not persist event for session " + str, e6);
        }
        C(str, i6);
    }

    public void x(F f6) {
        F.e eVarN = f6.n();
        if (eVarN == null) {
            T2.g.f().b("Could not get session for report");
            return;
        }
        String strI = eVarN.i();
        try {
            D(this.f9734b.q(strI, "report"), f9730g.M(f6));
            E(this.f9734b.q(strI, "start-time"), PointerEventHelper.POINTER_TYPE_UNKNOWN, eVarN.l());
        } catch (IOException e6) {
            T2.g.f().c("Could not persist report for session " + strI, e6);
        }
    }
}
