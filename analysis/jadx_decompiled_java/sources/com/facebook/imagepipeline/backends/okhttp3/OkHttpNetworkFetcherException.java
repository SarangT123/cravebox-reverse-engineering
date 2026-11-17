package com.facebook.imagepipeline.backends.okhttp3;

import H5.D;
import H5.t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class OkHttpNetworkFetcherException extends Exception {

    /* renamed from: o, reason: collision with root package name */
    public static final a f10236o = new a(null);

    /* renamed from: m, reason: collision with root package name */
    private final Integer f10237m;

    /* renamed from: n, reason: collision with root package name */
    private final t f10238n;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final OkHttpNetworkFetcherException a(D response) {
            m.f(response, "response");
            D dG0 = response.g0();
            Integer numValueOf = dG0 != null ? Integer.valueOf(dG0.F()) : null;
            D dG02 = response.g0();
            return new OkHttpNetworkFetcherException(numValueOf, dG02 != null ? dG02.Y() : null);
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OkHttpNetworkFetcherException() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public /* synthetic */ OkHttpNetworkFetcherException(Integer num, t tVar, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : num, (i6 & 2) != 0 ? null : tVar);
    }

    public OkHttpNetworkFetcherException(Integer num, t tVar) {
        this.f10237m = num;
        this.f10238n = tVar;
    }
}
