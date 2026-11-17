package E3;

import E3.InterfaceC0313y;
import android.content.Context;
import android.os.Process;
import g5.InterfaceC1490a;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class C implements InterfaceC0313y {

    /* renamed from: a, reason: collision with root package name */
    private final Context f643a;

    /* renamed from: b, reason: collision with root package name */
    private final Lazy f644b;

    /* renamed from: c, reason: collision with root package name */
    private final int f645c;

    /* renamed from: d, reason: collision with root package name */
    private final Lazy f646d;

    /* renamed from: e, reason: collision with root package name */
    private final Lazy f647e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f648f;

    public C(Context appContext, final b0 uuidGenerator) {
        kotlin.jvm.internal.m.f(appContext, "appContext");
        kotlin.jvm.internal.m.f(uuidGenerator, "uuidGenerator");
        this.f643a = appContext;
        this.f644b = S4.f.b(new InterfaceC1490a() { // from class: E3.z
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return C.p(this.f867m);
            }
        });
        this.f645c = Process.myPid();
        this.f646d = S4.f.b(new InterfaceC1490a() { // from class: E3.A
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return C.q(uuidGenerator);
            }
        });
        this.f647e = S4.f.b(new InterfaceC1490a() { // from class: E3.B
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return C.o(this.f642m);
            }
        });
    }

    private final List j() {
        return F.f655a.a(this.f643a);
    }

    private final E l() {
        return (E) this.f647e.getValue();
    }

    private final boolean n(E e6, C0312x c0312x) {
        return kotlin.jvm.internal.m.b(c(), e6.c()) ? (e6.b() == c0312x.a() && kotlin.jvm.internal.m.b(m(), c0312x.b())) ? false : true : e6.b() != c0312x.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final E o(C c6) {
        return F.f655a.b(c6.f643a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String p(C c6) {
        return c6.l().c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String q(b0 b0Var) {
        String string = b0Var.next().toString();
        kotlin.jvm.internal.m.e(string, "toString(...)");
        return string;
    }

    @Override // E3.InterfaceC0313y
    public void a() {
        this.f648f = true;
    }

    @Override // E3.InterfaceC0313y
    public boolean b(Map processDataMap) {
        kotlin.jvm.internal.m.f(processDataMap, "processDataMap");
        if (this.f648f) {
            return false;
        }
        List<E> listJ = j();
        ArrayList arrayList = new ArrayList();
        for (E e6 : listJ) {
            C0312x c0312x = (C0312x) processDataMap.get(e6.c());
            S4.j jVar = c0312x != null ? new S4.j(e6, c0312x) : null;
            if (jVar != null) {
                arrayList.add(jVar);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            S4.j jVar2 = (S4.j) obj;
            if (!n((E) jVar2.a(), (C0312x) jVar2.b())) {
                return false;
            }
        }
        return true;
    }

    @Override // E3.InterfaceC0313y
    public String c() {
        return (String) this.f644b.getValue();
    }

    @Override // E3.InterfaceC0313y
    public boolean d(Map processDataMap) {
        kotlin.jvm.internal.m.f(processDataMap, "processDataMap");
        C0312x c0312x = (C0312x) processDataMap.get(c());
        return (c0312x != null && c0312x.a() == k() && kotlin.jvm.internal.m.b(c0312x.b(), m())) ? false : true;
    }

    @Override // E3.InterfaceC0313y
    public Map e() {
        return InterfaceC0313y.a.a(this);
    }

    @Override // E3.InterfaceC0313y
    public Map f(Map map) {
        Map mapT;
        if (map != null && (mapT = T4.E.t(map)) != null) {
            mapT.put(c(), new C0312x(Process.myPid(), m()));
            Map mapR = T4.E.r(mapT);
            if (mapR != null) {
                return mapR;
            }
        }
        return T4.E.e(S4.o.a(c(), new C0312x(Process.myPid(), m())));
    }

    public int k() {
        return this.f645c;
    }

    public String m() {
        return (String) this.f646d.getValue();
    }
}
