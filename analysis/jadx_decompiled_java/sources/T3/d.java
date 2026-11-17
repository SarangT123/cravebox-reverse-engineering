package T3;

import R3.o;
import R3.p;
import androidx.appcompat.app.y;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d implements p, Cloneable {

    /* renamed from: s, reason: collision with root package name */
    public static final d f4524s = new d();

    /* renamed from: m, reason: collision with root package name */
    private double f4525m = -1.0d;

    /* renamed from: n, reason: collision with root package name */
    private int f4526n = 136;

    /* renamed from: o, reason: collision with root package name */
    private boolean f4527o = true;

    /* renamed from: p, reason: collision with root package name */
    private boolean f4528p;

    /* renamed from: q, reason: collision with root package name */
    private List f4529q;

    /* renamed from: r, reason: collision with root package name */
    private List f4530r;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends o {

        /* renamed from: a, reason: collision with root package name */
        private o f4531a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f4532b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f4533c;

        /* renamed from: d, reason: collision with root package name */
        final /* synthetic */ R3.d f4534d;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ Y3.a f4535e;

        a(boolean z6, boolean z7, R3.d dVar, Y3.a aVar) {
            this.f4532b = z6;
            this.f4533c = z7;
            this.f4534d = dVar;
            this.f4535e = aVar;
        }

        private o e() {
            o oVar = this.f4531a;
            if (oVar != null) {
                return oVar;
            }
            o oVarM = this.f4534d.m(d.this, this.f4535e);
            this.f4531a = oVarM;
            return oVarM;
        }

        @Override // R3.o
        public Object b(Z3.a aVar) throws IOException {
            if (!this.f4532b) {
                return e().b(aVar);
            }
            aVar.I0();
            return null;
        }

        @Override // R3.o
        public void d(Z3.c cVar, Object obj) throws IOException {
            if (this.f4533c) {
                cVar.W();
            } else {
                e().d(cVar, obj);
            }
        }
    }

    public d() {
        List list = Collections.EMPTY_LIST;
        this.f4529q = list;
        this.f4530r = list;
    }

    private boolean d(Class cls) {
        if (this.f4525m != -1.0d && !n((S3.d) cls.getAnnotation(S3.d.class), (S3.e) cls.getAnnotation(S3.e.class))) {
            return true;
        }
        if (this.f4527o || !j(cls)) {
            return h(cls);
        }
        return true;
    }

    private boolean e(Class cls, boolean z6) {
        Iterator it = (z6 ? this.f4529q : this.f4530r).iterator();
        if (!it.hasNext()) {
            return false;
        }
        y.a(it.next());
        throw null;
    }

    private boolean h(Class cls) {
        if (Enum.class.isAssignableFrom(cls) || k(cls)) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    private boolean j(Class cls) {
        return cls.isMemberClass() && !k(cls);
    }

    private boolean k(Class cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    private boolean l(S3.d dVar) {
        if (dVar != null) {
            return this.f4525m >= dVar.value();
        }
        return true;
    }

    private boolean m(S3.e eVar) {
        if (eVar != null) {
            return this.f4525m < eVar.value();
        }
        return true;
    }

    private boolean n(S3.d dVar, S3.e eVar) {
        return l(dVar) && m(eVar);
    }

    @Override // R3.p
    public o a(R3.d dVar, Y3.a aVar) {
        Class clsD = aVar.d();
        boolean zD = d(clsD);
        boolean z6 = zD || e(clsD, true);
        boolean z7 = zD || e(clsD, false);
        if (z6 || z7) {
            return new a(z7, z6, dVar, aVar);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public d clone() {
        try {
            return (d) super.clone();
        } catch (CloneNotSupportedException e6) {
            throw new AssertionError(e6);
        }
    }

    public boolean c(Class cls, boolean z6) {
        return d(cls) || e(cls, z6);
    }

    public boolean g(Field field, boolean z6) {
        S3.a aVar;
        if ((this.f4526n & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f4525m != -1.0d && !n((S3.d) field.getAnnotation(S3.d.class), (S3.e) field.getAnnotation(S3.e.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f4528p && ((aVar = (S3.a) field.getAnnotation(S3.a.class)) == null || (!z6 ? aVar.deserialize() : aVar.serialize()))) {
            return true;
        }
        if ((!this.f4527o && j(field.getType())) || h(field.getType())) {
            return true;
        }
        List list = z6 ? this.f4529q : this.f4530r;
        if (list.isEmpty()) {
            return false;
        }
        new R3.a(field);
        Iterator it = list.iterator();
        if (!it.hasNext()) {
            return false;
        }
        y.a(it.next());
        throw null;
    }
}
