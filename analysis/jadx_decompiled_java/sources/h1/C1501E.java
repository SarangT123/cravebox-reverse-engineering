package h1;

import com.facebook.imagepipeline.memory.AshmemMemoryChunkPool;
import com.facebook.imagepipeline.memory.BufferMemoryChunkPool;
import com.facebook.imagepipeline.memory.NativeMemoryChunkPool;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.lang.reflect.InvocationTargetException;
import q0.AbstractC1825k;
import r0.AbstractC1855a;
import t0.InterfaceC1925a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h1.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1501E {

    /* renamed from: a, reason: collision with root package name */
    private final C1499C f15454a;

    /* renamed from: b, reason: collision with root package name */
    private com.facebook.imagepipeline.memory.d f15455b;

    /* renamed from: c, reason: collision with root package name */
    private InterfaceC1512i f15456c;

    /* renamed from: d, reason: collision with root package name */
    private com.facebook.imagepipeline.memory.d f15457d;

    /* renamed from: e, reason: collision with root package name */
    private com.facebook.imagepipeline.memory.d f15458e;

    /* renamed from: f, reason: collision with root package name */
    private t0.h f15459f;

    /* renamed from: g, reason: collision with root package name */
    private t0.k f15460g;

    /* renamed from: h, reason: collision with root package name */
    private InterfaceC1925a f15461h;

    public C1501E(C1499C c1499c) {
        this.f15454a = (C1499C) AbstractC1825k.g(c1499c);
    }

    private com.facebook.imagepipeline.memory.d a() {
        if (this.f15455b == null) {
            try {
                this.f15455b = (com.facebook.imagepipeline.memory.d) AshmemMemoryChunkPool.class.getConstructor(t0.d.class, C1502F.class, InterfaceC1503G.class).newInstance(this.f15454a.i(), this.f15454a.g(), this.f15454a.h());
            } catch (ClassNotFoundException unused) {
                this.f15455b = null;
            } catch (IllegalAccessException unused2) {
                this.f15455b = null;
            } catch (InstantiationException unused3) {
                this.f15455b = null;
            } catch (NoSuchMethodException unused4) {
                this.f15455b = null;
            } catch (InvocationTargetException unused5) {
                this.f15455b = null;
            }
        }
        return this.f15455b;
    }

    private com.facebook.imagepipeline.memory.d e(int i6) {
        if (i6 == 0) {
            return f();
        }
        if (i6 == 1) {
            return c();
        }
        if (i6 == 2) {
            return a();
        }
        throw new IllegalArgumentException("Invalid MemoryChunkType");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public h1.InterfaceC1512i b() {
        /*
            r5 = this;
            h1.i r0 = r5.f15456c
            if (r0 != 0) goto Lb1
            h1.C r0 = r5.f15454a
            java.lang.String r0 = r0.e()
            int r1 = r0.hashCode()
            switch(r1) {
                case -1868884870: goto L6c;
                case -1106578487: goto L65;
                case -404562712: goto L35;
                case -402149703: goto L24;
                case 95945896: goto L13;
                default: goto L11;
            }
        L11:
            goto L92
        L13:
            java.lang.String r1 = "dummy"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L92
            h1.r r0 = new h1.r
            r0.<init>()
            r5.f15456c = r0
            goto Lb1
        L24:
            java.lang.String r1 = "dummy_with_tracking"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L92
            h1.s r0 = new h1.s
            r0.<init>()
            r5.f15456c = r0
            goto Lb1
        L35:
            java.lang.String r1 = "experimental"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L92
            h1.u r0 = new h1.u
            h1.C r1 = r5.f15454a
            int r1 = r1.b()
            h1.C r2 = r5.f15454a
            int r2 = r2.a()
            h1.A r3 = h1.C1497A.h()
            h1.C r4 = r5.f15454a
            boolean r4 = r4.m()
            if (r4 == 0) goto L5e
            h1.C r4 = r5.f15454a
            t0.d r4 = r4.i()
            goto L5f
        L5e:
            r4 = 0
        L5f:
            r0.<init>(r1, r2, r3, r4)
            r5.f15456c = r0
            goto Lb1
        L65:
            java.lang.String r1 = "legacy"
            boolean r0 = r0.equals(r1)
            goto L92
        L6c:
            java.lang.String r1 = "legacy_default_params"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L92
            com.facebook.imagepipeline.memory.b r0 = new com.facebook.imagepipeline.memory.b
            h1.C r1 = r5.f15454a
            t0.d r1 = r1.i()
            h1.F r2 = h1.n.a()
            h1.C r3 = r5.f15454a
            h1.G r3 = r3.d()
            h1.C r4 = r5.f15454a
            boolean r4 = r4.l()
            r0.<init>(r1, r2, r3, r4)
            r5.f15456c = r0
            goto Lb1
        L92:
            com.facebook.imagepipeline.memory.b r0 = new com.facebook.imagepipeline.memory.b
            h1.C r1 = r5.f15454a
            t0.d r1 = r1.i()
            h1.C r2 = r5.f15454a
            h1.F r2 = r2.c()
            h1.C r3 = r5.f15454a
            h1.G r3 = r3.d()
            h1.C r4 = r5.f15454a
            boolean r4 = r4.l()
            r0.<init>(r1, r2, r3, r4)
            r5.f15456c = r0
        Lb1:
            h1.i r0 = r5.f15456c
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.C1501E.b():h1.i");
    }

    public com.facebook.imagepipeline.memory.d c() {
        if (this.f15457d == null) {
            try {
                this.f15457d = (com.facebook.imagepipeline.memory.d) BufferMemoryChunkPool.class.getConstructor(t0.d.class, C1502F.class, InterfaceC1503G.class).newInstance(this.f15454a.i(), this.f15454a.g(), this.f15454a.h());
            } catch (ClassNotFoundException unused) {
                this.f15457d = null;
            } catch (IllegalAccessException unused2) {
                this.f15457d = null;
            } catch (InstantiationException unused3) {
                this.f15457d = null;
            } catch (NoSuchMethodException unused4) {
                this.f15457d = null;
            } catch (InvocationTargetException unused5) {
                this.f15457d = null;
            }
        }
        return this.f15457d;
    }

    public int d() {
        return this.f15454a.f().f15468g;
    }

    public com.facebook.imagepipeline.memory.d f() {
        if (this.f15458e == null) {
            try {
                this.f15458e = (com.facebook.imagepipeline.memory.d) NativeMemoryChunkPool.class.getConstructor(t0.d.class, C1502F.class, InterfaceC1503G.class).newInstance(this.f15454a.i(), this.f15454a.g(), this.f15454a.h());
            } catch (ClassNotFoundException e6) {
                AbstractC1855a.n("PoolFactory", PointerEventHelper.POINTER_TYPE_UNKNOWN, e6);
                this.f15458e = null;
            } catch (IllegalAccessException e7) {
                AbstractC1855a.n("PoolFactory", PointerEventHelper.POINTER_TYPE_UNKNOWN, e7);
                this.f15458e = null;
            } catch (InstantiationException e8) {
                AbstractC1855a.n("PoolFactory", PointerEventHelper.POINTER_TYPE_UNKNOWN, e8);
                this.f15458e = null;
            } catch (NoSuchMethodException e9) {
                AbstractC1855a.n("PoolFactory", PointerEventHelper.POINTER_TYPE_UNKNOWN, e9);
                this.f15458e = null;
            } catch (InvocationTargetException e10) {
                AbstractC1855a.n("PoolFactory", PointerEventHelper.POINTER_TYPE_UNKNOWN, e10);
                this.f15458e = null;
            }
        }
        return this.f15458e;
    }

    public t0.h g(int i6) {
        if (this.f15459f == null) {
            com.facebook.imagepipeline.memory.d dVarE = e(i6);
            AbstractC1825k.h(dVarE, "failed to get pool for chunk type: " + i6);
            this.f15459f = new z(dVarE, h());
        }
        return this.f15459f;
    }

    public t0.k h() {
        if (this.f15460g == null) {
            this.f15460g = new t0.k(i());
        }
        return this.f15460g;
    }

    public InterfaceC1925a i() {
        if (this.f15461h == null) {
            this.f15461h = new com.facebook.imagepipeline.memory.c(this.f15454a.i(), this.f15454a.j(), this.f15454a.k());
        }
        return this.f15461h;
    }
}
