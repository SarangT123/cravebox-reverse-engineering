package com.google.android.gms.internal.measurement;

import android.net.Uri;
import m.C1679a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class W3 {

    /* renamed from: a, reason: collision with root package name */
    private static final C1679a f11775a = new C1679a();

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f11776b = 0;

    public static synchronized Uri a(String str) {
        C1679a c1679a = f11775a;
        Uri uri = (Uri) c1679a.get("com.google.android.gms.measurement");
        if (uri != null) {
            return uri;
        }
        Uri uri2 = Uri.parse("content://com.google.android.gms.phenotype/".concat(String.valueOf(Uri.encode("com.google.android.gms.measurement"))));
        c1679a.put("com.google.android.gms.measurement", uri2);
        return uri2;
    }
}
