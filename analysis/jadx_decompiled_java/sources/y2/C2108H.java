package y2;

import java.util.ArrayDeque;
import java.util.Queue;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y2.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C2108H {

    /* renamed from: a, reason: collision with root package name */
    private final Object f18115a = new Object();

    /* renamed from: b, reason: collision with root package name */
    private Queue f18116b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f18117c;

    C2108H() {
    }

    public final void a(InterfaceC2107G interfaceC2107G) {
        synchronized (this.f18115a) {
            try {
                if (this.f18116b == null) {
                    this.f18116b = new ArrayDeque();
                }
                this.f18116b.add(interfaceC2107G);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(AbstractC2124j abstractC2124j) {
        InterfaceC2107G interfaceC2107G;
        synchronized (this.f18115a) {
            if (this.f18116b != null && !this.f18117c) {
                this.f18117c = true;
                while (true) {
                    synchronized (this.f18115a) {
                        try {
                            interfaceC2107G = (InterfaceC2107G) this.f18116b.poll();
                            if (interfaceC2107G == null) {
                                this.f18117c = false;
                                return;
                            }
                        } finally {
                        }
                    }
                    interfaceC2107G.c(abstractC2124j);
                }
            }
        }
    }
}
