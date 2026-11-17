package h4;

import android.bluetooth.BluetoothGattCharacteristic;
import i4.AbstractC1587b;
import java.util.Locale;
import m4.C1706i;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h4.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1527E {

    /* renamed from: a, reason: collision with root package name */
    private final C1706i f15552a;

    public C1527E(C1706i c1706i) {
        this.f15552a = c1706i;
    }

    public String a(BluetoothGattCharacteristic bluetoothGattCharacteristic, int i6) {
        return String.format(Locale.getDefault(), "Characteristic %s supports properties: %s (%d) does not have any property matching %s (%d)", AbstractC1587b.g(bluetoothGattCharacteristic.getUuid()), this.f15552a.c(bluetoothGattCharacteristic.getProperties()), Integer.valueOf(bluetoothGattCharacteristic.getProperties()), this.f15552a.c(i6), Integer.valueOf(i6));
    }
}
