package K0;

import L0.b;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.q;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.ViewProps;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class a extends Drawable implements b {

    /* renamed from: B, reason: collision with root package name */
    private int f2779B;

    /* renamed from: C, reason: collision with root package name */
    private int f2780C;

    /* renamed from: D, reason: collision with root package name */
    private int f2781D;

    /* renamed from: E, reason: collision with root package name */
    private int f2782E;

    /* renamed from: F, reason: collision with root package name */
    private int f2783F;

    /* renamed from: G, reason: collision with root package name */
    private long f2784G;

    /* renamed from: H, reason: collision with root package name */
    private String f2785H;

    /* renamed from: m, reason: collision with root package name */
    private String f2788m;

    /* renamed from: n, reason: collision with root package name */
    private String f2789n;

    /* renamed from: o, reason: collision with root package name */
    private int f2790o;

    /* renamed from: p, reason: collision with root package name */
    private int f2791p;

    /* renamed from: q, reason: collision with root package name */
    private int f2792q;

    /* renamed from: r, reason: collision with root package name */
    private String f2793r;

    /* renamed from: s, reason: collision with root package name */
    private q f2794s;

    /* renamed from: u, reason: collision with root package name */
    private int f2796u;

    /* renamed from: v, reason: collision with root package name */
    private int f2797v;

    /* renamed from: t, reason: collision with root package name */
    private HashMap f2795t = new HashMap();

    /* renamed from: w, reason: collision with root package name */
    private int f2798w = 80;

    /* renamed from: x, reason: collision with root package name */
    private final Paint f2799x = new Paint(1);

    /* renamed from: y, reason: collision with root package name */
    private final Matrix f2800y = new Matrix();

    /* renamed from: z, reason: collision with root package name */
    private final Rect f2801z = new Rect();

    /* renamed from: A, reason: collision with root package name */
    private final RectF f2778A = new RectF();

    /* renamed from: I, reason: collision with root package name */
    private int f2786I = -1;

    /* renamed from: J, reason: collision with root package name */
    private int f2787J = 0;

    public a() {
        i();
    }

    private void c(Canvas canvas, String str, Object obj) {
        e(canvas, str, String.valueOf(obj), -1);
    }

    private void d(Canvas canvas, String str, String str2) {
        e(canvas, str, str2, -1);
    }

    private void e(Canvas canvas, String str, String str2, int i6) {
        String str3 = str + ": ";
        float fMeasureText = this.f2799x.measureText(str3);
        float fMeasureText2 = this.f2799x.measureText(str2);
        this.f2799x.setColor(1711276032);
        int i7 = this.f2782E;
        int i8 = this.f2783F;
        canvas.drawRect(i7 - 4, i8 + 8, i7 + fMeasureText + fMeasureText2 + 4.0f, i8 + this.f2781D + 8, this.f2799x);
        this.f2799x.setColor(-1);
        canvas.drawText(str3, this.f2782E, this.f2783F, this.f2799x);
        this.f2799x.setColor(i6);
        canvas.drawText(str2, this.f2782E + fMeasureText, this.f2783F, this.f2799x);
        this.f2783F += this.f2781D;
    }

    private static String g(String str, Object... objArr) {
        return objArr == null ? str : String.format(Locale.US, str, objArr);
    }

    private void h(Rect rect, int i6, int i7) {
        int iMin = Math.min(40, Math.max(10, Math.min(rect.width() / i7, rect.height() / i6)));
        this.f2799x.setTextSize(iMin);
        int i8 = iMin + 8;
        this.f2781D = i8;
        int i9 = this.f2798w;
        if (i9 == 80) {
            this.f2781D = i8 * (-1);
        }
        this.f2779B = rect.left + 10;
        this.f2780C = i9 == 80 ? rect.bottom - 10 : rect.top + 20;
    }

    @Override // L0.b
    public void a(long j6) {
        this.f2784G = j6;
        invalidateSelf();
    }

    public void b(String str, String str2) {
        this.f2795t.put(str, str2);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        this.f2799x.setStyle(Paint.Style.STROKE);
        this.f2799x.setStrokeWidth(2.0f);
        this.f2799x.setColor(-26624);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.f2799x);
        Paint paint = this.f2799x;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.f2799x.setColor(this.f2787J);
        canvas.drawRect(bounds.left, bounds.top, bounds.right, bounds.bottom, this.f2799x);
        this.f2799x.setStyle(style);
        this.f2799x.setStrokeWidth(0.0f);
        this.f2799x.setColor(-1);
        this.f2782E = this.f2779B;
        this.f2783F = this.f2780C;
        String str = this.f2789n;
        if (str != null) {
            d(canvas, "IDs", g("%s, %s", this.f2788m, str));
        } else {
            d(canvas, "ID", this.f2788m);
        }
        d(canvas, "D", g("%dx%d", Integer.valueOf(bounds.width()), Integer.valueOf(bounds.height())));
        if (bounds.height() > 0) {
            c(canvas, "DAR", Float.valueOf(bounds.width() / bounds.height()));
        }
        e(canvas, "I", g("%dx%d", Integer.valueOf(this.f2790o), Integer.valueOf(this.f2791p)), f(this.f2790o, this.f2791p, this.f2794s));
        int i6 = this.f2791p;
        if (i6 > 0) {
            c(canvas, "IAR", Float.valueOf(this.f2790o / i6));
        }
        d(canvas, "I", g("%d KiB", Integer.valueOf(this.f2792q / IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET)));
        String str2 = this.f2793r;
        if (str2 != null) {
            d(canvas, "i format", str2);
        }
        int i7 = this.f2796u;
        if (i7 > 0) {
            d(canvas, "anim", g("f %d, l %d", Integer.valueOf(i7), Integer.valueOf(this.f2797v)));
        }
        q qVar = this.f2794s;
        if (qVar != null) {
            c(canvas, "scale", qVar);
        }
        long j6 = this.f2784G;
        if (j6 >= 0) {
            d(canvas, "t", g("%d ms", Long.valueOf(j6)));
        }
        String str3 = this.f2785H;
        if (str3 != null) {
            e(canvas, "origin", str3, this.f2786I);
        }
        for (Map.Entry entry : this.f2795t.entrySet()) {
            d(canvas, (String) entry.getKey(), (String) entry.getValue());
        }
    }

    int f(int i6, int i7, q qVar) {
        int i8;
        int i9;
        int iWidth = getBounds().width();
        int iHeight = getBounds().height();
        if (iWidth > 0 && iHeight > 0 && i6 > 0 && i7 > 0) {
            if (qVar != null) {
                Rect rect = this.f2801z;
                rect.top = 0;
                rect.left = 0;
                rect.right = iWidth;
                rect.bottom = iHeight;
                this.f2800y.reset();
                i8 = i6;
                i9 = i7;
                qVar.getTransform(this.f2800y, this.f2801z, i8, i9, 0.0f, 0.0f);
                RectF rectF = this.f2778A;
                rectF.top = 0.0f;
                rectF.left = 0.0f;
                rectF.right = i8;
                rectF.bottom = i9;
                this.f2800y.mapRect(rectF);
                int iWidth2 = (int) this.f2778A.width();
                int iHeight2 = (int) this.f2778A.height();
                iWidth = Math.min(iWidth, iWidth2);
                iHeight = Math.min(iHeight, iHeight2);
            } else {
                i8 = i6;
                i9 = i7;
            }
            float f6 = iWidth;
            float f7 = f6 * 0.1f;
            float f8 = f6 * 0.5f;
            float f9 = iHeight;
            float f10 = 0.1f * f9;
            float f11 = f9 * 0.5f;
            int iAbs = Math.abs(i8 - iWidth);
            int iAbs2 = Math.abs(i9 - iHeight);
            float f12 = iAbs;
            if (f12 < f7 && iAbs2 < f10) {
                return -16711936;
            }
            if (f12 < f8 && iAbs2 < f11) {
                return -256;
            }
        }
        return -65536;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public void i() {
        this.f2790o = -1;
        this.f2791p = -1;
        this.f2792q = -1;
        this.f2795t = new HashMap();
        this.f2796u = -1;
        this.f2797v = -1;
        this.f2793r = null;
        j(null);
        this.f2784G = -1L;
        this.f2785H = null;
        this.f2786I = -1;
        invalidateSelf();
    }

    public void j(String str) {
        if (str == null) {
            str = ViewProps.NONE;
        }
        this.f2788m = str;
        invalidateSelf();
    }

    public void k(int i6, int i7) {
        this.f2790o = i6;
        this.f2791p = i7;
        invalidateSelf();
    }

    public void l(int i6) {
        this.f2792q = i6;
    }

    public void m(q qVar) {
        this.f2794s = qVar;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        h(rect, 9, 8);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
