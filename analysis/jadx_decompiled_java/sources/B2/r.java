package B2;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class r {
    public static final List a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            t tVar = (t) it.next();
            Bundle bundle = new Bundle();
            bundle.putInt("event_type", tVar.a());
            bundle.putLong("event_timestamp", tVar.b());
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static final void b(int i6, List list) {
        list.add(t.c(i6, System.currentTimeMillis()));
    }
}
