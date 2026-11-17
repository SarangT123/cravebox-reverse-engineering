package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class p {

    /* renamed from: d, reason: collision with root package name */
    private static final ThreadLocal f8737d = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    private final int f8738a;

    /* renamed from: b, reason: collision with root package name */
    private final n f8739b;

    /* renamed from: c, reason: collision with root package name */
    private volatile int f8740c = 0;

    p(n nVar, int i6) {
        this.f8739b = nVar;
        this.f8738a = i6;
    }

    private D.a g() {
        ThreadLocal threadLocal = f8737d;
        D.a aVar = (D.a) threadLocal.get();
        if (aVar == null) {
            aVar = new D.a();
            threadLocal.set(aVar);
        }
        this.f8739b.d().j(aVar, this.f8738a);
        return aVar;
    }

    public void a(Canvas canvas, float f6, float f7, Paint paint) {
        Typeface typefaceG = this.f8739b.g();
        Typeface typeface = paint.getTypeface();
        paint.setTypeface(typefaceG);
        canvas.drawText(this.f8739b.c(), this.f8738a * 2, 2, f6, f7, paint);
        paint.setTypeface(typeface);
    }

    public int b(int i6) {
        return g().h(i6);
    }

    public int c() {
        return g().i();
    }

    public int d() {
        return this.f8740c & 3;
    }

    public int e() {
        return g().k();
    }

    public int f() {
        return g().l();
    }

    public short h() {
        return g().m();
    }

    public int i() {
        return g().n();
    }

    public boolean j() {
        return g().j();
    }

    public boolean k() {
        return (this.f8740c & 4) > 0;
    }

    public void l(boolean z6) {
        int iD = d();
        if (z6) {
            this.f8740c = iD | 4;
        } else {
            this.f8740c = iD;
        }
    }

    public void m(boolean z6) {
        int i6 = this.f8740c & 4;
        this.f8740c = z6 ? i6 | 2 : i6 | 1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sb.append(Integer.toHexString(f()));
        sb.append(", codepoints:");
        int iC = c();
        for (int i6 = 0; i6 < iC; i6++) {
            sb.append(Integer.toHexString(b(i6)));
            sb.append(" ");
        }
        return sb.toString();
    }
}
