package Z1;

import android.content.Context;
import android.content.res.Resources;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: Z1.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
final class HandlerC0477t extends o2.h {

    /* renamed from: b, reason: collision with root package name */
    private final Context f6055b;

    /* renamed from: c, reason: collision with root package name */
    final /* synthetic */ C0468j f6056c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC0477t(C0468j c0468j, Context context) {
        super(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.f6056c = c0468j;
        this.f6055b = context.getApplicationContext();
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Resources.NotFoundException {
        int i6 = message.what;
        if (i6 != 1) {
            Log.w("GoogleApiAvailability", "Don't know how to handle this message: " + i6);
            return;
        }
        C0468j c0468j = this.f6056c;
        int iG = c0468j.g(this.f6055b);
        if (c0468j.j(iG)) {
            this.f6056c.q(this.f6055b, iG);
        }
    }
}
