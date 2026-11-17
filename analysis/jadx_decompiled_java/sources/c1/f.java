package c1;

import com.facebook.react.uimanager.ViewDefaults;
import e1.n;
import e1.o;
import java.util.Collections;
import java.util.List;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f implements d {

    /* renamed from: a, reason: collision with root package name */
    private final b f9548a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class a implements b {
        @Override // c1.f.b
        public List a() {
            return Collections.EMPTY_LIST;
        }

        @Override // c1.f.b
        public int b() {
            return 0;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface b {
        List a();

        int b();
    }

    public f() {
        this(new a());
    }

    @Override // c1.d
    public o a(int i6) {
        return n.d(i6, i6 >= this.f9548a.b(), false);
    }

    @Override // c1.d
    public int b(int i6) {
        List listA = this.f9548a.a();
        if (listA == null || listA.isEmpty()) {
            return i6 + 1;
        }
        for (int i7 = 0; i7 < listA.size(); i7++) {
            if (((Integer) listA.get(i7)).intValue() > i6) {
                return ((Integer) listA.get(i7)).intValue();
            }
        }
        return ViewDefaults.NUMBER_OF_LINES;
    }

    @Override // c1.d
    public boolean c() {
        return true;
    }

    public f(b bVar) {
        this.f9548a = (b) AbstractC1825k.g(bVar);
    }
}
