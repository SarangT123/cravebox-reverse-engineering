package com.google.firebase.remoteconfig;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class FirebaseRemoteConfigFetchThrottledException extends FirebaseRemoteConfigException {

    /* renamed from: n, reason: collision with root package name */
    private final long f13936n;

    public FirebaseRemoteConfigFetchThrottledException(long j6) {
        this("Fetch was throttled.", j6);
    }

    public FirebaseRemoteConfigFetchThrottledException(String str, long j6) {
        super(str);
        this.f13936n = j6;
    }
}
