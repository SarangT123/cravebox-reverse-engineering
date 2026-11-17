package C1;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f232a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f233b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static abstract class a {
        public abstract a a(String str, int i6);

        public abstract a b(String str, Object obj);

        public abstract void c();
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: C1.b$b, reason: collision with other inner class name */
    private static final class C0007b extends a {

        /* renamed from: a, reason: collision with root package name */
        private final long f234a;

        public C0007b(long j6) {
            this.f234a = j6;
        }

        @Override // C1.b.a
        public a a(String key, int i6) {
            m.f(key, "key");
            return this;
        }

        @Override // C1.b.a
        public a b(String key, Object value) {
            m.f(key, "key");
            m.f(value, "value");
            return this;
        }

        @Override // C1.b.a
        public void c() {
            C1.a.i(this.f234a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class c extends a {

        /* renamed from: a, reason: collision with root package name */
        private final long f235a;

        /* renamed from: b, reason: collision with root package name */
        private final String f236b;

        /* renamed from: c, reason: collision with root package name */
        private final List f237c;

        public c(long j6, String sectionName) {
            m.f(sectionName, "sectionName");
            this.f235a = j6;
            this.f236b = sectionName;
            this.f237c = new ArrayList();
        }

        private final void d(String str, String str2) {
            this.f237c.add(str + ": " + str2);
        }

        @Override // C1.b.a
        public a a(String key, int i6) {
            m.f(key, "key");
            d(key, String.valueOf(i6));
            return this;
        }

        @Override // C1.b.a
        public a b(String key, Object value) {
            m.f(key, "key");
            m.f(value, "value");
            d(key, value.toString());
            return this;
        }

        @Override // C1.b.a
        public void c() {
            String str;
            long j6 = this.f235a;
            String str2 = this.f236b;
            if (!b.f233b || this.f237c.isEmpty()) {
                str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            } else {
                str = " (" + C1.c.a(", ", this.f237c) + ")";
            }
            C1.a.c(j6, str2 + str);
        }
    }

    private b() {
    }

    public static final a a(long j6, String sectionName) {
        m.f(sectionName, "sectionName");
        return new c(j6, sectionName);
    }

    public static final a b(long j6) {
        return new C0007b(j6);
    }
}
