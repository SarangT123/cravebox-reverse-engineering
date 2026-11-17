package androidx.datastore.core;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class NativeSharedCounter {
    public final native long nativeCreateSharedCounter(int i6);

    public final native int nativeGetCounterValue(long j6);

    public final native int nativeIncrementAndGetCounterValue(long j6);

    public final native int nativeTruncateFile(int i6);
}
