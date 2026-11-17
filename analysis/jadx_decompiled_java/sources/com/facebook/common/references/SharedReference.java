package com.facebook.common.references;

import java.util.IdentityHashMap;
import java.util.Map;
import q0.AbstractC1825k;
import r0.AbstractC1855a;
import u0.g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class SharedReference {

    /* renamed from: d, reason: collision with root package name */
    private static final Map f9870d = new IdentityHashMap();

    /* renamed from: a, reason: collision with root package name */
    private Object f9871a;

    /* renamed from: b, reason: collision with root package name */
    private int f9872b = 1;

    /* renamed from: c, reason: collision with root package name */
    private final g f9873c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class NullReferenceException extends RuntimeException {
        public NullReferenceException() {
            super("Null shared reference");
        }
    }

    public SharedReference(Object obj, g gVar, boolean z6) {
        this.f9871a = AbstractC1825k.g(obj);
        this.f9873c = gVar;
        if (z6) {
            a(obj);
        }
    }

    private static void a(Object obj) {
        Map map = f9870d;
        synchronized (map) {
            try {
                Integer num = (Integer) map.get(obj);
                if (num == null) {
                    map.put(obj, 1);
                } else {
                    map.put(obj, Integer.valueOf(num.intValue() + 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized int c() {
        int i6;
        e();
        AbstractC1825k.b(Boolean.valueOf(this.f9872b > 0));
        i6 = this.f9872b - 1;
        this.f9872b = i6;
        return i6;
    }

    private void e() {
        if (!h(this)) {
            throw new NullReferenceException();
        }
    }

    public static boolean h(SharedReference sharedReference) {
        return sharedReference != null && sharedReference.g();
    }

    private static void i(Object obj) {
        Map map = f9870d;
        synchronized (map) {
            try {
                Integer num = (Integer) map.get(obj);
                if (num == null) {
                    AbstractC1855a.N("SharedReference", "No entry in sLiveObjects for value of type %s", obj.getClass());
                } else if (num.intValue() == 1) {
                    map.remove(obj);
                } else {
                    map.put(obj, Integer.valueOf(num.intValue() - 1));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void b() {
        e();
        this.f9872b++;
    }

    public void d() {
        Object obj;
        if (c() == 0) {
            synchronized (this) {
                obj = this.f9871a;
                this.f9871a = null;
            }
            if (obj != null) {
                g gVar = this.f9873c;
                if (gVar != null) {
                    gVar.release(obj);
                }
                i(obj);
            }
        }
    }

    public synchronized Object f() {
        return this.f9871a;
    }

    public synchronized boolean g() {
        return this.f9872b > 0;
    }
}
