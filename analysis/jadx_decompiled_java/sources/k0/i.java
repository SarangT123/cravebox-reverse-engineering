package k0;

import android.net.Uri;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class i implements d {

    /* renamed from: a, reason: collision with root package name */
    final String f16031a;

    /* renamed from: b, reason: collision with root package name */
    final boolean f16032b;

    public i(String str) {
        this(str, false);
    }

    @Override // k0.d
    public boolean a(Uri uri) {
        return this.f16031a.contains(uri.toString());
    }

    @Override // k0.d
    public boolean b() {
        return this.f16032b;
    }

    @Override // k0.d
    public String c() {
        return this.f16031a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            return this.f16031a.equals(((i) obj).f16031a);
        }
        return false;
    }

    public int hashCode() {
        return this.f16031a.hashCode();
    }

    public String toString() {
        return this.f16031a;
    }

    public i(String str, boolean z6) {
        this.f16031a = (String) AbstractC1825k.g(str);
        this.f16032b = z6;
    }
}
