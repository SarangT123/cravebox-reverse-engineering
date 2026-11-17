package com.polidea.rxandroidble2.exceptions;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Date;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class BleScanException extends BleException {

    /* renamed from: m, reason: collision with root package name */
    private final int f14204m;

    /* renamed from: n, reason: collision with root package name */
    private final Date f14205n;

    public BleScanException(int i6) {
        super(a(i6, null));
        this.f14204m = i6;
        this.f14205n = null;
    }

    private static String a(int i6, Date date) {
        return c(i6) + " (code " + i6 + ")" + d(date);
    }

    private static String c(int i6) {
        if (i6 == 2147483646) {
            return "Undocumented scan throttle";
        }
        switch (i6) {
            case 0:
                return "Bluetooth cannot start";
            case 1:
                return "Bluetooth disabled";
            case 2:
                return "Bluetooth not available";
            case 3:
                return "Location Permission missing";
            case 4:
                return "Location Services disabled";
            case 5:
                return "Scan failed because it has already started";
            case 6:
                return "Scan failed because application registration failed";
            case 7:
                return "Scan failed because of an internal error";
            case 8:
                return "Scan failed because feature unsupported";
            case 9:
                return "Scan failed because out of hardware resources";
            default:
                return "Unknown error";
        }
    }

    private static String d(Date date) {
        if (date == null) {
            return PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        return ", suggested retry date is " + date;
    }

    public int b() {
        return this.f14204m;
    }

    public BleScanException(int i6, Date date) {
        super(a(i6, date));
        this.f14204m = i6;
        this.f14205n = date;
    }

    public BleScanException(int i6, Throwable th) {
        super(a(i6, null), th);
        this.f14204m = i6;
        this.f14205n = null;
    }
}
