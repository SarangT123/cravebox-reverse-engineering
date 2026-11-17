package N0;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    InterfaceC0069a f3352a;

    /* renamed from: b, reason: collision with root package name */
    final float f3353b;

    /* renamed from: c, reason: collision with root package name */
    boolean f3354c;

    /* renamed from: d, reason: collision with root package name */
    boolean f3355d;

    /* renamed from: e, reason: collision with root package name */
    long f3356e;

    /* renamed from: f, reason: collision with root package name */
    float f3357f;

    /* renamed from: g, reason: collision with root package name */
    float f3358g;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: N0.a$a, reason: collision with other inner class name */
    public interface InterfaceC0069a {
        boolean e();
    }

    public a(Context context) {
        this.f3353b = ViewConfiguration.get(context).getScaledTouchSlop();
        a();
    }

    public static a c(Context context) {
        return new a(context);
    }

    public void a() {
        this.f3352a = null;
        e();
    }

    public boolean b() {
        return this.f3354c;
    }

    public boolean d(MotionEvent motionEvent) {
        InterfaceC0069a interfaceC0069a;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f3354c = true;
            this.f3355d = true;
            this.f3356e = motionEvent.getEventTime();
            this.f3357f = motionEvent.getX();
            this.f3358g = motionEvent.getY();
        } else if (action == 1) {
            this.f3354c = false;
            if (Math.abs(motionEvent.getX() - this.f3357f) > this.f3353b || Math.abs(motionEvent.getY() - this.f3358g) > this.f3353b) {
                this.f3355d = false;
            }
            if (this.f3355d && motionEvent.getEventTime() - this.f3356e <= ViewConfiguration.getLongPressTimeout() && (interfaceC0069a = this.f3352a) != null) {
                interfaceC0069a.e();
            }
            this.f3355d = false;
        } else if (action != 2) {
            if (action == 3) {
                this.f3354c = false;
                this.f3355d = false;
            }
        } else if (Math.abs(motionEvent.getX() - this.f3357f) > this.f3353b || Math.abs(motionEvent.getY() - this.f3358g) > this.f3353b) {
            this.f3355d = false;
        }
        return true;
    }

    public void e() {
        this.f3354c = false;
        this.f3355d = false;
    }

    public void f(InterfaceC0069a interfaceC0069a) {
        this.f3352a = interfaceC0069a;
    }
}
