package A0;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b implements e {
    @Override // A0.e
    public void onFailure(c cVar) {
        try {
            onFailureImpl(cVar);
        } finally {
            cVar.close();
        }
    }

    protected abstract void onFailureImpl(c cVar);

    @Override // A0.e
    public void onNewResult(c cVar) {
        boolean zB = cVar.b();
        try {
            onNewResultImpl(cVar);
        } finally {
            if (zB) {
                cVar.close();
            }
        }
    }

    protected abstract void onNewResultImpl(c cVar);

    @Override // A0.e
    public void onCancellation(c cVar) {
    }

    @Override // A0.e
    public void onProgressUpdate(c cVar) {
    }
}
