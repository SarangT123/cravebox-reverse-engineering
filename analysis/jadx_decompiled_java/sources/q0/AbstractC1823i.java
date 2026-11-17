package q0;

import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Arrays;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q0.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1823i {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: q0.i$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f16976a;

        /* renamed from: b, reason: collision with root package name */
        private final C0253a f16977b;

        /* renamed from: c, reason: collision with root package name */
        private C0253a f16978c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f16979d;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: q0.i$a$a, reason: collision with other inner class name */
        private static final class C0253a {

            /* renamed from: a, reason: collision with root package name */
            String f16980a;

            /* renamed from: b, reason: collision with root package name */
            Object f16981b;

            /* renamed from: c, reason: collision with root package name */
            C0253a f16982c;

            private C0253a() {
            }
        }

        private C0253a d() {
            C0253a c0253a = new C0253a();
            this.f16978c.f16982c = c0253a;
            this.f16978c = c0253a;
            return c0253a;
        }

        private a e(String str, Object obj) {
            C0253a c0253aD = d();
            c0253aD.f16981b = obj;
            c0253aD.f16980a = (String) AbstractC1825k.g(str);
            return this;
        }

        public a a(String str, int i6) {
            return e(str, String.valueOf(i6));
        }

        public a b(String str, Object obj) {
            return e(str, obj);
        }

        public a c(String str, boolean z6) {
            return e(str, String.valueOf(z6));
        }

        public String toString() {
            boolean z6 = this.f16979d;
            StringBuilder sb = new StringBuilder(32);
            sb.append(this.f16976a);
            sb.append('{');
            String str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
            for (C0253a c0253a = this.f16977b.f16982c; c0253a != null; c0253a = c0253a.f16982c) {
                Object obj = c0253a.f16981b;
                if (!z6 || obj != null) {
                    sb.append(str);
                    String str2 = c0253a.f16980a;
                    if (str2 != null) {
                        sb.append(str2);
                        sb.append('=');
                    }
                    if (obj == null || !obj.getClass().isArray()) {
                        sb.append(obj);
                    } else {
                        String strDeepToString = Arrays.deepToString(new Object[]{obj});
                        sb.append((CharSequence) strDeepToString, 1, strDeepToString.length() - 1);
                    }
                    str = ", ";
                }
            }
            sb.append('}');
            return sb.toString();
        }

        private a(String str) {
            C0253a c0253a = new C0253a();
            this.f16977b = c0253a;
            this.f16978c = c0253a;
            this.f16979d = false;
            this.f16976a = (String) AbstractC1825k.g(str);
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static a b(Object obj) {
        return new a(obj.getClass().getSimpleName());
    }
}
