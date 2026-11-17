package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class B {

    /* renamed from: a, reason: collision with root package name */
    private TextView f7352a;

    /* renamed from: b, reason: collision with root package name */
    private TextClassifier f7353b;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class a {
        static TextClassifier a(TextView textView) {
            TextClassificationManager textClassificationManager = (TextClassificationManager) textView.getContext().getSystemService(TextClassificationManager.class);
            return textClassificationManager != null ? textClassificationManager.getTextClassifier() : TextClassifier.NO_OP;
        }
    }

    B(TextView textView) {
        this.f7352a = (TextView) r.f.f(textView);
    }

    public TextClassifier a() {
        TextClassifier textClassifier = this.f7353b;
        return textClassifier == null ? a.a(this.f7352a) : textClassifier;
    }

    public void b(TextClassifier textClassifier) {
        this.f7353b = textClassifier;
    }
}
