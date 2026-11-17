package M4;

import x4.InterfaceC2055g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    final int f3227a;

    /* renamed from: b, reason: collision with root package name */
    final Object[] f3228b;

    /* renamed from: c, reason: collision with root package name */
    Object[] f3229c;

    /* renamed from: d, reason: collision with root package name */
    int f3230d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: M4.a$a, reason: collision with other inner class name */
    public interface InterfaceC0068a extends InterfaceC2055g {
        @Override // x4.InterfaceC2055g
        boolean test(Object obj);
    }

    public a(int i6) {
        this.f3227a = i6;
        Object[] objArr = new Object[i6 + 1];
        this.f3228b = objArr;
        this.f3229c = objArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0019, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(u4.q r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f3228b
            int r1 = r4.f3227a
        L4:
            r2 = 0
            if (r0 == 0) goto L1e
        L7:
            if (r2 >= r1) goto L19
            r3 = r0[r2]
            if (r3 != 0) goto Le
            goto L19
        Le:
            boolean r3 = M4.h.i(r3, r5)
            if (r3 == 0) goto L16
            r5 = 1
            return r5
        L16:
            int r2 = r2 + 1
            goto L7
        L19:
            r0 = r0[r1]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L4
        L1e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.a.a(u4.q):boolean");
    }

    public void b(Object obj) {
        int i6 = this.f3227a;
        int i7 = this.f3230d;
        if (i7 == i6) {
            Object[] objArr = new Object[i6 + 1];
            this.f3229c[i6] = objArr;
            this.f3229c = objArr;
            i7 = 0;
        }
        this.f3229c[i7] = obj;
        this.f3230d = i7 + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0018, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void c(M4.a.InterfaceC0068a r5) {
        /*
            r4 = this;
            java.lang.Object[] r0 = r4.f3228b
            int r1 = r4.f3227a
        L4:
            if (r0 == 0) goto L1d
            r2 = 0
        L7:
            if (r2 >= r1) goto L18
            r3 = r0[r2]
            if (r3 != 0) goto Le
            goto L18
        Le:
            boolean r3 = r5.test(r3)
            if (r3 == 0) goto L15
            goto L1d
        L15:
            int r2 = r2 + 1
            goto L7
        L18:
            r0 = r0[r1]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L4
        L1d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: M4.a.c(M4.a$a):void");
    }

    public void d(Object obj) {
        this.f3228b[0] = obj;
    }
}
