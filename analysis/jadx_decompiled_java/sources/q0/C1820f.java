package q0;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q0.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1820f extends ArrayList {
    private C1820f(int i6) {
        super(i6);
    }

    public static C1820f c(List list) {
        return new C1820f(list);
    }

    public static C1820f d(Object... objArr) {
        C1820f c1820f = new C1820f(objArr.length);
        Collections.addAll(c1820f, objArr);
        return c1820f;
    }

    private C1820f(List list) {
        super(list);
    }
}
