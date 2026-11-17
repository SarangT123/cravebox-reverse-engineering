package N3;

import L3.g;
import java.util.Collection;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {
    private static String a(Collection collection) {
        StringBuilder sb = new StringBuilder();
        Object[] array = collection.toArray();
        for (int i6 = 0; i6 < array.length; i6++) {
            if (i6 != 0) {
                if (i6 < array.length - 1) {
                    sb.append(", ");
                } else if (i6 == array.length - 1) {
                    sb.append(" or ");
                }
            }
            sb.append(array[i6].toString());
        }
        return sb.toString();
    }

    public static String b(g gVar, Collection collection) {
        return "Unsupported JWS algorithm " + gVar + ", must be " + a(collection);
    }
}
