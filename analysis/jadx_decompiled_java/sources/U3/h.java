package U3;

import R3.n;
import R3.o;
import R3.p;
import com.nimbusds.jose.shaded.gson.JsonSyntaxException;
import java.io.IOException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h extends o {

    /* renamed from: b, reason: collision with root package name */
    private static final p f4681b = f(R3.m.f4268n);

    /* renamed from: a, reason: collision with root package name */
    private final n f4682a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements p {
        a() {
        }

        @Override // R3.p
        public o a(R3.d dVar, Y3.a aVar) {
            if (aVar.d() == Number.class) {
                return h.this;
            }
            return null;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f4684a;

        static {
            int[] iArr = new int[Z3.b.values().length];
            f4684a = iArr;
            try {
                iArr[Z3.b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4684a[Z3.b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4684a[Z3.b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private h(n nVar) {
        this.f4682a = nVar;
    }

    public static p e(n nVar) {
        return nVar == R3.m.f4268n ? f4681b : f(nVar);
    }

    private static p f(n nVar) {
        return new h(nVar).new a();
    }

    @Override // R3.o
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Number b(Z3.a aVar) throws IOException {
        Z3.b bVarY0 = aVar.y0();
        int i6 = b.f4684a[bVarY0.ordinal()];
        if (i6 == 1) {
            aVar.n0();
            return null;
        }
        if (i6 == 2 || i6 == 3) {
            return this.f4682a.e(aVar);
        }
        throw new JsonSyntaxException("Expecting number, got: " + bVarY0 + "; at path " + aVar.F());
    }

    @Override // R3.o
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public void d(Z3.c cVar, Number number) throws IOException {
        cVar.z0(number);
    }
}
