package D5;

import B5.d;
import B5.g;
import T4.AbstractC0390o;
import T4.E;
import g5.InterfaceC1490a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import z5.InterfaceC2163b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class t implements B5.d, c {

    /* renamed from: a, reason: collision with root package name */
    private final String f540a;

    /* renamed from: b, reason: collision with root package name */
    private final f f541b;

    /* renamed from: c, reason: collision with root package name */
    private final int f542c;

    /* renamed from: d, reason: collision with root package name */
    private int f543d;

    /* renamed from: e, reason: collision with root package name */
    private final String[] f544e;

    /* renamed from: f, reason: collision with root package name */
    private final List[] f545f;

    /* renamed from: g, reason: collision with root package name */
    private List f546g;

    /* renamed from: h, reason: collision with root package name */
    private final boolean[] f547h;

    /* renamed from: i, reason: collision with root package name */
    private Map f548i;

    /* renamed from: j, reason: collision with root package name */
    private final Lazy f549j;

    /* renamed from: k, reason: collision with root package name */
    private final Lazy f550k;

    /* renamed from: l, reason: collision with root package name */
    private final Lazy f551l;

    public t(String serialName, f fVar, int i6) {
        kotlin.jvm.internal.m.f(serialName, "serialName");
        this.f540a = serialName;
        this.f541b = fVar;
        this.f542c = i6;
        this.f543d = -1;
        String[] strArr = new String[i6];
        for (int i7 = 0; i7 < i6; i7++) {
            strArr[i7] = "[UNINITIALIZED]";
        }
        this.f544e = strArr;
        int i8 = this.f542c;
        this.f545f = new List[i8];
        this.f547h = new boolean[i8];
        this.f548i = E.g();
        S4.i iVar = S4.i.f4411n;
        this.f549j = S4.f.a(iVar, new InterfaceC1490a() { // from class: D5.q
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return t.r(this.f537m);
            }
        });
        this.f550k = S4.f.a(iVar, new InterfaceC1490a() { // from class: D5.r
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return t.w(this.f538m);
            }
        });
        this.f551l = S4.f.a(iVar, new InterfaceC1490a() { // from class: D5.s
            @Override // g5.InterfaceC1490a
            public final Object invoke() {
                return Integer.valueOf(t.o(this.f539m));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int o(t tVar) {
        return u.a(tVar, tVar.t());
    }

    private final Map q() {
        HashMap map = new HashMap();
        int length = this.f544e.length;
        for (int i6 = 0; i6 < length; i6++) {
            map.put(this.f544e[i6], Integer.valueOf(i6));
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC2163b[] r(t tVar) {
        InterfaceC2163b[] interfaceC2163bArrC;
        f fVar = tVar.f541b;
        return (fVar == null || (interfaceC2163bArrC = fVar.c()) == null) ? v.f552a : interfaceC2163bArrC;
    }

    private final InterfaceC2163b[] s() {
        return (InterfaceC2163b[]) this.f549j.getValue();
    }

    private final int u() {
        return ((Number) this.f551l.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence v(t tVar, int i6) {
        return tVar.g(i6) + ": " + tVar.i(i6).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final B5.d[] w(t tVar) {
        ArrayList arrayList;
        InterfaceC2163b[] interfaceC2163bArrB;
        f fVar = tVar.f541b;
        if (fVar == null || (interfaceC2163bArrB = fVar.b()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(interfaceC2163bArrB.length);
            for (InterfaceC2163b interfaceC2163b : interfaceC2163bArrB) {
                arrayList.add(interfaceC2163b.a());
            }
        }
        return n.b(arrayList);
    }

    @Override // B5.d
    public String a() {
        return this.f540a;
    }

    @Override // D5.c
    public Set b() {
        return this.f548i.keySet();
    }

    @Override // B5.d
    public boolean c() {
        return d.a.c(this);
    }

    @Override // B5.d
    public int d(String name) {
        kotlin.jvm.internal.m.f(name, "name");
        Integer num = (Integer) this.f548i.get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    @Override // B5.d
    public B5.f e() {
        return g.a.f202a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        B5.d dVar = (B5.d) obj;
        if (!kotlin.jvm.internal.m.b(a(), dVar.a()) || !Arrays.equals(t(), ((t) obj).t()) || f() != dVar.f()) {
            return false;
        }
        int iF = f();
        for (int i6 = 0; i6 < iF; i6++) {
            if (!kotlin.jvm.internal.m.b(i(i6).a(), dVar.i(i6).a()) || !kotlin.jvm.internal.m.b(i(i6).e(), dVar.i(i6).e())) {
                return false;
            }
        }
        return true;
    }

    @Override // B5.d
    public final int f() {
        return this.f542c;
    }

    @Override // B5.d
    public String g(int i6) {
        return this.f544e[i6];
    }

    @Override // B5.d
    public List getAnnotations() {
        List list = this.f546g;
        return list == null ? AbstractC0390o.i() : list;
    }

    @Override // B5.d
    public List h(int i6) {
        List list = this.f545f[i6];
        return list == null ? AbstractC0390o.i() : list;
    }

    public int hashCode() {
        return u();
    }

    @Override // B5.d
    public B5.d i(int i6) {
        return s()[i6].a();
    }

    @Override // B5.d
    public boolean isInline() {
        return d.a.b(this);
    }

    @Override // B5.d
    public boolean j(int i6) {
        return this.f547h[i6];
    }

    public final void p(String name, boolean z6) {
        kotlin.jvm.internal.m.f(name, "name");
        String[] strArr = this.f544e;
        int i6 = this.f543d + 1;
        this.f543d = i6;
        strArr[i6] = name;
        this.f547h[i6] = z6;
        this.f545f[i6] = null;
        if (i6 == this.f542c - 1) {
            this.f548i = q();
        }
    }

    public final B5.d[] t() {
        return (B5.d[]) this.f550k.getValue();
    }

    public String toString() {
        return AbstractC0390o.T(j5.d.l(0, this.f542c), ", ", a() + '(', ")", 0, null, new Function1() { // from class: D5.p
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return t.v(this.f536m, ((Integer) obj).intValue());
            }
        }, 24, null);
    }
}
