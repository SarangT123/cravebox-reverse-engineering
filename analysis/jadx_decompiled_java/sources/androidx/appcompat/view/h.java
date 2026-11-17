package androidx.appcompat.view;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.core.view.AbstractC0563i0;
import androidx.core.view.C0559g0;
import androidx.core.view.InterfaceC0561h0;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class h {

    /* renamed from: c, reason: collision with root package name */
    private Interpolator f7035c;

    /* renamed from: d, reason: collision with root package name */
    InterfaceC0561h0 f7036d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f7037e;

    /* renamed from: b, reason: collision with root package name */
    private long f7034b = -1;

    /* renamed from: f, reason: collision with root package name */
    private final AbstractC0563i0 f7038f = new a();

    /* renamed from: a, reason: collision with root package name */
    final ArrayList f7033a = new ArrayList();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends AbstractC0563i0 {

        /* renamed from: a, reason: collision with root package name */
        private boolean f7039a = false;

        /* renamed from: b, reason: collision with root package name */
        private int f7040b = 0;

        a() {
        }

        @Override // androidx.core.view.InterfaceC0561h0
        public void b(View view) {
            int i6 = this.f7040b + 1;
            this.f7040b = i6;
            if (i6 == h.this.f7033a.size()) {
                InterfaceC0561h0 interfaceC0561h0 = h.this.f7036d;
                if (interfaceC0561h0 != null) {
                    interfaceC0561h0.b(null);
                }
                d();
            }
        }

        @Override // androidx.core.view.AbstractC0563i0, androidx.core.view.InterfaceC0561h0
        public void c(View view) {
            if (this.f7039a) {
                return;
            }
            this.f7039a = true;
            InterfaceC0561h0 interfaceC0561h0 = h.this.f7036d;
            if (interfaceC0561h0 != null) {
                interfaceC0561h0.c(null);
            }
        }

        void d() {
            this.f7040b = 0;
            this.f7039a = false;
            h.this.b();
        }
    }

    public void a() {
        if (this.f7037e) {
            ArrayList arrayList = this.f7033a;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                ((C0559g0) obj).c();
            }
            this.f7037e = false;
        }
    }

    void b() {
        this.f7037e = false;
    }

    public h c(C0559g0 c0559g0) {
        if (!this.f7037e) {
            this.f7033a.add(c0559g0);
        }
        return this;
    }

    public h d(C0559g0 c0559g0, C0559g0 c0559g02) {
        this.f7033a.add(c0559g0);
        c0559g02.i(c0559g0.d());
        this.f7033a.add(c0559g02);
        return this;
    }

    public h e(long j6) {
        if (!this.f7037e) {
            this.f7034b = j6;
        }
        return this;
    }

    public h f(Interpolator interpolator) {
        if (!this.f7037e) {
            this.f7035c = interpolator;
        }
        return this;
    }

    public h g(InterfaceC0561h0 interfaceC0561h0) {
        if (!this.f7037e) {
            this.f7036d = interfaceC0561h0;
        }
        return this;
    }

    public void h() {
        if (this.f7037e) {
            return;
        }
        ArrayList arrayList = this.f7033a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            C0559g0 c0559g0 = (C0559g0) obj;
            long j6 = this.f7034b;
            if (j6 >= 0) {
                c0559g0.e(j6);
            }
            Interpolator interpolator = this.f7035c;
            if (interpolator != null) {
                c0559g0.f(interpolator);
            }
            if (this.f7036d != null) {
                c0559g0.g(this.f7038f);
            }
            c0559g0.k();
        }
        this.f7037e = true;
    }
}
