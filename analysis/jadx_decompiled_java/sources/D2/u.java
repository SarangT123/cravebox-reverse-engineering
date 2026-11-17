package D2;

import D2.j;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class u extends j {

    /* renamed from: t, reason: collision with root package name */
    static final j f342t = new u(null, new Object[0], 0);

    /* renamed from: q, reason: collision with root package name */
    private final transient Object f343q;

    /* renamed from: r, reason: collision with root package name */
    final transient Object[] f344r;

    /* renamed from: s, reason: collision with root package name */
    private final transient int f345s;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a extends k {

        /* renamed from: o, reason: collision with root package name */
        private final transient j f346o;

        /* renamed from: p, reason: collision with root package name */
        private final transient Object[] f347p;

        /* renamed from: q, reason: collision with root package name */
        private final transient int f348q;

        /* renamed from: r, reason: collision with root package name */
        private final transient int f349r;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: D2.u$a$a, reason: collision with other inner class name */
        class C0012a extends i {
            C0012a() {
            }

            @Override // java.util.List
            /* renamed from: A, reason: merged with bridge method [inline-methods] */
            public Map.Entry get(int i6) {
                C2.h.f(i6, a.this.f349r);
                int i7 = i6 * 2;
                Object obj = a.this.f347p[a.this.f348q + i7];
                Objects.requireNonNull(obj);
                Object obj2 = a.this.f347p[i7 + (a.this.f348q ^ 1)];
                Objects.requireNonNull(obj2);
                return new AbstractMap.SimpleImmutableEntry(obj, obj2);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public int size() {
                return a.this.f349r;
            }
        }

        a(j jVar, Object[] objArr, int i6, int i7) {
            this.f346o = jVar;
            this.f347p = objArr;
            this.f348q = i6;
            this.f349r = i7;
        }

        @Override // D2.h
        int c(Object[] objArr, int i6) {
            return i().c(objArr, i6);
        }

        @Override // D2.h, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value != null && value.equals(this.f346o.get(key))) {
                    return true;
                }
            }
            return false;
        }

        @Override // D2.k
        i n() {
            return new C0012a();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: q */
        public z iterator() {
            return i().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f349r;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class b extends k {

        /* renamed from: o, reason: collision with root package name */
        private final transient j f351o;

        /* renamed from: p, reason: collision with root package name */
        private final transient i f352p;

        b(j jVar, i iVar) {
            this.f351o = jVar;
            this.f352p = iVar;
        }

        @Override // D2.h
        int c(Object[] objArr, int i6) {
            return i().c(objArr, i6);
        }

        @Override // D2.h, java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            return this.f351o.get(obj) != null;
        }

        @Override // D2.k
        public i i() {
            return this.f352p;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        /* renamed from: q */
        public z iterator() {
            return i().iterator();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            return this.f351o.size();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static final class c extends i {

        /* renamed from: o, reason: collision with root package name */
        private final transient Object[] f353o;

        /* renamed from: p, reason: collision with root package name */
        private final transient int f354p;

        /* renamed from: q, reason: collision with root package name */
        private final transient int f355q;

        c(Object[] objArr, int i6, int i7) {
            this.f353o = objArr;
            this.f354p = i6;
            this.f355q = i7;
        }

        @Override // java.util.List
        public Object get(int i6) {
            C2.h.f(i6, this.f355q);
            Object obj = this.f353o[(i6 * 2) + this.f354p];
            Objects.requireNonNull(obj);
            return obj;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f355q;
        }
    }

    private u(Object obj, Object[] objArr, int i6) {
        this.f343q = obj;
        this.f344r = objArr;
        this.f345s = i6;
    }

    static u m(int i6, Object[] objArr) {
        return n(i6, objArr, null);
    }

    static u n(int i6, Object[] objArr, j.a aVar) {
        if (i6 == 0) {
            return (u) f342t;
        }
        if (i6 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[1];
            Objects.requireNonNull(obj2);
            d.a(obj, obj2);
            return new u(null, objArr, 1);
        }
        C2.h.j(i6, objArr.length >> 1);
        Object objO = o(objArr, i6, k.l(i6), 0);
        if (objO instanceof Object[]) {
            Object[] objArr2 = (Object[]) objO;
            j.a.C0010a c0010a = (j.a.C0010a) objArr2[2];
            if (aVar == null) {
                throw c0010a.a();
            }
            aVar.f329e = c0010a;
            Object obj3 = objArr2[0];
            int iIntValue = ((Integer) objArr2[1]).intValue();
            objArr = Arrays.copyOf(objArr, iIntValue * 2);
            objO = obj3;
            i6 = iIntValue;
        }
        return new u(objO, objArr, i6);
    }

    private static Object o(Object[] objArr, int i6, int i7, int i8) {
        int i9;
        j.a.C0010a c0010a = null;
        int i10 = 1;
        if (i6 == 1) {
            Object obj = objArr[i8];
            Objects.requireNonNull(obj);
            Object obj2 = objArr[i8 ^ 1];
            Objects.requireNonNull(obj2);
            d.a(obj, obj2);
            return null;
        }
        int i11 = i7 - 1;
        if (i7 <= 128) {
            byte[] bArr = new byte[i7];
            Arrays.fill(bArr, (byte) -1);
            int i12 = 0;
            for (int i13 = 0; i13 < i6; i13++) {
                int i14 = (i13 * 2) + i8;
                int i15 = (i12 * 2) + i8;
                Object obj3 = objArr[i14];
                Objects.requireNonNull(obj3);
                Object obj4 = objArr[i14 ^ 1];
                Objects.requireNonNull(obj4);
                d.a(obj3, obj4);
                int iA = g.a(obj3.hashCode());
                while (true) {
                    int i16 = iA & i11;
                    int i17 = bArr[i16] & 255;
                    if (i17 == 255) {
                        bArr[i16] = (byte) i15;
                        if (i12 < i13) {
                            objArr[i15] = obj3;
                            objArr[i15 ^ 1] = obj4;
                        }
                        i12++;
                    } else {
                        if (obj3.equals(objArr[i17])) {
                            int i18 = i17 ^ 1;
                            Object obj5 = objArr[i18];
                            Objects.requireNonNull(obj5);
                            c0010a = new j.a.C0010a(obj3, obj4, obj5);
                            objArr[i18] = obj4;
                            break;
                        }
                        iA = i16 + 1;
                    }
                }
            }
            return i12 == i6 ? bArr : new Object[]{bArr, Integer.valueOf(i12), c0010a};
        }
        if (i7 <= 32768) {
            short[] sArr = new short[i7];
            Arrays.fill(sArr, (short) -1);
            int i19 = 0;
            for (int i20 = 0; i20 < i6; i20++) {
                int i21 = (i20 * 2) + i8;
                int i22 = (i19 * 2) + i8;
                Object obj6 = objArr[i21];
                Objects.requireNonNull(obj6);
                Object obj7 = objArr[i21 ^ 1];
                Objects.requireNonNull(obj7);
                d.a(obj6, obj7);
                int iA2 = g.a(obj6.hashCode());
                while (true) {
                    int i23 = iA2 & i11;
                    int i24 = sArr[i23] & 65535;
                    if (i24 == 65535) {
                        sArr[i23] = (short) i22;
                        if (i19 < i20) {
                            objArr[i22] = obj6;
                            objArr[i22 ^ 1] = obj7;
                        }
                        i19++;
                    } else {
                        if (obj6.equals(objArr[i24])) {
                            int i25 = i24 ^ 1;
                            Object obj8 = objArr[i25];
                            Objects.requireNonNull(obj8);
                            c0010a = new j.a.C0010a(obj6, obj7, obj8);
                            objArr[i25] = obj7;
                            break;
                        }
                        iA2 = i23 + 1;
                    }
                }
            }
            return i19 == i6 ? sArr : new Object[]{sArr, Integer.valueOf(i19), c0010a};
        }
        int[] iArr = new int[i7];
        Arrays.fill(iArr, -1);
        int i26 = 0;
        int i27 = 0;
        while (i26 < i6) {
            int i28 = (i26 * 2) + i8;
            int i29 = (i27 * 2) + i8;
            Object obj9 = objArr[i28];
            Objects.requireNonNull(obj9);
            Object obj10 = objArr[i28 ^ i10];
            Objects.requireNonNull(obj10);
            d.a(obj9, obj10);
            int iA3 = g.a(obj9.hashCode());
            while (true) {
                int i30 = iA3 & i11;
                int i31 = iArr[i30];
                if (i31 == -1) {
                    iArr[i30] = i29;
                    if (i27 < i26) {
                        objArr[i29] = obj9;
                        objArr[i29 ^ 1] = obj10;
                    }
                    i27++;
                    i9 = i10;
                } else {
                    i9 = i10;
                    if (obj9.equals(objArr[i31])) {
                        int i32 = i31 ^ 1;
                        Object obj11 = objArr[i32];
                        Objects.requireNonNull(obj11);
                        c0010a = new j.a.C0010a(obj9, obj10, obj11);
                        objArr[i32] = obj10;
                        break;
                    }
                    iA3 = i30 + 1;
                    i10 = i9;
                }
            }
            i26++;
            i10 = i9;
        }
        int i33 = i10;
        if (i27 == i6) {
            return iArr;
        }
        Object[] objArr2 = new Object[3];
        objArr2[0] = iArr;
        objArr2[i33] = Integer.valueOf(i27);
        objArr2[2] = c0010a;
        return objArr2;
    }

    static Object p(Object obj, Object[] objArr, int i6, int i7, Object obj2) {
        if (obj2 == null) {
            return null;
        }
        if (i6 == 1) {
            Object obj3 = objArr[i7];
            Objects.requireNonNull(obj3);
            if (!obj3.equals(obj2)) {
                return null;
            }
            Object obj4 = objArr[i7 ^ 1];
            Objects.requireNonNull(obj4);
            return obj4;
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            int length = bArr.length - 1;
            int iA = g.a(obj2.hashCode());
            while (true) {
                int i8 = iA & length;
                int i9 = bArr[i8] & 255;
                if (i9 == 255) {
                    return null;
                }
                if (obj2.equals(objArr[i9])) {
                    return objArr[i9 ^ 1];
                }
                iA = i8 + 1;
            }
        } else if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            int length2 = sArr.length - 1;
            int iA2 = g.a(obj2.hashCode());
            while (true) {
                int i10 = iA2 & length2;
                int i11 = sArr[i10] & 65535;
                if (i11 == 65535) {
                    return null;
                }
                if (obj2.equals(objArr[i11])) {
                    return objArr[i11 ^ 1];
                }
                iA2 = i10 + 1;
            }
        } else {
            int[] iArr = (int[]) obj;
            int length3 = iArr.length - 1;
            int iA3 = g.a(obj2.hashCode());
            while (true) {
                int i12 = iA3 & length3;
                int i13 = iArr[i12];
                if (i13 == -1) {
                    return null;
                }
                if (obj2.equals(objArr[i13])) {
                    return objArr[i13 ^ 1];
                }
                iA3 = i12 + 1;
            }
        }
    }

    @Override // D2.j
    k c() {
        return new a(this, this.f344r, 0, this.f345s);
    }

    @Override // D2.j
    k d() {
        return new b(this, new c(this.f344r, 0, this.f345s));
    }

    @Override // D2.j
    h e() {
        return new c(this.f344r, 1, this.f345s);
    }

    @Override // D2.j, java.util.Map
    public Object get(Object obj) {
        Object objP = p(this.f343q, this.f344r, this.f345s, 0, obj);
        if (objP == null) {
            return null;
        }
        return objP;
    }

    @Override // java.util.Map
    public int size() {
        return this.f345s;
    }
}
