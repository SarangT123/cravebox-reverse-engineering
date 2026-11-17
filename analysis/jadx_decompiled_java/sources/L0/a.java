package L0;

import J0.c;
import android.graphics.drawable.Animatable;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class a extends c {

    /* renamed from: n, reason: collision with root package name */
    private final b f2949n;

    /* renamed from: o, reason: collision with root package name */
    private long f2950o = -1;

    /* renamed from: p, reason: collision with root package name */
    private long f2951p = -1;

    public a(b bVar) {
        this.f2949n = bVar;
    }

    @Override // J0.c, J0.d
    public void onFinalImageSet(String id, Object obj, Animatable animatable) {
        m.f(id, "id");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f2951p = jCurrentTimeMillis;
        b bVar = this.f2949n;
        if (bVar != null) {
            bVar.a(jCurrentTimeMillis - this.f2950o);
        }
    }

    @Override // J0.c, J0.d
    public void onSubmit(String id, Object obj) {
        m.f(id, "id");
        this.f2950o = System.currentTimeMillis();
    }
}
