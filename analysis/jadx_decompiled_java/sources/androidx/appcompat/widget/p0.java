package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import d.AbstractC1346d;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class p0 {

    /* renamed from: a, reason: collision with root package name */
    private final Context f7745a;

    /* renamed from: b, reason: collision with root package name */
    private final View f7746b;

    /* renamed from: c, reason: collision with root package name */
    private final TextView f7747c;

    /* renamed from: d, reason: collision with root package name */
    private final WindowManager.LayoutParams f7748d;

    /* renamed from: e, reason: collision with root package name */
    private final Rect f7749e;

    /* renamed from: f, reason: collision with root package name */
    private final int[] f7750f;

    /* renamed from: g, reason: collision with root package name */
    private final int[] f7751g;

    p0(Context context) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.f7748d = layoutParams;
        this.f7749e = new Rect();
        this.f7750f = new int[2];
        this.f7751g = new int[2];
        this.f7745a = context;
        View viewInflate = LayoutInflater.from(context).inflate(d.g.f14521q, (ViewGroup) null);
        this.f7746b = viewInflate;
        this.f7747c = (TextView) viewInflate.findViewById(d.f.f14496r);
        layoutParams.setTitle(getClass().getSimpleName());
        layoutParams.packageName = context.getPackageName();
        layoutParams.type = 1002;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.format = -3;
        layoutParams.windowAnimations = d.i.f14536a;
        layoutParams.flags = 24;
    }

    private void a(View view, int i6, int i7, boolean z6, WindowManager.LayoutParams layoutParams) throws Resources.NotFoundException {
        int height;
        int i8;
        layoutParams.token = view.getApplicationWindowToken();
        int dimensionPixelOffset = this.f7745a.getResources().getDimensionPixelOffset(AbstractC1346d.f14425g);
        if (view.getWidth() < dimensionPixelOffset) {
            i6 = view.getWidth() / 2;
        }
        if (view.getHeight() >= dimensionPixelOffset) {
            int dimensionPixelOffset2 = this.f7745a.getResources().getDimensionPixelOffset(AbstractC1346d.f14424f);
            height = i7 + dimensionPixelOffset2;
            i8 = i7 - dimensionPixelOffset2;
        } else {
            height = view.getHeight();
            i8 = 0;
        }
        layoutParams.gravity = 49;
        int dimensionPixelOffset3 = this.f7745a.getResources().getDimensionPixelOffset(z6 ? AbstractC1346d.f14427i : AbstractC1346d.f14426h);
        View viewB = b(view);
        if (viewB == null) {
            Log.e("TooltipPopup", "Cannot find app view");
            return;
        }
        viewB.getWindowVisibleDisplayFrame(this.f7749e);
        Rect rect = this.f7749e;
        if (rect.left < 0 && rect.top < 0) {
            Resources resources = this.f7745a.getResources();
            int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
            int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            this.f7749e.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        viewB.getLocationOnScreen(this.f7751g);
        view.getLocationOnScreen(this.f7750f);
        int[] iArr = this.f7750f;
        int i9 = iArr[0];
        int[] iArr2 = this.f7751g;
        int i10 = i9 - iArr2[0];
        iArr[0] = i10;
        iArr[1] = iArr[1] - iArr2[1];
        layoutParams.x = (i10 + i6) - (viewB.getWidth() / 2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f7746b.measure(iMakeMeasureSpec, iMakeMeasureSpec);
        int measuredHeight = this.f7746b.getMeasuredHeight();
        int i11 = this.f7750f[1];
        int i12 = ((i8 + i11) - dimensionPixelOffset3) - measuredHeight;
        int i13 = i11 + height + dimensionPixelOffset3;
        if (z6) {
            if (i12 >= 0) {
                layoutParams.y = i12;
                return;
            } else {
                layoutParams.y = i13;
                return;
            }
        }
        if (measuredHeight + i13 <= this.f7749e.height()) {
            layoutParams.y = i13;
        } else {
            layoutParams.y = i12;
        }
    }

    private static View b(View view) {
        View rootView = view.getRootView();
        ViewGroup.LayoutParams layoutParams = rootView.getLayoutParams();
        if (!(layoutParams instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams).type != 2) {
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    return ((Activity) context).getWindow().getDecorView();
                }
            }
        }
        return rootView;
    }

    void c() {
        if (d()) {
            ((WindowManager) this.f7745a.getSystemService("window")).removeView(this.f7746b);
        }
    }

    boolean d() {
        return this.f7746b.getParent() != null;
    }

    void e(View view, int i6, int i7, boolean z6, CharSequence charSequence) throws Resources.NotFoundException {
        if (d()) {
            c();
        }
        this.f7747c.setText(charSequence);
        a(view, i6, i7, z6, this.f7748d);
        ((WindowManager) this.f7745a.getSystemService("window")).addView(this.f7746b, this.f7748d);
    }
}
