package com.polidea.rxandroidble2.exceptions;

import com.facebook.react.uimanager.events.PointerEventHelper;
import i4.AbstractC1587b;
import o4.AbstractC1747a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class BleDisconnectedException extends BleException {

    /* renamed from: m, reason: collision with root package name */
    public final String f14197m;

    /* renamed from: n, reason: collision with root package name */
    public final int f14198n;

    @Deprecated
    public BleDisconnectedException() {
        this(PointerEventHelper.POINTER_TYPE_UNKNOWN, -1);
    }

    public static BleDisconnectedException a(String str) {
        return new BleDisconnectedException(new BleAdapterDisabledException(), str, -1);
    }

    private static String b(String str, int i6) {
        return "Disconnected from " + AbstractC1587b.d(str) + " with status " + i6 + " (" + AbstractC1747a.a(i6) + ")";
    }

    public BleDisconnectedException(Throwable th, String str, int i6) {
        super(b(str, i6), th);
        this.f14197m = str;
        this.f14198n = i6;
    }

    public BleDisconnectedException(String str, int i6) {
        super(b(str, i6));
        this.f14197m = str;
        this.f14198n = i6;
    }
}
