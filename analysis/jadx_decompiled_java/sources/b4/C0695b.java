package b4;

import L3.d;
import L3.i;
import L3.k;
import a4.C0511c;
import java.io.Serializable;
import java.text.ParseException;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: b4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0695b extends i implements Serializable {

    /* renamed from: s, reason: collision with root package name */
    private C0694a f9518s;

    public C0695b(C0511c c0511c, C0511c c0511c2, C0511c c0511c3) {
        super(c0511c, c0511c2, c0511c3);
    }

    public static C0695b o(String str) throws ParseException {
        C0511c[] c0511cArrE = d.e(str);
        if (c0511cArrE.length == 3) {
            return new C0695b(c0511cArrE[0], c0511cArrE[1], c0511cArrE[2]);
        }
        throw new ParseException("Unexpected number of Base64URL parts, must be three", 0);
    }

    @Override // L3.d
    protected void d(k kVar) {
        this.f9518s = null;
        super.d(kVar);
    }

    public C0694a n() throws ParseException {
        C0694a c0694a = this.f9518s;
        if (c0694a != null) {
            return c0694a;
        }
        Map mapE = b().e();
        if (mapE == null) {
            throw new ParseException("Payload of JWS object is not a valid JSON object", 0);
        }
        C0694a c0694aG = C0694a.g(mapE);
        this.f9518s = c0694aG;
        return c0694aG;
    }
}
