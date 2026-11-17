package f4;

import android.bluetooth.BluetoothDevice;
import m4.C1694F;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15378a;

    /* renamed from: b, reason: collision with root package name */
    private final Z.a f15379b;

    public c(Z.a aVar, Z.a aVar2) {
        this.f15378a = aVar;
        this.f15379b = aVar2;
    }

    public static c a(Z.a aVar, Z.a aVar2) {
        return new c(aVar, aVar2);
    }

    public static BluetoothDevice c(String str, C1694F c1694f) {
        return (BluetoothDevice) Y.e.d(AbstractC1471b.a(str, c1694f));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public BluetoothDevice get() {
        return c((String) this.f15378a.get(), (C1694F) this.f15379b.get());
    }
}
