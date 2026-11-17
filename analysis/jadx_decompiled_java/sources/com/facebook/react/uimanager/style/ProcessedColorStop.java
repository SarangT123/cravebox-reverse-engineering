package com.facebook.react.uimanager.style;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ProcessedColorStop {
    private Integer color;
    private final Float position;

    /* JADX WARN: Multi-variable type inference failed */
    public ProcessedColorStop() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public final Integer getColor() {
        return this.color;
    }

    public final Float getPosition() {
        return this.position;
    }

    public final void setColor(Integer num) {
        this.color = num;
    }

    public ProcessedColorStop(Integer num, Float f6) {
        this.color = num;
        this.position = f6;
    }

    public /* synthetic */ ProcessedColorStop(Integer num, Float f6, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? null : num, (i6 & 2) != 0 ? null : f6);
    }
}
