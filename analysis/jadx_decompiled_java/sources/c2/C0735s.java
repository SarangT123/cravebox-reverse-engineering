package c2;

import android.content.Context;
import android.content.res.Resources;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c2.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0735s {

    /* renamed from: a, reason: collision with root package name */
    private final Resources f9721a;

    /* renamed from: b, reason: collision with root package name */
    private final String f9722b;

    public C0735s(Context context) {
        AbstractC0733p.l(context);
        Resources resources = context.getResources();
        this.f9721a = resources;
        this.f9722b = resources.getResourcePackageName(Z1.r.f6051a);
    }

    public String a(String str) {
        String str2 = this.f9722b;
        Resources resources = this.f9721a;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
