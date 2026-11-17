package com.google.android.gms.common.util;

import Z1.AbstractC0471m;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    private static Boolean f11389a;

    /* renamed from: b, reason: collision with root package name */
    private static Boolean f11390b;

    /* renamed from: c, reason: collision with root package name */
    private static Boolean f11391c;

    /* renamed from: d, reason: collision with root package name */
    private static Boolean f11392d;

    public static boolean a(Context context) {
        return h(context.getPackageManager());
    }

    public static boolean b() {
        int i6 = AbstractC0471m.f6043a;
        return "user".equals(Build.TYPE);
    }

    public static boolean c(Context context) {
        return e(context.getPackageManager());
    }

    public static boolean d(Context context) {
        if (c(context) && !l.d()) {
            return true;
        }
        if (f(context)) {
            return !l.e() || l.h();
        }
        return false;
    }

    public static boolean e(PackageManager packageManager) {
        if (f11389a == null) {
            f11389a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return f11389a.booleanValue();
    }

    public static boolean f(Context context) {
        if (f11390b == null) {
            f11390b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return f11390b.booleanValue();
    }

    public static boolean g(Context context) {
        if (f11391c == null) {
            f11391c = Boolean.valueOf(l.e() ? context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") : context.getPackageManager().hasSystemFeature("android.hardware.type.iot"));
        }
        return f11391c.booleanValue();
    }

    public static boolean h(PackageManager packageManager) {
        if (f11392d == null) {
            boolean z6 = false;
            if (l.e() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z6 = true;
            }
            f11392d = Boolean.valueOf(z6);
        }
        return f11392d.booleanValue();
    }
}
