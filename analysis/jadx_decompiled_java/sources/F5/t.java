package F5;

import java.lang.annotation.Annotation;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class t {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f1233a;

        static {
            int[] iArr = new int[E5.a.values().length];
            try {
                iArr[E5.a.f892m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[E5.a.f894o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[E5.a.f893n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f1233a = iArr;
        }
    }

    public static final String a(B5.d dVar, E5.b json) {
        kotlin.jvm.internal.m.f(dVar, "<this>");
        kotlin.jvm.internal.m.f(json, "json");
        for (Annotation annotation : dVar.getAnnotations()) {
            if (annotation instanceof E5.c) {
                return ((E5.c) annotation).discriminator();
            }
        }
        return json.c().e();
    }
}
