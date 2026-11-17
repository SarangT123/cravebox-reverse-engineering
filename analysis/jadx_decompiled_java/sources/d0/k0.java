package d0;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class k0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f14898a;

    /* renamed from: b, reason: collision with root package name */
    private final String f14899b;

    /* renamed from: c, reason: collision with root package name */
    private final BluetoothGattService f14900c;

    public k0(int i6, String str, BluetoothGattService bluetoothGattService) {
        this.f14898a = i6;
        this.f14899b = str;
        this.f14900c = bluetoothGattService;
    }

    public com.bleplx.adapter.a a(UUID uuid) {
        BluetoothGattCharacteristic characteristic = this.f14900c.getCharacteristic(uuid);
        if (characteristic == null) {
            return null;
        }
        return new com.bleplx.adapter.a(this, characteristic);
    }

    public List b() {
        ArrayList arrayList = new ArrayList(this.f14900c.getCharacteristics().size());
        Iterator<BluetoothGattCharacteristic> it = this.f14900c.getCharacteristics().iterator();
        while (it.hasNext()) {
            arrayList.add(new com.bleplx.adapter.a(this, it.next()));
        }
        return arrayList;
    }

    public String c() {
        return this.f14899b;
    }

    public int d() {
        return this.f14898a;
    }

    public UUID e() {
        return this.f14900c.getUuid();
    }

    public boolean f() {
        return this.f14900c.getType() == 0;
    }
}
