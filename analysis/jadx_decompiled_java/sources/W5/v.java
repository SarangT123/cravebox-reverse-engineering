package W5;

import T4.AbstractC0378c;
import java.util.List;
import java.util.RandomAccess;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class v extends AbstractC0378c implements RandomAccess {

    /* renamed from: p, reason: collision with root package name */
    public static final a f5326p = new a(null);

    /* renamed from: n, reason: collision with root package name */
    private final k[] f5327n;

    /* renamed from: o, reason: collision with root package name */
    private final int[] f5328o;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final void a(long j6, C0432h c0432h, int i6, List list, int i7, int i8, List list2) {
            int i9;
            int i10;
            int i11;
            long j7;
            int i12 = i6;
            if (i7 >= i8) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            for (int i13 = i7; i13 < i8; i13++) {
                if (((k) list.get(i13)).C() < i12) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
            k kVar = (k) list.get(i7);
            k kVar2 = (k) list.get(i8 - 1);
            if (i12 == kVar.C()) {
                int iIntValue = ((Number) list2.get(i7)).intValue();
                int i14 = i7 + 1;
                k kVar3 = (k) list.get(i14);
                i9 = i14;
                i10 = iIntValue;
                kVar = kVar3;
            } else {
                i9 = i7;
                i10 = -1;
            }
            if (kVar.n(i12) == kVar2.n(i12)) {
                int iMin = Math.min(kVar.C(), kVar2.C());
                int i15 = 0;
                for (int i16 = i12; i16 < iMin && kVar.n(i16) == kVar2.n(i16); i16++) {
                    i15++;
                }
                long jC = j6 + c(c0432h) + 2 + i15 + 1;
                c0432h.writeInt(-i15);
                c0432h.writeInt(i10);
                int i17 = i12 + i15;
                while (i12 < i17) {
                    c0432h.writeInt(kVar.n(i12) & 255);
                    i12++;
                }
                if (i9 + 1 == i8) {
                    if (i17 != ((k) list.get(i9)).C()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    c0432h.writeInt(((Number) list2.get(i9)).intValue());
                    return;
                } else {
                    C0432h c0432h2 = new C0432h();
                    c0432h.writeInt(((int) (c(c0432h2) + jC)) * (-1));
                    a(jC, c0432h2, i17, list, i9, i8, list2);
                    c0432h.C(c0432h2);
                    return;
                }
            }
            int i18 = 1;
            for (int i19 = i9 + 1; i19 < i8; i19++) {
                if (((k) list.get(i19 - 1)).n(i12) != ((k) list.get(i19)).n(i12)) {
                    i18++;
                }
            }
            long jC2 = j6 + c(c0432h) + 2 + (i18 * 2);
            c0432h.writeInt(i18);
            c0432h.writeInt(i10);
            for (int i20 = i9; i20 < i8; i20++) {
                byte bN = ((k) list.get(i20)).n(i12);
                if (i20 == i9 || bN != ((k) list.get(i20 - 1)).n(i12)) {
                    c0432h.writeInt(bN & 255);
                }
            }
            C0432h c0432h3 = new C0432h();
            while (i9 < i8) {
                byte bN2 = ((k) list.get(i9)).n(i12);
                int i21 = i9 + 1;
                int i22 = i21;
                while (true) {
                    if (i22 >= i8) {
                        i11 = i8;
                        break;
                    } else {
                        if (bN2 != ((k) list.get(i22)).n(i12)) {
                            i11 = i22;
                            break;
                        }
                        i22++;
                    }
                }
                if (i21 == i11 && i12 + 1 == ((k) list.get(i9)).C()) {
                    c0432h.writeInt(((Number) list2.get(i9)).intValue());
                    j7 = jC2;
                } else {
                    c0432h.writeInt(((int) (c(c0432h3) + jC2)) * (-1));
                    j7 = jC2;
                    a(j7, c0432h3, i12 + 1, list, i9, i11, list2);
                }
                jC2 = j7;
                i9 = i11;
            }
            c0432h.C(c0432h3);
        }

        static /* synthetic */ void b(a aVar, long j6, C0432h c0432h, int i6, List list, int i7, int i8, List list2, int i9, Object obj) {
            if ((i9 & 1) != 0) {
                j6 = 0;
            }
            aVar.a(j6, c0432h, (i9 & 4) != 0 ? 0 : i6, list, (i9 & 16) != 0 ? 0 : i7, (i9 & 32) != 0 ? list.size() : i8, list2);
        }

        private final long c(C0432h c0432h) {
            return c0432h.size() / 4;
        }

        /* JADX WARN: Code restructure failed: missing block: B:44:0x00d6, code lost:
        
            continue;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final W5.v d(W5.k... r17) {
            /*
                Method dump skipped, instructions count: 286
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: W5.v.a.d(W5.k[]):W5.v");
        }

        private a() {
        }
    }

    public /* synthetic */ v(k[] kVarArr, int[] iArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVarArr, iArr);
    }

    @Override // T4.AbstractC0377b, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof k) {
            return f((k) obj);
        }
        return false;
    }

    @Override // T4.AbstractC0377b
    public int d() {
        return this.f5327n.length;
    }

    public /* bridge */ boolean f(k kVar) {
        return super.contains(kVar);
    }

    @Override // T4.AbstractC0378c, java.util.List
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public k get(int i6) {
        return this.f5327n[i6];
    }

    @Override // T4.AbstractC0378c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof k) {
            return n((k) obj);
        }
        return -1;
    }

    public final k[] l() {
        return this.f5327n;
    }

    @Override // T4.AbstractC0378c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof k) {
            return o((k) obj);
        }
        return -1;
    }

    public final int[] m() {
        return this.f5328o;
    }

    public /* bridge */ int n(k kVar) {
        return super.indexOf(kVar);
    }

    public /* bridge */ int o(k kVar) {
        return super.lastIndexOf(kVar);
    }

    private v(k[] kVarArr, int[] iArr) {
        this.f5327n = kVarArr;
        this.f5328o = iArr;
    }
}
