package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: m, reason: collision with root package name */
    private TypedValue f7378m;

    /* renamed from: n, reason: collision with root package name */
    private TypedValue f7379n;

    /* renamed from: o, reason: collision with root package name */
    private TypedValue f7380o;

    /* renamed from: p, reason: collision with root package name */
    private TypedValue f7381p;

    /* renamed from: q, reason: collision with root package name */
    private TypedValue f7382q;

    /* renamed from: r, reason: collision with root package name */
    private TypedValue f7383r;

    /* renamed from: s, reason: collision with root package name */
    private final Rect f7384s;

    /* renamed from: t, reason: collision with root package name */
    private a f7385t;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface a {
        void a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public void a(int i6, int i7, int i8, int i9) {
        this.f7384s.set(i6, i7, i8, i9);
        if (isLaidOut()) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f7382q == null) {
            this.f7382q = new TypedValue();
        }
        return this.f7382q;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f7383r == null) {
            this.f7383r = new TypedValue();
        }
        return this.f7383r;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f7380o == null) {
            this.f7380o = new TypedValue();
        }
        return this.f7380o;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f7381p == null) {
            this.f7381p = new TypedValue();
        }
        return this.f7381p;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f7378m == null) {
            this.f7378m = new TypedValue();
        }
        return this.f7378m;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f7379n == null) {
            this.f7379n = new TypedValue();
        }
        return this.f7379n;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f7385t;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f7385t;
        if (aVar != null) {
            aVar.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(a aVar) {
        this.f7385t = aVar;
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f7384s = new Rect();
    }
}
