package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.ActionMode;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.view.b;
import androidx.appcompat.view.f;
import androidx.appcompat.view.menu.e;
import androidx.appcompat.view.menu.j;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.C0531k;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.I;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.g0;
import androidx.appcompat.widget.q0;
import androidx.appcompat.widget.r0;
import androidx.core.content.res.f;
import androidx.core.view.AbstractC0563i0;
import androidx.core.view.AbstractC0579t;
import androidx.core.view.AbstractC0580u;
import androidx.core.view.C0559g0;
import androidx.core.view.C0569l0;
import androidx.core.view.G;
import androidx.core.view.X;
import androidx.lifecycle.AbstractC0631g;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import d.AbstractC1343a;
import d.AbstractC1345c;
import e.AbstractC1424a;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class i extends androidx.appcompat.app.g implements e.a, LayoutInflater.Factory2 {

    /* renamed from: v0, reason: collision with root package name */
    private static final m.g f6830v0 = new m.g();

    /* renamed from: w0, reason: collision with root package name */
    private static final boolean f6831w0 = false;

    /* renamed from: x0, reason: collision with root package name */
    private static final int[] f6832x0 = {R.attr.windowBackground};

    /* renamed from: y0, reason: collision with root package name */
    private static final boolean f6833y0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: A, reason: collision with root package name */
    AbstractC0518a f6834A;

    /* renamed from: B, reason: collision with root package name */
    MenuInflater f6835B;

    /* renamed from: C, reason: collision with root package name */
    private CharSequence f6836C;

    /* renamed from: D, reason: collision with root package name */
    private I f6837D;

    /* renamed from: E, reason: collision with root package name */
    private h f6838E;

    /* renamed from: F, reason: collision with root package name */
    private t f6839F;

    /* renamed from: G, reason: collision with root package name */
    androidx.appcompat.view.b f6840G;

    /* renamed from: H, reason: collision with root package name */
    ActionBarContextView f6841H;

    /* renamed from: I, reason: collision with root package name */
    PopupWindow f6842I;

    /* renamed from: J, reason: collision with root package name */
    Runnable f6843J;

    /* renamed from: K, reason: collision with root package name */
    C0559g0 f6844K;

    /* renamed from: L, reason: collision with root package name */
    private boolean f6845L;

    /* renamed from: M, reason: collision with root package name */
    private boolean f6846M;

    /* renamed from: N, reason: collision with root package name */
    ViewGroup f6847N;

    /* renamed from: O, reason: collision with root package name */
    private TextView f6848O;

    /* renamed from: P, reason: collision with root package name */
    private View f6849P;

    /* renamed from: Q, reason: collision with root package name */
    private boolean f6850Q;

    /* renamed from: R, reason: collision with root package name */
    private boolean f6851R;

    /* renamed from: S, reason: collision with root package name */
    boolean f6852S;

    /* renamed from: T, reason: collision with root package name */
    boolean f6853T;

    /* renamed from: U, reason: collision with root package name */
    boolean f6854U;

    /* renamed from: V, reason: collision with root package name */
    boolean f6855V;

    /* renamed from: W, reason: collision with root package name */
    boolean f6856W;

    /* renamed from: X, reason: collision with root package name */
    private boolean f6857X;

    /* renamed from: Y, reason: collision with root package name */
    private s[] f6858Y;

    /* renamed from: Z, reason: collision with root package name */
    private s f6859Z;

    /* renamed from: a0, reason: collision with root package name */
    private boolean f6860a0;

    /* renamed from: b0, reason: collision with root package name */
    private boolean f6861b0;

    /* renamed from: c0, reason: collision with root package name */
    private boolean f6862c0;

    /* renamed from: d0, reason: collision with root package name */
    boolean f6863d0;

    /* renamed from: e0, reason: collision with root package name */
    private Configuration f6864e0;

    /* renamed from: f0, reason: collision with root package name */
    private int f6865f0;

    /* renamed from: g0, reason: collision with root package name */
    private int f6866g0;

    /* renamed from: h0, reason: collision with root package name */
    private int f6867h0;

    /* renamed from: i0, reason: collision with root package name */
    private boolean f6868i0;

    /* renamed from: j0, reason: collision with root package name */
    private p f6869j0;

    /* renamed from: k0, reason: collision with root package name */
    private p f6870k0;

    /* renamed from: l0, reason: collision with root package name */
    boolean f6871l0;

    /* renamed from: m0, reason: collision with root package name */
    int f6872m0;

    /* renamed from: n0, reason: collision with root package name */
    private final Runnable f6873n0;

    /* renamed from: o0, reason: collision with root package name */
    private boolean f6874o0;

    /* renamed from: p0, reason: collision with root package name */
    private Rect f6875p0;

    /* renamed from: q0, reason: collision with root package name */
    private Rect f6876q0;

    /* renamed from: r0, reason: collision with root package name */
    private androidx.appcompat.app.t f6877r0;

    /* renamed from: s0, reason: collision with root package name */
    private v f6878s0;

    /* renamed from: t0, reason: collision with root package name */
    private OnBackInvokedDispatcher f6879t0;

    /* renamed from: u0, reason: collision with root package name */
    private OnBackInvokedCallback f6880u0;

    /* renamed from: v, reason: collision with root package name */
    final Object f6881v;

    /* renamed from: w, reason: collision with root package name */
    final Context f6882w;

    /* renamed from: x, reason: collision with root package name */
    Window f6883x;

    /* renamed from: y, reason: collision with root package name */
    private n f6884y;

    /* renamed from: z, reason: collision with root package name */
    final androidx.appcompat.app.e f6885z;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = i.this;
            if ((iVar.f6872m0 & 1) != 0) {
                iVar.k0(0);
            }
            i iVar2 = i.this;
            if ((iVar2.f6872m0 & 4096) != 0) {
                iVar2.k0(108);
            }
            i iVar3 = i.this;
            iVar3.f6871l0 = false;
            iVar3.f6872m0 = 0;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b implements G {
        b() {
        }

        @Override // androidx.core.view.G
        public C0569l0 a(View view, C0569l0 c0569l0) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            int iK = c0569l0.k();
            int iG1 = i.this.g1(c0569l0, null);
            if (iK != iG1) {
                c0569l0 = c0569l0.p(c0569l0.i(), iG1, c0569l0.j(), c0569l0.h());
            }
            return X.L(view, c0569l0);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class d implements Runnable {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a extends AbstractC0563i0 {
            a() {
            }

            @Override // androidx.core.view.InterfaceC0561h0
            public void b(View view) {
                i.this.f6841H.setAlpha(1.0f);
                i.this.f6844K.g(null);
                i.this.f6844K = null;
            }

            @Override // androidx.core.view.AbstractC0563i0, androidx.core.view.InterfaceC0561h0
            public void c(View view) {
                i.this.f6841H.setVisibility(0);
            }
        }

        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i iVar = i.this;
            iVar.f6842I.showAtLocation(iVar.f6841H, 55, 0, 0);
            i.this.l0();
            if (!i.this.W0()) {
                i.this.f6841H.setAlpha(1.0f);
                i.this.f6841H.setVisibility(0);
            } else {
                i.this.f6841H.setAlpha(0.0f);
                i iVar2 = i.this;
                iVar2.f6844K = X.c(iVar2.f6841H).b(1.0f);
                i.this.f6844K.g(new a());
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class e extends AbstractC0563i0 {
        e() {
        }

        @Override // androidx.core.view.InterfaceC0561h0
        public void b(View view) {
            i.this.f6841H.setAlpha(1.0f);
            i.this.f6844K.g(null);
            i.this.f6844K = null;
        }

        @Override // androidx.core.view.AbstractC0563i0, androidx.core.view.InterfaceC0561h0
        public void c(View view) {
            i.this.f6841H.setVisibility(0);
            if (i.this.f6841H.getParent() instanceof View) {
                X.T((View) i.this.f6841H.getParent());
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class f implements InterfaceC0519b {
        f() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    interface g {
        boolean a(int i6);

        View onCreatePanelView(int i6);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class h implements j.a {
        h() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z6) {
            i.this.b0(eVar);
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackX0 = i.this.x0();
            if (callbackX0 == null) {
                return true;
            }
            callbackX0.onMenuOpened(108, eVar);
            return true;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.appcompat.app.i$i, reason: collision with other inner class name */
    class C0141i implements b.a {

        /* renamed from: a, reason: collision with root package name */
        private b.a f6894a;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: androidx.appcompat.app.i$i$a */
        class a extends AbstractC0563i0 {
            a() {
            }

            @Override // androidx.core.view.InterfaceC0561h0
            public void b(View view) {
                i.this.f6841H.setVisibility(8);
                i iVar = i.this;
                PopupWindow popupWindow = iVar.f6842I;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (iVar.f6841H.getParent() instanceof View) {
                    X.T((View) i.this.f6841H.getParent());
                }
                i.this.f6841H.k();
                i.this.f6844K.g(null);
                i iVar2 = i.this;
                iVar2.f6844K = null;
                X.T(iVar2.f6847N);
            }
        }

        public C0141i(b.a aVar) {
            this.f6894a = aVar;
        }

        @Override // androidx.appcompat.view.b.a
        public void a(androidx.appcompat.view.b bVar) {
            this.f6894a.a(bVar);
            i iVar = i.this;
            if (iVar.f6842I != null) {
                iVar.f6883x.getDecorView().removeCallbacks(i.this.f6843J);
            }
            i iVar2 = i.this;
            if (iVar2.f6841H != null) {
                iVar2.l0();
                i iVar3 = i.this;
                iVar3.f6844K = X.c(iVar3.f6841H).b(0.0f);
                i.this.f6844K.g(new a());
            }
            i iVar4 = i.this;
            androidx.appcompat.app.e eVar = iVar4.f6885z;
            if (eVar != null) {
                eVar.onSupportActionModeFinished(iVar4.f6840G);
            }
            i iVar5 = i.this;
            iVar5.f6840G = null;
            X.T(iVar5.f6847N);
            i.this.e1();
        }

        @Override // androidx.appcompat.view.b.a
        public boolean b(androidx.appcompat.view.b bVar, Menu menu) {
            return this.f6894a.b(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean c(androidx.appcompat.view.b bVar, Menu menu) {
            X.T(i.this.f6847N);
            return this.f6894a.c(bVar, menu);
        }

        @Override // androidx.appcompat.view.b.a
        public boolean d(androidx.appcompat.view.b bVar, MenuItem menuItem) {
            return this.f6894a.d(bVar, menuItem);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class j {
        static boolean a(PowerManager powerManager) {
            return powerManager.isPowerSaveMode();
        }

        static String b(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class k {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            LocaleList locales = configuration.getLocales();
            LocaleList locales2 = configuration2.getLocales();
            if (locales.equals(locales2)) {
                return;
            }
            configuration3.setLocales(locales2);
            configuration3.locale = configuration2.locale;
        }

        static androidx.core.os.g b(Configuration configuration) {
            return androidx.core.os.g.b(configuration.getLocales().toLanguageTags());
        }

        public static void c(androidx.core.os.g gVar) {
            LocaleList.setDefault(LocaleList.forLanguageTags(gVar.g()));
        }

        static void d(Configuration configuration, androidx.core.os.g gVar) {
            configuration.setLocales(LocaleList.forLanguageTags(gVar.g()));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class l {
        static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
            if ((configuration.colorMode & 3) != (configuration2.colorMode & 3)) {
                configuration3.colorMode |= configuration2.colorMode & 3;
            }
            if ((configuration.colorMode & 12) != (configuration2.colorMode & 12)) {
                configuration3.colorMode |= configuration2.colorMode & 12;
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class m {
        static OnBackInvokedDispatcher a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }

        static OnBackInvokedCallback b(Object obj, final i iVar) {
            Objects.requireNonNull(iVar);
            OnBackInvokedCallback onBackInvokedCallback = new OnBackInvokedCallback() { // from class: androidx.appcompat.app.q
                @Override // android.window.OnBackInvokedCallback
                public final void onBackInvoked() {
                    iVar.F0();
                }
            };
            androidx.appcompat.app.m.a(obj).registerOnBackInvokedCallback(1000000, onBackInvokedCallback);
            return onBackInvokedCallback;
        }

        static void c(Object obj, Object obj2) {
            androidx.appcompat.app.m.a(obj).unregisterOnBackInvokedCallback(androidx.appcompat.app.l.a(obj2));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class n extends androidx.appcompat.view.i {

        /* renamed from: n, reason: collision with root package name */
        private g f6897n;

        /* renamed from: o, reason: collision with root package name */
        private boolean f6898o;

        /* renamed from: p, reason: collision with root package name */
        private boolean f6899p;

        /* renamed from: q, reason: collision with root package name */
        private boolean f6900q;

        n(Window.Callback callback) {
            super(callback);
        }

        public boolean b(Window.Callback callback, KeyEvent keyEvent) {
            try {
                this.f6899p = true;
                return callback.dispatchKeyEvent(keyEvent);
            } finally {
                this.f6899p = false;
            }
        }

        public void c(Window.Callback callback) {
            try {
                this.f6898o = true;
                callback.onContentChanged();
            } finally {
                this.f6898o = false;
            }
        }

        public void d(Window.Callback callback, int i6, Menu menu) {
            try {
                this.f6900q = true;
                callback.onPanelClosed(i6, menu);
            } finally {
                this.f6900q = false;
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return this.f6899p ? a().dispatchKeyEvent(keyEvent) : i.this.j0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
            return super.dispatchKeyShortcutEvent(keyEvent) || i.this.I0(keyEvent.getKeyCode(), keyEvent);
        }

        void e(g gVar) {
            this.f6897n = gVar;
        }

        final ActionMode f(ActionMode.Callback callback) {
            f.a aVar = new f.a(i.this.f6882w, callback);
            androidx.appcompat.view.b bVarR = i.this.R(aVar);
            if (bVarR != null) {
                return aVar.e(bVarR);
            }
            return null;
        }

        @Override // android.view.Window.Callback
        public void onContentChanged() {
            if (this.f6898o) {
                a().onContentChanged();
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onCreatePanelMenu(int i6, Menu menu) {
            if (i6 != 0 || (menu instanceof androidx.appcompat.view.menu.e)) {
                return super.onCreatePanelMenu(i6, menu);
            }
            return false;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public View onCreatePanelView(int i6) {
            View viewOnCreatePanelView;
            g gVar = this.f6897n;
            return (gVar == null || (viewOnCreatePanelView = gVar.onCreatePanelView(i6)) == null) ? super.onCreatePanelView(i6) : viewOnCreatePanelView;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onMenuOpened(int i6, Menu menu) {
            super.onMenuOpened(i6, menu);
            i.this.L0(i6);
            return true;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onPanelClosed(int i6, Menu menu) {
            if (this.f6900q) {
                a().onPanelClosed(i6, menu);
            } else {
                super.onPanelClosed(i6, menu);
                i.this.M0(i6);
            }
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public boolean onPreparePanel(int i6, View view, Menu menu) {
            androidx.appcompat.view.menu.e eVar = menu instanceof androidx.appcompat.view.menu.e ? (androidx.appcompat.view.menu.e) menu : null;
            if (i6 == 0 && eVar == null) {
                return false;
            }
            if (eVar != null) {
                eVar.b0(true);
            }
            g gVar = this.f6897n;
            boolean zOnPreparePanel = gVar != null && gVar.a(i6);
            if (!zOnPreparePanel) {
                zOnPreparePanel = super.onPreparePanel(i6, view, menu);
            }
            if (eVar != null) {
                eVar.b0(false);
            }
            return zOnPreparePanel;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public void onProvideKeyboardShortcuts(List list, Menu menu, int i6) {
            androidx.appcompat.view.menu.e eVar;
            s sVarV0 = i.this.v0(0, true);
            if (sVarV0 == null || (eVar = sVarV0.f6919j) == null) {
                super.onProvideKeyboardShortcuts(list, menu, i6);
            } else {
                super.onProvideKeyboardShortcuts(list, eVar, i6);
            }
        }

        @Override // android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
            return null;
        }

        @Override // androidx.appcompat.view.i, android.view.Window.Callback
        public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i6) {
            return (i.this.D0() && i6 == 0) ? f(callback) : super.onWindowStartingActionMode(callback, i6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class o extends p {

        /* renamed from: c, reason: collision with root package name */
        private final PowerManager f6902c;

        o(Context context) {
            super();
            this.f6902c = (PowerManager) context.getApplicationContext().getSystemService("power");
        }

        @Override // androidx.appcompat.app.i.p
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.i.p
        public int c() {
            return j.a(this.f6902c) ? 2 : 1;
        }

        @Override // androidx.appcompat.app.i.p
        public void d() {
            i.this.f();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    abstract class p {

        /* renamed from: a, reason: collision with root package name */
        private BroadcastReceiver f6904a;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        class a extends BroadcastReceiver {
            a() {
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                p.this.d();
            }
        }

        p() {
        }

        void a() {
            BroadcastReceiver broadcastReceiver = this.f6904a;
            if (broadcastReceiver != null) {
                try {
                    i.this.f6882w.unregisterReceiver(broadcastReceiver);
                } catch (IllegalArgumentException unused) {
                }
                this.f6904a = null;
            }
        }

        abstract IntentFilter b();

        abstract int c();

        abstract void d();

        void e() {
            a();
            IntentFilter intentFilterB = b();
            if (intentFilterB == null || intentFilterB.countActions() == 0) {
                return;
            }
            if (this.f6904a == null) {
                this.f6904a = new a();
            }
            i.this.f6882w.registerReceiver(this.f6904a, intentFilterB);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class q extends p {

        /* renamed from: c, reason: collision with root package name */
        private final B f6907c;

        q(B b6) {
            super();
            this.f6907c = b6;
        }

        @Override // androidx.appcompat.app.i.p
        IntentFilter b() {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.TIME_TICK");
            return intentFilter;
        }

        @Override // androidx.appcompat.app.i.p
        public int c() {
            return this.f6907c.d() ? 2 : 1;
        }

        @Override // androidx.appcompat.app.i.p
        public void d() {
            i.this.f();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private class r extends ContentFrameLayout {
        public r(Context context) {
            super(context);
        }

        private boolean b(int i6, int i7) {
            return i6 < -5 || i7 < -5 || i6 > getWidth() + 5 || i7 > getHeight() + 5;
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchKeyEvent(KeyEvent keyEvent) {
            return i.this.j0(keyEvent) || super.dispatchKeyEvent(keyEvent);
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0 || !b((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            i.this.d0(0);
            return true;
        }

        @Override // android.view.View
        public void setBackgroundResource(int i6) {
            setBackgroundDrawable(AbstractC1424a.b(getContext(), i6));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    protected static final class s {

        /* renamed from: a, reason: collision with root package name */
        int f6910a;

        /* renamed from: b, reason: collision with root package name */
        int f6911b;

        /* renamed from: c, reason: collision with root package name */
        int f6912c;

        /* renamed from: d, reason: collision with root package name */
        int f6913d;

        /* renamed from: e, reason: collision with root package name */
        int f6914e;

        /* renamed from: f, reason: collision with root package name */
        int f6915f;

        /* renamed from: g, reason: collision with root package name */
        ViewGroup f6916g;

        /* renamed from: h, reason: collision with root package name */
        View f6917h;

        /* renamed from: i, reason: collision with root package name */
        View f6918i;

        /* renamed from: j, reason: collision with root package name */
        androidx.appcompat.view.menu.e f6919j;

        /* renamed from: k, reason: collision with root package name */
        androidx.appcompat.view.menu.c f6920k;

        /* renamed from: l, reason: collision with root package name */
        Context f6921l;

        /* renamed from: m, reason: collision with root package name */
        boolean f6922m;

        /* renamed from: n, reason: collision with root package name */
        boolean f6923n;

        /* renamed from: o, reason: collision with root package name */
        boolean f6924o;

        /* renamed from: p, reason: collision with root package name */
        public boolean f6925p;

        /* renamed from: q, reason: collision with root package name */
        boolean f6926q = false;

        /* renamed from: r, reason: collision with root package name */
        boolean f6927r;

        /* renamed from: s, reason: collision with root package name */
        Bundle f6928s;

        s(int i6) {
            this.f6910a = i6;
        }

        androidx.appcompat.view.menu.k a(j.a aVar) {
            if (this.f6919j == null) {
                return null;
            }
            if (this.f6920k == null) {
                androidx.appcompat.view.menu.c cVar = new androidx.appcompat.view.menu.c(this.f6921l, d.g.f14514j);
                this.f6920k = cVar;
                cVar.f(aVar);
                this.f6919j.b(this.f6920k);
            }
            return this.f6920k.j(this.f6916g);
        }

        public boolean b() {
            if (this.f6917h == null) {
                return false;
            }
            return this.f6918i != null || this.f6920k.h().getCount() > 0;
        }

        void c(androidx.appcompat.view.menu.e eVar) {
            androidx.appcompat.view.menu.c cVar;
            androidx.appcompat.view.menu.e eVar2 = this.f6919j;
            if (eVar == eVar2) {
                return;
            }
            if (eVar2 != null) {
                eVar2.P(this.f6920k);
            }
            this.f6919j = eVar;
            if (eVar == null || (cVar = this.f6920k) == null) {
                return;
            }
            eVar.b(cVar);
        }

        void d(Context context) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme themeNewTheme = context.getResources().newTheme();
            themeNewTheme.setTo(context.getTheme());
            themeNewTheme.resolveAttribute(AbstractC1343a.f14384a, typedValue, true);
            int i6 = typedValue.resourceId;
            if (i6 != 0) {
                themeNewTheme.applyStyle(i6, true);
            }
            themeNewTheme.resolveAttribute(AbstractC1343a.f14376B, typedValue, true);
            int i7 = typedValue.resourceId;
            if (i7 != 0) {
                themeNewTheme.applyStyle(i7, true);
            } else {
                themeNewTheme.applyStyle(d.i.f14537b, true);
            }
            androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
            dVar.getTheme().setTo(themeNewTheme);
            this.f6921l = dVar;
            TypedArray typedArrayObtainStyledAttributes = dVar.obtainStyledAttributes(d.j.f14766y0);
            this.f6911b = typedArrayObtainStyledAttributes.getResourceId(d.j.f14546B0, 0);
            this.f6915f = typedArrayObtainStyledAttributes.getResourceId(d.j.f14541A0, 0);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class t implements j.a {
        t() {
        }

        @Override // androidx.appcompat.view.menu.j.a
        public void a(androidx.appcompat.view.menu.e eVar, boolean z6) {
            androidx.appcompat.view.menu.e eVarD = eVar.D();
            boolean z7 = eVarD != eVar;
            i iVar = i.this;
            if (z7) {
                eVar = eVarD;
            }
            s sVarO0 = iVar.o0(eVar);
            if (sVarO0 != null) {
                if (!z7) {
                    i.this.e0(sVarO0, z6);
                } else {
                    i.this.a0(sVarO0.f6910a, sVarO0, eVarD);
                    i.this.e0(sVarO0, true);
                }
            }
        }

        @Override // androidx.appcompat.view.menu.j.a
        public boolean b(androidx.appcompat.view.menu.e eVar) {
            Window.Callback callbackX0;
            if (eVar != eVar.D()) {
                return true;
            }
            i iVar = i.this;
            if (!iVar.f6852S || (callbackX0 = iVar.x0()) == null || i.this.f6863d0) {
                return true;
            }
            callbackX0.onMenuOpened(108, eVar);
            return true;
        }
    }

    i(Activity activity, androidx.appcompat.app.e eVar) {
        this(activity, null, eVar, activity);
    }

    private boolean A0(s sVar) {
        sVar.d(q0());
        sVar.f6916g = new r(sVar.f6921l);
        sVar.f6912c = 81;
        return true;
    }

    private boolean B0(s sVar) {
        Resources.Theme themeNewTheme;
        Context context = this.f6882w;
        int i6 = sVar.f6910a;
        if ((i6 == 0 || i6 == 108) && this.f6837D != null) {
            TypedValue typedValue = new TypedValue();
            Resources.Theme theme = context.getTheme();
            theme.resolveAttribute(AbstractC1343a.f14387d, typedValue, true);
            if (typedValue.resourceId != 0) {
                themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(theme);
                themeNewTheme.applyStyle(typedValue.resourceId, true);
                themeNewTheme.resolveAttribute(AbstractC1343a.f14388e, typedValue, true);
            } else {
                theme.resolveAttribute(AbstractC1343a.f14388e, typedValue, true);
                themeNewTheme = null;
            }
            if (typedValue.resourceId != 0) {
                if (themeNewTheme == null) {
                    themeNewTheme = context.getResources().newTheme();
                    themeNewTheme.setTo(theme);
                }
                themeNewTheme.applyStyle(typedValue.resourceId, true);
            }
            if (themeNewTheme != null) {
                androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context, 0);
                dVar.getTheme().setTo(themeNewTheme);
                context = dVar;
            }
        }
        androidx.appcompat.view.menu.e eVar = new androidx.appcompat.view.menu.e(context);
        eVar.S(this);
        sVar.c(eVar);
        return true;
    }

    private void C0(int i6) {
        this.f6872m0 = (1 << i6) | this.f6872m0;
        if (this.f6871l0) {
            return;
        }
        X.R(this.f6883x.getDecorView(), this.f6873n0);
        this.f6871l0 = true;
    }

    private boolean H0(int i6, KeyEvent keyEvent) {
        if (keyEvent.getRepeatCount() != 0) {
            return false;
        }
        s sVarV0 = v0(i6, true);
        if (sVarV0.f6924o) {
            return false;
        }
        return R0(sVarV0, keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean K0(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            androidx.appcompat.view.b r0 = r4.f6840G
            r1 = 0
            if (r0 == 0) goto L6
            return r1
        L6:
            r0 = 1
            androidx.appcompat.app.i$s r2 = r4.v0(r5, r0)
            if (r5 != 0) goto L43
            androidx.appcompat.widget.I r5 = r4.f6837D
            if (r5 == 0) goto L43
            boolean r5 = r5.d()
            if (r5 == 0) goto L43
            android.content.Context r5 = r4.f6882w
            android.view.ViewConfiguration r5 = android.view.ViewConfiguration.get(r5)
            boolean r5 = r5.hasPermanentMenuKey()
            if (r5 != 0) goto L43
            androidx.appcompat.widget.I r5 = r4.f6837D
            boolean r5 = r5.b()
            if (r5 != 0) goto L3c
            boolean r5 = r4.f6863d0
            if (r5 != 0) goto L62
            boolean r5 = r4.R0(r2, r6)
            if (r5 == 0) goto L62
            androidx.appcompat.widget.I r5 = r4.f6837D
            boolean r0 = r5.g()
            goto L68
        L3c:
            androidx.appcompat.widget.I r5 = r4.f6837D
            boolean r0 = r5.f()
            goto L68
        L43:
            boolean r5 = r2.f6924o
            if (r5 != 0) goto L64
            boolean r3 = r2.f6923n
            if (r3 == 0) goto L4c
            goto L64
        L4c:
            boolean r5 = r2.f6922m
            if (r5 == 0) goto L62
            boolean r5 = r2.f6927r
            if (r5 == 0) goto L5b
            r2.f6922m = r1
            boolean r5 = r4.R0(r2, r6)
            goto L5c
        L5b:
            r5 = r0
        L5c:
            if (r5 == 0) goto L62
            r4.O0(r2, r6)
            goto L68
        L62:
            r0 = r1
            goto L68
        L64:
            r4.e0(r2, r0)
            r0 = r5
        L68:
            if (r0 == 0) goto L85
            android.content.Context r5 = r4.f6882w
            android.content.Context r5 = r5.getApplicationContext()
            java.lang.String r6 = "audio"
            java.lang.Object r5 = r5.getSystemService(r6)
            android.media.AudioManager r5 = (android.media.AudioManager) r5
            if (r5 == 0) goto L7e
            r5.playSoundEffect(r1)
            return r0
        L7e:
            java.lang.String r5 = "AppCompatDelegate"
            java.lang.String r6 = "Couldn't get audio manager"
            android.util.Log.w(r5, r6)
        L85:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.i.K0(int, android.view.KeyEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void O0(androidx.appcompat.app.i.s r12, android.view.KeyEvent r13) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.i.O0(androidx.appcompat.app.i$s, android.view.KeyEvent):void");
    }

    private boolean Q0(s sVar, int i6, KeyEvent keyEvent, int i7) {
        androidx.appcompat.view.menu.e eVar;
        boolean zPerformShortcut = false;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((sVar.f6922m || R0(sVar, keyEvent)) && (eVar = sVar.f6919j) != null) {
            zPerformShortcut = eVar.performShortcut(i6, keyEvent, i7);
        }
        if (zPerformShortcut && (i7 & 1) == 0 && this.f6837D == null) {
            e0(sVar, true);
        }
        return zPerformShortcut;
    }

    private boolean R0(s sVar, KeyEvent keyEvent) {
        I i6;
        I i7;
        I i8;
        if (this.f6863d0) {
            return false;
        }
        if (sVar.f6922m) {
            return true;
        }
        s sVar2 = this.f6859Z;
        if (sVar2 != null && sVar2 != sVar) {
            e0(sVar2, false);
        }
        Window.Callback callbackX0 = x0();
        if (callbackX0 != null) {
            sVar.f6918i = callbackX0.onCreatePanelView(sVar.f6910a);
        }
        int i9 = sVar.f6910a;
        boolean z6 = i9 == 0 || i9 == 108;
        if (z6 && (i8 = this.f6837D) != null) {
            i8.c();
        }
        if (sVar.f6918i == null && (!z6 || !(P0() instanceof z))) {
            androidx.appcompat.view.menu.e eVar = sVar.f6919j;
            if (eVar == null || sVar.f6927r) {
                if (eVar == null && (!B0(sVar) || sVar.f6919j == null)) {
                    return false;
                }
                if (z6 && this.f6837D != null) {
                    if (this.f6838E == null) {
                        this.f6838E = new h();
                    }
                    this.f6837D.a(sVar.f6919j, this.f6838E);
                }
                sVar.f6919j.e0();
                if (!callbackX0.onCreatePanelMenu(sVar.f6910a, sVar.f6919j)) {
                    sVar.c(null);
                    if (z6 && (i6 = this.f6837D) != null) {
                        i6.a(null, this.f6838E);
                    }
                    return false;
                }
                sVar.f6927r = false;
            }
            sVar.f6919j.e0();
            Bundle bundle = sVar.f6928s;
            if (bundle != null) {
                sVar.f6919j.Q(bundle);
                sVar.f6928s = null;
            }
            if (!callbackX0.onPreparePanel(0, sVar.f6918i, sVar.f6919j)) {
                if (z6 && (i7 = this.f6837D) != null) {
                    i7.a(null, this.f6838E);
                }
                sVar.f6919j.d0();
                return false;
            }
            boolean z7 = KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1;
            sVar.f6925p = z7;
            sVar.f6919j.setQwertyMode(z7);
            sVar.f6919j.d0();
        }
        sVar.f6922m = true;
        sVar.f6923n = false;
        this.f6859Z = sVar;
        return true;
    }

    private void S0(boolean z6) {
        I i6 = this.f6837D;
        if (i6 == null || !i6.d() || (ViewConfiguration.get(this.f6882w).hasPermanentMenuKey() && !this.f6837D.e())) {
            s sVarV0 = v0(0, true);
            sVarV0.f6926q = true;
            e0(sVarV0, false);
            O0(sVarV0, null);
            return;
        }
        Window.Callback callbackX0 = x0();
        if (this.f6837D.b() && z6) {
            this.f6837D.f();
            if (this.f6863d0) {
                return;
            }
            callbackX0.onPanelClosed(108, v0(0, true).f6919j);
            return;
        }
        if (callbackX0 == null || this.f6863d0) {
            return;
        }
        if (this.f6871l0 && (this.f6872m0 & 1) != 0) {
            this.f6883x.getDecorView().removeCallbacks(this.f6873n0);
            this.f6873n0.run();
        }
        s sVarV02 = v0(0, true);
        androidx.appcompat.view.menu.e eVar = sVarV02.f6919j;
        if (eVar == null || sVarV02.f6927r || !callbackX0.onPreparePanel(0, sVarV02.f6918i, eVar)) {
            return;
        }
        callbackX0.onMenuOpened(108, sVarV02.f6919j);
        this.f6837D.g();
    }

    private int T0(int i6) {
        if (i6 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            return 108;
        }
        if (i6 != 9) {
            return i6;
        }
        Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
        return 109;
    }

    private boolean U(boolean z6) {
        return V(z6, true);
    }

    private boolean V(boolean z6, boolean z7) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        if (this.f6863d0) {
            return false;
        }
        int iZ = Z();
        int iE0 = E0(this.f6882w, iZ);
        androidx.core.os.g gVarY = Build.VERSION.SDK_INT < 33 ? Y(this.f6882w) : null;
        if (!z7 && gVarY != null) {
            gVarY = u0(this.f6882w.getResources().getConfiguration());
        }
        boolean zD1 = d1(iE0, gVarY, z6);
        if (iZ == 0) {
            t0(this.f6882w).e();
        } else {
            p pVar = this.f6869j0;
            if (pVar != null) {
                pVar.a();
            }
        }
        if (iZ == 3) {
            s0(this.f6882w).e();
            return zD1;
        }
        p pVar2 = this.f6870k0;
        if (pVar2 != null) {
            pVar2.a();
        }
        return zD1;
    }

    private void W() {
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) this.f6847N.findViewById(R.id.content);
        View decorView = this.f6883x.getDecorView();
        contentFrameLayout.a(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes = this.f6882w.obtainStyledAttributes(d.j.f14766y0);
        typedArrayObtainStyledAttributes.getValue(d.j.f14582K0, contentFrameLayout.getMinWidthMajor());
        typedArrayObtainStyledAttributes.getValue(d.j.f14586L0, contentFrameLayout.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes.hasValue(d.j.f14574I0)) {
            typedArrayObtainStyledAttributes.getValue(d.j.f14574I0, contentFrameLayout.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(d.j.f14578J0)) {
            typedArrayObtainStyledAttributes.getValue(d.j.f14578J0, contentFrameLayout.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(d.j.f14566G0)) {
            typedArrayObtainStyledAttributes.getValue(d.j.f14566G0, contentFrameLayout.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes.hasValue(d.j.f14570H0)) {
            typedArrayObtainStyledAttributes.getValue(d.j.f14570H0, contentFrameLayout.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes.recycle();
        contentFrameLayout.requestLayout();
    }

    private void X(Window window) {
        if (this.f6883x != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof n) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        n nVar = new n(callback);
        this.f6884y = nVar;
        window.setCallback(nVar);
        g0 g0VarT = g0.t(this.f6882w, null, f6832x0);
        Drawable drawableG = g0VarT.g(0);
        if (drawableG != null) {
            window.setBackgroundDrawable(drawableG);
        }
        g0VarT.w();
        this.f6883x = window;
        if (Build.VERSION.SDK_INT < 33 || this.f6879t0 != null) {
            return;
        }
        N(null);
    }

    private boolean X0(ViewParent viewParent) {
        if (viewParent == null) {
            return false;
        }
        View decorView = this.f6883x.getDecorView();
        while (viewParent != null) {
            if (viewParent == decorView || !(viewParent instanceof View) || ((View) viewParent).isAttachedToWindow()) {
                return false;
            }
            viewParent = viewParent.getParent();
        }
        return true;
    }

    private int Z() {
        int i6 = this.f6865f0;
        return i6 != -100 ? i6 : androidx.appcompat.app.g.o();
    }

    private void a1() {
        if (this.f6846M) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    private androidx.appcompat.app.d b1() {
        for (Context baseContext = this.f6882w; baseContext != null; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof androidx.appcompat.app.d) {
                return (androidx.appcompat.app.d) baseContext;
            }
            if (!(baseContext instanceof ContextWrapper)) {
                break;
            }
        }
        return null;
    }

    private void c0() {
        p pVar = this.f6869j0;
        if (pVar != null) {
            pVar.a();
        }
        p pVar2 = this.f6870k0;
        if (pVar2 != null) {
            pVar2.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c1(Configuration configuration) {
        Activity activity = (Activity) this.f6881v;
        if (activity instanceof androidx.lifecycle.l) {
            if (((androidx.lifecycle.l) activity).getLifecycle().b().i(AbstractC0631g.b.CREATED)) {
                activity.onConfigurationChanged(configuration);
            }
        } else {
            if (!this.f6862c0 || this.f6863d0) {
                return;
            }
            activity.onConfigurationChanged(configuration);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean d1(int r11, androidx.core.os.g r12, boolean r13) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, android.content.pm.PackageManager.NameNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            r10 = this;
            android.content.Context r1 = r10.f6882w
            r4 = 0
            r5 = 0
            r0 = r10
            r2 = r11
            r3 = r12
            android.content.res.Configuration r11 = r0.f0(r1, r2, r3, r4, r5)
            android.content.Context r12 = r0.f6882w
            int r12 = r10.r0(r12)
            android.content.res.Configuration r1 = r0.f6864e0
            if (r1 != 0) goto L1f
            android.content.Context r1 = r0.f6882w
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
        L1f:
            int r4 = r1.uiMode
            r4 = r4 & 48
            int r5 = r11.uiMode
            r5 = r5 & 48
            androidx.core.os.g r1 = r10.u0(r1)
            r6 = 0
            if (r3 != 0) goto L30
            r7 = r6
            goto L34
        L30:
            androidx.core.os.g r7 = r10.u0(r11)
        L34:
            r8 = 0
            if (r4 == r5) goto L3a
            r4 = 512(0x200, float:7.17E-43)
            goto L3b
        L3a:
            r4 = r8
        L3b:
            if (r7 == 0) goto L45
            boolean r1 = r1.equals(r7)
            if (r1 != 0) goto L45
            r4 = r4 | 8196(0x2004, float:1.1485E-41)
        L45:
            int r1 = ~r12
            r1 = r1 & r4
            r9 = 1
            if (r1 == 0) goto L8c
            if (r13 == 0) goto L8c
            boolean r13 = r0.f6861b0
            if (r13 == 0) goto L8c
            boolean r13 = androidx.appcompat.app.i.f6833y0
            if (r13 != 0) goto L58
            boolean r13 = r0.f6862c0
            if (r13 == 0) goto L8c
        L58:
            java.lang.Object r13 = r0.f6881v
            boolean r1 = r13 instanceof android.app.Activity
            if (r1 == 0) goto L8c
            android.app.Activity r13 = (android.app.Activity) r13
            boolean r13 = r13.isChild()
            if (r13 != 0) goto L8c
            int r13 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r13 < r1) goto L83
            r13 = r4 & 8192(0x2000, float:1.148E-41)
            if (r13 == 0) goto L83
            java.lang.Object r13 = r0.f6881v
            android.app.Activity r13 = (android.app.Activity) r13
            android.view.Window r13 = r13.getWindow()
            android.view.View r13 = r13.getDecorView()
            int r11 = r11.getLayoutDirection()
            r13.setLayoutDirection(r11)
        L83:
            java.lang.Object r11 = r0.f6881v
            android.app.Activity r11 = (android.app.Activity) r11
            androidx.core.app.b.r(r11)
            r11 = r9
            goto L8d
        L8c:
            r11 = r8
        L8d:
            if (r11 != 0) goto L9a
            if (r4 == 0) goto L9a
            r11 = r4 & r12
            if (r11 != r4) goto L96
            r8 = r9
        L96:
            r10.f1(r5, r7, r8, r6)
            goto L9b
        L9a:
            r9 = r11
        L9b:
            if (r9 == 0) goto Lb7
            java.lang.Object r11 = r0.f6881v
            boolean r12 = r11 instanceof androidx.appcompat.app.d
            if (r12 == 0) goto Lb7
            r12 = r4 & 512(0x200, float:7.17E-43)
            if (r12 == 0) goto Lac
            androidx.appcompat.app.d r11 = (androidx.appcompat.app.d) r11
            r11.onNightModeChanged(r2)
        Lac:
            r11 = r4 & 4
            if (r11 == 0) goto Lb7
            java.lang.Object r11 = r0.f6881v
            androidx.appcompat.app.d r11 = (androidx.appcompat.app.d) r11
            r11.onLocalesChanged(r3)
        Lb7:
            if (r7 == 0) goto Lca
            android.content.Context r11 = r0.f6882w
            android.content.res.Resources r11 = r11.getResources()
            android.content.res.Configuration r11 = r11.getConfiguration()
            androidx.core.os.g r11 = r10.u0(r11)
            r10.V0(r11)
        Lca:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.i.d1(int, androidx.core.os.g, boolean):boolean");
    }

    private Configuration f0(Context context, int i6, androidx.core.os.g gVar, Configuration configuration, boolean z6) {
        int i7 = i6 != 1 ? i6 != 2 ? z6 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i7 | (configuration2.uiMode & (-49));
        if (gVar != null) {
            U0(configuration2, gVar);
        }
        return configuration2;
    }

    private void f1(int i6, androidx.core.os.g gVar, boolean z6, Configuration configuration) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Resources resources = this.f6882w.getResources();
        Configuration configuration2 = new Configuration(resources.getConfiguration());
        if (configuration != null) {
            configuration2.updateFrom(configuration);
        }
        configuration2.uiMode = i6 | (resources.getConfiguration().uiMode & (-49));
        if (gVar != null) {
            U0(configuration2, gVar);
        }
        resources.updateConfiguration(configuration2, null);
        if (Build.VERSION.SDK_INT < 26) {
            x.a(resources);
        }
        int i7 = this.f6866g0;
        if (i7 != 0) {
            this.f6882w.setTheme(i7);
            this.f6882w.getTheme().applyStyle(this.f6866g0, true);
        }
        if (z6 && (this.f6881v instanceof Activity)) {
            c1(configuration2);
        }
    }

    private ViewGroup g0() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        TypedArray typedArrayObtainStyledAttributes = this.f6882w.obtainStyledAttributes(d.j.f14766y0);
        if (!typedArrayObtainStyledAttributes.hasValue(d.j.f14554D0)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(d.j.f14590M0, false)) {
            I(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(d.j.f14554D0, false)) {
            I(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(d.j.f14558E0, false)) {
            I(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(d.j.f14562F0, false)) {
            I(10);
        }
        this.f6855V = typedArrayObtainStyledAttributes.getBoolean(d.j.f14771z0, false);
        typedArrayObtainStyledAttributes.recycle();
        n0();
        this.f6883x.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f6882w);
        if (this.f6856W) {
            viewGroup = this.f6854U ? (ViewGroup) layoutInflaterFrom.inflate(d.g.f14519o, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(d.g.f14518n, (ViewGroup) null);
        } else if (this.f6855V) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(d.g.f14510f, (ViewGroup) null);
            this.f6853T = false;
            this.f6852S = false;
        } else if (this.f6852S) {
            TypedValue typedValue = new TypedValue();
            this.f6882w.getTheme().resolveAttribute(AbstractC1343a.f14387d, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new androidx.appcompat.view.d(this.f6882w, typedValue.resourceId) : this.f6882w).inflate(d.g.f14520p, (ViewGroup) null);
            I i6 = (I) viewGroup.findViewById(d.f.f14494p);
            this.f6837D = i6;
            i6.setWindowCallback(x0());
            if (this.f6853T) {
                this.f6837D.h(109);
            }
            if (this.f6850Q) {
                this.f6837D.h(2);
            }
            if (this.f6851R) {
                this.f6837D.h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f6852S + ", windowActionBarOverlay: " + this.f6853T + ", android:windowIsFloating: " + this.f6855V + ", windowActionModeOverlay: " + this.f6854U + ", windowNoTitle: " + this.f6856W + " }");
        }
        X.h0(viewGroup, new b());
        if (this.f6837D == null) {
            this.f6848O = (TextView) viewGroup.findViewById(d.f.f14475C);
        }
        r0.c(viewGroup);
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(d.f.f14480b);
        ViewGroup viewGroup2 = (ViewGroup) this.f6883x.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f6883x.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new c());
        return viewGroup;
    }

    private void h1(View view) {
        view.setBackgroundColor((X.B(view) & 8192) != 0 ? androidx.core.content.a.c(this.f6882w, AbstractC1345c.f14412b) : androidx.core.content.a.c(this.f6882w, AbstractC1345c.f14411a));
    }

    private void m0() {
        if (this.f6846M) {
            return;
        }
        this.f6847N = g0();
        CharSequence charSequenceW0 = w0();
        if (!TextUtils.isEmpty(charSequenceW0)) {
            I i6 = this.f6837D;
            if (i6 != null) {
                i6.setWindowTitle(charSequenceW0);
            } else if (P0() != null) {
                P0().s(charSequenceW0);
            } else {
                TextView textView = this.f6848O;
                if (textView != null) {
                    textView.setText(charSequenceW0);
                }
            }
        }
        W();
        N0(this.f6847N);
        this.f6846M = true;
        s sVarV0 = v0(0, false);
        if (this.f6863d0) {
            return;
        }
        if (sVarV0 == null || sVarV0.f6919j == null) {
            C0(108);
        }
    }

    private void n0() {
        if (this.f6883x == null) {
            Object obj = this.f6881v;
            if (obj instanceof Activity) {
                X(((Activity) obj).getWindow());
            }
        }
        if (this.f6883x == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    private static Configuration p0(Configuration configuration, Configuration configuration2) {
        Configuration configuration3 = new Configuration();
        configuration3.fontScale = 0.0f;
        if (configuration2 != null && configuration.diff(configuration2) != 0) {
            float f6 = configuration.fontScale;
            float f7 = configuration2.fontScale;
            if (f6 != f7) {
                configuration3.fontScale = f7;
            }
            int i6 = configuration.mcc;
            int i7 = configuration2.mcc;
            if (i6 != i7) {
                configuration3.mcc = i7;
            }
            int i8 = configuration.mnc;
            int i9 = configuration2.mnc;
            if (i8 != i9) {
                configuration3.mnc = i9;
            }
            int i10 = Build.VERSION.SDK_INT;
            k.a(configuration, configuration2, configuration3);
            int i11 = configuration.touchscreen;
            int i12 = configuration2.touchscreen;
            if (i11 != i12) {
                configuration3.touchscreen = i12;
            }
            int i13 = configuration.keyboard;
            int i14 = configuration2.keyboard;
            if (i13 != i14) {
                configuration3.keyboard = i14;
            }
            int i15 = configuration.keyboardHidden;
            int i16 = configuration2.keyboardHidden;
            if (i15 != i16) {
                configuration3.keyboardHidden = i16;
            }
            int i17 = configuration.navigation;
            int i18 = configuration2.navigation;
            if (i17 != i18) {
                configuration3.navigation = i18;
            }
            int i19 = configuration.navigationHidden;
            int i20 = configuration2.navigationHidden;
            if (i19 != i20) {
                configuration3.navigationHidden = i20;
            }
            int i21 = configuration.orientation;
            int i22 = configuration2.orientation;
            if (i21 != i22) {
                configuration3.orientation = i22;
            }
            int i23 = configuration.screenLayout & 15;
            int i24 = configuration2.screenLayout;
            if (i23 != (i24 & 15)) {
                configuration3.screenLayout |= i24 & 15;
            }
            int i25 = configuration.screenLayout & JfifUtil.MARKER_SOFn;
            int i26 = configuration2.screenLayout;
            if (i25 != (i26 & JfifUtil.MARKER_SOFn)) {
                configuration3.screenLayout |= i26 & JfifUtil.MARKER_SOFn;
            }
            int i27 = configuration.screenLayout & 48;
            int i28 = configuration2.screenLayout;
            if (i27 != (i28 & 48)) {
                configuration3.screenLayout |= i28 & 48;
            }
            int i29 = configuration.screenLayout & 768;
            int i30 = configuration2.screenLayout;
            if (i29 != (i30 & 768)) {
                configuration3.screenLayout |= i30 & 768;
            }
            if (i10 >= 26) {
                l.a(configuration, configuration2, configuration3);
            }
            int i31 = configuration.uiMode & 15;
            int i32 = configuration2.uiMode;
            if (i31 != (i32 & 15)) {
                configuration3.uiMode |= i32 & 15;
            }
            int i33 = configuration.uiMode & 48;
            int i34 = configuration2.uiMode;
            if (i33 != (i34 & 48)) {
                configuration3.uiMode |= i34 & 48;
            }
            int i35 = configuration.screenWidthDp;
            int i36 = configuration2.screenWidthDp;
            if (i35 != i36) {
                configuration3.screenWidthDp = i36;
            }
            int i37 = configuration.screenHeightDp;
            int i38 = configuration2.screenHeightDp;
            if (i37 != i38) {
                configuration3.screenHeightDp = i38;
            }
            int i39 = configuration.smallestScreenWidthDp;
            int i40 = configuration2.smallestScreenWidthDp;
            if (i39 != i40) {
                configuration3.smallestScreenWidthDp = i40;
            }
            int i41 = configuration.densityDpi;
            int i42 = configuration2.densityDpi;
            if (i41 != i42) {
                configuration3.densityDpi = i42;
            }
        }
        return configuration3;
    }

    private int r0(Context context) throws PackageManager.NameNotFoundException {
        if (!this.f6868i0 && (this.f6881v instanceof Activity)) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return 0;
            }
            try {
                ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, this.f6881v.getClass()), Build.VERSION.SDK_INT >= 29 ? 269221888 : 786432);
                if (activityInfo != null) {
                    this.f6867h0 = activityInfo.configChanges;
                }
            } catch (PackageManager.NameNotFoundException e6) {
                Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e6);
                this.f6867h0 = 0;
            }
        }
        this.f6868i0 = true;
        return this.f6867h0;
    }

    private p s0(Context context) {
        if (this.f6870k0 == null) {
            this.f6870k0 = new o(context);
        }
        return this.f6870k0;
    }

    private p t0(Context context) {
        if (this.f6869j0 == null) {
            this.f6869j0 = new q(B.a(context));
        }
        return this.f6869j0;
    }

    private void y0() {
        m0();
        if (this.f6852S && this.f6834A == null) {
            Object obj = this.f6881v;
            if (obj instanceof Activity) {
                this.f6834A = new C((Activity) this.f6881v, this.f6853T);
            } else if (obj instanceof Dialog) {
                this.f6834A = new C((Dialog) this.f6881v);
            }
            AbstractC0518a abstractC0518a = this.f6834A;
            if (abstractC0518a != null) {
                abstractC0518a.q(this.f6874o0);
            }
        }
    }

    private boolean z0(s sVar) {
        View view = sVar.f6918i;
        if (view != null) {
            sVar.f6917h = view;
            return true;
        }
        if (sVar.f6919j == null) {
            return false;
        }
        if (this.f6839F == null) {
            this.f6839F = new t();
        }
        View view2 = (View) sVar.a(this.f6839F);
        sVar.f6917h = view2;
        return view2 != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    @Override // androidx.appcompat.app.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void A() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f6881v
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L9
            androidx.appcompat.app.g.G(r3)
        L9:
            boolean r0 = r3.f6871l0
            if (r0 == 0) goto L18
            android.view.Window r0 = r3.f6883x
            android.view.View r0 = r0.getDecorView()
            java.lang.Runnable r1 = r3.f6873n0
            r0.removeCallbacks(r1)
        L18:
            r0 = 1
            r3.f6863d0 = r0
            int r0 = r3.f6865f0
            r1 = -100
            if (r0 == r1) goto L45
            java.lang.Object r0 = r3.f6881v
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L45
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L45
            m.g r0 = androidx.appcompat.app.i.f6830v0
            java.lang.Object r1 = r3.f6881v
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f6865f0
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L54
        L45:
            m.g r0 = androidx.appcompat.app.i.f6830v0
            java.lang.Object r1 = r3.f6881v
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L54:
            androidx.appcompat.app.a r0 = r3.f6834A
            if (r0 == 0) goto L5b
            r0.m()
        L5b:
            r3.c0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.i.A():void");
    }

    @Override // androidx.appcompat.app.g
    public void B(Bundle bundle) {
        m0();
    }

    @Override // androidx.appcompat.app.g
    public void C() {
        AbstractC0518a abstractC0518aU = u();
        if (abstractC0518aU != null) {
            abstractC0518aU.r(true);
        }
    }

    public boolean D0() {
        return this.f6845L;
    }

    @Override // androidx.appcompat.app.g
    public void E() throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        V(true, false);
    }

    int E0(Context context, int i6) {
        if (i6 == -100) {
            return -1;
        }
        if (i6 != -1) {
            if (i6 == 0) {
                if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() == 0) {
                    return -1;
                }
                return t0(context).c();
            }
            if (i6 != 1 && i6 != 2) {
                if (i6 == 3) {
                    return s0(context).c();
                }
                throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
            }
        }
        return i6;
    }

    @Override // androidx.appcompat.app.g
    public void F() {
        AbstractC0518a abstractC0518aU = u();
        if (abstractC0518aU != null) {
            abstractC0518aU.r(false);
        }
    }

    boolean F0() {
        boolean z6 = this.f6860a0;
        this.f6860a0 = false;
        s sVarV0 = v0(0, false);
        if (sVarV0 != null && sVarV0.f6924o) {
            if (!z6) {
                e0(sVarV0, true);
            }
            return true;
        }
        androidx.appcompat.view.b bVar = this.f6840G;
        if (bVar != null) {
            bVar.c();
            return true;
        }
        AbstractC0518a abstractC0518aU = u();
        return abstractC0518aU != null && abstractC0518aU.g();
    }

    boolean G0(int i6, KeyEvent keyEvent) {
        if (i6 == 4) {
            this.f6860a0 = (keyEvent.getFlags() & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) != 0;
        } else if (i6 == 82) {
            H0(0, keyEvent);
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.g
    public boolean I(int i6) {
        int iT0 = T0(i6);
        if (this.f6856W && iT0 == 108) {
            return false;
        }
        if (this.f6852S && iT0 == 1) {
            this.f6852S = false;
        }
        if (iT0 == 1) {
            a1();
            this.f6856W = true;
            return true;
        }
        if (iT0 == 2) {
            a1();
            this.f6850Q = true;
            return true;
        }
        if (iT0 == 5) {
            a1();
            this.f6851R = true;
            return true;
        }
        if (iT0 == 10) {
            a1();
            this.f6854U = true;
            return true;
        }
        if (iT0 == 108) {
            a1();
            this.f6852S = true;
            return true;
        }
        if (iT0 != 109) {
            return this.f6883x.requestFeature(iT0);
        }
        a1();
        this.f6853T = true;
        return true;
    }

    boolean I0(int i6, KeyEvent keyEvent) {
        AbstractC0518a abstractC0518aU = u();
        if (abstractC0518aU != null && abstractC0518aU.n(i6, keyEvent)) {
            return true;
        }
        s sVar = this.f6859Z;
        if (sVar != null && Q0(sVar, keyEvent.getKeyCode(), keyEvent, 1)) {
            s sVar2 = this.f6859Z;
            if (sVar2 != null) {
                sVar2.f6923n = true;
            }
            return true;
        }
        if (this.f6859Z == null) {
            s sVarV0 = v0(0, true);
            R0(sVarV0, keyEvent);
            boolean zQ0 = Q0(sVarV0, keyEvent.getKeyCode(), keyEvent, 1);
            sVarV0.f6922m = false;
            if (zQ0) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.g
    public void J(int i6) {
        m0();
        ViewGroup viewGroup = (ViewGroup) this.f6847N.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f6882w).inflate(i6, viewGroup);
        this.f6884y.c(this.f6883x.getCallback());
    }

    boolean J0(int i6, KeyEvent keyEvent) {
        if (i6 != 4) {
            if (i6 == 82) {
                K0(0, keyEvent);
                return true;
            }
        } else if (F0()) {
            return true;
        }
        return false;
    }

    @Override // androidx.appcompat.app.g
    public void K(View view) {
        m0();
        ViewGroup viewGroup = (ViewGroup) this.f6847N.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f6884y.c(this.f6883x.getCallback());
    }

    @Override // androidx.appcompat.app.g
    public void L(View view, ViewGroup.LayoutParams layoutParams) {
        m0();
        ViewGroup viewGroup = (ViewGroup) this.f6847N.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f6884y.c(this.f6883x.getCallback());
    }

    void L0(int i6) {
        AbstractC0518a abstractC0518aU;
        if (i6 != 108 || (abstractC0518aU = u()) == null) {
            return;
        }
        abstractC0518aU.h(true);
    }

    void M0(int i6) {
        if (i6 == 108) {
            AbstractC0518a abstractC0518aU = u();
            if (abstractC0518aU != null) {
                abstractC0518aU.h(false);
                return;
            }
            return;
        }
        if (i6 == 0) {
            s sVarV0 = v0(i6, true);
            if (sVarV0.f6924o) {
                e0(sVarV0, false);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    @Override // androidx.appcompat.app.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void N(android.window.OnBackInvokedDispatcher r3) {
        /*
            r2 = this;
            super.N(r3)
            android.window.OnBackInvokedDispatcher r0 = r2.f6879t0
            if (r0 == 0) goto L11
            android.window.OnBackInvokedCallback r1 = r2.f6880u0
            if (r1 == 0) goto L11
            androidx.appcompat.app.i.m.c(r0, r1)
            r0 = 0
            r2.f6880u0 = r0
        L11:
            if (r3 != 0) goto L2c
            java.lang.Object r0 = r2.f6881v
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L2c
            android.app.Activity r0 = (android.app.Activity) r0
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L2c
            java.lang.Object r3 = r2.f6881v
            android.app.Activity r3 = (android.app.Activity) r3
            android.window.OnBackInvokedDispatcher r3 = androidx.appcompat.app.i.m.a(r3)
            r2.f6879t0 = r3
            goto L2e
        L2c:
            r2.f6879t0 = r3
        L2e:
            r2.e1()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.i.N(android.window.OnBackInvokedDispatcher):void");
    }

    @Override // androidx.appcompat.app.g
    public void O(Toolbar toolbar) {
        if (this.f6881v instanceof Activity) {
            AbstractC0518a abstractC0518aU = u();
            if (abstractC0518aU instanceof C) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            this.f6835B = null;
            if (abstractC0518aU != null) {
                abstractC0518aU.m();
            }
            this.f6834A = null;
            if (toolbar != null) {
                z zVar = new z(toolbar, w0(), this.f6884y);
                this.f6834A = zVar;
                this.f6884y.e(zVar.f6957c);
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                this.f6884y.e(null);
            }
            w();
        }
    }

    @Override // androidx.appcompat.app.g
    public void P(int i6) {
        this.f6866g0 = i6;
    }

    final AbstractC0518a P0() {
        return this.f6834A;
    }

    @Override // androidx.appcompat.app.g
    public final void Q(CharSequence charSequence) {
        this.f6836C = charSequence;
        I i6 = this.f6837D;
        if (i6 != null) {
            i6.setWindowTitle(charSequence);
            return;
        }
        if (P0() != null) {
            P0().s(charSequence);
            return;
        }
        TextView textView = this.f6848O;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.appcompat.app.g
    public androidx.appcompat.view.b R(b.a aVar) {
        androidx.appcompat.app.e eVar;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        androidx.appcompat.view.b bVar = this.f6840G;
        if (bVar != null) {
            bVar.c();
        }
        C0141i c0141i = new C0141i(aVar);
        AbstractC0518a abstractC0518aU = u();
        if (abstractC0518aU != null) {
            androidx.appcompat.view.b bVarT = abstractC0518aU.t(c0141i);
            this.f6840G = bVarT;
            if (bVarT != null && (eVar = this.f6885z) != null) {
                eVar.onSupportActionModeStarted(bVarT);
            }
        }
        if (this.f6840G == null) {
            this.f6840G = Z0(c0141i);
        }
        e1();
        return this.f6840G;
    }

    void U0(Configuration configuration, androidx.core.os.g gVar) {
        k.d(configuration, gVar);
    }

    void V0(androidx.core.os.g gVar) {
        k.c(gVar);
    }

    final boolean W0() {
        ViewGroup viewGroup;
        return this.f6846M && (viewGroup = this.f6847N) != null && viewGroup.isLaidOut();
    }

    androidx.core.os.g Y(Context context) {
        androidx.core.os.g gVarT;
        if (Build.VERSION.SDK_INT >= 33 || (gVarT = androidx.appcompat.app.g.t()) == null) {
            return null;
        }
        androidx.core.os.g gVarU0 = u0(context.getApplicationContext().getResources().getConfiguration());
        androidx.core.os.g gVarB = w.b(gVarT, gVarU0);
        return gVarB.e() ? gVarU0 : gVarB;
    }

    boolean Y0() {
        if (this.f6879t0 == null) {
            return false;
        }
        s sVarV0 = v0(0, false);
        return (sVarV0 != null && sVarV0.f6924o) || this.f6840G != null;
    }

    androidx.appcompat.view.b Z0(b.a aVar) {
        androidx.appcompat.view.b bVarOnWindowStartingSupportActionMode;
        Context dVar;
        androidx.appcompat.app.e eVar;
        l0();
        androidx.appcompat.view.b bVar = this.f6840G;
        if (bVar != null) {
            bVar.c();
        }
        if (!(aVar instanceof C0141i)) {
            aVar = new C0141i(aVar);
        }
        androidx.appcompat.app.e eVar2 = this.f6885z;
        if (eVar2 == null || this.f6863d0) {
            bVarOnWindowStartingSupportActionMode = null;
        } else {
            try {
                bVarOnWindowStartingSupportActionMode = eVar2.onWindowStartingSupportActionMode(aVar);
            } catch (AbstractMethodError unused) {
            }
        }
        if (bVarOnWindowStartingSupportActionMode != null) {
            this.f6840G = bVarOnWindowStartingSupportActionMode;
        } else {
            if (this.f6841H == null) {
                if (this.f6855V) {
                    TypedValue typedValue = new TypedValue();
                    Resources.Theme theme = this.f6882w.getTheme();
                    theme.resolveAttribute(AbstractC1343a.f14387d, typedValue, true);
                    if (typedValue.resourceId != 0) {
                        Resources.Theme themeNewTheme = this.f6882w.getResources().newTheme();
                        themeNewTheme.setTo(theme);
                        themeNewTheme.applyStyle(typedValue.resourceId, true);
                        dVar = new androidx.appcompat.view.d(this.f6882w, 0);
                        dVar.getTheme().setTo(themeNewTheme);
                    } else {
                        dVar = this.f6882w;
                    }
                    this.f6841H = new ActionBarContextView(dVar);
                    PopupWindow popupWindow = new PopupWindow(dVar, (AttributeSet) null, AbstractC1343a.f14389f);
                    this.f6842I = popupWindow;
                    androidx.core.widget.h.b(popupWindow, 2);
                    this.f6842I.setContentView(this.f6841H);
                    this.f6842I.setWidth(-1);
                    dVar.getTheme().resolveAttribute(AbstractC1343a.f14385b, typedValue, true);
                    this.f6841H.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, dVar.getResources().getDisplayMetrics()));
                    this.f6842I.setHeight(-2);
                    this.f6843J = new d();
                } else {
                    ViewStubCompat viewStubCompat = (ViewStubCompat) this.f6847N.findViewById(d.f.f14486h);
                    if (viewStubCompat != null) {
                        viewStubCompat.setLayoutInflater(LayoutInflater.from(q0()));
                        this.f6841H = (ActionBarContextView) viewStubCompat.a();
                    }
                }
            }
            if (this.f6841H != null) {
                l0();
                this.f6841H.k();
                androidx.appcompat.view.e eVar3 = new androidx.appcompat.view.e(this.f6841H.getContext(), this.f6841H, aVar, this.f6842I == null);
                if (aVar.b(eVar3, eVar3.e())) {
                    eVar3.k();
                    this.f6841H.h(eVar3);
                    this.f6840G = eVar3;
                    if (W0()) {
                        this.f6841H.setAlpha(0.0f);
                        C0559g0 c0559g0B = X.c(this.f6841H).b(1.0f);
                        this.f6844K = c0559g0B;
                        c0559g0B.g(new e());
                    } else {
                        this.f6841H.setAlpha(1.0f);
                        this.f6841H.setVisibility(0);
                        if (this.f6841H.getParent() instanceof View) {
                            X.T((View) this.f6841H.getParent());
                        }
                    }
                    if (this.f6842I != null) {
                        this.f6883x.getDecorView().post(this.f6843J);
                    }
                } else {
                    this.f6840G = null;
                }
            }
        }
        androidx.appcompat.view.b bVar2 = this.f6840G;
        if (bVar2 != null && (eVar = this.f6885z) != null) {
            eVar.onSupportActionModeStarted(bVar2);
        }
        e1();
        return this.f6840G;
    }

    @Override // androidx.appcompat.view.menu.e.a
    public boolean a(androidx.appcompat.view.menu.e eVar, MenuItem menuItem) {
        s sVarO0;
        Window.Callback callbackX0 = x0();
        if (callbackX0 == null || this.f6863d0 || (sVarO0 = o0(eVar.D())) == null) {
            return false;
        }
        return callbackX0.onMenuItemSelected(sVarO0.f6910a, menuItem);
    }

    void a0(int i6, s sVar, Menu menu) {
        if (menu == null) {
            if (sVar == null && i6 >= 0) {
                s[] sVarArr = this.f6858Y;
                if (i6 < sVarArr.length) {
                    sVar = sVarArr[i6];
                }
            }
            if (sVar != null) {
                menu = sVar.f6919j;
            }
        }
        if ((sVar == null || sVar.f6924o) && !this.f6863d0) {
            this.f6884y.d(this.f6883x.getCallback(), i6, menu);
        }
    }

    @Override // androidx.appcompat.view.menu.e.a
    public void b(androidx.appcompat.view.menu.e eVar) {
        S0(true);
    }

    void b0(androidx.appcompat.view.menu.e eVar) {
        if (this.f6857X) {
            return;
        }
        this.f6857X = true;
        this.f6837D.i();
        Window.Callback callbackX0 = x0();
        if (callbackX0 != null && !this.f6863d0) {
            callbackX0.onPanelClosed(108, eVar);
        }
        this.f6857X = false;
    }

    void d0(int i6) {
        e0(v0(i6, true), true);
    }

    @Override // androidx.appcompat.app.g
    public void e(View view, ViewGroup.LayoutParams layoutParams) {
        m0();
        ((ViewGroup) this.f6847N.findViewById(R.id.content)).addView(view, layoutParams);
        this.f6884y.c(this.f6883x.getCallback());
    }

    void e0(s sVar, boolean z6) {
        ViewGroup viewGroup;
        I i6;
        if (z6 && sVar.f6910a == 0 && (i6 = this.f6837D) != null && i6.b()) {
            b0(sVar.f6919j);
            return;
        }
        WindowManager windowManager = (WindowManager) this.f6882w.getSystemService("window");
        if (windowManager != null && sVar.f6924o && (viewGroup = sVar.f6916g) != null) {
            windowManager.removeView(viewGroup);
            if (z6) {
                a0(sVar.f6910a, sVar, null);
            }
        }
        sVar.f6922m = false;
        sVar.f6923n = false;
        sVar.f6924o = false;
        sVar.f6917h = null;
        sVar.f6926q = true;
        if (this.f6859Z == sVar) {
            this.f6859Z = null;
        }
        if (sVar.f6910a == 0) {
            e1();
        }
    }

    void e1() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean zY0 = Y0();
            if (zY0 && this.f6880u0 == null) {
                this.f6880u0 = m.b(this.f6879t0, this);
            } else {
                if (zY0 || (onBackInvokedCallback = this.f6880u0) == null) {
                    return;
                }
                m.c(this.f6879t0, onBackInvokedCallback);
                this.f6880u0 = null;
            }
        }
    }

    @Override // androidx.appcompat.app.g
    public boolean f() {
        return U(true);
    }

    final int g1(C0569l0 c0569l0, Rect rect) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean z6;
        boolean z7;
        int iK = c0569l0 != null ? c0569l0.k() : rect != null ? rect.top : 0;
        ActionBarContextView actionBarContextView = this.f6841H;
        if (actionBarContextView == null || !(actionBarContextView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            z6 = false;
        } else {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f6841H.getLayoutParams();
            if (this.f6841H.isShown()) {
                if (this.f6875p0 == null) {
                    this.f6875p0 = new Rect();
                    this.f6876q0 = new Rect();
                }
                Rect rect2 = this.f6875p0;
                Rect rect3 = this.f6876q0;
                if (c0569l0 == null) {
                    rect2.set(rect);
                } else {
                    rect2.set(c0569l0.i(), c0569l0.k(), c0569l0.j(), c0569l0.h());
                }
                r0.a(this.f6847N, rect2, rect3);
                int i6 = rect2.top;
                int i7 = rect2.left;
                int i8 = rect2.right;
                C0569l0 c0569l0Y = X.y(this.f6847N);
                int i9 = c0569l0Y == null ? 0 : c0569l0Y.i();
                int iJ = c0569l0Y == null ? 0 : c0569l0Y.j();
                if (marginLayoutParams.topMargin == i6 && marginLayoutParams.leftMargin == i7 && marginLayoutParams.rightMargin == i8) {
                    z7 = false;
                } else {
                    marginLayoutParams.topMargin = i6;
                    marginLayoutParams.leftMargin = i7;
                    marginLayoutParams.rightMargin = i8;
                    z7 = true;
                }
                if (i6 <= 0 || this.f6849P != null) {
                    View view = this.f6849P;
                    if (view != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                        int i10 = marginLayoutParams2.height;
                        int i11 = marginLayoutParams.topMargin;
                        if (i10 != i11 || marginLayoutParams2.leftMargin != i9 || marginLayoutParams2.rightMargin != iJ) {
                            marginLayoutParams2.height = i11;
                            marginLayoutParams2.leftMargin = i9;
                            marginLayoutParams2.rightMargin = iJ;
                            this.f6849P.setLayoutParams(marginLayoutParams2);
                        }
                    }
                } else {
                    View view2 = new View(this.f6882w);
                    this.f6849P = view2;
                    view2.setVisibility(8);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, marginLayoutParams.topMargin, 51);
                    layoutParams.leftMargin = i9;
                    layoutParams.rightMargin = iJ;
                    this.f6847N.addView(this.f6849P, -1, layoutParams);
                }
                View view3 = this.f6849P;
                z = view3 != null;
                if (z && view3.getVisibility() != 0) {
                    h1(this.f6849P);
                }
                if (!this.f6854U && z) {
                    iK = 0;
                }
                z6 = z;
                z = z7;
            } else if (marginLayoutParams.topMargin != 0) {
                marginLayoutParams.topMargin = 0;
                z6 = false;
            } else {
                z6 = false;
                z = false;
            }
            if (z) {
                this.f6841H.setLayoutParams(marginLayoutParams);
            }
        }
        View view4 = this.f6849P;
        if (view4 != null) {
            view4.setVisibility(z6 ? 0 : 8);
        }
        return iK;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public View h0(View view, String str, Context context, AttributeSet attributeSet) {
        boolean z6;
        if (this.f6877r0 == null) {
            TypedArray typedArrayObtainStyledAttributes = this.f6882w.obtainStyledAttributes(d.j.f14766y0);
            String string = typedArrayObtainStyledAttributes.getString(d.j.f14550C0);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.f6877r0 = new androidx.appcompat.app.t();
            } else {
                try {
                    this.f6877r0 = (androidx.appcompat.app.t) this.f6882w.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f6877r0 = new androidx.appcompat.app.t();
                }
            }
        }
        boolean z7 = f6831w0;
        boolean zX0 = false;
        if (z7) {
            if (this.f6878s0 == null) {
                this.f6878s0 = new v();
            }
            if (this.f6878s0.a(attributeSet)) {
                z6 = true;
            } else {
                if (!(attributeSet instanceof XmlPullParser)) {
                    zX0 = X0((ViewParent) view);
                } else if (((XmlPullParser) attributeSet).getDepth() > 1) {
                    zX0 = true;
                }
                z6 = zX0;
            }
        } else {
            z6 = zX0;
        }
        return this.f6877r0.r(view, str, context, attributeSet, z6, z7, true, q0.c());
    }

    @Override // androidx.appcompat.app.g
    public Context i(Context context) {
        Context context2;
        this.f6861b0 = true;
        int iE0 = E0(context, Z());
        if (androidx.appcompat.app.g.x(context)) {
            androidx.appcompat.app.g.T(context);
        }
        androidx.core.os.g gVarY = Y(context);
        if (context instanceof ContextThemeWrapper) {
            context2 = context;
            try {
                ((ContextThemeWrapper) context2).applyOverrideConfiguration(f0(context2, iE0, gVarY, null, false));
                return context2;
            } catch (IllegalStateException unused) {
            }
        } else {
            context2 = context;
        }
        if (context2 instanceof androidx.appcompat.view.d) {
            try {
                ((androidx.appcompat.view.d) context2).a(f0(context2, iE0, gVarY, null, false));
                return context2;
            } catch (IllegalStateException unused2) {
            }
        }
        if (!f6833y0) {
            return super.i(context2);
        }
        Configuration configuration = new Configuration();
        configuration.uiMode = -1;
        configuration.fontScale = 0.0f;
        Configuration configuration2 = context2.createConfigurationContext(configuration).getResources().getConfiguration();
        Configuration configuration3 = context2.getResources().getConfiguration();
        configuration2.uiMode = configuration3.uiMode;
        Configuration configurationF0 = f0(context2, iE0, gVarY, !configuration2.equals(configuration3) ? p0(configuration2, configuration3) : null, true);
        androidx.appcompat.view.d dVar = new androidx.appcompat.view.d(context2, d.i.f14538c);
        dVar.a(configurationF0);
        try {
            if (context2.getTheme() != null) {
                f.C0155f.a(dVar.getTheme());
            }
        } catch (NullPointerException unused3) {
        }
        return super.i(dVar);
    }

    void i0() {
        androidx.appcompat.view.menu.e eVar;
        I i6 = this.f6837D;
        if (i6 != null) {
            i6.i();
        }
        if (this.f6842I != null) {
            this.f6883x.getDecorView().removeCallbacks(this.f6843J);
            if (this.f6842I.isShowing()) {
                try {
                    this.f6842I.dismiss();
                } catch (IllegalArgumentException unused) {
                }
            }
            this.f6842I = null;
        }
        l0();
        s sVarV0 = v0(0, false);
        if (sVarV0 == null || (eVar = sVarV0.f6919j) == null) {
            return;
        }
        eVar.close();
    }

    boolean j0(KeyEvent keyEvent) {
        View decorView;
        Object obj = this.f6881v;
        if (((obj instanceof AbstractC0579t.a) || (obj instanceof androidx.appcompat.app.s)) && (decorView = this.f6883x.getDecorView()) != null && AbstractC0579t.d(decorView, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 82 && this.f6884y.b(this.f6883x.getCallback(), keyEvent)) {
            return true;
        }
        int keyCode = keyEvent.getKeyCode();
        return keyEvent.getAction() == 0 ? G0(keyCode, keyEvent) : J0(keyCode, keyEvent);
    }

    void k0(int i6) {
        s sVarV0;
        s sVarV02 = v0(i6, true);
        if (sVarV02.f6919j != null) {
            Bundle bundle = new Bundle();
            sVarV02.f6919j.R(bundle);
            if (bundle.size() > 0) {
                sVarV02.f6928s = bundle;
            }
            sVarV02.f6919j.e0();
            sVarV02.f6919j.clear();
        }
        sVarV02.f6927r = true;
        sVarV02.f6926q = true;
        if ((i6 != 108 && i6 != 0) || this.f6837D == null || (sVarV0 = v0(0, false)) == null) {
            return;
        }
        sVarV0.f6922m = false;
        R0(sVarV0, null);
    }

    @Override // androidx.appcompat.app.g
    public View l(int i6) {
        m0();
        return this.f6883x.findViewById(i6);
    }

    void l0() {
        C0559g0 c0559g0 = this.f6844K;
        if (c0559g0 != null) {
            c0559g0.c();
        }
    }

    @Override // androidx.appcompat.app.g
    public Context n() {
        return this.f6882w;
    }

    s o0(Menu menu) {
        s[] sVarArr = this.f6858Y;
        int length = sVarArr != null ? sVarArr.length : 0;
        for (int i6 = 0; i6 < length; i6++) {
            s sVar = sVarArr[i6];
            if (sVar != null && sVar.f6919j == menu) {
                return sVar;
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return h0(view, str, context, attributeSet);
    }

    @Override // androidx.appcompat.app.g
    public final InterfaceC0519b p() {
        return new f();
    }

    @Override // androidx.appcompat.app.g
    public int q() {
        return this.f6865f0;
    }

    final Context q0() {
        AbstractC0518a abstractC0518aU = u();
        Context contextJ = abstractC0518aU != null ? abstractC0518aU.j() : null;
        return contextJ == null ? this.f6882w : contextJ;
    }

    @Override // androidx.appcompat.app.g
    public MenuInflater s() {
        if (this.f6835B == null) {
            y0();
            AbstractC0518a abstractC0518a = this.f6834A;
            this.f6835B = new androidx.appcompat.view.g(abstractC0518a != null ? abstractC0518a.j() : this.f6882w);
        }
        return this.f6835B;
    }

    @Override // androidx.appcompat.app.g
    public AbstractC0518a u() {
        y0();
        return this.f6834A;
    }

    androidx.core.os.g u0(Configuration configuration) {
        return k.b(configuration);
    }

    @Override // androidx.appcompat.app.g
    public void v() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f6882w);
        if (layoutInflaterFrom.getFactory() == null) {
            AbstractC0580u.a(layoutInflaterFrom, this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof i) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    protected s v0(int i6, boolean z6) {
        s[] sVarArr = this.f6858Y;
        if (sVarArr == null || sVarArr.length <= i6) {
            s[] sVarArr2 = new s[i6 + 1];
            if (sVarArr != null) {
                System.arraycopy(sVarArr, 0, sVarArr2, 0, sVarArr.length);
            }
            this.f6858Y = sVarArr2;
            sVarArr = sVarArr2;
        }
        s sVar = sVarArr[i6];
        if (sVar != null) {
            return sVar;
        }
        s sVar2 = new s(i6);
        sVarArr[i6] = sVar2;
        return sVar2;
    }

    @Override // androidx.appcompat.app.g
    public void w() {
        if (P0() == null || u().k()) {
            return;
        }
        C0(0);
    }

    final CharSequence w0() {
        Object obj = this.f6881v;
        return obj instanceof Activity ? ((Activity) obj).getTitle() : this.f6836C;
    }

    final Window.Callback x0() {
        return this.f6883x.getCallback();
    }

    @Override // androidx.appcompat.app.g
    public void y(Configuration configuration) throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        AbstractC0518a abstractC0518aU;
        if (this.f6852S && this.f6846M && (abstractC0518aU = u()) != null) {
            abstractC0518aU.l(configuration);
        }
        C0531k.b().g(this.f6882w);
        this.f6864e0 = new Configuration(this.f6882w.getResources().getConfiguration());
        V(false, false);
    }

    @Override // androidx.appcompat.app.g
    public void z(Bundle bundle) {
        String strC;
        this.f6861b0 = true;
        U(false);
        n0();
        Object obj = this.f6881v;
        if (obj instanceof Activity) {
            try {
                strC = androidx.core.app.i.c((Activity) obj);
            } catch (IllegalArgumentException unused) {
                strC = null;
            }
            if (strC != null) {
                AbstractC0518a abstractC0518aP0 = P0();
                if (abstractC0518aP0 == null) {
                    this.f6874o0 = true;
                } else {
                    abstractC0518aP0.q(true);
                }
            }
            androidx.appcompat.app.g.d(this);
        }
        this.f6864e0 = new Configuration(this.f6882w.getResources().getConfiguration());
        this.f6862c0 = true;
    }

    i(Dialog dialog, androidx.appcompat.app.e eVar) {
        this(dialog.getContext(), dialog.getWindow(), eVar, dialog);
    }

    @Override // android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    private i(Context context, Window window, androidx.appcompat.app.e eVar, Object obj) {
        androidx.appcompat.app.d dVarB1;
        this.f6844K = null;
        this.f6845L = true;
        this.f6865f0 = -100;
        this.f6873n0 = new a();
        this.f6882w = context;
        this.f6885z = eVar;
        this.f6881v = obj;
        if (this.f6865f0 == -100 && (obj instanceof Dialog) && (dVarB1 = b1()) != null) {
            this.f6865f0 = dVarB1.getDelegate().q();
        }
        if (this.f6865f0 == -100) {
            m.g gVar = f6830v0;
            Integer num = (Integer) gVar.get(obj.getClass().getName());
            if (num != null) {
                this.f6865f0 = num.intValue();
                gVar.remove(obj.getClass().getName());
            }
        }
        if (window != null) {
            X(window);
        }
        C0531k.h();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c implements ContentFrameLayout.a {
        c() {
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void onDetachedFromWindow() {
            i.this.i0();
        }

        @Override // androidx.appcompat.widget.ContentFrameLayout.a
        public void a() {
        }
    }

    @Override // androidx.appcompat.app.g
    public void D(Bundle bundle) {
    }

    void N0(ViewGroup viewGroup) {
    }
}
