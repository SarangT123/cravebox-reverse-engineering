package com.google.android.play.core.integrity;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import java.util.Locale;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class IntegrityServiceException extends ApiException {

    /* renamed from: n, reason: collision with root package name */
    private final Throwable f13460n;

    IntegrityServiceException(int i6, Throwable th) {
        super(new Status(i6, String.format(Locale.ROOT, "Integrity API error (%d): %s.", Integer.valueOf(i6), A2.a.a(i6))));
        if (i6 == 0) {
            throw new IllegalArgumentException("ErrorCode should not be 0.");
        }
        this.f13460n = th;
    }

    @Override // java.lang.Throwable
    public final synchronized Throwable getCause() {
        return this.f13460n;
    }
}
