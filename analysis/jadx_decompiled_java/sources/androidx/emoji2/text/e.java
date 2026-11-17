package androidx.emoji2.text;

import android.text.TextPaint;
import androidx.emoji2.text.f;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class e implements f.e {

    /* renamed from: b, reason: collision with root package name */
    private static final ThreadLocal f8652b = new ThreadLocal();

    /* renamed from: a, reason: collision with root package name */
    private final TextPaint f8653a;

    e() {
        TextPaint textPaint = new TextPaint();
        this.f8653a = textPaint;
        textPaint.setTextSize(10.0f);
    }

    private static StringBuilder b() {
        ThreadLocal threadLocal = f8652b;
        if (threadLocal.get() == null) {
            threadLocal.set(new StringBuilder());
        }
        return (StringBuilder) threadLocal.get();
    }

    @Override // androidx.emoji2.text.f.e
    public boolean a(CharSequence charSequence, int i6, int i7, int i8) {
        StringBuilder sbB = b();
        sbB.setLength(0);
        while (i6 < i7) {
            sbB.append(charSequence.charAt(i6));
            i6++;
        }
        return androidx.core.graphics.c.a(this.f8653a, sbB.toString());
    }
}
