package S0;

import android.icu.text.Collator;
import android.icu.text.NumberingSystem;
import android.icu.util.Calendar;
import android.icu.util.ULocale;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class i {

    /* renamed from: a, reason: collision with root package name */
    public static String f4360a = "calendar";

    /* renamed from: b, reason: collision with root package name */
    public static String f4361b = "ca";

    /* renamed from: c, reason: collision with root package name */
    public static String f4362c = "numbers";

    /* renamed from: d, reason: collision with root package name */
    public static String f4363d = "nu";

    /* renamed from: e, reason: collision with root package name */
    public static String f4364e = "hours";

    /* renamed from: f, reason: collision with root package name */
    public static String f4365f = "hc";

    /* renamed from: g, reason: collision with root package name */
    public static String f4366g = "collation";

    /* renamed from: h, reason: collision with root package name */
    public static String f4367h = "co";

    /* renamed from: i, reason: collision with root package name */
    public static String f4368i = "colnumeric";

    /* renamed from: j, reason: collision with root package name */
    public static String f4369j = "kn";

    /* renamed from: k, reason: collision with root package name */
    public static String f4370k = "colcasefirst";

    /* renamed from: l, reason: collision with root package name */
    public static String f4371l = "kf";

    /* renamed from: m, reason: collision with root package name */
    private static HashMap f4372m = new a();

    /* renamed from: n, reason: collision with root package name */
    private static HashMap f4373n = new b();

    /* renamed from: o, reason: collision with root package name */
    private static final Map f4374o = new c();

    /* renamed from: p, reason: collision with root package name */
    private static Map f4375p = new d();

    /* renamed from: q, reason: collision with root package name */
    private static Map f4376q = new e();

    /* renamed from: r, reason: collision with root package name */
    private static Map f4377r = new f();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends HashMap {
        a() {
            put(i.f4361b, i.f4360a);
            put(i.f4363d, i.f4362c);
            put(i.f4365f, i.f4364e);
            put(i.f4367h, i.f4366g);
            put(i.f4369j, i.f4368i);
            put(i.f4371l, i.f4370k);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends HashMap {
        b() {
            put(i.f4360a, i.f4361b);
            put(i.f4362c, i.f4363d);
            put(i.f4364e, i.f4365f);
            put(i.f4366g, i.f4367h);
            put(i.f4368i, i.f4369j);
            put(i.f4370k, i.f4371l);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class c extends HashMap {
        c() {
            put("dictionary", "dict");
            put("phonebook", "phonebk");
            put("traditional", "trad");
            put("gb2312han", "gb2312");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class d extends HashMap {
        d() {
            put("gregorian", "gregory");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class e extends HashMap {
        e() {
            put("traditional", "traditio");
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class f extends HashMap {
        f() {
            put("nu", new String[]{"adlm", "ahom", "arab", "arabext", "bali", "beng", "bhks", "brah", "cakm", "cham", "deva", "diak", "fullwide", "gong", "gonm", "gujr", "guru", "hanidec", "hmng", "hmnp", "java", "kali", "khmr", "knda", "lana", "lanatham", "laoo", "latn", "lepc", "limb", "mathbold", "mathdbl", "mathmono", "mathsanb", "mathsans", "mlym", "modi", "mong", "mroo", "mtei", "mymr", "mymrshan", "mymrtlng", "newa", "nkoo", "olck", "orya", "osma", "rohg", "saur", "segment", "shrd", "sind", "sinh", "sora", "sund", "takr", "talu", "tamldec", "telu", "thai", "tibt", "tirh", "vaii", "wara", "wcho"});
            put("co", new String[]{"big5han", "compat", "dict", "direct", "ducet", "emoji", "eor", "gb2312", "phonebk", "phonetic", "pinyin", "reformed", "searchjl", "stroke", "trad", "unihan", "zhuyin"});
            put("ca", new String[]{"buddhist", "chinese", "coptic", "dangi", "ethioaa", "ethiopic", "gregory", "hebrew", "indian", "islamic", "islamic-umalqura", "islamic-tbla", "islamic-civil", "islamic-rgsa", "iso8601", "japanese", "persian", "roc"});
        }
    }

    public static String a(String str) {
        return f4372m.containsKey(str) ? (String) f4372m.get(str) : str;
    }

    public static String b(String str) {
        return f4373n.containsKey(str) ? (String) f4373n.get(str) : str;
    }

    public static boolean c(String str, String str2, S0.b bVar) {
        ULocale uLocale = (ULocale) bVar.h();
        String[] availableNames = new String[0];
        if (str.equals("co")) {
            if (str2.equals("standard") || str2.equals("search")) {
                return false;
            }
            availableNames = Collator.getKeywordValuesForLocale("co", uLocale, false);
        } else if (str.equals("ca")) {
            availableNames = Calendar.getKeywordValuesForLocale("ca", uLocale, false);
        } else if (str.equals("nu")) {
            availableNames = NumberingSystem.getAvailableNames();
        }
        if (availableNames.length == 0) {
            return true;
        }
        return Arrays.asList(availableNames).contains(str2);
    }

    public static String d(String str) {
        return !f4375p.containsKey(str) ? str : (String) f4375p.get(str);
    }

    public static String e(String str) {
        Map map = f4374o;
        return !map.containsKey(str) ? str : (String) map.get(str);
    }

    public static Object f(String str, Object obj) {
        return (str.equals("ca") && S0.d.m(obj)) ? d((String) obj) : (str.equals("nu") && S0.d.m(obj)) ? g((String) obj) : (str.equals("co") && S0.d.m(obj)) ? e((String) obj) : (str.equals("kn") && S0.d.m(obj) && obj.equals("yes")) ? S0.d.r("true") : ((str.equals("kn") || str.equals("kf")) && S0.d.m(obj) && obj.equals("no")) ? S0.d.r("false") : obj;
    }

    public static String g(String str) {
        return !f4376q.containsKey(str) ? str : (String) f4376q.get(str);
    }
}
