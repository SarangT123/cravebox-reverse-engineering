package com.google.firebase.remoteconfig.internal;

import android.util.Log;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.m;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.InterfaceC2117c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private final Set f13981a;

    /* renamed from: b, reason: collision with root package name */
    private final HttpURLConnection f13982b;

    /* renamed from: c, reason: collision with root package name */
    private final m f13983c;

    /* renamed from: d, reason: collision with root package name */
    private final f f13984d;

    /* renamed from: e, reason: collision with root package name */
    private final A3.c f13985e;

    /* renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f13986f;

    /* renamed from: i, reason: collision with root package name */
    private final t f13989i;

    /* renamed from: g, reason: collision with root package name */
    private final Random f13987g = new Random();

    /* renamed from: j, reason: collision with root package name */
    private boolean f13990j = false;

    /* renamed from: h, reason: collision with root package name */
    private final com.google.android.gms.common.util.e f13988h = com.google.android.gms.common.util.h.d();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Runnable {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ int f13991m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ long f13992n;

        a(int i6, long j6) {
            this.f13991m = i6;
            this.f13992n = j6;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            b.this.d(this.f13991m, this.f13992n);
        }
    }

    public b(HttpURLConnection httpURLConnection, m mVar, f fVar, Set set, A3.c cVar, ScheduledExecutorService scheduledExecutorService, t tVar) {
        this.f13982b = httpURLConnection;
        this.f13983c = mVar;
        this.f13984d = fVar;
        this.f13981a = set;
        this.f13985e = cVar;
        this.f13986f = scheduledExecutorService;
        this.f13989i = tVar;
    }

    public static /* synthetic */ AbstractC2124j a(b bVar, AbstractC2124j abstractC2124j, AbstractC2124j abstractC2124j2, long j6, int i6, AbstractC2124j abstractC2124j3) throws JSONException {
        bVar.getClass();
        if (!abstractC2124j.n()) {
            return AbstractC2127m.d(new FirebaseRemoteConfigClientException("Failed to auto-fetch config update.", abstractC2124j.i()));
        }
        if (!abstractC2124j2.n()) {
            return AbstractC2127m.d(new FirebaseRemoteConfigClientException("Failed to get activated config for auto-fetch", abstractC2124j2.i()));
        }
        m.a aVar = (m.a) abstractC2124j.j();
        g gVarA = (g) abstractC2124j2.j();
        if (!e(aVar, j6).booleanValue()) {
            Log.d("FirebaseRemoteConfig", "Fetched template version is the same as SDK's current version. Retrying fetch.");
            bVar.b(i6, j6);
            return AbstractC2127m.e(null);
        }
        if (aVar.d() == null) {
            Log.d("FirebaseRemoteConfig", "The fetch succeeded, but the backend had no updates.");
            return AbstractC2127m.e(null);
        }
        if (gVarA == null) {
            gVarA = g.l().a();
        }
        Set setF = gVarA.f(aVar.d());
        if (setF.isEmpty()) {
            Log.d("FirebaseRemoteConfig", "Config was fetched, but no params changed.");
            return AbstractC2127m.e(null);
        }
        bVar.c(A3.b.a(setF));
        return AbstractC2127m.e(null);
    }

    private void b(int i6, long j6) {
        if (i6 == 0) {
            j(new FirebaseRemoteConfigServerException("Unable to fetch the latest version of the template.", FirebaseRemoteConfigException.a.CONFIG_UPDATE_NOT_FETCHED));
        } else {
            this.f13986f.schedule(new a(i6, j6), this.f13987g.nextInt(4), TimeUnit.SECONDS);
        }
    }

    private synchronized void c(A3.b bVar) {
        Iterator it = this.f13981a.iterator();
        while (it.hasNext()) {
            ((A3.c) it.next()).b(bVar);
        }
    }

    private static Boolean e(m.a aVar, long j6) {
        if (aVar.d() != null) {
            return Boolean.valueOf(aVar.d().k() >= j6);
        }
        return Boolean.valueOf(aVar.f() == 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        r5 = new org.json.JSONObject(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
    
        if (r5.has("featureDisabled") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004c, code lost:
    
        if (r5.getBoolean("featureDisabled") == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
    
        r10.f13985e.a(new com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException("The server is temporarily unavailable. Try again in a few minutes.", com.google.firebase.remoteconfig.FirebaseRemoteConfigException.a.CONFIG_UPDATE_UNAVAILABLE));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (g() == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        if (r5.has("latestTemplateVersionNumber") == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006c, code lost:
    
        r6 = r10.f13983c.r();
        r8 = r5.getLong("latestTemplateVersionNumber");
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0078, code lost:
    
        if (r8 <= r6) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
    
        b(3, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
    
        if (r5.has("retryIntervalSeconds") == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0084, code lost:
    
        l(r5.getInt("retryIntervalSeconds"));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void f(java.io.InputStream r11) throws org.json.JSONException, java.io.IOException {
        /*
            r10 = this;
            java.lang.String r0 = "retryIntervalSeconds"
            java.lang.String r1 = "latestTemplateVersionNumber"
            java.lang.String r2 = "featureDisabled"
            java.io.BufferedReader r3 = new java.io.BufferedReader
            java.io.InputStreamReader r4 = new java.io.InputStreamReader
            java.lang.String r5 = "utf-8"
            r4.<init>(r11, r5)
            r3.<init>(r4)
            java.lang.String r11 = ""
        L14:
            r4 = r11
        L15:
            java.lang.String r5 = r3.readLine()
            if (r5 == 0) goto La5
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = r6.toString()
            java.lang.String r6 = "}"
            boolean r5 = r5.contains(r6)
            if (r5 == 0) goto L15
            java.lang.String r4 = r10.i(r4)
            boolean r5 = r4.isEmpty()
            if (r5 == 0) goto L3d
            goto L15
        L3d:
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch: org.json.JSONException -> L5d
            r5.<init>(r4)     // Catch: org.json.JSONException -> L5d
            boolean r4 = r5.has(r2)     // Catch: org.json.JSONException -> L5d
            if (r4 == 0) goto L5f
            boolean r4 = r5.getBoolean(r2)     // Catch: org.json.JSONException -> L5d
            if (r4 == 0) goto L5f
            A3.c r4 = r10.f13985e     // Catch: org.json.JSONException -> L5d
            com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException r5 = new com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException     // Catch: org.json.JSONException -> L5d
            java.lang.String r6 = "The server is temporarily unavailable. Try again in a few minutes."
            com.google.firebase.remoteconfig.FirebaseRemoteConfigException$a r7 = com.google.firebase.remoteconfig.FirebaseRemoteConfigException.a.CONFIG_UPDATE_UNAVAILABLE     // Catch: org.json.JSONException -> L5d
            r5.<init>(r6, r7)     // Catch: org.json.JSONException -> L5d
            r4.a(r5)     // Catch: org.json.JSONException -> L5d
            goto La5
        L5d:
            r4 = move-exception
            goto L8c
        L5f:
            boolean r4 = r10.g()     // Catch: org.json.JSONException -> L5d
            if (r4 == 0) goto L66
            goto La5
        L66:
            boolean r4 = r5.has(r1)     // Catch: org.json.JSONException -> L5d
            if (r4 == 0) goto L7e
            com.google.firebase.remoteconfig.internal.m r4 = r10.f13983c     // Catch: org.json.JSONException -> L5d
            long r6 = r4.r()     // Catch: org.json.JSONException -> L5d
            long r8 = r5.getLong(r1)     // Catch: org.json.JSONException -> L5d
            int r4 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r4 <= 0) goto L7e
            r4 = 3
            r10.b(r4, r8)     // Catch: org.json.JSONException -> L5d
        L7e:
            boolean r4 = r5.has(r0)     // Catch: org.json.JSONException -> L5d
            if (r4 == 0) goto L14
            int r4 = r5.getInt(r0)     // Catch: org.json.JSONException -> L5d
            r10.l(r4)     // Catch: org.json.JSONException -> L5d
            goto L14
        L8c:
            com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException r5 = new com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException
            java.lang.Throwable r6 = r4.getCause()
            com.google.firebase.remoteconfig.FirebaseRemoteConfigException$a r7 = com.google.firebase.remoteconfig.FirebaseRemoteConfigException.a.CONFIG_UPDATE_MESSAGE_INVALID
            java.lang.String r8 = "Unable to parse config update message."
            r5.<init>(r8, r6, r7)
            r10.j(r5)
            java.lang.String r5 = "FirebaseRemoteConfig"
            java.lang.String r6 = "Unable to parse latest config update message."
            android.util.Log.e(r5, r6, r4)
            goto L14
        La5:
            r3.close()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.remoteconfig.internal.b.f(java.io.InputStream):void");
    }

    private synchronized boolean g() {
        return this.f13981a.isEmpty();
    }

    private String i(String str) {
        int iIndexOf = str.indexOf(123);
        int iLastIndexOf = str.lastIndexOf(125);
        return (iIndexOf < 0 || iLastIndexOf < 0 || iIndexOf >= iLastIndexOf) ? PointerEventHelper.POINTER_TYPE_UNKNOWN : str.substring(iIndexOf, iLastIndexOf + 1);
    }

    private synchronized void j(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        Iterator it = this.f13981a.iterator();
        while (it.hasNext()) {
            ((A3.c) it.next()).a(firebaseRemoteConfigException);
        }
    }

    private synchronized void l(int i6) {
        this.f13989i.r(new Date(new Date(this.f13988h.a()).getTime() + (i6 * 1000)));
    }

    public synchronized AbstractC2124j d(int i6, final long j6) throws Throwable {
        final int i7 = i6 - 1;
        try {
            try {
                final AbstractC2124j abstractC2124jN = this.f13983c.n(m.b.REALTIME, 3 - i7);
                final AbstractC2124j abstractC2124jE = this.f13984d.e();
                return AbstractC2127m.j(abstractC2124jN, abstractC2124jE).h(this.f13986f, new InterfaceC2117c() { // from class: com.google.firebase.remoteconfig.internal.a
                    @Override // y2.InterfaceC2117c
                    public final Object a(AbstractC2124j abstractC2124j) {
                        return b.a(this.f13976a, abstractC2124jN, abstractC2124jE, j6, i7, abstractC2124j);
                    }
                });
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    public void h() throws IOException {
        HttpURLConnection httpURLConnection = this.f13982b;
        if (httpURLConnection == null) {
            return;
        }
        InputStream inputStream = null;
        try {
            try {
                try {
                    inputStream = httpURLConnection.getInputStream();
                    f(inputStream);
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (IOException e6) {
                    Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e6);
                }
            } catch (IOException e7) {
                if (!this.f13990j) {
                    Log.d("FirebaseRemoteConfig", "Real-time connection was closed due to an exception.", e7);
                }
                if (inputStream != null) {
                    inputStream.close();
                }
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (IOException e8) {
                    Log.d("FirebaseRemoteConfig", "Exception thrown when closing connection stream. Retrying connection...", e8);
                }
            }
            throw th;
        }
    }

    public void k(boolean z6) {
        this.f13990j = z6;
    }
}
