package com.facebook.drawee.view;

import android.content.Context;
import android.util.AttributeSet;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class d extends c {
    public d(Context context, M0.a aVar) {
        super(context);
        setHierarchy(aVar);
    }

    protected void inflateHierarchy(Context context, AttributeSet attributeSet) throws Throwable {
        if (k1.b.d()) {
            k1.b.a("GenericDraweeView#inflateHierarchy");
        }
        M0.b bVarD = M0.c.d(context, attributeSet);
        setAspectRatio(bVarD.f());
        setHierarchy(bVarD.a());
        if (k1.b.d()) {
            k1.b.b();
        }
    }
}
