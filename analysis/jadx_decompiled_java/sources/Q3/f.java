package Q3;

import java.text.ParseException;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public enum f {
    SIGN("sign"),
    VERIFY("verify"),
    ENCRYPT("encrypt"),
    DECRYPT("decrypt"),
    WRAP_KEY("wrapKey"),
    UNWRAP_KEY("unwrapKey"),
    DERIVE_KEY("deriveKey"),
    DERIVE_BITS("deriveBits");


    /* renamed from: m, reason: collision with root package name */
    private final String f4118m;

    f(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The key operation identifier must not be null");
        }
        this.f4118m = str;
    }

    public static Set i(List list) throws ParseException {
        f fVar;
        if (list == null) {
            return null;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null) {
                f[] fVarArrValues = values();
                int length = fVarArrValues.length;
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        fVar = null;
                        break;
                    }
                    fVar = fVarArrValues[i6];
                    if (str.equals(fVar.e())) {
                        break;
                    }
                    i6++;
                }
                if (fVar == null) {
                    throw new ParseException("Invalid JWK operation: " + str, 0);
                }
                linkedHashSet.add(fVar);
            }
        }
        return linkedHashSet;
    }

    public String e() {
        return this.f4118m;
    }

    @Override // java.lang.Enum
    public String toString() {
        return e();
    }
}
