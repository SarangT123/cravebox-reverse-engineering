package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class I5 extends M5 {
    I5() {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.M5
    public final void a() {
        if (!b()) {
            if (c() > 0) {
                androidx.appcompat.app.y.a(((J5) d(0)).e());
                throw null;
            }
            Iterator it = e().iterator();
            if (it.hasNext()) {
                androidx.appcompat.app.y.a(((Map.Entry) it.next()).getKey());
                throw null;
            }
        }
        super.a();
    }
}
