package Y2;

import W2.AbstractC0409j;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class e {

    /* renamed from: a, reason: collision with root package name */
    private final Map f5585a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final int f5586b;

    /* renamed from: c, reason: collision with root package name */
    private final int f5587c;

    public e(int i6, int i7) {
        this.f5586b = i6;
        this.f5587c = i7;
    }

    private String b(String str) {
        if (str != null) {
            return c(str, this.f5587c);
        }
        throw new IllegalArgumentException("Custom attribute key must not be null.");
    }

    public static String c(String str, int i6) {
        if (str == null) {
            return str;
        }
        String strTrim = str.trim();
        return strTrim.length() > i6 ? strTrim.substring(0, i6) : strTrim;
    }

    public synchronized Map a() {
        return Collections.unmodifiableMap(new HashMap(this.f5585a));
    }

    public synchronized boolean d(String str, String str2) {
        String strB = b(str);
        if (this.f5585a.size() >= this.f5586b && !this.f5585a.containsKey(strB)) {
            T2.g.f().k("Ignored entry \"" + str + "\" when adding custom keys. Maximum allowable: " + this.f5586b);
            return false;
        }
        String strC = c(str2, this.f5587c);
        if (AbstractC0409j.z((String) this.f5585a.get(strB), strC)) {
            return false;
        }
        Map map = this.f5585a;
        if (str2 == null) {
            strC = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        }
        map.put(strB, strC);
        return true;
    }

    public synchronized void e(Map map) {
        try {
            int i6 = 0;
            for (Map.Entry entry : map.entrySet()) {
                String strB = b((String) entry.getKey());
                if (this.f5585a.size() < this.f5586b || this.f5585a.containsKey(strB)) {
                    String str = (String) entry.getValue();
                    this.f5585a.put(strB, str == null ? PointerEventHelper.POINTER_TYPE_UNKNOWN : c(str, this.f5587c));
                } else {
                    i6++;
                }
            }
            if (i6 > 0) {
                T2.g.f().k("Ignored " + i6 + " entries when adding custom keys. Maximum allowable: " + this.f5586b);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
