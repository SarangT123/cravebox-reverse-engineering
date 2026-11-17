package Z1;

import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class G extends D {

    /* renamed from: c, reason: collision with root package name */
    private static final WeakReference f5979c = new WeakReference(null);

    /* renamed from: b, reason: collision with root package name */
    private WeakReference f5980b;

    G(byte[] bArr) {
        super(bArr);
        this.f5980b = f5979c;
    }

    protected abstract byte[] f0();

    @Override // Z1.D
    final byte[] h() {
        byte[] bArrF0;
        synchronized (this) {
            try {
                bArrF0 = (byte[]) this.f5980b.get();
                if (bArrF0 == null) {
                    bArrF0 = f0();
                    this.f5980b = new WeakReference(bArrF0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return bArrF0;
    }
}
