package androidx.emoji2.text;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class q extends j {

    /* renamed from: s, reason: collision with root package name */
    private static Paint f8741s;

    /* renamed from: r, reason: collision with root package name */
    private TextPaint f8742r;

    public q(p pVar) {
        super(pVar);
    }

    private TextPaint c(CharSequence charSequence, int i6, int i7, Paint paint) {
        if (!(charSequence instanceof Spanned)) {
            if (paint instanceof TextPaint) {
                return (TextPaint) paint;
            }
            return null;
        }
        CharacterStyle[] characterStyleArr = (CharacterStyle[]) ((Spanned) charSequence).getSpans(i6, i7, CharacterStyle.class);
        if (characterStyleArr.length != 0) {
            if (characterStyleArr.length != 1 || characterStyleArr[0] != this) {
                TextPaint textPaint = this.f8742r;
                if (textPaint == null) {
                    textPaint = new TextPaint();
                    this.f8742r = textPaint;
                }
                textPaint.set(paint);
                for (CharacterStyle characterStyle : characterStyleArr) {
                    characterStyle.updateDrawState(textPaint);
                }
                return textPaint;
            }
        }
        if (paint instanceof TextPaint) {
            return (TextPaint) paint;
        }
        return null;
    }

    private static Paint e() {
        if (f8741s == null) {
            TextPaint textPaint = new TextPaint();
            f8741s = textPaint;
            textPaint.setColor(f.c().d());
            f8741s.setStyle(Paint.Style.FILL);
        }
        return f8741s;
    }

    void d(Canvas canvas, TextPaint textPaint, float f6, float f7, float f8, float f9) {
        int color = textPaint.getColor();
        Paint.Style style = textPaint.getStyle();
        textPaint.setColor(textPaint.bgColor);
        textPaint.setStyle(Paint.Style.FILL);
        canvas.drawRect(f6, f8, f7, f9, textPaint);
        textPaint.setStyle(style);
        textPaint.setColor(color);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i6, int i7, float f6, int i8, int i9, int i10, Paint paint) {
        TextPaint textPaintC = c(charSequence, i6, i7, paint);
        if (textPaintC != null && textPaintC.bgColor != 0) {
            d(canvas, textPaintC, f6, f6 + b(), i8, i10);
        }
        Paint paint2 = textPaintC;
        if (f.c().j()) {
            canvas.drawRect(f6, i8, f6 + b(), i10, e());
        }
        p pVarA = a();
        float f7 = i9;
        if (paint2 == null) {
            paint2 = paint;
        }
        pVarA.a(canvas, f6, f7, paint2);
    }
}
