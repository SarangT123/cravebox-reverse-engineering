package O;

import S4.l;
import S4.v;
import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import androidx.privacysandbox.ads.adservices.measurement.m;
import androidx.privacysandbox.ads.adservices.measurement.n;
import androidx.privacysandbox.ads.adservices.measurement.o;
import com.google.common.util.concurrent.d;
import kotlin.coroutines.jvm.internal.k;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import o5.AbstractC1767i;
import o5.K;
import o5.L;
import o5.Z;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final b f3463a = new b(null);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: O.a$a, reason: collision with other inner class name */
    private static final class C0070a extends a {

        /* renamed from: b, reason: collision with root package name */
        private final androidx.privacysandbox.ads.adservices.measurement.b f3464b;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: O.a$a$a, reason: collision with other inner class name */
        static final class C0071a extends k implements Function2 {

            /* renamed from: m, reason: collision with root package name */
            int f3465m;

            C0071a(androidx.privacysandbox.ads.adservices.measurement.a aVar, X4.e eVar) {
                super(2, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final X4.e create(Object obj, X4.e eVar) {
                return C0070a.this.new C0071a(null, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Y4.b.e();
                int i6 = this.f3465m;
                if (i6 == 0) {
                    l.b(obj);
                    androidx.privacysandbox.ads.adservices.measurement.b bVar = C0070a.this.f3464b;
                    this.f3465m = 1;
                    if (bVar.a(null, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.b(obj);
                }
                return v.f4429a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(K k6, X4.e eVar) {
                return ((C0071a) create(k6, eVar)).invokeSuspend(v.f4429a);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: O.a$a$b */
        static final class b extends k implements Function2 {

            /* renamed from: m, reason: collision with root package name */
            int f3467m;

            b(X4.e eVar) {
                super(2, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final X4.e create(Object obj, X4.e eVar) {
                return C0070a.this.new b(eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Y4.b.e();
                int i6 = this.f3467m;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.b(obj);
                    return obj;
                }
                l.b(obj);
                androidx.privacysandbox.ads.adservices.measurement.b bVar = C0070a.this.f3464b;
                this.f3467m = 1;
                Object objB = bVar.b(this);
                return objB == objE ? objE : objB;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(K k6, X4.e eVar) {
                return ((b) create(k6, eVar)).invokeSuspend(v.f4429a);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: O.a$a$c */
        static final class c extends k implements Function2 {

            /* renamed from: m, reason: collision with root package name */
            int f3469m;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ Uri f3471o;

            /* renamed from: p, reason: collision with root package name */
            final /* synthetic */ InputEvent f3472p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(Uri uri, InputEvent inputEvent, X4.e eVar) {
                super(2, eVar);
                this.f3471o = uri;
                this.f3472p = inputEvent;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final X4.e create(Object obj, X4.e eVar) {
                return C0070a.this.new c(this.f3471o, this.f3472p, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Y4.b.e();
                int i6 = this.f3469m;
                if (i6 == 0) {
                    l.b(obj);
                    androidx.privacysandbox.ads.adservices.measurement.b bVar = C0070a.this.f3464b;
                    Uri uri = this.f3471o;
                    InputEvent inputEvent = this.f3472p;
                    this.f3469m = 1;
                    if (bVar.c(uri, inputEvent, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.b(obj);
                }
                return v.f4429a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(K k6, X4.e eVar) {
                return ((c) create(k6, eVar)).invokeSuspend(v.f4429a);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: O.a$a$d */
        static final class d extends k implements Function2 {

            /* renamed from: m, reason: collision with root package name */
            int f3473m;

            d(m mVar, X4.e eVar) {
                super(2, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final X4.e create(Object obj, X4.e eVar) {
                return C0070a.this.new d(null, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Y4.b.e();
                int i6 = this.f3473m;
                if (i6 == 0) {
                    l.b(obj);
                    androidx.privacysandbox.ads.adservices.measurement.b bVar = C0070a.this.f3464b;
                    this.f3473m = 1;
                    if (bVar.d(null, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.b(obj);
                }
                return v.f4429a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(K k6, X4.e eVar) {
                return ((d) create(k6, eVar)).invokeSuspend(v.f4429a);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: O.a$a$e */
        static final class e extends k implements Function2 {

            /* renamed from: m, reason: collision with root package name */
            int f3475m;

            /* renamed from: o, reason: collision with root package name */
            final /* synthetic */ Uri f3477o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            e(Uri uri, X4.e eVar) {
                super(2, eVar);
                this.f3477o = uri;
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final X4.e create(Object obj, X4.e eVar) {
                return C0070a.this.new e(this.f3477o, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Y4.b.e();
                int i6 = this.f3475m;
                if (i6 == 0) {
                    l.b(obj);
                    androidx.privacysandbox.ads.adservices.measurement.b bVar = C0070a.this.f3464b;
                    Uri uri = this.f3477o;
                    this.f3475m = 1;
                    if (bVar.e(uri, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.b(obj);
                }
                return v.f4429a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(K k6, X4.e eVar) {
                return ((e) create(k6, eVar)).invokeSuspend(v.f4429a);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: O.a$a$f */
        static final class f extends k implements Function2 {

            /* renamed from: m, reason: collision with root package name */
            int f3478m;

            f(n nVar, X4.e eVar) {
                super(2, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final X4.e create(Object obj, X4.e eVar) {
                return C0070a.this.new f(null, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Y4.b.e();
                int i6 = this.f3478m;
                if (i6 == 0) {
                    l.b(obj);
                    androidx.privacysandbox.ads.adservices.measurement.b bVar = C0070a.this.f3464b;
                    this.f3478m = 1;
                    if (bVar.f(null, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.b(obj);
                }
                return v.f4429a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(K k6, X4.e eVar) {
                return ((f) create(k6, eVar)).invokeSuspend(v.f4429a);
            }
        }

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: O.a$a$g */
        static final class g extends k implements Function2 {

            /* renamed from: m, reason: collision with root package name */
            int f3480m;

            g(o oVar, X4.e eVar) {
                super(2, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final X4.e create(Object obj, X4.e eVar) {
                return C0070a.this.new g(null, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object objE = Y4.b.e();
                int i6 = this.f3480m;
                if (i6 == 0) {
                    l.b(obj);
                    androidx.privacysandbox.ads.adservices.measurement.b bVar = C0070a.this.f3464b;
                    this.f3480m = 1;
                    if (bVar.g(null, this) == objE) {
                        return objE;
                    }
                } else {
                    if (i6 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    l.b(obj);
                }
                return v.f4429a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(K k6, X4.e eVar) {
                return ((g) create(k6, eVar)).invokeSuspend(v.f4429a);
            }
        }

        public C0070a(androidx.privacysandbox.ads.adservices.measurement.b mMeasurementManager) {
            kotlin.jvm.internal.m.f(mMeasurementManager, "mMeasurementManager");
            this.f3464b = mMeasurementManager;
        }

        @Override // O.a
        public com.google.common.util.concurrent.d b() {
            return N.b.c(AbstractC1767i.b(L.a(Z.a()), null, null, new b(null), 3, null), null, 1, null);
        }

        @Override // O.a
        public com.google.common.util.concurrent.d c(Uri trigger) {
            kotlin.jvm.internal.m.f(trigger, "trigger");
            return N.b.c(AbstractC1767i.b(L.a(Z.a()), null, null, new e(trigger, null), 3, null), null, 1, null);
        }

        public com.google.common.util.concurrent.d e(androidx.privacysandbox.ads.adservices.measurement.a deletionRequest) {
            kotlin.jvm.internal.m.f(deletionRequest, "deletionRequest");
            return N.b.c(AbstractC1767i.b(L.a(Z.a()), null, null, new C0071a(deletionRequest, null), 3, null), null, 1, null);
        }

        public com.google.common.util.concurrent.d f(Uri attributionSource, InputEvent inputEvent) {
            kotlin.jvm.internal.m.f(attributionSource, "attributionSource");
            return N.b.c(AbstractC1767i.b(L.a(Z.a()), null, null, new c(attributionSource, inputEvent, null), 3, null), null, 1, null);
        }

        public com.google.common.util.concurrent.d g(m request) {
            kotlin.jvm.internal.m.f(request, "request");
            return N.b.c(AbstractC1767i.b(L.a(Z.a()), null, null, new d(request, null), 3, null), null, 1, null);
        }

        public com.google.common.util.concurrent.d h(n request) {
            kotlin.jvm.internal.m.f(request, "request");
            return N.b.c(AbstractC1767i.b(L.a(Z.a()), null, null, new f(request, null), 3, null), null, 1, null);
        }

        public com.google.common.util.concurrent.d i(o request) {
            kotlin.jvm.internal.m.f(request, "request");
            return N.b.c(AbstractC1767i.b(L.a(Z.a()), null, null, new g(request, null), 3, null), null, 1, null);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final a a(Context context) {
            kotlin.jvm.internal.m.f(context, "context");
            androidx.privacysandbox.ads.adservices.measurement.b bVarA = androidx.privacysandbox.ads.adservices.measurement.b.f9229a.a(context);
            if (bVarA != null) {
                return new C0070a(bVarA);
            }
            return null;
        }

        private b() {
        }
    }

    public static final a a(Context context) {
        return f3463a.a(context);
    }

    public abstract d b();

    public abstract d c(Uri uri);
}
