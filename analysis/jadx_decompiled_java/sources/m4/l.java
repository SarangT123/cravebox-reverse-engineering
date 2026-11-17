package m4;

import android.content.ContentResolver;
import android.location.LocationManager;
import android.os.Build;
import android.provider.Settings;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a, reason: collision with root package name */
    private final ContentResolver f16461a;

    /* renamed from: b, reason: collision with root package name */
    private final LocationManager f16462b;

    l(ContentResolver contentResolver, LocationManager locationManager) {
        this.f16461a = contentResolver;
        this.f16462b = locationManager;
    }

    private boolean b() {
        return this.f16462b.isProviderEnabled("network") || this.f16462b.isProviderEnabled("gps");
    }

    private boolean c() {
        try {
            return Settings.Secure.getInt(this.f16461a, "location_mode") != 0;
        } catch (Settings.SettingNotFoundException e6) {
            f4.p.s(e6, "Could not use LOCATION_MODE check. Falling back to a legacy/heuristic function.", new Object[0]);
            return b();
        }
    }

    public boolean a() {
        return Build.VERSION.SDK_INT >= 28 ? this.f16462b.isLocationEnabled() : c();
    }
}
