package M0;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.facebook.drawee.drawable.E;
import com.facebook.drawee.drawable.F;
import com.facebook.drawee.drawable.g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class d extends g implements E {

    /* renamed from: m, reason: collision with root package name */
    Drawable f3183m;

    /* renamed from: n, reason: collision with root package name */
    private F f3184n;

    public d(Drawable drawable) {
        super(drawable);
        this.f3183m = null;
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (isVisible()) {
            F f6 = this.f3184n;
            if (f6 != null) {
                f6.onDraw();
            }
            super.draw(canvas);
            Drawable drawable = this.f3183m;
            if (drawable != null) {
                drawable.setBounds(getBounds());
                this.f3183m.draw(canvas);
            }
        }
    }

    @Override // com.facebook.drawee.drawable.E
    public void g(F f6) {
        this.f3184n = f6;
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return -1;
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return -1;
    }

    public void i(Drawable drawable) {
        this.f3183m = drawable;
        invalidateSelf();
    }

    @Override // com.facebook.drawee.drawable.g, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z6, boolean z7) {
        F f6 = this.f3184n;
        if (f6 != null) {
            f6.f(z6);
        }
        return super.setVisible(z6, z7);
    }
}
