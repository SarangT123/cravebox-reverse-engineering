package com.google.android.gms.common.api;

import Z1.C0460b;
import android.text.TextUtils;
import b2.C0666b;
import c2.AbstractC0733p;
import java.util.ArrayList;
import m.C1679a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class AvailabilityException extends Exception {

    /* renamed from: m, reason: collision with root package name */
    private final C1679a f11333m;

    @Override // java.lang.Throwable
    public String getMessage() {
        ArrayList arrayList = new ArrayList();
        boolean z6 = true;
        for (C0666b c0666b : this.f11333m.keySet()) {
            C0460b c0460b = (C0460b) AbstractC0733p.l((C0460b) this.f11333m.get(c0666b));
            z6 &= !c0460b.m();
            arrayList.add(c0666b.b() + ": " + String.valueOf(c0460b));
        }
        StringBuilder sb = new StringBuilder();
        if (z6) {
            sb.append("None of the queried APIs are available. ");
        } else {
            sb.append("Some of the queried APIs are unavailable. ");
        }
        sb.append(TextUtils.join("; ", arrayList));
        return sb.toString();
    }
}
