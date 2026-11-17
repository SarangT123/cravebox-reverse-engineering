package a2;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class g extends BasePendingResult {

    /* renamed from: n, reason: collision with root package name */
    private final e f6556n;

    public g(com.google.android.gms.common.api.c cVar, e eVar) {
        super(cVar);
        this.f6556n = eVar;
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    protected final e c(Status status) {
        return this.f6556n;
    }
}
