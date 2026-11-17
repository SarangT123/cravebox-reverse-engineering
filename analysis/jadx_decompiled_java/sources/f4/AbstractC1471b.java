package f4;

import android.bluetooth.BluetoothDevice;
import d4.InterfaceC1395N;
import h4.InterfaceC1554l;
import j4.y;
import java.util.concurrent.TimeUnit;
import m4.C1694F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: f4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1471b {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: f4.b$a */
    class a implements InterfaceC1554l {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ J3.b f15377a;

        a(J3.b bVar) {
            this.f15377a = bVar;
        }

        @Override // h4.InterfaceC1554l
        public void a(InterfaceC1395N.a aVar) {
            this.f15377a.accept(aVar);
        }
    }

    static BluetoothDevice a(String str, C1694F c1694f) {
        return c1694f.a(str);
    }

    static InterfaceC1554l b(J3.b bVar) {
        return new a(bVar);
    }

    static J3.b c() {
        return J3.b.K0(InterfaceC1395N.a.DISCONNECTED);
    }

    static y d(u4.r rVar) {
        return new y(35L, TimeUnit.SECONDS, rVar);
    }

    static y e(u4.r rVar) {
        return new y(10L, TimeUnit.SECONDS, rVar);
    }
}
