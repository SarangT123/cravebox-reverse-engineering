package com.facebook.react.uimanager;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import androidx.core.view.X;
import com.facebook.react.R;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.common.ViewUtil;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.PointerEventHelper;
import com.facebook.react.uimanager.util.ReactFindViewUtil;
import com.facebook.react.views.text.TextAttributeProps;
import com.facebook.react.views.textinput.ReactTextInputShadowNode;
import com.microsoft.codepush.react.CodePushConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;
import p1.AbstractC1798a;
import s.w;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class ReactAccessibilityDelegate extends androidx.customview.widget.a {
    private static final int SEND_EVENT = 1;
    private static final String STATE_CHECKED = "checked";
    private static final String STATE_DISABLED = "disabled";
    private static final String STATE_SELECTED = "selected";
    private static final String TAG = "ReactAccessibilityDelegate";
    private static final int TIMEOUT_SEND_ACCESSIBILITY_EVENT = 200;
    public static final String TOP_ACCESSIBILITY_ACTION_EVENT = "topAccessibilityAction";
    private static final String delimiter = ", ";
    private static final int delimiterLength = 2;
    private final HashMap<Integer, String> accessibilityActionsMap;
    private final Handler accessibilityEventHandler;
    private View accessibilityLabelledBy;
    private final View hostView;
    public static final Companion Companion = new Companion(null);
    private static final Map<String, Integer> actionIdMap = T4.E.j(S4.o.a("activate", Integer.valueOf(w.a.f17213h.a())), S4.o.a("longpress", Integer.valueOf(w.a.f17214i.a())), S4.o.a("increment", Integer.valueOf(w.a.f17221p.a())), S4.o.a("decrement", Integer.valueOf(w.a.f17222q.a())), S4.o.a("expand", Integer.valueOf(w.a.f17227v.a())), S4.o.a(StackTraceHelper.COLLAPSE_KEY, Integer.valueOf(w.a.f17228w.a())));
    private static int customActionCounter = 1056964608;
    private static final Map<String, Integer> customActionIdMap = new HashMap();

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class AccessibilityActionEvent extends Event<AccessibilityActionEvent> {
        private final WritableMap accessibilityEventData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AccessibilityActionEvent(WritableMap accessibilityEventData, int i6, int i7) {
            super(i6, i7);
            kotlin.jvm.internal.m.f(accessibilityEventData, "accessibilityEventData");
            this.accessibilityEventData = accessibilityEventData;
        }

        @Override // com.facebook.react.uimanager.events.Event
        public WritableMap getEventData() {
            return this.accessibilityEventData;
        }

        @Override // com.facebook.react.uimanager.events.Event
        public String getEventName() {
            return ReactAccessibilityDelegate.TOP_ACCESSIBILITY_ACTION_EVENT;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class AccessibilityRole {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AccessibilityRole[] $VALUES;
        public static final Companion Companion;
        public static final AccessibilityRole NONE = new AccessibilityRole("NONE", 0);
        public static final AccessibilityRole BUTTON = new AccessibilityRole("BUTTON", 1);
        public static final AccessibilityRole DROPDOWNLIST = new AccessibilityRole("DROPDOWNLIST", 2);
        public static final AccessibilityRole TOGGLEBUTTON = new AccessibilityRole("TOGGLEBUTTON", 3);
        public static final AccessibilityRole LINK = new AccessibilityRole("LINK", 4);
        public static final AccessibilityRole SEARCH = new AccessibilityRole("SEARCH", 5);
        public static final AccessibilityRole IMAGE = new AccessibilityRole("IMAGE", 6);
        public static final AccessibilityRole IMAGEBUTTON = new AccessibilityRole("IMAGEBUTTON", 7);
        public static final AccessibilityRole KEYBOARDKEY = new AccessibilityRole("KEYBOARDKEY", 8);
        public static final AccessibilityRole TEXT = new AccessibilityRole("TEXT", 9);
        public static final AccessibilityRole ADJUSTABLE = new AccessibilityRole("ADJUSTABLE", 10);
        public static final AccessibilityRole SUMMARY = new AccessibilityRole("SUMMARY", 11);
        public static final AccessibilityRole HEADER = new AccessibilityRole("HEADER", 12);
        public static final AccessibilityRole ALERT = new AccessibilityRole("ALERT", 13);
        public static final AccessibilityRole CHECKBOX = new AccessibilityRole("CHECKBOX", 14);
        public static final AccessibilityRole COMBOBOX = new AccessibilityRole("COMBOBOX", 15);
        public static final AccessibilityRole MENU = new AccessibilityRole("MENU", 16);
        public static final AccessibilityRole MENUBAR = new AccessibilityRole("MENUBAR", 17);
        public static final AccessibilityRole MENUITEM = new AccessibilityRole("MENUITEM", 18);
        public static final AccessibilityRole PROGRESSBAR = new AccessibilityRole("PROGRESSBAR", 19);
        public static final AccessibilityRole RADIO = new AccessibilityRole("RADIO", 20);
        public static final AccessibilityRole RADIOGROUP = new AccessibilityRole("RADIOGROUP", 21);
        public static final AccessibilityRole SCROLLBAR = new AccessibilityRole("SCROLLBAR", 22);
        public static final AccessibilityRole SPINBUTTON = new AccessibilityRole("SPINBUTTON", 23);
        public static final AccessibilityRole SWITCH = new AccessibilityRole("SWITCH", 24);
        public static final AccessibilityRole TAB = new AccessibilityRole("TAB", 25);
        public static final AccessibilityRole TABLIST = new AccessibilityRole("TABLIST", 26);
        public static final AccessibilityRole TIMER = new AccessibilityRole("TIMER", 27);
        public static final AccessibilityRole LIST = new AccessibilityRole("LIST", 28);
        public static final AccessibilityRole GRID = new AccessibilityRole("GRID", 29);
        public static final AccessibilityRole PAGER = new AccessibilityRole("PAGER", 30);
        public static final AccessibilityRole SCROLLVIEW = new AccessibilityRole("SCROLLVIEW", 31);
        public static final AccessibilityRole HORIZONTALSCROLLVIEW = new AccessibilityRole("HORIZONTALSCROLLVIEW", 32);
        public static final AccessibilityRole VIEWGROUP = new AccessibilityRole("VIEWGROUP", 33);
        public static final AccessibilityRole WEBVIEW = new AccessibilityRole("WEBVIEW", 34);
        public static final AccessibilityRole DRAWERLAYOUT = new AccessibilityRole("DRAWERLAYOUT", 35);
        public static final AccessibilityRole SLIDINGDRAWER = new AccessibilityRole("SLIDINGDRAWER", 36);
        public static final AccessibilityRole ICONMENU = new AccessibilityRole("ICONMENU", 37);
        public static final AccessibilityRole TOOLBAR = new AccessibilityRole("TOOLBAR", 38);

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class Companion {

            /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;
                public static final /* synthetic */ int[] $EnumSwitchMapping$1;

                static {
                    int[] iArr = new int[AccessibilityRole.values().length];
                    try {
                        iArr[AccessibilityRole.BUTTON.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[AccessibilityRole.DROPDOWNLIST.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[AccessibilityRole.TOGGLEBUTTON.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[AccessibilityRole.SEARCH.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[AccessibilityRole.IMAGE.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[AccessibilityRole.IMAGEBUTTON.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr[AccessibilityRole.KEYBOARDKEY.ordinal()] = 7;
                    } catch (NoSuchFieldError unused7) {
                    }
                    try {
                        iArr[AccessibilityRole.TEXT.ordinal()] = 8;
                    } catch (NoSuchFieldError unused8) {
                    }
                    try {
                        iArr[AccessibilityRole.ADJUSTABLE.ordinal()] = 9;
                    } catch (NoSuchFieldError unused9) {
                    }
                    try {
                        iArr[AccessibilityRole.CHECKBOX.ordinal()] = 10;
                    } catch (NoSuchFieldError unused10) {
                    }
                    try {
                        iArr[AccessibilityRole.RADIO.ordinal()] = 11;
                    } catch (NoSuchFieldError unused11) {
                    }
                    try {
                        iArr[AccessibilityRole.SPINBUTTON.ordinal()] = 12;
                    } catch (NoSuchFieldError unused12) {
                    }
                    try {
                        iArr[AccessibilityRole.SWITCH.ordinal()] = 13;
                    } catch (NoSuchFieldError unused13) {
                    }
                    try {
                        iArr[AccessibilityRole.LIST.ordinal()] = 14;
                    } catch (NoSuchFieldError unused14) {
                    }
                    try {
                        iArr[AccessibilityRole.GRID.ordinal()] = 15;
                    } catch (NoSuchFieldError unused15) {
                    }
                    try {
                        iArr[AccessibilityRole.SCROLLVIEW.ordinal()] = 16;
                    } catch (NoSuchFieldError unused16) {
                    }
                    try {
                        iArr[AccessibilityRole.HORIZONTALSCROLLVIEW.ordinal()] = 17;
                    } catch (NoSuchFieldError unused17) {
                    }
                    try {
                        iArr[AccessibilityRole.PAGER.ordinal()] = 18;
                    } catch (NoSuchFieldError unused18) {
                    }
                    try {
                        iArr[AccessibilityRole.DRAWERLAYOUT.ordinal()] = 19;
                    } catch (NoSuchFieldError unused19) {
                    }
                    try {
                        iArr[AccessibilityRole.SLIDINGDRAWER.ordinal()] = 20;
                    } catch (NoSuchFieldError unused20) {
                    }
                    try {
                        iArr[AccessibilityRole.ICONMENU.ordinal()] = 21;
                    } catch (NoSuchFieldError unused21) {
                    }
                    try {
                        iArr[AccessibilityRole.VIEWGROUP.ordinal()] = 22;
                    } catch (NoSuchFieldError unused22) {
                    }
                    try {
                        iArr[AccessibilityRole.WEBVIEW.ordinal()] = 23;
                    } catch (NoSuchFieldError unused23) {
                    }
                    try {
                        iArr[AccessibilityRole.NONE.ordinal()] = 24;
                    } catch (NoSuchFieldError unused24) {
                    }
                    try {
                        iArr[AccessibilityRole.LINK.ordinal()] = 25;
                    } catch (NoSuchFieldError unused25) {
                    }
                    try {
                        iArr[AccessibilityRole.SUMMARY.ordinal()] = 26;
                    } catch (NoSuchFieldError unused26) {
                    }
                    try {
                        iArr[AccessibilityRole.HEADER.ordinal()] = 27;
                    } catch (NoSuchFieldError unused27) {
                    }
                    try {
                        iArr[AccessibilityRole.ALERT.ordinal()] = 28;
                    } catch (NoSuchFieldError unused28) {
                    }
                    try {
                        iArr[AccessibilityRole.COMBOBOX.ordinal()] = 29;
                    } catch (NoSuchFieldError unused29) {
                    }
                    try {
                        iArr[AccessibilityRole.MENU.ordinal()] = 30;
                    } catch (NoSuchFieldError unused30) {
                    }
                    try {
                        iArr[AccessibilityRole.MENUBAR.ordinal()] = 31;
                    } catch (NoSuchFieldError unused31) {
                    }
                    try {
                        iArr[AccessibilityRole.MENUITEM.ordinal()] = 32;
                    } catch (NoSuchFieldError unused32) {
                    }
                    try {
                        iArr[AccessibilityRole.PROGRESSBAR.ordinal()] = 33;
                    } catch (NoSuchFieldError unused33) {
                    }
                    try {
                        iArr[AccessibilityRole.RADIOGROUP.ordinal()] = 34;
                    } catch (NoSuchFieldError unused34) {
                    }
                    try {
                        iArr[AccessibilityRole.SCROLLBAR.ordinal()] = 35;
                    } catch (NoSuchFieldError unused35) {
                    }
                    try {
                        iArr[AccessibilityRole.TAB.ordinal()] = 36;
                    } catch (NoSuchFieldError unused36) {
                    }
                    try {
                        iArr[AccessibilityRole.TABLIST.ordinal()] = 37;
                    } catch (NoSuchFieldError unused37) {
                    }
                    try {
                        iArr[AccessibilityRole.TIMER.ordinal()] = 38;
                    } catch (NoSuchFieldError unused38) {
                    }
                    try {
                        iArr[AccessibilityRole.TOOLBAR.ordinal()] = 39;
                    } catch (NoSuchFieldError unused39) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                    int[] iArr2 = new int[Role.values().length];
                    try {
                        iArr2[Role.ALERT.ordinal()] = 1;
                    } catch (NoSuchFieldError unused40) {
                    }
                    try {
                        iArr2[Role.BUTTON.ordinal()] = 2;
                    } catch (NoSuchFieldError unused41) {
                    }
                    try {
                        iArr2[Role.CHECKBOX.ordinal()] = 3;
                    } catch (NoSuchFieldError unused42) {
                    }
                    try {
                        iArr2[Role.COMBOBOX.ordinal()] = 4;
                    } catch (NoSuchFieldError unused43) {
                    }
                    try {
                        iArr2[Role.GRID.ordinal()] = 5;
                    } catch (NoSuchFieldError unused44) {
                    }
                    try {
                        iArr2[Role.HEADING.ordinal()] = 6;
                    } catch (NoSuchFieldError unused45) {
                    }
                    try {
                        iArr2[Role.IMG.ordinal()] = 7;
                    } catch (NoSuchFieldError unused46) {
                    }
                    try {
                        iArr2[Role.LINK.ordinal()] = 8;
                    } catch (NoSuchFieldError unused47) {
                    }
                    try {
                        iArr2[Role.LIST.ordinal()] = 9;
                    } catch (NoSuchFieldError unused48) {
                    }
                    try {
                        iArr2[Role.MENU.ordinal()] = 10;
                    } catch (NoSuchFieldError unused49) {
                    }
                    try {
                        iArr2[Role.MENUBAR.ordinal()] = 11;
                    } catch (NoSuchFieldError unused50) {
                    }
                    try {
                        iArr2[Role.MENUITEM.ordinal()] = 12;
                    } catch (NoSuchFieldError unused51) {
                    }
                    try {
                        iArr2[Role.NONE.ordinal()] = 13;
                    } catch (NoSuchFieldError unused52) {
                    }
                    try {
                        iArr2[Role.PROGRESSBAR.ordinal()] = 14;
                    } catch (NoSuchFieldError unused53) {
                    }
                    try {
                        iArr2[Role.RADIO.ordinal()] = 15;
                    } catch (NoSuchFieldError unused54) {
                    }
                    try {
                        iArr2[Role.RADIOGROUP.ordinal()] = 16;
                    } catch (NoSuchFieldError unused55) {
                    }
                    try {
                        iArr2[Role.SCROLLBAR.ordinal()] = 17;
                    } catch (NoSuchFieldError unused56) {
                    }
                    try {
                        iArr2[Role.SEARCHBOX.ordinal()] = 18;
                    } catch (NoSuchFieldError unused57) {
                    }
                    try {
                        iArr2[Role.SLIDER.ordinal()] = 19;
                    } catch (NoSuchFieldError unused58) {
                    }
                    try {
                        iArr2[Role.SPINBUTTON.ordinal()] = 20;
                    } catch (NoSuchFieldError unused59) {
                    }
                    try {
                        iArr2[Role.SUMMARY.ordinal()] = 21;
                    } catch (NoSuchFieldError unused60) {
                    }
                    try {
                        iArr2[Role.SWITCH.ordinal()] = 22;
                    } catch (NoSuchFieldError unused61) {
                    }
                    try {
                        iArr2[Role.TAB.ordinal()] = 23;
                    } catch (NoSuchFieldError unused62) {
                    }
                    try {
                        iArr2[Role.TABLIST.ordinal()] = 24;
                    } catch (NoSuchFieldError unused63) {
                    }
                    try {
                        iArr2[Role.TIMER.ordinal()] = 25;
                    } catch (NoSuchFieldError unused64) {
                    }
                    try {
                        iArr2[Role.TOOLBAR.ordinal()] = 26;
                    } catch (NoSuchFieldError unused65) {
                    }
                    $EnumSwitchMapping$1 = iArr2;
                }
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final AccessibilityRole fromRole(Role role) {
                kotlin.jvm.internal.m.f(role, "role");
                switch (WhenMappings.$EnumSwitchMapping$1[role.ordinal()]) {
                    case 1:
                        return AccessibilityRole.ALERT;
                    case 2:
                        return AccessibilityRole.BUTTON;
                    case 3:
                        return AccessibilityRole.CHECKBOX;
                    case 4:
                        return AccessibilityRole.COMBOBOX;
                    case 5:
                        return AccessibilityRole.GRID;
                    case 6:
                        return AccessibilityRole.HEADER;
                    case 7:
                        return AccessibilityRole.IMAGE;
                    case 8:
                        return AccessibilityRole.LINK;
                    case 9:
                        return AccessibilityRole.LIST;
                    case 10:
                        return AccessibilityRole.MENU;
                    case 11:
                        return AccessibilityRole.MENUBAR;
                    case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                        return AccessibilityRole.MENUITEM;
                    case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                        return AccessibilityRole.NONE;
                    case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                        return AccessibilityRole.PROGRESSBAR;
                    case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                        return AccessibilityRole.RADIO;
                    case 16:
                        return AccessibilityRole.RADIOGROUP;
                    case 17:
                        return AccessibilityRole.SCROLLBAR;
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                        return AccessibilityRole.SEARCH;
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
                        return AccessibilityRole.ADJUSTABLE;
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                        return AccessibilityRole.SPINBUTTON;
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DY /* 21 */:
                        return AccessibilityRole.SUMMARY;
                    case TextAttributeProps.TA_KEY_IS_HIGHLIGHTED /* 22 */:
                        return AccessibilityRole.SWITCH;
                    case TextAttributeProps.TA_KEY_LAYOUT_DIRECTION /* 23 */:
                        return AccessibilityRole.TAB;
                    case TextAttributeProps.TA_KEY_ACCESSIBILITY_ROLE /* 24 */:
                        return AccessibilityRole.TABLIST;
                    case TextAttributeProps.TA_KEY_LINE_BREAK_STRATEGY /* 25 */:
                        return AccessibilityRole.TIMER;
                    case TextAttributeProps.TA_KEY_ROLE /* 26 */:
                        return AccessibilityRole.TOOLBAR;
                    default:
                        return null;
                }
            }

            public final AccessibilityRole fromValue(String str) {
                if (str == null) {
                    return AccessibilityRole.NONE;
                }
                for (AccessibilityRole accessibilityRole : AccessibilityRole.getEntries()) {
                    if (AbstractC1715h.w(accessibilityRole.name(), str, true)) {
                        return accessibilityRole;
                    }
                }
                throw new IllegalArgumentException("Invalid accessibility role value: " + str);
            }

            public final AccessibilityRole fromViewTag(View view) {
                kotlin.jvm.internal.m.f(view, "view");
                Role role = (Role) view.getTag(R.id.role);
                return role != null ? fromRole(role) : (AccessibilityRole) view.getTag(R.id.accessibility_role);
            }

            public final String getValue(AccessibilityRole role) {
                kotlin.jvm.internal.m.f(role, "role");
                switch (WhenMappings.$EnumSwitchMapping$0[role.ordinal()]) {
                    case 1:
                        return "android.widget.Button";
                    case 2:
                        return "android.widget.Spinner";
                    case 3:
                        return "android.widget.ToggleButton";
                    case 4:
                        return "android.widget.EditText";
                    case 5:
                        return "android.widget.ImageView";
                    case 6:
                        return "android.widget.ImageButton";
                    case 7:
                        return "android.inputmethodservice.Keyboard$Key";
                    case 8:
                        return "android.widget.TextView";
                    case 9:
                        return "android.widget.SeekBar";
                    case 10:
                        return "android.widget.CheckBox";
                    case 11:
                        return "android.widget.RadioButton";
                    case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                        return "android.widget.SpinButton";
                    case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                        return "android.widget.Switch";
                    case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                        return "android.widget.AbsListView";
                    case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                        return "android.widget.GridView";
                    case 16:
                        return "android.widget.ScrollView";
                    case 17:
                        return "android.widget.HorizontalScrollView";
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                        return "androidx.viewpager.widget.ViewPager";
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
                        return "androidx.drawerlayout.widget.DrawerLayout";
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                        return "android.widget.SlidingDrawer";
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DY /* 21 */:
                        return "com.android.internal.view.menu.IconMenuView";
                    case TextAttributeProps.TA_KEY_IS_HIGHLIGHTED /* 22 */:
                        return "android.view.ViewGroup";
                    case TextAttributeProps.TA_KEY_LAYOUT_DIRECTION /* 23 */:
                        return "android.webkit.WebView";
                    case TextAttributeProps.TA_KEY_ACCESSIBILITY_ROLE /* 24 */:
                    case TextAttributeProps.TA_KEY_LINE_BREAK_STRATEGY /* 25 */:
                    case TextAttributeProps.TA_KEY_ROLE /* 26 */:
                    case TextAttributeProps.TA_KEY_TEXT_TRANSFORM /* 27 */:
                    case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                    case 29:
                    case 30:
                    case 31:
                    case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                        return "android.view.View";
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ AccessibilityRole[] $values() {
            return new AccessibilityRole[]{NONE, BUTTON, DROPDOWNLIST, TOGGLEBUTTON, LINK, SEARCH, IMAGE, IMAGEBUTTON, KEYBOARDKEY, TEXT, ADJUSTABLE, SUMMARY, HEADER, ALERT, CHECKBOX, COMBOBOX, MENU, MENUBAR, MENUITEM, PROGRESSBAR, RADIO, RADIOGROUP, SCROLLBAR, SPINBUTTON, SWITCH, TAB, TABLIST, TIMER, LIST, GRID, PAGER, SCROLLVIEW, HORIZONTALSCROLLVIEW, VIEWGROUP, WEBVIEW, DRAWERLAYOUT, SLIDINGDRAWER, ICONMENU, TOOLBAR};
        }

        static {
            AccessibilityRole[] accessibilityRoleArr$values = $values();
            $VALUES = accessibilityRoleArr$values;
            $ENTRIES = Z4.a.a(accessibilityRoleArr$values);
            Companion = new Companion(null);
        }

        private AccessibilityRole(String str, int i6) {
        }

        public static final AccessibilityRole fromRole(Role role) {
            return Companion.fromRole(role);
        }

        public static final AccessibilityRole fromValue(String str) {
            return Companion.fromValue(str);
        }

        public static final AccessibilityRole fromViewTag(View view) {
            return Companion.fromViewTag(view);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static final String getValue(AccessibilityRole accessibilityRole) {
            return Companion.getValue(accessibilityRole);
        }

        public static AccessibilityRole valueOf(String str) {
            return (AccessibilityRole) Enum.valueOf(AccessibilityRole.class, str);
        }

        public static AccessibilityRole[] values() {
            return (AccessibilityRole[]) $VALUES.clone();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AccessibilityRole.values().length];
                try {
                    iArr[AccessibilityRole.LINK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AccessibilityRole.IMAGE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AccessibilityRole.IMAGEBUTTON.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AccessibilityRole.BUTTON.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AccessibilityRole.TOGGLEBUTTON.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[AccessibilityRole.SUMMARY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[AccessibilityRole.HEADER.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[AccessibilityRole.ALERT.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[AccessibilityRole.COMBOBOX.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[AccessibilityRole.MENU.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[AccessibilityRole.MENUBAR.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[AccessibilityRole.MENUITEM.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[AccessibilityRole.PROGRESSBAR.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[AccessibilityRole.RADIOGROUP.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[AccessibilityRole.SCROLLBAR.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[AccessibilityRole.SPINBUTTON.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[AccessibilityRole.TAB.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[AccessibilityRole.TABLIST.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[AccessibilityRole.TIMER.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[AccessibilityRole.TOOLBAR.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean hasStateDescription(s.w wVar) {
            if (wVar == null) {
                return false;
            }
            CharSequence charSequenceD = wVar.D();
            return !(charSequenceD == null || charSequenceD.length() == 0) || wVar.M() || hasValidRangeInfo(wVar);
        }

        private final String removeFinalDelimiter(StringBuilder sb) {
            int length = sb.length();
            if (length > 0) {
                sb.delete(length - 2, length);
            }
            String string = sb.toString();
            kotlin.jvm.internal.m.e(string, "toString(...)");
            return string;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setState(s.w wVar, ReadableMap readableMap) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                Dynamic dynamic = readableMap.getDynamic(strNextKey);
                if (kotlin.jvm.internal.m.b(strNextKey, ReactAccessibilityDelegate.STATE_SELECTED) && dynamic.getType() == ReadableType.Boolean) {
                    wVar.I0(dynamic.asBoolean());
                } else if (kotlin.jvm.internal.m.b(strNextKey, ReactAccessibilityDelegate.STATE_DISABLED) && dynamic.getType() == ReadableType.Boolean) {
                    wVar.u0(!dynamic.asBoolean());
                } else if (kotlin.jvm.internal.m.b(strNextKey, ReactAccessibilityDelegate.STATE_CHECKED) && dynamic.getType() == ReadableType.Boolean) {
                    boolean zAsBoolean = dynamic.asBoolean();
                    wVar.n0(true);
                    wVar.o0(zAsBoolean);
                }
            }
        }

        public final s.w createNodeInfoFromView(View view) {
            if (view == null) {
                return null;
            }
            s.w wVarC0 = s.w.c0();
            try {
                X.M(view, wVarC0);
                return wVarC0;
            } catch (NullPointerException unused) {
                return null;
            }
        }

        public final CharSequence getTalkbackDescription(View view, s.w wVar) {
            kotlin.jvm.internal.m.f(view, "view");
            s.w wVarCreateNodeInfoFromView = wVar == null ? createNodeInfoFromView(view) : s.w.e0(wVar);
            if (wVarCreateNodeInfoFromView == null) {
                return null;
            }
            CharSequence charSequenceU = wVarCreateNodeInfoFromView.u();
            CharSequence charSequenceE = wVarCreateNodeInfoFromView.E();
            boolean z6 = charSequenceE == null || charSequenceE.length() == 0;
            boolean z7 = view instanceof EditText;
            StringBuilder sb = new StringBuilder();
            if (charSequenceU != null && charSequenceU.length() != 0 && (!z7 || z6)) {
                sb.append(charSequenceU);
                return sb;
            }
            if (!z6) {
                sb.append(charSequenceE);
                return sb;
            }
            if (!(view instanceof ViewGroup)) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = viewGroup.getChildAt(i6);
                s.w wVarC0 = s.w.c0();
                X.M(childAt, wVarC0);
                if (isSpeakingNode(wVarC0, childAt) && !isAccessibilityFocusable(wVarC0, childAt)) {
                    kotlin.jvm.internal.m.c(childAt);
                    CharSequence talkbackDescription = getTalkbackDescription(childAt, null);
                    if (talkbackDescription != null && talkbackDescription.length() != 0) {
                        sb2.append(((Object) talkbackDescription) + ReactAccessibilityDelegate.delimiter);
                    }
                }
            }
            return removeFinalDelimiter(sb2);
        }

        public final boolean hasNonActionableSpeakingDescendants(s.w wVar, View view) {
            if (wVar != null && view != null && (view instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i6 = 0; i6 < childCount; i6++) {
                    View childAt = viewGroup.getChildAt(i6);
                    if (childAt != null) {
                        s.w wVarC0 = s.w.c0();
                        X.M(childAt, wVarC0);
                        if (wVarC0.b0() && !isAccessibilityFocusable(wVarC0, childAt) && isSpeakingNode(wVarC0, childAt)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        public final boolean hasText(s.w wVar) {
            if (wVar == null || wVar.s() != null) {
                return false;
            }
            CharSequence charSequenceE = wVar.E();
            if (charSequenceE != null && charSequenceE.length() != 0) {
                return true;
            }
            CharSequence charSequenceU = wVar.u();
            if (charSequenceU != null && charSequenceU.length() != 0) {
                return true;
            }
            CharSequence charSequenceX = wVar.x();
            return (charSequenceX == null || charSequenceX.length() == 0) ? false : true;
        }

        public final boolean hasValidRangeInfo(s.w wVar) {
            w.g gVarB;
            if (wVar == null || (gVarB = wVar.B()) == null) {
                return false;
            }
            float fB = gVarB.b();
            float fC = gVarB.c();
            float fA = gVarB.a();
            return fB - fC > 0.0f && fA >= fC && fA <= fB;
        }

        public final boolean isAccessibilityFocusable(s.w wVar, View view) {
            if (wVar == null || view == null || !wVar.b0()) {
                return false;
            }
            return wVar.X() || isActionableForAccessibility(wVar);
        }

        public final boolean isActionableForAccessibility(s.w wVar) {
            if (wVar == null) {
                return false;
            }
            if (wVar.O() || wVar.V() || wVar.R()) {
                return true;
            }
            List<w.a> listI = wVar.i();
            kotlin.jvm.internal.m.e(listI, "getActionList(...)");
            if (listI != null && listI.isEmpty()) {
                return false;
            }
            for (w.a aVar : listI) {
                if (kotlin.jvm.internal.m.b(aVar, w.a.f17213h) || kotlin.jvm.internal.m.b(aVar, w.a.f17214i) || kotlin.jvm.internal.m.b(aVar, w.a.f17209d)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isSpeakingNode(s.w wVar, View view) {
            int iR;
            if (wVar == null || view == null || (iR = X.r(view)) == 4 || (iR == 2 && wVar.p() <= 0)) {
                return false;
            }
            return hasText(wVar) || hasStateDescription(wVar) || wVar.M() || hasNonActionableSpeakingDescendants(wVar, view);
        }

        public final void resetDelegate(View view, boolean z6, int i6) {
            kotlin.jvm.internal.m.f(view, "view");
            X.W(view, new ReactAccessibilityDelegate(view, z6, i6));
        }

        public final void setDelegate(View view, boolean z6, int i6) {
            kotlin.jvm.internal.m.f(view, "view");
            if (X.C(view)) {
                return;
            }
            if (view.getTag(R.id.accessibility_role) == null && view.getTag(R.id.accessibility_state) == null && view.getTag(R.id.accessibility_actions) == null && view.getTag(R.id.react_test_id) == null && view.getTag(R.id.accessibility_collection_item) == null && view.getTag(R.id.accessibility_links) == null && view.getTag(R.id.role) == null) {
                return;
            }
            X.W(view, new ReactAccessibilityDelegate(view, z6, i6));
        }

        public final void setRole(s.w nodeInfo, AccessibilityRole accessibilityRole, Context context) {
            kotlin.jvm.internal.m.f(nodeInfo, "nodeInfo");
            kotlin.jvm.internal.m.f(context, "context");
            if (accessibilityRole == null) {
                accessibilityRole = AccessibilityRole.NONE;
            }
            nodeInfo.p0(AccessibilityRole.Companion.getValue(accessibilityRole));
            switch (WhenMappings.$EnumSwitchMapping$0[accessibilityRole.ordinal()]) {
                case 1:
                    nodeInfo.F0(context.getString(R.string.link_description));
                    break;
                case 2:
                    nodeInfo.F0(context.getString(R.string.image_description));
                    break;
                case 3:
                    nodeInfo.F0(context.getString(R.string.imagebutton_description));
                    nodeInfo.q0(true);
                    break;
                case 4:
                    nodeInfo.q0(true);
                    break;
                case 5:
                    nodeInfo.q0(true);
                    nodeInfo.n0(true);
                    break;
                case 6:
                    nodeInfo.F0(context.getString(R.string.summary_description));
                    break;
                case 7:
                    nodeInfo.x0(true);
                    break;
                case 8:
                    nodeInfo.F0(context.getString(R.string.alert_description));
                    break;
                case 9:
                    nodeInfo.F0(context.getString(R.string.combobox_description));
                    break;
                case 10:
                    nodeInfo.F0(context.getString(R.string.menu_description));
                    break;
                case 11:
                    nodeInfo.F0(context.getString(R.string.menubar_description));
                    break;
                case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                    nodeInfo.F0(context.getString(R.string.menuitem_description));
                    break;
                case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                    nodeInfo.F0(context.getString(R.string.progressbar_description));
                    break;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                    nodeInfo.F0(context.getString(R.string.radiogroup_description));
                    break;
                case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                    nodeInfo.F0(context.getString(R.string.scrollbar_description));
                    break;
                case 16:
                    nodeInfo.F0(context.getString(R.string.spinbutton_description));
                    break;
                case 17:
                    nodeInfo.F0(context.getString(R.string.rn_tab_description));
                    break;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                    nodeInfo.F0(context.getString(R.string.tablist_description));
                    break;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
                    nodeInfo.F0(context.getString(R.string.timer_description));
                    break;
                case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                    nodeInfo.F0(context.getString(R.string.toolbar_description));
                    break;
            }
        }

        private Companion() {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Role {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Role[] $VALUES;
        public static final Companion Companion;
        public static final Role ALERT = new Role("ALERT", 0);
        public static final Role ALERTDIALOG = new Role("ALERTDIALOG", 1);
        public static final Role APPLICATION = new Role("APPLICATION", 2);
        public static final Role ARTICLE = new Role("ARTICLE", 3);
        public static final Role BANNER = new Role("BANNER", 4);
        public static final Role BUTTON = new Role("BUTTON", 5);
        public static final Role CELL = new Role("CELL", 6);
        public static final Role CHECKBOX = new Role("CHECKBOX", 7);
        public static final Role COLUMNHEADER = new Role("COLUMNHEADER", 8);
        public static final Role COMBOBOX = new Role("COMBOBOX", 9);
        public static final Role COMPLEMENTARY = new Role("COMPLEMENTARY", 10);
        public static final Role CONTENTINFO = new Role("CONTENTINFO", 11);
        public static final Role DEFINITION = new Role("DEFINITION", 12);
        public static final Role DIALOG = new Role("DIALOG", 13);
        public static final Role DIRECTORY = new Role("DIRECTORY", 14);
        public static final Role DOCUMENT = new Role("DOCUMENT", 15);
        public static final Role FEED = new Role("FEED", 16);
        public static final Role FIGURE = new Role("FIGURE", 17);
        public static final Role FORM = new Role("FORM", 18);
        public static final Role GRID = new Role("GRID", 19);
        public static final Role GROUP = new Role("GROUP", 20);
        public static final Role HEADING = new Role("HEADING", 21);
        public static final Role IMG = new Role("IMG", 22);
        public static final Role LINK = new Role("LINK", 23);
        public static final Role LIST = new Role("LIST", 24);
        public static final Role LISTITEM = new Role("LISTITEM", 25);
        public static final Role LOG = new Role("LOG", 26);
        public static final Role MAIN = new Role("MAIN", 27);
        public static final Role MARQUEE = new Role("MARQUEE", 28);
        public static final Role MATH = new Role("MATH", 29);
        public static final Role MENU = new Role("MENU", 30);
        public static final Role MENUBAR = new Role("MENUBAR", 31);
        public static final Role MENUITEM = new Role("MENUITEM", 32);
        public static final Role METER = new Role("METER", 33);
        public static final Role NAVIGATION = new Role("NAVIGATION", 34);
        public static final Role NONE = new Role("NONE", 35);
        public static final Role NOTE = new Role("NOTE", 36);
        public static final Role OPTION = new Role("OPTION", 37);
        public static final Role PRESENTATION = new Role("PRESENTATION", 38);
        public static final Role PROGRESSBAR = new Role("PROGRESSBAR", 39);
        public static final Role RADIO = new Role("RADIO", 40);
        public static final Role RADIOGROUP = new Role("RADIOGROUP", 41);
        public static final Role REGION = new Role("REGION", 42);
        public static final Role ROW = new Role("ROW", 43);
        public static final Role ROWGROUP = new Role("ROWGROUP", 44);
        public static final Role ROWHEADER = new Role("ROWHEADER", 45);
        public static final Role SCROLLBAR = new Role("SCROLLBAR", 46);
        public static final Role SEARCHBOX = new Role("SEARCHBOX", 47);
        public static final Role SEPARATOR = new Role("SEPARATOR", 48);
        public static final Role SLIDER = new Role("SLIDER", 49);
        public static final Role SPINBUTTON = new Role("SPINBUTTON", 50);
        public static final Role STATUS = new Role("STATUS", 51);
        public static final Role SUMMARY = new Role("SUMMARY", 52);
        public static final Role SWITCH = new Role("SWITCH", 53);
        public static final Role TAB = new Role("TAB", 54);
        public static final Role TABLE = new Role("TABLE", 55);
        public static final Role TABLIST = new Role("TABLIST", 56);
        public static final Role TABPANEL = new Role("TABPANEL", 57);
        public static final Role TERM = new Role("TERM", 58);
        public static final Role TIMER = new Role("TIMER", 59);
        public static final Role TOOLBAR = new Role("TOOLBAR", 60);
        public static final Role TOOLTIP = new Role("TOOLTIP", 61);
        public static final Role TREE = new Role("TREE", 62);
        public static final Role TREEGRID = new Role("TREEGRID", 63);
        public static final Role TREEITEM = new Role("TREEITEM", 64);

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final Role fromValue(String str) {
                for (Role role : Role.getEntries()) {
                    if (AbstractC1715h.w(role.name(), str, true)) {
                        return role;
                    }
                }
                return null;
            }

            private Companion() {
            }
        }

        private static final /* synthetic */ Role[] $values() {
            return new Role[]{ALERT, ALERTDIALOG, APPLICATION, ARTICLE, BANNER, BUTTON, CELL, CHECKBOX, COLUMNHEADER, COMBOBOX, COMPLEMENTARY, CONTENTINFO, DEFINITION, DIALOG, DIRECTORY, DOCUMENT, FEED, FIGURE, FORM, GRID, GROUP, HEADING, IMG, LINK, LIST, LISTITEM, LOG, MAIN, MARQUEE, MATH, MENU, MENUBAR, MENUITEM, METER, NAVIGATION, NONE, NOTE, OPTION, PRESENTATION, PROGRESSBAR, RADIO, RADIOGROUP, REGION, ROW, ROWGROUP, ROWHEADER, SCROLLBAR, SEARCHBOX, SEPARATOR, SLIDER, SPINBUTTON, STATUS, SUMMARY, SWITCH, TAB, TABLE, TABLIST, TABPANEL, TERM, TIMER, TOOLBAR, TOOLTIP, TREE, TREEGRID, TREEITEM};
        }

        static {
            Role[] roleArr$values = $values();
            $VALUES = roleArr$values;
            $ENTRIES = Z4.a.a(roleArr$values);
            Companion = new Companion(null);
        }

        private Role(String str, int i6) {
        }

        public static final Role fromValue(String str) {
            return Companion.fromValue(str);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Role valueOf(String str) {
            return (Role) Enum.valueOf(Role.class, str);
        }

        public static Role[] values() {
            return (Role[]) $VALUES.clone();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactAccessibilityDelegate(View hostView, boolean z6, int i6) {
        super(hostView);
        kotlin.jvm.internal.m.f(hostView, "hostView");
        this.hostView = hostView;
        this.accessibilityEventHandler = new Handler() { // from class: com.facebook.react.uimanager.ReactAccessibilityDelegate$accessibilityEventHandler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                kotlin.jvm.internal.m.f(msg, "msg");
                View view = (View) msg.obj;
                if (view != null) {
                    view.sendAccessibilityEvent(4);
                }
            }
        };
        this.accessibilityActionsMap = new HashMap<>();
        hostView.setFocusable(z6);
        hostView.setImportantForAccessibility(i6);
    }

    public static final s.w createNodeInfoFromView(View view) {
        return Companion.createNodeInfoFromView(view);
    }

    public static final CharSequence getTalkbackDescription(View view, s.w wVar) {
        return Companion.getTalkbackDescription(view, wVar);
    }

    public static final boolean hasNonActionableSpeakingDescendants(s.w wVar, View view) {
        return Companion.hasNonActionableSpeakingDescendants(wVar, view);
    }

    public static final boolean hasText(s.w wVar) {
        return Companion.hasText(wVar);
    }

    public static final boolean hasValidRangeInfo(s.w wVar) {
        return Companion.hasValidRangeInfo(wVar);
    }

    public static final boolean isAccessibilityFocusable(s.w wVar, View view) {
        return Companion.isAccessibilityFocusable(wVar, view);
    }

    public static final boolean isActionableForAccessibility(s.w wVar) {
        return Companion.isActionableForAccessibility(wVar);
    }

    public static final boolean isSpeakingNode(s.w wVar, View view) {
        return Companion.isSpeakingNode(wVar, view);
    }

    public static final void resetDelegate(View view, boolean z6, int i6) {
        Companion.resetDelegate(view, z6, i6);
    }

    private final void scheduleAccessibilityEventSender(View view) {
        if (this.accessibilityEventHandler.hasMessages(1, view)) {
            this.accessibilityEventHandler.removeMessages(1, view);
        }
        Message messageObtainMessage = this.accessibilityEventHandler.obtainMessage(1, view);
        kotlin.jvm.internal.m.e(messageObtainMessage, "obtainMessage(...)");
        this.accessibilityEventHandler.sendMessageDelayed(messageObtainMessage, 200L);
    }

    public static final void setDelegate(View view, boolean z6, int i6) {
        Companion.setDelegate(view, z6, i6);
    }

    public static final void setRole(s.w wVar, AccessibilityRole accessibilityRole, Context context) {
        Companion.setRole(wVar, accessibilityRole, context);
    }

    @Override // androidx.customview.widget.a, androidx.core.view.C0546a
    public s.x getAccessibilityNodeProvider(View host) {
        kotlin.jvm.internal.m.f(host, "host");
        return null;
    }

    protected final View getHostView() {
        return this.hostView;
    }

    @Override // androidx.customview.widget.a
    protected int getVirtualViewAt(float f6, float f7) {
        return androidx.customview.widget.a.INVALID_ID;
    }

    @Override // androidx.customview.widget.a
    protected void getVisibleVirtualViews(List<Integer> virtualViewIds) {
        kotlin.jvm.internal.m.f(virtualViewIds, "virtualViewIds");
    }

    @Override // androidx.customview.widget.a, androidx.core.view.C0546a
    public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
        kotlin.jvm.internal.m.f(host, "host");
        kotlin.jvm.internal.m.f(event, "event");
        super.onInitializeAccessibilityEvent(host, event);
        ReadableMap readableMap = (ReadableMap) host.getTag(R.id.accessibility_value);
        if (readableMap != null && readableMap.hasKey("min") && readableMap.hasKey("now") && readableMap.hasKey("max")) {
            Dynamic dynamic = readableMap.getDynamic("min");
            Dynamic dynamic2 = readableMap.getDynamic("now");
            Dynamic dynamic3 = readableMap.getDynamic("max");
            ReadableType type = dynamic.getType();
            ReadableType readableType = ReadableType.Number;
            if (type == readableType && dynamic2.getType() == readableType && dynamic3.getType() == readableType) {
                int iAsInt = dynamic.asInt();
                int iAsInt2 = dynamic2.asInt();
                int iAsInt3 = dynamic3.asInt();
                if (iAsInt3 <= iAsInt || iAsInt2 < iAsInt || iAsInt3 < iAsInt2) {
                    return;
                }
                event.setItemCount(iAsInt3 - iAsInt);
                event.setCurrentItemIndex(iAsInt2);
            }
        }
    }

    @Override // androidx.customview.widget.a, androidx.core.view.C0546a
    public void onInitializeAccessibilityNodeInfo(View host, s.w info) {
        int iIntValue;
        kotlin.jvm.internal.m.f(host, "host");
        kotlin.jvm.internal.m.f(info, "info");
        super.onInitializeAccessibilityNodeInfo(host, info);
        if (host.getTag(R.id.accessibility_state_expanded) != null) {
            Object tag = host.getTag(R.id.accessibility_state_expanded);
            kotlin.jvm.internal.m.d(tag, "null cannot be cast to non-null type kotlin.Boolean");
            info.a(((Boolean) tag).booleanValue() ? 524288 : CodePushConstants.DOWNLOAD_BUFFER_SIZE);
        }
        AccessibilityRole accessibilityRoleFromViewTag = AccessibilityRole.Companion.fromViewTag(host);
        String str = (String) host.getTag(R.id.accessibility_hint);
        if (accessibilityRoleFromViewTag != null) {
            Companion companion = Companion;
            Context context = host.getContext();
            kotlin.jvm.internal.m.e(context, "getContext(...)");
            companion.setRole(info, accessibilityRoleFromViewTag, context);
        }
        if (str != null) {
            info.N0(str);
        }
        Object tag2 = host.getTag(R.id.labelled_by);
        if (tag2 != null) {
            View rootView = host.getRootView();
            kotlin.jvm.internal.m.e(rootView, "getRootView(...)");
            View viewFindView = ReactFindViewUtil.findView(rootView, (String) tag2);
            this.accessibilityLabelledBy = viewFindView;
            if (viewFindView != null) {
                info.y0(viewFindView);
            }
        }
        ReadableMap readableMap = (ReadableMap) host.getTag(R.id.accessibility_state);
        if (readableMap != null) {
            Companion.setState(info, readableMap);
        }
        ReadableArray readableArray = (ReadableArray) host.getTag(R.id.accessibility_actions);
        ReadableMap readableMap2 = (ReadableMap) host.getTag(R.id.accessibility_collection_item);
        if (readableMap2 != null) {
            info.s0(w.f.a(readableMap2.getInt("rowIndex"), readableMap2.getInt("rowSpan"), readableMap2.getInt("columnIndex"), readableMap2.getInt("columnSpan"), readableMap2.getBoolean("heading")));
        }
        if (readableArray != null) {
            int size = readableArray.size();
            for (int i6 = 0; i6 < size; i6++) {
                ReadableMap map = readableArray.getMap(i6);
                if (map == null || !map.hasKey(StackTraceHelper.NAME_KEY)) {
                    throw new IllegalArgumentException("Unknown accessibility action.");
                }
                String string = map.getString(StackTraceHelper.NAME_KEY);
                String str2 = map.hasKey("label") ? (String) AbstractC1798a.c(map.getString("label")) : PointerEventHelper.POINTER_TYPE_UNKNOWN;
                Integer num = actionIdMap.get(string);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    Map<String, Integer> map2 = customActionIdMap;
                    Integer numValueOf = map2.get(string);
                    if (numValueOf == null) {
                        int i7 = customActionCounter;
                        customActionCounter = i7 + 1;
                        numValueOf = Integer.valueOf(i7);
                        map2.put(string, numValueOf);
                    }
                    iIntValue = numValueOf.intValue();
                }
                this.accessibilityActionsMap.put(Integer.valueOf(iIntValue), string);
                info.b(new w.a(iIntValue, str2));
            }
        }
        ReadableMap readableMap3 = (ReadableMap) host.getTag(R.id.accessibility_value);
        if (readableMap3 != null && readableMap3.hasKey("min") && readableMap3.hasKey("now") && readableMap3.hasKey("max")) {
            Dynamic dynamic = readableMap3.getDynamic("min");
            Dynamic dynamic2 = readableMap3.getDynamic("now");
            Dynamic dynamic3 = readableMap3.getDynamic("max");
            ReadableType type = dynamic.getType();
            ReadableType readableType = ReadableType.Number;
            if (type == readableType && dynamic2.getType() == readableType && dynamic3.getType() == readableType) {
                int iAsInt = dynamic.asInt();
                int iAsInt2 = dynamic2.asInt();
                int iAsInt3 = dynamic3.asInt();
                if (iAsInt3 > iAsInt && iAsInt2 >= iAsInt && iAsInt3 >= iAsInt2) {
                    info.E0(w.g.d(0, iAsInt, iAsInt3, iAsInt2));
                }
            }
        }
        String str3 = (String) host.getTag(R.id.react_test_id);
        if (str3 != null) {
            info.O0(str3);
        }
        CharSequence charSequenceU = info.u();
        boolean z6 = charSequenceU == null || charSequenceU.length() == 0;
        CharSequence charSequenceE = info.E();
        boolean z7 = z6 && (charSequenceE == null || charSequenceE.length() == 0);
        boolean z8 = (readableArray == null && readableMap == null && tag2 == null && accessibilityRoleFromViewTag == null) ? false : true;
        if (z7 && z8) {
            info.t0(Companion.getTalkbackDescription(host, info));
        }
    }

    @Override // androidx.customview.widget.a
    protected boolean onPerformActionForVirtualView(int i6, int i7, Bundle bundle) {
        return false;
    }

    @Override // androidx.customview.widget.a
    protected void onPopulateNodeForVirtualView(int i6, s.w node) {
        kotlin.jvm.internal.m.f(node, "node");
        node.t0(PointerEventHelper.POINTER_TYPE_UNKNOWN);
        node.l0(new Rect(0, 0, 1, 1));
    }

    @Override // androidx.core.view.C0546a
    public boolean performAccessibilityAction(View host, int i6, Bundle bundle) {
        kotlin.jvm.internal.m.f(host, "host");
        if (i6 == 524288) {
            host.setTag(R.id.accessibility_state_expanded, Boolean.FALSE);
        }
        if (i6 == 262144) {
            host.setTag(R.id.accessibility_state_expanded, Boolean.TRUE);
        }
        if (!this.accessibilityActionsMap.containsKey(Integer.valueOf(i6))) {
            return super.performAccessibilityAction(host, i6, bundle);
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("actionName", this.accessibilityActionsMap.get(Integer.valueOf(i6)));
        Context context = host.getContext();
        kotlin.jvm.internal.m.d(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        if (reactContext.hasActiveReactInstance()) {
            int id = host.getId();
            int surfaceId = UIManagerHelper.getSurfaceId(reactContext);
            UIManager uIManager = UIManagerHelper.getUIManager(reactContext, ViewUtil.getUIManagerType(id));
            if (uIManager != null) {
                uIManager.getEventDispatcher().dispatchEvent(new AccessibilityActionEvent(writableMapCreateMap, surfaceId, id));
            }
        } else {
            ReactSoftExceptionLogger.logSoftException(TAG, new ReactNoCrashSoftException("Cannot get RCTEventEmitter, no CatalystInstance"));
        }
        Object tag = host.getTag(R.id.accessibility_role);
        kotlin.jvm.internal.m.d(tag, "null cannot be cast to non-null type com.facebook.react.uimanager.ReactAccessibilityDelegate.AccessibilityRole");
        AccessibilityRole accessibilityRole = (AccessibilityRole) tag;
        ReadableMap readableMap = (ReadableMap) host.getTag(R.id.accessibility_value);
        if (accessibilityRole != AccessibilityRole.ADJUSTABLE) {
            return true;
        }
        if (i6 != w.a.f17221p.a() && i6 != w.a.f17222q.a()) {
            return true;
        }
        if (readableMap != null && !readableMap.hasKey(ReactTextInputShadowNode.PROP_TEXT)) {
            scheduleAccessibilityEventSender(host);
        }
        return super.performAccessibilityAction(host, i6, bundle);
    }

    protected final s.x superGetAccessibilityNodeProvider(View host) {
        kotlin.jvm.internal.m.f(host, "host");
        return super.getAccessibilityNodeProvider(host);
    }

    private static /* synthetic */ void getAccessibilityEventHandler$annotations() {
    }
}
