package com.facebook.react.runtime;

import com.facebook.react.runtime.internal.bolts.Continuation;
import com.facebook.react.runtime.internal.bolts.Task;
import kotlin.jvm.functions.Function1;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class ReactHostImpl$sam$com_facebook_react_runtime_internal_bolts_Continuation$0 implements Continuation, kotlin.jvm.internal.h {
    private final /* synthetic */ Function1 function;

    ReactHostImpl$sam$com_facebook_react_runtime_internal_bolts_Continuation$0(Function1 function) {
        kotlin.jvm.internal.m.f(function, "function");
        this.function = function;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Continuation) && (obj instanceof kotlin.jvm.internal.h)) {
            return kotlin.jvm.internal.m.b(getFunctionDelegate(), ((kotlin.jvm.internal.h) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.h
    public final S4.c getFunctionDelegate() {
        return this.function;
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // com.facebook.react.runtime.internal.bolts.Continuation
    public final /* synthetic */ Object then(Task task) {
        return this.function.d(task);
    }
}
