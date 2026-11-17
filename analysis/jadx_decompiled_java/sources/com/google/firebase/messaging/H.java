package com.google.firebase.messaging;

import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import r3.InterfaceC1868b;
import s3.InterfaceC1894e;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.InterfaceC2117c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class H {

    /* renamed from: a, reason: collision with root package name */
    private final com.google.firebase.f f13728a;

    /* renamed from: b, reason: collision with root package name */
    private final M f13729b;

    /* renamed from: c, reason: collision with root package name */
    private final Y1.c f13730c;

    /* renamed from: d, reason: collision with root package name */
    private final InterfaceC1868b f13731d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC1868b f13732e;

    /* renamed from: f, reason: collision with root package name */
    private final InterfaceC1894e f13733f;

    H(com.google.firebase.f fVar, M m6, InterfaceC1868b interfaceC1868b, InterfaceC1868b interfaceC1868b2, InterfaceC1894e interfaceC1894e) {
        this(fVar, m6, new Y1.c(fVar.m()), interfaceC1868b, interfaceC1868b2, interfaceC1894e);
    }

    public static /* synthetic */ String a(H h6, AbstractC2124j abstractC2124j) {
        h6.getClass();
        return h6.h((Bundle) abstractC2124j.k(IOException.class));
    }

    private static String b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    private AbstractC2124j d(AbstractC2124j abstractC2124j) {
        return abstractC2124j.g(new androidx.privacysandbox.ads.adservices.measurement.k(), new InterfaceC2117c() { // from class: com.google.firebase.messaging.G
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j2) {
                return H.a(this.f13727a, abstractC2124j2);
            }
        });
    }

    private String e() {
        try {
            return b(MessageDigest.getInstance("SHA-1").digest(this.f13728a.q().getBytes()));
        } catch (NoSuchAlgorithmException unused) {
            return "[HASH-ERROR]";
        }
    }

    private String h(Bundle bundle) throws IOException {
        if (bundle == null) {
            throw new IOException("SERVICE_NOT_AVAILABLE");
        }
        String string = bundle.getString("registration_id");
        if (string != null) {
            return string;
        }
        String string2 = bundle.getString("unregistered");
        if (string2 != null) {
            return string2;
        }
        String string3 = bundle.getString("error");
        if ("RST".equals(string3)) {
            throw new IOException("INSTANCE_ID_RESET");
        }
        if (string3 != null) {
            throw new IOException(string3);
        }
        Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
        throw new IOException("SERVICE_NOT_AVAILABLE");
    }

    static boolean i(String str) {
        return "SERVICE_NOT_AVAILABLE".equals(str) || "INTERNAL_SERVER_ERROR".equals(str) || "InternalServerError".equals(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void j(java.lang.String r3, java.lang.String r4, android.os.Bundle r5) {
        /*
            r2 = this;
            java.lang.String r0 = "FirebaseMessaging"
            java.lang.String r1 = "scope"
            r5.putString(r1, r4)
            java.lang.String r4 = "sender"
            r5.putString(r4, r3)
            java.lang.String r4 = "subtype"
            r5.putString(r4, r3)
            com.google.firebase.f r3 = r2.f13728a
            com.google.firebase.m r3 = r3.r()
            java.lang.String r3 = r3.c()
            java.lang.String r4 = "gmp_app_id"
            r5.putString(r4, r3)
            com.google.firebase.messaging.M r3 = r2.f13729b
            int r3 = r3.d()
            java.lang.String r3 = java.lang.Integer.toString(r3)
            java.lang.String r4 = "gmsv"
            r5.putString(r4, r3)
            int r3 = android.os.Build.VERSION.SDK_INT
            java.lang.String r3 = java.lang.Integer.toString(r3)
            java.lang.String r4 = "osv"
            r5.putString(r4, r3)
            com.google.firebase.messaging.M r3 = r2.f13729b
            java.lang.String r3 = r3.a()
            java.lang.String r4 = "app_ver"
            r5.putString(r4, r3)
            com.google.firebase.messaging.M r3 = r2.f13729b
            java.lang.String r3 = r3.b()
            java.lang.String r4 = "app_ver_name"
            r5.putString(r4, r3)
            java.lang.String r3 = "firebase-app-name-hash"
            java.lang.String r4 = r2.e()
            r5.putString(r3, r4)
            s3.e r3 = r2.f13733f     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            r4 = 0
            y2.j r3 = r3.a(r4)     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            java.lang.Object r3 = y2.AbstractC2127m.a(r3)     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            com.google.firebase.installations.f r3 = (com.google.firebase.installations.f) r3     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            java.lang.String r3 = r3.b()     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            if (r4 != 0) goto L7a
            java.lang.String r4 = "Goog-Firebase-Installations-Auth"
            r5.putString(r4, r3)     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            goto L85
        L76:
            r3 = move-exception
            goto L80
        L78:
            r3 = move-exception
            goto L80
        L7a:
            java.lang.String r3 = "FIS auth token is empty"
            android.util.Log.w(r0, r3)     // Catch: java.lang.InterruptedException -> L76 java.util.concurrent.ExecutionException -> L78
            goto L85
        L80:
            java.lang.String r4 = "Failed to get FIS auth token"
            android.util.Log.e(r0, r4, r3)
        L85:
            s3.e r3 = r2.f13733f
            y2.j r3 = r3.getId()
            java.lang.Object r3 = y2.AbstractC2127m.a(r3)
            java.lang.String r3 = (java.lang.String) r3
            java.lang.String r4 = "appid"
            r5.putString(r4, r3)
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "fcm-"
            r3.append(r4)
            java.lang.String r4 = "25.0.1"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "cliv"
            r5.putString(r4, r3)
            r3.b r3 = r2.f13732e
            java.lang.Object r3 = r3.get()
            p3.j r3 = (p3.j) r3
            r3.b r4 = r2.f13731d
            java.lang.Object r4 = r4.get()
            z3.i r4 = (z3.i) r4
            if (r3 == 0) goto Le2
            if (r4 == 0) goto Le2
            java.lang.String r0 = "fire-iid"
            p3.j$a r3 = r3.b(r0)
            p3.j$a r0 = p3.j.a.NONE
            if (r3 == r0) goto Le2
            int r3 = r3.i()
            java.lang.String r3 = java.lang.Integer.toString(r3)
            java.lang.String r0 = "Firebase-Client-Log-Type"
            r5.putString(r0, r3)
            java.lang.String r3 = "Firebase-Client"
            java.lang.String r4 = r4.a()
            r5.putString(r3, r4)
        Le2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.messaging.H.j(java.lang.String, java.lang.String, android.os.Bundle):void");
    }

    private AbstractC2124j l(String str, String str2, Bundle bundle) {
        try {
            j(str, str2, bundle);
            return this.f13730c.c(bundle);
        } catch (InterruptedException | ExecutionException e6) {
            return AbstractC2127m.d(e6);
        }
    }

    AbstractC2124j c() {
        Bundle bundle = new Bundle();
        bundle.putString("delete", "1");
        return d(l(M.c(this.f13728a), "*", bundle));
    }

    AbstractC2124j f() {
        return this.f13730c.a();
    }

    AbstractC2124j g() {
        return d(l(M.c(this.f13728a), "*", new Bundle()));
    }

    AbstractC2124j k(boolean z6) {
        return this.f13730c.d(z6);
    }

    AbstractC2124j m(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        return d(l(str, "/topics/" + str2, bundle));
    }

    AbstractC2124j n(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("gcm.topic", "/topics/" + str2);
        bundle.putString("delete", "1");
        return d(l(str, "/topics/" + str2, bundle));
    }

    H(com.google.firebase.f fVar, M m6, Y1.c cVar, InterfaceC1868b interfaceC1868b, InterfaceC1868b interfaceC1868b2, InterfaceC1894e interfaceC1894e) {
        this.f13728a = fVar;
        this.f13729b = m6;
        this.f13730c = cVar;
        this.f13731d = interfaceC1868b;
        this.f13732e = interfaceC1868b2;
        this.f13733f = interfaceC1894e;
    }
}
