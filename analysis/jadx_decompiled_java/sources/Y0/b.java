package Y0;

import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.uimanager.events.PointerEventHelper;
import g5.InterfaceC1490a;
import java.util.Arrays;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    public static final a f5485c = new a(null);

    /* renamed from: d, reason: collision with root package name */
    private static final Lazy f5486d = S4.f.b(new InterfaceC1490a() { // from class: Y0.a
        @Override // g5.InterfaceC1490a
        public final Object invoke() {
            return b.e();
        }
    });

    /* renamed from: a, reason: collision with root package name */
    public final int f5487a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5488b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Pattern d() {
            Object value = b.f5486d.getValue();
            m.e(value, "getValue(...)");
            return (Pattern) value;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String f(int i6) {
            return i6 == Integer.MAX_VALUE ? PointerEventHelper.POINTER_TYPE_UNKNOWN : String.valueOf(i6);
        }

        public final b b(int i6) {
            AbstractC1825k.b(Boolean.valueOf(i6 >= 0));
            return new b(i6, ViewDefaults.NUMBER_OF_LINES);
        }

        public final b c(String str) throws NumberFormatException {
            if (str == null) {
                return null;
            }
            try {
                String[] strArrSplit = d().split(str);
                AbstractC1825k.b(Boolean.valueOf(strArrSplit.length == 4));
                AbstractC1825k.b(Boolean.valueOf(m.b(strArrSplit[0], "bytes")));
                String str2 = strArrSplit[1];
                m.e(str2, "get(...)");
                int i6 = Integer.parseInt(str2);
                String str3 = strArrSplit[2];
                m.e(str3, "get(...)");
                int i7 = Integer.parseInt(str3);
                String str4 = strArrSplit[3];
                m.e(str4, "get(...)");
                int i8 = Integer.parseInt(str4);
                AbstractC1825k.b(Boolean.valueOf(i7 > i6));
                AbstractC1825k.b(Boolean.valueOf(i8 > i7));
                return i7 < i8 - 1 ? new b(i6, i7) : new b(i6, ViewDefaults.NUMBER_OF_LINES);
            } catch (IllegalArgumentException e6) {
                D d6 = D.f16155a;
                String str5 = String.format(null, "Invalid Content-Range header value: \"%s\"", Arrays.copyOf(new Object[]{str}, 1));
                m.e(str5, "format(...)");
                throw new IllegalArgumentException(str5, e6);
            }
        }

        public final b e(int i6) {
            AbstractC1825k.b(Boolean.valueOf(i6 > 0));
            return new b(0, i6);
        }

        private a() {
        }
    }

    public b(int i6, int i7) {
        this.f5487a = i6;
        this.f5488b = i7;
    }

    public static final b d(int i6) {
        return f5485c.b(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Pattern e() {
        return Pattern.compile("[-/ ]");
    }

    public static final b g(int i6) {
        return f5485c.e(i6);
    }

    public final boolean c(b bVar) {
        return bVar != null && this.f5487a <= bVar.f5487a && bVar.f5488b <= this.f5488b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!m.b(b.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        m.d(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.common.BytesRange");
        b bVar = (b) obj;
        return this.f5487a == bVar.f5487a && this.f5488b == bVar.f5488b;
    }

    public final String f() {
        D d6 = D.f16155a;
        a aVar = f5485c;
        String str = String.format(null, "bytes=%s-%s", Arrays.copyOf(new Object[]{aVar.f(this.f5487a), aVar.f(this.f5488b)}, 2));
        m.e(str, "format(...)");
        return str;
    }

    public int hashCode() {
        return (this.f5487a * 31) + this.f5488b;
    }

    public String toString() {
        D d6 = D.f16155a;
        a aVar = f5485c;
        String str = String.format(null, "%s-%s", Arrays.copyOf(new Object[]{aVar.f(this.f5487a), aVar.f(this.f5488b)}, 2));
        m.e(str, "format(...)");
        return str;
    }
}
