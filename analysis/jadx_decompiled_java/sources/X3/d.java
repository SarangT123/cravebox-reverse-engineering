package X3;

import R3.p;
import U3.d;
import java.sql.Date;
import java.sql.Timestamp;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final boolean f5462a;

    /* renamed from: b, reason: collision with root package name */
    public static final d.b f5463b;

    /* renamed from: c, reason: collision with root package name */
    public static final d.b f5464c;

    /* renamed from: d, reason: collision with root package name */
    public static final p f5465d;

    /* renamed from: e, reason: collision with root package name */
    public static final p f5466e;

    /* renamed from: f, reason: collision with root package name */
    public static final p f5467f;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends d.b {
        a(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // U3.d.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Date d(java.util.Date date) {
            return new Date(date.getTime());
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends d.b {
        b(Class cls) {
            super(cls);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // U3.d.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Timestamp d(java.util.Date date) {
            return new Timestamp(date.getTime());
        }
    }

    static {
        boolean z6;
        try {
            Class.forName("java.sql.Date");
            z6 = true;
        } catch (ClassNotFoundException unused) {
            z6 = false;
        }
        f5462a = z6;
        if (z6) {
            f5463b = new a(Date.class);
            f5464c = new b(Timestamp.class);
            f5465d = X3.a.f5456b;
            f5466e = X3.b.f5458b;
            f5467f = c.f5460b;
            return;
        }
        f5463b = null;
        f5464c = null;
        f5465d = null;
        f5466e = null;
        f5467f = null;
    }
}
