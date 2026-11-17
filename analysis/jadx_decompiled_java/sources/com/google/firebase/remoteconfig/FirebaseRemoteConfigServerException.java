package com.google.firebase.remoteconfig;

import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class FirebaseRemoteConfigServerException extends FirebaseRemoteConfigException {

    /* renamed from: n, reason: collision with root package name */
    private final int f13937n;

    public FirebaseRemoteConfigServerException(int i6, String str) {
        super(str);
        this.f13937n = i6;
    }

    public int b() {
        return this.f13937n;
    }

    public FirebaseRemoteConfigServerException(int i6, String str, Throwable th) {
        super(str, th);
        this.f13937n = i6;
    }

    public FirebaseRemoteConfigServerException(String str, FirebaseRemoteConfigException.a aVar) {
        super(str, aVar);
        this.f13937n = -1;
    }

    public FirebaseRemoteConfigServerException(int i6, String str, FirebaseRemoteConfigException.a aVar) {
        super(str, aVar);
        this.f13937n = i6;
    }
}
