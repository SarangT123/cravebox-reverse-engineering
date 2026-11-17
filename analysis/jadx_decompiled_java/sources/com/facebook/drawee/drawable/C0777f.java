package com.facebook.drawee.drawable;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import java.util.Arrays;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.facebook.drawee.drawable.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0777f extends AbstractC0772a {

    /* renamed from: A, reason: collision with root package name */
    long f9898A;

    /* renamed from: B, reason: collision with root package name */
    int[] f9899B;

    /* renamed from: C, reason: collision with root package name */
    int[] f9900C;

    /* renamed from: D, reason: collision with root package name */
    int f9901D;

    /* renamed from: E, reason: collision with root package name */
    boolean[] f9902E;

    /* renamed from: F, reason: collision with root package name */
    int f9903F;

    /* renamed from: G, reason: collision with root package name */
    private Q0.m f9904G;

    /* renamed from: H, reason: collision with root package name */
    private boolean f9905H;

    /* renamed from: I, reason: collision with root package name */
    private boolean f9906I;

    /* renamed from: J, reason: collision with root package name */
    private boolean f9907J;

    /* renamed from: u, reason: collision with root package name */
    private final Drawable[] f9908u;

    /* renamed from: v, reason: collision with root package name */
    private final boolean f9909v;

    /* renamed from: w, reason: collision with root package name */
    private final int f9910w;

    /* renamed from: x, reason: collision with root package name */
    private final int f9911x;

    /* renamed from: y, reason: collision with root package name */
    int f9912y;

    /* renamed from: z, reason: collision with root package name */
    int f9913z;

    public C0777f(Drawable[] drawableArr, boolean z6, int i6) {
        super(drawableArr);
        this.f9907J = true;
        AbstractC1825k.j(drawableArr.length >= 1, "At least one layer required!");
        this.f9908u = drawableArr;
        this.f9899B = new int[drawableArr.length];
        this.f9900C = new int[drawableArr.length];
        this.f9901D = 255;
        this.f9902E = new boolean[drawableArr.length];
        this.f9903F = 0;
        this.f9909v = z6;
        this.f9910w = z6 ? 255 : 0;
        this.f9911x = i6;
        q();
    }

    private void g(Canvas canvas, Drawable drawable, int i6) {
        if (drawable == null || i6 <= 0) {
            return;
        }
        this.f9903F++;
        if (this.f9907J) {
            drawable.mutate();
        }
        drawable.setAlpha(i6);
        this.f9903F--;
        drawable.draw(canvas);
    }

    private void n() {
        if (this.f9905H) {
            this.f9905H = false;
            Q0.m mVar = this.f9904G;
            if (mVar != null) {
                mVar.c();
            }
        }
    }

    private void o() {
        int i6;
        if (!this.f9905H && (i6 = this.f9911x) >= 0) {
            boolean[] zArr = this.f9902E;
            if (i6 < zArr.length && zArr[i6]) {
                this.f9905H = true;
                Q0.m mVar = this.f9904G;
                if (mVar != null) {
                    mVar.a();
                }
            }
        }
    }

    private void p() {
        if (this.f9906I && this.f9912y == 2 && this.f9902E[this.f9911x]) {
            Q0.m mVar = this.f9904G;
            if (mVar != null) {
                mVar.b();
            }
            this.f9906I = false;
        }
    }

    private void q() {
        this.f9912y = 2;
        Arrays.fill(this.f9899B, this.f9910w);
        this.f9899B[0] = 255;
        Arrays.fill(this.f9900C, this.f9910w);
        this.f9900C[0] = 255;
        Arrays.fill(this.f9902E, this.f9909v);
        this.f9902E[0] = true;
    }

    private boolean s(float f6) {
        boolean z6 = true;
        for (int i6 = 0; i6 < this.f9908u.length; i6++) {
            boolean z7 = this.f9902E[i6];
            int i7 = z7 ? 1 : -1;
            int[] iArr = this.f9900C;
            int i8 = (int) (this.f9899B[i6] + (i7 * 255 * f6));
            iArr[i6] = i8;
            if (i8 < 0) {
                iArr[i6] = 0;
            }
            if (iArr[i6] > 255) {
                iArr[i6] = 255;
            }
            if (z7 && iArr[i6] < 255) {
                z6 = false;
            }
            if (!z7 && iArr[i6] > 0) {
                z6 = false;
            }
        }
        return z6;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0057 A[LOOP:0: B:25:0x0052->B:27:0x0057, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072 A[EDGE_INSN: B:33:0x0072->B:28:0x0072 BREAK  A[LOOP:0: B:25:0x0052->B:27:0x0057], SYNTHETIC] */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void draw(android.graphics.Canvas r9) {
        /*
            r8 = this;
            int r0 = r8.f9912y
            r1 = 2
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L2c
            if (r0 == r3) goto La
            goto L52
        La:
            int r0 = r8.f9913z
            if (r0 <= 0) goto L10
            r0 = r3
            goto L11
        L10:
            r0 = r2
        L11:
            q0.AbstractC1825k.i(r0)
            long r4 = r8.m()
            long r6 = r8.f9898A
            long r4 = r4 - r6
            float r0 = (float) r4
            int r4 = r8.f9913z
            float r4 = (float) r4
            float r0 = r0 / r4
            boolean r0 = r8.s(r0)
            if (r0 == 0) goto L27
            goto L28
        L27:
            r1 = r3
        L28:
            r8.f9912y = r1
        L2a:
            r3 = r0
            goto L52
        L2c:
            int[] r0 = r8.f9900C
            int[] r4 = r8.f9899B
            android.graphics.drawable.Drawable[] r5 = r8.f9908u
            int r5 = r5.length
            java.lang.System.arraycopy(r0, r2, r4, r2, r5)
            long r4 = r8.m()
            r8.f9898A = r4
            int r0 = r8.f9913z
            if (r0 != 0) goto L43
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L44
        L43:
            r0 = 0
        L44:
            boolean r0 = r8.s(r0)
            r8.o()
            if (r0 == 0) goto L4e
            goto L4f
        L4e:
            r1 = r3
        L4f:
            r8.f9912y = r1
            goto L2a
        L52:
            android.graphics.drawable.Drawable[] r0 = r8.f9908u
            int r1 = r0.length
            if (r2 >= r1) goto L72
            r0 = r0[r2]
            int[] r1 = r8.f9900C
            r1 = r1[r2]
            int r4 = r8.f9901D
            int r1 = r1 * r4
            double r4 = (double) r1
            r6 = 4643176031446892544(0x406fe00000000000, double:255.0)
            double r4 = r4 / r6
            double r4 = java.lang.Math.ceil(r4)
            int r1 = (int) r4
            r8.g(r9, r0, r1)
            int r2 = r2 + 1
            goto L52
        L72:
            if (r3 == 0) goto L7b
            r8.n()
            r8.p()
            return
        L7b:
            r8.invalidateSelf()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.drawee.drawable.C0777f.draw(android.graphics.Canvas):void");
    }

    public void f() {
        this.f9903F++;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f9901D;
    }

    public void h() {
        this.f9903F--;
        invalidateSelf();
    }

    public void i() {
        this.f9912y = 0;
        Arrays.fill(this.f9902E, true);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void invalidateSelf() {
        if (this.f9903F == 0) {
            super.invalidateSelf();
        }
    }

    public void j(int i6) {
        this.f9912y = 0;
        this.f9902E[i6] = true;
        invalidateSelf();
    }

    public void k(int i6) {
        this.f9912y = 0;
        this.f9902E[i6] = false;
        invalidateSelf();
    }

    public void l() {
        this.f9912y = 2;
        for (int i6 = 0; i6 < this.f9908u.length; i6++) {
            this.f9900C[i6] = this.f9902E[i6] ? 255 : 0;
        }
        invalidateSelf();
    }

    protected long m() {
        return SystemClock.uptimeMillis();
    }

    public void r(int i6) {
        this.f9913z = i6;
        if (this.f9912y == 1) {
            this.f9912y = 0;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (this.f9901D != i6) {
            this.f9901D = i6;
            invalidateSelf();
        }
    }
}
