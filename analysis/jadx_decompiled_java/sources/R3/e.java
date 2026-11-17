package R3;

import U3.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private T3.d f4235a = T3.d.f4524s;

    /* renamed from: b, reason: collision with root package name */
    private k f4236b = k.f4259m;

    /* renamed from: c, reason: collision with root package name */
    private c f4237c = b.f4193m;

    /* renamed from: d, reason: collision with root package name */
    private final Map f4238d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private final List f4239e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private final List f4240f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    private boolean f4241g = false;

    /* renamed from: h, reason: collision with root package name */
    private String f4242h = d.f4204z;

    /* renamed from: i, reason: collision with root package name */
    private int f4243i = 2;

    /* renamed from: j, reason: collision with root package name */
    private int f4244j = 2;

    /* renamed from: k, reason: collision with root package name */
    private boolean f4245k = false;

    /* renamed from: l, reason: collision with root package name */
    private boolean f4246l = false;

    /* renamed from: m, reason: collision with root package name */
    private boolean f4247m = true;

    /* renamed from: n, reason: collision with root package name */
    private boolean f4248n = false;

    /* renamed from: o, reason: collision with root package name */
    private boolean f4249o = false;

    /* renamed from: p, reason: collision with root package name */
    private boolean f4250p = false;

    /* renamed from: q, reason: collision with root package name */
    private boolean f4251q = true;

    /* renamed from: r, reason: collision with root package name */
    private n f4252r = d.f4202B;

    /* renamed from: s, reason: collision with root package name */
    private n f4253s = d.f4203C;

    /* renamed from: t, reason: collision with root package name */
    private final LinkedList f4254t = new LinkedList();

    private void a(String str, int i6, int i7, List list) {
        p pVarB;
        p pVarB2;
        boolean z6 = X3.d.f5462a;
        p pVarA = null;
        if (str != null && !str.trim().isEmpty()) {
            pVarB = d.b.f4667b.b(str);
            if (z6) {
                pVarA = X3.d.f5464c.b(str);
                pVarB2 = X3.d.f5463b.b(str);
            } else {
                pVarB2 = null;
            }
        } else {
            if (i6 == 2 || i7 == 2) {
                return;
            }
            p pVarA2 = d.b.f4667b.a(i6, i7);
            if (z6) {
                pVarA = X3.d.f5464c.a(i6, i7);
                p pVarA3 = X3.d.f5463b.a(i6, i7);
                pVarB = pVarA2;
                pVarB2 = pVarA3;
            } else {
                pVarB = pVarA2;
                pVarB2 = null;
            }
        }
        list.add(pVarB);
        if (z6) {
            list.add(pVarA);
            list.add(pVarB2);
        }
    }

    public d b() {
        ArrayList arrayList = new ArrayList(this.f4239e.size() + this.f4240f.size() + 3);
        arrayList.addAll(this.f4239e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f4240f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        a(this.f4242h, this.f4243i, this.f4244j, arrayList);
        return new d(this.f4235a, this.f4237c, new HashMap(this.f4238d), this.f4241g, this.f4245k, this.f4249o, this.f4247m, this.f4248n, this.f4250p, this.f4246l, this.f4251q, this.f4236b, this.f4242h, this.f4243i, this.f4244j, new ArrayList(this.f4239e), new ArrayList(this.f4240f), arrayList, this.f4252r, this.f4253s, new ArrayList(this.f4254t));
    }

    public e c() {
        this.f4247m = false;
        return this;
    }

    public e d() {
        this.f4241g = true;
        return this;
    }

    public e e(n nVar) {
        Objects.requireNonNull(nVar);
        this.f4252r = nVar;
        return this;
    }
}
