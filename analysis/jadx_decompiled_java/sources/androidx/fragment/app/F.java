package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.AbstractC0631g;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class F {

    /* renamed from: a, reason: collision with root package name */
    private final o f8778a;

    /* renamed from: b, reason: collision with root package name */
    private final ClassLoader f8779b;

    /* renamed from: d, reason: collision with root package name */
    int f8781d;

    /* renamed from: e, reason: collision with root package name */
    int f8782e;

    /* renamed from: f, reason: collision with root package name */
    int f8783f;

    /* renamed from: g, reason: collision with root package name */
    int f8784g;

    /* renamed from: h, reason: collision with root package name */
    int f8785h;

    /* renamed from: i, reason: collision with root package name */
    boolean f8786i;

    /* renamed from: k, reason: collision with root package name */
    String f8788k;

    /* renamed from: l, reason: collision with root package name */
    int f8789l;

    /* renamed from: m, reason: collision with root package name */
    CharSequence f8790m;

    /* renamed from: n, reason: collision with root package name */
    int f8791n;

    /* renamed from: o, reason: collision with root package name */
    CharSequence f8792o;

    /* renamed from: p, reason: collision with root package name */
    ArrayList f8793p;

    /* renamed from: q, reason: collision with root package name */
    ArrayList f8794q;

    /* renamed from: s, reason: collision with root package name */
    ArrayList f8796s;

    /* renamed from: c, reason: collision with root package name */
    ArrayList f8780c = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    boolean f8787j = true;

    /* renamed from: r, reason: collision with root package name */
    boolean f8795r = false;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        int f8797a;

        /* renamed from: b, reason: collision with root package name */
        Fragment f8798b;

        /* renamed from: c, reason: collision with root package name */
        boolean f8799c;

        /* renamed from: d, reason: collision with root package name */
        int f8800d;

        /* renamed from: e, reason: collision with root package name */
        int f8801e;

        /* renamed from: f, reason: collision with root package name */
        int f8802f;

        /* renamed from: g, reason: collision with root package name */
        int f8803g;

        /* renamed from: h, reason: collision with root package name */
        AbstractC0631g.b f8804h;

        /* renamed from: i, reason: collision with root package name */
        AbstractC0631g.b f8805i;

        a() {
        }

        a(int i6, Fragment fragment) {
            this.f8797a = i6;
            this.f8798b = fragment;
            this.f8799c = false;
            AbstractC0631g.b bVar = AbstractC0631g.b.RESUMED;
            this.f8804h = bVar;
            this.f8805i = bVar;
        }

        a(int i6, Fragment fragment, boolean z6) {
            this.f8797a = i6;
            this.f8798b = fragment;
            this.f8799c = z6;
            AbstractC0631g.b bVar = AbstractC0631g.b.RESUMED;
            this.f8804h = bVar;
            this.f8805i = bVar;
        }
    }

    F(o oVar, ClassLoader classLoader) {
        this.f8778a = oVar;
        this.f8779b = classLoader;
    }

    public F b(int i6, Fragment fragment, String str) {
        k(i6, fragment, str, 1);
        return this;
    }

    F c(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        return b(viewGroup.getId(), fragment, str);
    }

    public F d(Fragment fragment, String str) {
        k(0, fragment, str, 1);
        return this;
    }

    void e(a aVar) {
        this.f8780c.add(aVar);
        aVar.f8800d = this.f8781d;
        aVar.f8801e = this.f8782e;
        aVar.f8802f = this.f8783f;
        aVar.f8803g = this.f8784g;
    }

    public abstract int f();

    public abstract int g();

    public abstract void h();

    public abstract void i();

    public F j() {
        if (this.f8786i) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.f8787j = false;
        return this;
    }

    void k(int i6, Fragment fragment, String str, int i7) {
        String str2 = fragment.mPreviousWho;
        if (str2 != null) {
            G.b.f(fragment, str2);
        }
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str3 = fragment.mTag;
            if (str3 != null && !str.equals(str3)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i6 != 0) {
            if (i6 == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i8 = fragment.mFragmentId;
            if (i8 != 0 && i8 != i6) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i6);
            }
            fragment.mFragmentId = i6;
            fragment.mContainerId = i6;
        }
        e(new a(i7, fragment));
    }

    public F l(Fragment fragment) {
        e(new a(3, fragment));
        return this;
    }

    public F m(boolean z6) {
        this.f8795r = z6;
        return this;
    }
}
