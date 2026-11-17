package com.google.common.util.concurrent;

import D2.k;
import java.util.Objects;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class CycleDetectingLockFactory {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class PotentialDeadlockException extends a {

        /* renamed from: o, reason: collision with root package name */
        private final a f13501o;

        @Override // java.lang.Throwable
        public String getMessage() {
            String message = super.getMessage();
            Objects.requireNonNull(message);
            StringBuilder sb = new StringBuilder(message);
            for (Throwable cause = this.f13501o; cause != null; cause = cause.getCause()) {
                sb.append(", ");
                sb.append(cause.getMessage());
            }
            return sb.toString();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class a extends IllegalStateException {

        /* renamed from: m, reason: collision with root package name */
        static final StackTraceElement[] f13502m = new StackTraceElement[0];

        /* renamed from: n, reason: collision with root package name */
        static final k f13503n = k.v(CycleDetectingLockFactory.class.getName(), a.class.getName(), b.class.getName());
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class b {
    }
}
