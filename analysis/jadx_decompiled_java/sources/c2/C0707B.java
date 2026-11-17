package c2;

import android.app.Activity;
import android.content.Intent;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0707B extends AbstractDialogInterfaceOnClickListenerC0709D {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ Intent f9551m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ Activity f9552n;

    /* renamed from: o, reason: collision with root package name */
    final /* synthetic */ int f9553o;

    C0707B(Intent intent, Activity activity, int i6) {
        this.f9551m = intent;
        this.f9552n = activity;
        this.f9553o = i6;
    }

    @Override // c2.AbstractDialogInterfaceOnClickListenerC0709D
    public final void a() {
        Intent intent = this.f9551m;
        if (intent != null) {
            this.f9552n.startActivityForResult(intent, this.f9553o);
        }
    }
}
