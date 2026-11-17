package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class M {

    /* renamed from: a, reason: collision with root package name */
    private final Context f13739a;

    /* renamed from: b, reason: collision with root package name */
    private String f13740b;

    /* renamed from: c, reason: collision with root package name */
    private String f13741c;

    /* renamed from: d, reason: collision with root package name */
    private int f13742d;

    /* renamed from: e, reason: collision with root package name */
    private int f13743e = 0;

    M(Context context) {
        this.f13739a = context;
    }

    static String c(com.google.firebase.f fVar) {
        String strF = fVar.r().f();
        if (strF != null) {
            return strF;
        }
        String strC = fVar.r().c();
        if (!strC.startsWith("1:")) {
            return strC;
        }
        String[] strArrSplit = strC.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private PackageInfo f(String str) {
        try {
            return this.f13739a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e6) {
            Log.w("FirebaseMessaging", "Failed to find package " + e6);
            return null;
        }
    }

    private synchronized void h() {
        PackageInfo packageInfoF = f(this.f13739a.getPackageName());
        if (packageInfoF != null) {
            this.f13740b = Integer.toString(packageInfoF.versionCode);
            this.f13741c = packageInfoF.versionName;
        }
    }

    synchronized String a() {
        try {
            if (this.f13740b == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f13740b;
    }

    synchronized String b() {
        try {
            if (this.f13741c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f13741c;
    }

    synchronized int d() {
        PackageInfo packageInfoF;
        try {
            if (this.f13742d == 0 && (packageInfoF = f("com.google.android.gms")) != null) {
                this.f13742d = packageInfoF.versionCode;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f13742d;
    }

    synchronized int e() {
        int i6 = this.f13743e;
        if (i6 != 0) {
            return i6;
        }
        PackageManager packageManager = this.f13739a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!com.google.android.gms.common.util.l.e()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f13743e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f13743e = 2;
            return 2;
        }
        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
        if (com.google.android.gms.common.util.l.e()) {
            this.f13743e = 2;
        } else {
            this.f13743e = 1;
        }
        return this.f13743e;
    }

    boolean g() {
        return e() != 0;
    }
}
