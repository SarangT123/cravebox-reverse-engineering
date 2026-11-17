package s;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.View;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: s.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1880a extends ClickableSpan {

    /* renamed from: m, reason: collision with root package name */
    private final int f17181m;

    /* renamed from: n, reason: collision with root package name */
    private final w f17182n;

    /* renamed from: o, reason: collision with root package name */
    private final int f17183o;

    public C1880a(int i6, w wVar, int i7) {
        this.f17181m = i6;
        this.f17182n = wVar;
        this.f17183o = i7;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        Bundle bundle = new Bundle();
        bundle.putInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", this.f17181m);
        this.f17182n.f0(this.f17183o, bundle);
    }
}
