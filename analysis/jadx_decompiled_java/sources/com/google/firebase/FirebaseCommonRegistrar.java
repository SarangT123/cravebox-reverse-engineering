package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.List;
import z3.C2159c;
import z3.h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static /* synthetic */ String a(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? e(installerPackageName) : PointerEventHelper.POINTER_TYPE_UNKNOWN;
    }

    public static /* synthetic */ String b(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.minSdkVersion) : PointerEventHelper.POINTER_TYPE_UNKNOWN;
    }

    public static /* synthetic */ String c(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : PointerEventHelper.POINTER_TYPE_UNKNOWN;
    }

    public static /* synthetic */ String d(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.television") ? "tv" : context.getPackageManager().hasSystemFeature("android.hardware.type.watch") ? "watch" : context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? "auto" : (Build.VERSION.SDK_INT < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? PointerEventHelper.POINTER_TYPE_UNKNOWN : "embedded";
    }

    private static String e(String str) {
        return str.replace(' ', '_').replace('/', '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C2159c.c());
        arrayList.add(p3.f.g());
        arrayList.add(z3.h.b("fire-android", String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(z3.h.b("fire-core", "22.0.1"));
        arrayList.add(z3.h.b("device-name", e(Build.PRODUCT)));
        arrayList.add(z3.h.b("device-model", e(Build.DEVICE)));
        arrayList.add(z3.h.b("device-brand", e(Build.BRAND)));
        arrayList.add(z3.h.c("android-target-sdk", new h.a() { // from class: com.google.firebase.h
            @Override // z3.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.c((Context) obj);
            }
        }));
        arrayList.add(z3.h.c("android-min-sdk", new h.a() { // from class: com.google.firebase.i
            @Override // z3.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.b((Context) obj);
            }
        }));
        arrayList.add(z3.h.c("android-platform", new h.a() { // from class: com.google.firebase.j
            @Override // z3.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.d((Context) obj);
            }
        }));
        arrayList.add(z3.h.c("android-installer", new h.a() { // from class: com.google.firebase.k
            @Override // z3.h.a
            public final String a(Object obj) {
                return FirebaseCommonRegistrar.a((Context) obj);
            }
        }));
        String strA = z3.e.a();
        if (strA != null) {
            arrayList.add(z3.h.b("kotlin", strA));
        }
        return arrayList;
    }
}
