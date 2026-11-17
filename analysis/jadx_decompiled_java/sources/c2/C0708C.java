package c2;

import android.content.Intent;
import b2.InterfaceC0672h;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class C0708C extends AbstractDialogInterfaceOnClickListenerC0709D {

    /* renamed from: m, reason: collision with root package name */
    final /* synthetic */ Intent f9554m;

    /* renamed from: n, reason: collision with root package name */
    final /* synthetic */ InterfaceC0672h f9555n;

    C0708C(Intent intent, InterfaceC0672h interfaceC0672h, int i6) {
        this.f9554m = intent;
        this.f9555n = interfaceC0672h;
    }

    @Override // c2.AbstractDialogInterfaceOnClickListenerC0709D
    public final void a() {
        Intent intent = this.f9554m;
        if (intent != null) {
            this.f9555n.startActivityForResult(intent, 2);
        }
    }
}
