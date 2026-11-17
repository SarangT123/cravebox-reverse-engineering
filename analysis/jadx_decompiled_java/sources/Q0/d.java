package Q0;

import Q0.b;
import S4.v;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d extends Q0.a {

    /* renamed from: p, reason: collision with root package name */
    public static final a f3888p = new a(null);

    /* renamed from: o, reason: collision with root package name */
    private final List f3889o = new ArrayList(2);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public final synchronized void D(b listener) {
        kotlin.jvm.internal.m.f(listener, "listener");
        this.f3889o.remove(listener);
    }

    @Override // Q0.a, Q0.b
    public void h(String id, Object obj, b.a aVar) {
        kotlin.jvm.internal.m.f(id, "id");
        int size = this.f3889o.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                try {
                    ((b) this.f3889o.get(i6)).h(id, obj, aVar);
                    v vVar = v.f4429a;
                } catch (Exception e6) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onFinalImageSet", e6);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // Q0.a, Q0.b
    public void i(String id, Throwable th, b.a aVar) {
        kotlin.jvm.internal.m.f(id, "id");
        int size = this.f3889o.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                try {
                    ((b) this.f3889o.get(i6)).i(id, th, aVar);
                    v vVar = v.f4429a;
                } catch (Exception e6) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onFailure", e6);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // Q0.a, Q0.b
    public void k(String id, b.a aVar) {
        kotlin.jvm.internal.m.f(id, "id");
        int size = this.f3889o.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                try {
                    ((b) this.f3889o.get(i6)).k(id, aVar);
                    v vVar = v.f4429a;
                } catch (Exception e6) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onRelease", e6);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // Q0.a, Q0.b
    public void onIntermediateImageSet(String id, Object obj) {
        kotlin.jvm.internal.m.f(id, "id");
        int size = this.f3889o.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                try {
                    ((b) this.f3889o.get(i6)).onIntermediateImageSet(id, obj);
                    v vVar = v.f4429a;
                } catch (Exception e6) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onIntermediateImageSet", e6);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // Q0.a, Q0.b
    public void t(String id, Object obj, b.a aVar) {
        kotlin.jvm.internal.m.f(id, "id");
        int size = this.f3889o.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                try {
                    ((b) this.f3889o.get(i6)).t(id, obj, aVar);
                    v vVar = v.f4429a;
                } catch (Exception e6) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onSubmit", e6);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    @Override // Q0.a, Q0.b
    public void x(String id) {
        kotlin.jvm.internal.m.f(id, "id");
        int size = this.f3889o.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                try {
                    ((b) this.f3889o.get(i6)).x(id);
                    v vVar = v.f4429a;
                } catch (Exception e6) {
                    Log.e("FwdControllerListener2", "InternalListener exception in onIntermediateImageFailed", e6);
                }
            } catch (IndexOutOfBoundsException unused) {
                return;
            }
        }
    }

    public final synchronized void y(b listener) {
        kotlin.jvm.internal.m.f(listener, "listener");
        this.f3889o.add(listener);
    }
}
