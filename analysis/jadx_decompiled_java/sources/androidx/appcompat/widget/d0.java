package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d0 extends ContextWrapper {

    /* renamed from: c, reason: collision with root package name */
    private static final Object f7648c = new Object();

    /* renamed from: d, reason: collision with root package name */
    private static ArrayList f7649d;

    /* renamed from: a, reason: collision with root package name */
    private final Resources f7650a;

    /* renamed from: b, reason: collision with root package name */
    private final Resources.Theme f7651b;

    private d0(Context context) {
        super(context);
        if (!q0.c()) {
            this.f7650a = new f0(this, context.getResources());
            this.f7651b = null;
            return;
        }
        q0 q0Var = new q0(this, context.getResources());
        this.f7650a = q0Var;
        Resources.Theme themeNewTheme = q0Var.newTheme();
        this.f7651b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    private static boolean a(Context context) {
        return ((context instanceof d0) || (context.getResources() instanceof f0) || (context.getResources() instanceof q0) || !q0.c()) ? false : true;
    }

    public static Context b(Context context) {
        if (!a(context)) {
            return context;
        }
        synchronized (f7648c) {
            try {
                ArrayList arrayList = f7649d;
                if (arrayList == null) {
                    f7649d = new ArrayList();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference weakReference = (WeakReference) f7649d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f7649d.remove(size);
                        }
                    }
                    for (int size2 = f7649d.size() - 1; size2 >= 0; size2--) {
                        WeakReference weakReference2 = (WeakReference) f7649d.get(size2);
                        d0 d0Var = weakReference2 != null ? (d0) weakReference2.get() : null;
                        if (d0Var != null && d0Var.getBaseContext() == context) {
                            return d0Var;
                        }
                    }
                }
                d0 d0Var2 = new d0(context);
                f7649d.add(new WeakReference(d0Var2));
                return d0Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f7650a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f7650a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f7651b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i6) {
        Resources.Theme theme = this.f7651b;
        if (theme == null) {
            super.setTheme(i6);
        } else {
            theme.applyStyle(i6, true);
        }
    }
}
