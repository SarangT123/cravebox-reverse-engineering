package com.google.android.gms.internal.measurement;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class L extends AbstractC1103x {
    @Override // com.google.android.gms.internal.measurement.AbstractC1103x
    public final InterfaceC1048q a(String str, S1 s12, List list) {
        if (str == null || str.isEmpty() || !s12.d(str)) {
            throw new IllegalArgumentException(String.format("Command not found: %s", str));
        }
        InterfaceC1048q interfaceC1048qH = s12.h(str);
        if (interfaceC1048qH instanceof AbstractC1000k) {
            return ((AbstractC1000k) interfaceC1048qH).a(s12, list);
        }
        throw new IllegalArgumentException(String.format("Function %s is not defined", str));
    }
}
