package m2;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1685a implements IInterface {

    /* renamed from: a, reason: collision with root package name */
    private final IBinder f16397a;

    /* renamed from: b, reason: collision with root package name */
    private final String f16398b;

    protected AbstractC1685a(IBinder iBinder, String str) {
        this.f16397a = iBinder;
        this.f16398b = str;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f16397a;
    }
}
