package com.google.firebase.remoteconfig.internal;

import android.text.format.DateUtils;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.t;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import r3.InterfaceC1868b;
import s3.InterfaceC1894e;
import y2.AbstractC2124j;
import y2.AbstractC2127m;
import y2.InterfaceC2117c;
import y2.InterfaceC2123i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class m {

    /* renamed from: j, reason: collision with root package name */
    public static final long f14033j = TimeUnit.HOURS.toSeconds(12);

    /* renamed from: k, reason: collision with root package name */
    static final int[] f14034k = {2, 4, 8, 16, 32, 64, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER};

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC1894e f14035a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC1868b f14036b;

    /* renamed from: c, reason: collision with root package name */
    private final Executor f14037c;

    /* renamed from: d, reason: collision with root package name */
    private final com.google.android.gms.common.util.e f14038d;

    /* renamed from: e, reason: collision with root package name */
    private final Random f14039e;

    /* renamed from: f, reason: collision with root package name */
    private final f f14040f;

    /* renamed from: g, reason: collision with root package name */
    private final ConfigFetchHttpClient f14041g;

    /* renamed from: h, reason: collision with root package name */
    private final t f14042h;

    /* renamed from: i, reason: collision with root package name */
    private final Map f14043i;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Date f14044a;

        /* renamed from: b, reason: collision with root package name */
        private final int f14045b;

        /* renamed from: c, reason: collision with root package name */
        private final g f14046c;

        /* renamed from: d, reason: collision with root package name */
        private final String f14047d;

        private a(Date date, int i6, g gVar, String str) {
            this.f14044a = date;
            this.f14045b = i6;
            this.f14046c = gVar;
            this.f14047d = str;
        }

        public static a a(Date date, g gVar) {
            return new a(date, 1, gVar, null);
        }

        public static a b(g gVar, String str) {
            return new a(gVar.h(), 0, gVar, str);
        }

        public static a c(Date date) {
            return new a(date, 2, null, null);
        }

        public g d() {
            return this.f14046c;
        }

        String e() {
            return this.f14047d;
        }

        int f() {
            return this.f14045b;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum b {
        BASE("BASE"),
        REALTIME("REALTIME");


        /* renamed from: m, reason: collision with root package name */
        private final String f14051m;

        b(String str) {
            this.f14051m = str;
        }

        String i() {
            return this.f14051m;
        }
    }

    public m(InterfaceC1894e interfaceC1894e, InterfaceC1868b interfaceC1868b, Executor executor, com.google.android.gms.common.util.e eVar, Random random, f fVar, ConfigFetchHttpClient configFetchHttpClient, t tVar, Map map) {
        this.f14035a = interfaceC1894e;
        this.f14036b = interfaceC1868b;
        this.f14037c = executor;
        this.f14038d = eVar;
        this.f14039e = random;
        this.f14040f = fVar;
        this.f14041g = configFetchHttpClient;
        this.f14042h = tVar;
        this.f14043i = map;
    }

    public static /* synthetic */ AbstractC2124j a(m mVar, AbstractC2124j abstractC2124j, AbstractC2124j abstractC2124j2, Date date, Map map, AbstractC2124j abstractC2124j3) {
        mVar.getClass();
        return !abstractC2124j.n() ? AbstractC2127m.d(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for fetch.", abstractC2124j.i())) : !abstractC2124j2.n() ? AbstractC2127m.d(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for fetch.", abstractC2124j2.i())) : mVar.l((String) abstractC2124j.j(), ((com.google.firebase.installations.f) abstractC2124j2.j()).b(), date, map);
    }

    public static /* synthetic */ AbstractC2124j c(m mVar, Date date, AbstractC2124j abstractC2124j) {
        mVar.x(abstractC2124j, date);
        return abstractC2124j;
    }

    private boolean f(long j6, Date date) {
        Date dateG = this.f14042h.g();
        if (dateG.equals(t.f14102f)) {
            return false;
        }
        return date.before(new Date(dateG.getTime() + TimeUnit.SECONDS.toMillis(j6)));
    }

    private FirebaseRemoteConfigServerException g(FirebaseRemoteConfigServerException firebaseRemoteConfigServerException) throws FirebaseRemoteConfigClientException {
        String str;
        int iB = firebaseRemoteConfigServerException.b();
        if (iB == 401) {
            str = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
        } else if (iB == 403) {
            str = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
        } else {
            if (iB == 429) {
                throw new FirebaseRemoteConfigClientException("The throttled response from the server was not handled correctly by the FRC SDK.");
            }
            if (iB != 500) {
                switch (iB) {
                    case 502:
                    case 503:
                    case 504:
                        str = "The server is unavailable. Please try again later.";
                        break;
                    default:
                        str = "The server returned an unexpected error.";
                        break;
                }
            } else {
                str = "There was an internal server error.";
            }
        }
        return new FirebaseRemoteConfigServerException(firebaseRemoteConfigServerException.b(), "Fetch failed: " + str, firebaseRemoteConfigServerException);
    }

    private String h(long j6) {
        return String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(j6)));
    }

    private a k(String str, String str2, Date date, Map map) throws FirebaseRemoteConfigFetchThrottledException, FirebaseRemoteConfigServerException {
        Date date2;
        try {
            date2 = date;
            try {
                a aVarFetch = this.f14041g.fetch(this.f14041g.d(), str, str2, s(), this.f14042h.f(), map, p(), date2, this.f14042h.c());
                if (aVarFetch.d() != null) {
                    this.f14042h.q(aVarFetch.d().k());
                }
                if (aVarFetch.e() != null) {
                    this.f14042h.p(aVarFetch.e());
                }
                this.f14042h.k();
                return aVarFetch;
            } catch (FirebaseRemoteConfigServerException e6) {
                e = e6;
                FirebaseRemoteConfigServerException firebaseRemoteConfigServerException = e;
                t.a aVarV = v(firebaseRemoteConfigServerException.b(), date2);
                if (u(aVarV, firebaseRemoteConfigServerException.b())) {
                    throw new FirebaseRemoteConfigFetchThrottledException(aVarV.a().getTime());
                }
                throw g(firebaseRemoteConfigServerException);
            }
        } catch (FirebaseRemoteConfigServerException e7) {
            e = e7;
            date2 = date;
        }
    }

    private AbstractC2124j l(String str, String str2, Date date, Map map) {
        try {
            final a aVarK = k(str, str2, date, map);
            return aVarK.f() != 0 ? AbstractC2127m.e(aVarK) : this.f14040f.i(aVarK.d()).o(this.f14037c, new InterfaceC2123i() { // from class: com.google.firebase.remoteconfig.internal.l
                @Override // y2.InterfaceC2123i
                public final AbstractC2124j a(Object obj) {
                    return AbstractC2127m.e(aVarK);
                }
            });
        } catch (FirebaseRemoteConfigException e6) {
            return AbstractC2127m.d(e6);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public AbstractC2124j m(AbstractC2124j abstractC2124j, long j6, final Map map) {
        final m mVar;
        AbstractC2124j abstractC2124jH;
        final Date date = new Date(this.f14038d.a());
        if (abstractC2124j.n() && f(j6, date)) {
            return AbstractC2127m.e(a.c(date));
        }
        Date dateO = o(date);
        if (dateO != null) {
            abstractC2124jH = AbstractC2127m.d(new FirebaseRemoteConfigFetchThrottledException(h(dateO.getTime() - date.getTime()), dateO.getTime()));
            mVar = this;
        } else {
            final AbstractC2124j id = this.f14035a.getId();
            final AbstractC2124j abstractC2124jA = this.f14035a.a(false);
            mVar = this;
            abstractC2124jH = AbstractC2127m.j(id, abstractC2124jA).h(this.f14037c, new InterfaceC2117c() { // from class: com.google.firebase.remoteconfig.internal.j
                @Override // y2.InterfaceC2117c
                public final Object a(AbstractC2124j abstractC2124j2) {
                    return m.a(this.f14025a, id, abstractC2124jA, date, map, abstractC2124j2);
                }
            });
        }
        return abstractC2124jH.h(mVar.f14037c, new InterfaceC2117c() { // from class: com.google.firebase.remoteconfig.internal.k
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j2) {
                return m.c(this.f14030a, date, abstractC2124j2);
            }
        });
    }

    private Date o(Date date) {
        Date dateA = this.f14042h.b().a();
        if (date.before(dateA)) {
            return dateA;
        }
        return null;
    }

    private Long p() {
        G2.a aVar = (G2.a) this.f14036b.get();
        if (aVar == null) {
            return null;
        }
        return (Long) aVar.a(true).get("_fot");
    }

    private long q(int i6) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        int[] iArr = f14034k;
        return (timeUnit.toMillis(iArr[Math.min(i6, iArr.length) - 1]) / 2) + this.f14039e.nextInt((int) r0);
    }

    private Map s() {
        HashMap map = new HashMap();
        G2.a aVar = (G2.a) this.f14036b.get();
        if (aVar != null) {
            for (Map.Entry entry : aVar.a(false).entrySet()) {
                map.put((String) entry.getKey(), entry.getValue().toString());
            }
        }
        return map;
    }

    private boolean t(int i6) {
        return i6 == 429 || i6 == 502 || i6 == 503 || i6 == 504;
    }

    private boolean u(t.a aVar, int i6) {
        return aVar.b() > 1 || i6 == 429;
    }

    private t.a v(int i6, Date date) {
        if (t(i6)) {
            w(date);
        }
        return this.f14042h.b();
    }

    private void w(Date date) {
        int iB = this.f14042h.b().b() + 1;
        this.f14042h.m(iB, new Date(date.getTime() + q(iB)));
    }

    private void x(AbstractC2124j abstractC2124j, Date date) {
        if (abstractC2124j.n()) {
            this.f14042h.u(date);
            return;
        }
        Exception excI = abstractC2124j.i();
        if (excI == null) {
            return;
        }
        if (excI instanceof FirebaseRemoteConfigFetchThrottledException) {
            this.f14042h.v();
        } else {
            this.f14042h.t();
        }
    }

    public AbstractC2124j i() {
        return j(this.f14042h.i());
    }

    public AbstractC2124j j(final long j6) {
        final HashMap map = new HashMap(this.f14043i);
        map.put("X-Firebase-RC-Fetch-Type", b.BASE.i() + "/1");
        return this.f14040f.e().h(this.f14037c, new InterfaceC2117c() { // from class: com.google.firebase.remoteconfig.internal.h
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j) {
                return this.f14020a.m(abstractC2124j, j6, map);
            }
        });
    }

    public AbstractC2124j n(b bVar, int i6) {
        final HashMap map = new HashMap(this.f14043i);
        map.put("X-Firebase-RC-Fetch-Type", bVar.i() + "/" + i6);
        return this.f14040f.e().h(this.f14037c, new InterfaceC2117c() { // from class: com.google.firebase.remoteconfig.internal.i
            @Override // y2.InterfaceC2117c
            public final Object a(AbstractC2124j abstractC2124j) {
                return this.f14023a.m(abstractC2124j, 0L, map);
            }
        });
    }

    public long r() {
        return this.f14042h.h();
    }
}
