package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.common.api.ApiException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class q implements r {
    q() {
    }

    @Override // com.google.android.play.core.integrity.r
    public final ApiException a(Bundle bundle) {
        int i6 = bundle.getInt("error");
        if (i6 == 0) {
            return null;
        }
        return new IntegrityServiceException(i6, null);
    }
}
