package h4;

import android.bluetooth.BluetoothGatt;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1543a {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicReference f15593a = new AtomicReference();

    C1543a() {
    }

    public BluetoothGatt a() {
        return (BluetoothGatt) this.f15593a.get();
    }

    public void b(BluetoothGatt bluetoothGatt) {
        com.facebook.jni.a.a(this.f15593a, null, bluetoothGatt);
    }
}
