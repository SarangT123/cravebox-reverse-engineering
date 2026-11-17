package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.h0;
import com.facebook.react.views.text.TextAttributeProps;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.datastore.preferences.protobuf.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0601p {

    /* renamed from: d, reason: collision with root package name */
    private static final C0601p f8515d = new C0601p(true);

    /* renamed from: a, reason: collision with root package name */
    private final Z f8516a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f8517b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f8518c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.p$a */
    static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f8519a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f8520b;

        static {
            int[] iArr = new int[h0.b.values().length];
            f8520b = iArr;
            try {
                iArr[h0.b.f8477o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8520b[h0.b.f8478p.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8520b[h0.b.f8479q.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f8520b[h0.b.f8480r.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f8520b[h0.b.f8481s.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f8520b[h0.b.f8482t.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f8520b[h0.b.f8483u.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f8520b[h0.b.f8484v.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f8520b[h0.b.f8486x.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f8520b[h0.b.f8487y.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f8520b[h0.b.f8485w.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f8520b[h0.b.f8488z.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f8520b[h0.b.f8470A.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f8520b[h0.b.f8472C.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f8520b[h0.b.f8473D.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f8520b[h0.b.f8474E.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f8520b[h0.b.f8475F.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f8520b[h0.b.f8471B.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[h0.c.values().length];
            f8519a = iArr2;
            try {
                iArr2[h0.c.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f8519a[h0.c.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f8519a[h0.c.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f8519a[h0.c.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f8519a[h0.c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f8519a[h0.c.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f8519a[h0.c.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f8519a[h0.c.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f8519a[h0.c.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.datastore.preferences.protobuf.p$b */
    public interface b extends Comparable {
        int c();

        boolean f();

        h0.b g();

        boolean k();
    }

    private C0601p() {
        this.f8516a = Z.q();
    }

    static int b(h0.b bVar, int i6, Object obj) {
        int iO = CodedOutputStream.O(i6);
        if (bVar == h0.b.f8486x) {
            iO *= 2;
        }
        return iO + c(bVar, obj);
    }

    static int c(h0.b bVar, Object obj) {
        switch (a.f8520b[bVar.ordinal()]) {
            case 1:
                return CodedOutputStream.i(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.q(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.x(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.S(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.v(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.o(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.m(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.d(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.s((H) obj);
            case 10:
                return CodedOutputStream.A((H) obj);
            case 11:
                return obj instanceof AbstractC0591f ? CodedOutputStream.g((AbstractC0591f) obj) : CodedOutputStream.N((String) obj);
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                return obj instanceof AbstractC0591f ? CodedOutputStream.g((AbstractC0591f) obj) : CodedOutputStream.e((byte[]) obj);
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                return CodedOutputStream.Q(((Integer) obj).intValue());
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                return CodedOutputStream.F(((Integer) obj).intValue());
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                return CodedOutputStream.H(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.J(((Integer) obj).intValue());
            case 17:
                return CodedOutputStream.L(((Long) obj).longValue());
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                return CodedOutputStream.k(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int d(b bVar, Object obj) {
        h0.b bVarG = bVar.g();
        int iC = bVar.c();
        if (!bVar.f()) {
            return b(bVarG, iC, obj);
        }
        List list = (List) obj;
        int size = list.size();
        int i6 = 0;
        if (!bVar.k()) {
            int iB = 0;
            while (i6 < size) {
                iB += b(bVarG, iC, list.get(i6));
                i6++;
            }
            return iB;
        }
        if (list.isEmpty()) {
            return 0;
        }
        int iC2 = 0;
        while (i6 < size) {
            iC2 += c(bVarG, list.get(i6));
            i6++;
        }
        return CodedOutputStream.O(iC) + iC2 + CodedOutputStream.Q(iC2);
    }

    private int g(Map.Entry entry) {
        androidx.appcompat.app.y.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    static int i(h0.b bVar, boolean z6) {
        if (z6) {
            return 2;
        }
        return bVar.i();
    }

    private static boolean l(Map.Entry entry) {
        androidx.appcompat.app.y.a(entry.getKey());
        throw null;
    }

    private static boolean m(h0.b bVar, Object obj) {
        AbstractC0604t.a(obj);
        switch (a.f8519a[bVar.e().ordinal()]) {
            case 7:
                if ((obj instanceof AbstractC0591f) || (obj instanceof byte[])) {
                }
                break;
            case 8:
                if (!(obj instanceof Integer)) {
                }
                break;
            case 9:
                if (!(obj instanceof H)) {
                }
                break;
        }
        return false;
    }

    private void q(Map.Entry entry) {
        androidx.appcompat.app.y.a(entry.getKey());
        entry.getValue();
        throw null;
    }

    public static C0601p r() {
        return new C0601p();
    }

    private void t(b bVar, Object obj) {
        if (!m(bVar.g(), obj)) {
            throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(bVar.c()), bVar.g().e(), obj.getClass().getName()));
        }
    }

    static void u(CodedOutputStream codedOutputStream, h0.b bVar, int i6, Object obj) {
        if (bVar == h0.b.f8486x) {
            codedOutputStream.q0(i6, (H) obj);
        } else {
            codedOutputStream.M0(i6, i(bVar, false));
            v(codedOutputStream, bVar, obj);
        }
    }

    static void v(CodedOutputStream codedOutputStream, h0.b bVar, Object obj) {
        switch (a.f8520b[bVar.ordinal()]) {
            case 1:
                codedOutputStream.h0(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.p0(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.x0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.Q0(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.v0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.n0(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.l0(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.b0(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.s0((H) obj);
                break;
            case 10:
                codedOutputStream.z0((H) obj);
                break;
            case 11:
                if (!(obj instanceof AbstractC0591f)) {
                    codedOutputStream.L0((String) obj);
                    break;
                } else {
                    codedOutputStream.f0((AbstractC0591f) obj);
                    break;
                }
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                if (!(obj instanceof AbstractC0591f)) {
                    codedOutputStream.c0((byte[]) obj);
                    break;
                } else {
                    codedOutputStream.f0((AbstractC0591f) obj);
                    break;
                }
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                codedOutputStream.O0(((Integer) obj).intValue());
                break;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                codedOutputStream.D0(((Integer) obj).intValue());
                break;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                codedOutputStream.F0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.H0(((Integer) obj).intValue());
                break;
            case 17:
                codedOutputStream.J0(((Long) obj).longValue());
                break;
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                codedOutputStream.j0(((Integer) obj).intValue());
                break;
        }
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public C0601p clone() {
        C0601p c0601pR = r();
        int iK = this.f8516a.k();
        for (int i6 = 0; i6 < iK; i6++) {
            Map.Entry entryJ = this.f8516a.j(i6);
            androidx.appcompat.app.y.a(entryJ.getKey());
            c0601pR.s(null, entryJ.getValue());
        }
        for (Map.Entry entry : this.f8516a.m()) {
            androidx.appcompat.app.y.a(entry.getKey());
            c0601pR.s(null, entry.getValue());
        }
        c0601pR.f8518c = this.f8518c;
        return c0601pR;
    }

    Iterator e() {
        return j() ? Collections.emptyIterator() : this.f8518c ? new C0606v(this.f8516a.h().iterator()) : this.f8516a.h().iterator();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0601p) {
            return this.f8516a.equals(((C0601p) obj).f8516a);
        }
        return false;
    }

    public int f() {
        int iK = this.f8516a.k();
        int iG = 0;
        for (int i6 = 0; i6 < iK; i6++) {
            iG += g(this.f8516a.j(i6));
        }
        Iterator it = this.f8516a.m().iterator();
        while (it.hasNext()) {
            iG += g((Map.Entry) it.next());
        }
        return iG;
    }

    public int h() {
        int iK = this.f8516a.k();
        int iD = 0;
        for (int i6 = 0; i6 < iK; i6++) {
            Map.Entry entryJ = this.f8516a.j(i6);
            androidx.appcompat.app.y.a(entryJ.getKey());
            iD += d(null, entryJ.getValue());
        }
        for (Map.Entry entry : this.f8516a.m()) {
            androidx.appcompat.app.y.a(entry.getKey());
            iD += d(null, entry.getValue());
        }
        return iD;
    }

    public int hashCode() {
        return this.f8516a.hashCode();
    }

    boolean j() {
        return this.f8516a.isEmpty();
    }

    public boolean k() {
        int iK = this.f8516a.k();
        for (int i6 = 0; i6 < iK; i6++) {
            if (!l(this.f8516a.j(i6))) {
                return false;
            }
        }
        Iterator it = this.f8516a.m().iterator();
        while (it.hasNext()) {
            if (!l((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    public Iterator n() {
        return j() ? Collections.emptyIterator() : this.f8518c ? new C0606v(this.f8516a.entrySet().iterator()) : this.f8516a.entrySet().iterator();
    }

    public void o() {
        if (this.f8517b) {
            return;
        }
        int iK = this.f8516a.k();
        for (int i6 = 0; i6 < iK; i6++) {
            Map.Entry entryJ = this.f8516a.j(i6);
            if (entryJ.getValue() instanceof AbstractC0603s) {
                ((AbstractC0603s) entryJ.getValue()).C();
            }
        }
        this.f8516a.p();
        this.f8517b = true;
    }

    public void p(C0601p c0601p) {
        int iK = c0601p.f8516a.k();
        for (int i6 = 0; i6 < iK; i6++) {
            q(c0601p.f8516a.j(i6));
        }
        Iterator it = c0601p.f8516a.m().iterator();
        while (it.hasNext()) {
            q((Map.Entry) it.next());
        }
    }

    public void s(b bVar, Object obj) {
        if (!bVar.f()) {
            t(bVar, obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj2 = arrayList.get(i6);
                i6++;
                t(bVar, obj2);
            }
            obj = arrayList;
        }
        this.f8516a.r(bVar, obj);
    }

    private C0601p(boolean z6) {
        this(Z.q());
        o();
    }

    private C0601p(Z z6) {
        this.f8516a = z6;
        o();
    }
}
