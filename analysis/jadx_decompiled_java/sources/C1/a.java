package C1;

import com.facebook.systrace.TraceListener;
import java.lang.reflect.InvocationTargetException;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f225a = new a();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: C1.a$a, reason: collision with other inner class name */
    public static final class EnumC0006a {

        /* renamed from: n, reason: collision with root package name */
        public static final EnumC0006a f226n = new EnumC0006a("THREAD", 0, 't');

        /* renamed from: o, reason: collision with root package name */
        public static final EnumC0006a f227o = new EnumC0006a("PROCESS", 1, 'p');

        /* renamed from: p, reason: collision with root package name */
        public static final EnumC0006a f228p = new EnumC0006a("GLOBAL", 2, 'g');

        /* renamed from: q, reason: collision with root package name */
        private static final /* synthetic */ EnumC0006a[] f229q;

        /* renamed from: r, reason: collision with root package name */
        private static final /* synthetic */ EnumEntries f230r;

        /* renamed from: m, reason: collision with root package name */
        private final char f231m;

        static {
            EnumC0006a[] enumC0006aArrE = e();
            f229q = enumC0006aArrE;
            f230r = Z4.a.a(enumC0006aArrE);
        }

        private EnumC0006a(String str, int i6, char c6) {
            this.f231m = c6;
        }

        private static final /* synthetic */ EnumC0006a[] e() {
            return new EnumC0006a[]{f226n, f227o, f228p};
        }

        public static EnumC0006a valueOf(String str) {
            return (EnumC0006a) Enum.valueOf(EnumC0006a.class, str);
        }

        public static EnumC0006a[] values() {
            return (EnumC0006a[]) f229q.clone();
        }
    }

    private a() {
    }

    public static final void a(long j6, String sectionName, int i6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m.f(sectionName, "sectionName");
        S.a.a(sectionName, i6);
    }

    public static final void b(long j6, String sectionName, int i6, long j7) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m.f(sectionName, "sectionName");
        a(j6, sectionName, i6);
    }

    public static final void c(long j6, String sectionName) {
        m.f(sectionName, "sectionName");
        S.a.c(sectionName);
    }

    public static final void d(long j6, String sectionName, String[] args, int i6) {
        m.f(sectionName, "sectionName");
        m.f(args, "args");
        S.a.c(sectionName + "|" + f225a.e(args, i6));
    }

    private final String e(String[] strArr, int i6) {
        StringBuilder sb = new StringBuilder();
        for (int i7 = 1; i7 < i6; i7 += 2) {
            String str = strArr[i7 - 1];
            String str2 = strArr[i7];
            sb.append(str);
            sb.append('=');
            sb.append(str2);
            if (i7 < i6 - 1) {
                sb.append(';');
            }
        }
        String string = sb.toString();
        m.e(string, "toString(...)");
        return string;
    }

    public static final void f(long j6, String sectionName, int i6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m.f(sectionName, "sectionName");
        g(j6, sectionName, i6);
    }

    public static final void g(long j6, String sectionName, int i6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m.f(sectionName, "sectionName");
        S.a.d(sectionName, i6);
    }

    public static final void h(long j6, String sectionName, int i6, long j7) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m.f(sectionName, "sectionName");
        g(j6, sectionName, i6);
    }

    public static final void i(long j6) {
        S.a.f();
    }

    public static final boolean j(long j6) {
        return false;
    }

    public static final void l(long j6, String sectionName, int i6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m.f(sectionName, "sectionName");
        a(j6, sectionName, i6);
    }

    public static final void m(long j6, String counterName, int i6) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        m.f(counterName, "counterName");
        S.a.j(counterName, i6);
    }

    public static final void o(long j6, String sectionName, Runnable block) {
        m.f(sectionName, "sectionName");
        m.f(block, "block");
        c(j6, sectionName);
        try {
            block.run();
        } finally {
            i(j6);
        }
    }

    public static final void k(TraceListener traceListener) {
    }

    public static final void p(TraceListener traceListener) {
    }

    public static final void n(long j6, String str, EnumC0006a enumC0006a) {
    }
}
