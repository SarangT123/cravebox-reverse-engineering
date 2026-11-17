package T1;

import android.os.Bundle;
import c2.AbstractC0731n;
import com.google.android.gms.common.api.a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g implements a.d {

    /* renamed from: p, reason: collision with root package name */
    public static final g f4477p = new g(new f());

    /* renamed from: m, reason: collision with root package name */
    private final String f4478m = null;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f4479n;

    /* renamed from: o, reason: collision with root package name */
    private final String f4480o;

    public g(f fVar) {
        this.f4479n = fVar.f4475a.booleanValue();
        this.f4480o = fVar.f4476b;
    }

    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putString("consumer_package", null);
        bundle.putBoolean("force_save_dialog", this.f4479n);
        bundle.putString("log_session_id", this.f4480o);
        return bundle;
    }

    final /* synthetic */ boolean b() {
        return this.f4479n;
    }

    final /* synthetic */ String c() {
        return this.f4480o;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return AbstractC0731n.a(null, null) && this.f4479n == gVar.f4479n && AbstractC0731n.a(this.f4480o, gVar.f4480o);
    }

    public final int hashCode() {
        return AbstractC0731n.b(null, Boolean.valueOf(this.f4479n), this.f4480o);
    }
}
