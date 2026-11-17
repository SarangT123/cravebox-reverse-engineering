package b2;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import y2.C2125k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b2.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0683s {

    /* renamed from: a, reason: collision with root package name */
    private final Map f9499a = Collections.synchronizedMap(new WeakHashMap());

    /* renamed from: b, reason: collision with root package name */
    private final Map f9500b = Collections.synchronizedMap(new WeakHashMap());

    private final void h(boolean z6, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.f9499a) {
            map = new HashMap(this.f9499a);
        }
        synchronized (this.f9500b) {
            map2 = new HashMap(this.f9500b);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z6 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).d(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z6 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C2125k) entry2.getKey()).d(new ApiException(status));
            }
        }
    }

    final void c(BasePendingResult basePendingResult, boolean z6) {
        this.f9499a.put(basePendingResult, Boolean.valueOf(z6));
        basePendingResult.a(new C0681q(this, basePendingResult));
    }

    final void d(C2125k c2125k, boolean z6) {
        this.f9500b.put(c2125k, Boolean.valueOf(z6));
        c2125k.a().c(new C0682r(this, c2125k));
    }

    final void e(int i6, String str) {
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i6 == 1) {
            sb.append(" due to service disconnection.");
        } else if (i6 == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        h(true, new Status(20, sb.toString()));
    }

    public final void f() {
        h(false, C0669e.f9457p);
    }

    final boolean g() {
        return (this.f9499a.isEmpty() && this.f9500b.isEmpty()) ? false : true;
    }
}
