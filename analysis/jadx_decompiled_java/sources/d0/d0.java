package d0;

import android.bluetooth.BluetoothGattDescriptor;
import f0.AbstractC1458b;
import f0.AbstractC1461e;
import f0.C1462f;
import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d0 {

    /* renamed from: a, reason: collision with root package name */
    private final int f14859a;

    /* renamed from: b, reason: collision with root package name */
    private final int f14860b;

    /* renamed from: c, reason: collision with root package name */
    private final UUID f14861c;

    /* renamed from: d, reason: collision with root package name */
    private final UUID f14862d;

    /* renamed from: e, reason: collision with root package name */
    private final String f14863e;

    /* renamed from: f, reason: collision with root package name */
    private final BluetoothGattDescriptor f14864f;

    /* renamed from: g, reason: collision with root package name */
    private final int f14865g;

    /* renamed from: h, reason: collision with root package name */
    private final UUID f14866h;

    /* renamed from: i, reason: collision with root package name */
    private byte[] f14867i;

    public d0(com.bleplx.adapter.a aVar, BluetoothGattDescriptor bluetoothGattDescriptor) {
        this.f14867i = null;
        int iE = aVar.e();
        this.f14859a = iE;
        this.f14861c = aVar.h();
        this.f14860b = aVar.f();
        this.f14862d = aVar.g();
        this.f14864f = bluetoothGattDescriptor;
        String strC = aVar.c();
        this.f14863e = strC;
        this.f14865g = AbstractC1461e.b(new C1462f(strC, bluetoothGattDescriptor.getUuid(), iE));
        this.f14866h = bluetoothGattDescriptor.getUuid();
    }

    public int a() {
        return this.f14859a;
    }

    public UUID b() {
        return this.f14861c;
    }

    public String c() {
        return this.f14863e;
    }

    public int d() {
        return this.f14865g;
    }

    public BluetoothGattDescriptor e() {
        return this.f14864f;
    }

    public int f() {
        return this.f14860b;
    }

    public UUID g() {
        return this.f14862d;
    }

    public UUID h() {
        return this.f14866h;
    }

    public byte[] i() {
        return this.f14867i;
    }

    public void j(String str, byte[] bArr) {
        if (bArr == null) {
            bArr = this.f14864f.getValue();
        }
        f4.p.q(str + " Descriptor(uuid: " + this.f14864f.getUuid().toString() + ", id: " + this.f14865g + ", value: " + (bArr != null ? AbstractC1458b.a(bArr) : "(null)") + ")", new Object[0]);
    }

    public void k(byte[] bArr) {
        this.f14867i = bArr;
    }

    public void l() {
        this.f14867i = this.f14864f.getValue();
    }

    public d0(d0 d0Var) {
        this.f14867i = null;
        this.f14861c = d0Var.f14861c;
        this.f14859a = d0Var.f14859a;
        this.f14862d = d0Var.f14862d;
        this.f14860b = d0Var.f14860b;
        this.f14863e = d0Var.f14863e;
        this.f14864f = d0Var.f14864f;
        this.f14865g = d0Var.f14865g;
        this.f14866h = d0Var.f14866h;
        byte[] bArr = d0Var.f14867i;
        if (bArr != null) {
            this.f14867i = (byte[]) bArr.clone();
        }
    }
}
