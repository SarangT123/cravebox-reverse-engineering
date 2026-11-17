package W2;

import W2.F;
import Z2.F;
import Z2.G;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.StatFs;
import android.util.Base64;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import e3.C1442d;
import e3.InterfaceC1448j;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.Thread;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.C2125k;
import y2.InterfaceC2123i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class r {

    /* renamed from: t, reason: collision with root package name */
    static final FilenameFilter f5199t = new FilenameFilter() { // from class: W2.q
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            return str.startsWith(".ae");
        }
    };

    /* renamed from: u, reason: collision with root package name */
    private static final Charset f5200u = Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    private final Context f5201a;

    /* renamed from: b, reason: collision with root package name */
    private final H f5202b;

    /* renamed from: c, reason: collision with root package name */
    private final C f5203c;

    /* renamed from: d, reason: collision with root package name */
    private final Y2.p f5204d;

    /* renamed from: e, reason: collision with root package name */
    private final X2.i f5205e;

    /* renamed from: f, reason: collision with root package name */
    private final M f5206f;

    /* renamed from: g, reason: collision with root package name */
    private final c3.g f5207g;

    /* renamed from: h, reason: collision with root package name */
    private final C0401b f5208h;

    /* renamed from: i, reason: collision with root package name */
    private final Y2.f f5209i;

    /* renamed from: j, reason: collision with root package name */
    private final T2.a f5210j;

    /* renamed from: k, reason: collision with root package name */
    private final U2.a f5211k;

    /* renamed from: l, reason: collision with root package name */
    private final C0413n f5212l;

    /* renamed from: m, reason: collision with root package name */
    private final g0 f5213m;

    /* renamed from: n, reason: collision with root package name */
    private F f5214n;

    /* renamed from: o, reason: collision with root package name */
    private InterfaceC1448j f5215o = null;

    /* renamed from: p, reason: collision with root package name */
    final C2125k f5216p = new C2125k();

    /* renamed from: q, reason: collision with root package name */
    final C2125k f5217q = new C2125k();

    /* renamed from: r, reason: collision with root package name */
    final C2125k f5218r = new C2125k();

    /* renamed from: s, reason: collision with root package name */
    final AtomicBoolean f5219s = new AtomicBoolean(false);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements F.a {
        a() {
        }

        @Override // W2.F.a
        public void a(InterfaceC1448j interfaceC1448j, Thread thread, Throwable th) throws Throwable {
            r.this.I(interfaceC1448j, thread, th);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements Callable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ long f5221m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ Throwable f5222n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ Thread f5223o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ InterfaceC1448j f5224p;

        /* renamed from: q, reason: collision with root package name */
        final /* synthetic */ boolean f5225q;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a implements InterfaceC2123i {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f5227a;

            a(String str) {
                this.f5227a = str;
            }

            @Override // y2.InterfaceC2123i
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public AbstractC2124j a(C1442d c1442d) {
                if (c1442d != null) {
                    return AbstractC2127m.g(r.this.N(), r.this.f5213m.z(r.this.f5205e.f5452a, b.this.f5225q ? this.f5227a : null));
                }
                T2.g.f().k("Received null app settings, cannot send reports at crash time.");
                return AbstractC2127m.e(null);
            }
        }

        b(long j6, Throwable th, Thread thread, InterfaceC1448j interfaceC1448j, boolean z6) {
            this.f5221m = j6;
            this.f5222n = th;
            this.f5223o = thread;
            this.f5224p = interfaceC1448j;
            this.f5225q = z6;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC2124j call() throws IOException {
            long jG = r.G(this.f5221m);
            String strC = r.this.C();
            if (strC == null) {
                T2.g.f().d("Tried to write a fatal exception while no session was open.");
                return AbstractC2127m.e(null);
            }
            r.this.f5203c.a();
            r.this.f5213m.u(this.f5222n, this.f5223o, strC, jG);
            r.this.x(this.f5221m);
            r.this.u(this.f5224p);
            r.this.w(new C0408i().c(), Boolean.valueOf(this.f5225q));
            return !r.this.f5202b.d() ? AbstractC2127m.e(null) : this.f5224p.a().o(r.this.f5205e.f5452a, new a(strC));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c implements InterfaceC2123i {
        c() {
        }

        @Override // y2.InterfaceC2123i
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC2124j a(Void r12) {
            return AbstractC2127m.e(Boolean.TRUE);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class d implements InterfaceC2123i {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC2124j f5230a;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a implements InterfaceC2123i {
            a() {
            }

            @Override // y2.InterfaceC2123i
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public AbstractC2124j a(C1442d c1442d) {
                if (c1442d == null) {
                    T2.g.f().k("Received null app settings at app startup. Cannot send cached reports");
                    return AbstractC2127m.e(null);
                }
                r.this.N();
                r.this.f5213m.y(r.this.f5205e.f5452a);
                r.this.f5218r.e(null);
                return AbstractC2127m.e(null);
            }
        }

        d(AbstractC2124j abstractC2124j) {
            this.f5230a = abstractC2124j;
        }

        @Override // y2.InterfaceC2123i
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AbstractC2124j a(Boolean bool) {
            if (bool.booleanValue()) {
                T2.g.f().b("Sending cached crash reports...");
                r.this.f5202b.c(bool.booleanValue());
                return this.f5230a.o(r.this.f5205e.f5452a, new a());
            }
            T2.g.f().i("Deleting cached crash reports...");
            r.r(r.this.L());
            r.this.f5213m.x();
            r.this.f5218r.e(null);
            return AbstractC2127m.e(null);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class e implements Callable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ long f5233m;

        e(long j6) {
            this.f5233m = j6;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            Bundle bundle = new Bundle();
            bundle.putInt("fatal", 1);
            bundle.putLong("timestamp", this.f5233m);
            r.this.f5211k.a("_ae", bundle);
            return null;
        }
    }

    r(Context context, M m6, H h6, c3.g gVar, C c6, C0401b c0401b, Y2.p pVar, Y2.f fVar, g0 g0Var, T2.a aVar, U2.a aVar2, C0413n c0413n, X2.i iVar) {
        this.f5201a = context;
        this.f5206f = m6;
        this.f5202b = h6;
        this.f5207g = gVar;
        this.f5203c = c6;
        this.f5208h = c0401b;
        this.f5204d = pVar;
        this.f5209i = fVar;
        this.f5210j = aVar;
        this.f5211k = aVar2;
        this.f5212l = c0413n;
        this.f5213m = g0Var;
        this.f5205e = iVar;
    }

    private static boolean B() throws ClassNotFoundException {
        try {
            Class.forName("com.google.firebase.crash.FirebaseCrash");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String C() {
        SortedSet sortedSetQ = this.f5213m.q();
        if (sortedSetQ.isEmpty()) {
            return null;
        }
        return (String) sortedSetQ.first();
    }

    private static long D() {
        return G(System.currentTimeMillis());
    }

    static List E(T2.h hVar, String str, c3.g gVar, byte[] bArr) {
        File fileQ = gVar.q(str, "user-data");
        File fileQ2 = gVar.q(str, "keys");
        File fileQ3 = gVar.q(str, "rollouts-state");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0407h("logs_file", "logs", bArr));
        arrayList.add(new K("crash_meta_file", "metadata", hVar.g()));
        arrayList.add(new K("session_meta_file", "session", hVar.f()));
        arrayList.add(new K("app_meta_file", "app", hVar.a()));
        arrayList.add(new K("device_meta_file", "device", hVar.c()));
        arrayList.add(new K("os_meta_file", "os", hVar.b()));
        arrayList.add(P(hVar));
        arrayList.add(new K("user_meta_file", "user", fileQ));
        arrayList.add(new K("keys_file", "keys", fileQ2));
        arrayList.add(new K("rollouts_file", "rollouts", fileQ3));
        return arrayList;
    }

    private InputStream F(String str) {
        ClassLoader classLoader = getClass().getClassLoader();
        if (classLoader != null) {
            return classLoader.getResourceAsStream(str);
        }
        T2.g.f().k("Couldn't get Class Loader");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long G(long j6) {
        return j6 / 1000;
    }

    private AbstractC2124j M(long j6) {
        if (B()) {
            T2.g.f().k("Skipping logging Crashlytics event to Firebase, FirebaseCrash exists");
            return AbstractC2127m.e(null);
        }
        T2.g.f().b("Logging app exception event to Firebase Analytics");
        return AbstractC2127m.c(new ScheduledThreadPoolExecutor(1), new e(j6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC2124j N() {
        ArrayList arrayList = new ArrayList();
        for (File file : L()) {
            try {
                arrayList.add(M(Long.parseLong(file.getName().substring(3))));
            } catch (NumberFormatException unused) {
                T2.g.f().k("Could not parse app exception timestamp from file " + file.getName());
            }
            file.delete();
        }
        return AbstractC2127m.f(arrayList);
    }

    private static boolean O(String str, File file, F.a aVar) {
        if (file == null || !file.exists()) {
            T2.g.f().k("No minidump data found for session " + str);
        }
        if (aVar == null) {
            T2.g.f().g("No Tombstones data found for session " + str);
        }
        return (file == null || !file.exists()) && aVar == null;
    }

    private static P P(T2.h hVar) {
        File fileE = hVar.e();
        return (fileE == null || !fileE.exists()) ? new C0407h("minidump_file", "minidump", new byte[]{0}) : new K("minidump_file", "minidump", fileE);
    }

    private static byte[] R(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byte[] bArr = new byte[IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET];
            while (true) {
                int i6 = inputStream.read(bArr);
                if (i6 == -1) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(bArr, 0, i6);
            }
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private AbstractC2124j Y() {
        if (this.f5202b.d()) {
            T2.g.f().b("Automatic data collection is enabled. Allowing upload.");
            this.f5216p.e(Boolean.FALSE);
            return AbstractC2127m.e(Boolean.TRUE);
        }
        T2.g.f().b("Automatic data collection is disabled.");
        T2.g.f().i("Notifying that unsent reports are available.");
        this.f5216p.e(Boolean.TRUE);
        AbstractC2124j abstractC2124jP = this.f5202b.j().p(new c());
        T2.g.f().b("Waiting for send/deleteUnsentReports to be called.");
        return X2.b.b(abstractC2124jP, this.f5217q.a());
    }

    private void Z(String str) {
        int i6 = Build.VERSION.SDK_INT;
        if (i6 < 30) {
            T2.g.f().i("ANR feature enabled, but device is API " + i6);
            return;
        }
        List historicalProcessExitReasons = ((ActivityManager) this.f5201a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
        if (historicalProcessExitReasons.size() != 0) {
            this.f5213m.w(str, historicalProcessExitReasons, new Y2.f(this.f5207g, str), Y2.p.k(str, this.f5207g, this.f5205e));
        } else {
            T2.g.f().i("No ApplicationExitInfo available. Session: " + str);
        }
    }

    private static G.a o(M m6, C0401b c0401b) {
        return G.a.b(m6.f(), c0401b.f5143f, c0401b.f5144g, m6.a().c(), I.i(c0401b.f5141d).j(), c0401b.f5145h);
    }

    private static G.b p(Context context) {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        return G.b.c(AbstractC0409j.k(), Build.MODEL, Runtime.getRuntime().availableProcessors(), AbstractC0409j.b(context), statFs.getBlockCount() * statFs.getBlockSize(), AbstractC0409j.x(), AbstractC0409j.l(), Build.MANUFACTURER, Build.PRODUCT);
    }

    private static G.c q() {
        return G.c.a(Build.VERSION.RELEASE, Build.VERSION.CODENAME, AbstractC0409j.y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void r(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void v(boolean z6, InterfaceC1448j interfaceC1448j, boolean z7) throws IOException {
        String str;
        X2.i.c();
        ArrayList arrayList = new ArrayList(this.f5213m.q());
        if (arrayList.size() <= z6) {
            T2.g.f().i("No open sessions to be closed.");
            return;
        }
        String str2 = (String) arrayList.get(z6 ? 1 : 0);
        if (z7 && interfaceC1448j.b().f15297b.f15305b) {
            Z(str2);
        } else {
            T2.g.f().i("ANR feature disabled.");
        }
        if (z7 && this.f5210j.c(str2)) {
            z(str2);
        }
        if (z6 != 0) {
            str = (String) arrayList.get(0);
        } else {
            this.f5212l.e(null);
            str = null;
        }
        this.f5213m.m(D(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(String str, Boolean bool) {
        long jD = D();
        T2.g.f().b("Opening a new session with ID " + str);
        this.f5210j.d(str, String.format(Locale.US, "Crashlytics Android SDK/%s", B.q()), jD, Z2.G.b(o(this.f5206f, this.f5208h), q(), p(this.f5201a)));
        if (bool.booleanValue() && str != null) {
            this.f5204d.p(str);
        }
        this.f5209i.e(str);
        this.f5212l.e(str);
        this.f5213m.r(str, jD);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(long j6) throws IOException {
        try {
            if (this.f5207g.g(".ae" + j6).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e6) {
            T2.g.f().l("Could not create app exception marker file.", e6);
        }
    }

    private void z(String str) throws IOException {
        T2.g.f().i("Finalizing native report for session " + str);
        T2.h hVarA = this.f5210j.a(str);
        File fileE = hVarA.e();
        F.a aVarD = hVarA.d();
        if (O(str, fileE, aVarD)) {
            T2.g.f().k("No native core present");
            return;
        }
        long jLastModified = fileE.lastModified();
        Y2.f fVar = new Y2.f(this.f5207g, str);
        File fileK = this.f5207g.k(str);
        if (!fileK.isDirectory()) {
            T2.g.f().k("Couldn't create directory to store native session files, aborting.");
            return;
        }
        x(jLastModified);
        List listE = E(hVarA, str, this.f5207g, fVar.b());
        Q.b(fileK, listE);
        T2.g.f().b("CrashlyticsController#finalizePreviousNativeSession");
        this.f5213m.l(str, listE, aVarD);
        fVar.a();
    }

    boolean A(InterfaceC1448j interfaceC1448j) {
        X2.i.c();
        if (K()) {
            T2.g.f().k("Skipping session finalization because a crash has already occurred.");
            return false;
        }
        T2.g.f().i("Finalizing previously open sessions.");
        try {
            v(true, interfaceC1448j, true);
            T2.g.f().i("Closed all previously open sessions.");
            return true;
        } catch (Exception e6) {
            T2.g.f().e("Unable to finalize previously open sessions.", e6);
            return false;
        }
    }

    String H() throws IOException {
        String strR = AbstractC0409j.r(this.f5201a);
        if (strR != null) {
            T2.g.f().b("Read version control info from string resource");
            return Base64.encodeToString(strR.getBytes(f5200u), 0);
        }
        InputStream inputStreamF = F("META-INF/version-control-info.textproto");
        if (inputStreamF == null) {
            if (inputStreamF != null) {
                inputStreamF.close();
            }
            T2.g.f().g("No version control information found");
            return null;
        }
        try {
            T2.g.f().b("Read version control info from file");
            String strEncodeToString = Base64.encodeToString(R(inputStreamF), 0);
            inputStreamF.close();
            return strEncodeToString;
        } catch (Throwable th) {
            try {
                inputStreamF.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    void I(InterfaceC1448j interfaceC1448j, Thread thread, Throwable th) throws Throwable {
        J(interfaceC1448j, thread, th, false);
    }

    synchronized void J(InterfaceC1448j interfaceC1448j, Thread thread, Throwable th, boolean z6) throws Throwable {
        Throwable th2;
        try {
            try {
                T2.g.f().b("Handling uncaught exception \"" + th + "\" from thread " + thread.getName());
                if (!z6) {
                    try {
                        F3.a.b();
                    } catch (Throwable th3) {
                        th2 = th3;
                        throw th2;
                    }
                }
                AbstractC2124j abstractC2124jE = this.f5205e.f5452a.e(new b(System.currentTimeMillis(), th, thread, interfaceC1448j, z6));
                if (!z6) {
                    try {
                        j0.b(abstractC2124jE);
                    } catch (TimeoutException unused) {
                        T2.g.f().d("Cannot send reports. Timed out while fetching settings.");
                    } catch (Exception e6) {
                        T2.g.f().e("Error handling uncaught exception", e6);
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    boolean K() {
        F f6 = this.f5214n;
        return f6 != null && f6.a();
    }

    List L() {
        return this.f5207g.h(f5199t);
    }

    void Q(final String str) {
        this.f5205e.f5452a.d(new Runnable() { // from class: W2.p
            @Override // java.lang.Runnable
            public final void run() {
                this.f5197m.w(str, Boolean.FALSE);
            }
        });
    }

    void S() {
        try {
            String strH = H();
            if (strH != null) {
                V("com.crashlytics.version-control-info", strH);
                T2.g.f().g("Saved version control info");
            }
        } catch (IOException e6) {
            T2.g.f().l("Unable to save version control info", e6);
        }
    }

    AbstractC2124j T() {
        this.f5217q.e(Boolean.TRUE);
        return this.f5218r.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void U(String str, String str2) {
        try {
            this.f5204d.n(str, str2);
        } catch (IllegalArgumentException e6) {
            Context context = this.f5201a;
            if (context != null && AbstractC0409j.v(context)) {
                throw e6;
            }
            T2.g.f().d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    void V(String str, String str2) {
        try {
            this.f5204d.o(str, str2);
        } catch (IllegalArgumentException e6) {
            Context context = this.f5201a;
            if (context != null && AbstractC0409j.v(context)) {
                throw e6;
            }
            T2.g.f().d("Attempting to set custom attribute with null key, ignoring.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void W(String str) {
        this.f5204d.q(str);
    }

    void X(AbstractC2124j abstractC2124j) {
        if (this.f5213m.p()) {
            T2.g.f().i("Crash reports are available to be sent.");
            Y().o(this.f5205e.f5452a, new d(abstractC2124j));
        } else {
            T2.g.f().i("No crash reports are available to be sent.");
            this.f5216p.e(Boolean.FALSE);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a0(Thread thread, Throwable th, Map map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (K()) {
            return;
        }
        long jG = G(jCurrentTimeMillis);
        String strC = C();
        if (strC == null) {
            T2.g.f().k("Tried to write a non-fatal exception while no session was open.");
        } else {
            this.f5213m.v(th, thread, new Y2.c(strC, jG, map));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b0(long j6, String str) {
        if (K()) {
            return;
        }
        this.f5209i.g(j6, str);
    }

    AbstractC2124j n() {
        if (this.f5219s.compareAndSet(false, true)) {
            return this.f5216p.a();
        }
        T2.g.f().k("checkForUnsentReports should only be called once per execution.");
        return AbstractC2127m.e(Boolean.FALSE);
    }

    AbstractC2124j s() {
        this.f5217q.e(Boolean.FALSE);
        return this.f5218r.a();
    }

    boolean t() {
        X2.i.c();
        if (!this.f5203c.c()) {
            String strC = C();
            return strC != null && this.f5210j.c(strC);
        }
        T2.g.f().i("Found previous crash marker.");
        this.f5203c.d();
        return true;
    }

    void u(InterfaceC1448j interfaceC1448j) throws IOException {
        v(false, interfaceC1448j, false);
    }

    void y(String str, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, InterfaceC1448j interfaceC1448j) {
        this.f5215o = interfaceC1448j;
        Q(str);
        F f6 = new F(new a(), interfaceC1448j, uncaughtExceptionHandler, this.f5210j);
        this.f5214n = f6;
        Thread.setDefaultUncaughtExceptionHandler(f6);
    }
}
