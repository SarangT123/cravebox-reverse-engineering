package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class K0 {

    /* renamed from: a, reason: collision with root package name */
    private final e f8079a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class a extends e {

        /* renamed from: a, reason: collision with root package name */
        protected final Window f8080a;

        /* renamed from: b, reason: collision with root package name */
        private final L f8081b;

        a(Window window, L l6) {
            this.f8080a = window;
            this.f8081b = l6;
        }

        private void g(int i6) {
            if (i6 == 1) {
                h(4);
            } else if (i6 == 2) {
                h(2);
            } else {
                if (i6 != 8) {
                    return;
                }
                this.f8081b.a();
            }
        }

        private void j(int i6) {
            if (i6 == 1) {
                k(4);
                l(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET);
            } else if (i6 == 2) {
                k(2);
            } else {
                if (i6 != 8) {
                    return;
                }
                this.f8081b.b();
            }
        }

        @Override // androidx.core.view.K0.e
        void a(int i6) {
            for (int i7 = 1; i7 <= 256; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    g(i7);
                }
            }
        }

        @Override // androidx.core.view.K0.e
        void e(int i6) {
            if (i6 == 0) {
                k(6144);
                return;
            }
            if (i6 == 1) {
                k(4096);
                h(2048);
            } else {
                if (i6 != 2) {
                    return;
                }
                k(2048);
                h(4096);
            }
        }

        @Override // androidx.core.view.K0.e
        void f(int i6) {
            for (int i7 = 1; i7 <= 256; i7 <<= 1) {
                if ((i6 & i7) != 0) {
                    j(i7);
                }
            }
        }

        protected void h(int i6) {
            View decorView = this.f8080a.getDecorView();
            decorView.setSystemUiVisibility(i6 | decorView.getSystemUiVisibility());
        }

        protected void i(int i6) {
            this.f8080a.addFlags(i6);
        }

        protected void k(int i6) {
            View decorView = this.f8080a.getDecorView();
            decorView.setSystemUiVisibility((~i6) & decorView.getSystemUiVisibility());
        }

        protected void l(int i6) {
            this.f8080a.clearFlags(i6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class b extends a {
        b(Window window, L l6) {
            super(window, l6);
        }

        @Override // androidx.core.view.K0.e
        public boolean b() {
            return (this.f8080a.getDecorView().getSystemUiVisibility() & 8192) != 0;
        }

        @Override // androidx.core.view.K0.e
        public void d(boolean z6) {
            if (!z6) {
                k(8192);
                return;
            }
            l(67108864);
            i(androidx.customview.widget.a.INVALID_ID);
            h(8192);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class c extends b {
        c(Window window, L l6) {
            super(window, l6);
        }

        @Override // androidx.core.view.K0.e
        public void c(boolean z6) {
            if (!z6) {
                k(16);
                return;
            }
            l(134217728);
            i(androidx.customview.widget.a.INVALID_ID);
            h(16);
        }
    }

    public K0(Window window, View view) {
        L l6 = new L(view);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 30) {
            this.f8079a = new d(window, this, l6);
        } else if (i6 >= 26) {
            this.f8079a = new c(window, l6);
        } else {
            this.f8079a = new b(window, l6);
        }
    }

    public void a(int i6) {
        this.f8079a.a(i6);
    }

    public boolean b() {
        return this.f8079a.b();
    }

    public void c(boolean z6) {
        this.f8079a.c(z6);
    }

    public void d(boolean z6) {
        this.f8079a.d(z6);
    }

    public void e(int i6) {
        this.f8079a.e(i6);
    }

    public void f(int i6) {
        this.f8079a.f(i6);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class d extends e {

        /* renamed from: a, reason: collision with root package name */
        final K0 f8082a;

        /* renamed from: b, reason: collision with root package name */
        final WindowInsetsController f8083b;

        /* renamed from: c, reason: collision with root package name */
        final L f8084c;

        /* renamed from: d, reason: collision with root package name */
        private final m.g f8085d;

        /* renamed from: e, reason: collision with root package name */
        protected Window f8086e;

        d(Window window, K0 k02, L l6) {
            this(window.getInsetsController(), k02, l6);
            this.f8086e = window;
        }

        @Override // androidx.core.view.K0.e
        void a(int i6) {
            if ((i6 & 8) != 0) {
                this.f8084c.a();
            }
            this.f8083b.hide(i6 & (-9));
        }

        @Override // androidx.core.view.K0.e
        public boolean b() {
            this.f8083b.setSystemBarsAppearance(0, 0);
            return (this.f8083b.getSystemBarsAppearance() & 8) != 0;
        }

        @Override // androidx.core.view.K0.e
        public void c(boolean z6) {
            if (z6) {
                if (this.f8086e != null) {
                    g(16);
                }
                this.f8083b.setSystemBarsAppearance(16, 16);
            } else {
                if (this.f8086e != null) {
                    h(16);
                }
                this.f8083b.setSystemBarsAppearance(0, 16);
            }
        }

        @Override // androidx.core.view.K0.e
        public void d(boolean z6) {
            if (z6) {
                if (this.f8086e != null) {
                    g(8192);
                }
                this.f8083b.setSystemBarsAppearance(8, 8);
            } else {
                if (this.f8086e != null) {
                    h(8192);
                }
                this.f8083b.setSystemBarsAppearance(0, 8);
            }
        }

        @Override // androidx.core.view.K0.e
        void e(int i6) {
            this.f8083b.setSystemBarsBehavior(i6);
        }

        @Override // androidx.core.view.K0.e
        void f(int i6) {
            if ((i6 & 8) != 0) {
                this.f8084c.b();
            }
            this.f8083b.show(i6 & (-9));
        }

        protected void g(int i6) {
            View decorView = this.f8086e.getDecorView();
            decorView.setSystemUiVisibility(i6 | decorView.getSystemUiVisibility());
        }

        protected void h(int i6) {
            View decorView = this.f8086e.getDecorView();
            decorView.setSystemUiVisibility((~i6) & decorView.getSystemUiVisibility());
        }

        d(WindowInsetsController windowInsetsController, K0 k02, L l6) {
            this.f8085d = new m.g();
            this.f8083b = windowInsetsController;
            this.f8082a = k02;
            this.f8084c = l6;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class e {
        e() {
        }

        abstract void a(int i6);

        public abstract boolean b();

        public abstract void d(boolean z6);

        abstract void e(int i6);

        abstract void f(int i6);

        public void c(boolean z6) {
        }
    }
}
