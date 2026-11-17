package q2;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: q2.r, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1847r {
    public static Object a(Class cls, String str, AbstractC1846q... abstractC1846qArr) {
        return b(cls, "isIsolated", null, false, abstractC1846qArr);
    }

    private static Object b(Class cls, String str, Object obj, boolean z6, AbstractC1846q... abstractC1846qArr) {
        int length = abstractC1846qArr.length;
        Class<?>[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        Object obj2 = null;
        if (abstractC1846qArr.length <= 0) {
            return cls.getDeclaredMethod(str, clsArr).invoke(null, objArr);
        }
        AbstractC1846q abstractC1846q = abstractC1846qArr[0];
        obj2.getClass();
        throw null;
    }
}
