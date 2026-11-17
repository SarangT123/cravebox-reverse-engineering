package d4;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothManager;
import android.content.ContentResolver;
import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import com.facebook.react.uimanager.ViewDefaults;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import k4.InterfaceC1630D;
import m4.AbstractC1692D;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1399a {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d4.a$a, reason: collision with other inner class name */
    public interface InterfaceC0225a {
        InterfaceC0225a a(Context context);

        InterfaceC1399a build();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d4.a$b */
    public interface b {
        void a();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d4.a$c */
    public static abstract class c {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: d4.a$c$a, reason: collision with other inner class name */
        class C0226a implements b {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ ExecutorService f15153a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ u4.r f15154b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ ExecutorService f15155c;

            C0226a(ExecutorService executorService, u4.r rVar, ExecutorService executorService2) {
                this.f15153a = executorService;
                this.f15154b = rVar;
                this.f15155c = executorService2;
            }

            @Override // d4.InterfaceC1399a.b
            public void a() {
                this.f15153a.shutdown();
                this.f15154b.f();
                this.f15155c.shutdown();
            }
        }

        static BluetoothAdapter a() {
            return BluetoothAdapter.getDefaultAdapter();
        }

        static u4.r b() {
            return P4.a.d(new l4.k());
        }

        static ExecutorService c() {
            return Executors.newSingleThreadExecutor();
        }

        static u4.r d(ExecutorService executorService) {
            return Q4.a.b(executorService);
        }

        static BluetoothManager e(Context context) {
            return (BluetoothManager) context.getSystemService("bluetooth");
        }

        static u4.r f() {
            return Q4.a.a();
        }

        static ExecutorService g() {
            return Executors.newCachedThreadPool();
        }

        static ContentResolver h(Context context) {
            return context.getContentResolver();
        }

        static int i() {
            return Build.VERSION.SDK_INT;
        }

        static byte[] j() {
            return BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE;
        }

        static byte[] k() {
            return BluetoothGattDescriptor.ENABLE_INDICATION_VALUE;
        }

        static byte[] l() {
            return BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE;
        }

        static b m(ExecutorService executorService, u4.r rVar, ExecutorService executorService2) {
            return new C0226a(executorService, rVar, executorService2);
        }

        static boolean n(Context context, int i6) {
            return i6 >= 20 && context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
        }

        static k4.k o(int i6, Z.a aVar, Z.a aVar2) {
            return i6 < 26 ? (k4.k) aVar.get() : (k4.k) aVar2.get();
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        
            if ((r4.requestedPermissionsFlags[r1] & 65536) == 0) goto L14;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
        
            return true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        
            return false;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        static boolean p(android.content.Context r4) throws android.content.pm.PackageManager.NameNotFoundException {
            /*
                r0 = 0
                android.content.pm.PackageManager r1 = r4.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2e
                java.lang.String r4 = r4.getPackageName()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2e
                r2 = 4096(0x1000, float:5.74E-42)
                android.content.pm.PackageInfo r4 = r1.getPackageInfo(r4, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2e
                r1 = r0
            L10:
                java.lang.String[] r2 = r4.requestedPermissions     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2e
                int r3 = r2.length     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2e
                if (r1 >= r3) goto L36
                java.lang.String r3 = "android.permission.BLUETOOTH_SCAN"
                r2 = r2[r1]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2e
                boolean r2 = r3.equals(r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2e
                if (r2 != 0) goto L22
                int r1 = r1 + 1
                goto L10
            L22:
                int[] r4 = r4.requestedPermissionsFlags     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2e
                r4 = r4[r1]     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2e
                r1 = 65536(0x10000, float:9.1835E-41)
                r4 = r4 & r1
                if (r4 == 0) goto L2d
                r4 = 1
                return r4
            L2d:
                return r0
            L2e:
                r4 = move-exception
                java.lang.String r1 = "Could not find application PackageInfo"
                java.lang.Object[] r2 = new java.lang.Object[r0]
                f4.p.e(r4, r1, r2)
            L36:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: d4.InterfaceC1399a.c.p(android.content.Context):boolean");
        }

        static LocationManager q(Context context) {
            return (LocationManager) context.getSystemService("location");
        }

        static u4.l r(int i6, m4.u uVar) {
            return i6 < 23 ? AbstractC1692D.b(Boolean.TRUE) : uVar.a();
        }

        static m4.w s(int i6, Z.a aVar, Z.a aVar2, Z.a aVar3) {
            return i6 < 23 ? (m4.w) aVar.get() : i6 < 31 ? (m4.w) aVar2.get() : (m4.w) aVar3.get();
        }

        static String[][] t(int i6, int i7) {
            return Math.min(i6, i7) < 31 ? new String[0][] : new String[][]{new String[]{"android.permission.BLUETOOTH_CONNECT"}};
        }

        static String[][] u(int i6, int i7, boolean z6) {
            int iMin = Math.min(i6, i7);
            return iMin < 23 ? new String[0][] : iMin < 29 ? new String[][]{new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"}} : iMin < 31 ? new String[][]{new String[]{"android.permission.ACCESS_FINE_LOCATION"}} : z6 ? new String[][]{new String[]{"android.permission.BLUETOOTH_SCAN"}} : new String[][]{new String[]{"android.permission.BLUETOOTH_SCAN"}, new String[]{"android.permission.ACCESS_FINE_LOCATION"}};
        }

        static k4.s v(int i6, Z.a aVar, Z.a aVar2) {
            return i6 < 24 ? (k4.s) aVar.get() : (k4.s) aVar2.get();
        }

        static InterfaceC1630D w(int i6, Z.a aVar, Z.a aVar2, Z.a aVar3) {
            return i6 < 21 ? (InterfaceC1630D) aVar.get() : i6 < 23 ? (InterfaceC1630D) aVar2.get() : (InterfaceC1630D) aVar3.get();
        }

        static int x(Context context) {
            try {
                return context.getPackageManager().getApplicationInfo(context.getPackageName(), 0).targetSdkVersion;
            } catch (Throwable unused) {
                return ViewDefaults.NUMBER_OF_LINES;
            }
        }
    }

    AbstractC1388G a();
}
