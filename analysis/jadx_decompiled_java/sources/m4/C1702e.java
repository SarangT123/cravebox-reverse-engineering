package m4;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import java.util.Arrays;
import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1702e {

    /* renamed from: a, reason: collision with root package name */
    public final Object f16444a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f16445b;

    public C1702e(Object obj, byte[] bArr) {
        this.f16444a = obj;
        this.f16445b = bArr;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C1702e)) {
            return false;
        }
        C1702e c1702e = (C1702e) obj;
        return Arrays.equals(c1702e.f16445b, this.f16445b) && c1702e.f16444a.equals(this.f16444a);
    }

    public int hashCode() {
        return this.f16444a.hashCode() ^ Arrays.hashCode(this.f16445b);
    }

    public String toString() {
        String simpleName;
        Object obj = this.f16444a;
        if (obj instanceof BluetoothGattCharacteristic) {
            simpleName = BluetoothGattCharacteristic.class.getSimpleName() + "(" + ((BluetoothGattCharacteristic) this.f16444a).getUuid().toString() + ")";
        } else if (obj instanceof BluetoothGattDescriptor) {
            simpleName = BluetoothGattDescriptor.class.getSimpleName() + "(" + ((BluetoothGattDescriptor) this.f16444a).getUuid().toString() + ")";
        } else if (obj instanceof UUID) {
            simpleName = UUID.class.getSimpleName() + "(" + this.f16444a.toString() + ")";
        } else {
            simpleName = obj.getClass().getSimpleName();
        }
        return getClass().getSimpleName() + "[first=" + simpleName + ", second=" + Arrays.toString(this.f16445b) + "]";
    }
}
