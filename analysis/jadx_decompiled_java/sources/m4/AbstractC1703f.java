package m4;

import android.bluetooth.BluetoothGattDescriptor;
import java.util.UUID;
import x4.InterfaceC2053e;
import x4.InterfaceC2055g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1703f {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: m4.f$a */
    class a implements InterfaceC2055g {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ UUID f16446m;

        a(UUID uuid) {
            this.f16446m = uuid;
        }

        @Override // x4.InterfaceC2055g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(C1702e c1702e) {
            return ((UUID) c1702e.f16444a).equals(this.f16446m);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: m4.f$b */
    class b implements InterfaceC2053e {
        b() {
        }

        @Override // x4.InterfaceC2053e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public byte[] apply(C1702e c1702e) {
            return c1702e.f16445b;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: m4.f$c */
    class c implements InterfaceC2055g {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ BluetoothGattDescriptor f16447m;

        c(BluetoothGattDescriptor bluetoothGattDescriptor) {
            this.f16447m = bluetoothGattDescriptor;
        }

        @Override // x4.InterfaceC2055g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean test(C1702e c1702e) {
            return ((BluetoothGattDescriptor) c1702e.f16444a).equals(this.f16447m);
        }
    }

    public static InterfaceC2055g a(UUID uuid) {
        return new a(uuid);
    }

    public static InterfaceC2055g b(BluetoothGattDescriptor bluetoothGattDescriptor) {
        return new c(bluetoothGattDescriptor);
    }

    public static InterfaceC2053e c() {
        return new b();
    }
}
