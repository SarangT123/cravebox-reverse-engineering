package k0;

import android.net.Uri;
import java.util.List;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f implements d {

    /* renamed from: a, reason: collision with root package name */
    final List f16028a;

    public f(List list) {
        this.f16028a = (List) AbstractC1825k.g(list);
    }

    @Override // k0.d
    public boolean a(Uri uri) {
        for (int i6 = 0; i6 < this.f16028a.size(); i6++) {
            if (((d) this.f16028a.get(i6)).a(uri)) {
                return true;
            }
        }
        return false;
    }

    @Override // k0.d
    public boolean b() {
        return false;
    }

    @Override // k0.d
    public String c() {
        return ((d) this.f16028a.get(0)).c();
    }

    public List d() {
        return this.f16028a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            return this.f16028a.equals(((f) obj).f16028a);
        }
        return false;
    }

    public int hashCode() {
        return this.f16028a.hashCode();
    }

    public String toString() {
        return "MultiCacheKey:" + this.f16028a.toString();
    }
}
