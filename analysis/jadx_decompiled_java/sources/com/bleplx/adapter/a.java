package com.bleplx.adapter;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import d0.d0;
import d0.k0;
import f0.AbstractC1458b;
import f0.AbstractC1461e;
import f0.C1462f;
import f0.InterfaceC1459c;
import f4.p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private final int f9863a;

    /* renamed from: b, reason: collision with root package name */
    private final int f9864b;

    /* renamed from: c, reason: collision with root package name */
    private final UUID f9865c;

    /* renamed from: d, reason: collision with root package name */
    private final String f9866d;

    /* renamed from: e, reason: collision with root package name */
    private byte[] f9867e;

    /* renamed from: f, reason: collision with root package name */
    final BluetoothGattCharacteristic f9868f;

    public a(k0 k0Var, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        String strC = k0Var.c();
        this.f9866d = strC;
        this.f9865c = k0Var.e();
        this.f9864b = k0Var.d();
        this.f9868f = bluetoothGattCharacteristic;
        this.f9863a = AbstractC1461e.b(new C1462f(strC, bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getInstanceId()));
    }

    public d0 a(UUID uuid) {
        BluetoothGattDescriptor descriptor = this.f9868f.getDescriptor(uuid);
        if (descriptor == null) {
            return null;
        }
        return new d0(this, descriptor);
    }

    public List b() {
        ArrayList arrayList = new ArrayList(this.f9868f.getDescriptors().size());
        Iterator<BluetoothGattDescriptor> it = this.f9868f.getDescriptors().iterator();
        while (it.hasNext()) {
            arrayList.add(new d0(this, it.next()));
        }
        return arrayList;
    }

    public String c() {
        return this.f9866d;
    }

    public BluetoothGattDescriptor d(UUID uuid) {
        return this.f9868f.getDescriptor(uuid);
    }

    public int e() {
        return this.f9863a;
    }

    public int f() {
        return this.f9864b;
    }

    public UUID g() {
        return this.f9865c;
    }

    public UUID h() {
        return this.f9868f.getUuid();
    }

    public byte[] i() {
        return this.f9867e;
    }

    public boolean j() {
        return (this.f9868f.getProperties() & 32) != 0;
    }

    public boolean k() {
        return (this.f9868f.getProperties() & 16) != 0;
    }

    public boolean l() {
        byte[] value;
        BluetoothGattDescriptor descriptor = this.f9868f.getDescriptor(InterfaceC1459c.f15350a);
        return (descriptor == null || (value = descriptor.getValue()) == null || (value[0] & 1) == 0) ? false : true;
    }

    public boolean m() {
        return (this.f9868f.getProperties() & 2) != 0;
    }

    public boolean n() {
        return (this.f9868f.getProperties() & 8) != 0;
    }

    public boolean o() {
        return (this.f9868f.getProperties() & 4) != 0;
    }

    void p(String str, byte[] bArr) {
        if (bArr == null) {
            bArr = this.f9868f.getValue();
        }
        p.q(str + " Characteristic(uuid: " + this.f9868f.getUuid().toString() + ", id: " + this.f9863a + ", value: " + (bArr != null ? AbstractC1458b.a(bArr) : "(null)") + ")", new Object[0]);
    }

    public void q(byte[] bArr) {
        this.f9867e = bArr;
    }

    public void r(int i6) {
        this.f9868f.setWriteType(i6);
    }

    public a(a aVar) {
        this.f9863a = aVar.f9863a;
        this.f9864b = aVar.f9864b;
        this.f9865c = aVar.f9865c;
        this.f9866d = aVar.f9866d;
        byte[] bArr = aVar.f9867e;
        if (bArr != null) {
            this.f9867e = (byte[]) bArr.clone();
        }
        this.f9868f = aVar.f9868f;
    }
}
