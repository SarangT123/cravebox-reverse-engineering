package io.invertase.firebase.common;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private final a f15812a = new a(e());

    /* renamed from: b, reason: collision with root package name */
    private final Context f15813b;

    /* renamed from: c, reason: collision with root package name */
    private final String f15814c;

    public b(Context context, String str) {
        this.f15813b = context;
        this.f15814c = str;
    }

    public Context a() {
        return c().getApplicationContext();
    }

    public Map b() {
        return new HashMap();
    }

    public Context c() {
        return this.f15813b;
    }

    public ExecutorService d() {
        return this.f15812a.b();
    }

    public String e() {
        return "Universal" + this.f15814c + "Module";
    }
}
