package androidx.core.text;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class l implements Spannable {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final TextPaint f8057a;

        /* renamed from: b, reason: collision with root package name */
        private final TextDirectionHeuristic f8058b;

        /* renamed from: c, reason: collision with root package name */
        private final int f8059c;

        /* renamed from: d, reason: collision with root package name */
        private final int f8060d;

        /* renamed from: e, reason: collision with root package name */
        final PrecomputedText.Params f8061e;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: androidx.core.text.l$a$a, reason: collision with other inner class name */
        public static class C0159a {

            /* renamed from: a, reason: collision with root package name */
            private final TextPaint f8062a;

            /* renamed from: c, reason: collision with root package name */
            private int f8064c = 1;

            /* renamed from: d, reason: collision with root package name */
            private int f8065d = 1;

            /* renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f8063b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public C0159a(TextPaint textPaint) {
                this.f8062a = textPaint;
            }

            public a a() {
                return new a(this.f8062a, this.f8063b, this.f8064c, this.f8065d);
            }

            public C0159a b(int i6) {
                this.f8064c = i6;
                return this;
            }

            public C0159a c(int i6) {
                this.f8065d = i6;
                return this;
            }

            public C0159a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f8063b = textDirectionHeuristic;
                return this;
            }
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i6, int i7) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f8061e = k.a(textPaint).setBreakStrategy(i6).setHyphenationFrequency(i7).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f8061e = null;
            }
            this.f8057a = textPaint;
            this.f8058b = textDirectionHeuristic;
            this.f8059c = i6;
            this.f8060d = i7;
        }

        public boolean a(a aVar) {
            if (this.f8059c == aVar.b() && this.f8060d == aVar.c() && this.f8057a.getTextSize() == aVar.e().getTextSize() && this.f8057a.getTextScaleX() == aVar.e().getTextScaleX() && this.f8057a.getTextSkewX() == aVar.e().getTextSkewX() && this.f8057a.getLetterSpacing() == aVar.e().getLetterSpacing() && TextUtils.equals(this.f8057a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) && this.f8057a.getFlags() == aVar.e().getFlags() && this.f8057a.getTextLocales().equals(aVar.e().getTextLocales())) {
                return this.f8057a.getTypeface() == null ? aVar.e().getTypeface() == null : this.f8057a.getTypeface().equals(aVar.e().getTypeface());
            }
            return false;
        }

        public int b() {
            return this.f8059c;
        }

        public int c() {
            return this.f8060d;
        }

        public TextDirectionHeuristic d() {
            return this.f8058b;
        }

        public TextPaint e() {
            return this.f8057a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return a(aVar) && this.f8058b == aVar.d();
        }

        public int hashCode() {
            return r.b.b(Float.valueOf(this.f8057a.getTextSize()), Float.valueOf(this.f8057a.getTextScaleX()), Float.valueOf(this.f8057a.getTextSkewX()), Float.valueOf(this.f8057a.getLetterSpacing()), Integer.valueOf(this.f8057a.getFlags()), this.f8057a.getTextLocales(), this.f8057a.getTypeface(), Boolean.valueOf(this.f8057a.isElegantTextHeight()), this.f8058b, Integer.valueOf(this.f8059c), Integer.valueOf(this.f8060d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f8057a.getTextSize());
            sb.append(", textScaleX=" + this.f8057a.getTextScaleX());
            sb.append(", textSkewX=" + this.f8057a.getTextSkewX());
            int i6 = Build.VERSION.SDK_INT;
            sb.append(", letterSpacing=" + this.f8057a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.f8057a.isElegantTextHeight());
            sb.append(", textLocale=" + this.f8057a.getTextLocales());
            sb.append(", typeface=" + this.f8057a.getTypeface());
            if (i6 >= 26) {
                sb.append(", variationSettings=" + this.f8057a.getFontVariationSettings());
            }
            sb.append(", textDir=" + this.f8058b);
            sb.append(", breakStrategy=" + this.f8059c);
            sb.append(", hyphenationFrequency=" + this.f8060d);
            sb.append("}");
            return sb.toString();
        }

        public a(PrecomputedText.Params params) {
            this.f8057a = params.getTextPaint();
            this.f8058b = params.getTextDirection();
            this.f8059c = params.getBreakStrategy();
            this.f8060d = params.getHyphenationFrequency();
            this.f8061e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
