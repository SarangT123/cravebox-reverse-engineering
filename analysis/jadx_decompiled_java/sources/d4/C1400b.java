package d4;

import android.bluetooth.BluetoothAdapter;
import d4.InterfaceC1399a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1400b implements Y.c {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: d4.b$a */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final C1400b f15156a = new C1400b();
    }

    public static C1400b a() {
        return a.f15156a;
    }

    public static BluetoothAdapter c() {
        return InterfaceC1399a.c.a();
    }

    @Override // Z.a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public BluetoothAdapter get() {
        return c();
    }
}
