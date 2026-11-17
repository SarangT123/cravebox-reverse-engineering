package androidx.privacysandbox.ads.adservices.measurement;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.InputEvent;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final a f9229a = new a(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: androidx.privacysandbox.ads.adservices.measurement.b$a$a, reason: collision with other inner class name */
        static final class C0186a extends kotlin.jvm.internal.n implements Function1 {

            /* renamed from: n, reason: collision with root package name */
            final /* synthetic */ Context f9230n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0186a(Context context) {
                super(1);
                this.f9230n = context;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final d d(Context it) {
                kotlin.jvm.internal.m.f(it, "it");
                return new d(this.f9230n);
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final b a(Context context) {
            kotlin.jvm.internal.m.f(context, "context");
            StringBuilder sb = new StringBuilder();
            sb.append("AdServicesInfo.version=");
            M.b bVar = M.b.f3152a;
            sb.append(bVar.a());
            Log.d("MeasurementManager", sb.toString());
            if (bVar.a() >= 5) {
                return new g(context);
            }
            if (bVar.b() >= 9) {
                return (b) M.c.f3155a.a(context, "MeasurementManager", new C0186a(context));
            }
            return null;
        }

        private a() {
        }
    }

    public abstract Object a(androidx.privacysandbox.ads.adservices.measurement.a aVar, X4.e eVar);

    public abstract Object b(X4.e eVar);

    public abstract Object c(Uri uri, InputEvent inputEvent, X4.e eVar);

    public abstract Object d(m mVar, X4.e eVar);

    public abstract Object e(Uri uri, X4.e eVar);

    public abstract Object f(n nVar, X4.e eVar);

    public abstract Object g(o oVar, X4.e eVar);
}
