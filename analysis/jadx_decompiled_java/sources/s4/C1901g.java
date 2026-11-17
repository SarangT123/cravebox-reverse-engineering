package s4;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import t4.InterfaceC1934a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1901g {

    /* renamed from: g, reason: collision with root package name */
    private static C1901g f17263g = new C1901g();

    /* renamed from: d, reason: collision with root package name */
    private ReactContext f17267d;

    /* renamed from: f, reason: collision with root package name */
    private int f17269f;

    /* renamed from: a, reason: collision with root package name */
    private final List f17264a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final Handler f17265b = new Handler(Looper.getMainLooper());

    /* renamed from: c, reason: collision with root package name */
    private final HashMap f17266c = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    private Boolean f17268e = Boolean.FALSE;

    private boolean g(InterfaceC1934a interfaceC1934a) {
        ReactContext reactContext;
        if (this.f17268e.booleanValue() && (reactContext = this.f17267d) != null && reactContext.hasActiveCatalystInstance()) {
            try {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.f17267d.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("rnfb_" + interfaceC1934a.b(), interfaceC1934a.a());
                return true;
            } catch (Exception e6) {
                Log.wtf("RNFB_EMITTER", "Error sending Event " + interfaceC1934a.b(), e6);
            }
        }
        return false;
    }

    public static C1901g i() {
        return f17263g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void j(ReactContext reactContext) {
        this.f17267d = reactContext;
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k(Boolean bool) {
        this.f17268e = bool;
        p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l(InterfaceC1934a interfaceC1934a) {
        synchronized (this.f17266c) {
            try {
                if (!this.f17266c.containsKey(interfaceC1934a.b()) || !g(interfaceC1934a)) {
                    this.f17264a.add(interfaceC1934a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p() {
        synchronized (this.f17266c) {
            try {
                ArrayList arrayList = new ArrayList(this.f17264a);
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    InterfaceC1934a interfaceC1934a = (InterfaceC1934a) obj;
                    if (this.f17266c.containsKey(interfaceC1934a.b())) {
                        this.f17264a.remove(interfaceC1934a);
                        o(interfaceC1934a);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e(String str) {
        synchronized (this.f17266c) {
            try {
                this.f17269f++;
                if (this.f17266c.containsKey(str)) {
                    this.f17266c.put(str, Integer.valueOf(((Integer) this.f17266c.get(str)).intValue() + 1));
                } else {
                    this.f17266c.put(str, 1);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f17265b.post(new Runnable() { // from class: s4.e
            @Override // java.lang.Runnable
            public final void run() {
                this.f17260m.p();
            }
        });
    }

    public void f(final ReactContext reactContext) {
        this.f17265b.post(new Runnable() { // from class: s4.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f17258m.j(reactContext);
            }
        });
    }

    public WritableMap h() {
        WritableMap writableMapCreateMap = Arguments.createMap();
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap.putInt("listeners", this.f17269f);
        writableMapCreateMap.putInt("queued", this.f17264a.size());
        synchronized (this.f17266c) {
            try {
                for (Map.Entry entry : this.f17266c.entrySet()) {
                    writableMapCreateMap2.putInt((String) entry.getKey(), ((Integer) entry.getValue()).intValue());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        writableMapCreateMap.putMap("events", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    public void m(final Boolean bool) {
        this.f17265b.post(new Runnable() { // from class: s4.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f17256m.k(bool);
            }
        });
    }

    public void n(String str, Boolean bool) {
        synchronized (this.f17266c) {
            try {
                if (this.f17266c.containsKey(str)) {
                    int iIntValue = ((Integer) this.f17266c.get(str)).intValue();
                    if (iIntValue <= 1 || bool.booleanValue()) {
                        this.f17266c.remove(str);
                    } else {
                        this.f17266c.put(str, Integer.valueOf(iIntValue - 1));
                    }
                    int i6 = this.f17269f;
                    if (!bool.booleanValue()) {
                        iIntValue = 1;
                    }
                    this.f17269f = i6 - iIntValue;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o(final InterfaceC1934a interfaceC1934a) {
        this.f17265b.post(new Runnable() { // from class: s4.f
            @Override // java.lang.Runnable
            public final void run() {
                this.f17261m.l(interfaceC1934a);
            }
        });
    }
}
