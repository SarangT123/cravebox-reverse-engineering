package com.facebook.react.fabric.mounting.mountitems;

import C1.a;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.mounting.MountingManager;
import com.facebook.react.fabric.mounting.SurfaceMountingManager;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import com.facebook.react.uimanager.StateWrapper;
import com.facebook.react.uimanager.events.PointerEventHelper;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class IntBufferBatchMountItem implements BatchMountItem {
    public static final Companion Companion = new Companion(null);
    public static final int INSTRUCTION_CREATE = 2;
    public static final int INSTRUCTION_DELETE = 4;
    public static final int INSTRUCTION_FLAG_MULTIPLE = 1;
    public static final int INSTRUCTION_INSERT = 8;
    public static final int INSTRUCTION_REMOVE = 16;
    public static final int INSTRUCTION_UPDATE_EVENT_EMITTER = 256;
    public static final int INSTRUCTION_UPDATE_LAYOUT = 128;
    public static final int INSTRUCTION_UPDATE_OVERFLOW_INSET = 1024;
    public static final int INSTRUCTION_UPDATE_PADDING = 512;
    public static final int INSTRUCTION_UPDATE_PROPS = 32;
    public static final int INSTRUCTION_UPDATE_STATE = 64;
    private final int commitNumber;
    private final int[] intBuffer;
    private final int intBufferLen;
    private final Object[] objBuffer;
    private final int objBufferLen;
    private final int surfaceId;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String nameForInstructionString(int i6) {
            return i6 != 2 ? i6 != 4 ? i6 != 8 ? i6 != 16 ? i6 != 32 ? i6 != 64 ? i6 != 128 ? i6 != 256 ? i6 != 512 ? i6 != 1024 ? "UNKNOWN" : "UPDATE_OVERFLOW_INSET" : "UPDATE_PADDING" : "UPDATE_EVENT_EMITTER" : "UPDATE_LAYOUT" : "UPDATE_STATE" : "UPDATE_PROPS" : "REMOVE" : "INSERT" : "DELETE" : "CREATE";
        }

        private Companion() {
        }
    }

    public IntBufferBatchMountItem(int i6, int[] intBuffer, Object[] objBuffer, int i7) {
        m.f(intBuffer, "intBuffer");
        m.f(objBuffer, "objBuffer");
        this.surfaceId = i6;
        this.intBuffer = intBuffer;
        this.objBuffer = objBuffer;
        this.commitNumber = i7;
        this.intBufferLen = intBuffer.length;
        this.objBufferLen = objBuffer.length;
    }

    private final void beginMarkers(String str) {
        a.c(0L, "IntBufferBatchMountItem::" + str);
        int i6 = this.commitNumber;
        if (i6 > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_START, null, i6);
        }
    }

    private final void endMarkers() {
        int i6 = this.commitNumber;
        if (i6 > 0) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_BATCH_EXECUTION_END, null, i6);
        }
        a.i(0L);
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public void execute(MountingManager mountingManager) {
        int i6;
        int i7;
        int i8;
        ReadableMap readableMap;
        boolean z6;
        int i9;
        int i10;
        int i11;
        m.f(mountingManager, "mountingManager");
        SurfaceMountingManager surfaceManager = mountingManager.getSurfaceManager(this.surfaceId);
        if (surfaceManager == null) {
            AbstractC1855a.o("IntBufferBatchMountItem", "Skipping batch of MountItems; no SurfaceMountingManager found for [%d].", Integer.valueOf(this.surfaceId));
            return;
        }
        if (surfaceManager.isStopped()) {
            AbstractC1855a.o("IntBufferBatchMountItem", "Skipping batch of MountItems; was stopped [%d].", Integer.valueOf(this.surfaceId));
            return;
        }
        if (ReactNativeFeatureFlags.enableFabricLogs()) {
            AbstractC1855a.c("IntBufferBatchMountItem", "Executing IntBufferBatchMountItem on surface [%d]", Integer.valueOf(this.surfaceId));
        }
        beginMarkers("mountViews");
        int i12 = 0;
        int i13 = 0;
        while (i12 < this.intBufferLen) {
            int[] iArr = this.intBuffer;
            int i14 = i12 + 1;
            int i15 = iArr[i12];
            int i16 = i15 & (-2);
            if ((i15 & 1) != 0) {
                int i17 = iArr[i14];
                i14 = i12 + 2;
                i6 = i17;
            } else {
                i6 = 1;
            }
            int i18 = 2;
            a.d(0L, "IntBufferBatchMountItem::mountInstructions::" + Companion.nameForInstructionString(i16), new String[]{"numInstructions", String.valueOf(i6)}, 2);
            int i19 = 0;
            int i20 = i13;
            while (i19 < i6) {
                if (i16 == i18) {
                    i7 = i18;
                    i8 = i19;
                    int i21 = i20 + 1;
                    String str = (String) this.objBuffer[i20];
                    if (str == null) {
                        str = PointerEventHelper.POINTER_TYPE_UNKNOWN;
                    }
                    String fabricComponentName = FabricNameComponentMapping.getFabricComponentName(str);
                    int[] iArr2 = this.intBuffer;
                    int i22 = iArr2[i14];
                    Object[] objArr = this.objBuffer;
                    ReadableMap readableMap2 = (ReadableMap) objArr[i21];
                    int i23 = i20 + 3;
                    StateWrapper stateWrapper = (StateWrapper) objArr[i20 + 2];
                    i20 += 4;
                    EventEmitterWrapper eventEmitterWrapper = (EventEmitterWrapper) objArr[i23];
                    int i24 = i14 + 2;
                    if (iArr2[i14 + 1] == 1) {
                        readableMap = readableMap2;
                        z6 = true;
                    } else {
                        readableMap = readableMap2;
                        z6 = false;
                    }
                    surfaceManager.createView(fabricComponentName, i22, readableMap, stateWrapper, eventEmitterWrapper, z6);
                    i14 = i24;
                } else if (i16 == 4) {
                    i7 = i18;
                    i8 = i19;
                    surfaceManager.deleteView(this.intBuffer[i14]);
                    i14++;
                } else if (i16 == 8) {
                    i7 = i18;
                    i8 = i19;
                    int[] iArr3 = this.intBuffer;
                    int i25 = iArr3[i14];
                    int i26 = i14 + 2;
                    int i27 = iArr3[i14 + 1];
                    i14 += 3;
                    surfaceManager.addViewAt(i27, i25, iArr3[i26]);
                } else if (i16 != 16) {
                    if (i16 == 32) {
                        i7 = i18;
                        i8 = i19;
                        i9 = i14 + 1;
                        i10 = i20 + 1;
                        surfaceManager.updateProps(this.intBuffer[i14], (ReadableMap) this.objBuffer[i20]);
                    } else if (i16 == 64) {
                        i7 = i18;
                        i8 = i19;
                        i9 = i14 + 1;
                        i10 = i20 + 1;
                        surfaceManager.updateState(this.intBuffer[i14], (StateWrapper) this.objBuffer[i20]);
                    } else if (i16 == 128) {
                        int[] iArr4 = this.intBuffer;
                        i7 = i18;
                        i8 = i19;
                        surfaceManager.updateLayout(iArr4[i14], iArr4[i14 + 1], iArr4[i14 + 2], iArr4[i14 + 3], iArr4[i14 + 4], iArr4[i14 + 5], iArr4[i14 + 6], iArr4[i14 + 7]);
                        i14 += 8;
                    } else if (i16 != 256) {
                        if (i16 == 512) {
                            int[] iArr5 = this.intBuffer;
                            i11 = i14 + 5;
                            surfaceManager.updatePadding(iArr5[i14], iArr5[i14 + 1], iArr5[i14 + 2], iArr5[i14 + 3], iArr5[i14 + 4]);
                        } else {
                            if (i16 != 1024) {
                                throw new IllegalArgumentException("Invalid type argument to IntBufferBatchMountItem: " + i16 + " at index: " + i14);
                            }
                            int[] iArr6 = this.intBuffer;
                            i11 = i14 + 5;
                            surfaceManager.updateOverflowInset(iArr6[i14], iArr6[i14 + 1], iArr6[i14 + 2], iArr6[i14 + 3], iArr6[i14 + 4]);
                        }
                        i8 = i19;
                        i14 = i11;
                        i7 = i18;
                    } else {
                        int i28 = i20 + 1;
                        EventEmitterWrapper eventEmitterWrapper2 = (EventEmitterWrapper) this.objBuffer[i20];
                        if (eventEmitterWrapper2 != null) {
                            surfaceManager.updateEventEmitter(this.intBuffer[i14], eventEmitterWrapper2);
                            i20 = i28;
                            i14++;
                        } else {
                            i20 = i28;
                        }
                        i7 = i18;
                        i8 = i19;
                    }
                    i14 = i9;
                    i20 = i10;
                } else {
                    i7 = i18;
                    i8 = i19;
                    int[] iArr7 = this.intBuffer;
                    int i29 = iArr7[i14];
                    int i30 = i14 + 2;
                    int i31 = iArr7[i14 + 1];
                    i14 += 3;
                    surfaceManager.removeViewAt(i29, i31, iArr7[i30]);
                }
                i19 = i8 + 1;
                i18 = i7;
            }
            a.i(0L);
            i12 = i14;
            i13 = i20;
        }
        endMarkers();
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
    public int getSurfaceId() {
        return this.surfaceId;
    }

    @Override // com.facebook.react.fabric.mounting.mountitems.BatchMountItem
    public boolean isBatchEmpty() {
        return this.intBufferLen == 0;
    }

    public String toString() {
        String str;
        int i6;
        int i7;
        int i8;
        String str2 = PointerEventHelper.POINTER_TYPE_UNKNOWN;
        try {
            StringBuilder sb = new StringBuilder();
            D d6 = D.f16155a;
            int i9 = 1;
            String str3 = String.format(Locale.ROOT, "IntBufferBatchMountItem [surface:%d]:\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.surfaceId)}, 1));
            m.e(str3, "format(...)");
            sb.append(str3);
            int i10 = 0;
            int i11 = 0;
            while (i10 < this.intBufferLen) {
                int[] iArr = this.intBuffer;
                int i12 = i10 + 1;
                int i13 = iArr[i10];
                int i14 = i13 & (-2);
                if ((i13 & i9) != 0) {
                    int i15 = i10 + 2;
                    i6 = iArr[i12];
                    i12 = i15;
                } else {
                    i6 = i9;
                }
                i10 = i12;
                int i16 = 0;
                while (i16 < i6) {
                    if (i14 != 2) {
                        if (i14 == 4) {
                            str = str2;
                            D d7 = D.f16155a;
                            i7 = i10 + 1;
                            String str4 = String.format(Locale.ROOT, "DELETE [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i10])}, 1));
                            m.e(str4, "format(...)");
                            sb.append(str4);
                        } else if (i14 == 8) {
                            str = str2;
                            D d8 = D.f16155a;
                            Locale locale = Locale.ROOT;
                            Integer numValueOf = Integer.valueOf(this.intBuffer[i10]);
                            int i17 = i10 + 2;
                            Integer numValueOf2 = Integer.valueOf(this.intBuffer[i10 + 1]);
                            i10 += 3;
                            String str5 = String.format(locale, "INSERT [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{numValueOf, numValueOf2, Integer.valueOf(this.intBuffer[i17])}, 3));
                            m.e(str5, "format(...)");
                            sb.append(str5);
                        } else if (i14 != 16) {
                            String string = "<hidden>";
                            if (i14 == 32) {
                                str = str2;
                                i8 = i11 + 1;
                                Object obj = this.objBuffer[i11];
                                if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT && (obj == null || (string = obj.toString()) == null)) {
                                    string = "<null>";
                                }
                                D d9 = D.f16155a;
                                i7 = i10 + 1;
                                String str6 = String.format(Locale.ROOT, "UPDATE PROPS [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i10]), string}, 2));
                                m.e(str6, "format(...)");
                                sb.append(str6);
                            } else if (i14 == 64) {
                                str = str2;
                                i8 = i11 + 1;
                                StateWrapper stateWrapper = (StateWrapper) this.objBuffer[i11];
                                if (FabricUIManager.IS_DEVELOPMENT_ENVIRONMENT && (stateWrapper == null || (string = stateWrapper.toString()) == null)) {
                                    string = "<null>";
                                }
                                D d10 = D.f16155a;
                                i7 = i10 + 1;
                                String str7 = String.format(Locale.ROOT, "UPDATE STATE [%d]: %s\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i10]), string}, 2));
                                m.e(str7, "format(...)");
                                sb.append(str7);
                            } else if (i14 == 128) {
                                str = str2;
                                D d11 = D.f16155a;
                                Locale locale2 = Locale.ROOT;
                                Integer numValueOf3 = Integer.valueOf(this.intBuffer[i10]);
                                Integer numValueOf4 = Integer.valueOf(this.intBuffer[i10 + 1]);
                                Integer numValueOf5 = Integer.valueOf(this.intBuffer[i10 + 2]);
                                Integer numValueOf6 = Integer.valueOf(this.intBuffer[i10 + 3]);
                                Integer numValueOf7 = Integer.valueOf(this.intBuffer[i10 + 4]);
                                Integer numValueOf8 = Integer.valueOf(this.intBuffer[i10 + 5]);
                                int i18 = i10 + 7;
                                Integer numValueOf9 = Integer.valueOf(this.intBuffer[i10 + 6]);
                                i10 += 8;
                                String str8 = String.format(locale2, "UPDATE LAYOUT [%d]->[%d]: x:%d y:%d w:%d h:%d displayType:%d layoutDirection:%d\n", Arrays.copyOf(new Object[]{numValueOf3, numValueOf4, numValueOf5, numValueOf6, numValueOf7, numValueOf8, numValueOf9, Integer.valueOf(this.intBuffer[i18])}, 8));
                                m.e(str8, "format(...)");
                                sb.append(str8);
                            } else if (i14 == 256) {
                                str = str2;
                                i11++;
                                D d12 = D.f16155a;
                                i7 = i10 + 1;
                                String str9 = String.format(Locale.ROOT, "UPDATE EVENTEMITTER [%d]\n", Arrays.copyOf(new Object[]{Integer.valueOf(this.intBuffer[i10])}, 1));
                                m.e(str9, "format(...)");
                                sb.append(str9);
                            } else if (i14 == 512) {
                                str = str2;
                                D d13 = D.f16155a;
                                Locale locale3 = Locale.ROOT;
                                Integer numValueOf10 = Integer.valueOf(this.intBuffer[i10]);
                                Integer numValueOf11 = Integer.valueOf(this.intBuffer[i10 + 1]);
                                Integer numValueOf12 = Integer.valueOf(this.intBuffer[i10 + 2]);
                                int i19 = i10 + 4;
                                Integer numValueOf13 = Integer.valueOf(this.intBuffer[i10 + 3]);
                                i10 += 5;
                                String str10 = String.format(locale3, "UPDATE PADDING [%d]: top:%d right:%d bottom:%d left:%d\n", Arrays.copyOf(new Object[]{numValueOf10, numValueOf11, numValueOf12, numValueOf13, Integer.valueOf(this.intBuffer[i19])}, 5));
                                m.e(str10, "format(...)");
                                sb.append(str10);
                            } else {
                                if (i14 != 1024) {
                                    AbstractC1855a.m("IntBufferBatchMountItem", "String so far: " + ((Object) sb));
                                    throw new IllegalArgumentException("Invalid type argument to IntBufferBatchMountItem: " + i14 + " at index: " + i10);
                                }
                                D d14 = D.f16155a;
                                Locale locale4 = Locale.ROOT;
                                Integer numValueOf14 = Integer.valueOf(this.intBuffer[i10]);
                                Integer numValueOf15 = Integer.valueOf(this.intBuffer[i10 + 1]);
                                Integer numValueOf16 = Integer.valueOf(this.intBuffer[i10 + 2]);
                                int i20 = i10 + 4;
                                Integer numValueOf17 = Integer.valueOf(this.intBuffer[i10 + 3]);
                                str = str2;
                                try {
                                    i10 += 5;
                                    String str11 = String.format(locale4, "UPDATE OVERFLOWINSET [%d]: left:%d top:%d right:%d bottom:%d\n", Arrays.copyOf(new Object[]{numValueOf14, numValueOf15, numValueOf16, numValueOf17, Integer.valueOf(this.intBuffer[i20])}, 5));
                                    m.e(str11, "format(...)");
                                    sb.append(str11);
                                } catch (Exception e6) {
                                    e = e6;
                                    AbstractC1855a.n("IntBufferBatchMountItem", "Caught exception trying to print", e);
                                    StringBuilder sb2 = new StringBuilder();
                                    for (int i21 = 0; i21 < this.intBufferLen; i21++) {
                                        sb2.append(this.intBuffer[i21]);
                                        sb2.append(", ");
                                    }
                                    AbstractC1855a.m("IntBufferBatchMountItem", sb2.toString());
                                    for (int i22 = 0; i22 < this.objBufferLen; i22++) {
                                        Object obj2 = this.objBuffer[i22];
                                        AbstractC1855a.m("IntBufferBatchMountItem", obj2 != null ? String.valueOf(obj2) : "null");
                                    }
                                    return str;
                                }
                            }
                            i11 = i8;
                        } else {
                            str = str2;
                            D d15 = D.f16155a;
                            Locale locale5 = Locale.ROOT;
                            Integer numValueOf18 = Integer.valueOf(this.intBuffer[i10]);
                            int i23 = i10 + 2;
                            Integer numValueOf19 = Integer.valueOf(this.intBuffer[i10 + 1]);
                            i10 += 3;
                            String str12 = String.format(locale5, "REMOVE [%d]->[%d] @%d\n", Arrays.copyOf(new Object[]{numValueOf18, numValueOf19, Integer.valueOf(this.intBuffer[i23])}, 3));
                            m.e(str12, "format(...)");
                            sb.append(str12);
                        }
                        i10 = i7;
                    } else {
                        str = str2;
                        String str13 = (String) this.objBuffer[i11];
                        if (str13 == null) {
                            str13 = str;
                        }
                        String fabricComponentName = FabricNameComponentMapping.getFabricComponentName(str13);
                        i11 += 4;
                        D d16 = D.f16155a;
                        Locale locale6 = Locale.ROOT;
                        int i24 = i10 + 1;
                        Integer numValueOf20 = Integer.valueOf(this.intBuffer[i10]);
                        i10 += 2;
                        String str14 = String.format(locale6, "CREATE [%d] - layoutable:%d - %s\n", Arrays.copyOf(new Object[]{numValueOf20, Integer.valueOf(this.intBuffer[i24]), fabricComponentName}, 3));
                        m.e(str14, "format(...)");
                        sb.append(str14);
                    }
                    i16++;
                    str2 = str;
                    i9 = 1;
                }
            }
            String string2 = sb.toString();
            m.e(string2, "toString(...)");
            return string2;
        } catch (Exception e7) {
            e = e7;
            str = str2;
        }
    }
}
