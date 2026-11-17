package h1;

import com.facebook.imagepipeline.memory.BasePool;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h1.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1497A implements InterfaceC1503G {

    /* renamed from: a, reason: collision with root package name */
    private static C1497A f15427a;

    private C1497A() {
    }

    public static synchronized C1497A h() {
        try {
            if (f15427a == null) {
                f15427a = new C1497A();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f15427a;
    }

    @Override // h1.InterfaceC1503G
    public void d() {
    }

    @Override // h1.InterfaceC1503G
    public void f() {
    }

    @Override // h1.InterfaceC1503G
    public void a(int i6) {
    }

    @Override // h1.InterfaceC1503G
    public void b(int i6) {
    }

    @Override // h1.InterfaceC1503G
    public void c(BasePool basePool) {
    }

    @Override // h1.InterfaceC1503G
    public void e(int i6) {
    }

    @Override // h1.InterfaceC1503G
    public void g(int i6) {
    }
}
