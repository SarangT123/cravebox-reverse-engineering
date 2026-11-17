package M4;

import java.io.Serializable;
import u4.q;
import v4.InterfaceC2005c;
import z4.AbstractC2161b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public enum h {
    COMPLETE;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a implements Serializable {

        /* renamed from: m, reason: collision with root package name */
        final InterfaceC2005c f3238m;

        a(InterfaceC2005c interfaceC2005c) {
            this.f3238m = interfaceC2005c;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.f3238m + "]";
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b implements Serializable {

        /* renamed from: m, reason: collision with root package name */
        final Throwable f3239m;

        b(Throwable th) {
            this.f3239m = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return AbstractC2161b.c(this.f3239m, ((b) obj).f3239m);
            }
            return false;
        }

        public int hashCode() {
            return this.f3239m.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f3239m + "]";
        }
    }

    public static boolean e(Object obj, q qVar) {
        if (obj == COMPLETE) {
            qVar.b();
            return true;
        }
        if (obj instanceof b) {
            qVar.onError(((b) obj).f3239m);
            return true;
        }
        qVar.d(obj);
        return false;
    }

    public static boolean i(Object obj, q qVar) {
        if (obj == COMPLETE) {
            qVar.b();
            return true;
        }
        if (obj instanceof b) {
            qVar.onError(((b) obj).f3239m);
            return true;
        }
        if (obj instanceof a) {
            qVar.c(((a) obj).f3238m);
            return false;
        }
        qVar.d(obj);
        return false;
    }

    public static Object j() {
        return COMPLETE;
    }

    public static Object m(InterfaceC2005c interfaceC2005c) {
        return new a(interfaceC2005c);
    }

    public static Object n(Throwable th) {
        return new b(th);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }

    public static Object o(Object obj) {
        return obj;
    }
}
