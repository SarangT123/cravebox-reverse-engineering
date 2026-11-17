package t5;

import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import l5.AbstractC1678e;
import o5.C0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f17420a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0 f17421b;

    static {
        r rVar = new r();
        f17420a = rVar;
        D.f("kotlinx.coroutines.fast.service.loader", true);
        f17421b = rVar.a();
    }

    private r() {
    }

    private final C0 a() {
        Object next;
        C0 c0E;
        try {
            List listH = AbstractC1678e.h(AbstractC1678e.a(ServiceLoader.load(q.class, q.class.getClassLoader()).iterator()));
            Iterator it = listH.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iC = ((q) next).c();
                    do {
                        Object next2 = it.next();
                        int iC2 = ((q) next2).c();
                        if (iC < iC2) {
                            next = next2;
                            iC = iC2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            q qVar = (q) next;
            if (qVar != null && (c0E = s.e(qVar, listH)) != null) {
                return c0E;
            }
            s.b(null, null, 3, null);
            return null;
        } catch (Throwable th) {
            s.b(th, null, 2, null);
            return null;
        }
    }
}
