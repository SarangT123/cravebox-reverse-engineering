package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.b4, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0924b4 {

    /* renamed from: a, reason: collision with root package name */
    final Uri f11857a;

    /* renamed from: b, reason: collision with root package name */
    final String f11858b;

    /* renamed from: c, reason: collision with root package name */
    final String f11859c;

    /* renamed from: d, reason: collision with root package name */
    final boolean f11860d;

    /* renamed from: e, reason: collision with root package name */
    final boolean f11861e;

    private C0924b4(String str, Uri uri, String str2, String str3, boolean z6, boolean z7, boolean z8, boolean z9, C2.c cVar) {
        this.f11857a = uri;
        this.f11858b = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        this.f11859c = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        this.f11860d = z6;
        this.f11861e = z8;
    }

    public final C0924b4 a() {
        String str = this.f11858b;
        if (str.isEmpty()) {
            return new C0924b4(null, this.f11857a, str, this.f11859c, true, false, this.f11861e, false, null);
        }
        throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
    }

    public final C0924b4 b() {
        return new C0924b4(null, this.f11857a, this.f11858b, this.f11859c, this.f11860d, false, true, false, null);
    }

    public final AbstractC0978h4 c(String str, long j6) {
        Long lValueOf = Long.valueOf(j6);
        int i6 = AbstractC0978h4.f11937j;
        return new X3(this, str, lValueOf, true);
    }

    public final AbstractC0978h4 d(String str, boolean z6) {
        Boolean boolValueOf = Boolean.valueOf(z6);
        int i6 = AbstractC0978h4.f11937j;
        return new Y3(this, str, boolValueOf, true);
    }

    public final AbstractC0978h4 e(String str, double d6) {
        Double dValueOf = Double.valueOf(-3.0d);
        int i6 = AbstractC0978h4.f11937j;
        return new Z3(this, "measurement.test.double_flag", dValueOf, true);
    }

    public final AbstractC0978h4 f(String str, String str2) {
        int i6 = AbstractC0978h4.f11937j;
        return new C0915a4(this, str, str2, true);
    }

    public C0924b4(Uri uri) {
        this(null, uri, PointerEventHelper.POINTER_TYPE_UNKNOWN, PointerEventHelper.POINTER_TYPE_UNKNOWN, false, false, false, false, null);
    }
}
