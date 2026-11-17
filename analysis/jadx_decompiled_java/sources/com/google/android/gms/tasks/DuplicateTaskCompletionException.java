package com.google.android.gms.tasks;

import y2.AbstractC2124j;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class DuplicateTaskCompletionException extends IllegalStateException {
    private DuplicateTaskCompletionException(String str, Throwable th) {
        super(str, th);
    }

    public static IllegalStateException a(AbstractC2124j abstractC2124j) {
        if (!abstractC2124j.m()) {
            return new IllegalStateException("DuplicateTaskCompletionException can only be created from completed Task.");
        }
        Exception excI = abstractC2124j.i();
        return new DuplicateTaskCompletionException("Complete with: ".concat(excI != null ? "failure" : abstractC2124j.n() ? "result ".concat(String.valueOf(abstractC2124j.j())) : abstractC2124j.l() ? "cancellation" : "unknown issue"), excI);
    }
}
