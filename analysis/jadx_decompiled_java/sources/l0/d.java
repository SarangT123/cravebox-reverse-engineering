package l0;

import android.content.Context;
import java.io.File;
import k0.InterfaceC1619a;
import q0.AbstractC1825k;
import q0.InterfaceC1828n;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private final int f16207a;

    /* renamed from: b, reason: collision with root package name */
    private final String f16208b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC1828n f16209c;

    /* renamed from: d, reason: collision with root package name */
    private final long f16210d;

    /* renamed from: e, reason: collision with root package name */
    private final long f16211e;

    /* renamed from: f, reason: collision with root package name */
    private final long f16212f;

    /* renamed from: g, reason: collision with root package name */
    private final j f16213g;

    /* renamed from: h, reason: collision with root package name */
    private final InterfaceC1619a f16214h;

    /* renamed from: i, reason: collision with root package name */
    private final k0.c f16215i;

    /* renamed from: j, reason: collision with root package name */
    private final n0.b f16216j;

    /* renamed from: k, reason: collision with root package name */
    private final Context f16217k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f16218l;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements InterfaceC1828n {
        a() {
        }

        @Override // q0.InterfaceC1828n
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public File get() {
            AbstractC1825k.g(d.this.f16217k);
            return d.this.f16217k.getApplicationContext().getCacheDir();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private int f16220a;

        /* renamed from: b, reason: collision with root package name */
        private String f16221b;

        /* renamed from: c, reason: collision with root package name */
        private InterfaceC1828n f16222c;

        /* renamed from: d, reason: collision with root package name */
        private long f16223d;

        /* renamed from: e, reason: collision with root package name */
        private long f16224e;

        /* renamed from: f, reason: collision with root package name */
        private long f16225f;

        /* renamed from: g, reason: collision with root package name */
        private j f16226g;

        /* renamed from: h, reason: collision with root package name */
        private InterfaceC1619a f16227h;

        /* renamed from: i, reason: collision with root package name */
        private k0.c f16228i;

        /* renamed from: j, reason: collision with root package name */
        private n0.b f16229j;

        /* renamed from: k, reason: collision with root package name */
        private boolean f16230k;

        /* renamed from: l, reason: collision with root package name */
        private final Context f16231l;

        public d n() {
            return new d(this);
        }

        private b(Context context) {
            this.f16220a = 1;
            this.f16221b = "image_cache";
            this.f16223d = 41943040L;
            this.f16224e = 10485760L;
            this.f16225f = 2097152L;
            this.f16226g = new c();
            this.f16231l = context;
        }
    }

    protected d(b bVar) {
        Context context = bVar.f16231l;
        this.f16217k = context;
        AbstractC1825k.j((bVar.f16222c == null && context == null) ? false : true, "Either a non-null context or a base directory path or supplier must be provided.");
        if (bVar.f16222c == null && context != null) {
            bVar.f16222c = new a();
        }
        this.f16207a = bVar.f16220a;
        this.f16208b = (String) AbstractC1825k.g(bVar.f16221b);
        this.f16209c = (InterfaceC1828n) AbstractC1825k.g(bVar.f16222c);
        this.f16210d = bVar.f16223d;
        this.f16211e = bVar.f16224e;
        this.f16212f = bVar.f16225f;
        this.f16213g = (j) AbstractC1825k.g(bVar.f16226g);
        this.f16214h = bVar.f16227h == null ? k0.g.b() : bVar.f16227h;
        this.f16215i = bVar.f16228i == null ? k0.h.i() : bVar.f16228i;
        this.f16216j = bVar.f16229j == null ? n0.c.b() : bVar.f16229j;
        this.f16218l = bVar.f16230k;
    }

    public static b m(Context context) {
        return new b(context);
    }

    public String b() {
        return this.f16208b;
    }

    public InterfaceC1828n c() {
        return this.f16209c;
    }

    public InterfaceC1619a d() {
        return this.f16214h;
    }

    public k0.c e() {
        return this.f16215i;
    }

    public long f() {
        return this.f16210d;
    }

    public n0.b g() {
        return this.f16216j;
    }

    public j h() {
        return this.f16213g;
    }

    public boolean i() {
        return this.f16218l;
    }

    public long j() {
        return this.f16211e;
    }

    public long k() {
        return this.f16212f;
    }

    public int l() {
        return this.f16207a;
    }
}
