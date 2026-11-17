package i2;

import android.content.Context;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: i2.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1582e {

    /* renamed from: b, reason: collision with root package name */
    private static final C1582e f15780b = new C1582e();

    /* renamed from: a, reason: collision with root package name */
    private C1581d f15781a = null;

    public static C1581d a(Context context) {
        return f15780b.b(context);
    }

    public final synchronized C1581d b(Context context) {
        try {
            if (this.f15781a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f15781a = new C1581d(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f15781a;
    }
}
