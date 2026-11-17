package G;

import T4.AbstractC0390o;
import T4.E;
import T4.L;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.strictmode.FragmentReuseViolation;
import androidx.fragment.app.strictmode.FragmentTagUsageViolation;
import androidx.fragment.app.strictmode.GetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentRequestCodeUsageViolation;
import androidx.fragment.app.strictmode.GetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetRetainInstanceUsageViolation;
import androidx.fragment.app.strictmode.SetTargetFragmentUsageViolation;
import androidx.fragment.app.strictmode.SetUserVisibleHintViolation;
import androidx.fragment.app.strictmode.Violation;
import androidx.fragment.app.strictmode.WrongFragmentContainerViolation;
import androidx.fragment.app.x;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f1259a = new b();

    /* renamed from: b, reason: collision with root package name */
    private static c f1260b = c.f1271d;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public enum a {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: G.b$b, reason: collision with other inner class name */
    public interface InterfaceC0027b {
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class c {

        /* renamed from: c, reason: collision with root package name */
        public static final a f1270c = new a(null);

        /* renamed from: d, reason: collision with root package name */
        public static final c f1271d = new c(L.b(), null, E.g());

        /* renamed from: a, reason: collision with root package name */
        private final Set f1272a;

        /* renamed from: b, reason: collision with root package name */
        private final Map f1273b;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public c(Set flags, InterfaceC0027b interfaceC0027b, Map allowedViolations) {
            m.f(flags, "flags");
            m.f(allowedViolations, "allowedViolations");
            this.f1272a = flags;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : allowedViolations.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
            }
            this.f1273b = linkedHashMap;
        }

        public final Set a() {
            return this.f1272a;
        }

        public final InterfaceC0027b b() {
            return null;
        }

        public final Map c() {
            return this.f1273b;
        }
    }

    private b() {
    }

    private final c b(Fragment fragment) {
        while (fragment != null) {
            if (fragment.isAdded()) {
                x parentFragmentManager = fragment.getParentFragmentManager();
                m.e(parentFragmentManager, "declaringFragment.parentFragmentManager");
                if (parentFragmentManager.A0() != null) {
                    c cVarA0 = parentFragmentManager.A0();
                    m.c(cVarA0);
                    return cVarA0;
                }
            }
            fragment = fragment.getParentFragment();
        }
        return f1260b;
    }

    private final void c(c cVar, final Violation violation) {
        Fragment fragmentA = violation.a();
        final String name = fragmentA.getClass().getName();
        if (cVar.a().contains(a.PENALTY_LOG)) {
            Log.d("FragmentStrictMode", "Policy violation in " + name, violation);
        }
        cVar.b();
        if (cVar.a().contains(a.PENALTY_DEATH)) {
            o(fragmentA, new Runnable() { // from class: G.a
                @Override // java.lang.Runnable
                public final void run() {
                    b.d(name, violation);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(String str, Violation violation) {
        m.f(violation, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, violation);
        throw violation;
    }

    private final void e(Violation violation) {
        if (x.H0(3)) {
            Log.d("FragmentManager", "StrictMode violation in " + violation.a().getClass().getName(), violation);
        }
    }

    public static final void f(Fragment fragment, String previousFragmentId) {
        m.f(fragment, "fragment");
        m.f(previousFragmentId, "previousFragmentId");
        FragmentReuseViolation fragmentReuseViolation = new FragmentReuseViolation(fragment, previousFragmentId);
        b bVar = f1259a;
        bVar.e(fragmentReuseViolation);
        c cVarB = bVar.b(fragment);
        if (cVarB.a().contains(a.DETECT_FRAGMENT_REUSE) && bVar.p(cVarB, fragment.getClass(), fragmentReuseViolation.getClass())) {
            bVar.c(cVarB, fragmentReuseViolation);
        }
    }

    public static final void g(Fragment fragment, ViewGroup viewGroup) {
        m.f(fragment, "fragment");
        FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(fragment, viewGroup);
        b bVar = f1259a;
        bVar.e(fragmentTagUsageViolation);
        c cVarB = bVar.b(fragment);
        if (cVarB.a().contains(a.DETECT_FRAGMENT_TAG_USAGE) && bVar.p(cVarB, fragment.getClass(), fragmentTagUsageViolation.getClass())) {
            bVar.c(cVarB, fragmentTagUsageViolation);
        }
    }

    public static final void h(Fragment fragment) {
        m.f(fragment, "fragment");
        GetRetainInstanceUsageViolation getRetainInstanceUsageViolation = new GetRetainInstanceUsageViolation(fragment);
        b bVar = f1259a;
        bVar.e(getRetainInstanceUsageViolation);
        c cVarB = bVar.b(fragment);
        if (cVarB.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && bVar.p(cVarB, fragment.getClass(), getRetainInstanceUsageViolation.getClass())) {
            bVar.c(cVarB, getRetainInstanceUsageViolation);
        }
    }

    public static final void i(Fragment fragment) {
        m.f(fragment, "fragment");
        GetTargetFragmentRequestCodeUsageViolation getTargetFragmentRequestCodeUsageViolation = new GetTargetFragmentRequestCodeUsageViolation(fragment);
        b bVar = f1259a;
        bVar.e(getTargetFragmentRequestCodeUsageViolation);
        c cVarB = bVar.b(fragment);
        if (cVarB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && bVar.p(cVarB, fragment.getClass(), getTargetFragmentRequestCodeUsageViolation.getClass())) {
            bVar.c(cVarB, getTargetFragmentRequestCodeUsageViolation);
        }
    }

    public static final void j(Fragment fragment) {
        m.f(fragment, "fragment");
        GetTargetFragmentUsageViolation getTargetFragmentUsageViolation = new GetTargetFragmentUsageViolation(fragment);
        b bVar = f1259a;
        bVar.e(getTargetFragmentUsageViolation);
        c cVarB = bVar.b(fragment);
        if (cVarB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && bVar.p(cVarB, fragment.getClass(), getTargetFragmentUsageViolation.getClass())) {
            bVar.c(cVarB, getTargetFragmentUsageViolation);
        }
    }

    public static final void k(Fragment fragment) {
        m.f(fragment, "fragment");
        SetRetainInstanceUsageViolation setRetainInstanceUsageViolation = new SetRetainInstanceUsageViolation(fragment);
        b bVar = f1259a;
        bVar.e(setRetainInstanceUsageViolation);
        c cVarB = bVar.b(fragment);
        if (cVarB.a().contains(a.DETECT_RETAIN_INSTANCE_USAGE) && bVar.p(cVarB, fragment.getClass(), setRetainInstanceUsageViolation.getClass())) {
            bVar.c(cVarB, setRetainInstanceUsageViolation);
        }
    }

    public static final void l(Fragment violatingFragment, Fragment targetFragment, int i6) {
        m.f(violatingFragment, "violatingFragment");
        m.f(targetFragment, "targetFragment");
        SetTargetFragmentUsageViolation setTargetFragmentUsageViolation = new SetTargetFragmentUsageViolation(violatingFragment, targetFragment, i6);
        b bVar = f1259a;
        bVar.e(setTargetFragmentUsageViolation);
        c cVarB = bVar.b(violatingFragment);
        if (cVarB.a().contains(a.DETECT_TARGET_FRAGMENT_USAGE) && bVar.p(cVarB, violatingFragment.getClass(), setTargetFragmentUsageViolation.getClass())) {
            bVar.c(cVarB, setTargetFragmentUsageViolation);
        }
    }

    public static final void m(Fragment fragment, boolean z6) {
        m.f(fragment, "fragment");
        SetUserVisibleHintViolation setUserVisibleHintViolation = new SetUserVisibleHintViolation(fragment, z6);
        b bVar = f1259a;
        bVar.e(setUserVisibleHintViolation);
        c cVarB = bVar.b(fragment);
        if (cVarB.a().contains(a.DETECT_SET_USER_VISIBLE_HINT) && bVar.p(cVarB, fragment.getClass(), setUserVisibleHintViolation.getClass())) {
            bVar.c(cVarB, setUserVisibleHintViolation);
        }
    }

    public static final void n(Fragment fragment, ViewGroup container) {
        m.f(fragment, "fragment");
        m.f(container, "container");
        WrongFragmentContainerViolation wrongFragmentContainerViolation = new WrongFragmentContainerViolation(fragment, container);
        b bVar = f1259a;
        bVar.e(wrongFragmentContainerViolation);
        c cVarB = bVar.b(fragment);
        if (cVarB.a().contains(a.DETECT_WRONG_FRAGMENT_CONTAINER) && bVar.p(cVarB, fragment.getClass(), wrongFragmentContainerViolation.getClass())) {
            bVar.c(cVarB, wrongFragmentContainerViolation);
        }
    }

    private final void o(Fragment fragment, Runnable runnable) {
        if (!fragment.isAdded()) {
            runnable.run();
            return;
        }
        Handler handlerG = fragment.getParentFragmentManager().u0().g();
        m.e(handlerG, "fragment.parentFragmentManager.host.handler");
        if (m.b(handlerG.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerG.post(runnable);
        }
    }

    private final boolean p(c cVar, Class cls, Class cls2) {
        Set set = (Set) cVar.c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (m.b(cls2.getSuperclass(), Violation.class) || !AbstractC0390o.H(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
