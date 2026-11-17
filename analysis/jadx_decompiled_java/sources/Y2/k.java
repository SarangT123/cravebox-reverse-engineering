package Y2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    private final List f5620a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final int f5621b;

    public k(int i6) {
        this.f5621b = i6;
    }

    public List a() {
        List listB = b();
        ArrayList arrayList = new ArrayList();
        for (int i6 = 0; i6 < listB.size(); i6++) {
            arrayList.add(((j) listB.get(i6)).h());
        }
        return arrayList;
    }

    public synchronized List b() {
        return Collections.unmodifiableList(new ArrayList(this.f5620a));
    }

    public synchronized boolean c(List list) {
        this.f5620a.clear();
        if (list.size() <= this.f5621b) {
            return this.f5620a.addAll(list);
        }
        T2.g.f().k("Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.f5621b);
        return this.f5620a.addAll(list.subList(0, this.f5621b));
    }
}
