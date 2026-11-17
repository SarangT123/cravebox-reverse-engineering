package okhttp3.internal.publicsuffix;

import I5.c;
import S4.v;
import T4.AbstractC0390o;
import W5.j;
import W5.p;
import W5.s;
import com.facebook.react.uimanager.events.PointerEventHelper;
import d5.AbstractC1418b;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import l5.AbstractC1678e;
import m5.AbstractC1715h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class PublicSuffixDatabase {

    /* renamed from: a, reason: collision with root package name */
    private final AtomicBoolean f16854a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    private final CountDownLatch f16855b = new CountDownLatch(1);

    /* renamed from: c, reason: collision with root package name */
    private byte[] f16856c;

    /* renamed from: d, reason: collision with root package name */
    private byte[] f16857d;

    /* renamed from: h, reason: collision with root package name */
    public static final a f16853h = new a(null);

    /* renamed from: e, reason: collision with root package name */
    private static final byte[] f16850e = {(byte) 42};

    /* renamed from: f, reason: collision with root package name */
    private static final List f16851f = AbstractC0390o.d("*");

    /* renamed from: g, reason: collision with root package name */
    private static final PublicSuffixDatabase f16852g = new PublicSuffixDatabase();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b(byte[] bArr, byte[][] bArr2, int i6) {
            int i7;
            int iB;
            boolean z6;
            int iB2;
            int length = bArr.length;
            int i8 = 0;
            while (i8 < length) {
                int i9 = (i8 + length) / 2;
                while (i9 > -1 && bArr[i9] != ((byte) 10)) {
                    i9--;
                }
                int i10 = i9 + 1;
                int i11 = 1;
                while (true) {
                    i7 = i10 + i11;
                    if (bArr[i7] == ((byte) 10)) {
                        break;
                    }
                    i11++;
                }
                int i12 = i7 - i10;
                int i13 = i6;
                boolean z7 = false;
                int i14 = 0;
                int i15 = 0;
                while (true) {
                    if (z7) {
                        iB = 46;
                        z6 = false;
                    } else {
                        boolean z8 = z7;
                        iB = c.b(bArr2[i13][i14], 255);
                        z6 = z8;
                    }
                    iB2 = iB - c.b(bArr[i10 + i15], 255);
                    if (iB2 != 0) {
                        break;
                    }
                    i15++;
                    i14++;
                    if (i15 == i12) {
                        break;
                    }
                    if (bArr2[i13].length != i14) {
                        z7 = z6;
                    } else {
                        if (i13 == bArr2.length - 1) {
                            break;
                        }
                        i13++;
                        z7 = true;
                        i14 = -1;
                    }
                }
                if (iB2 >= 0) {
                    if (iB2 <= 0) {
                        int i16 = i12 - i15;
                        int length2 = bArr2[i13].length - i14;
                        int length3 = bArr2.length;
                        for (int i17 = i13 + 1; i17 < length3; i17++) {
                            length2 += bArr2[i17].length;
                        }
                        if (length2 >= i16) {
                            if (length2 <= i16) {
                                Charset UTF_8 = StandardCharsets.UTF_8;
                                m.e(UTF_8, "UTF_8");
                                return new String(bArr, i10, i12, UTF_8);
                            }
                        }
                    }
                    i8 = i7 + 1;
                }
                length = i9;
            }
            return null;
        }

        public final PublicSuffixDatabase c() {
            return PublicSuffixDatabase.f16852g;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final List b(List list) throws InterruptedException {
        String str;
        String strB;
        String str2;
        List listI;
        List listI2;
        if (this.f16854a.get() || !this.f16854a.compareAndSet(false, true)) {
            try {
                this.f16855b.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        } else {
            e();
        }
        if (!(this.f16856c != null)) {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
        }
        int size = list.size();
        byte[][] bArr = new byte[size][];
        for (int i6 = 0; i6 < size; i6++) {
            String str3 = (String) list.get(i6);
            Charset UTF_8 = StandardCharsets.UTF_8;
            m.e(UTF_8, "UTF_8");
            if (str3 == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes = str3.getBytes(UTF_8);
            m.e(bytes, "(this as java.lang.String).getBytes(charset)");
            bArr[i6] = bytes;
        }
        int i7 = 0;
        while (true) {
            str = null;
            if (i7 >= size) {
                strB = null;
                break;
            }
            a aVar = f16853h;
            byte[] bArr2 = this.f16856c;
            if (bArr2 == null) {
                m.t("publicSuffixListBytes");
            }
            strB = aVar.b(bArr2, bArr, i7);
            if (strB != null) {
                break;
            }
            i7++;
        }
        if (size > 1) {
            byte[][] bArr3 = (byte[][]) bArr.clone();
            int length = bArr3.length - 1;
            for (int i8 = 0; i8 < length; i8++) {
                bArr3[i8] = f16850e;
                a aVar2 = f16853h;
                byte[] bArr4 = this.f16856c;
                if (bArr4 == null) {
                    m.t("publicSuffixListBytes");
                }
                String strB2 = aVar2.b(bArr4, bArr3, i8);
                if (strB2 != null) {
                    str2 = strB2;
                    break;
                }
            }
            str2 = null;
        } else {
            str2 = null;
        }
        if (str2 != null) {
            int i9 = size - 1;
            int i10 = 0;
            while (true) {
                if (i10 >= i9) {
                    break;
                }
                a aVar3 = f16853h;
                byte[] bArr5 = this.f16857d;
                if (bArr5 == null) {
                    m.t("publicSuffixExceptionListBytes");
                }
                String strB3 = aVar3.b(bArr5, bArr, i10);
                if (strB3 != null) {
                    str = strB3;
                    break;
                }
                i10++;
            }
        }
        if (str != null) {
            return AbstractC1715h.y0('!' + str, new char[]{'.'}, false, 0, 6, null);
        }
        if (strB == null && str2 == null) {
            return f16851f;
        }
        if (strB == null || (listI = AbstractC1715h.y0(strB, new char[]{'.'}, false, 0, 6, null)) == null) {
            listI = AbstractC0390o.i();
        }
        if (str2 == null || (listI2 = AbstractC1715h.y0(str2, new char[]{'.'}, false, 0, 6, null)) == null) {
            listI2 = AbstractC0390o.i();
        }
        return listI.size() > listI2.size() ? listI : listI2;
    }

    private final void d() throws IOException {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        j jVarD = s.d(new p(s.k(resourceAsStream)));
        try {
            byte[] bArrA0 = jVarD.a0(jVarD.readInt());
            byte[] bArrA02 = jVarD.a0(jVarD.readInt());
            v vVar = v.f4429a;
            AbstractC1418b.a(jVarD, null);
            synchronized (this) {
                m.c(bArrA0);
                this.f16856c = bArrA0;
                m.c(bArrA02);
                this.f16857d = bArrA02;
            }
            this.f16855b.countDown();
        } finally {
        }
    }

    private final void e() {
        boolean z6 = false;
        while (true) {
            try {
                try {
                    d();
                    break;
                } catch (InterruptedIOException unused) {
                    Thread.interrupted();
                    z6 = true;
                } catch (IOException e6) {
                    R5.j.f4344c.g().k("Failed to read public suffix list", 5, e6);
                    if (!z6) {
                        return;
                    }
                }
            } finally {
                if (z6) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    private final List f(String str) {
        List listY0 = AbstractC1715h.y0(str, new char[]{'.'}, false, 0, 6, null);
        return m.b((String) AbstractC0390o.U(listY0), PointerEventHelper.POINTER_TYPE_UNKNOWN) ? AbstractC0390o.I(listY0, 1) : listY0;
    }

    public final String c(String domain) throws InterruptedException {
        int size;
        int size2;
        m.f(domain, "domain");
        String unicodeDomain = IDN.toUnicode(domain);
        m.e(unicodeDomain, "unicodeDomain");
        List listF = f(unicodeDomain);
        List listB = b(listF);
        if (listF.size() == listB.size() && ((String) listB.get(0)).charAt(0) != '!') {
            return null;
        }
        if (((String) listB.get(0)).charAt(0) == '!') {
            size = listF.size();
            size2 = listB.size();
        } else {
            size = listF.size();
            size2 = listB.size() + 1;
        }
        return AbstractC1678e.g(AbstractC1678e.d(AbstractC0390o.G(f(domain)), size - size2), ".", null, null, 0, null, null, 62, null);
    }
}
