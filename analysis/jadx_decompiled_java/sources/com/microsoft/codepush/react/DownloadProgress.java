package com.microsoft.codepush.react;

import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class DownloadProgress {
    private long mReceivedBytes;
    private long mTotalBytes;

    public DownloadProgress(long j6, long j7) {
        this.mTotalBytes = j6;
        this.mReceivedBytes = j7;
    }

    public WritableMap createWritableMap() {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        long j6 = this.mTotalBytes;
        if (j6 < 2147483647L) {
            writableNativeMap.putInt("totalBytes", (int) j6);
            writableNativeMap.putInt("receivedBytes", (int) this.mReceivedBytes);
            return writableNativeMap;
        }
        writableNativeMap.putDouble("totalBytes", j6);
        writableNativeMap.putDouble("receivedBytes", this.mReceivedBytes);
        return writableNativeMap;
    }

    public boolean isCompleted() {
        return this.mTotalBytes == this.mReceivedBytes;
    }
}
