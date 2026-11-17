package com.facebook.react.views.debuggingoverlay;

import S4.v;
import android.graphics.RectF;
import com.facebook.react.bridge.NoSuchKeyException;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UnexpectedNativeTypeException;
import com.facebook.react.module.annotations.ReactModule;
import com.facebook.react.uimanager.PixelUtil;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.ViewManagerDelegate;
import com.facebook.react.viewmanagers.DebuggingOverlayManagerDelegate;
import com.facebook.react.viewmanagers.DebuggingOverlayManagerInterface;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@ReactModule(name = DebuggingOverlayManager.REACT_CLASS)
/* loaded from: classes.dex */
public final class DebuggingOverlayManager extends SimpleViewManager<DebuggingOverlay> implements DebuggingOverlayManagerInterface<DebuggingOverlay> {
    public static final Companion Companion = new Companion(null);
    public static final String REACT_CLASS = "DebuggingOverlay";
    private final ViewManagerDelegate<DebuggingOverlay> delegate = new DebuggingOverlayManagerDelegate(this);

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected ViewManagerDelegate<DebuggingOverlay> getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.viewmanagers.DebuggingOverlayManagerInterface
    public void clearElementsHighlights(DebuggingOverlay view) {
        m.f(view, "view");
        view.clearElementsHighlights();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public DebuggingOverlay createViewInstance(ThemedReactContext context) {
        m.f(context, "context");
        return new DebuggingOverlay(context);
    }

    @Override // com.facebook.react.viewmanagers.DebuggingOverlayManagerInterface
    public void highlightElements(DebuggingOverlay view, ReadableArray elements) throws Exception {
        m.f(view, "view");
        m.f(elements, "elements");
        ArrayList arrayList = new ArrayList();
        int size = elements.size();
        boolean z6 = true;
        for (int i6 = 0; i6 < size; i6++) {
            ReadableMap map = elements.getMap(i6);
            if (map != null) {
                try {
                    float f6 = (float) map.getDouble("x");
                    float f7 = (float) map.getDouble("y");
                    float f8 = (float) (f6 + map.getDouble("width"));
                    float f9 = (float) (f7 + map.getDouble("height"));
                    PixelUtil pixelUtil = PixelUtil.INSTANCE;
                    arrayList.add(new RectF(pixelUtil.dpToPx(f6), pixelUtil.dpToPx(f7), pixelUtil.dpToPx(f8), pixelUtil.dpToPx(f9)));
                } catch (Exception e6) {
                    if (!(e6 instanceof NoSuchKeyException) && !(e6 instanceof UnexpectedNativeTypeException)) {
                        throw e6;
                    }
                    ReactSoftExceptionLogger.logSoftException(REACT_CLASS, new ReactNoCrashSoftException("Unexpected payload for highlighting elements: every element should have x, y, width, height fields"));
                    v vVar = v.f4429a;
                    z6 = false;
                }
            }
        }
        if (z6) {
            view.setHighlightedElementsRectangles(arrayList);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a3, code lost:
    
        if (r5 == false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a5, code lost:
    
        r20.setTraceUpdates(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a8, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return;
     */
    @Override // com.facebook.react.viewmanagers.DebuggingOverlayManagerInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void highlightTraceUpdates(com.facebook.react.views.debuggingoverlay.DebuggingOverlay r20, com.facebook.react.bridge.ReadableArray r21) throws java.lang.Exception {
        /*
            r19 = this;
            r1 = r20
            r2 = r21
            java.lang.String r0 = "view"
            kotlin.jvm.internal.m.f(r1, r0)
            java.lang.String r0 = "updates"
            kotlin.jvm.internal.m.f(r2, r0)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r2.size()
            r0 = 1
            r6 = 0
        L19:
            if (r6 >= r4) goto La2
            com.facebook.react.bridge.ReadableMap r7 = r2.getMap(r6)
            if (r7 != 0) goto L23
            goto L9e
        L23:
            java.lang.String r8 = "rectangle"
            com.facebook.react.bridge.ReadableMap r8 = r7.getMap(r8)
            java.lang.String r9 = "DebuggingOverlay"
            if (r8 != 0) goto L39
            com.facebook.react.bridge.ReactNoCrashSoftException r0 = new com.facebook.react.bridge.ReactNoCrashSoftException
            java.lang.String r2 = "Unexpected payload for highlighting trace updates: rectangle field is null"
            r0.<init>(r2)
            com.facebook.react.bridge.ReactSoftExceptionLogger.logSoftException(r9, r0)
            r5 = 0
            goto La3
        L39:
            java.lang.String r10 = "id"
            int r10 = r7.getInt(r10)
            java.lang.String r11 = "color"
            int r7 = r7.getInt(r11)
            java.lang.String r11 = "x"
            double r11 = r8.getDouble(r11)     // Catch: java.lang.Exception -> L86
            float r11 = (float) r11     // Catch: java.lang.Exception -> L86
            java.lang.String r12 = "y"
            double r12 = r8.getDouble(r12)     // Catch: java.lang.Exception -> L86
            float r12 = (float) r12     // Catch: java.lang.Exception -> L86
            double r13 = (double) r11     // Catch: java.lang.Exception -> L86
            java.lang.String r15 = "width"
            double r15 = r8.getDouble(r15)     // Catch: java.lang.Exception -> L86
            double r13 = r13 + r15
            float r13 = (float) r13     // Catch: java.lang.Exception -> L86
            double r14 = (double) r12     // Catch: java.lang.Exception -> L86
            java.lang.String r5 = "height"
            double r17 = r8.getDouble(r5)     // Catch: java.lang.Exception -> L86
            double r14 = r14 + r17
            float r5 = (float) r14     // Catch: java.lang.Exception -> L86
            android.graphics.RectF r8 = new android.graphics.RectF     // Catch: java.lang.Exception -> L86
            com.facebook.react.uimanager.PixelUtil r14 = com.facebook.react.uimanager.PixelUtil.INSTANCE     // Catch: java.lang.Exception -> L86
            float r11 = r14.dpToPx(r11)     // Catch: java.lang.Exception -> L86
            float r12 = r14.dpToPx(r12)     // Catch: java.lang.Exception -> L86
            float r13 = r14.dpToPx(r13)     // Catch: java.lang.Exception -> L86
            float r5 = r14.dpToPx(r5)     // Catch: java.lang.Exception -> L86
            r8.<init>(r11, r12, r13, r5)     // Catch: java.lang.Exception -> L86
            com.facebook.react.views.debuggingoverlay.TraceUpdate r5 = new com.facebook.react.views.debuggingoverlay.TraceUpdate     // Catch: java.lang.Exception -> L86
            r5.<init>(r10, r8, r7)     // Catch: java.lang.Exception -> L86
            r3.add(r5)     // Catch: java.lang.Exception -> L86
            goto L9e
        L86:
            r0 = move-exception
            boolean r5 = r0 instanceof com.facebook.react.bridge.NoSuchKeyException
            if (r5 != 0) goto L91
            boolean r5 = r0 instanceof com.facebook.react.bridge.UnexpectedNativeTypeException
            if (r5 == 0) goto L90
            goto L91
        L90:
            throw r0
        L91:
            com.facebook.react.bridge.ReactNoCrashSoftException r0 = new com.facebook.react.bridge.ReactNoCrashSoftException
            java.lang.String r5 = "Unexpected payload for highlighting trace updates: rectangle field should have x, y, width, height fields"
            r0.<init>(r5)
            com.facebook.react.bridge.ReactSoftExceptionLogger.logSoftException(r9, r0)
            S4.v r0 = S4.v.f4429a
            r0 = 0
        L9e:
            int r6 = r6 + 1
            goto L19
        La2:
            r5 = r0
        La3:
            if (r5 == 0) goto La8
            r1.setTraceUpdates(r3)
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.views.debuggingoverlay.DebuggingOverlayManager.highlightTraceUpdates(com.facebook.react.views.debuggingoverlay.DebuggingOverlay, com.facebook.react.bridge.ReadableArray):void");
    }
}
