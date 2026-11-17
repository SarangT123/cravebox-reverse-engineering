package com.google.firebase.remoteconfig.internal;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class w implements A3.p {

    /* renamed from: a, reason: collision with root package name */
    private final long f14116a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14117b;

    /* renamed from: c, reason: collision with root package name */
    private final A3.q f14118c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private long f14119a;

        /* renamed from: b, reason: collision with root package name */
        private int f14120b;

        /* renamed from: c, reason: collision with root package name */
        private A3.q f14121c;

        public w a() {
            return new w(this.f14119a, this.f14120b, this.f14121c);
        }

        b b(A3.q qVar) {
            this.f14121c = qVar;
            return this;
        }

        b c(int i6) {
            this.f14120b = i6;
            return this;
        }

        public b d(long j6) {
            this.f14119a = j6;
            return this;
        }

        private b() {
        }
    }

    static b d() {
        return new b();
    }

    @Override // A3.p
    public int a() {
        return this.f14117b;
    }

    @Override // A3.p
    public long b() {
        return this.f14116a;
    }

    @Override // A3.p
    public A3.q c() {
        return this.f14118c;
    }

    private w(long j6, int i6, A3.q qVar) {
        this.f14116a = j6;
        this.f14117b = i6;
        this.f14118c = qVar;
    }
}
