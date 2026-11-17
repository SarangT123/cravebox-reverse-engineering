package com.facebook.react.modules.network;

import H5.C;
import H5.x;
import W5.AbstractC0427c;
import W5.i;
import java.io.FilterOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class ProgressRequestBody extends C {
    private long contentLength;
    private final ProgressListener progressListener;
    private final C requestBody;

    public ProgressRequestBody(C requestBody, ProgressListener progressListener) {
        m.f(requestBody, "requestBody");
        m.f(progressListener, "progressListener");
        this.requestBody = requestBody;
        this.progressListener = progressListener;
    }

    private final W5.C outputStreamSink(i iVar) {
        return AbstractC0427c.a().d(new FilterOutputStream(iVar.r0()) { // from class: com.facebook.react.modules.network.ProgressRequestBody.outputStreamSink.1
            private long count;

            public final void sendProgressUpdate() {
                long j6 = this.count;
                long jContentLength = ProgressRequestBody.this.contentLength();
                ProgressRequestBody.this.progressListener.onProgress(j6, jContentLength, j6 == jContentLength);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] data, int i6, int i7) throws IOException {
                m.f(data, "data");
                super.write(data, i6, i7);
                this.count += i7;
                sendProgressUpdate();
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i6) throws IOException {
                super.write(i6);
                this.count++;
                sendProgressUpdate();
            }
        });
    }

    @Override // H5.C
    public long contentLength() {
        if (this.contentLength == 0) {
            this.contentLength = this.requestBody.contentLength();
        }
        return this.contentLength;
    }

    @Override // H5.C
    public x contentType() {
        return this.requestBody.contentType();
    }

    public final String getBodyPreview() {
        return "[Preview unavailable]";
    }

    @Override // H5.C
    public void writeTo(i sink) {
        m.f(sink, "sink");
        i iVarA = AbstractC0427c.a().a(outputStreamSink(sink));
        contentLength();
        this.requestBody.writeTo(iVarA);
        iVarA.flush();
    }
}
