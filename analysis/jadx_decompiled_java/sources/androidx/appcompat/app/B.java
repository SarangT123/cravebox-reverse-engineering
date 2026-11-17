package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class B {

    /* renamed from: d, reason: collision with root package name */
    private static B f6763d;

    /* renamed from: a, reason: collision with root package name */
    private final Context f6764a;

    /* renamed from: b, reason: collision with root package name */
    private final LocationManager f6765b;

    /* renamed from: c, reason: collision with root package name */
    private final a f6766c = new a();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        boolean f6767a;

        /* renamed from: b, reason: collision with root package name */
        long f6768b;

        a() {
        }
    }

    B(Context context, LocationManager locationManager) {
        this.f6764a = context;
        this.f6765b = locationManager;
    }

    static B a(Context context) {
        if (f6763d == null) {
            Context applicationContext = context.getApplicationContext();
            f6763d = new B(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f6763d;
    }

    private Location b() {
        Location locationC = androidx.core.content.e.b(this.f6764a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? c("network") : null;
        Location locationC2 = androidx.core.content.e.b(this.f6764a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? c("gps") : null;
        return (locationC2 == null || locationC == null) ? locationC2 != null ? locationC2 : locationC : locationC2.getTime() > locationC.getTime() ? locationC2 : locationC;
    }

    private Location c(String str) {
        try {
            if (this.f6765b.isProviderEnabled(str)) {
                return this.f6765b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e6) {
            Log.d("TwilightManager", "Failed to get last known location", e6);
            return null;
        }
    }

    private boolean e() {
        return this.f6766c.f6768b > System.currentTimeMillis();
    }

    private void f(Location location) {
        long j6;
        a aVar = this.f6766c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        A aB = A.b();
        aB.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        aB.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z6 = aB.f6660c == 1;
        long j7 = aB.f6659b;
        long j8 = aB.f6658a;
        aB.a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j9 = aB.f6659b;
        if (j7 == -1 || j8 == -1) {
            j6 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j8) {
                j7 = j9;
            } else if (jCurrentTimeMillis > j7) {
                j7 = j8;
            }
            j6 = j7 + 60000;
        }
        aVar.f6767a = z6;
        aVar.f6768b = j6;
    }

    boolean d() {
        a aVar = this.f6766c;
        if (e()) {
            return aVar.f6767a;
        }
        Location locationB = b();
        if (locationB != null) {
            f(locationB);
            return aVar.f6767a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i6 = Calendar.getInstance().get(11);
        return i6 < 6 || i6 >= 22;
    }
}
