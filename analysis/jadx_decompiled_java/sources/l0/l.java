package l0;

import java.io.IOException;
import k0.c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class l implements k0.b {

    /* renamed from: i, reason: collision with root package name */
    private static final Object f16267i = new Object();

    /* renamed from: j, reason: collision with root package name */
    private static l f16268j;

    /* renamed from: k, reason: collision with root package name */
    private static int f16269k;

    /* renamed from: a, reason: collision with root package name */
    private k0.d f16270a;

    /* renamed from: b, reason: collision with root package name */
    private String f16271b;

    /* renamed from: c, reason: collision with root package name */
    private long f16272c;

    /* renamed from: d, reason: collision with root package name */
    private long f16273d;

    /* renamed from: e, reason: collision with root package name */
    private long f16274e;

    /* renamed from: f, reason: collision with root package name */
    private IOException f16275f;

    /* renamed from: g, reason: collision with root package name */
    private c.a f16276g;

    /* renamed from: h, reason: collision with root package name */
    private l f16277h;

    private l() {
    }

    public static l a() {
        synchronized (f16267i) {
            try {
                l lVar = f16268j;
                if (lVar == null) {
                    return new l();
                }
                f16268j = lVar.f16277h;
                lVar.f16277h = null;
                f16269k--;
                return lVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void c() {
        this.f16270a = null;
        this.f16271b = null;
        this.f16272c = 0L;
        this.f16273d = 0L;
        this.f16274e = 0L;
        this.f16275f = null;
        this.f16276g = null;
    }

    public void b() {
        synchronized (f16267i) {
            try {
                if (f16269k < 5) {
                    c();
                    f16269k++;
                    l lVar = f16268j;
                    if (lVar != null) {
                        this.f16277h = lVar;
                    }
                    f16268j = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public l d(k0.d dVar) {
        this.f16270a = dVar;
        return this;
    }

    public l e(long j6) {
        this.f16273d = j6;
        return this;
    }

    public l f(long j6) {
        this.f16274e = j6;
        return this;
    }

    public l g(c.a aVar) {
        this.f16276g = aVar;
        return this;
    }

    public l h(IOException iOException) {
        this.f16275f = iOException;
        return this;
    }

    public l i(long j6) {
        this.f16272c = j6;
        return this;
    }

    public l j(String str) {
        this.f16271b = str;
        return this;
    }
}
