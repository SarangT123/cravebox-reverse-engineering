package androidx.core.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.views.progressbar.ProgressBarContainerView;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.core.view.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0574o {

    /* renamed from: a, reason: collision with root package name */
    private final Context f8180a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC0576p f8181b;

    /* renamed from: c, reason: collision with root package name */
    private final b f8182c;

    /* renamed from: d, reason: collision with root package name */
    private final a f8183d;

    /* renamed from: e, reason: collision with root package name */
    private VelocityTracker f8184e;

    /* renamed from: f, reason: collision with root package name */
    private float f8185f;

    /* renamed from: g, reason: collision with root package name */
    private int f8186g;

    /* renamed from: h, reason: collision with root package name */
    private int f8187h;

    /* renamed from: i, reason: collision with root package name */
    private int f8188i;

    /* renamed from: j, reason: collision with root package name */
    private final int[] f8189j;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.o$a */
    interface a {
        float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i6);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.o$b */
    interface b {
        void a(Context context, int[] iArr, MotionEvent motionEvent, int i6);
    }

    public C0574o(Context context, InterfaceC0576p interfaceC0576p) {
        this(context, interfaceC0576p, new b() { // from class: androidx.core.view.m
            @Override // androidx.core.view.C0574o.b
            public final void a(Context context2, int[] iArr, MotionEvent motionEvent, int i6) {
                C0574o.c(context2, iArr, motionEvent, i6);
            }
        }, new a() { // from class: androidx.core.view.n
            @Override // androidx.core.view.C0574o.a
            public final float a(VelocityTracker velocityTracker, MotionEvent motionEvent, int i6) {
                return C0574o.f(velocityTracker, motionEvent, i6);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(Context context, int[] iArr, MotionEvent motionEvent, int i6) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        iArr[0] = AbstractC0549b0.g(context, viewConfiguration, motionEvent.getDeviceId(), i6, motionEvent.getSource());
        iArr[1] = AbstractC0549b0.f(context, viewConfiguration, motionEvent.getDeviceId(), i6, motionEvent.getSource());
    }

    private boolean d(MotionEvent motionEvent, int i6) {
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.f8187h == source && this.f8188i == deviceId && this.f8186g == i6) {
            return false;
        }
        this.f8182c.a(this.f8180a, this.f8189j, motionEvent, i6);
        this.f8187h = source;
        this.f8188i = deviceId;
        this.f8186g = i6;
        return true;
    }

    private float e(MotionEvent motionEvent, int i6) {
        if (this.f8184e == null) {
            this.f8184e = VelocityTracker.obtain();
        }
        return this.f8183d.a(this.f8184e, motionEvent, i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float f(VelocityTracker velocityTracker, MotionEvent motionEvent, int i6) {
        U.a(velocityTracker, motionEvent);
        U.b(velocityTracker, ProgressBarContainerView.MAX_PROGRESS);
        return U.d(velocityTracker, i6);
    }

    public void g(MotionEvent motionEvent, int i6) {
        boolean zD = d(motionEvent, i6);
        if (this.f8189j[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.f8184e;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f8184e = null;
                return;
            }
            return;
        }
        float fE = e(motionEvent, i6) * this.f8181b.b();
        float fSignum = Math.signum(fE);
        if (zD || (fSignum != Math.signum(this.f8185f) && fSignum != 0.0f)) {
            this.f8181b.c();
        }
        float fAbs = Math.abs(fE);
        int[] iArr = this.f8189j;
        if (fAbs < iArr[0]) {
            return;
        }
        float fMax = Math.max(-r6, Math.min(fE, iArr[1]));
        this.f8185f = this.f8181b.a(fMax) ? fMax : 0.0f;
    }

    C0574o(Context context, InterfaceC0576p interfaceC0576p, b bVar, a aVar) {
        this.f8186g = -1;
        this.f8187h = -1;
        this.f8188i = -1;
        this.f8189j = new int[]{ViewDefaults.NUMBER_OF_LINES, 0};
        this.f8180a = context;
        this.f8181b = interfaceC0576p;
        this.f8182c = bVar;
        this.f8183d = aVar;
    }
}
