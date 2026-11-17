package com.polidea.rxandroidble2.exceptions;

import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class BleConflictingNotificationAlreadySetException extends BleException {

    /* renamed from: m, reason: collision with root package name */
    private final UUID f14195m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f14196n;

    public BleConflictingNotificationAlreadySetException(UUID uuid, boolean z6) {
        StringBuilder sb = new StringBuilder();
        sb.append("Characteristic ");
        sb.append(uuid);
        sb.append(" notification already set to ");
        sb.append(z6 ? "indication" : "notification");
        super(sb.toString());
        this.f14195m = uuid;
        this.f14196n = z6;
    }

    public UUID a() {
        return this.f14195m;
    }
}
