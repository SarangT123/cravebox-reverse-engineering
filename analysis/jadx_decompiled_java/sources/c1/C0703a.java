package c1;

import android.graphics.ColorSpace;
import com.facebook.imagepipeline.decoder.DecodeException;
import e1.C1435j;
import e1.InterfaceC1429d;
import e1.InterfaceC1430e;
import e1.n;
import e1.o;
import java.io.InputStream;
import java.util.Map;
import m1.C1684b;
import q0.AbstractC1825k;
import q0.InterfaceC1828n;
import u0.AbstractC1951a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0703a implements InterfaceC0704b {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC0704b f9532a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC0704b f9533b;

    /* renamed from: c, reason: collision with root package name */
    private final InterfaceC0704b f9534c;

    /* renamed from: d, reason: collision with root package name */
    private final i1.f f9535d;

    /* renamed from: e, reason: collision with root package name */
    private final InterfaceC1828n f9536e;

    /* renamed from: f, reason: collision with root package name */
    private final InterfaceC0704b f9537f;

    /* renamed from: g, reason: collision with root package name */
    private final Map f9538g;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: c1.a$a, reason: collision with other inner class name */
    class C0195a implements InterfaceC0704b {
        C0195a() {
        }

        @Override // c1.InterfaceC0704b
        public InterfaceC1429d a(C1435j c1435j, int i6, o oVar, Y0.d dVar) {
            ColorSpace colorSpaceY;
            U0.c cVarF = c1435j.F();
            if (((Boolean) C0703a.this.f9536e.get()).booleanValue()) {
                colorSpaceY = dVar.f5500k;
                if (colorSpaceY == null) {
                    colorSpaceY = c1435j.y();
                }
            } else {
                colorSpaceY = dVar.f5500k;
            }
            ColorSpace colorSpace = colorSpaceY;
            if (cVarF == U0.b.f4623b) {
                return C0703a.this.f(c1435j, i6, oVar, dVar, colorSpace);
            }
            if (cVarF == U0.b.f4625d) {
                return C0703a.this.e(c1435j, i6, oVar, dVar);
            }
            if (cVarF == U0.b.f4632k) {
                return C0703a.this.d(c1435j, i6, oVar, dVar);
            }
            if (cVarF == U0.b.f4635n) {
                return C0703a.this.h(c1435j, i6, oVar, dVar);
            }
            if (cVarF != U0.c.f4639d) {
                return C0703a.this.g(c1435j, dVar);
            }
            throw new DecodeException("unknown image format", c1435j);
        }
    }

    public C0703a(InterfaceC0704b interfaceC0704b, InterfaceC0704b interfaceC0704b2, InterfaceC0704b interfaceC0704b3, i1.f fVar) {
        this(interfaceC0704b, interfaceC0704b2, interfaceC0704b3, fVar, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InterfaceC1429d h(C1435j c1435j, int i6, o oVar, Y0.d dVar) {
        InterfaceC0704b interfaceC0704b = this.f9534c;
        if (interfaceC0704b != null) {
            return interfaceC0704b.a(c1435j, i6, oVar, dVar);
        }
        return null;
    }

    @Override // c1.InterfaceC0704b
    public InterfaceC1429d a(C1435j c1435j, int i6, o oVar, Y0.d dVar) {
        InputStream inputStreamM;
        InterfaceC0704b interfaceC0704b;
        InterfaceC0704b interfaceC0704b2 = dVar.f5499j;
        if (interfaceC0704b2 != null) {
            return interfaceC0704b2.a(c1435j, i6, oVar, dVar);
        }
        U0.c cVarF = c1435j.F();
        if ((cVarF == null || cVarF == U0.c.f4639d) && (inputStreamM = c1435j.M()) != null) {
            cVarF = U0.e.d(inputStreamM);
            c1435j.A0(cVarF);
        }
        Map map = this.f9538g;
        return (map == null || (interfaceC0704b = (InterfaceC0704b) map.get(cVarF)) == null) ? this.f9537f.a(c1435j, i6, oVar, dVar) : interfaceC0704b.a(c1435j, i6, oVar, dVar);
    }

    public InterfaceC1429d d(C1435j c1435j, int i6, o oVar, Y0.d dVar) {
        InterfaceC0704b interfaceC0704b;
        return (dVar.f5496g || (interfaceC0704b = this.f9533b) == null) ? g(c1435j, dVar) : interfaceC0704b.a(c1435j, i6, oVar, dVar);
    }

    public InterfaceC1429d e(C1435j c1435j, int i6, o oVar, Y0.d dVar) {
        InterfaceC0704b interfaceC0704b;
        if (c1435j.e() == -1 || c1435j.b() == -1) {
            throw new DecodeException("image width or height is incorrect", c1435j);
        }
        return (dVar.f5496g || (interfaceC0704b = this.f9532a) == null) ? g(c1435j, dVar) : interfaceC0704b.a(c1435j, i6, oVar, dVar);
    }

    public InterfaceC1430e f(C1435j c1435j, int i6, o oVar, Y0.d dVar, ColorSpace colorSpace) {
        AbstractC1951a abstractC1951aA = this.f9535d.a(c1435j, dVar.f5497h, null, i6, colorSpace);
        try {
            C1684b.a(null, abstractC1951aA);
            AbstractC1825k.g(abstractC1951aA);
            InterfaceC1430e interfaceC1430eL = InterfaceC1430e.l(abstractC1951aA, oVar, c1435j.q(), c1435j.v0());
            interfaceC1430eL.R("is_rounded", false);
            return interfaceC1430eL;
        } finally {
            AbstractC1951a.T(abstractC1951aA);
        }
    }

    public InterfaceC1430e g(C1435j c1435j, Y0.d dVar) {
        AbstractC1951a abstractC1951aB = this.f9535d.b(c1435j, dVar.f5497h, null, dVar.f5500k);
        try {
            C1684b.a(null, abstractC1951aB);
            AbstractC1825k.g(abstractC1951aB);
            InterfaceC1430e interfaceC1430eL = InterfaceC1430e.l(abstractC1951aB, n.f15282d, c1435j.q(), c1435j.v0());
            interfaceC1430eL.R("is_rounded", false);
            return interfaceC1430eL;
        } finally {
            AbstractC1951a.T(abstractC1951aB);
        }
    }

    public C0703a(InterfaceC0704b interfaceC0704b, InterfaceC0704b interfaceC0704b2, InterfaceC0704b interfaceC0704b3, i1.f fVar, Map map) {
        this(interfaceC0704b, interfaceC0704b2, interfaceC0704b3, fVar, map, q0.o.f16984b);
    }

    public C0703a(InterfaceC0704b interfaceC0704b, InterfaceC0704b interfaceC0704b2, InterfaceC0704b interfaceC0704b3, i1.f fVar, Map map, InterfaceC1828n interfaceC1828n) {
        this.f9537f = new C0195a();
        this.f9532a = interfaceC0704b;
        this.f9533b = interfaceC0704b2;
        this.f9534c = interfaceC0704b3;
        this.f9535d = fVar;
        this.f9538g = map;
        this.f9536e = interfaceC1828n;
    }
}
