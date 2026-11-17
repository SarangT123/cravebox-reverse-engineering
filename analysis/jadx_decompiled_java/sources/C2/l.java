package C2;

import java.io.Serializable;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class l {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a implements k, Serializable {

        /* renamed from: m, reason: collision with root package name */
        final k f248m;

        /* renamed from: n, reason: collision with root package name */
        volatile transient boolean f249n;

        /* renamed from: o, reason: collision with root package name */
        transient Object f250o;

        a(k kVar) {
            this.f248m = (k) h.h(kVar);
        }

        @Override // C2.k
        public Object get() {
            if (!this.f249n) {
                synchronized (this) {
                    try {
                        if (!this.f249n) {
                            Object obj = this.f248m.get();
                            this.f250o = obj;
                            this.f249n = true;
                            return obj;
                        }
                    } finally {
                    }
                }
            }
            return e.a(this.f250o);
        }

        public String toString() {
            Object string;
            if (this.f249n) {
                String strValueOf = String.valueOf(this.f250o);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
                sb.append("<supplier that returned ");
                sb.append(strValueOf);
                sb.append(">");
                string = sb.toString();
            } else {
                string = this.f248m;
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 19);
            sb2.append("Suppliers.memoize(");
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b implements k {

        /* renamed from: m, reason: collision with root package name */
        volatile k f251m;

        /* renamed from: n, reason: collision with root package name */
        volatile boolean f252n;

        /* renamed from: o, reason: collision with root package name */
        Object f253o;

        b(k kVar) {
            this.f251m = (k) h.h(kVar);
        }

        @Override // C2.k
        public Object get() {
            if (!this.f252n) {
                synchronized (this) {
                    try {
                        if (!this.f252n) {
                            k kVar = this.f251m;
                            Objects.requireNonNull(kVar);
                            Object obj = kVar.get();
                            this.f253o = obj;
                            this.f252n = true;
                            this.f251m = null;
                            return obj;
                        }
                    } finally {
                    }
                }
            }
            return e.a(this.f253o);
        }

        public String toString() {
            Object string = this.f251m;
            if (string == null) {
                String strValueOf = String.valueOf(this.f253o);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 25);
                sb.append("<supplier that returned ");
                sb.append(strValueOf);
                sb.append(">");
                string = sb.toString();
            }
            String strValueOf2 = String.valueOf(string);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 19);
            sb2.append("Suppliers.memoize(");
            sb2.append(strValueOf2);
            sb2.append(")");
            return sb2.toString();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class c implements k, Serializable {

        /* renamed from: m, reason: collision with root package name */
        final Object f254m;

        c(Object obj) {
            this.f254m = obj;
        }

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                return f.a(this.f254m, ((c) obj).f254m);
            }
            return false;
        }

        @Override // C2.k
        public Object get() {
            return this.f254m;
        }

        public int hashCode() {
            return f.b(this.f254m);
        }

        public String toString() {
            String strValueOf = String.valueOf(this.f254m);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 22);
            sb.append("Suppliers.ofInstance(");
            sb.append(strValueOf);
            sb.append(")");
            return sb.toString();
        }
    }

    public static k a(k kVar) {
        return ((kVar instanceof b) || (kVar instanceof a)) ? kVar : kVar instanceof Serializable ? new a(kVar) : new b(kVar);
    }

    public static k b(Object obj) {
        return new c(obj);
    }
}
