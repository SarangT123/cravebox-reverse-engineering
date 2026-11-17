package com.google.android.datatransport.cct;

import F1.n;
import F1.o;
import F1.p;
import F1.q;
import F1.r;
import F1.s;
import F1.t;
import F1.u;
import F1.v;
import F1.w;
import F1.x;
import G1.h;
import G1.i;
import H1.f;
import H1.g;
import H1.m;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.facebook.react.common.assets.ReactFontManager;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.views.progressbar.ProgressBarContainerView;
import com.google.android.datatransport.cct.d;
import com.google.firebase.encoders.EncodingException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import k3.InterfaceC1625a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class d implements m {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1625a f11236a;

    /* renamed from: b, reason: collision with root package name */
    private final ConnectivityManager f11237b;

    /* renamed from: c, reason: collision with root package name */
    private final Context f11238c;

    /* renamed from: d, reason: collision with root package name */
    final URL f11239d;

    /* renamed from: e, reason: collision with root package name */
    private final Q1.a f11240e;

    /* renamed from: f, reason: collision with root package name */
    private final Q1.a f11241f;

    /* renamed from: g, reason: collision with root package name */
    private final int f11242g;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        final URL f11243a;

        /* renamed from: b, reason: collision with root package name */
        final n f11244b;

        /* renamed from: c, reason: collision with root package name */
        final String f11245c;

        a(URL url, n nVar, String str) {
            this.f11243a = url;
            this.f11244b = nVar;
            this.f11245c = str;
        }

        a a(URL url) {
            return new a(url, this.f11244b, this.f11245c);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b {

        /* renamed from: a, reason: collision with root package name */
        final int f11246a;

        /* renamed from: b, reason: collision with root package name */
        final URL f11247b;

        /* renamed from: c, reason: collision with root package name */
        final long f11248c;

        b(int i6, URL url, long j6) {
            this.f11246a = i6;
            this.f11247b = url;
            this.f11248c = j6;
        }
    }

    d(Context context, Q1.a aVar, Q1.a aVar2, int i6) {
        this.f11236a = n.b();
        this.f11238c = context;
        this.f11237b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f11239d = n(com.google.android.datatransport.cct.a.f11227c);
        this.f11240e = aVar2;
        this.f11241f = aVar;
        this.f11242g = i6;
    }

    public static /* synthetic */ a d(a aVar, b bVar) {
        URL url = bVar.f11247b;
        if (url == null) {
            return null;
        }
        K1.a.b("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.a(bVar.f11247b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b e(a aVar) throws IOException {
        K1.a.f("CctTransportBackend", "Making request to: %s", aVar.f11243a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f11243a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.f11242g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.3.0"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f11245c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f11236a.a(aVar.f11244b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    K1.a.f("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    K1.a.b("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    K1.a.b("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamM = m(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, v.b(new BufferedReader(new InputStreamReader(inputStreamM))).c());
                            if (inputStreamM != null) {
                                inputStreamM.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } finally {
                        }
                    } catch (Throwable th) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } finally {
                }
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (EncodingException e6) {
            e = e6;
            K1.a.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(ReactFontManager.TypefaceStyle.NORMAL, null, 0L);
        } catch (ConnectException e7) {
            e = e7;
            K1.a.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (UnknownHostException e8) {
            e = e8;
            K1.a.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (IOException e9) {
            e = e9;
            K1.a.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(ReactFontManager.TypefaceStyle.NORMAL, null, 0L);
        }
    }

    private static String f(Context context) {
        String simOperator = k(context).getSimOperator();
        return simOperator != null ? simOperator : PointerEventHelper.POINTER_TYPE_UNKNOWN;
    }

    private static int g(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return w.b.UNKNOWN_MOBILE_SUBTYPE.i();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return w.b.COMBINED.i();
        }
        if (w.b.e(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    private static int h(NetworkInfo networkInfo) {
        return networkInfo == null ? w.c.NONE.i() : networkInfo.getType();
    }

    private static int i(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e6) {
            K1.a.d("CctTransportBackend", "Unable to find version code for package", e6);
            return -1;
        }
    }

    private n j(f fVar) {
        t.a aVarL;
        HashMap map = new HashMap();
        for (i iVar : fVar.b()) {
            String strN = iVar.n();
            if (map.containsKey(strN)) {
                ((List) map.get(strN)).add(iVar);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(iVar);
                map.put(strN, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            i iVar2 = (i) ((List) entry.getValue()).get(0);
            u.a aVarB = u.a().f(x.DEFAULT).g(this.f11241f.a()).h(this.f11240e.a()).b(o.a().c(o.b.ANDROID_FIREBASE).b(F1.a.a().m(Integer.valueOf(iVar2.i("sdk-version"))).j(iVar2.b("model")).f(iVar2.b("hardware")).d(iVar2.b("device")).l(iVar2.b("product")).k(iVar2.b("os-uild")).h(iVar2.b("manufacturer")).e(iVar2.b("fingerprint")).c(iVar2.b("country")).g(iVar2.b("locale")).i(iVar2.b("mcc_mnc")).b(iVar2.b("application_build")).a()).a());
            try {
                aVarB.i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                aVarB.j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (i iVar3 : (List) entry.getValue()) {
                h hVarE = iVar3.e();
                E1.c cVarB = hVarE.b();
                if (cVarB.equals(E1.c.b("proto"))) {
                    aVarL = t.l(hVarE.a());
                } else if (cVarB.equals(E1.c.b("json"))) {
                    aVarL = t.k(new String(hVarE.a(), Charset.forName("UTF-8")));
                } else {
                    K1.a.g("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", cVarB);
                }
                aVarL.d(iVar3.f()).e(iVar3.o()).j(iVar3.j("tz-offset")).g(w.a().c(w.c.e(iVar3.i("net-type"))).b(w.b.e(iVar3.i("mobile-subtype"))).a());
                if (iVar3.d() != null) {
                    aVarL.c(iVar3.d());
                }
                if (iVar3.l() != null) {
                    aVarL.b(p.a().b(s.a().b(r.a().b(iVar3.l()).a()).a()).c(p.b.EVENT_OVERRIDE).a());
                }
                if (iVar3.g() != null || iVar3.h() != null) {
                    q.a aVarA = q.a();
                    if (iVar3.g() != null) {
                        aVarA.b(iVar3.g());
                    }
                    if (iVar3.h() != null) {
                        aVarA.c(iVar3.h());
                    }
                    aVarL.f(aVarA.a());
                }
                arrayList3.add(aVarL.a());
            }
            aVarB.c(arrayList3);
            arrayList2.add(aVarB.a());
        }
        return n.a(arrayList2);
    }

    private static TelephonyManager k(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    static long l() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / ProgressBarContainerView.MAX_PROGRESS;
    }

    private static InputStream m(InputStream inputStream, String str) {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    private static URL n(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e6) {
            throw new IllegalArgumentException("Invalid url: " + str, e6);
        }
    }

    @Override // H1.m
    public g a(f fVar) {
        n nVarJ = j(fVar);
        URL urlN = this.f11239d;
        if (fVar.c() != null) {
            try {
                com.google.android.datatransport.cct.a aVarC = com.google.android.datatransport.cct.a.c(fVar.c());
                strD = aVarC.d() != null ? aVarC.d() : null;
                if (aVarC.e() != null) {
                    urlN = n(aVarC.e());
                }
            } catch (IllegalArgumentException unused) {
                return g.a();
            }
        }
        try {
            b bVar = (b) L1.b.a(5, new a(urlN, nVarJ, strD), new L1.a() { // from class: com.google.android.datatransport.cct.b
                @Override // L1.a
                public final Object apply(Object obj) {
                    return this.f11235a.e((d.a) obj);
                }
            }, new L1.c() { // from class: com.google.android.datatransport.cct.c
                @Override // L1.c
                public final Object a(Object obj, Object obj2) {
                    return d.d((d.a) obj, (d.b) obj2);
                }
            });
            int i6 = bVar.f11246a;
            if (i6 == 200) {
                return g.e(bVar.f11248c);
            }
            if (i6 < 500 && i6 != 404) {
                return i6 == 400 ? g.d() : g.a();
            }
            return g.f();
        } catch (IOException e6) {
            K1.a.d("CctTransportBackend", "Could not make request to the backend", e6);
            return g.f();
        }
    }

    @Override // H1.m
    public i b(i iVar) {
        NetworkInfo activeNetworkInfo = this.f11237b.getActiveNetworkInfo();
        return iVar.p().a("sdk-version", Build.VERSION.SDK_INT).c("model", Build.MODEL).c("hardware", Build.HARDWARE).c("device", Build.DEVICE).c("product", Build.PRODUCT).c("os-uild", Build.ID).c("manufacturer", Build.MANUFACTURER).c("fingerprint", Build.FINGERPRINT).b("tz-offset", l()).a("net-type", h(activeNetworkInfo)).a("mobile-subtype", g(activeNetworkInfo)).c("country", Locale.getDefault().getCountry()).c("locale", Locale.getDefault().getLanguage()).c("mcc_mnc", f(this.f11238c)).c("application_build", Integer.toString(i(this.f11238c))).d();
    }

    d(Context context, Q1.a aVar, Q1.a aVar2) {
        this(context, aVar, aVar2, 130000);
    }
}
