package O3;

import java.math.BigInteger;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.EllipticCurve;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class a {
    public static boolean a(BigInteger bigInteger, BigInteger bigInteger2, ECParameterSpec eCParameterSpec) {
        EllipticCurve curve = eCParameterSpec.getCurve();
        BigInteger a6 = curve.getA();
        BigInteger b6 = curve.getB();
        BigInteger p6 = ((ECFieldFp) curve.getField()).getP();
        return bigInteger2.pow(2).mod(p6).equals(bigInteger.pow(3).add(a6.multiply(bigInteger)).add(b6).mod(p6));
    }
}
