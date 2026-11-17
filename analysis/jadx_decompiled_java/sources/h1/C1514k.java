package h1;

import android.util.SparseArray;
import java.util.LinkedList;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: h1.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1514k {

    /* renamed from: a, reason: collision with root package name */
    protected final SparseArray f15483a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    a f15484b;

    /* renamed from: c, reason: collision with root package name */
    a f15485c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: h1.k$a */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        a f15486a;

        /* renamed from: b, reason: collision with root package name */
        int f15487b;

        /* renamed from: c, reason: collision with root package name */
        LinkedList f15488c;

        /* renamed from: d, reason: collision with root package name */
        a f15489d;

        public String toString() {
            return "LinkedEntry(key: " + this.f15487b + ")";
        }

        private a(a aVar, int i6, LinkedList linkedList, a aVar2) {
            this.f15486a = aVar;
            this.f15487b = i6;
            this.f15488c = linkedList;
            this.f15489d = aVar2;
        }
    }

    private void b(a aVar) {
        if (aVar == null || !aVar.f15488c.isEmpty()) {
            return;
        }
        d(aVar);
        this.f15483a.remove(aVar.f15487b);
    }

    private void c(a aVar) {
        if (this.f15484b == aVar) {
            return;
        }
        d(aVar);
        a aVar2 = this.f15484b;
        if (aVar2 == null) {
            this.f15484b = aVar;
            this.f15485c = aVar;
        } else {
            aVar.f15489d = aVar2;
            aVar2.f15486a = aVar;
            this.f15484b = aVar;
        }
    }

    private synchronized void d(a aVar) {
        try {
            a aVar2 = aVar.f15486a;
            a aVar3 = aVar.f15489d;
            if (aVar2 != null) {
                aVar2.f15489d = aVar3;
            }
            if (aVar3 != null) {
                aVar3.f15486a = aVar2;
            }
            aVar.f15486a = null;
            aVar.f15489d = null;
            if (aVar == this.f15484b) {
                this.f15484b = aVar3;
            }
            if (aVar == this.f15485c) {
                this.f15485c = aVar2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Object a(int i6) {
        a aVar = (a) this.f15483a.get(i6);
        if (aVar == null) {
            return null;
        }
        Object objPollFirst = aVar.f15488c.pollFirst();
        c(aVar);
        return objPollFirst;
    }

    public synchronized void e(int i6, Object obj) {
        try {
            a aVar = (a) this.f15483a.get(i6);
            if (aVar == null) {
                a aVar2 = new a(null, i6, new LinkedList(), null);
                this.f15483a.put(i6, aVar2);
                aVar = aVar2;
            }
            aVar.f15488c.addLast(obj);
            c(aVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized Object f() {
        a aVar = this.f15485c;
        if (aVar == null) {
            return null;
        }
        Object objPollLast = aVar.f15488c.pollLast();
        b(aVar);
        return objPollLast;
    }
}
