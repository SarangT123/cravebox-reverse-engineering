package androidx.emoji2.text;

import android.graphics.Paint;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class j extends ReplacementSpan {

    /* renamed from: n, reason: collision with root package name */
    private final p f8708n;

    /* renamed from: m, reason: collision with root package name */
    private final Paint.FontMetricsInt f8707m = new Paint.FontMetricsInt();

    /* renamed from: o, reason: collision with root package name */
    private short f8709o = -1;

    /* renamed from: p, reason: collision with root package name */
    private short f8710p = -1;

    /* renamed from: q, reason: collision with root package name */
    private float f8711q = 1.0f;

    j(p pVar) {
        r.f.g(pVar, "rasterizer cannot be null");
        this.f8708n = pVar;
    }

    public final p a() {
        return this.f8708n;
    }

    final int b() {
        return this.f8709o;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i6, int i7, Paint.FontMetricsInt fontMetricsInt) {
        paint.getFontMetricsInt(this.f8707m);
        Paint.FontMetricsInt fontMetricsInt2 = this.f8707m;
        this.f8711q = (Math.abs(fontMetricsInt2.descent - fontMetricsInt2.ascent) * 1.0f) / this.f8708n.e();
        this.f8710p = (short) (this.f8708n.e() * this.f8711q);
        short sI = (short) (this.f8708n.i() * this.f8711q);
        this.f8709o = sI;
        if (fontMetricsInt != null) {
            Paint.FontMetricsInt fontMetricsInt3 = this.f8707m;
            fontMetricsInt.ascent = fontMetricsInt3.ascent;
            fontMetricsInt.descent = fontMetricsInt3.descent;
            fontMetricsInt.top = fontMetricsInt3.top;
            fontMetricsInt.bottom = fontMetricsInt3.bottom;
        }
        return sI;
    }
}
