package i4;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import f4.p;
import j4.InterfaceC1610k;
import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: i4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1587b {

    /* renamed from: a, reason: collision with root package name */
    private static final char[] f15788a = "0123456789ABCDEF".toCharArray();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: i4.b$a */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final UUID f15789a;

        /* renamed from: b, reason: collision with root package name */
        private final byte[] f15790b;

        /* renamed from: c, reason: collision with root package name */
        private final boolean f15791c;

        public a(UUID uuid, byte[] bArr, boolean z6) {
            this.f15789a = uuid;
            this.f15790b = bArr;
            this.f15791c = z6;
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[uuid='");
            sb.append(AbstractC1587b.g(this.f15789a));
            if (this.f15791c) {
                str = "', hexValue=" + AbstractC1587b.a(this.f15790b);
            } else {
                str = "'";
            }
            sb.append(str);
            sb.append(']');
            return sb.toString();
        }
    }

    public static String a(byte[] bArr) {
        if (bArr == null) {
            return "null";
        }
        if (!p.h()) {
            return "[...]";
        }
        int length = bArr.length;
        if (length == 0) {
            return "[]";
        }
        int i6 = length - 1;
        int i7 = (length * 2) + (i6 * 2);
        char[] cArr = new char[i7 + 2];
        for (int i8 = 0; i8 < length; i8++) {
            byte b6 = bArr[i8];
            int i9 = i8 * 2;
            int i10 = i9 + 1 + i9;
            char[] cArr2 = f15788a;
            cArr[i10] = cArr2[(b6 & 255) >>> 4];
            cArr[i10 + 1] = cArr2[b6 & 15];
        }
        for (int i11 = 0; i11 < i6; i11++) {
            int i12 = i11 * 2;
            int i13 = i12 + 1 + i12;
            cArr[i13 + 2] = ',';
            cArr[i13 + 3] = ' ';
        }
        cArr[0] = '[';
        cArr[i7 + 1] = ']';
        return new String(cArr);
    }

    private static String b() {
        return " %24s()";
    }

    public static String c(BluetoothGatt bluetoothGatt) {
        return bluetoothGatt == null ? "MAC=null" : d(bluetoothGatt.getDevice().getAddress());
    }

    public static String d(String str) {
        if (str == null) {
            return "MAC=null";
        }
        int iG = p.g();
        if (iG == 3) {
            str = str.substring(0, 15) + "XX";
        } else if (iG == Integer.MAX_VALUE) {
            str = "XX:XX:XX:XX:XX:XX";
        }
        return String.format("MAC='%s'", str);
    }

    private static String e() {
        return ", status=%d";
    }

    private static String f() {
        return ", value=%s";
    }

    public static String g(UUID uuid) {
        return p.j() == 2 ? uuid.toString() : "...";
    }

    public static void h(String str, BluetoothGatt bluetoothGatt, int i6) {
        if (p.l(4)) {
            p.k(c(bluetoothGatt) + b() + e(), str, Integer.valueOf(i6));
        }
    }

    public static void i(String str, BluetoothGatt bluetoothGatt, int i6, int i7) {
        if (p.l(4)) {
            p.k(c(bluetoothGatt) + b() + e() + f(), str, Integer.valueOf(i6), Integer.valueOf(i7));
        }
    }

    public static void j(String str, BluetoothGatt bluetoothGatt, int i6, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        if (p.l(4)) {
            p.k(c(bluetoothGatt) + b() + e() + f(), str, Integer.valueOf(i6), new a(bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue(), z6));
        }
    }

    public static void k(String str, BluetoothGatt bluetoothGatt, int i6, BluetoothGattDescriptor bluetoothGattDescriptor, boolean z6) {
        if (p.l(4)) {
            p.k(c(bluetoothGatt) + b() + e() + f(), str, Integer.valueOf(i6), new a(bluetoothGattDescriptor.getUuid(), bluetoothGattDescriptor.getValue(), z6));
        }
    }

    public static void l(String str, BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        if (p.l(4)) {
            p.k(c(bluetoothGatt) + b() + f(), str, new a(bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue(), z6));
        }
    }

    public static void m(String str, BluetoothGatt bluetoothGatt, int i6, int i7, int i8, int i9) {
        if (p.l(4)) {
            p.k(c(bluetoothGatt) + b() + e() + ", interval=%d (%.2f ms), latency=%d, timeout=%d (%.0f ms)", str, Integer.valueOf(i6), Integer.valueOf(i7), Float.valueOf(i7 * 1.25f), Integer.valueOf(i8), Integer.valueOf(i9), Float.valueOf(i9 * 10.0f));
        }
    }

    public static void n(InterfaceC1610k interfaceC1610k, long j6, long j7) {
        if (p.l(3)) {
            p.b("FINISHED %s(%d) in %d ms", interfaceC1610k.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(interfaceC1610k)), Long.valueOf(j7 - j6));
        }
    }

    public static void o(InterfaceC1610k interfaceC1610k) {
        if (p.l(3)) {
            p.b("QUEUED   %s(%d)", interfaceC1610k.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(interfaceC1610k)));
        }
    }

    public static void p(InterfaceC1610k interfaceC1610k) {
        if (p.l(3)) {
            p.b("REMOVED  %s(%d)", interfaceC1610k.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(interfaceC1610k)));
        }
    }

    public static void q(InterfaceC1610k interfaceC1610k) {
        p.k("RUNNING  %s", interfaceC1610k);
    }

    public static void r(InterfaceC1610k interfaceC1610k) {
        if (p.l(2)) {
            p.q("SKIPPED  %s(%d) just before running — is disposed", interfaceC1610k.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(interfaceC1610k)));
        }
    }

    public static void s(InterfaceC1610k interfaceC1610k) {
        if (p.l(3)) {
            p.b("STARTED  %s(%d)", interfaceC1610k.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(interfaceC1610k)));
        }
    }

    public static a t(BluetoothGattCharacteristic bluetoothGattCharacteristic, boolean z6) {
        return new a(bluetoothGattCharacteristic.getUuid(), bluetoothGattCharacteristic.getValue(), z6);
    }

    public static a u(BluetoothGattDescriptor bluetoothGattDescriptor, boolean z6) {
        return new a(bluetoothGattDescriptor.getUuid(), bluetoothGattDescriptor.getValue(), z6);
    }
}
