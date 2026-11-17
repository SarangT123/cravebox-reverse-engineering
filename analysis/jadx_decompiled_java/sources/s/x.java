package s;

import android.os.Build;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    private final Object f17238a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a extends AccessibilityNodeProvider {

        /* renamed from: a, reason: collision with root package name */
        final x f17239a;

        a(x xVar) {
            this.f17239a = xVar;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo createAccessibilityNodeInfo(int i6) {
            w wVarB = this.f17239a.b(i6);
            if (wVarB == null) {
                return null;
            }
            return wVarB.Q0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public List findAccessibilityNodeInfosByText(String str, int i6) {
            List listC = this.f17239a.c(str, i6);
            if (listC == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            int size = listC.size();
            for (int i7 = 0; i7 < size; i7++) {
                arrayList.add(((w) listC.get(i7)).Q0());
            }
            return arrayList;
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public AccessibilityNodeInfo findFocus(int i6) {
            w wVarD = this.f17239a.d(i6);
            if (wVarD == null) {
                return null;
            }
            return wVarD.Q0();
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public boolean performAction(int i6, int i7, Bundle bundle) {
            return this.f17239a.f(i6, i7, bundle);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b extends a {
        b(x xVar) {
            super(xVar);
        }

        @Override // android.view.accessibility.AccessibilityNodeProvider
        public void addExtraDataToAccessibilityNodeInfo(int i6, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
            this.f17239a.a(i6, w.R0(accessibilityNodeInfo), str, bundle);
        }
    }

    public x() {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f17238a = new b(this);
        } else {
            this.f17238a = new a(this);
        }
    }

    public w b(int i6) {
        return null;
    }

    public List c(String str, int i6) {
        return null;
    }

    public w d(int i6) {
        return null;
    }

    public Object e() {
        return this.f17238a;
    }

    public boolean f(int i6, int i7, Bundle bundle) {
        return false;
    }

    public x(Object obj) {
        this.f17238a = obj;
    }

    public void a(int i6, w wVar, String str, Bundle bundle) {
    }
}
