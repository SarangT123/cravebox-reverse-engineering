package G1;

import G1.o;
import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class c extends o {

    /* renamed from: a, reason: collision with root package name */
    private final p f1324a;

    /* renamed from: b, reason: collision with root package name */
    private final String f1325b;

    /* renamed from: c, reason: collision with root package name */
    private final E1.d f1326c;

    /* renamed from: d, reason: collision with root package name */
    private final E1.h f1327d;

    /* renamed from: e, reason: collision with root package name */
    private final E1.c f1328e;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends o.a {

        /* renamed from: a, reason: collision with root package name */
        private p f1329a;

        /* renamed from: b, reason: collision with root package name */
        private String f1330b;

        /* renamed from: c, reason: collision with root package name */
        private E1.d f1331c;

        /* renamed from: d, reason: collision with root package name */
        private E1.h f1332d;

        /* renamed from: e, reason: collision with root package name */
        private E1.c f1333e;

        b() {
        }

        @Override // G1.o.a
        public o a() {
            p pVar = this.f1329a;
            String str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            if (pVar == null) {
                str = PointerEventHelper.POINTER_TYPE_UNKNOWN + " transportContext";
            }
            if (this.f1330b == null) {
                str = str + " transportName";
            }
            if (this.f1331c == null) {
                str = str + " event";
            }
            if (this.f1332d == null) {
                str = str + " transformer";
            }
            if (this.f1333e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new c(this.f1329a, this.f1330b, this.f1331c, this.f1332d, this.f1333e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // G1.o.a
        o.a b(E1.c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f1333e = cVar;
            return this;
        }

        @Override // G1.o.a
        o.a c(E1.d dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null event");
            }
            this.f1331c = dVar;
            return this;
        }

        @Override // G1.o.a
        o.a d(E1.h hVar) {
            if (hVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f1332d = hVar;
            return this;
        }

        @Override // G1.o.a
        public o.a e(p pVar) {
            if (pVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f1329a = pVar;
            return this;
        }

        @Override // G1.o.a
        public o.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f1330b = str;
            return this;
        }
    }

    @Override // G1.o
    public E1.c b() {
        return this.f1328e;
    }

    @Override // G1.o
    E1.d c() {
        return this.f1326c;
    }

    @Override // G1.o
    E1.h e() {
        return this.f1327d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f1324a.equals(oVar.f()) && this.f1325b.equals(oVar.g()) && this.f1326c.equals(oVar.c()) && this.f1327d.equals(oVar.e()) && this.f1328e.equals(oVar.b())) {
                return true;
            }
        }
        return false;
    }

    @Override // G1.o
    public p f() {
        return this.f1324a;
    }

    @Override // G1.o
    public String g() {
        return this.f1325b;
    }

    public int hashCode() {
        return ((((((((this.f1324a.hashCode() ^ 1000003) * 1000003) ^ this.f1325b.hashCode()) * 1000003) ^ this.f1326c.hashCode()) * 1000003) ^ this.f1327d.hashCode()) * 1000003) ^ this.f1328e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f1324a + ", transportName=" + this.f1325b + ", event=" + this.f1326c + ", transformer=" + this.f1327d + ", encoding=" + this.f1328e + "}";
    }

    private c(p pVar, String str, E1.d dVar, E1.h hVar, E1.c cVar) {
        this.f1324a = pVar;
        this.f1325b = str;
        this.f1326c = dVar;
        this.f1327d = hVar;
        this.f1328e = cVar;
    }
}
