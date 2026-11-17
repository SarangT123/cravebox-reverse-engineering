package N3;

import L3.g;
import com.nimbusds.jose.JOSEException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Signature;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d {
    public static Signature a(g gVar, Provider provider) throws JOSEException {
        Signature signatureB;
        Signature signatureC;
        Signature signatureB2;
        Signature signatureC2;
        Signature signatureB3;
        Signature signatureC3;
        Signature signatureB4;
        Signature signatureB5;
        Signature signatureB6;
        if (gVar.equals(g.f3069s) && (signatureB6 = b("SHA256withRSA", provider)) != null) {
            return signatureB6;
        }
        if (gVar.equals(g.f3070t) && (signatureB5 = b("SHA384withRSA", provider)) != null) {
            return signatureB5;
        }
        if (gVar.equals(g.f3071u) && (signatureB4 = b("SHA512withRSA", provider)) != null) {
            return signatureB4;
        }
        g gVar2 = g.f3076z;
        if (gVar.equals(gVar2) && (signatureC3 = c("RSASSA-PSS", provider, new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1))) != null) {
            return signatureC3;
        }
        if (gVar.equals(gVar2) && (signatureB3 = b("SHA256withRSAandMGF1", provider)) != null) {
            return signatureB3;
        }
        g gVar3 = g.f3063A;
        if (gVar.equals(gVar3) && (signatureC2 = c("RSASSA-PSS", provider, new PSSParameterSpec("SHA-384", "MGF1", MGF1ParameterSpec.SHA384, 48, 1))) != null) {
            return signatureC2;
        }
        if (gVar.equals(gVar3) && (signatureB2 = b("SHA384withRSAandMGF1", provider)) != null) {
            return signatureB2;
        }
        g gVar4 = g.f3064B;
        if (gVar.equals(gVar4) && (signatureC = c("RSASSA-PSS", provider, new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1))) != null) {
            return signatureC;
        }
        if (!gVar.equals(gVar4) || (signatureB = b("SHA512withRSAandMGF1", provider)) == null) {
            throw new JOSEException(a.b(gVar, e.f3434c));
        }
        return signatureB;
    }

    private static Signature b(String str, Provider provider) {
        return c(str, provider, null);
    }

    private static Signature c(String str, Provider provider, PSSParameterSpec pSSParameterSpec) throws JOSEException, InvalidAlgorithmParameterException {
        try {
            Signature signature = provider != null ? Signature.getInstance(str, provider) : Signature.getInstance(str);
            if (pSSParameterSpec == null) {
                return signature;
            }
            try {
                signature.setParameter(pSSParameterSpec);
                return signature;
            } catch (InvalidAlgorithmParameterException e6) {
                throw new JOSEException("Invalid RSASSA-PSS salt length parameter: " + e6.getMessage(), e6);
            }
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }
}
