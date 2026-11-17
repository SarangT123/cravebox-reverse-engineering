package s;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.microsoft.codepush.react.CodePushConstants;
import java.lang.ref.WeakReference;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import s.z;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class w {

    /* renamed from: d, reason: collision with root package name */
    private static int f17184d;

    /* renamed from: a, reason: collision with root package name */
    private final AccessibilityNodeInfo f17185a;

    /* renamed from: b, reason: collision with root package name */
    public int f17186b = -1;

    /* renamed from: c, reason: collision with root package name */
    private int f17187c = -1;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class a {

        /* renamed from: A, reason: collision with root package name */
        public static final a f17188A;

        /* renamed from: B, reason: collision with root package name */
        public static final a f17189B;

        /* renamed from: C, reason: collision with root package name */
        public static final a f17190C;

        /* renamed from: D, reason: collision with root package name */
        public static final a f17191D;

        /* renamed from: E, reason: collision with root package name */
        public static final a f17192E;

        /* renamed from: F, reason: collision with root package name */
        public static final a f17193F;

        /* renamed from: G, reason: collision with root package name */
        public static final a f17194G;

        /* renamed from: H, reason: collision with root package name */
        public static final a f17195H;

        /* renamed from: I, reason: collision with root package name */
        public static final a f17196I;

        /* renamed from: J, reason: collision with root package name */
        public static final a f17197J;

        /* renamed from: K, reason: collision with root package name */
        public static final a f17198K;

        /* renamed from: L, reason: collision with root package name */
        public static final a f17199L;

        /* renamed from: M, reason: collision with root package name */
        public static final a f17200M;

        /* renamed from: N, reason: collision with root package name */
        public static final a f17201N;

        /* renamed from: O, reason: collision with root package name */
        public static final a f17202O;

        /* renamed from: P, reason: collision with root package name */
        public static final a f17203P;

        /* renamed from: Q, reason: collision with root package name */
        public static final a f17204Q;

        /* renamed from: R, reason: collision with root package name */
        public static final a f17205R;

        /* renamed from: S, reason: collision with root package name */
        public static final a f17206S;

        /* renamed from: T, reason: collision with root package name */
        public static final a f17207T;

        /* renamed from: U, reason: collision with root package name */
        public static final a f17208U;

        /* renamed from: d, reason: collision with root package name */
        public static final a f17209d = new a(1, null);

        /* renamed from: e, reason: collision with root package name */
        public static final a f17210e = new a(2, null);

        /* renamed from: f, reason: collision with root package name */
        public static final a f17211f = new a(4, null);

        /* renamed from: g, reason: collision with root package name */
        public static final a f17212g = new a(8, null);

        /* renamed from: h, reason: collision with root package name */
        public static final a f17213h = new a(16, null);

        /* renamed from: i, reason: collision with root package name */
        public static final a f17214i = new a(32, null);

        /* renamed from: j, reason: collision with root package name */
        public static final a f17215j = new a(64, null);

        /* renamed from: k, reason: collision with root package name */
        public static final a f17216k = new a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, null);

        /* renamed from: l, reason: collision with root package name */
        public static final a f17217l = new a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER, null, z.b.class);

        /* renamed from: m, reason: collision with root package name */
        public static final a f17218m = new a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING, null, z.b.class);

        /* renamed from: n, reason: collision with root package name */
        public static final a f17219n = new a(IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET, null, z.c.class);

        /* renamed from: o, reason: collision with root package name */
        public static final a f17220o = new a(2048, null, z.c.class);

        /* renamed from: p, reason: collision with root package name */
        public static final a f17221p = new a(4096, null);

        /* renamed from: q, reason: collision with root package name */
        public static final a f17222q = new a(8192, null);

        /* renamed from: r, reason: collision with root package name */
        public static final a f17223r = new a(16384, null);

        /* renamed from: s, reason: collision with root package name */
        public static final a f17224s = new a(32768, null);

        /* renamed from: t, reason: collision with root package name */
        public static final a f17225t = new a(65536, null);

        /* renamed from: u, reason: collision with root package name */
        public static final a f17226u = new a(131072, null, z.g.class);

        /* renamed from: v, reason: collision with root package name */
        public static final a f17227v = new a(CodePushConstants.DOWNLOAD_BUFFER_SIZE, null);

        /* renamed from: w, reason: collision with root package name */
        public static final a f17228w = new a(524288, null);

        /* renamed from: x, reason: collision with root package name */
        public static final a f17229x = new a(1048576, null);

        /* renamed from: y, reason: collision with root package name */
        public static final a f17230y = new a(2097152, null, z.h.class);

        /* renamed from: z, reason: collision with root package name */
        public static final a f17231z;

        /* renamed from: a, reason: collision with root package name */
        final Object f17232a;

        /* renamed from: b, reason: collision with root package name */
        private final int f17233b;

        /* renamed from: c, reason: collision with root package name */
        private final Class f17234c;

        static {
            int i6 = Build.VERSION.SDK_INT;
            f17231z = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            f17188A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, z.e.class);
            f17189B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            f17190C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            f17191D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            f17192E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            f17193F = new a(i6 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
            f17194G = new a(i6 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
            f17195H = new a(i6 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
            f17196I = new a(i6 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
            f17197J = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            f17198K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, z.f.class);
            f17199L = new a(i6 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, z.d.class);
            f17200M = new a(i6 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
            f17201N = new a(i6 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
            f17202O = new a(i6 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            f17203P = new a(i6 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            f17204Q = new a(i6 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            f17205R = new a(i6 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            f17206S = new a(i6 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            f17207T = new a(i6 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            f17208U = new a(i6 >= 34 ? d.a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i6, CharSequence charSequence) {
            this(null, i6, charSequence, null, null);
        }

        public int a() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f17232a).getId();
        }

        public CharSequence b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f17232a).getLabel();
        }

        public boolean c(View view, Bundle bundle) {
            return false;
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f17232a;
            return obj2 == null ? aVar.f17232a == null : obj2.equals(aVar.f17232a);
        }

        public int hashCode() {
            Object obj = this.f17232a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("AccessibilityActionCompat: ");
            String strJ = w.j(this.f17233b);
            if (strJ.equals("ACTION_UNKNOWN") && b() != null) {
                strJ = b().toString();
            }
            sb.append(strJ);
            return sb.toString();
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i6, CharSequence charSequence, Class cls) {
            this(null, i6, charSequence, null, cls);
        }

        a(Object obj, int i6, CharSequence charSequence, z zVar, Class cls) {
            this.f17233b = i6;
            if (obj == null) {
                this.f17232a = new AccessibilityNodeInfo.AccessibilityAction(i6, charSequence);
            } else {
                this.f17232a = obj;
            }
            this.f17234c = cls;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class b {
        public static Object a(int i6, float f6, float f7, float f8) {
            return new AccessibilityNodeInfo.RangeInfo(i6, f6, f7, f8);
        }

        public static CharSequence b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        public static void c(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class c {
        public static f a(boolean z6, int i6, int i7, int i8, int i9, boolean z7, String str, String str2) {
            return new f(new AccessibilityNodeInfo.CollectionItemInfo.Builder().setHeading(z6).setColumnIndex(i6).setRowIndex(i7).setColumnSpan(i8).setRowSpan(i9).setSelected(z7).setRowTitle(str).setColumnTitle(str2).build());
        }

        public static w b(AccessibilityNodeInfo accessibilityNodeInfo, int i6, int i7) {
            return w.S0(accessibilityNodeInfo.getChild(i6, i7));
        }

        public static String c(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getColumnTitle();
        }

        public static String d(Object obj) {
            return ((AccessibilityNodeInfo.CollectionItemInfo) obj).getRowTitle();
        }

        public static AccessibilityNodeInfo.ExtraRenderingInfo e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExtraRenderingInfo();
        }

        public static w f(AccessibilityNodeInfo accessibilityNodeInfo, int i6) {
            return w.S0(accessibilityNodeInfo.getParent(i6));
        }

        public static String g(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        public static boolean h(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }

        public static void i(AccessibilityNodeInfo accessibilityNodeInfo, boolean z6) {
            accessibilityNodeInfo.setTextSelectable(z6);
        }

        public static void j(AccessibilityNodeInfo accessibilityNodeInfo, String str) {
            accessibilityNodeInfo.setUniqueId(str);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class d {
        public static AccessibilityNodeInfo.AccessibilityAction a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        public static void b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        public static CharSequence c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        public static long d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getMinDurationBetweenContentChanges().toMillis();
        }

        public static boolean e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.hasRequestInitialAccessibilityFocus();
        }

        public static boolean f(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }

        public static void g(AccessibilityNodeInfo accessibilityNodeInfo, boolean z6) {
            accessibilityNodeInfo.setAccessibilityDataSensitive(z6);
        }

        public static void h(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.setBoundsInWindow(rect);
        }

        public static void i(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setContainerTitle(charSequence);
        }

        public static void j(AccessibilityNodeInfo accessibilityNodeInfo, long j6) {
            accessibilityNodeInfo.setMinDurationBetweenContentChanges(Duration.ofMillis(j6));
        }

        public static void k(AccessibilityNodeInfo accessibilityNodeInfo, View view, boolean z6) {
            accessibilityNodeInfo.setQueryFromAppProcessEnabled(view, z6);
        }

        public static void l(AccessibilityNodeInfo accessibilityNodeInfo, boolean z6) {
            accessibilityNodeInfo.setRequestInitialAccessibilityFocus(z6);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        final Object f17235a;

        e(Object obj) {
            this.f17235a = obj;
        }

        public static e a(int i6, int i7, boolean z6) {
            return new e(AccessibilityNodeInfo.CollectionInfo.obtain(i6, i7, z6));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class f {

        /* renamed from: a, reason: collision with root package name */
        final Object f17236a;

        f(Object obj) {
            this.f17236a = obj;
        }

        public static f a(int i6, int i7, int i8, int i9, boolean z6) {
            return new f(AccessibilityNodeInfo.CollectionItemInfo.obtain(i6, i7, i8, i9, z6));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static class g {

        /* renamed from: a, reason: collision with root package name */
        final Object f17237a;

        g(Object obj) {
            this.f17237a = obj;
        }

        public static g d(int i6, float f6, float f7, float f8) {
            return new g(AccessibilityNodeInfo.RangeInfo.obtain(i6, f6, f7, f8));
        }

        public float a() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f17237a).getCurrent();
        }

        public float b() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f17237a).getMax();
        }

        public float c() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f17237a).getMin();
        }
    }

    public w(Object obj) {
        this.f17185a = (AccessibilityNodeInfo) obj;
    }

    private SparseArray C(View view) {
        return (SparseArray) view.getTag(n.c.f16549I);
    }

    private boolean I() {
        return !h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    private int J(ClickableSpan clickableSpan, SparseArray sparseArray) {
        if (sparseArray != null) {
            for (int i6 = 0; i6 < sparseArray.size(); i6++) {
                if (clickableSpan.equals((ClickableSpan) ((WeakReference) sparseArray.valueAt(i6)).get())) {
                    return sparseArray.keyAt(i6);
                }
            }
        }
        int i7 = f17184d;
        f17184d = i7 + 1;
        return i7;
    }

    public static w R0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new w(accessibilityNodeInfo);
    }

    static w S0(Object obj) {
        if (obj != null) {
            return new w(obj);
        }
        return null;
    }

    public static w c0() {
        return R0(AccessibilityNodeInfo.obtain());
    }

    public static w d0(View view) {
        return R0(AccessibilityNodeInfo.obtain(view));
    }

    private void e(ClickableSpan clickableSpan, Spanned spanned, int i6) {
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").add(Integer.valueOf(spanned.getSpanStart(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY").add(Integer.valueOf(spanned.getSpanEnd(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY").add(Integer.valueOf(spanned.getSpanFlags(clickableSpan)));
        h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY").add(Integer.valueOf(i6));
    }

    public static w e0(w wVar) {
        return R0(AccessibilityNodeInfo.obtain(wVar.f17185a));
    }

    private void g() {
        this.f17185a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        this.f17185a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        this.f17185a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        this.f17185a.getExtras().remove("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
    }

    private List h(String str) {
        ArrayList<Integer> integerArrayList = this.f17185a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f17185a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    private void i0(View view) {
        SparseArray sparseArrayC = C(view);
        if (sparseArrayC != null) {
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < sparseArrayC.size(); i6++) {
                if (((WeakReference) sparseArrayC.valueAt(i6)).get() == null) {
                    arrayList.add(Integer.valueOf(i6));
                }
            }
            for (int i7 = 0; i7 < arrayList.size(); i7++) {
                sparseArrayC.remove(((Integer) arrayList.get(i7)).intValue());
            }
        }
    }

    static String j(int i6) {
        if (i6 == 1) {
            return "ACTION_FOCUS";
        }
        if (i6 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i6) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                return "ACTION_LONG_CLICK";
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT /* 128 */:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_EVENT_EMITTER /* 256 */:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PADDING /* 512 */:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_OVERFLOW_INSET /* 1024 */:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case 16384:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case CodePushConstants.DOWNLOAD_BUFFER_SIZE /* 262144 */:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i6) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i6) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i6) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    private void k0(int i6, boolean z6) {
        Bundle bundleW = w();
        if (bundleW != null) {
            int i7 = bundleW.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (~i6);
            if (!z6) {
                i6 = 0;
            }
            bundleW.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", i6 | i7);
        }
    }

    private boolean l(int i6) {
        Bundle bundleW = w();
        return bundleW != null && (bundleW.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i6) == i6;
    }

    public static ClickableSpan[] r(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    private SparseArray z(View view) {
        SparseArray sparseArrayC = C(view);
        if (sparseArrayC != null) {
            return sparseArrayC;
        }
        SparseArray sparseArray = new SparseArray();
        view.setTag(n.c.f16549I, sparseArray);
        return sparseArray;
    }

    public CharSequence A() {
        return this.f17185a.getPackageName();
    }

    public void A0(CharSequence charSequence) {
        this.f17185a.setPackageName(charSequence);
    }

    public g B() {
        AccessibilityNodeInfo.RangeInfo rangeInfo = this.f17185a.getRangeInfo();
        if (rangeInfo != null) {
            return new g(rangeInfo);
        }
        return null;
    }

    public void B0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f17185a.setPaneTitle(charSequence);
        } else {
            this.f17185a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
        }
    }

    public void C0(View view) {
        this.f17186b = -1;
        this.f17185a.setParent(view);
    }

    public CharSequence D() {
        return Build.VERSION.SDK_INT >= 30 ? b.b(this.f17185a) : this.f17185a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    public void D0(View view, int i6) {
        this.f17186b = i6;
        this.f17185a.setParent(view, i6);
    }

    public CharSequence E() {
        if (!I()) {
            return this.f17185a.getText();
        }
        List listH = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List listH2 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List listH3 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List listH4 = h("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f17185a.getText(), 0, this.f17185a.getText().length()));
        for (int i6 = 0; i6 < listH.size(); i6++) {
            spannableString.setSpan(new C1880a(((Integer) listH4.get(i6)).intValue(), this, w().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) listH.get(i6)).intValue(), ((Integer) listH2.get(i6)).intValue(), ((Integer) listH3.get(i6)).intValue());
        }
        return spannableString;
    }

    public void E0(g gVar) {
        this.f17185a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) gVar.f17237a);
    }

    public CharSequence F() {
        return Build.VERSION.SDK_INT >= 28 ? this.f17185a.getTooltipText() : this.f17185a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY");
    }

    public void F0(CharSequence charSequence) {
        this.f17185a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    public String G() {
        return Build.VERSION.SDK_INT >= 33 ? c.g(this.f17185a) : this.f17185a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    public void G0(boolean z6) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f17185a.setScreenReaderFocusable(z6);
        } else {
            k0(1, z6);
        }
    }

    public String H() {
        return this.f17185a.getViewIdResourceName();
    }

    public void H0(boolean z6) {
        this.f17185a.setScrollable(z6);
    }

    public void I0(boolean z6) {
        this.f17185a.setSelected(z6);
    }

    public void J0(View view) {
        this.f17187c = -1;
        this.f17185a.setSource(view);
    }

    public boolean K() {
        return Build.VERSION.SDK_INT >= 34 ? d.f(this.f17185a) : l(64);
    }

    public void K0(View view, int i6) {
        this.f17187c = i6;
        this.f17185a.setSource(view, i6);
    }

    public boolean L() {
        return this.f17185a.isAccessibilityFocused();
    }

    public void L0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.c(this.f17185a, charSequence);
        } else {
            this.f17185a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    public boolean M() {
        return this.f17185a.isCheckable();
    }

    public void M0(CharSequence charSequence) {
        this.f17185a.setText(charSequence);
    }

    public boolean N() {
        return this.f17185a.isChecked();
    }

    public void N0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f17185a.setTooltipText(charSequence);
        } else {
            this.f17185a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.TOOLTIP_TEXT_KEY", charSequence);
        }
    }

    public boolean O() {
        return this.f17185a.isClickable();
    }

    public void O0(String str) {
        this.f17185a.setViewIdResourceName(str);
    }

    public boolean P() {
        return this.f17185a.isContextClickable();
    }

    public void P0(boolean z6) {
        this.f17185a.setVisibleToUser(z6);
    }

    public boolean Q() {
        return this.f17185a.isEnabled();
    }

    public AccessibilityNodeInfo Q0() {
        return this.f17185a;
    }

    public boolean R() {
        return this.f17185a.isFocusable();
    }

    public boolean S() {
        return this.f17185a.isFocused();
    }

    public boolean T() {
        return l(67108864);
    }

    public boolean U() {
        return this.f17185a.isImportantForAccessibility();
    }

    public boolean V() {
        return this.f17185a.isLongClickable();
    }

    public boolean W() {
        return this.f17185a.isPassword();
    }

    public boolean X() {
        return Build.VERSION.SDK_INT >= 28 ? this.f17185a.isScreenReaderFocusable() : l(1);
    }

    public boolean Y() {
        return this.f17185a.isScrollable();
    }

    public boolean Z() {
        return this.f17185a.isSelected();
    }

    public void a(int i6) {
        this.f17185a.addAction(i6);
    }

    public boolean a0() {
        return Build.VERSION.SDK_INT >= 33 ? c.h(this.f17185a) : l(8388608);
    }

    public void b(a aVar) {
        this.f17185a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f17232a);
    }

    public boolean b0() {
        return this.f17185a.isVisibleToUser();
    }

    public void c(View view) {
        this.f17185a.addChild(view);
    }

    public void d(View view, int i6) {
        this.f17185a.addChild(view, i6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f17185a;
        if (accessibilityNodeInfo == null) {
            if (wVar.f17185a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(wVar.f17185a)) {
            return false;
        }
        return this.f17187c == wVar.f17187c && this.f17186b == wVar.f17186b;
    }

    public void f(CharSequence charSequence, View view) {
        if (Build.VERSION.SDK_INT < 26) {
            g();
            i0(view);
            ClickableSpan[] clickableSpanArrR = r(charSequence);
            if (clickableSpanArrR == null || clickableSpanArrR.length <= 0) {
                return;
            }
            w().putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY", n.c.f16560a);
            SparseArray sparseArrayZ = z(view);
            for (int i6 = 0; i6 < clickableSpanArrR.length; i6++) {
                int iJ = J(clickableSpanArrR[i6], sparseArrayZ);
                sparseArrayZ.put(iJ, new WeakReference(clickableSpanArrR[i6]));
                e(clickableSpanArrR[i6], (Spanned) charSequence, iJ);
            }
        }
    }

    public boolean f0(int i6, Bundle bundle) {
        return this.f17185a.performAction(i6, bundle);
    }

    public boolean h0(a aVar) {
        return this.f17185a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f17232a);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f17185a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    public List i() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f17185a.getActionList();
        if (actionList == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i6 = 0; i6 < size; i6++) {
            arrayList.add(new a(actionList.get(i6)));
        }
        return arrayList;
    }

    public void j0(boolean z6) {
        this.f17185a.setAccessibilityFocused(z6);
    }

    public int k() {
        return this.f17185a.getActions();
    }

    public void l0(Rect rect) {
        this.f17185a.setBoundsInParent(rect);
    }

    public void m(Rect rect) {
        this.f17185a.getBoundsInParent(rect);
    }

    public void m0(Rect rect) {
        this.f17185a.setBoundsInScreen(rect);
    }

    public void n(Rect rect) {
        this.f17185a.getBoundsInScreen(rect);
    }

    public void n0(boolean z6) {
        this.f17185a.setCheckable(z6);
    }

    public void o(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.b(this.f17185a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f17185a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    public void o0(boolean z6) {
        this.f17185a.setChecked(z6);
    }

    public int p() {
        return this.f17185a.getChildCount();
    }

    public void p0(CharSequence charSequence) {
        this.f17185a.setClassName(charSequence);
    }

    public CharSequence q() {
        return this.f17185a.getClassName();
    }

    public void q0(boolean z6) {
        this.f17185a.setClickable(z6);
    }

    public void r0(Object obj) {
        this.f17185a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((e) obj).f17235a);
    }

    public e s() {
        AccessibilityNodeInfo.CollectionInfo collectionInfo = this.f17185a.getCollectionInfo();
        if (collectionInfo != null) {
            return new e(collectionInfo);
        }
        return null;
    }

    public void s0(Object obj) {
        this.f17185a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((f) obj).f17236a);
    }

    public CharSequence t() {
        return Build.VERSION.SDK_INT >= 34 ? d.c(this.f17185a) : this.f17185a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    public void t0(CharSequence charSequence) {
        this.f17185a.setContentDescription(charSequence);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        Rect rect = new Rect();
        m(rect);
        sb.append("; boundsInParent: " + rect);
        n(rect);
        sb.append("; boundsInScreen: " + rect);
        o(rect);
        sb.append("; boundsInWindow: " + rect);
        sb.append("; packageName: ");
        sb.append(A());
        sb.append("; className: ");
        sb.append(q());
        sb.append("; text: ");
        sb.append(E());
        sb.append("; error: ");
        sb.append(v());
        sb.append("; maxTextLength: ");
        sb.append(y());
        sb.append("; stateDescription: ");
        sb.append(D());
        sb.append("; contentDescription: ");
        sb.append(u());
        sb.append("; tooltipText: ");
        sb.append(F());
        sb.append("; viewIdResName: ");
        sb.append(H());
        sb.append("; uniqueId: ");
        sb.append(G());
        sb.append("; checkable: ");
        sb.append(M());
        sb.append("; checked: ");
        sb.append(N());
        sb.append("; focusable: ");
        sb.append(R());
        sb.append("; focused: ");
        sb.append(S());
        sb.append("; selected: ");
        sb.append(Z());
        sb.append("; clickable: ");
        sb.append(O());
        sb.append("; longClickable: ");
        sb.append(V());
        sb.append("; contextClickable: ");
        sb.append(P());
        sb.append("; enabled: ");
        sb.append(Q());
        sb.append("; password: ");
        sb.append(W());
        sb.append("; scrollable: " + Y());
        sb.append("; containerTitle: ");
        sb.append(t());
        sb.append("; granularScrollingSupported: ");
        sb.append(T());
        sb.append("; importantForAccessibility: ");
        sb.append(U());
        sb.append("; visible: ");
        sb.append(b0());
        sb.append("; isTextSelectable: ");
        sb.append(a0());
        sb.append("; accessibilityDataSensitive: ");
        sb.append(K());
        sb.append("; [");
        List listI = i();
        for (int i6 = 0; i6 < listI.size(); i6++) {
            a aVar = (a) listI.get(i6);
            String strJ = j(aVar.a());
            if (strJ.equals("ACTION_UNKNOWN") && aVar.b() != null) {
                strJ = aVar.b().toString();
            }
            sb.append(strJ);
            if (i6 != listI.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public CharSequence u() {
        return this.f17185a.getContentDescription();
    }

    public void u0(boolean z6) {
        this.f17185a.setEnabled(z6);
    }

    public CharSequence v() {
        return this.f17185a.getError();
    }

    public void v0(boolean z6) {
        this.f17185a.setFocusable(z6);
    }

    public Bundle w() {
        return this.f17185a.getExtras();
    }

    public void w0(boolean z6) {
        this.f17185a.setFocused(z6);
    }

    public CharSequence x() {
        return Build.VERSION.SDK_INT >= 26 ? this.f17185a.getHintText() : this.f17185a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.HINT_TEXT_KEY");
    }

    public void x0(boolean z6) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f17185a.setHeading(z6);
        } else {
            k0(2, z6);
        }
    }

    public int y() {
        return this.f17185a.getMaxTextLength();
    }

    public void y0(View view) {
        this.f17185a.setLabeledBy(view);
    }

    public void z0(boolean z6) {
        this.f17185a.setLongClickable(z6);
    }

    private w(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f17185a = accessibilityNodeInfo;
    }

    public void g0() {
    }
}
