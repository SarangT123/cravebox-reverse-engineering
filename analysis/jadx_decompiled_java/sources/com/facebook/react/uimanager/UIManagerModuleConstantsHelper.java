package com.facebook.react.uimanager;

import com.facebook.react.common.build.ReactBuildConfig;
import com.facebook.react.internal.featureflags.ReactNativeNewArchitectureFeatureFlags;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import m5.AbstractC1715h;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class UIManagerModuleConstantsHelper {
    private static final String BUBBLING_EVENTS_KEY = "bubblingEventTypes";
    private static final String DIRECT_EVENTS_KEY = "directEventTypes";
    public static final UIManagerModuleConstantsHelper INSTANCE = new UIManagerModuleConstantsHelper();
    private static final String TAG = "UIManagerModuleConstantsHelper";

    private UIManagerModuleConstantsHelper() {
    }

    public static final Map<String, Object> getDefaultExportableEventTypes() {
        return T4.E.j(S4.o.a(BUBBLING_EVENTS_KEY, UIManagerModuleConstants.bubblingEventTypeConstants), S4.o.a(DIRECT_EVENTS_KEY, UIManagerModuleConstants.directEventTypeConstants));
    }

    public static final Map<String, Object> internal_createConstants(ViewManagerResolver resolver) {
        kotlin.jvm.internal.m.f(resolver, "resolver");
        return T4.E.m(UIManagerModuleConstants.constants, T4.E.j(S4.o.a("ViewManagerNames", new ArrayList(resolver.getViewManagerNames())), S4.o.a("LazyViewManagersEnabled", Boolean.TRUE)));
    }

    public static final Map<String, Object> internal_createConstantsForViewManager(ViewManager viewManager, Map<String, Object> map, Map<String, Object> map2, Map<String, Object> map3, Map<String, Object> map4) {
        kotlin.jvm.internal.m.f(viewManager, "viewManager");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> exportedCustomBubblingEventTypeConstants = viewManager.getExportedCustomBubblingEventTypeConstants();
        if (exportedCustomBubblingEventTypeConstants != null) {
            if (ReactNativeNewArchitectureFeatureFlags.enableFabricRenderer() && ReactNativeNewArchitectureFeatureFlags.useFabricInterop()) {
                exportedCustomBubblingEventTypeConstants = INSTANCE.normalizeEventTypes$ReactAndroid_release(exportedCustomBubblingEventTypeConstants);
            }
            UIManagerModuleConstantsHelper uIManagerModuleConstantsHelper = INSTANCE;
            uIManagerModuleConstantsHelper.recursiveMerge(map3, exportedCustomBubblingEventTypeConstants);
            uIManagerModuleConstantsHelper.recursiveMerge(exportedCustomBubblingEventTypeConstants, map);
            linkedHashMap.put(BUBBLING_EVENTS_KEY, exportedCustomBubblingEventTypeConstants);
        } else if (map != null) {
            linkedHashMap.put(BUBBLING_EVENTS_KEY, map);
        }
        Map<String, Object> exportedCustomDirectEventTypeConstants = viewManager.getExportedCustomDirectEventTypeConstants();
        UIManagerModuleConstantsHelper uIManagerModuleConstantsHelper2 = INSTANCE;
        String name = viewManager.getName();
        kotlin.jvm.internal.m.e(name, "getName(...)");
        uIManagerModuleConstantsHelper2.validateDirectEventNames(name, exportedCustomDirectEventTypeConstants);
        if (exportedCustomDirectEventTypeConstants != null) {
            if (ReactNativeNewArchitectureFeatureFlags.enableFabricRenderer() && ReactNativeNewArchitectureFeatureFlags.useFabricInterop()) {
                exportedCustomDirectEventTypeConstants = uIManagerModuleConstantsHelper2.normalizeEventTypes$ReactAndroid_release(exportedCustomDirectEventTypeConstants);
            }
            uIManagerModuleConstantsHelper2.recursiveMerge(map4, exportedCustomDirectEventTypeConstants);
            uIManagerModuleConstantsHelper2.recursiveMerge(exportedCustomDirectEventTypeConstants, map2);
            linkedHashMap.put(DIRECT_EVENTS_KEY, exportedCustomDirectEventTypeConstants);
        } else if (map2 != null) {
            linkedHashMap.put(DIRECT_EVENTS_KEY, map2);
        }
        Map<String, Object> exportedViewConstants = viewManager.getExportedViewConstants();
        if (exportedViewConstants != null) {
            linkedHashMap.put("Constants", exportedViewConstants);
        }
        Map<String, Integer> commandsMap = viewManager.getCommandsMap();
        if (commandsMap != null) {
            linkedHashMap.put("Commands", commandsMap);
        }
        Map<String, String> nativeProps = viewManager.getNativeProps();
        if (!nativeProps.isEmpty()) {
            kotlin.jvm.internal.m.c(nativeProps);
            linkedHashMap.put("NativeProps", nativeProps);
        }
        return linkedHashMap;
    }

    private final void recursiveMerge(Map<String, Object> map, Map<String, Object> map2) {
        if (map == null || map2 == null || map2.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Object> entry : map2.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            Object obj = map.get(key);
            if (obj != null && kotlin.jvm.internal.E.f(value) && kotlin.jvm.internal.E.f(obj)) {
                if (!(obj instanceof HashMap)) {
                    HashMap map3 = new HashMap((Map) obj);
                    map.replace(key, kotlin.jvm.internal.E.a(map3));
                    obj = map3;
                }
                Map<String, Object> mapA = kotlin.jvm.internal.E.a(obj);
                kotlin.jvm.internal.m.d(value, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
                recursiveMerge(mapA, kotlin.jvm.internal.E.a(value));
            } else {
                map.put(key, value);
            }
        }
    }

    private final void validateDirectEventNames(String str, Map<String, Object> map) {
        String str2;
        if (!ReactBuildConfig.DEBUG || map == null) {
            return;
        }
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (kotlin.jvm.internal.E.f(value) && (str2 = (String) ((Map) value).get("registrationName")) != null && AbstractC1715h.H(key, ViewProps.TOP, false, 2, null) && AbstractC1715h.H(str2, ViewProps.ON, false, 2, null)) {
                String strSubstring = key.substring(3);
                kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
                String strSubstring2 = str2.substring(2);
                kotlin.jvm.internal.m.e(strSubstring2, "substring(...)");
                if (!kotlin.jvm.internal.m.b(strSubstring, strSubstring2)) {
                    AbstractC1855a.m(TAG, "Direct event name for '" + str + "' doesn't correspond to the naming convention, expected 'topEventName'->'onEventName', got '" + key + "'->'" + str2 + "'");
                }
            }
        }
    }

    public final Map<String, Object> normalizeEventTypes$ReactAndroid_release(Map<String, Object> eventsToNormalize) {
        String strSubstring;
        kotlin.jvm.internal.m.f(eventsToNormalize, "eventsToNormalize");
        HashSet<String> hashSet = new HashSet();
        for (String str : eventsToNormalize.keySet()) {
            if (!AbstractC1715h.H(str, ViewProps.TOP, false, 2, null)) {
                hashSet.add(str);
            }
        }
        if (!(eventsToNormalize instanceof HashMap)) {
            eventsToNormalize = new HashMap(eventsToNormalize);
        }
        for (String str2 : hashSet) {
            Object obj = eventsToNormalize.get(str2);
            if (obj == null) {
                throw new IllegalStateException("Required value was null.");
            }
            if (AbstractC1715h.H(str2, ViewProps.ON, false, 2, null)) {
                strSubstring = str2.substring(2);
                kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
            } else {
                String strSubstring2 = str2.substring(0, 1);
                kotlin.jvm.internal.m.e(strSubstring2, "substring(...)");
                Locale locale = Locale.getDefault();
                kotlin.jvm.internal.m.e(locale, "getDefault(...)");
                String upperCase = strSubstring2.toUpperCase(locale);
                kotlin.jvm.internal.m.e(upperCase, "toUpperCase(...)");
                String strSubstring3 = str2.substring(1);
                kotlin.jvm.internal.m.e(strSubstring3, "substring(...)");
                strSubstring = upperCase + strSubstring3;
            }
            eventsToNormalize.put(ViewProps.TOP + strSubstring, obj);
        }
        return eventsToNormalize;
    }

    public static final Map<String, Object> internal_createConstants(List<? extends ViewManager> viewManagers, Map<String, Object> map, Map<String, Object> map2) {
        kotlin.jvm.internal.m.f(viewManagers, "viewManagers");
        Map<String, Object> mapT = T4.E.t(UIManagerModuleConstants.constants);
        Map<String, Object> map3 = UIManagerModuleConstants.bubblingEventTypeConstants;
        Map<String, Object> map4 = UIManagerModuleConstants.directEventTypeConstants;
        if (map != null) {
            map.putAll(map3);
        }
        if (map2 != null) {
            map2.putAll(map4);
        }
        for (ViewManager viewManager : viewManagers) {
            String name = viewManager.getName();
            kotlin.jvm.internal.m.e(name, "getName(...)");
            Map<String, Object> mapInternal_createConstantsForViewManager = internal_createConstantsForViewManager(viewManager, null, null, map, map2);
            if (!mapInternal_createConstantsForViewManager.isEmpty()) {
                mapT.put(name, mapInternal_createConstantsForViewManager);
            }
        }
        mapT.put("genericBubblingEventTypes", map3);
        mapT.put("genericDirectEventTypes", map4);
        return mapT;
    }

    public static /* synthetic */ void getDefaultExportableEventTypes$annotations() {
    }
}
