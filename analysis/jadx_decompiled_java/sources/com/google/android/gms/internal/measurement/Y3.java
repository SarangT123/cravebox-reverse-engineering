package com.google.android.gms.internal.measurement;

import android.util.Log;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class Y3 extends AbstractC0978h4 {
    Y3(C0924b4 c0924b4, String str, Boolean bool, boolean z6) {
        super(c0924b4, str, bool, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0978h4
    final /* synthetic */ Object a(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (C3.f11453c.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (C3.f11454d.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        String str2 = this.f11939b;
        String string = obj.toString();
        StringBuilder sb = new StringBuilder(str2.length() + 28 + string.length());
        sb.append("Invalid boolean value for ");
        sb.append(str2);
        sb.append(": ");
        sb.append(string);
        Log.e("PhenotypeFlag", sb.toString());
        return null;
    }
}
