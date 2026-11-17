package J0;

import android.graphics.drawable.Animatable;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class f implements d {

    /* renamed from: m, reason: collision with root package name */
    private final List f2596m = new ArrayList(2);

    private synchronized void c(String str, Throwable th) {
        Log.e("FdingControllerListener", str, th);
    }

    public synchronized void a(d dVar) {
        this.f2596m.add(dVar);
    }

    public synchronized void b() {
        this.f2596m.clear();
    }

    @Override // J0.d
    public synchronized void onFailure(String str, Throwable th) {
        int size = this.f2596m.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                d dVar = (d) this.f2596m.get(i6);
                if (dVar != null) {
                    dVar.onFailure(str, th);
                }
            } catch (Exception e6) {
                c("InternalListener exception in onFailure", e6);
            }
        }
    }

    @Override // J0.d
    public synchronized void onFinalImageSet(String str, Object obj, Animatable animatable) {
        int size = this.f2596m.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                d dVar = (d) this.f2596m.get(i6);
                if (dVar != null) {
                    dVar.onFinalImageSet(str, obj, animatable);
                }
            } catch (Exception e6) {
                c("InternalListener exception in onFinalImageSet", e6);
            }
        }
    }

    @Override // J0.d
    public void onIntermediateImageFailed(String str, Throwable th) {
        int size = this.f2596m.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                d dVar = (d) this.f2596m.get(i6);
                if (dVar != null) {
                    dVar.onIntermediateImageFailed(str, th);
                }
            } catch (Exception e6) {
                c("InternalListener exception in onIntermediateImageFailed", e6);
            }
        }
    }

    @Override // J0.d
    public void onIntermediateImageSet(String str, Object obj) {
        int size = this.f2596m.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                d dVar = (d) this.f2596m.get(i6);
                if (dVar != null) {
                    dVar.onIntermediateImageSet(str, obj);
                }
            } catch (Exception e6) {
                c("InternalListener exception in onIntermediateImageSet", e6);
            }
        }
    }

    @Override // J0.d
    public synchronized void onRelease(String str) {
        int size = this.f2596m.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                d dVar = (d) this.f2596m.get(i6);
                if (dVar != null) {
                    dVar.onRelease(str);
                }
            } catch (Exception e6) {
                c("InternalListener exception in onRelease", e6);
            }
        }
    }

    @Override // J0.d
    public synchronized void onSubmit(String str, Object obj) {
        int size = this.f2596m.size();
        for (int i6 = 0; i6 < size; i6++) {
            try {
                d dVar = (d) this.f2596m.get(i6);
                if (dVar != null) {
                    dVar.onSubmit(str, obj);
                }
            } catch (Exception e6) {
                c("InternalListener exception in onSubmit", e6);
            }
        }
    }
}
