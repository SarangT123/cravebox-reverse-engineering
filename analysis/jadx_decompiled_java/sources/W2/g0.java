package W2;

import Z2.F;
import android.app.ApplicationExitInfo;
import android.content.Context;
import d3.C1378b;
import e3.InterfaceC1448j;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.InterfaceC2117c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class g0 {

    /* renamed from: a, reason: collision with root package name */
    private final D f5162a;

    /* renamed from: b, reason: collision with root package name */
    private final c3.e f5163b;

    /* renamed from: c, reason: collision with root package name */
    private final C1378b f5164c;

    /* renamed from: d, reason: collision with root package name */
    private final Y2.f f5165d;

    /* renamed from: e, reason: collision with root package name */
    private final Y2.p f5166e;

    /* renamed from: f, reason: collision with root package name */
    private final M f5167f;

    /* renamed from: g, reason: collision with root package name */
    private final X2.i f5168g;

    g0(D d6, c3.e eVar, C1378b c1378b, Y2.f fVar, Y2.p pVar, M m6, X2.i iVar) {
        this.f5162a = d6;
        this.f5163b = eVar;
        this.f5164c = c1378b;
        this.f5165d = fVar;
        this.f5166e = pVar;
        this.f5167f = m6;
        this.f5168g = iVar;
    }

    public static /* synthetic */ void a(g0 g0Var, F.e.d dVar, Y2.c cVar, boolean z6) {
        g0Var.getClass();
        T2.g.f().b("disk worker: log non-fatal event to persistence");
        g0Var.f5163b.w(dVar, cVar.b(), z6);
    }

    private F.e.d d(F.e.d dVar, Y2.f fVar, Y2.p pVar) {
        return e(dVar, fVar, pVar, Collections.EMPTY_MAP);
    }

    private F.e.d e(F.e.d dVar, Y2.f fVar, Y2.p pVar, Map map) {
        F.e.d.b bVarH = dVar.h();
        String strC = fVar.c();
        if (strC != null) {
            bVarH.d(F.e.d.AbstractC0127d.a().b(strC).a());
        } else {
            T2.g.f().i("No log data to include with this event.");
        }
        List listO = o(pVar.g(map));
        List listO2 = o(pVar.h());
        if (!listO.isEmpty() || !listO2.isEmpty()) {
            bVarH.b(dVar.b().i().e(listO).g(listO2).a());
        }
        return bVarH.a();
    }

    private F.e.d f(F.e.d dVar, Map map) {
        return g(e(dVar, this.f5165d, this.f5166e, map), this.f5166e);
    }

    private F.e.d g(F.e.d dVar, Y2.p pVar) {
        List listI = pVar.i();
        if (listI.isEmpty()) {
            return dVar;
        }
        F.e.d.b bVarH = dVar.h();
        bVarH.e(F.e.d.f.a().b(listI).a());
        return bVarH.a();
    }

    private static F.a h(ApplicationExitInfo applicationExitInfo) throws IOException {
        String strI = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strI = i(traceInputStream);
            }
        } catch (IOException e6) {
            T2.g.f().k("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e6);
        }
        return F.a.a().c(applicationExitInfo.getImportance()).e(applicationExitInfo.getProcessName()).g(applicationExitInfo.getReason()).i(applicationExitInfo.getTimestamp()).d(applicationExitInfo.getPid()).f(applicationExitInfo.getPss()).h(applicationExitInfo.getRss()).j(strI).a();
    }

    public static String i(InputStream inputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i6 = bufferedInputStream.read(bArr);
                    if (i6 == -1) {
                        String string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i6);
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static g0 j(Context context, M m6, c3.g gVar, C0401b c0401b, Y2.f fVar, Y2.p pVar, f3.d dVar, InterfaceC1448j interfaceC1448j, S s6, C0413n c0413n, X2.i iVar) {
        return new g0(new D(context, m6, c0401b, dVar, interfaceC1448j), new c3.e(gVar, interfaceC1448j, c0413n), C1378b.b(context, interfaceC1448j, s6), fVar, pVar, m6, iVar);
    }

    private E k(E e6) {
        if (e6.b().h() != null && e6.b().g() != null) {
            return e6;
        }
        L lD = this.f5167f.d(true);
        return E.a(e6.b().t(lD.b()).s(lD.a()), e6.d(), e6.c());
    }

    private ApplicationExitInfo n(String str, List list) {
        long jQ = this.f5163b.q(str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoA = T.a(it.next());
            if (applicationExitInfoA.getTimestamp() < jQ) {
                return null;
            }
            if (applicationExitInfoA.getReason() == 6) {
                return applicationExitInfoA;
            }
        }
        return null;
    }

    private static List o(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(F.c.a().b((String) entry.getKey()).c((String) entry.getValue()).a());
        }
        Collections.sort(arrayList, new Comparator() { // from class: W2.f0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((F.c) obj).b().compareTo(((F.c) obj2).b());
            }
        });
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean s(AbstractC2124j abstractC2124j) {
        if (!abstractC2124j.n()) {
            T2.g.f().l("Crashlytics report could not be enqueued to DataTransport", abstractC2124j.i());
            return false;
        }
        E e6 = (E) abstractC2124j.j();
        T2.g.f().b("Crashlytics report successfully enqueued to DataTransport: " + e6.d());
        File fileC = e6.c();
        if (fileC.delete()) {
            T2.g.f().b("Deleted report file: " + fileC.getPath());
            return true;
        }
        T2.g.f().k("Crashlytics could not delete report file: " + fileC.getPath());
        return true;
    }

    private void t(Throwable th, Thread thread, String str, final Y2.c cVar, boolean z6) {
        final boolean zEquals = str.equals("crash");
        final F.e.d dVarF = f(this.f5162a.d(th, thread, str, cVar.c(), 4, 8, z6), cVar.a());
        if (z6) {
            this.f5163b.w(dVarF, cVar.b(), zEquals);
        } else {
            this.f5168g.f5453b.d(new Runnable() { // from class: W2.d0
                @Override // java.lang.Runnable
                public final void run() {
                    g0.a(this.f5152m, dVarF, cVar, zEquals);
                }
            });
        }
    }

    public void l(String str, List list, F.a aVar) {
        T2.g.f().b("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            F.d.b bVarC = ((P) it.next()).c();
            if (bVarC != null) {
                arrayList.add(bVarC);
            }
        }
        this.f5163b.l(str, F.d.a().b(Collections.unmodifiableList(arrayList)).a(), aVar);
    }

    public void m(long j6, String str) {
        this.f5163b.k(str, j6);
    }

    public boolean p() {
        return this.f5163b.r();
    }

    public SortedSet q() {
        return this.f5163b.p();
    }

    public void r(String str, long j6) {
        this.f5163b.x(this.f5162a.e(str, j6));
    }

    public void u(Throwable th, Thread thread, String str, long j6) {
        T2.g.f().i("Persisting fatal event for session " + str);
        t(th, thread, "crash", new Y2.c(str, j6), true);
    }

    public void v(Throwable th, Thread thread, Y2.c cVar) {
        T2.g.f().i("Persisting non-fatal event for session " + cVar.b());
        t(th, thread, "error", cVar, false);
    }

    public void w(String str, List list, Y2.f fVar, Y2.p pVar) {
        ApplicationExitInfo applicationExitInfoN = n(str, list);
        if (applicationExitInfoN == null) {
            T2.g.f().i("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        F.e.d dVarC = this.f5162a.c(h(applicationExitInfoN));
        T2.g.f().b("Persisting anr for session " + str);
        this.f5163b.w(g(d(dVarC, fVar, pVar), pVar), str, true);
    }

    public void x() {
        this.f5163b.i();
    }

    public AbstractC2124j y(Executor executor) {
        return z(executor, null);
    }

    public AbstractC2124j z(Executor executor, String str) {
        List<E> listU = this.f5163b.u();
        ArrayList arrayList = new ArrayList();
        for (E e6 : listU) {
            if (str == null || str.equals(e6.d())) {
                arrayList.add(this.f5164c.c(k(e6), str != null).g(executor, new InterfaceC2117c() { // from class: W2.e0
                    @Override // y2.InterfaceC2117c
                    public final Object a(AbstractC2124j abstractC2124j) {
                        return Boolean.valueOf(this.f5156a.s(abstractC2124j));
                    }
                }));
            }
        }
        return AbstractC2127m.f(arrayList);
    }
}
