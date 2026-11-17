package com.facebook.react.viewmanagers;

import android.view.View;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.BaseViewManagerDelegate;
import com.facebook.react.uimanager.LayoutShadowNode;
import com.facebook.react.uimanager.drawable.OutsetBoxShadowDrawableKt;
import com.facebook.react.viewmanagers.RNCWebViewManagerInterface;
import com.facebook.react.views.text.TextAttributeProps;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class RNCWebViewManagerDelegate<T extends View, U extends BaseViewManager<T, ? extends LayoutShadowNode> & RNCWebViewManagerInterface<T>> extends BaseViewManagerDelegate<T, U> {
    /* JADX WARN: Incorrect types in method signature: (TU;)V */
    public RNCWebViewManagerDelegate(BaseViewManager baseViewManager) {
        super(baseViewManager);
    }

    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* renamed from: receiveCommand */
    public void kotlinCompat$receiveCommand(T t6, String str, ReadableArray readableArray) {
        str.getClass();
        switch (str) {
            case "goBack":
                ((RNCWebViewManagerInterface) this.mViewManager).goBack(t6);
                break;
            case "stopLoading":
                ((RNCWebViewManagerInterface) this.mViewManager).stopLoading(t6);
                break;
            case "reload":
                ((RNCWebViewManagerInterface) this.mViewManager).reload(t6);
                break;
            case "clearCache":
                ((RNCWebViewManagerInterface) this.mViewManager).clearCache(t6, readableArray.getBoolean(0));
                break;
            case "goForward":
                ((RNCWebViewManagerInterface) this.mViewManager).goForward(t6);
                break;
            case "clearFormData":
                ((RNCWebViewManagerInterface) this.mViewManager).clearFormData(t6);
                break;
            case "loadUrl":
                ((RNCWebViewManagerInterface) this.mViewManager).loadUrl(t6, readableArray.getString(0));
                break;
            case "clearHistory":
                ((RNCWebViewManagerInterface) this.mViewManager).clearHistory(t6);
                break;
            case "requestFocus":
                ((RNCWebViewManagerInterface) this.mViewManager).requestFocus(t6);
                break;
            case "postMessage":
                ((RNCWebViewManagerInterface) this.mViewManager).postMessage(t6, readableArray.getString(0));
                break;
            case "injectJavaScript":
                ((RNCWebViewManagerInterface) this.mViewManager).injectJavaScript(t6, readableArray.getString(0));
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.BaseViewManagerDelegate, com.facebook.react.uimanager.ViewManagerDelegate
    /* renamed from: setProperty */
    public void kotlinCompat$setProperty(T t6, String str, Object obj) {
        str.getClass();
        char c6 = 65535;
        switch (str.hashCode()) {
            case -2014672109:
                if (str.equals("allowFileAccessFromFileURLs")) {
                    c6 = 0;
                    break;
                }
                break;
            case -1843391113:
                if (str.equals("sharedCookiesEnabled")) {
                    c6 = 1;
                    break;
                }
                break;
            case -1821622534:
                if (str.equals("allowsPictureInPictureMediaPlayback")) {
                    c6 = 2;
                    break;
                }
                break;
            case -1737229888:
                if (str.equals("allowsProtectedMedia")) {
                    c6 = 3;
                    break;
                }
                break;
            case -1725560121:
                if (str.equals("saveFormDataDisabled")) {
                    c6 = 4;
                    break;
                }
                break;
            case -1714115364:
                if (str.equals("textInteractionEnabled")) {
                    c6 = 5;
                    break;
                }
                break;
            case -1682637480:
                if (str.equals("paymentRequestEnabled")) {
                    c6 = 6;
                    break;
                }
                break;
            case -1646494270:
                if (str.equals("injectedJavaScriptBeforeContentLoaded")) {
                    c6 = 7;
                    break;
                }
                break;
            case -1642362548:
                if (str.equals("directionalLockEnabled")) {
                    c6 = '\b';
                    break;
                }
                break;
            case -1607633676:
                if (str.equals("javaScriptEnabled")) {
                    c6 = '\t';
                    break;
                }
                break;
            case -1562001507:
                if (str.equals("messagingEnabled")) {
                    c6 = '\n';
                    break;
                }
                break;
            case -1560813342:
                if (str.equals("indicatorStyle")) {
                    c6 = 11;
                    break;
                }
                break;
            case -1555578679:
                if (str.equals("dataDetectorTypes")) {
                    c6 = '\f';
                    break;
                }
                break;
            case -1547082335:
                if (str.equals("menuItems")) {
                    c6 = '\r';
                    break;
                }
                break;
            case -1423657812:
                if (str.equals("incognito")) {
                    c6 = 14;
                    break;
                }
                break;
            case -1397361343:
                if (str.equals("allowingReadAccessToURL")) {
                    c6 = 15;
                    break;
                }
                break;
            case -1321236988:
                if (str.equals("overScrollMode")) {
                    c6 = 16;
                    break;
                }
                break;
            case -1151046732:
                if (str.equals("scrollEnabled")) {
                    c6 = 17;
                    break;
                }
                break;
            case -1150480790:
                if (str.equals("keyboardDisplayRequiresUserAction")) {
                    c6 = 18;
                    break;
                }
                break;
            case -1146673624:
                if (str.equals("domStorageEnabled")) {
                    c6 = 19;
                    break;
                }
                break;
            case -1138577980:
                if (str.equals("allowsLinkPreview")) {
                    c6 = 20;
                    break;
                }
                break;
            case -1009029441:
                if (str.equals("useSharedProcessPool")) {
                    c6 = 21;
                    break;
                }
                break;
            case -1003454816:
                if (str.equals("textZoom")) {
                    c6 = 22;
                    break;
                }
                break;
            case -922092170:
                if (str.equals("showsVerticalScrollIndicator")) {
                    c6 = 23;
                    break;
                }
                break;
            case -906998080:
                if (str.equals("forceDarkOn")) {
                    c6 = 24;
                    break;
                }
                break;
            case -800676066:
                if (str.equals("minimumFontSize")) {
                    c6 = 25;
                    break;
                }
                break;
            case -735485938:
                if (str.equals("hideKeyboardAccessoryView")) {
                    c6 = 26;
                    break;
                }
                break;
            case -728016272:
                if (str.equals("allowUniversalAccessFromFileURLs")) {
                    c6 = 27;
                    break;
                }
                break;
            case -726941883:
                if (str.equals("mediaCapturePermissionGrantType")) {
                    c6 = 28;
                    break;
                }
                break;
            case -600226341:
                if (str.equals("newSource")) {
                    c6 = 29;
                    break;
                }
                break;
            case -572048675:
                if (str.equals("hasOnFileDownload")) {
                    c6 = 30;
                    break;
                }
                break;
            case -553792443:
                if (str.equals("cacheMode")) {
                    c6 = 31;
                    break;
                }
                break;
            case -502352363:
                if (str.equals("pagingEnabled")) {
                    c6 = ' ';
                    break;
                }
                break;
            case -389349956:
                if (str.equals("contentMode")) {
                    c6 = '!';
                    break;
                }
                break;
            case -380199621:
                if (str.equals("messagingModuleName")) {
                    c6 = '\"';
                    break;
                }
                break;
            case -305041273:
                if (str.equals("hasOnOpenWindowEvent")) {
                    c6 = '#';
                    break;
                }
                break;
            case -227577491:
                if (str.equals("javaScriptCanOpenWindowsAutomatically")) {
                    c6 = '$';
                    break;
                }
                break;
            case -181845559:
                if (str.equals("setDisplayZoomControls")) {
                    c6 = '%';
                    break;
                }
                break;
            case -128312874:
                if (str.equals("allowsFullscreenVideo")) {
                    c6 = '&';
                    break;
                }
                break;
            case -127745027:
                if (str.equals("nestedScrollEnabled")) {
                    c6 = '\'';
                    break;
                }
                break;
            case -104290151:
                if (str.equals("injectedJavaScriptBeforeContentLoadedForMainFrameOnly")) {
                    c6 = '(';
                    break;
                }
                break;
            case 70220358:
                if (str.equals("hasOnScroll")) {
                    c6 = ')';
                    break;
                }
                break;
            case 70310635:
                if (str.equals("bounces")) {
                    c6 = '*';
                    break;
                }
                break;
            case 97678726:
                if (str.equals("setSupportMultipleWindows")) {
                    c6 = '+';
                    break;
                }
                break;
            case 138148216:
                if (str.equals("lackPermissionToDownloadMessage")) {
                    c6 = ',';
                    break;
                }
                break;
            case 215255965:
                if (str.equals("injectedJavaScript")) {
                    c6 = '-';
                    break;
                }
                break;
            case 226157789:
                if (str.equals("automaticallyAdjustContentInsets")) {
                    c6 = '.';
                    break;
                }
                break;
            case 311430650:
                if (str.equals("userAgent")) {
                    c6 = '/';
                    break;
                }
                break;
            case 368381276:
                if (str.equals("allowsInlineMediaPlayback")) {
                    c6 = '0';
                    break;
                }
                break;
            case 397237599:
                if (str.equals("cacheEnabled")) {
                    c6 = '1';
                    break;
                }
                break;
            case 441950324:
                if (str.equals("injectedJavaScriptForMainFrameOnly")) {
                    c6 = '2';
                    break;
                }
                break;
            case 475851404:
                if (str.equals("webviewDebuggingEnabled")) {
                    c6 = '3';
                    break;
                }
                break;
            case 496513340:
                if (str.equals("injectedJavaScriptObject")) {
                    c6 = '4';
                    break;
                }
                break;
            case 590869196:
                if (str.equals("applicationNameForUserAgent")) {
                    c6 = '5';
                    break;
                }
                break;
            case 760962753:
                if (str.equals("mixedContentMode")) {
                    c6 = '6';
                    break;
                }
                break;
            case 811343908:
                if (str.equals("contentInset")) {
                    c6 = '7';
                    break;
                }
                break;
            case 830951634:
                if (str.equals("allowsBackForwardNavigationGestures")) {
                    c6 = '8';
                    break;
                }
                break;
            case 1076208106:
                if (str.equals("allowsAirPlayForMediaPlayback")) {
                    c6 = '9';
                    break;
                }
                break;
            case 1138246185:
                if (str.equals("allowFileAccess")) {
                    c6 = ':';
                    break;
                }
                break;
            case 1170796208:
                if (str.equals("limitsNavigationsToAppBoundDomains")) {
                    c6 = ';';
                    break;
                }
                break;
            case 1177556938:
                if (str.equals("setBuiltInZoomControls")) {
                    c6 = '<';
                    break;
                }
                break;
            case 1219945382:
                if (str.equals("pullToRefreshEnabled")) {
                    c6 = '=';
                    break;
                }
                break;
            case 1244240887:
                if (str.equals("refreshControlLightMode")) {
                    c6 = '>';
                    break;
                }
                break;
            case 1309684816:
                if (str.equals("fraudulentWebsiteWarningEnabled")) {
                    c6 = '?';
                    break;
                }
                break;
            case 1344414299:
                if (str.equals("geolocationEnabled")) {
                    c6 = '@';
                    break;
                }
                break;
            case 1359182925:
                if (str.equals("downloadingMessage")) {
                    c6 = 'A';
                    break;
                }
                break;
            case 1512859629:
                if (str.equals("basicAuthCredential")) {
                    c6 = 'B';
                    break;
                }
                break;
            case 1523258769:
                if (str.equals("enableApplePay")) {
                    c6 = 'C';
                    break;
                }
                break;
            case 1774874798:
                if (str.equals("mediaPlaybackRequiresUserAction")) {
                    c6 = 'D';
                    break;
                }
                break;
            case 1812525393:
                if (str.equals("thirdPartyCookiesEnabled")) {
                    c6 = 'E';
                    break;
                }
                break;
            case 1813472596:
                if (str.equals("autoManageStatusBarEnabled")) {
                    c6 = 'F';
                    break;
                }
                break;
            case 1850310268:
                if (str.equals("androidLayerType")) {
                    c6 = 'G';
                    break;
                }
                break;
            case 1868864108:
                if (str.equals("suppressMenuItems")) {
                    c6 = 'H';
                    break;
                }
                break;
            case 1915931784:
                if (str.equals("showsHorizontalScrollIndicator")) {
                    c6 = 'I';
                    break;
                }
                break;
            case 2074641374:
                if (str.equals("scalesPageToFit")) {
                    c6 = 'J';
                    break;
                }
                break;
            case 2129019807:
                if (str.equals("decelerationRate")) {
                    c6 = 'K';
                    break;
                }
                break;
            case 2146755107:
                if (str.equals("contentInsetAdjustmentBehavior")) {
                    c6 = 'L';
                    break;
                }
                break;
        }
        switch (c6) {
            case 0:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowFileAccessFromFileURLs(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 1:
                ((RNCWebViewManagerInterface) this.mViewManager).setSharedCookiesEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 2:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsPictureInPictureMediaPlayback(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 3:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsProtectedMedia(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 4:
                ((RNCWebViewManagerInterface) this.mViewManager).setSaveFormDataDisabled(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 5:
                ((RNCWebViewManagerInterface) this.mViewManager).setTextInteractionEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 6:
                ((RNCWebViewManagerInterface) this.mViewManager).setPaymentRequestEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 7:
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptBeforeContentLoaded(t6, obj != null ? (String) obj : null);
                break;
            case '\b':
                ((RNCWebViewManagerInterface) this.mViewManager).setDirectionalLockEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case '\t':
                ((RNCWebViewManagerInterface) this.mViewManager).setJavaScriptEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case '\n':
                ((RNCWebViewManagerInterface) this.mViewManager).setMessagingEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 11:
                ((RNCWebViewManagerInterface) this.mViewManager).setIndicatorStyle(t6, (String) obj);
                break;
            case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setDataDetectorTypes(t6, (ReadableArray) obj);
                break;
            case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setMenuItems(t6, (ReadableArray) obj);
                break;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_COLOR /* 14 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setIncognito(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case TextAttributeProps.TA_KEY_TEXT_DECORATION_LINE /* 15 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowingReadAccessToURL(t6, obj != null ? (String) obj : null);
                break;
            case 16:
                ((RNCWebViewManagerInterface) this.mViewManager).setOverScrollMode(t6, obj != null ? (String) obj : null);
                break;
            case 17:
                ((RNCWebViewManagerInterface) this.mViewManager).setScrollEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_RADIUS /* 18 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setKeyboardDisplayRequiresUserAction(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_COLOR /* 19 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setDomStorageEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsLinkPreview(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DY /* 21 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setUseSharedProcessPool(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case TextAttributeProps.TA_KEY_IS_HIGHLIGHTED /* 22 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setTextZoom(t6, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case TextAttributeProps.TA_KEY_LAYOUT_DIRECTION /* 23 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setShowsVerticalScrollIndicator(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case TextAttributeProps.TA_KEY_ACCESSIBILITY_ROLE /* 24 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setForceDarkOn(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case TextAttributeProps.TA_KEY_LINE_BREAK_STRATEGY /* 25 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setMinimumFontSize(t6, obj != null ? ((Double) obj).intValue() : 0);
                break;
            case TextAttributeProps.TA_KEY_ROLE /* 26 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setHideKeyboardAccessoryView(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case TextAttributeProps.TA_KEY_TEXT_TRANSFORM /* 27 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowUniversalAccessFromFileURLs(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case OutsetBoxShadowDrawableKt.MIN_OUTSET_BOX_SHADOW_SDK_VERSION /* 28 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setMediaCapturePermissionGrantType(t6, (String) obj);
                break;
            case 29:
                ((RNCWebViewManagerInterface) this.mViewManager).setNewSource(t6, (ReadableMap) obj);
                break;
            case 30:
                ((RNCWebViewManagerInterface) this.mViewManager).setHasOnFileDownload(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 31:
                ((RNCWebViewManagerInterface) this.mViewManager).setCacheMode(t6, (String) obj);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setPagingEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '!':
                ((RNCWebViewManagerInterface) this.mViewManager).setContentMode(t6, (String) obj);
                break;
            case '\"':
                ((RNCWebViewManagerInterface) this.mViewManager).setMessagingModuleName(t6, obj != null ? (String) obj : null);
                break;
            case '#':
                ((RNCWebViewManagerInterface) this.mViewManager).setHasOnOpenWindowEvent(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '$':
                ((RNCWebViewManagerInterface) this.mViewManager).setJavaScriptCanOpenWindowsAutomatically(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '%':
                ((RNCWebViewManagerInterface) this.mViewManager).setSetDisplayZoomControls(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '&':
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsFullscreenVideo(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '\'':
                ((RNCWebViewManagerInterface) this.mViewManager).setNestedScrollEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '(':
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptBeforeContentLoadedForMainFrameOnly(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case ')':
                ((RNCWebViewManagerInterface) this.mViewManager).setHasOnScroll(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '*':
                ((RNCWebViewManagerInterface) this.mViewManager).setBounces(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case '+':
                ((RNCWebViewManagerInterface) this.mViewManager).setSetSupportMultipleWindows(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case ',':
                ((RNCWebViewManagerInterface) this.mViewManager).setLackPermissionToDownloadMessage(t6, obj != null ? (String) obj : null);
                break;
            case '-':
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScript(t6, obj != null ? (String) obj : null);
                break;
            case '.':
                ((RNCWebViewManagerInterface) this.mViewManager).setAutomaticallyAdjustContentInsets(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case '/':
                ((RNCWebViewManagerInterface) this.mViewManager).setUserAgent(t6, obj != null ? (String) obj : null);
                break;
            case '0':
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsInlineMediaPlayback(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '1':
                ((RNCWebViewManagerInterface) this.mViewManager).setCacheEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case '2':
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptForMainFrameOnly(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case '3':
                ((RNCWebViewManagerInterface) this.mViewManager).setWebviewDebuggingEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '4':
                ((RNCWebViewManagerInterface) this.mViewManager).setInjectedJavaScriptObject(t6, obj != null ? (String) obj : null);
                break;
            case '5':
                ((RNCWebViewManagerInterface) this.mViewManager).setApplicationNameForUserAgent(t6, obj != null ? (String) obj : null);
                break;
            case '6':
                ((RNCWebViewManagerInterface) this.mViewManager).setMixedContentMode(t6, (String) obj);
                break;
            case '7':
                ((RNCWebViewManagerInterface) this.mViewManager).setContentInset(t6, (ReadableMap) obj);
                break;
            case '8':
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsBackForwardNavigationGestures(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '9':
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowsAirPlayForMediaPlayback(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case ':':
                ((RNCWebViewManagerInterface) this.mViewManager).setAllowFileAccess(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case ';':
                ((RNCWebViewManagerInterface) this.mViewManager).setLimitsNavigationsToAppBoundDomains(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '<':
                ((RNCWebViewManagerInterface) this.mViewManager).setSetBuiltInZoomControls(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case '=':
                ((RNCWebViewManagerInterface) this.mViewManager).setPullToRefreshEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '>':
                ((RNCWebViewManagerInterface) this.mViewManager).setRefreshControlLightMode(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case '?':
                ((RNCWebViewManagerInterface) this.mViewManager).setFraudulentWebsiteWarningEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_STATE /* 64 */:
                ((RNCWebViewManagerInterface) this.mViewManager).setGeolocationEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 'A':
                ((RNCWebViewManagerInterface) this.mViewManager).setDownloadingMessage(t6, obj != null ? (String) obj : null);
                break;
            case 'B':
                ((RNCWebViewManagerInterface) this.mViewManager).setBasicAuthCredential(t6, (ReadableMap) obj);
                break;
            case 'C':
                ((RNCWebViewManagerInterface) this.mViewManager).setEnableApplePay(t6, obj != null ? ((Boolean) obj).booleanValue() : false);
                break;
            case 'D':
                ((RNCWebViewManagerInterface) this.mViewManager).setMediaPlaybackRequiresUserAction(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 'E':
                ((RNCWebViewManagerInterface) this.mViewManager).setThirdPartyCookiesEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 'F':
                ((RNCWebViewManagerInterface) this.mViewManager).setAutoManageStatusBarEnabled(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 'G':
                ((RNCWebViewManagerInterface) this.mViewManager).setAndroidLayerType(t6, (String) obj);
                break;
            case 'H':
                ((RNCWebViewManagerInterface) this.mViewManager).setSuppressMenuItems(t6, (ReadableArray) obj);
                break;
            case 'I':
                ((RNCWebViewManagerInterface) this.mViewManager).setShowsHorizontalScrollIndicator(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 'J':
                ((RNCWebViewManagerInterface) this.mViewManager).setScalesPageToFit(t6, obj != null ? ((Boolean) obj).booleanValue() : true);
                break;
            case 'K':
                ((RNCWebViewManagerInterface) this.mViewManager).setDecelerationRate(t6, obj == null ? 0.0d : ((Double) obj).doubleValue());
                break;
            case 'L':
                ((RNCWebViewManagerInterface) this.mViewManager).setContentInsetAdjustmentBehavior(t6, (String) obj);
                break;
            default:
                super.kotlinCompat$setProperty(t6, str, obj);
                break;
        }
    }
}
