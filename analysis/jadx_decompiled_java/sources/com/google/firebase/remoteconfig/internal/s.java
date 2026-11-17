package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import s3.InterfaceC1894e;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.InterfaceC2117c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class s {

    /* renamed from: t, reason: collision with root package name */
    static final int[] f14079t = {2, 4, 8, 16, 32, 64, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER};

    /* renamed from: u, reason: collision with root package name */
    private static final Pattern f14080u = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* renamed from: a, reason: collision with root package name */
    private final Set f14081a;

    /* renamed from: c, reason: collision with root package name */
    private int f14083c;

    /* renamed from: f, reason: collision with root package name */
    private HttpURLConnection f14086f;

    /* renamed from: g, reason: collision with root package name */
    private com.google.firebase.remoteconfig.internal.b f14087g;

    /* renamed from: i, reason: collision with root package name */
    private final ScheduledExecutorService f14089i;

    /* renamed from: j, reason: collision with root package name */
    private final m f14090j;

    /* renamed from: k, reason: collision with root package name */
    private final com.google.firebase.f f14091k;

    /* renamed from: l, reason: collision with root package name */
    private final InterfaceC1894e f14092l;

    /* renamed from: m, reason: collision with root package name */
    f f14093m;

    /* renamed from: n, reason: collision with root package name */
    private final Context f14094n;

    /* renamed from: o, reason: collision with root package name */
    private final String f14095o;

    /* renamed from: r, reason: collision with root package name */
    private final t f14098r;

    /* renamed from: h, reason: collision with root package name */
    private final int f14088h = 8;

    /* renamed from: b, reason: collision with root package name */
    private boolean f14082b = false;

    /* renamed from: p, reason: collision with root package name */
    private final Random f14096p = new Random();

    /* renamed from: q, reason: collision with root package name */
    private final com.google.android.gms.common.util.e f14097q = com.google.android.gms.common.util.h.d();

    /* renamed from: d, reason: collision with root package name */
    private boolean f14084d = false;

    /* renamed from: e, reason: collision with root package name */
    private boolean f14085e = false;

    /* renamed from: s, reason: collision with root package name */
    private final Object f14099s = new Object();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s.this.e();
        }
    }

    public s(com.google.firebase.f fVar, InterfaceC1894e interfaceC1894e, m mVar, f fVar2, Context context, String str, Set set, t tVar, ScheduledExecutorService scheduledExecutorService) {
        this.f14081a = set;
        this.f14089i = scheduledExecutorService;
        this.f14083c = Math.max(8 - tVar.j().b(), 1);
        this.f14091k = fVar;
        this.f14090j = mVar;
        this.f14092l = interfaceC1894e;
        this.f14093m = fVar2;
        this.f14094n = context;
        this.f14095o = str;
        this.f14098r = tVar;
    }

    private void D(Date date) {
        int iB = this.f14098r.j().b() + 1;
        this.f14098r.s(iB, new Date(date.getTime() + o(iB)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c1 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:9:0x0030, B:47:0x00bd, B:49:0x00c1, B:50:0x00c5), top: B:88:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c5 A[Catch: all -> 0x0044, TRY_LEAVE, TryCatch #1 {all -> 0x0044, blocks: (B:9:0x0030, B:47:0x00bd, B:49:0x00c1, B:50:0x00c5), top: B:88:0x0030 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ y2.AbstractC2124j a(com.google.firebase.remoteconfig.internal.s r10, y2.AbstractC2124j r11, y2.AbstractC2124j r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.remoteconfig.internal.s.a(com.google.firebase.remoteconfig.internal.s, y2.j, y2.j):y2.j");
    }

    public static /* synthetic */ AbstractC2124j b(s sVar, AbstractC2124j abstractC2124j, AbstractC2124j abstractC2124j2, AbstractC2124j abstractC2124j3) {
        sVar.getClass();
        if (!abstractC2124j.n()) {
            return AbstractC2127m.d(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for config update listener connection.", abstractC2124j.i()));
        }
        if (!abstractC2124j2.n()) {
            return AbstractC2127m.d(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for config update listener connection.", abstractC2124j2.i()));
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) sVar.q().openConnection();
            sVar.A(httpURLConnection, (String) abstractC2124j2.j(), ((com.google.firebase.installations.f) abstractC2124j.j()).b());
            return AbstractC2127m.e(httpURLConnection);
        } catch (IOException e6) {
            return AbstractC2127m.d(new FirebaseRemoteConfigClientException("Failed to open HTTP stream connection", e6));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized boolean f() {
        /*
            r1 = this;
            monitor-enter(r1)
            java.util.Set r0 = r1.f14081a     // Catch: java.lang.Throwable -> L17
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            boolean r0 = r1.f14082b     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            boolean r0 = r1.f14084d     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            boolean r0 = r1.f14085e     // Catch: java.lang.Throwable -> L17
            if (r0 != 0) goto L19
            r0 = 1
            goto L1a
        L17:
            r0 = move-exception
            goto L1c
        L19:
            r0 = 0
        L1a:
            monitor-exit(r1)
            return r0
        L1c:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L17
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.remoteconfig.internal.s.f():boolean");
    }

    private synchronized boolean g() {
        boolean zF;
        zF = f();
        if (zF) {
            y(true);
        }
        return zF;
    }

    private void h(InputStream inputStream) throws IOException {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e6) {
                Log.d("FirebaseRemoteConfig", "Error closing connection stream.", e6);
            }
        }
    }

    private JSONObject k(String str) {
        HashMap map = new HashMap();
        map.put("project", m(this.f14091k.r().c()));
        map.put("namespace", this.f14095o);
        map.put("lastKnownVersionNumber", Long.toString(this.f14090j.r()));
        map.put("appId", this.f14091k.r().c());
        map.put("sdkVersion", "23.0.1");
        map.put("appInstanceId", str);
        return new JSONObject(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void l() {
        this.f14084d = true;
    }

    private static String m(String str) {
        Matcher matcher = f14080u.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    private String n() {
        try {
            Context context = this.f14094n;
            byte[] bArrA = com.google.android.gms.common.util.a.a(context, context.getPackageName());
            if (bArrA != null) {
                return com.google.android.gms.common.util.j.b(bArrA, false);
            }
            Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + this.f14094n.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.i("FirebaseRemoteConfig", "No such package: " + this.f14094n.getPackageName());
            return null;
        }
    }

    private long o(int i6) {
        int length = f14079t.length;
        if (i6 >= length) {
            i6 = length;
        }
        return (TimeUnit.MINUTES.toMillis(r0[i6 - 1]) / 2) + this.f14096p.nextInt((int) r0);
    }

    private String p(String str) {
        return String.format("https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/%s/namespaces/%s:streamFetchInvalidations", m(this.f14091k.r().c()), str);
    }

    private URL q() {
        try {
            return new URL(p(this.f14095o));
        } catch (MalformedURLException unused) {
            Log.e("FirebaseRemoteConfig", "URL is malformed");
            return null;
        }
    }

    private boolean r(int i6) {
        return i6 == 408 || i6 == 429 || i6 == 502 || i6 == 503 || i6 == 504;
    }

    private synchronized void s(long j6) {
        try {
            if (f()) {
                int i6 = this.f14083c;
                if (i6 > 0) {
                    this.f14083c = i6 - 1;
                    this.f14089i.schedule(new a(), j6, TimeUnit.MILLISECONDS);
                } else if (!this.f14085e) {
                    u(new FirebaseRemoteConfigClientException("Unable to connect to the server. Check your connection and try again.", FirebaseRemoteConfigException.a.CONFIG_UPDATE_STREAM_ERROR));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private String t(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
            }
        } catch (IOException unused) {
            if (sb.length() == 0) {
                return "Unable to connect to the server, access is forbidden. HTTP status code: 403";
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void u(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        Iterator it = this.f14081a.iterator();
        while (it.hasNext()) {
            ((A3.c) it.next()).a(firebaseRemoteConfigException);
        }
    }

    private synchronized void v() {
        this.f14083c = 8;
    }

    private void x(HttpURLConnection httpURLConnection, String str) {
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str);
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.f14091k.r().b());
        httpURLConnection.setRequestProperty("X-Android-Package", this.f14094n.getPackageName());
        httpURLConnection.setRequestProperty("X-Android-Cert", n());
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Accept-Response-Streaming", "true");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
    }

    private synchronized void y(boolean z6) {
        this.f14082b = z6;
    }

    public void A(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        httpURLConnection.setRequestMethod("POST");
        x(httpURLConnection, str2);
        byte[] bytes = k(str).toString().getBytes("utf-8");
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bytes);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    public synchronized com.google.firebase.remoteconfig.internal.b B(HttpURLConnection httpURLConnection) {
        return new com.google.firebase.remoteconfig.internal.b(httpURLConnection, this.f14090j, this.f14093m, this.f14081a, new b(), this.f14089i, this.f14098r);
    }

    public void C() {
        s(0L);
    }

    public void e() {
        if (g()) {
            if (new Date(this.f14097q.a()).before(this.f14098r.j().a())) {
                w();
            } else {
                final AbstractC2124j abstractC2124jJ = j();
                AbstractC2127m.j(abstractC2124jJ).g(this.f14089i, new InterfaceC2117c() { // from class: com.google.firebase.remoteconfig.internal.q
                    @Override // y2.InterfaceC2117c
                    public final Object a(AbstractC2124j abstractC2124j) {
                        return s.a(this.f14074a, abstractC2124jJ, abstractC2124j);
                    }
                });
            }
        }
    }

    public void i(InputStream inputStream, InputStream inputStream2) throws IOException {
        HttpURLConnection httpURLConnection = this.f14086f;
        if (httpURLConnection != null && !this.f14085e) {
            httpURLConnection.disconnect();
        }
        h(inputStream);
        h(inputStream2);
    }

    public AbstractC2124j j() {
        final AbstractC2124j abstractC2124jA = this.f14092l.a(false);
        final AbstractC2124j id = this.f14092l.getId();
        return AbstractC2127m.j(abstractC2124jA, id).h(this.f14089i, new InterfaceC2117c() { // from class: com.google.firebase.remoteconfig.internal.r
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j) {
                return s.b(this.f14076a, abstractC2124jA, id, abstractC2124j);
            }
        });
    }

    public synchronized void w() {
        s(Math.max(0L, this.f14098r.j().a().getTime() - new Date(this.f14097q.a()).getTime()));
    }

    public void z(boolean z6) {
        HttpURLConnection httpURLConnection;
        synchronized (this.f14099s) {
            try {
                this.f14085e = z6;
                com.google.firebase.remoteconfig.internal.b bVar = this.f14087g;
                if (bVar != null) {
                    bVar.k(z6);
                }
                if (Build.VERSION.SDK_INT >= 26 && z6 && (httpURLConnection = this.f14086f) != null) {
                    httpURLConnection.disconnect();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements A3.c {
        b() {
        }

        @Override // A3.c
        public void a(FirebaseRemoteConfigException firebaseRemoteConfigException) {
            s.this.l();
            s.this.u(firebaseRemoteConfigException);
        }

        @Override // A3.c
        public void b(A3.b bVar) {
        }
    }
}
