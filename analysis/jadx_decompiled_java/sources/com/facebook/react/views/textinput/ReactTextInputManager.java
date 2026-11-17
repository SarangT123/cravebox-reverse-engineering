package com.facebook.react.views.textinput;

import T4.AbstractC0390o;
import T4.E;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.common.mapbuffer.MapBuffer;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.devsupport.StackTraceHelper;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.BackgroundStyleApplicator;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.LengthPercentage;
import com.facebook.react.uimanager.LengthPercentageType;
import com.facebook.react.uimanager.ReactStylesDiffMap;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.ViewDefaults;
import com.facebook.react.uimanager.ViewProps;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.annotations.ReactPropGroup;
import com.facebook.react.uimanager.events.BlurEvent;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.FocusEvent;
import com.facebook.react.uimanager.style.BorderRadiusProp;
import com.facebook.react.uimanager.style.BorderStyle;
import com.facebook.react.uimanager.style.LogicalEdge;
import com.facebook.react.uimanager.w;
import com.facebook.react.uimanager.x;
import com.facebook.react.views.imagehelper.ResourceDrawableIdHelper;
import com.facebook.react.views.scroll.ScrollEventType;
import com.facebook.react.views.text.DefaultStyleValuesUtil;
import com.facebook.react.views.text.ReactBaseTextShadowNode;
import com.facebook.react.views.text.ReactTextUpdate;
import com.facebook.react.views.text.ReactTextViewManagerCallback;
import com.facebook.react.views.text.ReactTypefaceUtils;
import com.facebook.react.views.text.TextAttributeProps;
import com.facebook.react.views.text.TextLayoutManager;
import com.facebook.react.views.text.internal.span.TextInlineImageSpan;
import com.microsoft.codepush.react.BuildConfig;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;
import m5.C1714g;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@ReactModule(name = ReactTextInputManager.REACT_CLASS)
/* loaded from: classes.dex */
public class ReactTextInputManager extends BaseViewManager<ReactEditText, LayoutShadowNode> {
    private static final int AUTOCAPITALIZE_FLAGS = 28672;
    private static final int BLUR_TEXT_INPUT = 2;
    public static final Companion Companion = new Companion(null);
    private static final String[] DRAWABLE_HANDLE_FIELDS;
    private static final String[] DRAWABLE_HANDLE_RESOURCES;
    private static final InputFilter[] EMPTY_FILTERS;
    private static final int FOCUS_TEXT_INPUT = 1;
    private static final int IME_ACTION_ID = 1648;
    private static final int INPUT_TYPE_KEYBOARD_DECIMAL_PAD = 8194;
    private static final int INPUT_TYPE_KEYBOARD_NUMBERED = 12290;
    private static final int INPUT_TYPE_KEYBOARD_NUMBER_PAD = 2;
    private static final String KEYBOARD_TYPE_DECIMAL_PAD = "decimal-pad";
    private static final String KEYBOARD_TYPE_EMAIL_ADDRESS = "email-address";
    private static final String KEYBOARD_TYPE_NUMBER_PAD = "number-pad";
    private static final String KEYBOARD_TYPE_NUMERIC = "numeric";
    private static final String KEYBOARD_TYPE_PHONE_PAD = "phone-pad";
    private static final String KEYBOARD_TYPE_URI = "url";
    private static final String KEYBOARD_TYPE_VISIBLE_PASSWORD = "visible-password";
    public static final String REACT_CLASS = "AndroidTextInput";
    private static final Map<String, String> REACT_PROPS_AUTOFILL_HINTS_MAP;
    private static final int SET_MOST_RECENT_EVENT_COUNT = 3;
    private static final int SET_TEXT_AND_SELECTION = 4;
    private static final String TAG;
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_MOST_RECENT_EVENT_COUNT = 3;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;
    private static final int UNSET = -1;
    private ReactTextViewManagerCallback reactTextViewManagerCallback;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void checkPasswordType(ReactEditText reactEditText) {
            if ((reactEditText.getStagedInputType() & ReactTextInputManager.INPUT_TYPE_KEYBOARD_NUMBERED) == 0 || (reactEditText.getStagedInputType() & IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT) == 0) {
                return;
            }
            updateStagedInputTypeFlag(reactEditText, IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, 16);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final EventDispatcher getEventDispatcher(ReactContext reactContext, ReactEditText reactEditText) {
            return UIManagerHelper.getEventDispatcherForReactTag(reactContext, reactEditText.getId());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean shouldHideCursorForEmailTextInput() {
            String MANUFACTURER = Build.MANUFACTURER;
            kotlin.jvm.internal.m.e(MANUFACTURER, "MANUFACTURER");
            String lowerCase = MANUFACTURER.toLowerCase(Locale.ROOT);
            kotlin.jvm.internal.m.e(lowerCase, "toLowerCase(...)");
            return Build.VERSION.SDK_INT == 29 && AbstractC1715h.N(lowerCase, "xiaomi", false, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void updateStagedInputTypeFlag(ReactEditText reactEditText, int i6, int i7) {
            reactEditText.setStagedInputType(((~i6) & reactEditText.getStagedInputType()) | i7);
        }

        public final String getTAG() {
            return ReactTextInputManager.TAG;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = ReactTextInputManager.class.getSimpleName();
        kotlin.jvm.internal.m.e(simpleName, "getSimpleName(...)");
        TAG = simpleName;
        REACT_PROPS_AUTOFILL_HINTS_MAP = E.j(S4.o.a("birthdate-day", "birthDateDay"), S4.o.a("birthdate-full", "birthDateFull"), S4.o.a("birthdate-month", "birthDateMonth"), S4.o.a("birthdate-year", "birthDateYear"), S4.o.a("cc-csc", "creditCardSecurityCode"), S4.o.a("cc-exp", "creditCardExpirationDate"), S4.o.a("cc-exp-day", "creditCardExpirationDay"), S4.o.a("cc-exp-month", "creditCardExpirationMonth"), S4.o.a("cc-exp-year", "creditCardExpirationYear"), S4.o.a("cc-number", "creditCardNumber"), S4.o.a("email", "emailAddress"), S4.o.a("gender", "gender"), S4.o.a(StackTraceHelper.NAME_KEY, "personName"), S4.o.a("name-family", "personFamilyName"), S4.o.a("name-given", "personGivenName"), S4.o.a("name-middle", "personMiddleName"), S4.o.a("name-middle-initial", "personMiddleInitial"), S4.o.a("name-prefix", "personNamePrefix"), S4.o.a("name-suffix", "personNameSuffix"), S4.o.a("password", "password"), S4.o.a("password-new", "newPassword"), S4.o.a("postal-address", "postalAddress"), S4.o.a("postal-address-country", "addressCountry"), S4.o.a("postal-address-extended", "extendedAddress"), S4.o.a("postal-address-extended-postal-code", "extendedPostalCode"), S4.o.a("postal-address-locality", "addressLocality"), S4.o.a("postal-address-region", "addressRegion"), S4.o.a("postal-code", "postalCode"), S4.o.a("street-address", "streetAddress"), S4.o.a("sms-otp", "smsOTPCode"), S4.o.a("tel", "phoneNumber"), S4.o.a("tel-country-code", "phoneCountryCode"), S4.o.a("tel-national", "phoneNational"), S4.o.a("tel-device", "phoneNumberDevice"), S4.o.a("username", "username"), S4.o.a("username-new", "newUsername"));
        EMPTY_FILTERS = new InputFilter[0];
        DRAWABLE_HANDLE_RESOURCES = new String[]{"mTextSelectHandleLeftRes", "mTextSelectHandleRightRes", "mTextSelectHandleRes"};
        DRAWABLE_HANDLE_FIELDS = new String[]{"mSelectHandleLeft", "mSelectHandleRight", "mSelectHandleCenter"};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addEventEmitters$lambda$2(ThemedReactContext themedReactContext, ReactEditText reactEditText, View view, boolean z6) {
        int surfaceId = themedReactContext.getSurfaceId();
        EventDispatcher eventDispatcher = Companion.getEventDispatcher(themedReactContext, reactEditText);
        if (z6) {
            if (eventDispatcher != null) {
                eventDispatcher.dispatchEvent(new FocusEvent(surfaceId, reactEditText.getId()));
            }
        } else {
            if (eventDispatcher != null) {
                eventDispatcher.dispatchEvent(new BlurEvent(surfaceId, reactEditText.getId()));
            }
            if (eventDispatcher != null) {
                eventDispatcher.dispatchEvent(new ReactTextInputEndEditingEvent(surfaceId, reactEditText.getId(), String.valueOf(reactEditText.getText())));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean addEventEmitters$lambda$3(ReactEditText reactEditText, ThemedReactContext themedReactContext, TextView textView, int i6, KeyEvent keyEvent) {
        EventDispatcher eventDispatcher;
        if ((i6 & 255) == 0 && i6 != 0) {
            return true;
        }
        boolean zIsMultiline$ReactAndroid_release = reactEditText.isMultiline$ReactAndroid_release();
        boolean zShouldSubmitOnReturn = reactEditText.shouldSubmitOnReturn();
        boolean zShouldBlurOnReturn = reactEditText.shouldBlurOnReturn();
        if (zShouldSubmitOnReturn && (eventDispatcher = Companion.getEventDispatcher(themedReactContext, reactEditText)) != null) {
            eventDispatcher.dispatchEvent(new ReactTextInputSubmitEditingEvent(themedReactContext.getSurfaceId(), reactEditText.getId(), String.valueOf(reactEditText.getText())));
        }
        if (zShouldBlurOnReturn) {
            reactEditText.clearFocusAndMaybeRefocus$ReactAndroid_release();
        }
        return zShouldBlurOnReturn || zShouldSubmitOnReturn || !zIsMultiline$ReactAndroid_release || i6 == 5 || i6 == 7;
    }

    private final ReactTextUpdate getReactTextUpdate(String str, int i6) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) str);
        return new ReactTextUpdate(spannableStringBuilder, i6, false, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0);
    }

    private final void setAutofillHints(ReactEditText reactEditText, String... strArr) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        reactEditText.setAutofillHints((String[]) Arrays.copyOf(strArr, strArr.length));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return E.j(S4.o.a("focusTextInput", 1), S4.o.a("blurTextInput", 2));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomBubblingEventTypeConstants = super.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants == null) {
            exportedCustomBubblingEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomBubblingEventTypeConstants.putAll(E.j(S4.o.a("topSubmitEditing", E.e(S4.o.a("phasedRegistrationNames", E.j(S4.o.a("bubbled", "onSubmitEditing"), S4.o.a("captured", "onSubmitEditingCapture"))))), S4.o.a("topEndEditing", E.e(S4.o.a("phasedRegistrationNames", E.j(S4.o.a("bubbled", "onEndEditing"), S4.o.a("captured", "onEndEditingCapture"))))), S4.o.a(ReactTextInputKeyPressEvent.EVENT_NAME, E.e(S4.o.a("phasedRegistrationNames", E.j(S4.o.a("bubbled", "onKeyPress"), S4.o.a("captured", "onKeyPressCapture")))))));
        return exportedCustomBubblingEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(E.e(S4.o.a(ScrollEventType.Companion.getJSEventName(ScrollEventType.SCROLL), E.e(S4.o.a("registrationName", "onScroll")))));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        return E.e(S4.o.a("AutoCapitalizationType", E.j(S4.o.a(ViewProps.NONE, 0), S4.o.a("characters", 4096), S4.o.a("words", 8192), S4.o.a("sentences", 16384))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    protected final ReactTextViewManagerCallback getReactTextViewManagerCallback() {
        return this.reactTextViewManagerCallback;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<? extends LayoutShadowNode> getShadowNodeClass() {
        return ReactTextInputShadowNode.class;
    }

    @ReactProp(name = "acceptDragAndDropTypes")
    public final void setAcceptDragAndDropTypes(ReactEditText view, ReadableArray readableArray) {
        kotlin.jvm.internal.m.f(view, "view");
        if (readableArray == null) {
            view.setDragAndDropFilter(null);
            return;
        }
        ArrayList arrayList = new ArrayList();
        int size = readableArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            String string = readableArray.getString(i6);
            if (string != null) {
                arrayList.add(string);
            }
        }
        view.setDragAndDropFilter(arrayList);
    }

    @ReactProp(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = ViewProps.ALLOW_FONT_SCALING)
    public final void setAllowFontScaling(ReactEditText view, boolean z6) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setAllowFontScaling(z6);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    @com.facebook.react.uimanager.annotations.ReactProp(name = "autoCapitalize")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setAutoCapitalize(com.facebook.react.views.textinput.ReactEditText r4, com.facebook.react.bridge.Dynamic r5) {
        /*
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.m.f(r4, r0)
            java.lang.String r0 = "autoCapitalize"
            kotlin.jvm.internal.m.f(r5, r0)
            com.facebook.react.bridge.ReadableType r0 = r5.getType()
            com.facebook.react.bridge.ReadableType r1 = com.facebook.react.bridge.ReadableType.Number
            if (r0 != r1) goto L17
            int r5 = r5.asInt()
            goto L58
        L17:
            com.facebook.react.bridge.ReadableType r0 = r5.getType()
            com.facebook.react.bridge.ReadableType r1 = com.facebook.react.bridge.ReadableType.String
            r2 = 16384(0x4000, float:2.2959E-41)
            if (r0 != r1) goto L41
            java.lang.String r5 = r5.asString()
            if (r5 == 0) goto L41
            int r0 = r5.hashCode()
            switch(r0) {
                case 3387192: goto L4f;
                case 113318569: goto L43;
                case 490141296: goto L3b;
                case 1245424234: goto L2f;
                default: goto L2e;
            }
        L2e:
            goto L41
        L2f:
            java.lang.String r0 = "characters"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L38
            goto L41
        L38:
            r5 = 4096(0x1000, float:5.74E-42)
            goto L58
        L3b:
            java.lang.String r0 = "sentences"
            boolean r5 = r5.equals(r0)
        L41:
            r5 = r2
            goto L58
        L43:
            java.lang.String r0 = "words"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L4c
            goto L41
        L4c:
            r5 = 8192(0x2000, float:1.148E-41)
            goto L58
        L4f:
            java.lang.String r0 = "none"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L41
            r5 = 0
        L58:
            com.facebook.react.views.textinput.ReactTextInputManager$Companion r0 = com.facebook.react.views.textinput.ReactTextInputManager.Companion
            r1 = 28672(0x7000, float:4.0178E-41)
            com.facebook.react.views.textinput.ReactTextInputManager.Companion.access$updateStagedInputTypeFlag(r0, r4, r1, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setAutoCapitalize(com.facebook.react.views.textinput.ReactEditText, com.facebook.react.bridge.Dynamic):void");
    }

    @ReactProp(name = "autoCorrect")
    public final void setAutoCorrect(ReactEditText view, Boolean bool) {
        kotlin.jvm.internal.m.f(view, "view");
        Companion.updateStagedInputTypeFlag(view, 557056, kotlin.jvm.internal.m.b(bool, Boolean.TRUE) ? 32768 : kotlin.jvm.internal.m.b(bool, Boolean.FALSE) ? 524288 : 0);
    }

    @ReactProp(defaultBoolean = false, name = "autoFocus")
    public final void setAutoFocus(ReactEditText view, boolean z6) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setAutoFocus(z6);
    }

    @ReactPropGroup(customType = "Color", names = {ViewProps.BORDER_COLOR, ViewProps.BORDER_LEFT_COLOR, ViewProps.BORDER_RIGHT_COLOR, ViewProps.BORDER_TOP_COLOR, ViewProps.BORDER_BOTTOM_COLOR})
    public final void setBorderColor(ReactEditText view, int i6, Integer num) {
        kotlin.jvm.internal.m.f(view, "view");
        BackgroundStyleApplicator.setBorderColor(view, LogicalEdge.ALL, num);
    }

    @ReactPropGroup(defaultFloat = Float.NaN, names = {ViewProps.BORDER_RADIUS, ViewProps.BORDER_TOP_LEFT_RADIUS, ViewProps.BORDER_TOP_RIGHT_RADIUS, ViewProps.BORDER_BOTTOM_RIGHT_RADIUS, ViewProps.BORDER_BOTTOM_LEFT_RADIUS})
    public final void setBorderRadius(ReactEditText view, int i6, float f6) {
        kotlin.jvm.internal.m.f(view, "view");
        BackgroundStyleApplicator.setBorderRadius(view, (BorderRadiusProp) BorderRadiusProp.getEntries().get(i6), Float.isNaN(f6) ? null : new LengthPercentage(f6, LengthPercentageType.POINT));
    }

    @ReactProp(name = "borderStyle")
    public final void setBorderStyle(ReactEditText view, String str) {
        kotlin.jvm.internal.m.f(view, "view");
        BackgroundStyleApplicator.setBorderStyle(view, str != null ? BorderStyle.Companion.fromString(str) : null);
    }

    @ReactPropGroup(defaultFloat = Float.NaN, names = {ViewProps.BORDER_WIDTH, ViewProps.BORDER_LEFT_WIDTH, ViewProps.BORDER_RIGHT_WIDTH, ViewProps.BORDER_TOP_WIDTH, ViewProps.BORDER_BOTTOM_WIDTH})
    public final void setBorderWidth(ReactEditText view, int i6, float f6) {
        kotlin.jvm.internal.m.f(view, "view");
        BackgroundStyleApplicator.setBorderWidth(view, (LogicalEdge) LogicalEdge.getEntries().get(i6), Float.valueOf(f6));
    }

    @ReactProp(defaultBoolean = false, name = "caretHidden")
    public final void setCaretHidden(ReactEditText view, boolean z6) {
        kotlin.jvm.internal.m.f(view, "view");
        if (view.getStagedInputType() == 32 && Companion.shouldHideCursorForEmailTextInput()) {
            return;
        }
        view.setCursorVisible(!z6);
    }

    @ReactProp(customType = "Color", name = ViewProps.COLOR)
    public final void setColor(ReactEditText view, Integer num) {
        kotlin.jvm.internal.m.f(view, "view");
        if (num != null) {
            view.setTextColor(num.intValue());
            return;
        }
        Context context = view.getContext();
        kotlin.jvm.internal.m.e(context, "getContext(...)");
        ColorStateList defaultTextColor = DefaultStyleValuesUtil.getDefaultTextColor(context);
        if (defaultTextColor != null) {
            view.setTextColor(defaultTextColor);
            return;
        }
        Context context2 = view.getContext();
        ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Could not get default text color from View Context: " + (context2 != null ? context2.getClass().getCanonicalName() : "null")));
    }

    @ReactProp(defaultBoolean = false, name = "contextMenuHidden")
    public final void setContextMenuHidden(ReactEditText view, boolean z6) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setContextMenuHidden(z6);
    }

    @ReactProp(customType = "Color", name = "cursorColor")
    public final void setCursorColor(ReactEditText view, Integer num) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        kotlin.jvm.internal.m.f(view, "view");
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 29) {
            Drawable textCursorDrawable = view.getTextCursorDrawable();
            if (textCursorDrawable != null) {
                if (num != null) {
                    x.a();
                    textCursorDrawable.setColorFilter(w.a(num.intValue(), BlendMode.SRC_IN));
                } else {
                    textCursorDrawable.clearColorFilter();
                }
                view.setTextCursorDrawable(textCursorDrawable);
                return;
            }
            return;
        }
        if (i6 == 28) {
            return;
        }
        try {
            Field declaredField = view.getClass().getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i7 = declaredField.getInt(view);
            if (i7 == 0) {
                return;
            }
            Drawable drawableE = androidx.core.content.a.e(view.getContext(), i7);
            Drawable drawableMutate = drawableE != null ? drawableE.mutate() : null;
            if (drawableMutate == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (num != null) {
                drawableMutate.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
            } else {
                drawableMutate.clearColorFilter();
            }
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(view);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            declaredField3.set(obj, new Drawable[]{drawableMutate, drawableMutate});
        } catch (IllegalAccessException | NoSuchFieldException unused) {
        }
    }

    @ReactProp(defaultBoolean = false, name = "disableFullscreenUI")
    public final void setDisableFullscreenUI(ReactEditText view, boolean z6) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setDisableFullscreenUI(z6);
    }

    @ReactProp(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = "editable")
    public final void setEditable(ReactEditText view, boolean z6) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setEnabled(z6);
    }

    @ReactProp(name = ViewProps.FONT_FAMILY)
    public final void setFontFamily(ReactEditText view, String str) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setFontFamily(str);
    }

    @ReactProp(defaultFloat = ViewDefaults.FONT_SIZE_SP, name = ViewProps.FONT_SIZE)
    public final void setFontSize(ReactEditText view, float f6) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setFontSize(f6);
    }

    @ReactProp(name = ViewProps.FONT_STYLE)
    public final void setFontStyle(ReactEditText view, String str) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setFontStyle(str);
    }

    @ReactProp(name = ViewProps.FONT_VARIANT)
    public final void setFontVariant(ReactEditText view, ReadableArray readableArray) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setFontFeatureSettings(ReactTypefaceUtils.parseFontVariant(readableArray));
    }

    @ReactProp(name = ViewProps.FONT_WEIGHT)
    public final void setFontWeight(ReactEditText view, String str) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setFontWeight(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004c  */
    @com.facebook.react.uimanager.annotations.ReactProp(name = "importantForAutofill")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setImportantForAutofill(com.facebook.react.views.textinput.ReactEditText r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.m.f(r3, r0)
            if (r4 == 0) goto L4c
            int r0 = r4.hashCode()
            r1 = 3521(0xdc1, float:4.934E-42)
            if (r0 == r1) goto L41
            r1 = 119527(0x1d2e7, float:1.67493E-40)
            if (r0 == r1) goto L36
            r1 = 1723649149(0x66bccc7d, float:4.4578852E23)
            if (r0 == r1) goto L2a
            r1 = 1828836387(0x6d01d423, float:2.5112515E27)
            if (r0 == r1) goto L1f
            goto L4c
        L1f:
            java.lang.String r0 = "yesExcludeDescendants"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L28
            goto L4c
        L28:
            r4 = 4
            goto L4d
        L2a:
            java.lang.String r0 = "noExcludeDescendants"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L33
            goto L4c
        L33:
            r4 = 8
            goto L4d
        L36:
            java.lang.String r0 = "yes"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L3f
            goto L4c
        L3f:
            r4 = 1
            goto L4d
        L41:
            java.lang.String r0 = "no"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L4a
            goto L4c
        L4a:
            r4 = 2
            goto L4d
        L4c:
            r4 = 0
        L4d:
            r2.setImportantForAutofill(r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setImportantForAutofill(com.facebook.react.views.textinput.ReactEditText, java.lang.String):void");
    }

    @ReactProp(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = ViewProps.INCLUDE_FONT_PADDING)
    public final void setIncludeFontPadding(ReactEditText view, boolean z6) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setIncludeFontPadding(z6);
    }

    @ReactProp(name = "inlineImageLeft")
    public final void setInlineImageLeft(ReactEditText view, String str) {
        kotlin.jvm.internal.m.f(view, "view");
        Context context = view.getContext();
        kotlin.jvm.internal.m.e(context, "getContext(...)");
        view.setCompoundDrawablesWithIntrinsicBounds(ResourceDrawableIdHelper.getResourceDrawableId(context, str), 0, 0, 0);
    }

    @ReactProp(name = "inlineImagePadding")
    public final void setInlineImagePadding(ReactEditText view, int i6) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setCompoundDrawablePadding(i6);
    }

    @ReactProp(name = "keyboardType")
    public final void setKeyboardType(ReactEditText view, String str) {
        kotlin.jvm.internal.m.f(view, "view");
        int i6 = 1;
        if (AbstractC1715h.w(KEYBOARD_TYPE_NUMERIC, str, true)) {
            i6 = INPUT_TYPE_KEYBOARD_NUMBERED;
        } else if (AbstractC1715h.w(KEYBOARD_TYPE_NUMBER_PAD, str, true)) {
            i6 = 2;
        } else if (AbstractC1715h.w(KEYBOARD_TYPE_DECIMAL_PAD, str, true)) {
            i6 = INPUT_TYPE_KEYBOARD_DECIMAL_PAD;
        } else if (AbstractC1715h.w(KEYBOARD_TYPE_EMAIL_ADDRESS, str, true)) {
            if (Companion.shouldHideCursorForEmailTextInput()) {
                view.setCursorVisible(false);
            }
            i6 = 33;
        } else if (AbstractC1715h.w(KEYBOARD_TYPE_PHONE_PAD, str, true)) {
            i6 = 3;
        } else if (AbstractC1715h.w(KEYBOARD_TYPE_VISIBLE_PASSWORD, str, true)) {
            i6 = 144;
        } else if (AbstractC1715h.w(KEYBOARD_TYPE_URI, str, true)) {
            i6 = 16;
        }
        Companion companion = Companion;
        companion.updateStagedInputTypeFlag(view, 15, i6);
        companion.checkPasswordType(view);
    }

    @ReactProp(defaultFloat = 0.0f, name = ViewProps.LETTER_SPACING)
    public final void setLetterSpacing(ReactEditText view, float f6) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setLetterSpacingPt(f6);
    }

    @ReactProp(defaultFloat = 0.0f, name = ViewProps.LINE_HEIGHT)
    public final void setLineHeight(ReactEditText view, int i6) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setLineHeight(i6);
    }

    @ReactProp(defaultFloat = Float.NaN, name = ViewProps.MAX_FONT_SIZE_MULTIPLIER)
    public final void setMaxFontSizeMultiplier(ReactEditText view, float f6) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setMaxFontSizeMultiplier(f6);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0046 A[PHI: r1
      0x0046: PHI (r1v10 android.text.InputFilter[]) = (r1v8 android.text.InputFilter[]), (r1v0 android.text.InputFilter[]), (r1v0 android.text.InputFilter[]) binds: [B:31:0x006f, B:8:0x0017, B:16:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @com.facebook.react.uimanager.annotations.ReactProp(name = "maxLength")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setMaxLength(com.facebook.react.views.textinput.ReactEditText r8, java.lang.Integer r9) {
        /*
            r7 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.m.f(r8, r0)
            android.text.InputFilter[] r0 = r8.getFilters()
            android.text.InputFilter[] r1 = com.facebook.react.views.textinput.ReactTextInputManager.EMPTY_FILTERS
            r2 = 1
            r3 = 0
            if (r9 != 0) goto L48
            kotlin.jvm.internal.m.c(r0)
            int r9 = r0.length
            if (r9 != 0) goto L16
            goto L17
        L16:
            r2 = r3
        L17:
            if (r2 != 0) goto L46
            java.util.LinkedList r9 = new java.util.LinkedList
            r9.<init>()
            java.util.Iterator r0 = kotlin.jvm.internal.AbstractC1648c.a(r0)
        L22:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L36
            java.lang.Object r2 = r0.next()
            android.text.InputFilter r2 = (android.text.InputFilter) r2
            boolean r4 = r2 instanceof android.text.InputFilter.LengthFilter
            if (r4 != 0) goto L22
            r9.add(r2)
            goto L22
        L36:
            boolean r0 = r9.isEmpty()
            if (r0 != 0) goto L46
            android.text.InputFilter[] r0 = new android.text.InputFilter[r3]
            java.lang.Object[] r9 = r9.toArray(r0)
            r0 = r9
            android.text.InputFilter[] r0 = (android.text.InputFilter[]) r0
            goto L91
        L46:
            r0 = r1
            goto L91
        L48:
            kotlin.jvm.internal.m.c(r0)
            int r1 = r0.length
            if (r1 != 0) goto L50
            r1 = r2
            goto L51
        L50:
            r1 = r3
        L51:
            if (r1 != 0) goto L84
            int r1 = r0.length
            r4 = r3
            r5 = r4
        L56:
            if (r4 >= r1) goto L6d
            r6 = r0[r4]
            boolean r6 = r6 instanceof android.text.InputFilter.LengthFilter
            if (r6 == 0) goto L6a
            android.text.InputFilter$LengthFilter r5 = new android.text.InputFilter$LengthFilter
            int r6 = r9.intValue()
            r5.<init>(r6)
            r0[r4] = r5
            r5 = r2
        L6a:
            int r4 = r4 + 1
            goto L56
        L6d:
            if (r5 != 0) goto L91
            int r1 = r0.length
            int r1 = r1 + r2
            android.text.InputFilter[] r1 = new android.text.InputFilter[r1]
            int r2 = r0.length
            java.lang.System.arraycopy(r0, r3, r1, r3, r2)
            int r2 = r0.length
            android.text.InputFilter$LengthFilter r3 = new android.text.InputFilter$LengthFilter
            int r9 = r9.intValue()
            r3.<init>(r9)
            r0[r2] = r3
            goto L46
        L84:
            android.text.InputFilter[] r0 = new android.text.InputFilter[r2]
            android.text.InputFilter$LengthFilter r1 = new android.text.InputFilter$LengthFilter
            int r9 = r9.intValue()
            r1.<init>(r9)
            r0[r3] = r1
        L91:
            r8.setFilters(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setMaxLength(com.facebook.react.views.textinput.ReactEditText, java.lang.Integer):void");
    }

    @ReactProp(defaultBoolean = false, name = "multiline")
    public final void setMultiline(ReactEditText view, boolean z6) {
        kotlin.jvm.internal.m.f(view, "view");
        Companion.updateStagedInputTypeFlag(view, z6 ? 0 : 131072, z6 ? 131072 : 0);
    }

    @ReactProp(defaultInt = 1, name = ViewProps.NUMBER_OF_LINES)
    public final void setNumLines(ReactEditText view, int i6) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setLines(i6);
    }

    @ReactProp(defaultBoolean = false, name = "onContentSizeChange")
    public final void setOnContentSizeChange(ReactEditText view, boolean z6) {
        kotlin.jvm.internal.m.f(view, "view");
        if (z6) {
            view.setContentSizeWatcher(new ReactTextContentSizeWatcher(view));
        } else {
            view.setContentSizeWatcher(null);
        }
    }

    @ReactProp(defaultBoolean = false, name = "onKeyPress")
    public final void setOnKeyPress(ReactEditText view, boolean z6) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setOnKeyPress(z6);
    }

    @ReactProp(defaultBoolean = false, name = "onScroll")
    public final void setOnScroll(ReactEditText view, boolean z6) {
        kotlin.jvm.internal.m.f(view, "view");
        if (z6) {
            view.setScrollWatcher(new ReactTextScrollWatcher(view));
        } else {
            view.setScrollWatcher(null);
        }
    }

    @ReactProp(defaultBoolean = false, name = "onSelectionChange")
    public final void setOnSelectionChange(ReactEditText view, boolean z6) {
        kotlin.jvm.internal.m.f(view, "view");
        if (z6) {
            view.setSelectionWatcher$ReactAndroid_release(new ReactTextSelectionWatcher(view));
        } else {
            view.setSelectionWatcher$ReactAndroid_release(null);
        }
    }

    @ReactProp(name = ViewProps.OVERFLOW)
    public final void setOverflow(ReactEditText view, String str) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setOverflow(str);
    }

    @ReactProp(name = ReactTextInputShadowNode.PROP_PLACEHOLDER)
    public final void setPlaceholder(ReactEditText view, String str) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setPlaceholder(str);
    }

    @ReactProp(customType = "Color", name = "placeholderTextColor")
    public final void setPlaceholderTextColor(ReactEditText view, Integer num) {
        kotlin.jvm.internal.m.f(view, "view");
        if (num != null) {
            view.setHintTextColor(num.intValue());
            return;
        }
        Context context = view.getContext();
        kotlin.jvm.internal.m.e(context, "getContext(...)");
        view.setHintTextColor(DefaultStyleValuesUtil.getDefaultTextColorHint(context));
    }

    protected final void setReactTextViewManagerCallback(ReactTextViewManagerCallback reactTextViewManagerCallback) {
        this.reactTextViewManagerCallback = reactTextViewManagerCallback;
    }

    @ReactProp(name = "returnKeyLabel")
    public final void setReturnKeyLabel(ReactEditText view, String str) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setImeActionLabel(str, IME_ACTION_ID);
    }

    @ReactProp(name = "returnKeyType")
    public final void setReturnKeyType(ReactEditText view, String str) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setReturnKeyType(str);
    }

    @ReactProp(defaultBoolean = false, name = "secureTextEntry")
    public final void setSecureTextEntry(ReactEditText view, boolean z6) {
        kotlin.jvm.internal.m.f(view, "view");
        Companion companion = Companion;
        companion.updateStagedInputTypeFlag(view, 144, z6 ? IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT : 0);
        companion.checkPasswordType(view);
    }

    @ReactProp(defaultBoolean = false, name = "selectTextOnFocus")
    public final void setSelectTextOnFocus(ReactEditText view, boolean z6) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setSelectTextOnFocus(z6);
    }

    @ReactProp(customType = "Color", name = "selectionColor")
    public final void setSelectionColor(ReactEditText view, Integer num) {
        kotlin.jvm.internal.m.f(view, "view");
        if (num != null) {
            view.setHighlightColor(num.intValue());
            return;
        }
        Context context = view.getContext();
        kotlin.jvm.internal.m.e(context, "getContext(...)");
        view.setHighlightColor(DefaultStyleValuesUtil.getDefaultTextColorHighlight(context));
    }

    @ReactProp(customType = "Color", name = "selectionHandleColor")
    public final void setSelectionHandleColor(ReactEditText view, Integer num) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int i6;
        kotlin.jvm.internal.m.f(view, "view");
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 29) {
            Drawable textSelectHandle = view.getTextSelectHandle();
            Drawable drawableMutate = textSelectHandle != null ? textSelectHandle.mutate() : null;
            if (drawableMutate == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Drawable textSelectHandleLeft = view.getTextSelectHandleLeft();
            Drawable drawableMutate2 = textSelectHandleLeft != null ? textSelectHandleLeft.mutate() : null;
            if (drawableMutate2 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Drawable textSelectHandleRight = view.getTextSelectHandleRight();
            Drawable drawableMutate3 = textSelectHandleRight != null ? textSelectHandleRight.mutate() : null;
            if (drawableMutate3 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (num != null) {
                x.a();
                BlendModeColorFilter blendModeColorFilterA = w.a(num.intValue(), BlendMode.SRC_IN);
                drawableMutate.setColorFilter(blendModeColorFilterA);
                drawableMutate2.setColorFilter(blendModeColorFilterA);
                drawableMutate3.setColorFilter(blendModeColorFilterA);
            } else {
                drawableMutate.clearColorFilter();
                drawableMutate2.clearColorFilter();
                drawableMutate3.clearColorFilter();
            }
            view.setTextSelectHandle(drawableMutate);
            view.setTextSelectHandleLeft(drawableMutate2);
            view.setTextSelectHandleRight(drawableMutate3);
            return;
        }
        if (i7 == 28) {
            return;
        }
        int length = DRAWABLE_HANDLE_RESOURCES.length;
        for (int i8 = 0; i8 < length; i8++) {
            try {
                Field declaredField = view.getClass().getDeclaredField(DRAWABLE_HANDLE_RESOURCES[i8]);
                declaredField.setAccessible(true);
                i6 = declaredField.getInt(view);
            } catch (IllegalAccessException | NoSuchFieldException unused) {
            }
            if (i6 == 0) {
                return;
            }
            Drawable drawableE = androidx.core.content.a.e(view.getContext(), i6);
            Drawable drawableMutate4 = drawableE != null ? drawableE.mutate() : null;
            if (drawableMutate4 == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (num != null) {
                drawableMutate4.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
            } else {
                drawableMutate4.clearColorFilter();
            }
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(view);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            Field declaredField3 = obj.getClass().getDeclaredField(DRAWABLE_HANDLE_FIELDS[i8]);
            declaredField3.setAccessible(true);
            declaredField3.set(obj, drawableMutate4);
        }
    }

    @ReactProp(name = "submitBehavior")
    public final void setSubmitBehavior(ReactEditText view, String str) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setSubmitBehavior(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004f, code lost:
    
        if (r7.equals("auto") == false) goto L31;
     */
    @com.facebook.react.uimanager.annotations.ReactProp(name = com.facebook.react.uimanager.ViewProps.TEXT_ALIGN)
    @android.annotation.SuppressLint({"WrongConstant"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextAlign(com.facebook.react.views.textinput.ReactEditText r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.m.f(r6, r0)
            java.lang.String r0 = "justify"
            boolean r0 = kotlin.jvm.internal.m.b(r0, r7)
            r1 = 3
            r2 = 1
            r3 = 26
            if (r0 == 0) goto L1c
            int r7 = android.os.Build.VERSION.SDK_INT
            if (r7 < r3) goto L18
            com.facebook.react.views.textinput.p.a(r6, r2)
        L18:
            r6.setGravityHorizontal$ReactAndroid_release(r1)
            return
        L1c:
            int r0 = android.os.Build.VERSION.SDK_INT
            r4 = 0
            if (r0 < r3) goto L24
            com.facebook.react.views.textinput.p.a(r6, r4)
        L24:
            if (r7 == 0) goto L78
            int r0 = r7.hashCode()
            switch(r0) {
                case -1364013995: goto L52;
                case 3005871: goto L49;
                case 3317767: goto L3c;
                case 108511772: goto L2e;
                default: goto L2d;
            }
        L2d:
            goto L5a
        L2e:
            java.lang.String r0 = "right"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L37
            goto L5a
        L37:
            r7 = 5
            r6.setGravityHorizontal$ReactAndroid_release(r7)
            return
        L3c:
            java.lang.String r0 = "left"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L45
            goto L5a
        L45:
            r6.setGravityHorizontal$ReactAndroid_release(r1)
            return
        L49:
            java.lang.String r0 = "auto"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L78
            goto L5a
        L52:
            java.lang.String r0 = "center"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L74
        L5a:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Invalid textAlign: "
            r0.append(r1)
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.String r0 = "ReactNative"
            r0.AbstractC1855a.I(r0, r7)
            r6.setGravityHorizontal$ReactAndroid_release(r4)
            return
        L74:
            r6.setGravityHorizontal$ReactAndroid_release(r2)
            return
        L78:
            r6.setGravityHorizontal$ReactAndroid_release(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setTextAlign(com.facebook.react.views.textinput.ReactEditText, java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (r5.equals("auto") == false) goto L22;
     */
    @com.facebook.react.uimanager.annotations.ReactProp(name = com.facebook.react.uimanager.ViewProps.TEXT_ALIGN_VERTICAL)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setTextAlignVertical(com.facebook.react.views.textinput.ReactEditText r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.m.f(r4, r0)
            r0 = 0
            if (r5 == 0) goto L5f
            int r1 = r5.hashCode()
            switch(r1) {
                case -1383228885: goto L37;
                case -1364013995: goto L28;
                case 115029: goto L19;
                case 3005871: goto L10;
                default: goto Lf;
            }
        Lf:
            goto L3f
        L10:
            java.lang.String r1 = "auto"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L5f
            goto L3f
        L19:
            java.lang.String r1 = "top"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L22
            goto L3f
        L22:
            r5 = 48
            r4.setGravityVertical$ReactAndroid_release(r5)
            return
        L28:
            java.lang.String r1 = "center"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L31
            goto L3f
        L31:
            r5 = 16
            r4.setGravityVertical$ReactAndroid_release(r5)
            return
        L37:
            java.lang.String r1 = "bottom"
            boolean r1 = r5.equals(r1)
            if (r1 != 0) goto L59
        L3f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Invalid textAlignVertical: "
            r1.append(r2)
            r1.append(r5)
            java.lang.String r5 = r1.toString()
            java.lang.String r1 = "ReactNative"
            r0.AbstractC1855a.I(r1, r5)
            r4.setGravityVertical$ReactAndroid_release(r0)
            return
        L59:
            r5 = 80
            r4.setGravityVertical$ReactAndroid_release(r5)
            return
        L5f:
            r4.setGravityVertical$ReactAndroid_release(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.textinput.ReactTextInputManager.setTextAlignVertical(com.facebook.react.views.textinput.ReactEditText, java.lang.String):void");
    }

    @ReactProp(name = "autoComplete")
    public final void setTextContentType(ReactEditText view, String str) {
        kotlin.jvm.internal.m.f(view, "view");
        if (str == null) {
            setImportantForAutofill(view, 2);
            return;
        }
        if (kotlin.jvm.internal.m.b("off", str)) {
            setImportantForAutofill(view, 2);
            return;
        }
        Map<String, String> map = REACT_PROPS_AUTOFILL_HINTS_MAP;
        if (!map.containsKey(str)) {
            AbstractC1855a.I("ReactNative", "Invalid autoComplete: " + str);
            setImportantForAutofill(view, 2);
            return;
        }
        String[] strArr = new String[1];
        String str2 = map.get(str);
        if (str2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        strArr[0] = str2;
        setAutofillHints(view, strArr);
    }

    @ReactProp(name = ViewProps.TEXT_DECORATION_LINE)
    public final void setTextDecorationLine(ReactEditText view, String str) {
        List listI;
        kotlin.jvm.internal.m.f(view, "view");
        view.setPaintFlags(view.getPaintFlags() & (-25));
        if (str == null) {
            return;
        }
        List listC = new C1714g(" ").c(str, 0);
        if (listC.isEmpty()) {
            listI = AbstractC0390o.i();
        } else {
            ListIterator listIterator = listC.listIterator(listC.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listI = AbstractC0390o.c0(listC, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listI = AbstractC0390o.i();
        }
        for (String str2 : (String[]) listI.toArray(new String[0])) {
            if (kotlin.jvm.internal.m.b(str2, "underline")) {
                view.setPaintFlags(view.getPaintFlags() | 8);
            } else if (kotlin.jvm.internal.m.b(str2, "line-through")) {
                view.setPaintFlags(view.getPaintFlags() | 16);
            }
        }
    }

    @ReactProp(customType = "Color", name = "underlineColorAndroid")
    public final void setUnderlineColor(ReactEditText view, Integer num) {
        kotlin.jvm.internal.m.f(view, "view");
        Drawable background = view.getBackground();
        if (background == null) {
            return;
        }
        if (background.getConstantState() != null) {
            try {
                Drawable drawableMutate = background.mutate();
                if (drawableMutate == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                background = drawableMutate;
            } catch (NullPointerException e6) {
                AbstractC1855a.n(TAG, "NullPointerException when setting underlineColorAndroid for TextInput", e6);
            }
        }
        if (num == null) {
            background.clearColorFilter();
        } else {
            background.setColorFilter(num.intValue(), PorterDuff.Mode.SRC_IN);
        }
    }

    @ReactProp(defaultBoolean = BuildConfig.IS_NEW_ARCHITECTURE_ENABLED, name = "showSoftInputOnFocus")
    public final void showKeyboardOnFocus(ReactEditText view, boolean z6) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setShowSoftInputOnFocus(z6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(final ThemedReactContext reactContext, final ReactEditText editText) {
        kotlin.jvm.internal.m.f(reactContext, "reactContext");
        kotlin.jvm.internal.m.f(editText, "editText");
        editText.setEventDispatcher(Companion.getEventDispatcher(reactContext, editText));
        editText.addTextChangedListener(new ReactTextInputTextWatcher(reactContext, editText));
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.facebook.react.views.textinput.t
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z6) {
                ReactTextInputManager.addEventEmitters$lambda$2(reactContext, editText, view, z6);
            }
        });
        editText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.facebook.react.views.textinput.u
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i6, KeyEvent keyEvent) {
                return ReactTextInputManager.addEventEmitters$lambda$3(editText, reactContext, textView, i6, keyEvent);
            }
        });
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ReactBaseTextShadowNode createShadowNodeInstance() {
        return new ReactTextInputShadowNode(null, 1, null);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ReactEditText createViewInstance(ThemedReactContext context) {
        kotlin.jvm.internal.m.f(context, "context");
        ReactEditText reactEditText = new ReactEditText(context);
        reactEditText.setInputType(reactEditText.getInputType() & (-131073));
        reactEditText.setReturnKeyType("done");
        reactEditText.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        return reactEditText;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(ReactEditText view) {
        kotlin.jvm.internal.m.f(view, "view");
        super.onAfterUpdateTransaction((ReactTextInputManager) view);
        view.maybeUpdateTypeface();
        view.commitStagedInputType$ReactAndroid_release();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(ReactEditText view, int i6, int i7, int i8, int i9) {
        kotlin.jvm.internal.m.f(view, "view");
        view.setPadding(i6, i7, i8, i9);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(ReactEditText view, Object extraData) {
        kotlin.jvm.internal.m.f(view, "view");
        kotlin.jvm.internal.m.f(extraData, "extraData");
        if (extraData instanceof ReactTextUpdate) {
            ReactTextUpdate reactTextUpdate = (ReactTextUpdate) extraData;
            int paddingLeft = (int) reactTextUpdate.getPaddingLeft();
            int paddingTop = (int) reactTextUpdate.getPaddingTop();
            int paddingRight = (int) reactTextUpdate.getPaddingRight();
            int paddingBottom = (int) reactTextUpdate.getPaddingBottom();
            int length = -1;
            if (paddingLeft != -1 || paddingTop != -1 || paddingRight != -1 || paddingBottom != -1) {
                if (paddingLeft == -1) {
                    paddingLeft = view.getPaddingLeft();
                }
                if (paddingTop == -1) {
                    paddingTop = view.getPaddingTop();
                }
                if (paddingRight == -1) {
                    paddingRight = view.getPaddingRight();
                }
                if (paddingBottom == -1) {
                    paddingBottom = view.getPaddingBottom();
                }
                view.setPadding(paddingLeft, paddingTop, paddingRight, paddingBottom);
            }
            if (reactTextUpdate.containsImages()) {
                TextInlineImageSpan.Companion.possiblyUpdateInlineImageSpans(reactTextUpdate.getText(), view);
            }
            if (view.getSelectionStart() == view.getSelectionEnd()) {
                Editable text = view.getText();
                length = reactTextUpdate.getText().length() - ((text != null ? text.length() : 0) - view.getSelectionStart());
            }
            view.maybeSetTextFromState(reactTextUpdate);
            view.maybeSetSelection(reactTextUpdate.getJsEventCounter(), length, length);
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(ReactEditText view, ReactStylesDiffMap props, StateWrapper stateWrapper) {
        kotlin.jvm.internal.m.f(view, "view");
        kotlin.jvm.internal.m.f(props, "props");
        kotlin.jvm.internal.m.f(stateWrapper, "stateWrapper");
        if (ReactEditText.Companion.getDEBUG_MODE()) {
            AbstractC1855a.m(TAG, "updateState: [" + view.getId() + "]");
        }
        if (view.getStateWrapper() == null) {
            view.setPadding(0, 0, 0, 0);
        }
        view.setStateWrapper(stateWrapper);
        ReadableMapBuffer stateDataMapBuffer = stateWrapper.getStateDataMapBuffer();
        if (stateDataMapBuffer != null) {
            return getReactTextUpdate(view, props, stateDataMapBuffer);
        }
        return null;
    }

    private final void setImportantForAutofill(ReactEditText reactEditText, int i6) {
        if (Build.VERSION.SDK_INT < 26) {
            return;
        }
        reactEditText.setImportantForAutofill(i6);
    }

    public final ReactBaseTextShadowNode createShadowNodeInstance(ReactTextViewManagerCallback reactTextViewManagerCallback) {
        return new ReactTextInputShadowNode(reactTextViewManagerCallback);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ReactEditText reactEditText, int i6, ReadableArray readableArray) {
        kotlin.jvm.internal.m.f(reactEditText, "reactEditText");
        if (i6 == 1) {
            receiveCommand(reactEditText, "focus", readableArray);
        } else if (i6 == 2) {
            receiveCommand(reactEditText, "blur", readableArray);
        } else {
            if (i6 != 4) {
                return;
            }
            receiveCommand(reactEditText, "setTextAndSelection", readableArray);
        }
    }

    public final Object getReactTextUpdate(ReactEditText view, ReactStylesDiffMap props, MapBuffer state) {
        kotlin.jvm.internal.m.f(view, "view");
        kotlin.jvm.internal.m.f(props, "props");
        kotlin.jvm.internal.m.f(state, "state");
        if (state.getCount() == 0) {
            return null;
        }
        MapBuffer mapBuffer = state.getMapBuffer(0);
        MapBuffer mapBuffer2 = state.getMapBuffer(1);
        TextLayoutManager textLayoutManager = TextLayoutManager.INSTANCE;
        Context context = view.getContext();
        kotlin.jvm.internal.m.e(context, "getContext(...)");
        Spannable orCreateSpannableForText = textLayoutManager.getOrCreateSpannableForText(context, mapBuffer, this.reactTextViewManagerCallback);
        TextAttributeProps.Companion companion = TextAttributeProps.Companion;
        return ReactTextUpdate.Companion.buildReactTextUpdateFromState(orCreateSpannableForText, state.getInt(3), companion.getTextAlignment(props, textLayoutManager.isRTL(mapBuffer), view.getGravityHorizontal$ReactAndroid_release()), companion.getTextBreakStrategy(mapBuffer2.getString(2)), companion.getJustificationMode(props, Build.VERSION.SDK_INT >= 26 ? view.getJustificationMode() : 0));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ReactEditText reactEditText, String commandId, ReadableArray readableArray) {
        kotlin.jvm.internal.m.f(reactEditText, "reactEditText");
        kotlin.jvm.internal.m.f(commandId, "commandId");
        switch (commandId.hashCode()) {
            case -1699362314:
                if (!commandId.equals("blurTextInput")) {
                    return;
                }
                break;
            case 3027047:
                if (!commandId.equals("blur")) {
                    return;
                }
                break;
            case 97604824:
                if (!commandId.equals("focus")) {
                    return;
                }
                reactEditText.requestFocusFromJS();
                return;
            case 1427010500:
                if (commandId.equals("setTextAndSelection")) {
                    if (readableArray != null) {
                        int i6 = readableArray.getInt(0);
                        if (i6 == -1) {
                            return;
                        }
                        int i7 = readableArray.getInt(2);
                        int i8 = readableArray.getInt(3);
                        if (i8 == -1) {
                            i8 = i7;
                        }
                        if (!readableArray.isNull(1)) {
                            reactEditText.maybeSetTextFromJS(getReactTextUpdate(readableArray.getString(1), i6));
                        }
                        reactEditText.maybeSetSelection(i6, i7, i8);
                        return;
                    }
                    throw new IllegalStateException("Required value was null.");
                }
                return;
            case 1690703013:
                if (!commandId.equals("focusTextInput")) {
                    return;
                }
                reactEditText.requestFocusFromJS();
                return;
            default:
                return;
        }
        reactEditText.clearFocusFromJS$ReactAndroid_release();
    }
}
