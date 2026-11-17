package com.facebook.react.common.mapbuffer;

import h5.InterfaceC1569a;
import j5.c;
import java.util.List;
import kotlin.enums.EnumEntries;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface MapBuffer extends Iterable<Entry>, InterfaceC1569a {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final c KEY_RANGE = new c(0, 65535);

        private Companion() {
        }

        public final c getKEY_RANGE$ReactAndroid_release() {
            return KEY_RANGE;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class DataType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DataType[] $VALUES;
        public static final DataType BOOL = new DataType("BOOL", 0);
        public static final DataType INT = new DataType("INT", 1);
        public static final DataType DOUBLE = new DataType("DOUBLE", 2);
        public static final DataType STRING = new DataType("STRING", 3);
        public static final DataType MAP = new DataType("MAP", 4);
        public static final DataType LONG = new DataType("LONG", 5);

        private static final /* synthetic */ DataType[] $values() {
            return new DataType[]{BOOL, INT, DOUBLE, STRING, MAP, LONG};
        }

        static {
            DataType[] dataTypeArr$values = $values();
            $VALUES = dataTypeArr$values;
            $ENTRIES = Z4.a.a(dataTypeArr$values);
        }

        private DataType(String str, int i6) {
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static DataType valueOf(String str) {
            return (DataType) Enum.valueOf(DataType.class, str);
        }

        public static DataType[] values() {
            return (DataType[]) $VALUES.clone();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface Entry {
        boolean getBooleanValue();

        double getDoubleValue();

        int getIntValue();

        int getKey();

        long getLongValue();

        MapBuffer getMapBufferValue();

        String getStringValue();

        DataType getType();
    }

    boolean contains(int i6);

    Entry entryAt(int i6);

    boolean getBoolean(int i6);

    int getCount();

    double getDouble(int i6);

    int getInt(int i6);

    int getKeyOffset(int i6);

    long getLong(int i6);

    MapBuffer getMapBuffer(int i6);

    List<MapBuffer> getMapBufferList(int i6);

    String getString(int i6);

    DataType getType(int i6);
}
