package M0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.facebook.drawee.drawable.q;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class c {
    public static Drawable a(Context context, TypedArray typedArray, int i6) {
        int resourceId = typedArray.getResourceId(i6, 0);
        if (resourceId == 0) {
            return null;
        }
        return context.getDrawable(resourceId);
    }

    private static e b(b bVar) {
        if (bVar.s() == null) {
            bVar.J(new e());
        }
        return bVar.s();
    }

    public static q c(TypedArray typedArray, int i6) {
        switch (typedArray.getInt(i6, -2)) {
            case -1:
                return null;
            case 0:
                return q.f9998a;
            case 1:
                return q.f10001d;
            case 2:
                return q.f10002e;
            case 3:
                return q.f10003f;
            case 4:
                return q.f10004g;
            case 5:
                return q.f10005h;
            case 6:
                return q.f10006i;
            case 7:
                return q.f10007j;
            case 8:
                return q.f10008k;
            default:
                throw new RuntimeException("XML attribute not specified!");
        }
    }

    public static b d(Context context, AttributeSet attributeSet) throws Throwable {
        if (k1.b.d()) {
            k1.b.a("GenericDraweeHierarchyBuilder#inflateBuilder");
        }
        b bVarE = e(new b(context.getResources()), context, attributeSet);
        if (k1.b.d()) {
            k1.b.b();
        }
        return bVarE;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01c6 A[PHI: r1 r2 r3
      0x01c6: PHI (r1v18 boolean) = (r1v14 boolean), (r1v20 boolean) binds: [B:131:0x01e4, B:115:0x01c4] A[DONT_GENERATE, DONT_INLINE]
      0x01c6: PHI (r2v13 boolean) = (r2v10 boolean), (r2v15 boolean) binds: [B:131:0x01e4, B:115:0x01c4] A[DONT_GENERATE, DONT_INLINE]
      0x01c6: PHI (r3v9 boolean) = (r3v6 boolean), (r3v11 boolean) binds: [B:131:0x01e4, B:115:0x01c4] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static M0.b e(M0.b r17, android.content.Context r18, android.util.AttributeSet r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: M0.c.e(M0.b, android.content.Context, android.util.AttributeSet):M0.b");
    }
}
