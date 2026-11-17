package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class N3 {

    /* renamed from: a, reason: collision with root package name */
    private final m.g f11644a;

    N3(m.g gVar) {
        this.f11644a = gVar;
    }

    public final String a(Uri uri, String str, String str2, String str3) {
        m.g gVar = uri != null ? (m.g) this.f11644a.get(uri.toString()) : null;
        if (gVar == null) {
            return null;
        }
        return (String) gVar.get(PointerEventHelper.POINTER_TYPE_UNKNOWN.concat(str3));
    }
}
