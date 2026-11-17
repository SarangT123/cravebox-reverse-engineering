package com.facebook.react.uimanager.events;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.react.R;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class PointerEventHelper {
    public static final String CLICK = "topClick";
    public static final PointerEventHelper INSTANCE = new PointerEventHelper();
    public static final String POINTER_CANCEL = "topPointerCancel";
    public static final String POINTER_DOWN = "topPointerDown";
    public static final String POINTER_ENTER = "topPointerEnter";
    public static final String POINTER_LEAVE = "topPointerLeave";
    public static final String POINTER_MOVE = "topPointerMove";
    public static final String POINTER_OUT = "topPointerOut";
    public static final String POINTER_OVER = "topPointerOver";
    public static final String POINTER_TYPE_MOUSE = "mouse";
    public static final String POINTER_TYPE_PEN = "pen";
    public static final String POINTER_TYPE_TOUCH = "touch";
    public static final String POINTER_TYPE_UNKNOWN = "";
    public static final String POINTER_UP = "topPointerUp";
    public static final int X_FLAG_SUPPORTS_HOVER = 16777216;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class EVENT {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EVENT[] $VALUES;
        public static final EVENT CANCEL = new EVENT("CANCEL", 0);
        public static final EVENT CANCEL_CAPTURE = new EVENT("CANCEL_CAPTURE", 1);
        public static final EVENT CLICK = new EVENT("CLICK", 2);
        public static final EVENT CLICK_CAPTURE = new EVENT("CLICK_CAPTURE", 3);
        public static final EVENT DOWN = new EVENT("DOWN", 4);
        public static final EVENT DOWN_CAPTURE = new EVENT("DOWN_CAPTURE", 5);
        public static final EVENT ENTER = new EVENT("ENTER", 6);
        public static final EVENT ENTER_CAPTURE = new EVENT("ENTER_CAPTURE", 7);
        public static final EVENT LEAVE = new EVENT("LEAVE", 8);
        public static final EVENT LEAVE_CAPTURE = new EVENT("LEAVE_CAPTURE", 9);
        public static final EVENT MOVE = new EVENT("MOVE", 10);
        public static final EVENT MOVE_CAPTURE = new EVENT("MOVE_CAPTURE", 11);
        public static final EVENT UP = new EVENT("UP", 12);
        public static final EVENT UP_CAPTURE = new EVENT("UP_CAPTURE", 13);
        public static final EVENT OUT = new EVENT("OUT", 14);
        public static final EVENT OUT_CAPTURE = new EVENT("OUT_CAPTURE", 15);
        public static final EVENT OVER = new EVENT("OVER", 16);
        public static final EVENT OVER_CAPTURE = new EVENT("OVER_CAPTURE", 17);

        private static final /* synthetic */ EVENT[] $values() {
            return new EVENT[]{CANCEL, CANCEL_CAPTURE, CLICK, CLICK_CAPTURE, DOWN, DOWN_CAPTURE, ENTER, ENTER_CAPTURE, LEAVE, LEAVE_CAPTURE, MOVE, MOVE_CAPTURE, UP, UP_CAPTURE, OUT, OUT_CAPTURE, OVER, OVER_CAPTURE};
        }

        static {
            EVENT[] eventArr$values = $values();
            $VALUES = eventArr$values;
            $ENTRIES = Z4.a.a(eventArr$values);
        }

        private EVENT(String str, int i6) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static EVENT valueOf(String str) {
            return (EVENT) Enum.valueOf(EVENT.class, str);
        }

        public static EVENT[] values() {
            return (EVENT[]) $VALUES.clone();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[EVENT.values().length];
            try {
                iArr[EVENT.DOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EVENT.DOWN_CAPTURE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EVENT.UP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EVENT.UP_CAPTURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EVENT.CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EVENT.CANCEL_CAPTURE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EVENT.CLICK.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EVENT.CLICK_CAPTURE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private PointerEventHelper() {
    }

    public static final int getButtonChange(String pointerType, int i6, int i7) {
        m.f(pointerType, "pointerType");
        int i8 = 0;
        if (m.b(POINTER_TYPE_TOUCH, pointerType)) {
            return 0;
        }
        int i9 = i7 ^ i6;
        if (i9 == 0) {
            return -1;
        }
        if (i9 != 1) {
            i8 = 2;
            if (i9 != 2) {
                if (i9 == 4) {
                    return 1;
                }
                if (i9 != 8) {
                    return i9 != 16 ? -1 : 4;
                }
                return 3;
            }
        }
        return i8;
    }

    public static final int getButtons(String str, String pointerType, int i6) {
        m.f(pointerType, "pointerType");
        if (INSTANCE.isExitEvent(str)) {
            return 0;
        }
        if (m.b(POINTER_TYPE_TOUCH, pointerType)) {
            return 1;
        }
        return i6;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0055 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int getEventCategory(java.lang.String r2) {
        /*
            r0 = 2
            if (r2 != 0) goto L4
            return r0
        L4:
            int r1 = r2.hashCode()
            switch(r1) {
                case -1786514288: goto L4d;
                case -1780335505: goto L44;
                case -1304584214: goto L39;
                case -1304316135: goto L30;
                case -1304250340: goto L27;
                case -1065042973: goto L1e;
                case 383186882: goto L15;
                case 1343400710: goto Lc;
                default: goto Lb;
            }
        Lb:
            goto L55
        Lc:
            java.lang.String r1 = "topPointerOut"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L56
            goto L55
        L15:
            java.lang.String r1 = "topPointerCancel"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L42
            goto L55
        L1e:
            java.lang.String r1 = "topPointerUp"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L42
            goto L55
        L27:
            java.lang.String r1 = "topPointerOver"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L56
            goto L55
        L30:
            java.lang.String r1 = "topPointerMove"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L56
            goto L55
        L39:
            java.lang.String r1 = "topPointerDown"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L42
            goto L55
        L42:
            r2 = 3
            return r2
        L44:
            java.lang.String r1 = "topPointerLeave"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L56
            goto L55
        L4d:
            java.lang.String r1 = "topPointerEnter"
            boolean r2 = r2.equals(r1)
            if (r2 != 0) goto L56
        L55:
            return r0
        L56:
            r2 = 4
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.uimanager.events.PointerEventHelper.getEventCategory(java.lang.String):int");
    }

    public static final double getPressure(int i6, String str) {
        return (INSTANCE.isExitEvent(str) || i6 == 0) ? 0.0d : 0.5d;
    }

    public static final String getW3CPointerType(int i6) {
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? POINTER_TYPE_UNKNOWN : POINTER_TYPE_MOUSE : POINTER_TYPE_PEN : POINTER_TYPE_TOUCH;
    }

    public static final boolean isBubblingEvent(String str) {
        if (str == null) {
            return false;
        }
        switch (str.hashCode()) {
            case -1304584214:
                return str.equals(POINTER_DOWN);
            case -1304316135:
                return str.equals(POINTER_MOVE);
            case -1304250340:
                return str.equals(POINTER_OVER);
            case -1065042973:
                return str.equals(POINTER_UP);
            case 383186882:
                return str.equals(POINTER_CANCEL);
            case 1343400710:
                return str.equals(POINTER_OUT);
            default:
                return false;
        }
    }

    public static final boolean isListening(View view, EVENT event) {
        m.f(event, "event");
        if (view == null) {
            return true;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[event.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                break;
            default:
                Object tag = view.getTag(R.id.pointer_events);
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                if (num == null || (num.intValue() & (1 << event.ordinal())) == 0) {
                }
                break;
        }
        return true;
    }

    public final boolean isExitEvent(String str) {
        if (str == null) {
            return false;
        }
        int iHashCode = str.hashCode();
        return iHashCode != -1780335505 ? iHashCode != -1065042973 ? iHashCode == 1343400710 && str.equals(POINTER_OUT) : str.equals(POINTER_UP) : str.equals(POINTER_LEAVE);
    }

    public final boolean supportsHover(MotionEvent motionEvent) {
        m.f(motionEvent, "motionEvent");
        if ((motionEvent.getFlags() & X_FLAG_SUPPORTS_HOVER) != 0) {
            return true;
        }
        return motionEvent.isFromSource(8194);
    }
}
