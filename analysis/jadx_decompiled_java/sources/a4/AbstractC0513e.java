package a4;

import R3.m;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.ParseException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: a4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0513e {

    /* renamed from: a, reason: collision with root package name */
    private static final R3.d f6559a = new R3.e().d().e(m.f4269o).c().b();

    public static C0511c a(Map map, String str) {
        String strG = g(map, str);
        if (strG == null) {
            return null;
        }
        return new C0511c(strG);
    }

    public static boolean b(Map map, String str) throws ParseException {
        Boolean bool = (Boolean) c(map, str, Boolean.class);
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new ParseException("JSON object member with key " + str + " is missing or null", 0);
    }

    private static Object c(Map map, String str, Class cls) throws ParseException {
        if (map.get(str) == null) {
            return null;
        }
        Object obj = map.get(str);
        if (cls.isAssignableFrom(obj.getClass())) {
            return obj;
        }
        throw new ParseException("Unexpected type of JSON object member with key " + str + PointerEventHelper.POINTER_TYPE_UNKNOWN, 0);
    }

    public static List d(Map map, String str) {
        return (List) c(map, str, List.class);
    }

    public static Map e(Map map, String str) throws ParseException {
        Map map2 = (Map) c(map, str, Map.class);
        if (map2 == null) {
            return null;
        }
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            if (!(it.next() instanceof String)) {
                throw new ParseException("JSON object member with key " + str + " not a JSON object", 0);
            }
        }
        return map2;
    }

    public static long f(Map map, String str) throws ParseException {
        Number number = (Number) c(map, str, Number.class);
        if (number != null) {
            return number.longValue();
        }
        throw new ParseException("JSON object member with key " + str + " is missing or null", 0);
    }

    public static String g(Map map, String str) {
        return (String) c(map, str, String.class);
    }

    public static String[] h(Map map, String str) throws ParseException {
        List listD = d(map, str);
        if (listD == null) {
            return null;
        }
        try {
            return (String[]) listD.toArray(new String[0]);
        } catch (ArrayStoreException unused) {
            throw new ParseException("JSON object member with key \"" + str + "\" is not an array of strings", 0);
        }
    }

    public static List i(Map map, String str) throws ParseException {
        String[] strArrH = h(map, str);
        if (strArrH == null) {
            return null;
        }
        return Arrays.asList(strArrH);
    }

    public static URI j(Map map, String str) throws ParseException {
        String strG = g(map, str);
        if (strG == null) {
            return null;
        }
        try {
            return new URI(strG);
        } catch (URISyntaxException e6) {
            throw new ParseException(e6.getMessage(), 0);
        }
    }

    public static Map k() {
        return new HashMap();
    }

    public static Map l(String str) {
        return m(str, -1);
    }

    public static Map m(String str, int i6) throws ParseException {
        if (str.trim().isEmpty()) {
            throw new ParseException("Invalid JSON object", 0);
        }
        if (i6 >= 0 && str.length() > i6) {
            throw new ParseException("The parsed string is longer than the max accepted size of " + i6 + " characters", 0);
        }
        try {
            return (Map) f6559a.j(str, Y3.a.c(Map.class, String.class, Object.class).e());
        } catch (Exception e6) {
            throw new ParseException("Invalid JSON: " + e6.getMessage(), 0);
        } catch (StackOverflowError unused) {
            throw new ParseException("Excessive JSON object and / or array nesting", 0);
        }
    }

    public static String n(Map map) {
        return f6559a.r(map);
    }
}
