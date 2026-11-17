package i1;

import android.os.Build;
import h1.C1501E;
import h1.InterfaceC1512i;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f15774a = new g();

    private g() {
    }

    public static final f a(C1501E poolFactory, boolean z6, boolean z7, h platformDecoderOptions) {
        m.f(poolFactory, "poolFactory");
        m.f(platformDecoderOptions, "platformDecoderOptions");
        if (Build.VERSION.SDK_INT >= 26) {
            InterfaceC1512i interfaceC1512iB = poolFactory.b();
            m.e(interfaceC1512iB, "getBitmapPool(...)");
            return new e(interfaceC1512iB, b(poolFactory, z7), platformDecoderOptions);
        }
        InterfaceC1512i interfaceC1512iB2 = poolFactory.b();
        m.e(interfaceC1512iB2, "getBitmapPool(...)");
        return new C1574a(interfaceC1512iB2, b(poolFactory, z7), platformDecoderOptions);
    }

    public static final r.d b(C1501E poolFactory, boolean z6) {
        m.f(poolFactory, "poolFactory");
        if (z6) {
            t0.b INSTANCE = t0.b.f17320a;
            m.e(INSTANCE, "INSTANCE");
            return INSTANCE;
        }
        int iD = poolFactory.d();
        r.e eVar = new r.e(iD);
        for (int i6 = 0; i6 < iD; i6++) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(t0.b.c());
            m.e(byteBufferAllocate, "allocate(...)");
            eVar.release(byteBufferAllocate);
        }
        return eVar;
    }
}
