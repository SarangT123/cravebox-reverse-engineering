package F5;

import T4.C0383h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    private final C0383h f1211a = new C0383h();

    /* renamed from: b, reason: collision with root package name */
    private int f1212b;

    protected final void a(char[] array) {
        kotlin.jvm.internal.m.f(array, "array");
        synchronized (this) {
            try {
                if (this.f1212b + array.length < c.f1209a) {
                    this.f1212b += array.length;
                    this.f1211a.addLast(array);
                }
                S4.v vVar = S4.v.f4429a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final char[] b(int i6) {
        char[] cArr;
        synchronized (this) {
            cArr = (char[]) this.f1211a.v();
            if (cArr != null) {
                this.f1212b -= cArr.length;
            } else {
                cArr = null;
            }
        }
        return cArr == null ? new char[i6] : cArr;
    }
}
