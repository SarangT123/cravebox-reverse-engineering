package androidx.datastore.preferences.protobuf;

import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class UninitializedMessageException extends RuntimeException {

    /* renamed from: m, reason: collision with root package name */
    private final List f8368m;

    public UninitializedMessageException(H h6) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f8368m = null;
    }

    public InvalidProtocolBufferException a() {
        return new InvalidProtocolBufferException(getMessage());
    }
}
