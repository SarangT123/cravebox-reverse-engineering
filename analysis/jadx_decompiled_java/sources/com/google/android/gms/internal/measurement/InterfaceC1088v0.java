package com.google.android.gms.internal.measurement;

import android.content.Intent;
import android.os.Bundle;
import android.os.IInterface;
import j2.InterfaceC1596a;
import java.util.Map;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.android.gms.internal.measurement.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC1088v0 extends IInterface {
    void beginAdUnitExposure(String str, long j6);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j6);

    void endAdUnitExposure(String str, long j6);

    void generateEventId(InterfaceC1112y0 interfaceC1112y0);

    void getAppInstanceId(InterfaceC1112y0 interfaceC1112y0);

    void getCachedAppInstanceId(InterfaceC1112y0 interfaceC1112y0);

    void getConditionalUserProperties(String str, String str2, InterfaceC1112y0 interfaceC1112y0);

    void getCurrentScreenClass(InterfaceC1112y0 interfaceC1112y0);

    void getCurrentScreenName(InterfaceC1112y0 interfaceC1112y0);

    void getGmpAppId(InterfaceC1112y0 interfaceC1112y0);

    void getMaxUserProperties(String str, InterfaceC1112y0 interfaceC1112y0);

    void getSessionId(InterfaceC1112y0 interfaceC1112y0);

    void getTestFlag(InterfaceC1112y0 interfaceC1112y0, int i6);

    void getUserProperties(String str, String str2, boolean z6, InterfaceC1112y0 interfaceC1112y0);

    void initForTests(Map map);

    void initialize(InterfaceC1596a interfaceC1596a, H0 h02, long j6);

    void isDataCollectionEnabled(InterfaceC1112y0 interfaceC1112y0);

    void logEvent(String str, String str2, Bundle bundle, boolean z6, boolean z7, long j6);

    void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC1112y0 interfaceC1112y0, long j6);

    void logHealthData(int i6, String str, InterfaceC1596a interfaceC1596a, InterfaceC1596a interfaceC1596a2, InterfaceC1596a interfaceC1596a3);

    void onActivityCreated(InterfaceC1596a interfaceC1596a, Bundle bundle, long j6);

    void onActivityCreatedByScionActivityInfo(J0 j02, Bundle bundle, long j6);

    void onActivityDestroyed(InterfaceC1596a interfaceC1596a, long j6);

    void onActivityDestroyedByScionActivityInfo(J0 j02, long j6);

    void onActivityPaused(InterfaceC1596a interfaceC1596a, long j6);

    void onActivityPausedByScionActivityInfo(J0 j02, long j6);

    void onActivityResumed(InterfaceC1596a interfaceC1596a, long j6);

    void onActivityResumedByScionActivityInfo(J0 j02, long j6);

    void onActivitySaveInstanceState(InterfaceC1596a interfaceC1596a, InterfaceC1112y0 interfaceC1112y0, long j6);

    void onActivitySaveInstanceStateByScionActivityInfo(J0 j02, InterfaceC1112y0 interfaceC1112y0, long j6);

    void onActivityStarted(InterfaceC1596a interfaceC1596a, long j6);

    void onActivityStartedByScionActivityInfo(J0 j02, long j6);

    void onActivityStopped(InterfaceC1596a interfaceC1596a, long j6);

    void onActivityStoppedByScionActivityInfo(J0 j02, long j6);

    void performAction(Bundle bundle, InterfaceC1112y0 interfaceC1112y0, long j6);

    void registerOnMeasurementEventListener(E0 e02);

    void resetAnalyticsData(long j6);

    void retrieveAndUploadBatches(B0 b02);

    void setConditionalUserProperty(Bundle bundle, long j6);

    void setConsent(Bundle bundle, long j6);

    void setConsentThirdParty(Bundle bundle, long j6);

    void setCurrentScreen(InterfaceC1596a interfaceC1596a, String str, String str2, long j6);

    void setCurrentScreenByScionActivityInfo(J0 j02, String str, String str2, long j6);

    void setDataCollectionEnabled(boolean z6);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(E0 e02);

    void setInstanceIdProvider(G0 g02);

    void setMeasurementEnabled(boolean z6, long j6);

    void setMinimumSessionDuration(long j6);

    void setSessionTimeoutDuration(long j6);

    void setSgtmDebugInfo(Intent intent);

    void setUserId(String str, long j6);

    void setUserProperty(String str, String str2, InterfaceC1596a interfaceC1596a, boolean z6, long j6);

    void unregisterOnMeasurementEventListener(E0 e02);
}
