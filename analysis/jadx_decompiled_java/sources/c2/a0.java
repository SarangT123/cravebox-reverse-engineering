package c2;

import android.util.Log;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a0 {

    /* renamed from: a, reason: collision with root package name */
    private Object f9583a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f9584b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC0720c f9585c;

    public a0(AbstractC0720c abstractC0720c, Object obj) {
        Objects.requireNonNull(abstractC0720c);
        this.f9585c = abstractC0720c;
        this.f9583a = obj;
        this.f9584b = false;
    }

    protected abstract void a(Object obj);

    public final void b() {
        Object obj;
        synchronized (this) {
            try {
                obj = this.f9583a;
                if (this.f9584b) {
                    String string = toString();
                    StringBuilder sb = new StringBuilder(string.length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(string);
                    sb.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            a(obj);
        }
        synchronized (this) {
            this.f9584b = true;
        }
        c();
    }

    public final void c() {
        d();
        AbstractC0720c abstractC0720c = this.f9585c;
        synchronized (abstractC0720c.c0()) {
            abstractC0720c.c0().remove(this);
        }
    }

    public final void d() {
        synchronized (this) {
            this.f9583a = null;
        }
    }
}
