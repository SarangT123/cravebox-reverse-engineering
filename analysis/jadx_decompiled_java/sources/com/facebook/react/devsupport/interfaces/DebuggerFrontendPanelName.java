package com.facebook.react.devsupport.interfaces;

import Z4.a;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class DebuggerFrontendPanelName {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DebuggerFrontendPanelName[] $VALUES;
    public static final DebuggerFrontendPanelName CONSOLE = new DebuggerFrontendPanelName("CONSOLE", 0, "console");
    public static final DebuggerFrontendPanelName MEMORY = new DebuggerFrontendPanelName("MEMORY", 1, "heap-profiler");
    public static final DebuggerFrontendPanelName NETWORK = new DebuggerFrontendPanelName("NETWORK", 2, "network");
    public static final DebuggerFrontendPanelName PERFORMANCE = new DebuggerFrontendPanelName("PERFORMANCE", 3, "timeline");
    public static final DebuggerFrontendPanelName REACT_COMPONENTS = new DebuggerFrontendPanelName("REACT_COMPONENTS", 4, "react-devtools-components");
    public static final DebuggerFrontendPanelName REACT_PROFILER = new DebuggerFrontendPanelName("REACT_PROFILER", 5, "react-devtools-profiler");
    public static final DebuggerFrontendPanelName SOURCES = new DebuggerFrontendPanelName("SOURCES", 6, "sources");
    public static final DebuggerFrontendPanelName WELCOME = new DebuggerFrontendPanelName("WELCOME", 7, "rn-welcome");
    private final String internalName;

    private static final /* synthetic */ DebuggerFrontendPanelName[] $values() {
        return new DebuggerFrontendPanelName[]{CONSOLE, MEMORY, NETWORK, PERFORMANCE, REACT_COMPONENTS, REACT_PROFILER, SOURCES, WELCOME};
    }

    static {
        DebuggerFrontendPanelName[] debuggerFrontendPanelNameArr$values = $values();
        $VALUES = debuggerFrontendPanelNameArr$values;
        $ENTRIES = a.a(debuggerFrontendPanelNameArr$values);
    }

    private DebuggerFrontendPanelName(String str, int i6, String str2) {
        this.internalName = str2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DebuggerFrontendPanelName valueOf(String str) {
        return (DebuggerFrontendPanelName) Enum.valueOf(DebuggerFrontendPanelName.class, str);
    }

    public static DebuggerFrontendPanelName[] values() {
        return (DebuggerFrontendPanelName[]) $VALUES.clone();
    }

    public final String getInternalName() {
        return this.internalName;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.internalName;
    }
}
