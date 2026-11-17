package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.AbstractC0631g;
import androidx.lifecycle.InterfaceC0634j;
import androidx.lifecycle.l;
import c.AbstractC0697a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class ActivityResultRegistry {

    /* renamed from: a, reason: collision with root package name */
    private Random f6624a = new Random();

    /* renamed from: b, reason: collision with root package name */
    private final Map f6625b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    final Map f6626c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    private final Map f6627d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    ArrayList f6628e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    final transient Map f6629f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    final Map f6630g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    final Bundle f6631h = new Bundle();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a extends androidx.activity.result.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6636a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC0697a f6637b;

        a(String str, AbstractC0697a abstractC0697a) {
            this.f6636a = str;
            this.f6637b = abstractC0697a;
        }

        @Override // androidx.activity.result.c
        public void b(Object obj, androidx.core.app.c cVar) throws Exception {
            Integer num = (Integer) ActivityResultRegistry.this.f6626c.get(this.f6636a);
            if (num != null) {
                ActivityResultRegistry.this.f6628e.add(this.f6636a);
                try {
                    ActivityResultRegistry.this.f(num.intValue(), this.f6637b, obj, cVar);
                    return;
                } catch (Exception e6) {
                    ActivityResultRegistry.this.f6628e.remove(this.f6636a);
                    throw e6;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f6637b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // androidx.activity.result.c
        public void c() {
            ActivityResultRegistry.this.l(this.f6636a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class b extends androidx.activity.result.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f6639a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractC0697a f6640b;

        b(String str, AbstractC0697a abstractC0697a) {
            this.f6639a = str;
            this.f6640b = abstractC0697a;
        }

        @Override // androidx.activity.result.c
        public void b(Object obj, androidx.core.app.c cVar) throws Exception {
            Integer num = (Integer) ActivityResultRegistry.this.f6626c.get(this.f6639a);
            if (num != null) {
                ActivityResultRegistry.this.f6628e.add(this.f6639a);
                try {
                    ActivityResultRegistry.this.f(num.intValue(), this.f6640b, obj, cVar);
                    return;
                } catch (Exception e6) {
                    ActivityResultRegistry.this.f6628e.remove(this.f6639a);
                    throw e6;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f6640b + " and input " + obj + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // androidx.activity.result.c
        public void c() {
            ActivityResultRegistry.this.l(this.f6639a);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class c {

        /* renamed from: a, reason: collision with root package name */
        final androidx.activity.result.b f6642a;

        /* renamed from: b, reason: collision with root package name */
        final AbstractC0697a f6643b;

        c(androidx.activity.result.b bVar, AbstractC0697a abstractC0697a) {
            this.f6642a = bVar;
            this.f6643b = abstractC0697a;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class d {

        /* renamed from: a, reason: collision with root package name */
        final AbstractC0631g f6644a;

        /* renamed from: b, reason: collision with root package name */
        private final ArrayList f6645b = new ArrayList();

        d(AbstractC0631g abstractC0631g) {
            this.f6644a = abstractC0631g;
        }

        void a(InterfaceC0634j interfaceC0634j) {
            this.f6644a.a(interfaceC0634j);
            this.f6645b.add(interfaceC0634j);
        }

        void b() {
            ArrayList arrayList = this.f6645b;
            int size = arrayList.size();
            int i6 = 0;
            while (i6 < size) {
                Object obj = arrayList.get(i6);
                i6++;
                this.f6644a.c((InterfaceC0634j) obj);
            }
            this.f6645b.clear();
        }
    }

    private void a(int i6, String str) {
        this.f6625b.put(Integer.valueOf(i6), str);
        this.f6626c.put(str, Integer.valueOf(i6));
    }

    private void d(String str, int i6, Intent intent, c cVar) {
        if (cVar == null || cVar.f6642a == null || !this.f6628e.contains(str)) {
            this.f6630g.remove(str);
            this.f6631h.putParcelable(str, new androidx.activity.result.a(i6, intent));
        } else {
            cVar.f6642a.a(cVar.f6643b.c(i6, intent));
            this.f6628e.remove(str);
        }
    }

    private int e() {
        int iNextInt = this.f6624a.nextInt(2147418112);
        while (true) {
            int i6 = iNextInt + 65536;
            if (!this.f6625b.containsKey(Integer.valueOf(i6))) {
                return i6;
            }
            iNextInt = this.f6624a.nextInt(2147418112);
        }
    }

    private void k(String str) {
        if (((Integer) this.f6626c.get(str)) != null) {
            return;
        }
        a(e(), str);
    }

    public final boolean b(int i6, int i7, Intent intent) {
        String str = (String) this.f6625b.get(Integer.valueOf(i6));
        if (str == null) {
            return false;
        }
        d(str, i7, intent, (c) this.f6629f.get(str));
        return true;
    }

    public final boolean c(int i6, Object obj) {
        androidx.activity.result.b bVar;
        String str = (String) this.f6625b.get(Integer.valueOf(i6));
        if (str == null) {
            return false;
        }
        c cVar = (c) this.f6629f.get(str);
        if (cVar == null || (bVar = cVar.f6642a) == null) {
            this.f6631h.remove(str);
            this.f6630g.put(str, obj);
            return true;
        }
        if (!this.f6628e.remove(str)) {
            return true;
        }
        bVar.a(obj);
        return true;
    }

    public abstract void f(int i6, AbstractC0697a abstractC0697a, Object obj, androidx.core.app.c cVar);

    public final void g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.f6628e = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.f6624a = (Random) bundle.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
        this.f6631h.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
        for (int i6 = 0; i6 < stringArrayList.size(); i6++) {
            String str = stringArrayList.get(i6);
            if (this.f6626c.containsKey(str)) {
                Integer num = (Integer) this.f6626c.remove(str);
                if (!this.f6631h.containsKey(str)) {
                    this.f6625b.remove(num);
                }
            }
            a(integerArrayList.get(i6).intValue(), stringArrayList.get(i6));
        }
    }

    public final void h(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f6626c.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f6626c.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f6628e));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f6631h.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", this.f6624a);
    }

    public final androidx.activity.result.c i(final String str, l lVar, final AbstractC0697a abstractC0697a, final androidx.activity.result.b bVar) {
        AbstractC0631g lifecycle = lVar.getLifecycle();
        if (lifecycle.b().i(AbstractC0631g.b.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + lVar + " is attempting to register while current state is " + lifecycle.b() + ". LifecycleOwners must call register before they are STARTED.");
        }
        k(str);
        d dVar = (d) this.f6627d.get(str);
        if (dVar == null) {
            dVar = new d(lifecycle);
        }
        dVar.a(new InterfaceC0634j() { // from class: androidx.activity.result.ActivityResultRegistry.1
            @Override // androidx.lifecycle.InterfaceC0634j
            public void c(l lVar2, AbstractC0631g.a aVar) {
                if (!AbstractC0631g.a.ON_START.equals(aVar)) {
                    if (AbstractC0631g.a.ON_STOP.equals(aVar)) {
                        ActivityResultRegistry.this.f6629f.remove(str);
                        return;
                    } else {
                        if (AbstractC0631g.a.ON_DESTROY.equals(aVar)) {
                            ActivityResultRegistry.this.l(str);
                            return;
                        }
                        return;
                    }
                }
                ActivityResultRegistry.this.f6629f.put(str, new c(bVar, abstractC0697a));
                if (ActivityResultRegistry.this.f6630g.containsKey(str)) {
                    Object obj = ActivityResultRegistry.this.f6630g.get(str);
                    ActivityResultRegistry.this.f6630g.remove(str);
                    bVar.a(obj);
                }
                androidx.activity.result.a aVar2 = (androidx.activity.result.a) ActivityResultRegistry.this.f6631h.getParcelable(str);
                if (aVar2 != null) {
                    ActivityResultRegistry.this.f6631h.remove(str);
                    bVar.a(abstractC0697a.c(aVar2.b(), aVar2.a()));
                }
            }
        });
        this.f6627d.put(str, dVar);
        return new a(str, abstractC0697a);
    }

    public final androidx.activity.result.c j(String str, AbstractC0697a abstractC0697a, androidx.activity.result.b bVar) {
        k(str);
        this.f6629f.put(str, new c(bVar, abstractC0697a));
        if (this.f6630g.containsKey(str)) {
            Object obj = this.f6630g.get(str);
            this.f6630g.remove(str);
            bVar.a(obj);
        }
        androidx.activity.result.a aVar = (androidx.activity.result.a) this.f6631h.getParcelable(str);
        if (aVar != null) {
            this.f6631h.remove(str);
            bVar.a(abstractC0697a.c(aVar.b(), aVar.a()));
        }
        return new b(str, abstractC0697a);
    }

    final void l(String str) {
        Integer num;
        if (!this.f6628e.contains(str) && (num = (Integer) this.f6626c.remove(str)) != null) {
            this.f6625b.remove(num);
        }
        this.f6629f.remove(str);
        if (this.f6630g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f6630g.get(str));
            this.f6630g.remove(str);
        }
        if (this.f6631h.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f6631h.getParcelable(str));
            this.f6631h.remove(str);
        }
        d dVar = (d) this.f6627d.get(str);
        if (dVar != null) {
            dVar.b();
            this.f6627d.remove(str);
        }
    }
}
