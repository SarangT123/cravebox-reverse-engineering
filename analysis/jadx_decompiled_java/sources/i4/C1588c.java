package i4;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import d4.C1398Q;
import f4.p;
import java.util.Iterator;
import m4.C1706i;
import o4.AbstractC1748b;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: i4.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1588c {

    /* renamed from: a, reason: collision with root package name */
    private final C1706i f15792a;

    C1588c(C1706i c1706i) {
        this.f15792a = c1706i;
    }

    private static void a(StringBuilder sb, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        sb.append('\n');
        sb.append('\t');
        sb.append("* ");
        sb.append(i(bluetoothGattCharacteristic));
        sb.append(" (");
        sb.append(AbstractC1587b.g(bluetoothGattCharacteristic.getUuid()));
        sb.append(")");
    }

    private void b(StringBuilder sb, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        sb.append('\n');
        sb.append('\t');
        sb.append("  ");
        sb.append("Properties: ");
        sb.append(this.f15792a.c(bluetoothGattCharacteristic.getProperties()));
    }

    private static void c(StringBuilder sb, BluetoothGattDescriptor bluetoothGattDescriptor) {
        sb.append('\n');
        sb.append('\t');
        sb.append('\t');
        sb.append("* ");
        sb.append(j(bluetoothGattDescriptor));
        sb.append(" (");
        sb.append(AbstractC1587b.g(bluetoothGattDescriptor.getUuid()));
        sb.append(")");
    }

    private static void d(StringBuilder sb, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        if (bluetoothGattCharacteristic.getDescriptors().isEmpty()) {
            return;
        }
        e(sb);
        Iterator<BluetoothGattDescriptor> it = bluetoothGattCharacteristic.getDescriptors().iterator();
        while (it.hasNext()) {
            c(sb, it.next());
        }
    }

    private static void e(StringBuilder sb) {
        sb.append('\n');
        sb.append('\t');
        sb.append("  ");
        sb.append("-> Descriptors: ");
    }

    private static void f(BluetoothDevice bluetoothDevice, StringBuilder sb) {
        sb.append("--------------- ====== Printing peripheral content ====== ---------------\n");
        sb.append(AbstractC1587b.d(bluetoothDevice.getAddress()));
        sb.append('\n');
        sb.append("PERIPHERAL NAME: ");
        sb.append(bluetoothDevice.getName());
        sb.append('\n');
        sb.append("-------------------------------------------------------------------------");
    }

    private void g(StringBuilder sb, BluetoothGattService bluetoothGattService) {
        h(sb, bluetoothGattService);
        sb.append("-> Characteristics:");
        for (BluetoothGattCharacteristic bluetoothGattCharacteristic : bluetoothGattService.getCharacteristics()) {
            a(sb, bluetoothGattCharacteristic);
            b(sb, bluetoothGattCharacteristic);
            d(sb, bluetoothGattCharacteristic);
        }
    }

    private static void h(StringBuilder sb, BluetoothGattService bluetoothGattService) {
        sb.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb.append(l(bluetoothGattService));
        sb.append(" - ");
        sb.append(k(bluetoothGattService));
        sb.append(" (");
        sb.append(AbstractC1587b.g(bluetoothGattService.getUuid()));
        sb.append(")\n");
        sb.append("Instance ID: ");
        sb.append(bluetoothGattService.getInstanceId());
        sb.append('\n');
    }

    private static String i(BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        String strA = AbstractC1748b.a(bluetoothGattCharacteristic.getUuid());
        return strA == null ? "Unknown characteristic" : strA;
    }

    private static String j(BluetoothGattDescriptor bluetoothGattDescriptor) {
        String strB = AbstractC1748b.b(bluetoothGattDescriptor.getUuid());
        return strB == null ? "Unknown descriptor" : strB;
    }

    private static String k(BluetoothGattService bluetoothGattService) {
        String strC = AbstractC1748b.c(bluetoothGattService.getUuid());
        return strC == null ? "Unknown service" : strC;
    }

    private static String l(BluetoothGattService bluetoothGattService) {
        return bluetoothGattService.getType() == 0 ? "Primary Service" : "Secondary Service";
    }

    private String n(C1398Q c1398q, BluetoothDevice bluetoothDevice) {
        StringBuilder sb = new StringBuilder();
        f(bluetoothDevice, sb);
        for (BluetoothGattService bluetoothGattService : c1398q.a()) {
            sb.append('\n');
            g(sb, bluetoothGattService);
        }
        sb.append("\n--------------- ====== Finished peripheral content ====== ---------------");
        return sb.toString();
    }

    public void m(C1398Q c1398q, BluetoothDevice bluetoothDevice) {
        if (p.l(2)) {
            p.q("Preparing services description", new Object[0]);
            p.q(n(c1398q, bluetoothDevice), new Object[0]);
        }
    }
}
