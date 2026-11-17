package m4;

import android.bluetooth.BluetoothManager;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m4.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1701d implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16443a;

    public C1701d(Z.a aVar) {
        this.f16443a = aVar;
    }

    public static C1701d a(Z.a aVar) {
        return new C1701d(aVar);
    }

    public static C1700c c(BluetoothManager bluetoothManager) {
        return new C1700c(bluetoothManager);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1700c get() {
        return c((BluetoothManager) this.f16443a.get());
    }
}
