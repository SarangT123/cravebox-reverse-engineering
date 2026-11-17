package f0;

import android.bluetooth.BluetoothGatt;
import d4.InterfaceC1396O;
import h4.j0;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import u4.r;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class i implements InterfaceC1396O {
    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Boolean b(android.bluetooth.BluetoothGatt r4) {
        /*
            r0 = 0
            java.lang.Class r1 = r4.getClass()     // Catch: java.lang.Exception -> L22
            java.lang.String r2 = "refresh"
            r3 = 0
            java.lang.reflect.Method r1 = r1.getMethod(r2, r3)     // Catch: java.lang.Exception -> L22
            java.lang.Object r4 = r1.invoke(r4, r3)     // Catch: java.lang.Exception -> L22
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Exception -> L22
            boolean r4 = r4.booleanValue()     // Catch: java.lang.Exception -> L22
            if (r4 != 0) goto L2b
            java.lang.String r1 = "BluetoothGatt.refresh() returned false"
            java.lang.Object[] r2 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L20
            f4.p.b(r1, r2)     // Catch: java.lang.Exception -> L20
            goto L2b
        L20:
            r1 = move-exception
            goto L24
        L22:
            r1 = move-exception
            r4 = r0
        L24:
            java.lang.String r2 = "Could not call function BluetoothGatt.refresh()"
            java.lang.Object[] r0 = new java.lang.Object[r0]
            f4.p.c(r1, r2, r0)
        L2b:
            if (r4 == 0) goto L30
            java.lang.String r0 = "Success"
            goto L32
        L30:
            java.lang.String r0 = "Failure"
        L32:
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "Calling BluetoothGatt.refresh() status: %s"
            f4.p.k(r1, r0)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: f0.i.b(android.bluetooth.BluetoothGatt):java.lang.Boolean");
    }

    @Override // d4.InterfaceC1396O
    public u4.l a(final BluetoothGatt bluetoothGatt, j0 j0Var, r rVar) {
        return u4.l.h(u4.l.O(new Callable() { // from class: f0.h
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return i.b(bluetoothGatt);
            }
        }).o0(rVar).q(1L, TimeUnit.SECONDS, rVar), j0Var.m());
    }
}
