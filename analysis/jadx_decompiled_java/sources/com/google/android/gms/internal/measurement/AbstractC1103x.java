package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.x, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1103x {

    /* renamed from: a, reason: collision with root package name */
    final List f12212a = new ArrayList();

    protected AbstractC1103x() {
    }

    public abstract InterfaceC1048q a(String str, S1 s12, List list);

    final InterfaceC1048q b(String str) {
        if (this.f12212a.contains(AbstractC1074t2.e(str))) {
            throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
        }
        throw new IllegalArgumentException("Command not supported");
    }
}
