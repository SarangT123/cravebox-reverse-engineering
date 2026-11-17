package c2;

import android.content.ComponentName;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    private final String f9677a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9678b;

    /* renamed from: c, reason: collision with root package name */
    private final ComponentName f9679c;

    /* renamed from: d, reason: collision with root package name */
    private final int f9680d;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f9681e;

    public j0(String str, String str2, int i6, boolean z6) {
        AbstractC0733p.f(str);
        this.f9677a = str;
        AbstractC0733p.f(str2);
        this.f9678b = str2;
        this.f9679c = null;
        this.f9680d = 4225;
        this.f9681e = z6;
    }

    public final String a() {
        return this.f9677a;
    }

    public final String b() {
        return this.f9678b;
    }

    public final ComponentName c() {
        return this.f9679c;
    }

    public final boolean d() {
        return this.f9681e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j0)) {
            return false;
        }
        j0 j0Var = (j0) obj;
        return AbstractC0731n.a(this.f9677a, j0Var.f9677a) && AbstractC0731n.a(this.f9678b, j0Var.f9678b) && AbstractC0731n.a(this.f9679c, j0Var.f9679c) && this.f9681e == j0Var.f9681e;
    }

    public final int hashCode() {
        return AbstractC0731n.b(this.f9677a, this.f9678b, this.f9679c, 4225, Boolean.valueOf(this.f9681e));
    }

    public final String toString() {
        String str = this.f9677a;
        if (str != null) {
            return str;
        }
        ComponentName componentName = this.f9679c;
        AbstractC0733p.l(componentName);
        return componentName.flattenToString();
    }
}
