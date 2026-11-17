package com.google.android.gms.common.api;

import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ApiException extends Exception {

    /* renamed from: m, reason: collision with root package name */
    protected final Status f11332m;

    public ApiException(Status status) {
        int iE = status.e();
        String strF = status.f() != null ? status.f() : PointerEventHelper.POINTER_TYPE_UNKNOWN;
        StringBuilder sb = new StringBuilder(String.valueOf(iE).length() + 2 + String.valueOf(strF).length());
        sb.append(iE);
        sb.append(": ");
        sb.append(strF);
        super(sb.toString());
        this.f11332m = status;
    }

    public Status a() {
        return this.f11332m;
    }
}
