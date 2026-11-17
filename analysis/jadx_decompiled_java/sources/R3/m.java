package R3;

import com.nimbusds.jose.shaded.gson.JsonParseException;
import com.nimbusds.jose.shaded.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.math.BigDecimal;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class m implements n {

    /* renamed from: m, reason: collision with root package name */
    public static final m f4267m;

    /* renamed from: n, reason: collision with root package name */
    public static final m f4268n;

    /* renamed from: o, reason: collision with root package name */
    public static final m f4269o;

    /* renamed from: p, reason: collision with root package name */
    public static final m f4270p;

    /* renamed from: q, reason: collision with root package name */
    private static final /* synthetic */ m[] f4271q;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    enum a extends m {
        a(String str, int i6) {
            super(str, i6, null);
        }

        @Override // R3.n
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public Double e(Z3.a aVar) {
            return Double.valueOf(aVar.e0());
        }
    }

    static {
        a aVar = new a("DOUBLE", 0);
        f4267m = aVar;
        m mVar = new m("LAZILY_PARSED_NUMBER", 1) { // from class: R3.m.b
            {
                a aVar2 = null;
            }

            @Override // R3.n
            public Number e(Z3.a aVar2) {
                return new T3.g(aVar2.w0());
            }
        };
        f4268n = mVar;
        m mVar2 = new m("LONG_OR_DOUBLE", 2) { // from class: R3.m.c
            {
                a aVar2 = null;
            }

            @Override // R3.n
            public Number e(Z3.a aVar2) throws IOException, NumberFormatException {
                String strW0 = aVar2.w0();
                try {
                    try {
                        return Long.valueOf(Long.parseLong(strW0));
                    } catch (NumberFormatException unused) {
                        Double dValueOf = Double.valueOf(strW0);
                        if (dValueOf.isInfinite() || dValueOf.isNaN()) {
                            if (!aVar2.V()) {
                                throw new MalformedJsonException("JSON forbids NaN and infinities: " + dValueOf + "; at path " + aVar2.R());
                            }
                        }
                        return dValueOf;
                    }
                } catch (NumberFormatException e6) {
                    throw new JsonParseException("Cannot parse " + strW0 + "; at path " + aVar2.R(), e6);
                }
            }
        };
        f4269o = mVar2;
        m mVar3 = new m("BIG_DECIMAL", 3) { // from class: R3.m.d
            {
                a aVar2 = null;
            }

            @Override // R3.n
            /* renamed from: i, reason: merged with bridge method [inline-methods] */
            public BigDecimal e(Z3.a aVar2) throws IOException {
                String strW0 = aVar2.w0();
                try {
                    return new BigDecimal(strW0);
                } catch (NumberFormatException e6) {
                    throw new JsonParseException("Cannot parse " + strW0 + "; at path " + aVar2.R(), e6);
                }
            }
        };
        f4270p = mVar3;
        f4271q = new m[]{aVar, mVar, mVar2, mVar3};
    }

    private m(String str, int i6) {
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f4271q.clone();
    }

    /* synthetic */ m(String str, int i6, a aVar) {
        this(str, i6);
    }
}
