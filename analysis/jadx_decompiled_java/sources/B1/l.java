package B1;

import com.facebook.soloader.D;
import com.facebook.soloader.InterfaceC0905b;
import com.facebook.soloader.m;
import com.facebook.soloader.p;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class l implements h {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // B1.h
    public boolean a(UnsatisfiedLinkError unsatisfiedLinkError, D[] dArr) {
        for (m mVar : dArr) {
            if (mVar instanceof InterfaceC0905b) {
                p.b("SoLoader", "Waiting on SoSource " + mVar.c());
                mVar.a();
            }
        }
        return true;
    }
}
