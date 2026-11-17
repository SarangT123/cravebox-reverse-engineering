package P5;

import T4.AbstractC0384i;
import T4.AbstractC0390o;
import W5.C0432h;
import W5.E;
import W5.s;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private static final P5.b[] f3668a;

    /* renamed from: b, reason: collision with root package name */
    private static final Map f3669b;

    /* renamed from: c, reason: collision with root package name */
    public static final c f3670c;

    static {
        c cVar = new c();
        f3670c = cVar;
        P5.b bVar = new P5.b(P5.b.f3663i, PointerEventHelper.POINTER_TYPE_UNKNOWN);
        W5.k kVar = P5.b.f3660f;
        P5.b bVar2 = new P5.b(kVar, "GET");
        P5.b bVar3 = new P5.b(kVar, "POST");
        W5.k kVar2 = P5.b.f3661g;
        P5.b bVar4 = new P5.b(kVar2, "/");
        P5.b bVar5 = new P5.b(kVar2, "/index.html");
        W5.k kVar3 = P5.b.f3662h;
        P5.b bVar6 = new P5.b(kVar3, "http");
        P5.b bVar7 = new P5.b(kVar3, "https");
        W5.k kVar4 = P5.b.f3659e;
        f3668a = new P5.b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, new P5.b(kVar4, "200"), new P5.b(kVar4, "204"), new P5.b(kVar4, "206"), new P5.b(kVar4, "304"), new P5.b(kVar4, "400"), new P5.b(kVar4, "404"), new P5.b(kVar4, "500"), new P5.b("accept-charset", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("accept-encoding", "gzip, deflate"), new P5.b("accept-language", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("accept-ranges", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("accept", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("access-control-allow-origin", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("age", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("allow", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("authorization", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("cache-control", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("content-disposition", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("content-encoding", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("content-language", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("content-length", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("content-location", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("content-range", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("content-type", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("cookie", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("date", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("etag", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("expect", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("expires", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("from", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("host", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("if-match", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("if-modified-since", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("if-none-match", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("if-range", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("if-unmodified-since", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("last-modified", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("link", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("location", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("max-forwards", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("proxy-authenticate", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("proxy-authorization", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("range", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("referer", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("refresh", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("retry-after", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("server", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("set-cookie", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("strict-transport-security", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("transfer-encoding", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("user-agent", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("vary", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("via", PointerEventHelper.POINTER_TYPE_UNKNOWN), new P5.b("www-authenticate", PointerEventHelper.POINTER_TYPE_UNKNOWN)};
        f3669b = cVar.d();
    }

    private c() {
    }

    private final Map d() {
        P5.b[] bVarArr = f3668a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(bVarArr.length);
        int length = bVarArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            P5.b[] bVarArr2 = f3668a;
            if (!linkedHashMap.containsKey(bVarArr2[i6].f3666b)) {
                linkedHashMap.put(bVarArr2[i6].f3666b, Integer.valueOf(i6));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        m.e(mapUnmodifiableMap, "Collections.unmodifiableMap(result)");
        return mapUnmodifiableMap;
    }

    public final W5.k a(W5.k name) throws IOException {
        m.f(name, "name");
        int iC = name.C();
        for (int i6 = 0; i6 < iC; i6++) {
            byte b6 = (byte) 65;
            byte b7 = (byte) 90;
            byte bN = name.n(i6);
            if (b6 <= bN && b7 >= bN) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: " + name.G());
            }
        }
        return name;
    }

    public final Map b() {
        return f3669b;
    }

    public final P5.b[] c() {
        return f3668a;
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final List f3671a;

        /* renamed from: b, reason: collision with root package name */
        private final W5.j f3672b;

        /* renamed from: c, reason: collision with root package name */
        public P5.b[] f3673c;

        /* renamed from: d, reason: collision with root package name */
        private int f3674d;

        /* renamed from: e, reason: collision with root package name */
        public int f3675e;

        /* renamed from: f, reason: collision with root package name */
        public int f3676f;

        /* renamed from: g, reason: collision with root package name */
        private final int f3677g;

        /* renamed from: h, reason: collision with root package name */
        private int f3678h;

        public a(E source, int i6, int i7) {
            m.f(source, "source");
            this.f3677g = i6;
            this.f3678h = i7;
            this.f3671a = new ArrayList();
            this.f3672b = s.d(source);
            this.f3673c = new P5.b[8];
            this.f3674d = r2.length - 1;
        }

        private final void a() {
            int i6 = this.f3678h;
            int i7 = this.f3676f;
            if (i6 < i7) {
                if (i6 == 0) {
                    b();
                } else {
                    d(i7 - i6);
                }
            }
        }

        private final void b() {
            AbstractC0384i.n(this.f3673c, null, 0, 0, 6, null);
            this.f3674d = this.f3673c.length - 1;
            this.f3675e = 0;
            this.f3676f = 0;
        }

        private final int c(int i6) {
            return this.f3674d + 1 + i6;
        }

        private final int d(int i6) {
            int i7;
            int i8 = 0;
            if (i6 > 0) {
                int length = this.f3673c.length;
                while (true) {
                    length--;
                    i7 = this.f3674d;
                    if (length < i7 || i6 <= 0) {
                        break;
                    }
                    P5.b bVar = this.f3673c[length];
                    m.c(bVar);
                    int i9 = bVar.f3665a;
                    i6 -= i9;
                    this.f3676f -= i9;
                    this.f3675e--;
                    i8++;
                }
                P5.b[] bVarArr = this.f3673c;
                System.arraycopy(bVarArr, i7 + 1, bVarArr, i7 + 1 + i8, this.f3675e);
                this.f3674d += i8;
            }
            return i8;
        }

        private final W5.k f(int i6) throws IOException {
            if (h(i6)) {
                return c.f3670c.c()[i6].f3666b;
            }
            int iC = c(i6 - c.f3670c.c().length);
            if (iC >= 0) {
                P5.b[] bVarArr = this.f3673c;
                if (iC < bVarArr.length) {
                    P5.b bVar = bVarArr[iC];
                    m.c(bVar);
                    return bVar.f3666b;
                }
            }
            throw new IOException("Header index too large " + (i6 + 1));
        }

        private final void g(int i6, P5.b bVar) {
            this.f3671a.add(bVar);
            int i7 = bVar.f3665a;
            if (i6 != -1) {
                P5.b bVar2 = this.f3673c[c(i6)];
                m.c(bVar2);
                i7 -= bVar2.f3665a;
            }
            int i8 = this.f3678h;
            if (i7 > i8) {
                b();
                return;
            }
            int iD = d((this.f3676f + i7) - i8);
            if (i6 == -1) {
                int i9 = this.f3675e + 1;
                P5.b[] bVarArr = this.f3673c;
                if (i9 > bVarArr.length) {
                    P5.b[] bVarArr2 = new P5.b[bVarArr.length * 2];
                    System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                    this.f3674d = this.f3673c.length - 1;
                    this.f3673c = bVarArr2;
                }
                int i10 = this.f3674d;
                this.f3674d = i10 - 1;
                this.f3673c[i10] = bVar;
                this.f3675e++;
            } else {
                this.f3673c[i6 + c(i6) + iD] = bVar;
            }
            this.f3676f += i7;
        }

        private final boolean h(int i6) {
            return i6 >= 0 && i6 <= c.f3670c.c().length - 1;
        }

        private final int i() {
            return I5.c.b(this.f3672b.readByte(), 255);
        }

        private final void l(int i6) throws IOException {
            if (h(i6)) {
                this.f3671a.add(c.f3670c.c()[i6]);
                return;
            }
            int iC = c(i6 - c.f3670c.c().length);
            if (iC >= 0) {
                P5.b[] bVarArr = this.f3673c;
                if (iC < bVarArr.length) {
                    List list = this.f3671a;
                    P5.b bVar = bVarArr[iC];
                    m.c(bVar);
                    list.add(bVar);
                    return;
                }
            }
            throw new IOException("Header index too large " + (i6 + 1));
        }

        private final void n(int i6) {
            g(-1, new P5.b(f(i6), j()));
        }

        private final void o() {
            g(-1, new P5.b(c.f3670c.a(j()), j()));
        }

        private final void p(int i6) throws IOException {
            this.f3671a.add(new P5.b(f(i6), j()));
        }

        private final void q() throws IOException {
            this.f3671a.add(new P5.b(c.f3670c.a(j()), j()));
        }

        public final List e() {
            List listF0 = AbstractC0390o.f0(this.f3671a);
            this.f3671a.clear();
            return listF0;
        }

        public final W5.k j() {
            int i6 = i();
            boolean z6 = (i6 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128;
            long jM = m(i6, 127);
            if (!z6) {
                return this.f3672b.m(jM);
            }
            C0432h c0432h = new C0432h();
            j.f3862d.b(this.f3672b, jM, c0432h);
            return c0432h.P();
        }

        public final void k() throws IOException {
            while (!this.f3672b.p()) {
                int iB = I5.c.b(this.f3672b.readByte(), 255);
                if (iB == 128) {
                    throw new IOException("index == 0");
                }
                if ((iB & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 128) {
                    l(m(iB, 127) - 1);
                } else if (iB == 64) {
                    o();
                } else if ((iB & 64) == 64) {
                    n(m(iB, 63) - 1);
                } else if ((iB & 32) == 32) {
                    int iM = m(iB, 31);
                    this.f3678h = iM;
                    if (iM < 0 || iM > this.f3677g) {
                        throw new IOException("Invalid dynamic table size update " + this.f3678h);
                    }
                    a();
                } else if (iB == 16 || iB == 0) {
                    q();
                } else {
                    p(m(iB, 15) - 1);
                }
            }
        }

        public final int m(int i6, int i7) {
            int i8 = i6 & i7;
            if (i8 < i7) {
                return i8;
            }
            int i9 = 0;
            while (true) {
                int i10 = i();
                if ((i10 & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                    return i7 + (i10 << i9);
                }
                i7 += (i10 & 127) << i9;
                i9 += 7;
            }
        }

        public /* synthetic */ a(E e6, int i6, int i7, int i8, DefaultConstructorMarker defaultConstructorMarker) {
            this(e6, i6, (i8 & 4) != 0 ? i6 : i7);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private int f3679a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f3680b;

        /* renamed from: c, reason: collision with root package name */
        public int f3681c;

        /* renamed from: d, reason: collision with root package name */
        public P5.b[] f3682d;

        /* renamed from: e, reason: collision with root package name */
        private int f3683e;

        /* renamed from: f, reason: collision with root package name */
        public int f3684f;

        /* renamed from: g, reason: collision with root package name */
        public int f3685g;

        /* renamed from: h, reason: collision with root package name */
        public int f3686h;

        /* renamed from: i, reason: collision with root package name */
        private final boolean f3687i;

        /* renamed from: j, reason: collision with root package name */
        private final C0432h f3688j;

        public b(int i6, boolean z6, C0432h out) {
            m.f(out, "out");
            this.f3686h = i6;
            this.f3687i = z6;
            this.f3688j = out;
            this.f3679a = ViewDefaults.NUMBER_OF_LINES;
            this.f3681c = i6;
            this.f3682d = new P5.b[8];
            this.f3683e = r2.length - 1;
        }

        private final void a() {
            int i6 = this.f3681c;
            int i7 = this.f3685g;
            if (i6 < i7) {
                if (i6 == 0) {
                    b();
                } else {
                    c(i7 - i6);
                }
            }
        }

        private final void b() {
            AbstractC0384i.n(this.f3682d, null, 0, 0, 6, null);
            this.f3683e = this.f3682d.length - 1;
            this.f3684f = 0;
            this.f3685g = 0;
        }

        private final int c(int i6) {
            int i7;
            int i8 = 0;
            if (i6 > 0) {
                int length = this.f3682d.length;
                while (true) {
                    length--;
                    i7 = this.f3683e;
                    if (length < i7 || i6 <= 0) {
                        break;
                    }
                    P5.b bVar = this.f3682d[length];
                    m.c(bVar);
                    i6 -= bVar.f3665a;
                    int i9 = this.f3685g;
                    P5.b bVar2 = this.f3682d[length];
                    m.c(bVar2);
                    this.f3685g = i9 - bVar2.f3665a;
                    this.f3684f--;
                    i8++;
                }
                P5.b[] bVarArr = this.f3682d;
                System.arraycopy(bVarArr, i7 + 1, bVarArr, i7 + 1 + i8, this.f3684f);
                P5.b[] bVarArr2 = this.f3682d;
                int i10 = this.f3683e;
                Arrays.fill(bVarArr2, i10 + 1, i10 + 1 + i8, (Object) null);
                this.f3683e += i8;
            }
            return i8;
        }

        private final void d(P5.b bVar) {
            int i6 = bVar.f3665a;
            int i7 = this.f3681c;
            if (i6 > i7) {
                b();
                return;
            }
            c((this.f3685g + i6) - i7);
            int i8 = this.f3684f + 1;
            P5.b[] bVarArr = this.f3682d;
            if (i8 > bVarArr.length) {
                P5.b[] bVarArr2 = new P5.b[bVarArr.length * 2];
                System.arraycopy(bVarArr, 0, bVarArr2, bVarArr.length, bVarArr.length);
                this.f3683e = this.f3682d.length - 1;
                this.f3682d = bVarArr2;
            }
            int i9 = this.f3683e;
            this.f3683e = i9 - 1;
            this.f3682d[i9] = bVar;
            this.f3684f++;
            this.f3685g += i6;
        }

        public final void e(int i6) {
            this.f3686h = i6;
            int iMin = Math.min(i6, 16384);
            int i7 = this.f3681c;
            if (i7 == iMin) {
                return;
            }
            if (iMin < i7) {
                this.f3679a = Math.min(this.f3679a, iMin);
            }
            this.f3680b = true;
            this.f3681c = iMin;
            a();
        }

        public final void f(W5.k data) {
            m.f(data, "data");
            if (this.f3687i) {
                j jVar = j.f3862d;
                if (jVar.d(data) < data.C()) {
                    C0432h c0432h = new C0432h();
                    jVar.c(data, c0432h);
                    W5.k kVarP = c0432h.P();
                    h(kVarP.C(), 127, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT);
                    this.f3688j.E(kVarP);
                    return;
                }
            }
            h(data.C(), 127, 0);
            this.f3688j.E(data);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void g(java.util.List r13) {
            /*
                Method dump skipped, instructions count: 264
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: P5.c.b.g(java.util.List):void");
        }

        public final void h(int i6, int i7, int i8) {
            if (i6 < i7) {
                this.f3688j.writeByte(i6 | i8);
                return;
            }
            this.f3688j.writeByte(i8 | i7);
            int i9 = i6 - i7;
            while (i9 >= 128) {
                this.f3688j.writeByte(128 | (i9 & 127));
                i9 >>>= 7;
            }
            this.f3688j.writeByte(i9);
        }

        public /* synthetic */ b(int i6, boolean z6, C0432h c0432h, int i7, DefaultConstructorMarker defaultConstructorMarker) {
            this((i7 & 1) != 0 ? 4096 : i6, (i7 & 2) != 0 ? true : z6, c0432h);
        }
    }
}
