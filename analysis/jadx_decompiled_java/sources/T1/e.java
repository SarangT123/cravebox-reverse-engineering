package T1;

import W1.i;
import android.content.Context;
import android.os.Looper;
import c2.C0721d;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
final class e extends a.AbstractC0209a {
    e() {
    }

    @Override // com.google.android.gms.common.api.a.AbstractC0209a
    public final /* synthetic */ a.f b(Context context, Looper looper, C0721d c0721d, Object obj, c.a aVar, c.b bVar) {
        return new i(context, looper, c0721d, (GoogleSignInOptions) obj, aVar, bVar);
    }
}
