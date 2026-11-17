package com.facebook.react.views.switchview;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import androidx.appcompat.widget.b0;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ReactSwitch extends b0 {
    private boolean allowChange;
    private Integer trackColorForFalse;
    private Integer trackColorForTrue;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactSwitch(Context context) {
        super(context);
        m.f(context, "context");
        this.allowChange = true;
    }

    private final ColorStateList createRippleDrawableColorStateList(int i6) {
        return new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}}, new int[]{i6});
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
        setBackground(new RippleDrawable(createRippleDrawableColorStateList(i6), new ColorDrawable(i6), null));
    }

    @Override // androidx.appcompat.widget.b0, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z6) throws Resources.NotFoundException {
        if (!this.allowChange || isChecked() == z6) {
            super.setChecked(isChecked());
            return;
        }
        this.allowChange = false;
        super.setChecked(z6);
        setTrackColor(z6);
    }

    public final void setColor(Drawable drawable, Integer num) {
        m.f(drawable, "drawable");
        if (num == null) {
            drawable.clearColorFilter();
        } else {
            drawable.setColorFilter(new PorterDuffColorFilter(num.intValue(), PorterDuff.Mode.MULTIPLY));
        }
    }

    public final void setOn(boolean z6) throws Resources.NotFoundException {
        if (isChecked() != z6) {
            super.setChecked(z6);
            setTrackColor(z6);
        }
        this.allowChange = true;
    }

    public final void setThumbColor(Integer num) {
        Drawable thumbDrawable = super.getThumbDrawable();
        m.e(thumbDrawable, "getThumbDrawable(...)");
        setColor(thumbDrawable, num);
        if (num == null || !(super.getBackground() instanceof RippleDrawable)) {
            return;
        }
        ColorStateList colorStateListCreateRippleDrawableColorStateList = createRippleDrawableColorStateList(num.intValue());
        Drawable background = super.getBackground();
        m.d(background, "null cannot be cast to non-null type android.graphics.drawable.RippleDrawable");
        ((RippleDrawable) background).setColor(colorStateListCreateRippleDrawableColorStateList);
    }

    public final void setTrackColor(Integer num) {
        Drawable trackDrawable = super.getTrackDrawable();
        m.e(trackDrawable, "getTrackDrawable(...)");
        setColor(trackDrawable, num);
    }

    public final void setTrackColorForFalse(Integer num) {
        if (m.b(num, this.trackColorForFalse)) {
            return;
        }
        this.trackColorForFalse = num;
        if (isChecked()) {
            return;
        }
        setTrackColor(this.trackColorForFalse);
    }

    public final void setTrackColorForTrue(Integer num) {
        if (m.b(num, this.trackColorForTrue)) {
            return;
        }
        this.trackColorForTrue = num;
        if (isChecked()) {
            setTrackColor(this.trackColorForTrue);
        }
    }

    private final void setTrackColor(boolean z6) {
        Integer num = this.trackColorForTrue;
        if (num == null && this.trackColorForFalse == null) {
            return;
        }
        if (!z6) {
            num = this.trackColorForFalse;
        }
        setTrackColor(num);
    }
}
