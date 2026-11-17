package com.facebook.react.bridge;

import T4.AbstractC0384i;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public class ReadableNativeArray extends NativeArray implements ReadableArray {
    private static final Companion Companion = new Companion(null);
    private static int jniPassCounter;
    private Object[] localArrayStorage;
    private ReadableType[] localTypeArrayStorage;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getJNIPassCounter() {
            return ReadableNativeArray.jniPassCounter;
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Null.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.Boolean.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReadableType.Number.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ReadableType.String.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ReadableType.Map.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ReadableType.Array.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    protected ReadableNativeArray() {
    }

    public static final int getJNIPassCounter() {
        return Companion.getJNIPassCounter();
    }

    private final Object[] getLocalArray() {
        Object[] objArrImportArray;
        Object[] objArr = this.localArrayStorage;
        if (objArr != null) {
            return objArr;
        }
        synchronized (this) {
            objArrImportArray = this.localArrayStorage;
            if (objArrImportArray == null) {
                objArrImportArray = importArray();
                this.localArrayStorage = objArrImportArray;
                jniPassCounter++;
            }
        }
        return objArrImportArray;
    }

    private final ReadableType[] getLocalTypeArray() {
        ReadableType[] readableTypeArr;
        ReadableType[] readableTypeArr2 = this.localTypeArrayStorage;
        if (readableTypeArr2 != null) {
            return readableTypeArr2;
        }
        synchronized (this) {
            try {
                Object element = this.localTypeArrayStorage;
                if (element == null) {
                    Object[] objArrImportTypeArray = importTypeArray();
                    element = Arrays.copyOf(objArrImportTypeArray, objArrImportTypeArray.length, ReadableType[].class);
                    this.localTypeArrayStorage = (ReadableType[]) element;
                    jniPassCounter++;
                }
                kotlin.jvm.internal.m.e(element, "element");
                readableTypeArr = (ReadableType[]) element;
            } catch (Throwable th) {
                throw th;
            }
        }
        return readableTypeArr;
    }

    private final native Object[] importArray();

    private final native Object[] importTypeArray();

    private final native boolean nativeEquals(ReadableNativeArray readableNativeArray);

    public boolean equals(Object obj) {
        if (obj instanceof ReadableNativeArray) {
            return ReactNativeFeatureFlags.useNativeEqualsInNativeReadableArrayAndroid() ? nativeEquals((ReadableNativeArray) obj) : AbstractC0384i.c(getLocalArray(), ((ReadableNativeArray) obj).getLocalArray());
        }
        return false;
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public boolean getBoolean(int i6) {
        Object obj = getLocalArray()[i6];
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) obj).booleanValue();
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public double getDouble(int i6) {
        Object obj = getLocalArray()[i6];
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlin.Double");
        return ((Double) obj).doubleValue();
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public Dynamic getDynamic(int i6) {
        return DynamicFromArray.Companion.create(this, i6);
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public int getInt(int i6) {
        Object obj = getLocalArray()[i6];
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlin.Double");
        return (int) ((Double) obj).doubleValue();
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public long getLong(int i6) {
        Object obj = getLocalArray()[i6];
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) obj).longValue();
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public String getString(int i6) {
        return (String) getLocalArray()[i6];
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public ReadableType getType(int i6) {
        return getLocalTypeArray()[i6];
    }

    public int hashCode() {
        return getLocalArray().hashCode();
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public boolean isNull(int i6) {
        return getLocalArray()[i6] == null;
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public int size() {
        return getLocalArray().length;
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public ArrayList<Object> toArrayList() {
        ArrayList<Object> arrayList = new ArrayList<>();
        int size = size();
        for (int i6 = 0; i6 < size; i6++) {
            switch (WhenMappings.$EnumSwitchMapping$0[getType(i6).ordinal()]) {
                case 1:
                    arrayList.add(null);
                    break;
                case 2:
                    arrayList.add(Boolean.valueOf(getBoolean(i6)));
                    break;
                case 3:
                    arrayList.add(Double.valueOf(getDouble(i6)));
                    break;
                case 4:
                    arrayList.add(getString(i6));
                    break;
                case 5:
                    ReadableNativeMap map = getMap(i6);
                    arrayList.add(map != null ? map.toHashMap() : null);
                    break;
                case 6:
                    ReadableNativeArray array = getArray(i6);
                    arrayList.add(array != null ? array.toArrayList() : null);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        return arrayList;
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public ReadableNativeArray getArray(int i6) {
        return (ReadableNativeArray) getLocalArray()[i6];
    }

    @Override // com.facebook.react.bridge.ReadableArray
    public ReadableNativeMap getMap(int i6) {
        return (ReadableNativeMap) getLocalArray()[i6];
    }
}
