package V0;

import X0.n;
import Z0.InterfaceC0452p;
import androidx.appcompat.app.y;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.m;
import o0.e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f4842a = new b();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f4843b;

    private b() {
    }

    public static final a a(W0.b bVar, InterfaceC0452p interfaceC0452p, n nVar, boolean z6, boolean z7, int i6, int i7, ExecutorService executorService) {
        if (f4843b) {
            return null;
        }
        try {
            Class<?> cls = Class.forName("com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl");
            Class cls2 = Boolean.TYPE;
            Class cls3 = Integer.TYPE;
            Object objNewInstance = cls.getConstructor(W0.b.class, InterfaceC0452p.class, n.class, cls2, cls2, cls3, cls3, e.class).newInstance(bVar, interfaceC0452p, nVar, Boolean.valueOf(z6), Boolean.valueOf(z7), Integer.valueOf(i6), Integer.valueOf(i7), executorService);
            m.d(objNewInstance, "null cannot be cast to non-null type com.facebook.imagepipeline.animated.factory.AnimatedFactory");
            y.a(objNewInstance);
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
