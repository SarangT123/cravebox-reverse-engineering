package com.facebook.react.jstasks;

import com.facebook.react.bridge.WritableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class HeadlessJsTaskConfig {
    private final WritableMap data;
    private final boolean isAllowedInForeground;
    private final HeadlessJsTaskRetryPolicy retryPolicy;
    private final String taskKey;
    private final long timeout;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeadlessJsTaskConfig(String taskKey, WritableMap data) {
        this(taskKey, data, 0L, false, null, 28, null);
        m.f(taskKey, "taskKey");
        m.f(data, "data");
    }

    public final WritableMap getData() {
        return this.data;
    }

    public final HeadlessJsTaskRetryPolicy getRetryPolicy() {
        return this.retryPolicy;
    }

    public final String getTaskKey() {
        return this.taskKey;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public final boolean isAllowedInForeground() {
        return this.isAllowedInForeground;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeadlessJsTaskConfig(String taskKey, WritableMap data, long j6) {
        this(taskKey, data, j6, false, null, 24, null);
        m.f(taskKey, "taskKey");
        m.f(data, "data");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HeadlessJsTaskConfig(String taskKey, WritableMap data, long j6, boolean z6) {
        this(taskKey, data, j6, z6, null, 16, null);
        m.f(taskKey, "taskKey");
        m.f(data, "data");
    }

    public HeadlessJsTaskConfig(String taskKey, WritableMap data, long j6, boolean z6, HeadlessJsTaskRetryPolicy headlessJsTaskRetryPolicy) {
        m.f(taskKey, "taskKey");
        m.f(data, "data");
        this.taskKey = taskKey;
        this.data = data;
        this.timeout = j6;
        this.isAllowedInForeground = z6;
        this.retryPolicy = headlessJsTaskRetryPolicy;
    }

    public /* synthetic */ HeadlessJsTaskConfig(String str, WritableMap writableMap, long j6, boolean z6, HeadlessJsTaskRetryPolicy headlessJsTaskRetryPolicy, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, writableMap, (i6 & 4) != 0 ? 0L : j6, (i6 & 8) != 0 ? false : z6, (i6 & 16) != 0 ? NoRetryPolicy.INSTANCE : headlessJsTaskRetryPolicy);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HeadlessJsTaskConfig(HeadlessJsTaskConfig source) {
        m.f(source, "source");
        String str = source.taskKey;
        WritableMap writableMapCopy = source.data.copy();
        long j6 = source.timeout;
        boolean z6 = source.isAllowedInForeground;
        HeadlessJsTaskRetryPolicy headlessJsTaskRetryPolicy = source.retryPolicy;
        this(str, writableMapCopy, j6, z6, headlessJsTaskRetryPolicy != null ? headlessJsTaskRetryPolicy.copy() : null);
    }
}
