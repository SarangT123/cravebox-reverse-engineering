package M0;

import android.R;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import com.facebook.drawee.drawable.q;
import com.facebook.react.views.image.ReactImageView;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import q0.AbstractC1825k;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class b {

    /* renamed from: t, reason: collision with root package name */
    public static final q f3162t = q.f10005h;

    /* renamed from: u, reason: collision with root package name */
    public static final q f3163u = q.f10006i;

    /* renamed from: a, reason: collision with root package name */
    private Resources f3164a;

    /* renamed from: b, reason: collision with root package name */
    private int f3165b;

    /* renamed from: c, reason: collision with root package name */
    private float f3166c;

    /* renamed from: d, reason: collision with root package name */
    private Drawable f3167d;

    /* renamed from: e, reason: collision with root package name */
    private q f3168e;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f3169f;

    /* renamed from: g, reason: collision with root package name */
    private q f3170g;

    /* renamed from: h, reason: collision with root package name */
    private Drawable f3171h;

    /* renamed from: i, reason: collision with root package name */
    private q f3172i;

    /* renamed from: j, reason: collision with root package name */
    private Drawable f3173j;

    /* renamed from: k, reason: collision with root package name */
    private q f3174k;

    /* renamed from: l, reason: collision with root package name */
    private q f3175l;

    /* renamed from: m, reason: collision with root package name */
    private Matrix f3176m;

    /* renamed from: n, reason: collision with root package name */
    private PointF f3177n;

    /* renamed from: o, reason: collision with root package name */
    private ColorFilter f3178o;

    /* renamed from: p, reason: collision with root package name */
    private Drawable f3179p;

    /* renamed from: q, reason: collision with root package name */
    private List f3180q;

    /* renamed from: r, reason: collision with root package name */
    private Drawable f3181r;

    /* renamed from: s, reason: collision with root package name */
    private e f3182s;

    public b(Resources resources) {
        this.f3164a = resources;
        t();
    }

    private void K() {
        List list = this.f3180q;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC1825k.g((Drawable) it.next());
            }
        }
    }

    private void t() {
        this.f3165b = ReactImageView.REMOTE_IMAGE_FADE_DURATION_MS;
        this.f3166c = 0.0f;
        this.f3167d = null;
        q qVar = f3162t;
        this.f3168e = qVar;
        this.f3169f = null;
        this.f3170g = qVar;
        this.f3171h = null;
        this.f3172i = qVar;
        this.f3173j = null;
        this.f3174k = qVar;
        this.f3175l = f3163u;
        this.f3176m = null;
        this.f3177n = null;
        this.f3178o = null;
        this.f3179p = null;
        this.f3180q = null;
        this.f3181r = null;
        this.f3182s = null;
    }

    public static b u(Resources resources) {
        return new b(resources);
    }

    public b A(q qVar) {
        this.f3172i = qVar;
        return this;
    }

    public b B(Drawable drawable) {
        if (drawable == null) {
            this.f3180q = null;
            return this;
        }
        this.f3180q = Arrays.asList(drawable);
        return this;
    }

    public b C(Drawable drawable) {
        this.f3167d = drawable;
        return this;
    }

    public b D(q qVar) {
        this.f3168e = qVar;
        return this;
    }

    public b E(Drawable drawable) {
        if (drawable == null) {
            this.f3181r = null;
            return this;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawable);
        this.f3181r = stateListDrawable;
        return this;
    }

    public b F(Drawable drawable) {
        this.f3173j = drawable;
        return this;
    }

    public b G(q qVar) {
        this.f3174k = qVar;
        return this;
    }

    public b H(Drawable drawable) {
        this.f3169f = drawable;
        return this;
    }

    public b I(q qVar) {
        this.f3170g = qVar;
        return this;
    }

    public b J(e eVar) {
        this.f3182s = eVar;
        return this;
    }

    public a a() {
        K();
        return new a(this);
    }

    public ColorFilter b() {
        return this.f3178o;
    }

    public PointF c() {
        return this.f3177n;
    }

    public q d() {
        return this.f3175l;
    }

    public Drawable e() {
        return this.f3179p;
    }

    public float f() {
        return this.f3166c;
    }

    public int g() {
        return this.f3165b;
    }

    public Drawable h() {
        return this.f3171h;
    }

    public q i() {
        return this.f3172i;
    }

    public List j() {
        return this.f3180q;
    }

    public Drawable k() {
        return this.f3167d;
    }

    public q l() {
        return this.f3168e;
    }

    public Drawable m() {
        return this.f3181r;
    }

    public Drawable n() {
        return this.f3173j;
    }

    public q o() {
        return this.f3174k;
    }

    public Resources p() {
        return this.f3164a;
    }

    public Drawable q() {
        return this.f3169f;
    }

    public q r() {
        return this.f3170g;
    }

    public e s() {
        return this.f3182s;
    }

    public b v(q qVar) {
        this.f3175l = qVar;
        this.f3176m = null;
        return this;
    }

    public b w(Drawable drawable) {
        this.f3179p = drawable;
        return this;
    }

    public b x(float f6) {
        this.f3166c = f6;
        return this;
    }

    public b y(int i6) {
        this.f3165b = i6;
        return this;
    }

    public b z(Drawable drawable) {
        this.f3171h = drawable;
        return this;
    }
}
