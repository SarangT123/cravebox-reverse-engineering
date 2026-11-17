package L4;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public enum d implements A4.e {
    INSTANCE;

    public static void e(Z5.b bVar) {
        bVar.f(INSTANCE);
        bVar.b();
    }

    public static void m(Throwable th, Z5.b bVar) {
        bVar.f(INSTANCE);
        bVar.onError(th);
    }

    @Override // Z5.c
    public void i(long j6) {
        f.p(j6);
    }

    @Override // A4.h
    public boolean isEmpty() {
        return true;
    }

    @Override // A4.d
    public int j(int i6) {
        return i6 & 2;
    }

    @Override // A4.h
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // A4.h
    public Object poll() {
        return null;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    @Override // Z5.c
    public void cancel() {
    }

    @Override // A4.h
    public void clear() {
    }
}
