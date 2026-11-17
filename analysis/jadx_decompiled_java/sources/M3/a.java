package M3;

import L3.h;
import L3.j;
import N3.c;
import N3.d;
import N3.e;
import a4.C0511c;
import com.nimbusds.jose.JOSEException;
import java.security.InvalidKeyException;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.RSAPublicKey;
import java.util.Set;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a extends e implements j {

    /* renamed from: d, reason: collision with root package name */
    private final c f3225d;

    /* renamed from: e, reason: collision with root package name */
    private final RSAPublicKey f3226e;

    public a(RSAPublicKey rSAPublicKey) {
        this(rSAPublicKey, null);
    }

    @Override // L3.j
    public boolean a(h hVar, byte[] bArr, C0511c c0511c) throws SignatureException, JOSEException, InvalidKeyException {
        if (!this.f3225d.c(hVar)) {
            return false;
        }
        Signature signatureA = d.a(hVar.g(), b().a());
        try {
            signatureA.initVerify(this.f3226e);
            try {
                signatureA.update(bArr);
                return signatureA.verify(c0511c.a());
            } catch (SignatureException unused) {
                return false;
            }
        } catch (InvalidKeyException e6) {
            throw new JOSEException("Invalid public RSA key: " + e6.getMessage(), e6);
        }
    }

    public a(RSAPublicKey rSAPublicKey, Set set) {
        c cVar = new c();
        this.f3225d = cVar;
        if (rSAPublicKey == null) {
            throw new IllegalArgumentException("The public RSA key must not be null");
        }
        this.f3226e = rSAPublicKey;
        cVar.d(set);
    }
}
