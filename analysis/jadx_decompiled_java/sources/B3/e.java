package B3;

import android.util.Log;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.internal.f;
import com.google.firebase.remoteconfig.internal.g;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;
import y2.AbstractC2124j;
import y2.InterfaceC2121g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    private f f167a;

    /* renamed from: b, reason: collision with root package name */
    private a f168b;

    /* renamed from: c, reason: collision with root package name */
    private Executor f169c;

    /* renamed from: d, reason: collision with root package name */
    private Set f170d = Collections.newSetFromMap(new ConcurrentHashMap());

    public e(f fVar, a aVar, Executor executor) {
        this.f167a = fVar;
        this.f168b = aVar;
        this.f169c = executor;
    }

    public static /* synthetic */ void a(e eVar, AbstractC2124j abstractC2124j, final D3.f fVar, g gVar) throws JSONException {
        eVar.getClass();
        try {
            g gVar2 = (g) abstractC2124j.j();
            if (gVar2 != null) {
                final D3.e eVarB = eVar.f168b.b(gVar2);
                eVar.f169c.execute(new Runnable() { // from class: B3.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        fVar.a(eVarB);
                    }
                });
            }
        } catch (FirebaseRemoteConfigException e6) {
            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscriber. Continuing to listen for changes.", e6);
        }
    }

    public void d(g gVar) throws JSONException {
        try {
            final D3.e eVarB = this.f168b.b(gVar);
            for (final D3.f fVar : this.f170d) {
                this.f169c.execute(new Runnable() { // from class: B3.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        fVar.a(eVarB);
                    }
                });
            }
        } catch (FirebaseRemoteConfigException e6) {
            Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscribers. Continuing to listen for changes.", e6);
        }
    }

    public void e(final D3.f fVar) {
        this.f170d.add(fVar);
        final AbstractC2124j abstractC2124jE = this.f167a.e();
        abstractC2124jE.f(this.f169c, new InterfaceC2121g() { // from class: B3.c
            @Override // y2.InterfaceC2121g
            public final void a(Object obj) throws JSONException {
                e.a(this.f162a, abstractC2124jE, fVar, (g) obj);
            }
        });
    }
}
