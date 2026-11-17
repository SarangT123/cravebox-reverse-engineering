package c;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: c.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0697a {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: c.a$a, reason: collision with other inner class name */
    public static final class C0194a {

        /* renamed from: a, reason: collision with root package name */
        private final Object f9522a;

        public C0194a(Object obj) {
            this.f9522a = obj;
        }

        public final Object a() {
            return this.f9522a;
        }
    }

    public abstract Intent a(Context context, Object obj);

    public C0194a b(Context context, Object obj) {
        m.f(context, "context");
        return null;
    }

    public abstract Object c(int i6, Intent intent);
}
