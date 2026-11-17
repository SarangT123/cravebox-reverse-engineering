package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0603s;
import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0597l {

    /* renamed from: b, reason: collision with root package name */
    private static volatile C0597l f8508b;

    /* renamed from: c, reason: collision with root package name */
    static final C0597l f8509c = new C0597l(true);

    /* renamed from: a, reason: collision with root package name */
    private final Map f8510a = Collections.EMPTY_MAP;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.l$a */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final Object f8511a;

        /* renamed from: b, reason: collision with root package name */
        private final int f8512b;

        a(Object obj, int i6) {
            this.f8511a = obj;
            this.f8512b = i6;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f8511a == aVar.f8511a && this.f8512b == aVar.f8512b;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f8511a) * 65535) + this.f8512b;
        }
    }

    C0597l(boolean z6) {
    }

    public static C0597l b() {
        C0597l c0597lA;
        if (S.f8358d) {
            return f8509c;
        }
        C0597l c0597l = f8508b;
        if (c0597l != null) {
            return c0597l;
        }
        synchronized (C0597l.class) {
            try {
                c0597lA = f8508b;
                if (c0597lA == null) {
                    c0597lA = AbstractC0596k.a();
                    f8508b = c0597lA;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0597lA;
    }

    public AbstractC0603s.c a(H h6, int i6) {
        androidx.appcompat.app.y.a(this.f8510a.get(new a(h6, i6)));
        return null;
    }
}
