package B;

import B.g;
import androidx.datastore.preferences.protobuf.AbstractC0591f;
import androidx.datastore.preferences.protobuf.AbstractC0603s;
import androidx.datastore.preferences.protobuf.I;
import androidx.datastore.preferences.protobuf.P;
import com.facebook.react.uimanager.events.PointerEventHelper;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class h extends AbstractC0603s implements I {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final h DEFAULT_INSTANCE;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile P PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_ = 0;
    private Object value_;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a extends AbstractC0603s.a implements I {
        /* synthetic */ a(e eVar) {
            this();
        }

        public a A(String str) {
            m();
            ((h) this.f8590n).o0(str);
            return this;
        }

        public a B(g.a aVar) {
            m();
            ((h) this.f8590n).p0((g) aVar.j());
            return this;
        }

        public a r(boolean z6) {
            m();
            ((h) this.f8590n).i0(z6);
            return this;
        }

        public a s(AbstractC0591f abstractC0591f) {
            m();
            ((h) this.f8590n).j0(abstractC0591f);
            return this;
        }

        public a u(double d6) {
            m();
            ((h) this.f8590n).k0(d6);
            return this;
        }

        public a v(float f6) {
            m();
            ((h) this.f8590n).l0(f6);
            return this;
        }

        public a w(int i6) {
            m();
            ((h) this.f8590n).m0(i6);
            return this;
        }

        public a z(long j6) {
            m();
            ((h) this.f8590n).n0(j6);
            return this;
        }

        private a() {
            super(h.DEFAULT_INSTANCE);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum b {
        BOOLEAN(1),
        FLOAT(2),
        INTEGER(3),
        LONG(4),
        STRING(5),
        STRING_SET(6),
        DOUBLE(7),
        BYTES(8),
        VALUE_NOT_SET(0);


        /* renamed from: m, reason: collision with root package name */
        private final int f96m;

        b(int i6) {
            this.f96m = i6;
        }

        public static b i(int i6) {
            switch (i6) {
                case 0:
                    return VALUE_NOT_SET;
                case 1:
                    return BOOLEAN;
                case 2:
                    return FLOAT;
                case 3:
                    return INTEGER;
                case 4:
                    return LONG;
                case 5:
                    return STRING;
                case 6:
                    return STRING_SET;
                case 7:
                    return DOUBLE;
                case 8:
                    return BYTES;
                default:
                    return null;
            }
        }
    }

    static {
        h hVar = new h();
        DEFAULT_INSTANCE = hVar;
        AbstractC0603s.L(h.class, hVar);
    }

    private h() {
    }

    public static h Z() {
        return DEFAULT_INSTANCE;
    }

    public static a h0() {
        return (a) DEFAULT_INSTANCE.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i0(boolean z6) {
        this.valueCase_ = 1;
        this.value_ = Boolean.valueOf(z6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j0(AbstractC0591f abstractC0591f) {
        abstractC0591f.getClass();
        this.valueCase_ = 8;
        this.value_ = abstractC0591f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k0(double d6) {
        this.valueCase_ = 7;
        this.value_ = Double.valueOf(d6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l0(float f6) {
        this.valueCase_ = 2;
        this.value_ = Float.valueOf(f6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m0(int i6) {
        this.valueCase_ = 3;
        this.value_ = Integer.valueOf(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n0(long j6) {
        this.valueCase_ = 4;
        this.value_ = Long.valueOf(j6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o0(String str) {
        str.getClass();
        this.valueCase_ = 5;
        this.value_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p0(g gVar) {
        gVar.getClass();
        this.value_ = gVar;
        this.valueCase_ = 6;
    }

    public boolean X() {
        if (this.valueCase_ == 1) {
            return ((Boolean) this.value_).booleanValue();
        }
        return false;
    }

    public AbstractC0591f Y() {
        return this.valueCase_ == 8 ? (AbstractC0591f) this.value_ : AbstractC0591f.f8403n;
    }

    public double a0() {
        if (this.valueCase_ == 7) {
            return ((Double) this.value_).doubleValue();
        }
        return 0.0d;
    }

    public float b0() {
        if (this.valueCase_ == 2) {
            return ((Float) this.value_).floatValue();
        }
        return 0.0f;
    }

    public int c0() {
        if (this.valueCase_ == 3) {
            return ((Integer) this.value_).intValue();
        }
        return 0;
    }

    public long d0() {
        if (this.valueCase_ == 4) {
            return ((Long) this.value_).longValue();
        }
        return 0L;
    }

    public String e0() {
        return this.valueCase_ == 5 ? (String) this.value_ : PointerEventHelper.POINTER_TYPE_UNKNOWN;
    }

    public g f0() {
        return this.valueCase_ == 6 ? (g) this.value_ : g.S();
    }

    public b g0() {
        return b.i(this.valueCase_);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0603s
    protected final Object r(AbstractC0603s.d dVar, Object obj, Object obj2) {
        P bVar;
        e eVar = null;
        switch (e.f84a[dVar.ordinal()]) {
            case 1:
                return new h();
            case 2:
                return new a(eVar);
            case 3:
                return AbstractC0603s.H(DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", g.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                P p6 = PARSER;
                if (p6 != null) {
                    return p6;
                }
                synchronized (h.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC0603s.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
