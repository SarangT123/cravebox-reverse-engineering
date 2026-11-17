package U0;

import S4.i;
import U0.c;
import g5.InterfaceC1490a;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import q0.AbstractC1815a;
import q0.p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final a f4642e = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private static final Lazy f4643f = S4.f.a(i.f4410m, new InterfaceC1490a() { // from class: U0.d
        @Override // g5.InterfaceC1490a
        public final Object invoke() {
            return e.f();
        }
    });

    /* renamed from: a, reason: collision with root package name */
    private int f4644a;

    /* renamed from: b, reason: collision with root package name */
    private List f4645b;

    /* renamed from: c, reason: collision with root package name */
    private final U0.a f4646c = new U0.a();

    /* renamed from: d, reason: collision with root package name */
    private boolean f4647d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int e(int i6, InputStream inputStream, byte[] bArr) throws IOException {
            if (bArr.length < i6) {
                throw new IllegalStateException("Check failed.");
            }
            if (!inputStream.markSupported()) {
                return AbstractC1815a.b(inputStream, bArr, 0, i6);
            }
            try {
                inputStream.mark(i6);
                return AbstractC1815a.b(inputStream, bArr, 0, i6);
            } finally {
                inputStream.reset();
            }
        }

        public final c b(InputStream is) {
            m.f(is, "is");
            return d().c(is);
        }

        public final c c(InputStream is) {
            m.f(is, "is");
            try {
                return b(is);
            } catch (IOException e6) {
                throw p.a(e6);
            }
        }

        public final e d() {
            return (e) e.f4643f.getValue();
        }

        private a() {
        }
    }

    private e() {
        h();
    }

    public static final c d(InputStream inputStream) {
        return f4642e.c(inputStream);
    }

    public static final e e() {
        return f4642e.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e f() {
        return new e();
    }

    private final void h() {
        this.f4644a = this.f4646c.a();
        List list = this.f4645b;
        if (list != null) {
            m.c(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                this.f4644a = Math.max(this.f4644a, ((c.b) it.next()).a());
            }
        }
    }

    public final c c(InputStream is) throws IOException {
        m.f(is, "is");
        int i6 = this.f4644a;
        byte[] bArr = new byte[i6];
        int iE = f4642e.e(i6, is, bArr);
        c cVarB = this.f4646c.b(bArr, iE);
        if (m.b(cVarB, b.f4635n) && !this.f4647d) {
            cVarB = c.f4639d;
        }
        if (cVarB != c.f4639d) {
            return cVarB;
        }
        List list = this.f4645b;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c cVarB2 = ((c.b) it.next()).b(bArr, iE);
                if (cVarB2 != c.f4639d) {
                    return cVarB2;
                }
            }
        }
        return c.f4639d;
    }

    public final e g(boolean z6) {
        this.f4647d = z6;
        return this;
    }
}
