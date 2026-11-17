package d0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class e0 {

    /* renamed from: a, reason: collision with root package name */
    private String f14871a;

    /* renamed from: b, reason: collision with root package name */
    private String f14872b;

    /* renamed from: c, reason: collision with root package name */
    private Integer f14873c;

    /* renamed from: d, reason: collision with root package name */
    private Integer f14874d;

    /* renamed from: e, reason: collision with root package name */
    private List f14875e;

    public e0(String str, String str2) {
        this.f14871a = str;
        this.f14872b = str2;
    }

    public String a() {
        return this.f14871a;
    }

    public Integer b() {
        return this.f14874d;
    }

    public String c() {
        return this.f14872b;
    }

    public Integer d() {
        return this.f14873c;
    }

    public k0 e(UUID uuid) {
        List<k0> list = this.f14875e;
        if (list == null) {
            return null;
        }
        for (k0 k0Var : list) {
            if (uuid.equals(k0Var.e())) {
                return k0Var;
            }
        }
        return null;
    }

    public List f() {
        return this.f14875e;
    }

    public List g() {
        if (this.f14875e == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f14875e.iterator();
        while (it.hasNext()) {
            arrayList.add(((k0) it.next()).e());
        }
        return arrayList;
    }

    public void h(Integer num) {
        this.f14874d = num;
    }

    public void i(Integer num) {
        this.f14873c = num;
    }

    public void j(List list) {
        this.f14875e = list;
    }
}
