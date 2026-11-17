package R3;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b implements R3.c {

    /* renamed from: m, reason: collision with root package name */
    public static final b f4193m;

    /* renamed from: n, reason: collision with root package name */
    public static final b f4194n;

    /* renamed from: o, reason: collision with root package name */
    public static final b f4195o;

    /* renamed from: p, reason: collision with root package name */
    public static final b f4196p;

    /* renamed from: q, reason: collision with root package name */
    public static final b f4197q;

    /* renamed from: r, reason: collision with root package name */
    public static final b f4198r;

    /* renamed from: s, reason: collision with root package name */
    public static final b f4199s;

    /* renamed from: t, reason: collision with root package name */
    private static final /* synthetic */ b[] f4200t;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    enum a extends b {
        a(String str, int i6) {
            super(str, i6, null);
        }

        @Override // R3.c
        public String e(Field field) {
            return field.getName();
        }
    }

    static {
        a aVar = new a("IDENTITY", 0);
        f4193m = aVar;
        b bVar = new b("UPPER_CAMEL_CASE", 1) { // from class: R3.b.b
            {
                a aVar2 = null;
            }

            @Override // R3.c
            public String e(Field field) {
                return b.j(field.getName());
            }
        };
        f4194n = bVar;
        b bVar2 = new b("UPPER_CAMEL_CASE_WITH_SPACES", 2) { // from class: R3.b.c
            {
                a aVar2 = null;
            }

            @Override // R3.c
            public String e(Field field) {
                return b.j(b.i(field.getName(), ' '));
            }
        };
        f4195o = bVar2;
        b bVar3 = new b("UPPER_CASE_WITH_UNDERSCORES", 3) { // from class: R3.b.d
            {
                a aVar2 = null;
            }

            @Override // R3.c
            public String e(Field field) {
                return b.i(field.getName(), '_').toUpperCase(Locale.ENGLISH);
            }
        };
        f4196p = bVar3;
        b bVar4 = new b("LOWER_CASE_WITH_UNDERSCORES", 4) { // from class: R3.b.e
            {
                a aVar2 = null;
            }

            @Override // R3.c
            public String e(Field field) {
                return b.i(field.getName(), '_').toLowerCase(Locale.ENGLISH);
            }
        };
        f4197q = bVar4;
        b bVar5 = new b("LOWER_CASE_WITH_DASHES", 5) { // from class: R3.b.f
            {
                a aVar2 = null;
            }

            @Override // R3.c
            public String e(Field field) {
                return b.i(field.getName(), '-').toLowerCase(Locale.ENGLISH);
            }
        };
        f4198r = bVar5;
        b bVar6 = new b("LOWER_CASE_WITH_DOTS", 6) { // from class: R3.b.g
            {
                a aVar2 = null;
            }

            @Override // R3.c
            public String e(Field field) {
                return b.i(field.getName(), '.').toLowerCase(Locale.ENGLISH);
            }
        };
        f4199s = bVar6;
        f4200t = new b[]{aVar, bVar, bVar2, bVar3, bVar4, bVar5, bVar6};
    }

    private b(String str, int i6) {
    }

    static String i(String str, char c6) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i6 = 0; i6 < length; i6++) {
            char cCharAt = str.charAt(i6);
            if (Character.isUpperCase(cCharAt) && sb.length() != 0) {
                sb.append(c6);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    static String j(String str) {
        int length = str.length();
        int i6 = 0;
        while (true) {
            if (i6 >= length) {
                break;
            }
            char cCharAt = str.charAt(i6);
            if (!Character.isLetter(cCharAt)) {
                i6++;
            } else if (!Character.isUpperCase(cCharAt)) {
                char upperCase = Character.toUpperCase(cCharAt);
                if (i6 == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i6) + upperCase + str.substring(i6 + 1);
            }
        }
        return str;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f4200t.clone();
    }

    /* synthetic */ b(String str, int i6, a aVar) {
        this(str, i6);
    }
}
