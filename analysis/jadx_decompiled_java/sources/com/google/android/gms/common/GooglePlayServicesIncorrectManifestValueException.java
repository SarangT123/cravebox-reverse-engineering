package com.google.android.gms.common;

import Z1.C0469k;
import com.google.android.gms.common.annotation.KeepName;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@KeepName
/* loaded from: classes.dex */
public final class GooglePlayServicesIncorrectManifestValueException extends GooglePlayServicesManifestException {
    public GooglePlayServicesIncorrectManifestValueException(int i6) {
        int i7 = C0469k.f6040a;
        StringBuilder sb = new StringBuilder(String.valueOf(i7).length() + 104 + String.valueOf(i6).length() + 194);
        sb.append("The meta-data tag in your app's AndroidManifest.xml does not have the right value.  Expected ");
        sb.append(i7);
        sb.append(" but found ");
        sb.append(i6);
        sb.append(".  You must have the following declaration within the <application> element:     <meta-data android:name=\"com.google.android.gms.version\" android:value=\"@integer/google_play_services_version\" />");
        super(i6, sb.toString());
    }
}
