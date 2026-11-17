package com.facebook.react.modules.network;

import H5.E;
import H5.x;
import W5.AbstractC0427c;
import W5.C0432h;
import W5.j;
import W5.n;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ProgressResponseBody extends E {
    private j bufferedSource;
    private final ProgressListener progressListener;
    private final E responseBody;
    private long totalBytesRead;

    public ProgressResponseBody(E responseBody, ProgressListener progressListener) {
        m.f(responseBody, "responseBody");
        m.f(progressListener, "progressListener");
        this.responseBody = responseBody;
        this.progressListener = progressListener;
    }

    @Override // H5.E
    public long contentLength() {
        return this.responseBody.contentLength();
    }

    @Override // H5.E
    public x contentType() {
        return this.responseBody.contentType();
    }

    @Override // H5.E
    public j source() {
        if (this.bufferedSource == null) {
            this.bufferedSource = AbstractC0427c.a().b(source(this.responseBody.source()));
        }
        j jVar = this.bufferedSource;
        if (jVar != null) {
            return jVar;
        }
        m.t("bufferedSource");
        return null;
    }

    public final long totalBytesRead() {
        return this.totalBytesRead;
    }

    private final W5.E source(W5.E e6) {
        return new n(e6) { // from class: com.facebook.react.modules.network.ProgressResponseBody.source.1
            @Override // W5.n, W5.E
            public long read(C0432h sink, long j6) {
                m.f(sink, "sink");
                long j7 = super.read(sink, j6);
                ProgressResponseBody progressResponseBody = this;
                if (j7 != -1) {
                    progressResponseBody.totalBytesRead += j7;
                }
                progressResponseBody.progressListener.onProgress(progressResponseBody.totalBytesRead, progressResponseBody.responseBody.contentLength(), j7 == -1);
                return j7;
            }
        };
    }
}
