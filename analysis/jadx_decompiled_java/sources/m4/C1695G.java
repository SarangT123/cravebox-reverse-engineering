package m4;

import android.bluetooth.BluetoothAdapter;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m4.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1695G implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f16436a;

    public C1695G(Z.a aVar) {
        this.f16436a = aVar;
    }

    public static C1695G a(Z.a aVar) {
        return new C1695G(aVar);
    }

    public static C1694F c(BluetoothAdapter bluetoothAdapter) {
        return new C1694F(bluetoothAdapter);
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C1694F get() {
        return c((BluetoothAdapter) this.f16436a.get());
    }
}
