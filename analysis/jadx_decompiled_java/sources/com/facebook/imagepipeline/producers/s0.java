package com.facebook.imagepipeline.producers;

import e1.C1435j;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class s0 implements c0 {

    /* renamed from: a, reason: collision with root package name */
    private final t0[] f10570a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class a extends AbstractC0796t {

        /* renamed from: c, reason: collision with root package name */
        private final d0 f10571c;

        /* renamed from: d, reason: collision with root package name */
        private final int f10572d;

        /* renamed from: e, reason: collision with root package name */
        private final Y0.g f10573e;

        public a(InterfaceC0791n interfaceC0791n, d0 d0Var, int i6) {
            super(interfaceC0791n);
            this.f10571c = d0Var;
            this.f10572d = i6;
            this.f10573e = d0Var.i().getResizeOptions();
        }

        @Override // com.facebook.imagepipeline.producers.AbstractC0796t, com.facebook.imagepipeline.producers.AbstractC0780c
        protected void h(Throwable th) {
            if (s0.this.e(this.f10572d + 1, p(), this.f10571c)) {
                return;
            }
            p().b(th);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.imagepipeline.producers.AbstractC0780c
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public void i(C1435j c1435j, int i6) {
            if (c1435j != null && (AbstractC0780c.f(i6) || u0.c(c1435j, this.f10573e))) {
                p().e(c1435j, i6);
            } else if (AbstractC0780c.a(i6)) {
                C1435j.i(c1435j);
                if (s0.this.e(this.f10572d + 1, p(), this.f10571c)) {
                    return;
                }
                p().e(null, 1);
            }
        }
    }

    public s0(t0... t0VarArr) {
        t0[] t0VarArr2 = (t0[]) AbstractC1825k.g(t0VarArr);
        this.f10570a = t0VarArr2;
        AbstractC1825k.e(0, t0VarArr2.length);
    }

    private int d(int i6, Y0.g gVar) {
        while (true) {
            t0[] t0VarArr = this.f10570a;
            if (i6 >= t0VarArr.length) {
                return -1;
            }
            if (t0VarArr[i6].b(gVar)) {
                return i6;
            }
            i6++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean e(int i6, InterfaceC0791n interfaceC0791n, d0 d0Var) {
        int iD = d(i6, d0Var.i().getResizeOptions());
        if (iD == -1) {
            return false;
        }
        this.f10570a[iD].a(new a(interfaceC0791n, d0Var, iD), d0Var);
        return true;
    }

    @Override // com.facebook.imagepipeline.producers.c0
    public void a(InterfaceC0791n interfaceC0791n, d0 d0Var) {
        if (d0Var.i().getResizeOptions() == null) {
            interfaceC0791n.e(null, 1);
        } else {
            if (e(0, interfaceC0791n, d0Var)) {
                return;
            }
            interfaceC0791n.e(null, 1);
        }
    }
}
