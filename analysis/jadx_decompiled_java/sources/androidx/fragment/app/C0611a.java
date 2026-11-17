package androidx.fragment.app;

import android.util.Log;
import androidx.fragment.app.F;
import androidx.fragment.app.x;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import java.io.PrintWriter;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.fragment.app.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0611a extends F implements x.l {

    /* renamed from: t, reason: collision with root package name */
    final x f8907t;

    /* renamed from: u, reason: collision with root package name */
    boolean f8908u;

    /* renamed from: v, reason: collision with root package name */
    int f8909v;

    /* renamed from: w, reason: collision with root package name */
    boolean f8910w;

    C0611a(x xVar) {
        super(xVar.s0(), xVar.u0() != null ? xVar.u0().f().getClassLoader() : null);
        this.f8909v = -1;
        this.f8910w = false;
        this.f8907t = xVar;
    }

    @Override // androidx.fragment.app.x.l
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        if (x.H0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f8786i) {
            return true;
        }
        this.f8907t.i(this);
        return true;
    }

    @Override // androidx.fragment.app.F
    public int f() {
        return o(false);
    }

    @Override // androidx.fragment.app.F
    public int g() {
        return o(true);
    }

    @Override // androidx.fragment.app.F
    public void h() {
        j();
        this.f8907t.c0(this, false);
    }

    @Override // androidx.fragment.app.F
    public void i() {
        j();
        this.f8907t.c0(this, true);
    }

    @Override // androidx.fragment.app.F
    void k(int i6, Fragment fragment, String str, int i7) {
        super.k(i6, fragment, str, i7);
        fragment.mFragmentManager = this.f8907t;
    }

    @Override // androidx.fragment.app.F
    public F l(Fragment fragment) {
        x xVar = fragment.mFragmentManager;
        if (xVar == null || xVar == this.f8907t) {
            return super.l(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    void n(int i6) {
        if (this.f8786i) {
            if (x.H0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i6);
            }
            int size = this.f8780c.size();
            for (int i7 = 0; i7 < size; i7++) {
                F.a aVar = (F.a) this.f8780c.get(i7);
                Fragment fragment = aVar.f8798b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i6;
                    if (x.H0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f8798b + " to " + aVar.f8798b.mBackStackNesting);
                    }
                }
            }
        }
    }

    int o(boolean z6) {
        if (this.f8908u) {
            throw new IllegalStateException("commit already called");
        }
        if (x.H0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new K("FragmentManager"));
            p("  ", printWriter);
            printWriter.close();
        }
        this.f8908u = true;
        if (this.f8786i) {
            this.f8909v = this.f8907t.m();
        } else {
            this.f8909v = -1;
        }
        this.f8907t.Z(this, z6);
        return this.f8909v;
    }

    public void p(String str, PrintWriter printWriter) {
        q(str, printWriter, true);
    }

    public void q(String str, PrintWriter printWriter, boolean z6) {
        String str2;
        if (z6) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f8788k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f8909v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f8908u);
            if (this.f8785h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f8785h));
            }
            if (this.f8781d != 0 || this.f8782e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f8781d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f8782e));
            }
            if (this.f8783f != 0 || this.f8784g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f8783f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f8784g));
            }
            if (this.f8789l != 0 || this.f8790m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f8789l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f8790m);
            }
            if (this.f8791n != 0 || this.f8792o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f8791n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f8792o);
            }
        }
        if (this.f8780c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f8780c.size();
        for (int i6 = 0; i6 < size; i6++) {
            F.a aVar = (F.a) this.f8780c.get(i6);
            switch (aVar.f8797a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f8797a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i6);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f8798b);
            if (z6) {
                if (aVar.f8800d != 0 || aVar.f8801e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f8800d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f8801e));
                }
                if (aVar.f8802f != 0 || aVar.f8803g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f8802f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f8803g));
                }
            }
        }
    }

    void r() {
        int size = this.f8780c.size();
        for (int i6 = 0; i6 < size; i6++) {
            F.a aVar = (F.a) this.f8780c.get(i6);
            Fragment fragment = aVar.f8798b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f8910w;
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f8785h);
                fragment.setSharedElementNames(this.f8793p, this.f8794q);
            }
            switch (aVar.f8797a) {
                case 1:
                    fragment.setAnimations(aVar.f8800d, aVar.f8801e, aVar.f8802f, aVar.f8803g);
                    this.f8907t.j1(fragment, false);
                    this.f8907t.j(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f8797a);
                case 3:
                    fragment.setAnimations(aVar.f8800d, aVar.f8801e, aVar.f8802f, aVar.f8803g);
                    this.f8907t.b1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f8800d, aVar.f8801e, aVar.f8802f, aVar.f8803g);
                    this.f8907t.E0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f8800d, aVar.f8801e, aVar.f8802f, aVar.f8803g);
                    this.f8907t.j1(fragment, false);
                    this.f8907t.n1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f8800d, aVar.f8801e, aVar.f8802f, aVar.f8803g);
                    this.f8907t.x(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f8800d, aVar.f8801e, aVar.f8802f, aVar.f8803g);
                    this.f8907t.j1(fragment, false);
                    this.f8907t.o(fragment);
                    break;
                case 8:
                    this.f8907t.l1(fragment);
                    break;
                case 9:
                    this.f8907t.l1(null);
                    break;
                case 10:
                    this.f8907t.k1(fragment, aVar.f8805i);
                    break;
            }
        }
    }

    void s() {
        for (int size = this.f8780c.size() - 1; size >= 0; size--) {
            F.a aVar = (F.a) this.f8780c.get(size);
            Fragment fragment = aVar.f8798b;
            if (fragment != null) {
                fragment.mBeingSaved = this.f8910w;
                fragment.setPopDirection(true);
                fragment.setNextTransition(x.g1(this.f8785h));
                fragment.setSharedElementNames(this.f8794q, this.f8793p);
            }
            switch (aVar.f8797a) {
                case 1:
                    fragment.setAnimations(aVar.f8800d, aVar.f8801e, aVar.f8802f, aVar.f8803g);
                    this.f8907t.j1(fragment, true);
                    this.f8907t.b1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f8797a);
                case 3:
                    fragment.setAnimations(aVar.f8800d, aVar.f8801e, aVar.f8802f, aVar.f8803g);
                    this.f8907t.j(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.f8800d, aVar.f8801e, aVar.f8802f, aVar.f8803g);
                    this.f8907t.n1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.f8800d, aVar.f8801e, aVar.f8802f, aVar.f8803g);
                    this.f8907t.j1(fragment, true);
                    this.f8907t.E0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.f8800d, aVar.f8801e, aVar.f8802f, aVar.f8803g);
                    this.f8907t.o(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.f8800d, aVar.f8801e, aVar.f8802f, aVar.f8803g);
                    this.f8907t.j1(fragment, true);
                    this.f8907t.x(fragment);
                    break;
                case 8:
                    this.f8907t.l1(null);
                    break;
                case 9:
                    this.f8907t.l1(fragment);
                    break;
                case 10:
                    this.f8907t.k1(fragment, aVar.f8804h);
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    androidx.fragment.app.Fragment t(java.util.ArrayList r17, androidx.fragment.app.Fragment r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r18
            r4 = 0
        L7:
            java.util.ArrayList r5 = r0.f8780c
            int r5 = r5.size()
            if (r4 >= r5) goto Lbe
            java.util.ArrayList r5 = r0.f8780c
            java.lang.Object r5 = r5.get(r4)
            androidx.fragment.app.F$a r5 = (androidx.fragment.app.F.a) r5
            int r6 = r5.f8797a
            r7 = 1
            if (r6 == r7) goto Lb6
            r8 = 2
            r9 = 0
            r10 = 3
            r11 = 9
            if (r6 == r8) goto L5a
            if (r6 == r10) goto L43
            r8 = 6
            if (r6 == r8) goto L43
            r8 = 7
            if (r6 == r8) goto Lb6
            r8 = 8
            if (r6 == r8) goto L31
            goto Lbb
        L31:
            java.util.ArrayList r6 = r0.f8780c
            androidx.fragment.app.F$a r8 = new androidx.fragment.app.F$a
            r8.<init>(r11, r3, r7)
            r6.add(r4, r8)
            r5.f8799c = r7
            int r4 = r4 + 1
            androidx.fragment.app.Fragment r3 = r5.f8798b
            goto Lbb
        L43:
            androidx.fragment.app.Fragment r6 = r5.f8798b
            r1.remove(r6)
            androidx.fragment.app.Fragment r5 = r5.f8798b
            if (r5 != r3) goto Lbb
            java.util.ArrayList r3 = r0.f8780c
            androidx.fragment.app.F$a r6 = new androidx.fragment.app.F$a
            r6.<init>(r11, r5)
            r3.add(r4, r6)
            int r4 = r4 + 1
            r3 = r9
            goto Lbb
        L5a:
            androidx.fragment.app.Fragment r6 = r5.f8798b
            int r8 = r6.mContainerId
            int r12 = r1.size()
            int r12 = r12 - r7
            r13 = 0
        L64:
            if (r12 < 0) goto La4
            java.lang.Object r14 = r1.get(r12)
            androidx.fragment.app.Fragment r14 = (androidx.fragment.app.Fragment) r14
            int r15 = r14.mContainerId
            if (r15 != r8) goto La1
            if (r14 != r6) goto L74
            r13 = r7
            goto La1
        L74:
            if (r14 != r3) goto L83
            java.util.ArrayList r3 = r0.f8780c
            androidx.fragment.app.F$a r15 = new androidx.fragment.app.F$a
            r15.<init>(r11, r14, r7)
            r3.add(r4, r15)
            int r4 = r4 + 1
            r3 = r9
        L83:
            androidx.fragment.app.F$a r15 = new androidx.fragment.app.F$a
            r15.<init>(r10, r14, r7)
            int r2 = r5.f8800d
            r15.f8800d = r2
            int r2 = r5.f8802f
            r15.f8802f = r2
            int r2 = r5.f8801e
            r15.f8801e = r2
            int r2 = r5.f8803g
            r15.f8803g = r2
            java.util.ArrayList r2 = r0.f8780c
            r2.add(r4, r15)
            r1.remove(r14)
            int r4 = r4 + r7
        La1:
            int r12 = r12 + (-1)
            goto L64
        La4:
            if (r13 == 0) goto Lae
            java.util.ArrayList r2 = r0.f8780c
            r2.remove(r4)
            int r4 = r4 + (-1)
            goto Lbb
        Lae:
            r5.f8797a = r7
            r5.f8799c = r7
            r1.add(r6)
            goto Lbb
        Lb6:
            androidx.fragment.app.Fragment r2 = r5.f8798b
            r1.add(r2)
        Lbb:
            int r4 = r4 + r7
            goto L7
        Lbe:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0611a.t(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f8909v >= 0) {
            sb.append(" #");
            sb.append(this.f8909v);
        }
        if (this.f8788k != null) {
            sb.append(" ");
            sb.append(this.f8788k);
        }
        sb.append("}");
        return sb.toString();
    }

    public String u() {
        return this.f8788k;
    }

    public void v() {
        if (this.f8796s != null) {
            for (int i6 = 0; i6 < this.f8796s.size(); i6++) {
                ((Runnable) this.f8796s.get(i6)).run();
            }
            this.f8796s = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    androidx.fragment.app.Fragment w(java.util.ArrayList r6, androidx.fragment.app.Fragment r7) {
        /*
            r5 = this;
            java.util.ArrayList r0 = r5.f8780c
            int r0 = r0.size()
            r1 = 1
            int r0 = r0 - r1
        L8:
            if (r0 < 0) goto L35
            java.util.ArrayList r2 = r5.f8780c
            java.lang.Object r2 = r2.get(r0)
            androidx.fragment.app.F$a r2 = (androidx.fragment.app.F.a) r2
            int r3 = r2.f8797a
            if (r3 == r1) goto L2d
            r4 = 3
            if (r3 == r4) goto L27
            switch(r3) {
                case 6: goto L27;
                case 7: goto L2d;
                case 8: goto L25;
                case 9: goto L22;
                case 10: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L32
        L1d:
            androidx.lifecycle.g$b r3 = r2.f8804h
            r2.f8805i = r3
            goto L32
        L22:
            androidx.fragment.app.Fragment r7 = r2.f8798b
            goto L32
        L25:
            r7 = 0
            goto L32
        L27:
            androidx.fragment.app.Fragment r2 = r2.f8798b
            r6.add(r2)
            goto L32
        L2d:
            androidx.fragment.app.Fragment r2 = r2.f8798b
            r6.remove(r2)
        L32:
            int r0 = r0 + (-1)
            goto L8
        L35:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C0611a.w(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }
}
