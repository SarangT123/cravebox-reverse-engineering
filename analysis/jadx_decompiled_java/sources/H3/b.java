package H3;

import H3.o;
import android.content.Context;
import android.os.Bundle;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import kotlin.jvm.internal.DefaultConstructorMarker;
import n5.AbstractC1733c;
import n5.C1731a;
import n5.EnumC1734d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b implements o {

    /* renamed from: b, reason: collision with root package name */
    private static final a f1851b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Bundle f1852a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public b(Context appContext) {
        kotlin.jvm.internal.m.f(appContext, "appContext");
        Bundle bundle = appContext.getPackageManager().getApplicationInfo(appContext.getPackageName(), IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT).metaData;
        this.f1852a = bundle == null ? Bundle.EMPTY : bundle;
    }

    @Override // H3.o
    public Boolean a() {
        if (this.f1852a.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(this.f1852a.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    @Override // H3.o
    public C1731a b() {
        if (this.f1852a.containsKey("firebase_sessions_sessions_restart_timeout")) {
            return C1731a.i(AbstractC1733c.h(this.f1852a.getInt("firebase_sessions_sessions_restart_timeout"), EnumC1734d.f16719q));
        }
        return null;
    }

    @Override // H3.o
    public Object c(X4.e eVar) {
        return o.a.a(this, eVar);
    }

    @Override // H3.o
    public Double d() {
        if (this.f1852a.containsKey("firebase_sessions_sampling_rate")) {
            return Double.valueOf(this.f1852a.getDouble("firebase_sessions_sampling_rate"));
        }
        return null;
    }
}
