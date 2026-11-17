package t5;

import java.util.Collection;
import java.util.ServiceLoader;
import l5.AbstractC1678e;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: t5.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1940e {

    /* renamed from: a, reason: collision with root package name */
    private static final Collection f17389a = AbstractC1678e.h(AbstractC1678e.a(ServiceLoader.load(o5.I.class, o5.I.class.getClassLoader()).iterator()));

    public static final Collection a() {
        return f17389a;
    }

    public static final void b(Throwable th) {
        Thread threadCurrentThread = Thread.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }
}
