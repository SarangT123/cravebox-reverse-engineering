package J3;

import x4.InterfaceC2055g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class a {

    /* renamed from: a, reason: collision with root package name */
    private final int f2642a;

    /* renamed from: b, reason: collision with root package name */
    private final Object[] f2643b;

    /* renamed from: c, reason: collision with root package name */
    private Object[] f2644c;

    /* renamed from: d, reason: collision with root package name */
    private int f2645d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: J3.a$a, reason: collision with other inner class name */
    public interface InterfaceC0058a extends InterfaceC2055g {
        @Override // x4.InterfaceC2055g
        boolean test(Object obj);
    }

    a(int i6) {
        this.f2642a = i6;
        Object[] objArr = new Object[i6 + 1];
        this.f2643b = objArr;
        this.f2644c = objArr;
    }

    void a(d dVar) {
        int i6 = this.f2642a;
        for (Object[] objArr = this.f2643b; objArr != null; objArr = objArr[i6]) {
            for (int i7 = 0; i7 < i6; i7++) {
                Object obj = objArr[i7];
                if (obj == null) {
                    break;
                }
                dVar.accept(obj);
            }
        }
    }

    void b(Object obj) {
        int i6 = this.f2642a;
        int i7 = this.f2645d;
        if (i7 == i6) {
            Object[] objArr = new Object[i6 + 1];
            this.f2644c[i6] = objArr;
            this.f2644c = objArr;
            i7 = 0;
        }
        this.f2644c[i7] = obj;
        this.f2645d = i7 + 1;
    }

    void c(InterfaceC0058a interfaceC0058a) {
        int i6;
        int i7 = this.f2642a;
        for (Object[] objArr = this.f2643b; objArr != null; objArr = objArr[i7]) {
            while (i6 < i7) {
                Object obj = objArr[i6];
                i6 = (obj == null || interfaceC0058a.test(obj)) ? 0 : i6 + 1;
            }
        }
    }
}
