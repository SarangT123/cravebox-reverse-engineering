package T4;

import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class w extends v {
    public static List C(List list) {
        kotlin.jvm.internal.m.f(list, "<this>");
        return new K(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int D(List list, int i6) {
        if (i6 >= 0 && i6 <= q.j(list)) {
            return q.j(list) - i6;
        }
        throw new IndexOutOfBoundsException("Element index " + i6 + " must be in range [" + new j5.c(0, q.j(list)) + "].");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int E(List list, int i6) {
        return q.j(list) - i6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int F(List list, int i6) {
        if (i6 >= 0 && i6 <= list.size()) {
            return list.size() - i6;
        }
        throw new IndexOutOfBoundsException("Position index " + i6 + " must be in range [" + new j5.c(0, list.size()) + "].");
    }
}
