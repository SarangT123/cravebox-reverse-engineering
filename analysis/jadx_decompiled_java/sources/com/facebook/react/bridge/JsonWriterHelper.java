package com.facebook.react.bridge;

import android.util.JsonWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class JsonWriterHelper {
    public static final JsonWriterHelper INSTANCE = new JsonWriterHelper();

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

    private JsonWriterHelper() {
    }

    private final void dynamicValue(JsonWriter jsonWriter, Dynamic dynamic) throws IOException {
        switch (WhenMappings.$EnumSwitchMapping$0[dynamic.getType().ordinal()]) {
            case 1:
                jsonWriter.nullValue();
                return;
            case 2:
                jsonWriter.value(dynamic.asBoolean());
                return;
            case 3:
                jsonWriter.value(dynamic.asDouble());
                return;
            case 4:
                jsonWriter.value(dynamic.asString());
                return;
            case 5:
                ReadableMap readableMapAsMap = dynamic.asMap();
                if (readableMapAsMap == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                readableMapValue(jsonWriter, readableMapAsMap);
                S4.v vVar = S4.v.f4429a;
                return;
            case 6:
                ReadableArray readableArrayAsArray = dynamic.asArray();
                if (readableArrayAsArray == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                readableArrayValue(jsonWriter, readableArrayAsArray);
                S4.v vVar2 = S4.v.f4429a;
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private final void listValue(JsonWriter jsonWriter, List<?> list) throws IOException {
        jsonWriter.beginArray();
        Iterator<?> it = list.iterator();
        while (it.hasNext()) {
            objectValue(jsonWriter, it.next());
        }
        jsonWriter.endArray();
    }

    private final void mapValue(JsonWriter jsonWriter, Map<?, ?> map) throws IOException {
        jsonWriter.beginObject();
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            jsonWriter.name(String.valueOf(key));
            value(jsonWriter, value);
        }
        jsonWriter.endObject();
    }

    private final void objectValue(JsonWriter jsonWriter, Object obj) throws IOException {
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        if (obj instanceof String) {
            jsonWriter.value((String) obj);
            return;
        }
        if (obj instanceof Number) {
            jsonWriter.value((Number) obj);
        } else {
            if (obj instanceof Boolean) {
                jsonWriter.value(((Boolean) obj).booleanValue());
                return;
            }
            throw new IllegalArgumentException("Unknown value: " + obj);
        }
    }

    public static final void readableArrayValue(JsonWriter writer, ReadableArray value) throws IOException {
        kotlin.jvm.internal.m.f(writer, "writer");
        kotlin.jvm.internal.m.f(value, "value");
        writer.beginArray();
        try {
            int size = value.size();
            for (int i6 = 0; i6 < size; i6++) {
                switch (WhenMappings.$EnumSwitchMapping$0[value.getType(i6).ordinal()]) {
                    case 1:
                        writer.nullValue();
                        break;
                    case 2:
                        writer.value(value.getBoolean(i6));
                        break;
                    case 3:
                        writer.value(value.getDouble(i6));
                        break;
                    case 4:
                        writer.value(value.getString(i6));
                        break;
                    case 5:
                        ReadableMap map = value.getMap(i6);
                        JsonWriterHelper jsonWriterHelper = INSTANCE;
                        if (map == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        jsonWriterHelper.readableMapValue(writer, map);
                        S4.v vVar = S4.v.f4429a;
                        break;
                    case 6:
                        ReadableArray array = value.getArray(i6);
                        if (array == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        readableArrayValue(writer, array);
                        S4.v vVar2 = S4.v.f4429a;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            writer.endArray();
        } catch (Throwable th) {
            writer.endArray();
            throw th;
        }
    }

    private final void readableMapValue(JsonWriter jsonWriter, ReadableMap readableMap) throws IOException {
        jsonWriter.beginObject();
        try {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                jsonWriter.name(strNextKey);
                switch (WhenMappings.$EnumSwitchMapping$0[readableMap.getType(strNextKey).ordinal()]) {
                    case 1:
                        jsonWriter.nullValue();
                        break;
                    case 2:
                        jsonWriter.value(readableMap.getBoolean(strNextKey));
                        break;
                    case 3:
                        jsonWriter.value(readableMap.getDouble(strNextKey));
                        break;
                    case 4:
                        jsonWriter.value(readableMap.getString(strNextKey));
                        break;
                    case 5:
                        ReadableMap map = readableMap.getMap(strNextKey);
                        if (map == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        readableMapValue(jsonWriter, map);
                        S4.v vVar = S4.v.f4429a;
                        break;
                    case 6:
                        ReadableArray array = readableMap.getArray(strNextKey);
                        if (array == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        readableArrayValue(jsonWriter, array);
                        S4.v vVar2 = S4.v.f4429a;
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
            jsonWriter.endObject();
        } catch (Throwable th) {
            jsonWriter.endObject();
            throw th;
        }
    }

    public static final void value(JsonWriter writer, Object obj) throws IOException {
        kotlin.jvm.internal.m.f(writer, "writer");
        if (obj instanceof Map) {
            INSTANCE.mapValue(writer, (Map) obj);
            return;
        }
        if (obj instanceof List) {
            INSTANCE.listValue(writer, (List) obj);
            return;
        }
        if (obj instanceof ReadableMap) {
            INSTANCE.readableMapValue(writer, (ReadableMap) obj);
            return;
        }
        if (obj instanceof ReadableArray) {
            readableArrayValue(writer, (ReadableArray) obj);
        } else if (obj instanceof Dynamic) {
            INSTANCE.dynamicValue(writer, (Dynamic) obj);
        } else {
            INSTANCE.objectValue(writer, obj);
        }
    }
}
