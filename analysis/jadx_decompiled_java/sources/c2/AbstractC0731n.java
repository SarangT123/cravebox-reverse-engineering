package c2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0731n {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: c2.n$a */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List f9707a;

        /* renamed from: b, reason: collision with root package name */
        private final Object f9708b;

        /* synthetic */ a(Object obj, byte[] bArr) {
            AbstractC0733p.l(obj);
            this.f9708b = obj;
            this.f9707a = new ArrayList();
        }

        public a a(String str, Object obj) {
            AbstractC0733p.l(str);
            int length = str.length();
            String strValueOf = String.valueOf(obj);
            StringBuilder sb = new StringBuilder(length + 1 + strValueOf.length());
            sb.append(str);
            sb.append("=");
            sb.append(strValueOf);
            this.f9707a.add(sb.toString());
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f9708b.getClass().getSimpleName());
            sb.append('{');
            List list = this.f9707a;
            int size = list.size();
            for (int i6 = 0; i6 < size; i6++) {
                sb.append((String) list.get(i6));
                if (i6 < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static int b(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static a c(Object obj) {
        return new a(obj, null);
    }
}
