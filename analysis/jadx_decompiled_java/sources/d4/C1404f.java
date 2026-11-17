package d4;

import android.bluetooth.BluetoothManager;
import android.content.Context;
import d4.InterfaceC1399a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1404f implements Y.c {

    /* renamed from: a, reason: collision with root package name */
    private final Z.a f15160a;

    public C1404f(Z.a aVar) {
        this.f15160a = aVar;
    }

    public static C1404f a(Z.a aVar) {
        return new C1404f(aVar);
    }

    public static BluetoothManager c(Context context) {
        return (BluetoothManager) Y.e.d(InterfaceC1399a.c.e(context));
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public BluetoothManager get() {
        return c((Context) this.f15160a.get());
    }
}
