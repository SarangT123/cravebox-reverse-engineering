package com.google.firebase.installations;

import com.google.firebase.FirebaseException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class FirebaseInstallationsException extends FirebaseException {

    /* renamed from: m, reason: collision with root package name */
    private final a f13648m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum a {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public FirebaseInstallationsException(a aVar) {
        this.f13648m = aVar;
    }

    public FirebaseInstallationsException(String str, a aVar) {
        super(str);
        this.f13648m = aVar;
    }
}
