package com.facebook.react.bridge;

import android.os.Bundle;
import android.os.Parcelable;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public final class Arguments {
    public static final Arguments INSTANCE = new Arguments();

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

    private Arguments() {
    }

    private final void addEntry(WritableNativeMap writableNativeMap, String str, Object obj) {
        Object objMakeNativeObject = makeNativeObject(obj);
        if (objMakeNativeObject == null) {
            writableNativeMap.putNull(str);
            return;
        }
        if (objMakeNativeObject instanceof Boolean) {
            writableNativeMap.putBoolean(str, ((Boolean) objMakeNativeObject).booleanValue());
            return;
        }
        if (objMakeNativeObject instanceof Integer) {
            writableNativeMap.putInt(str, ((Number) objMakeNativeObject).intValue());
            return;
        }
        if (objMakeNativeObject instanceof Number) {
            writableNativeMap.putDouble(str, ((Number) objMakeNativeObject).doubleValue());
            return;
        }
        if (objMakeNativeObject instanceof String) {
            writableNativeMap.putString(str, (String) objMakeNativeObject);
            return;
        }
        if (objMakeNativeObject instanceof WritableNativeArray) {
            writableNativeMap.putArray(str, (ReadableArray) objMakeNativeObject);
            return;
        }
        if (objMakeNativeObject instanceof WritableNativeMap) {
            writableNativeMap.putMap(str, (ReadableMap) objMakeNativeObject);
            return;
        }
        throw new IllegalArgumentException("Could not convert " + objMakeNativeObject.getClass());
    }

    public static final WritableArray createArray() {
        return new WritableNativeArray();
    }

    public static final WritableMap createMap() {
        return new WritableNativeMap();
    }

    public static final WritableArray fromArray(Object array) {
        kotlin.jvm.internal.m.f(array, "array");
        WritableArray writableArrayCreateArray = createArray();
        boolean z6 = array instanceof Object[];
        int i6 = 0;
        if (z6 && (((Object[]) array) instanceof String[])) {
            String[] strArr = (String[]) array;
            int length = strArr.length;
            while (i6 < length) {
                writableArrayCreateArray.pushString(strArr[i6]);
                i6++;
            }
        } else if (z6 && (((Object[]) array) instanceof Bundle[])) {
            Bundle[] bundleArr = (Bundle[]) array;
            int length2 = bundleArr.length;
            while (i6 < length2) {
                writableArrayCreateArray.pushMap(fromBundle(bundleArr[i6]));
                i6++;
            }
        } else if (array instanceof int[]) {
            int[] iArr = (int[]) array;
            int length3 = iArr.length;
            while (i6 < length3) {
                writableArrayCreateArray.pushInt(iArr[i6]);
                i6++;
            }
        } else if (array instanceof float[]) {
            int length4 = ((float[]) array).length;
            while (i6 < length4) {
                writableArrayCreateArray.pushDouble(r5[i6]);
                i6++;
            }
        } else if (array instanceof double[]) {
            double[] dArr = (double[]) array;
            int length5 = dArr.length;
            while (i6 < length5) {
                writableArrayCreateArray.pushDouble(dArr[i6]);
                i6++;
            }
        } else if (array instanceof boolean[]) {
            boolean[] zArr = (boolean[]) array;
            int length6 = zArr.length;
            while (i6 < length6) {
                writableArrayCreateArray.pushBoolean(zArr[i6]);
                i6++;
            }
        } else {
            if (!z6 || !(((Object[]) array) instanceof Parcelable[])) {
                throw new IllegalArgumentException("Unknown array type " + array.getClass());
            }
            Parcelable[] parcelableArr = (Parcelable[]) array;
            int length7 = parcelableArr.length;
            while (i6 < length7) {
                Parcelable parcelable = parcelableArr[i6];
                if (!(parcelable instanceof Bundle)) {
                    throw new IllegalArgumentException("Unexpected array member type " + parcelable.getClass());
                }
                writableArrayCreateArray.pushMap(fromBundle((Bundle) parcelable));
                i6++;
            }
        }
        return writableArrayCreateArray;
    }

    public static final WritableMap fromBundle(Bundle bundle) {
        kotlin.jvm.internal.m.f(bundle, "bundle");
        WritableMap writableMapCreateMap = createMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if (obj == null) {
                kotlin.jvm.internal.m.c(str);
                writableMapCreateMap.putNull(str);
            } else if (obj.getClass().isArray()) {
                kotlin.jvm.internal.m.c(str);
                writableMapCreateMap.putArray(str, fromArray(obj));
            } else if (obj instanceof String) {
                kotlin.jvm.internal.m.c(str);
                writableMapCreateMap.putString(str, (String) obj);
            } else if (obj instanceof Number) {
                if (obj instanceof Integer) {
                    kotlin.jvm.internal.m.c(str);
                    writableMapCreateMap.putInt(str, ((Number) obj).intValue());
                } else {
                    kotlin.jvm.internal.m.c(str);
                    writableMapCreateMap.putDouble(str, ((Number) obj).doubleValue());
                }
            } else if (obj instanceof Boolean) {
                kotlin.jvm.internal.m.c(str);
                writableMapCreateMap.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Bundle) {
                kotlin.jvm.internal.m.c(str);
                writableMapCreateMap.putMap(str, fromBundle((Bundle) obj));
            } else {
                if (!(obj instanceof List)) {
                    throw new IllegalArgumentException("Could not convert " + obj.getClass());
                }
                kotlin.jvm.internal.m.c(str);
                writableMapCreateMap.putArray(str, fromList((List) obj));
            }
        }
        return writableMapCreateMap;
    }

    public static final WritableNativeArray fromJavaArgs(Object obj) {
        kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return fromJavaArgs((Object[]) obj);
    }

    public static final WritableArray fromList(List<?> list) {
        kotlin.jvm.internal.m.f(list, "list");
        WritableArray writableArrayCreateArray = createArray();
        for (Object obj : list) {
            if (obj == null) {
                writableArrayCreateArray.pushNull();
            } else if (obj.getClass().isArray()) {
                writableArrayCreateArray.pushArray(fromArray(obj));
            } else if (obj instanceof Bundle) {
                writableArrayCreateArray.pushMap(fromBundle((Bundle) obj));
            } else if (obj instanceof List) {
                writableArrayCreateArray.pushArray(fromList((List) obj));
            } else if (obj instanceof String) {
                writableArrayCreateArray.pushString((String) obj);
            } else if (obj instanceof Integer) {
                writableArrayCreateArray.pushInt(((Number) obj).intValue());
            } else if (obj instanceof Number) {
                writableArrayCreateArray.pushDouble(((Number) obj).doubleValue());
            } else {
                if (!(obj instanceof Boolean)) {
                    throw new IllegalArgumentException("Unknown value type " + obj.getClass());
                }
                writableArrayCreateArray.pushBoolean(((Boolean) obj).booleanValue());
            }
        }
        return writableArrayCreateArray;
    }

    public static final WritableNativeArray makeNativeArray(List<?> list) {
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        if (list != null) {
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                Object objMakeNativeObject = INSTANCE.makeNativeObject(it.next());
                if (objMakeNativeObject == null) {
                    writableNativeArray.pushNull();
                } else if (objMakeNativeObject instanceof Boolean) {
                    writableNativeArray.pushBoolean(((Boolean) objMakeNativeObject).booleanValue());
                } else if (objMakeNativeObject instanceof Integer) {
                    writableNativeArray.pushInt(((Number) objMakeNativeObject).intValue());
                } else if (objMakeNativeObject instanceof Double) {
                    writableNativeArray.pushDouble(((Number) objMakeNativeObject).doubleValue());
                } else if (objMakeNativeObject instanceof String) {
                    writableNativeArray.pushString((String) objMakeNativeObject);
                } else if (objMakeNativeObject instanceof WritableNativeArray) {
                    writableNativeArray.pushArray((ReadableArray) objMakeNativeObject);
                } else {
                    if (!(objMakeNativeObject instanceof WritableNativeMap)) {
                        throw new IllegalArgumentException("Could not convert " + objMakeNativeObject.getClass());
                    }
                    writableNativeArray.pushMap((ReadableMap) objMakeNativeObject);
                }
            }
        }
        return writableNativeArray;
    }

    @InterfaceC1858a
    public static final WritableNativeMap makeNativeMap(Map<String, ? extends Object> map) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                INSTANCE.addEntry(writableNativeMap, entry.getKey(), entry.getValue());
            }
        }
        return writableNativeMap;
    }

    private final Object makeNativeObject(Object obj) {
        if (obj == null) {
            return null;
        }
        return ((obj instanceof Float) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short)) ? Double.valueOf(((Number) obj).doubleValue()) : obj.getClass().isArray() ? makeNativeArray(obj) : obj instanceof List ? makeNativeArray((List<?>) obj) : obj instanceof Map ? makeNativeMap((Map<String, ? extends Object>) obj) : obj instanceof Bundle ? makeNativeMap((Bundle) obj) : obj instanceof JavaOnlyMap ? makeNativeMap(((JavaOnlyMap) obj).toHashMap()) : obj instanceof JavaOnlyArray ? makeNativeArray((List<?>) ((JavaOnlyArray) obj).toArrayList()) : obj;
    }

    public static final Bundle toBundle(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        Bundle bundle = new Bundle();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (WhenMappings.$EnumSwitchMapping$0[readableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    bundle.putString(strNextKey, null);
                    break;
                case 2:
                    bundle.putBoolean(strNextKey, readableMap.getBoolean(strNextKey));
                    break;
                case 3:
                    bundle.putDouble(strNextKey, readableMap.getDouble(strNextKey));
                    break;
                case 4:
                    bundle.putString(strNextKey, readableMap.getString(strNextKey));
                    break;
                case 5:
                    bundle.putBundle(strNextKey, toBundle(readableMap.getMap(strNextKey)));
                    break;
                case 6:
                    bundle.putSerializable(strNextKey, toList(readableMap.getArray(strNextKey)));
                    break;
                default:
                    throw new IllegalArgumentException("Could not convert object with key: " + strNextKey + ".");
            }
        }
        return bundle;
    }

    public static final ArrayList<Object> toList(ReadableArray readableArray) {
        if (readableArray == null) {
            return null;
        }
        ArrayList<Object> arrayList = new ArrayList<>();
        int size = readableArray.size();
        for (int i6 = 0; i6 < size; i6++) {
            switch (WhenMappings.$EnumSwitchMapping$0[readableArray.getType(i6).ordinal()]) {
                case 1:
                    arrayList.add(null);
                    break;
                case 2:
                    arrayList.add(Boolean.valueOf(readableArray.getBoolean(i6)));
                    break;
                case 3:
                    double d6 = readableArray.getDouble(i6);
                    if (d6 == Math.rint(d6)) {
                        arrayList.add(Integer.valueOf((int) d6));
                        break;
                    } else {
                        arrayList.add(Double.valueOf(d6));
                        break;
                    }
                case 4:
                    arrayList.add(readableArray.getString(i6));
                    break;
                case 5:
                    arrayList.add(toBundle(readableArray.getMap(i6)));
                    break;
                case 6:
                    arrayList.add(toList(readableArray.getArray(i6)));
                    break;
                default:
                    throw new IllegalArgumentException("Could not convert object in array.");
            }
        }
        return arrayList;
    }

    public static final WritableNativeArray fromJavaArgs(Object[] args) {
        kotlin.jvm.internal.m.f(args, "args");
        WritableNativeArray writableNativeArray = new WritableNativeArray();
        int length = args.length;
        for (int i6 = 0; i6 < length; i6++) {
            Object obj = args[i6];
            Class<?> cls = obj != null ? obj.getClass() : null;
            if (cls == null) {
                writableNativeArray.pushNull();
            } else if (kotlin.jvm.internal.m.b(cls, Boolean.TYPE) || kotlin.jvm.internal.m.b(cls, Boolean.class)) {
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
                writableNativeArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (kotlin.jvm.internal.m.b(cls, Integer.TYPE) || kotlin.jvm.internal.m.b(cls, Integer.class)) {
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlin.Number");
                writableNativeArray.pushDouble(((Number) obj).doubleValue());
            } else if (kotlin.jvm.internal.m.b(cls, Double.TYPE) || kotlin.jvm.internal.m.b(cls, Double.class)) {
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlin.Double");
                writableNativeArray.pushDouble(((Double) obj).doubleValue());
            } else if (kotlin.jvm.internal.m.b(cls, Float.TYPE)) {
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlin.Float");
                writableNativeArray.pushDouble(((Float) obj).floatValue());
            } else if (kotlin.jvm.internal.m.b(cls, Float.class)) {
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type kotlin.Float");
                writableNativeArray.pushDouble(((Float) obj).floatValue());
            } else if (kotlin.jvm.internal.m.b(cls, String.class)) {
                writableNativeArray.pushString(obj.toString());
            } else if (kotlin.jvm.internal.m.b(cls, WritableNativeMap.class)) {
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type com.facebook.react.bridge.WritableNativeMap");
                writableNativeArray.pushMap((WritableNativeMap) obj);
            } else {
                if (!kotlin.jvm.internal.m.b(cls, WritableNativeArray.class)) {
                    throw new RuntimeException("Cannot convert argument of type " + cls);
                }
                kotlin.jvm.internal.m.d(obj, "null cannot be cast to non-null type com.facebook.react.bridge.WritableNativeArray");
                writableNativeArray.pushArray((WritableNativeArray) obj);
            }
        }
        return writableNativeArray;
    }

    @InterfaceC1858a
    public static final WritableNativeMap makeNativeMap(Bundle bundle) {
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Arguments arguments = INSTANCE;
                kotlin.jvm.internal.m.c(str);
                arguments.addEntry(writableNativeMap, str, bundle.get(str));
            }
        }
        return writableNativeMap;
    }

    public static final <T> WritableNativeArray makeNativeArray(final Object obj) {
        if (obj == null) {
            return new WritableNativeArray();
        }
        return makeNativeArray((List<?>) new AbstractList<Object>() { // from class: com.facebook.react.bridge.Arguments.makeNativeArray.1
            @Override // java.util.AbstractList, java.util.List
            public Object get(int i6) {
                return Array.get(obj, i6);
            }

            public int getSize() {
                return Array.getLength(obj);
            }

            @Override // java.util.AbstractList, java.util.List
            public final /* bridge */ Object remove(int i6) {
                return removeAt(i6);
            }

            public /* bridge */ Object removeAt(int i6) {
                return super.remove(i6);
            }

            @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
            public final /* bridge */ int size() {
                return getSize();
            }
        });
    }
}
