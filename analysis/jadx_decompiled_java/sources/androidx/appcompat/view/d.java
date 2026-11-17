package androidx.appcompat.view;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d extends ContextWrapper {

    /* renamed from: f, reason: collision with root package name */
    private static Configuration f6973f;

    /* renamed from: a, reason: collision with root package name */
    private int f6974a;

    /* renamed from: b, reason: collision with root package name */
    private Resources.Theme f6975b;

    /* renamed from: c, reason: collision with root package name */
    private LayoutInflater f6976c;

    /* renamed from: d, reason: collision with root package name */
    private Configuration f6977d;

    /* renamed from: e, reason: collision with root package name */
    private Resources f6978e;

    public d(Context context, int i6) {
        super(context);
        this.f6974a = i6;
    }

    private Resources b() {
        if (this.f6978e == null) {
            Configuration configuration = this.f6977d;
            if (configuration == null || (Build.VERSION.SDK_INT >= 26 && e(configuration))) {
                this.f6978e = super.getResources();
            } else {
                this.f6978e = createConfigurationContext(this.f6977d).getResources();
            }
        }
        return this.f6978e;
    }

    private void d() {
        boolean z6 = this.f6975b == null;
        if (z6) {
            this.f6975b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f6975b.setTo(theme);
            }
        }
        f(this.f6975b, this.f6974a, z6);
    }

    private static boolean e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f6973f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f6973f = configuration2;
        }
        return configuration.equals(f6973f);
    }

    public void a(Configuration configuration) {
        if (this.f6978e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f6977d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f6977d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    public int c() {
        return this.f6974a;
    }

    protected void f(Resources.Theme theme, int i6, boolean z6) {
        theme.applyStyle(i6, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f6976c == null) {
            this.f6976c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f6976c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f6975b;
        if (theme != null) {
            return theme;
        }
        if (this.f6974a == 0) {
            this.f6974a = d.i.f14539d;
        }
        d();
        return this.f6975b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i6) {
        if (this.f6974a != i6) {
            this.f6974a = i6;
            d();
        }
    }

    public d(Context context, Resources.Theme theme) {
        super(context);
        this.f6975b = theme;
    }
}
