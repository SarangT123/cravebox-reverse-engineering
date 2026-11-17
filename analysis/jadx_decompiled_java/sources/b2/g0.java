package b2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import m.C1679a;
import q2.HandlerC1845p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class g0 {

    /* renamed from: a, reason: collision with root package name */
    private final Map f9483a = Collections.synchronizedMap(new C1679a());

    /* renamed from: b, reason: collision with root package name */
    private int f9484b = 0;

    /* renamed from: c, reason: collision with root package name */
    private Bundle f9485c;

    g0() {
    }

    final AbstractC0671g a(String str, Class cls) {
        return (AbstractC0671g) cls.cast(this.f9483a.get(str));
    }

    final void b(String str, AbstractC0671g abstractC0671g) {
        Map map = this.f9483a;
        if (map.containsKey(str)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 59);
            sb.append("LifecycleCallback with tag ");
            sb.append(str);
            sb.append(" already added to this fragment.");
            throw new IllegalArgumentException(sb.toString());
        }
        map.put(str, abstractC0671g);
        if (this.f9484b > 0) {
            new HandlerC1845p(Looper.getMainLooper()).post(new f0(this, abstractC0671g, str));
        }
    }

    final void c(Bundle bundle) {
        this.f9484b = 1;
        this.f9485c = bundle;
        for (Map.Entry entry : this.f9483a.entrySet()) {
            ((AbstractC0671g) entry.getValue()).f(bundle != null ? bundle.getBundle((String) entry.getKey()) : null);
        }
    }

    final void d() {
        this.f9484b = 2;
        Iterator it = this.f9483a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC0671g) it.next()).j();
        }
    }

    final void e() {
        this.f9484b = 3;
        Iterator it = this.f9483a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC0671g) it.next()).h();
        }
    }

    final void f(int i6, int i7, Intent intent) {
        Iterator it = this.f9483a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC0671g) it.next()).e(i6, i7, intent);
        }
    }

    final void g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        for (Map.Entry entry : this.f9483a.entrySet()) {
            Bundle bundle2 = new Bundle();
            ((AbstractC0671g) entry.getValue()).i(bundle2);
            bundle.putBundle((String) entry.getKey(), bundle2);
        }
    }

    final void h() {
        this.f9484b = 4;
        Iterator it = this.f9483a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC0671g) it.next()).k();
        }
    }

    final void i() {
        this.f9484b = 5;
        Iterator it = this.f9483a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC0671g) it.next()).g();
        }
    }

    final void j(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        Iterator it = this.f9483a.values().iterator();
        while (it.hasNext()) {
            ((AbstractC0671g) it.next()).a(str, fileDescriptor, printWriter, strArr);
        }
    }

    final /* synthetic */ int k() {
        return this.f9484b;
    }

    final /* synthetic */ Bundle l() {
        return this.f9485c;
    }
}
