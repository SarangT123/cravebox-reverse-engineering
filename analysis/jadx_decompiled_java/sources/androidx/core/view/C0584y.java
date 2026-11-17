package androidx.core.view;

import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.lifecycle.AbstractC0631g;
import androidx.lifecycle.InterfaceC0634j;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: androidx.core.view.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C0584y {

    /* renamed from: a, reason: collision with root package name */
    private final Runnable f8200a;

    /* renamed from: b, reason: collision with root package name */
    private final CopyOnWriteArrayList f8201b = new CopyOnWriteArrayList();

    /* renamed from: c, reason: collision with root package name */
    private final Map f8202c = new HashMap();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: androidx.core.view.y$a */
    private static class a {

        /* renamed from: a, reason: collision with root package name */
        final AbstractC0631g f8203a;

        /* renamed from: b, reason: collision with root package name */
        private InterfaceC0634j f8204b;

        a(AbstractC0631g abstractC0631g, InterfaceC0634j interfaceC0634j) {
            this.f8203a = abstractC0631g;
            this.f8204b = interfaceC0634j;
            abstractC0631g.a(interfaceC0634j);
        }

        void a() {
            this.f8203a.c(this.f8204b);
            this.f8204b = null;
        }
    }

    public C0584y(Runnable runnable) {
        this.f8200a = runnable;
    }

    public static /* synthetic */ void a(C0584y c0584y, AbstractC0631g.b bVar, A a6, androidx.lifecycle.l lVar, AbstractC0631g.a aVar) {
        c0584y.getClass();
        if (aVar == AbstractC0631g.a.m(bVar)) {
            c0584y.c(a6);
            return;
        }
        if (aVar == AbstractC0631g.a.ON_DESTROY) {
            c0584y.j(a6);
        } else if (aVar == AbstractC0631g.a.i(bVar)) {
            c0584y.f8201b.remove(a6);
            c0584y.f8200a.run();
        }
    }

    public static /* synthetic */ void b(C0584y c0584y, A a6, androidx.lifecycle.l lVar, AbstractC0631g.a aVar) {
        c0584y.getClass();
        if (aVar == AbstractC0631g.a.ON_DESTROY) {
            c0584y.j(a6);
        }
    }

    public void c(A a6) {
        this.f8201b.add(a6);
        this.f8200a.run();
    }

    public void d(final A a6, androidx.lifecycle.l lVar) {
        c(a6);
        AbstractC0631g lifecycle = lVar.getLifecycle();
        a aVar = (a) this.f8202c.remove(a6);
        if (aVar != null) {
            aVar.a();
        }
        this.f8202c.put(a6, new a(lifecycle, new InterfaceC0634j() { // from class: androidx.core.view.x
            @Override // androidx.lifecycle.InterfaceC0634j
            public final void c(androidx.lifecycle.l lVar2, AbstractC0631g.a aVar2) {
                C0584y.b(this.f8198m, a6, lVar2, aVar2);
            }
        }));
    }

    public void e(final A a6, androidx.lifecycle.l lVar, final AbstractC0631g.b bVar) {
        AbstractC0631g lifecycle = lVar.getLifecycle();
        a aVar = (a) this.f8202c.remove(a6);
        if (aVar != null) {
            aVar.a();
        }
        this.f8202c.put(a6, new a(lifecycle, new InterfaceC0634j() { // from class: androidx.core.view.w
            @Override // androidx.lifecycle.InterfaceC0634j
            public final void c(androidx.lifecycle.l lVar2, AbstractC0631g.a aVar2) {
                C0584y.a(this.f8195m, bVar, a6, lVar2, aVar2);
            }
        }));
    }

    public void f(Menu menu, MenuInflater menuInflater) {
        Iterator it = this.f8201b.iterator();
        while (it.hasNext()) {
            ((A) it.next()).c(menu, menuInflater);
        }
    }

    public void g(Menu menu) {
        Iterator it = this.f8201b.iterator();
        while (it.hasNext()) {
            ((A) it.next()).b(menu);
        }
    }

    public boolean h(MenuItem menuItem) {
        Iterator it = this.f8201b.iterator();
        while (it.hasNext()) {
            if (((A) it.next()).a(menuItem)) {
                return true;
            }
        }
        return false;
    }

    public void i(Menu menu) {
        Iterator it = this.f8201b.iterator();
        while (it.hasNext()) {
            ((A) it.next()).d(menu);
        }
    }

    public void j(A a6) {
        this.f8201b.remove(a6);
        a aVar = (a) this.f8202c.remove(a6);
        if (aVar != null) {
            aVar.a();
        }
        this.f8200a.run();
    }
}
