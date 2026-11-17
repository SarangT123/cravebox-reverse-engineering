package J1;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: c, reason: collision with root package name */
    private static final d f2623c = new a().a();

    /* renamed from: a, reason: collision with root package name */
    private final String f2624a;

    /* renamed from: b, reason: collision with root package name */
    private final List f2625b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private String f2626a = PointerEventHelper.POINTER_TYPE_UNKNOWN;

        /* renamed from: b, reason: collision with root package name */
        private List f2627b = new ArrayList();

        a() {
        }

        public d a() {
            return new d(this.f2626a, Collections.unmodifiableList(this.f2627b));
        }

        public a b(List list) {
            this.f2627b = list;
            return this;
        }

        public a c(String str) {
            this.f2626a = str;
            return this;
        }
    }

    d(String str, List list) {
        this.f2624a = str;
        this.f2625b = list;
    }

    public static a c() {
        return new a();
    }

    public List a() {
        return this.f2625b;
    }

    public String b() {
        return this.f2624a;
    }
}
