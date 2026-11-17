package a4;

import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.util.LinkedList;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: a4.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0515g {
    public static List a(List list) throws ParseException {
        if (list == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            if (list.get(i6) != null) {
                X509Certificate x509CertificateA = AbstractC0516h.a(((C0509a) list.get(i6)).a());
                if (x509CertificateA == null) {
                    throw new ParseException("Invalid X.509 certificate at position " + i6, 0);
                }
                linkedList.add(x509CertificateA);
            }
        }
        return linkedList;
    }

    public static List b(List list) throws ParseException {
        if (list == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        for (int i6 = 0; i6 < list.size(); i6++) {
            Object obj = list.get(i6);
            if (obj == null) {
                throw new ParseException("The X.509 certificate at position " + i6 + " must not be null", 0);
            }
            if (!(obj instanceof String)) {
                throw new ParseException("The X.509 certificate at position " + i6 + " must be encoded as a Base64 string", 0);
            }
            linkedList.add(new C0509a((String) obj));
        }
        return linkedList;
    }
}
