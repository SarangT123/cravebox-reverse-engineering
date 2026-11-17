package com.google.firebase.remoteconfig;

import com.google.firebase.FirebaseException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class FirebaseRemoteConfigException extends FirebaseException {

    /* renamed from: m, reason: collision with root package name */
    private final a f13928m;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum a {
        UNKNOWN(0),
        CONFIG_UPDATE_STREAM_ERROR(1),
        CONFIG_UPDATE_MESSAGE_INVALID(2),
        CONFIG_UPDATE_NOT_FETCHED(3),
        CONFIG_UPDATE_UNAVAILABLE(4);


        /* renamed from: m, reason: collision with root package name */
        private final int f13935m;

        a(int i6) {
            this.f13935m = i6;
        }
    }

    public FirebaseRemoteConfigException(String str) {
        super(str);
        this.f13928m = a.UNKNOWN;
    }

    public a a() {
        return this.f13928m;
    }

    public FirebaseRemoteConfigException(String str, Throwable th) {
        super(str, th);
        this.f13928m = a.UNKNOWN;
    }

    public FirebaseRemoteConfigException(String str, a aVar) {
        super(str);
        this.f13928m = aVar;
    }

    public FirebaseRemoteConfigException(String str, Throwable th, a aVar) {
        super(str, th);
        this.f13928m = aVar;
    }
}
