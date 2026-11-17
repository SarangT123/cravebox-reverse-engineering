package com.facebook.hermes.instrumentation;

import com.facebook.soloader.SoLoader;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class HermesSamplingProfiler {

    /* renamed from: a, reason: collision with root package name */
    public static final HermesSamplingProfiler f10027a = new HermesSamplingProfiler();

    static {
        SoLoader.t("jsijniprofiler");
    }

    private HermesSamplingProfiler() {
    }

    public static final native void disable();

    public static final native void dumpSampledTraceToFile(String str);

    public static final native void enable();
}
