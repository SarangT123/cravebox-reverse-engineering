package com.facebook.react.common.mapbuffer;

import S4.t;
import T4.AbstractC0390o;
import com.facebook.jni.HybridClassBase;
import com.facebook.react.common.mapbuffer.MapBuffer;
import com.facebook.react.internal.featureflags.ReactNativeFeatureFlags;
import h5.InterfaceC1569a;
import j5.c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;
import m5.C1711d;
import r1.InterfaceC1858a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
@InterfaceC1858a
/* loaded from: classes.dex */
public final class ReadableMapBuffer extends HybridClassBase implements MapBuffer {
    private static final int ALIGNMENT = 254;
    private static final int BUCKET_SIZE = 12;
    public static final Companion Companion = new Companion(null);
    private static final MapBuffer.DataType[] DATA_TYPES = MapBuffer.DataType.values();
    private static final int HEADER_SIZE = 8;
    private static final int TYPE_OFFSET = 2;
    private static final int VALUE_OFFSET = 4;
    private final ByteBuffer buffer;
    private int count;
    private final int offsetToMapBuffer;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private final class MapBufferEntry implements MapBuffer.Entry {
        private final int bucketOffset;

        public MapBufferEntry(int i6) {
            this.bucketOffset = i6;
        }

        private final void assertType(MapBuffer.DataType dataType) {
            MapBuffer.DataType type = getType();
            if (dataType == type) {
                return;
            }
            throw new IllegalStateException(("Expected " + dataType + " for key: " + getKey() + " found " + type + " instead.").toString());
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public boolean getBooleanValue() {
            assertType(MapBuffer.DataType.BOOL);
            return ReadableMapBuffer.this.readBooleanValue(this.bucketOffset + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public double getDoubleValue() {
            assertType(MapBuffer.DataType.DOUBLE);
            return ReadableMapBuffer.this.readDoubleValue(this.bucketOffset + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public int getIntValue() {
            assertType(MapBuffer.DataType.INT);
            return ReadableMapBuffer.this.readIntValue(this.bucketOffset + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public int getKey() {
            return ReadableMapBuffer.this.m5readUnsignedShortBwKQO78(this.bucketOffset) & 65535;
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public long getLongValue() {
            assertType(MapBuffer.DataType.LONG);
            return ReadableMapBuffer.this.readLongValue(this.bucketOffset + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public MapBuffer getMapBufferValue() {
            assertType(MapBuffer.DataType.MAP);
            return ReadableMapBuffer.this.readMapBufferValue(this.bucketOffset + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public String getStringValue() {
            assertType(MapBuffer.DataType.STRING);
            return ReadableMapBuffer.this.readStringValue(this.bucketOffset + 4);
        }

        @Override // com.facebook.react.common.mapbuffer.MapBuffer.Entry
        public MapBuffer.DataType getType() {
            return ReactNativeFeatureFlags.enableAndroidTextMeasurementOptimizations() ? ReadableMapBuffer.DATA_TYPES[65535 & ReadableMapBuffer.this.m5readUnsignedShortBwKQO78(this.bucketOffset + 2)] : MapBuffer.DataType.values()[65535 & ReadableMapBuffer.this.m5readUnsignedShortBwKQO78(this.bucketOffset + 2)];
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MapBuffer.DataType.values().length];
            try {
                iArr[MapBuffer.DataType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MapBuffer.DataType.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MapBuffer.DataType.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MapBuffer.DataType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MapBuffer.DataType.STRING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MapBuffer.DataType.MAP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.facebook.react.common.mapbuffer.ReadableMapBuffer$iterator$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Iterator<MapBuffer.Entry>, InterfaceC1569a {
        private int current;
        private final int last;

        AnonymousClass1() {
            this.last = ReadableMapBuffer.this.getCount() - 1;
        }

        public final int getCurrent() {
            return this.current;
        }

        public final int getLast() {
            return this.last;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.current <= this.last;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final void setCurrent(int i6) {
            this.current = i6;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public MapBuffer.Entry next() {
            ReadableMapBuffer readableMapBuffer = ReadableMapBuffer.this;
            int i6 = this.current;
            this.current = i6 + 1;
            return readableMapBuffer.new MapBufferEntry(readableMapBuffer.getKeyOffsetForBucketIndex(i6));
        }
    }

    @InterfaceC1858a
    private ReadableMapBuffer(ByteBuffer byteBuffer, int i6) {
        this.buffer = byteBuffer;
        this.offsetToMapBuffer = i6;
        readHeader();
    }

    private final ReadableMapBuffer cloneWithOffset(int i6) {
        ByteBuffer byteBufferDuplicate = this.buffer.duplicate();
        byteBufferDuplicate.position(i6);
        m.e(byteBufferDuplicate, "apply(...)");
        return new ReadableMapBuffer(byteBufferDuplicate, i6);
    }

    private final int getBucketIndexForKey(int i6) {
        c kEY_RANGE$ReactAndroid_release = MapBuffer.Companion.getKEY_RANGE$ReactAndroid_release();
        int iC = kEY_RANGE$ReactAndroid_release.c();
        if (i6 <= kEY_RANGE$ReactAndroid_release.d() && iC <= i6) {
            short sE = t.e((short) i6);
            int count = getCount() - 1;
            int i7 = 0;
            while (i7 <= count) {
                int i8 = (i7 + count) >>> 1;
                int iM5readUnsignedShortBwKQO78 = m5readUnsignedShortBwKQO78(getKeyOffsetForBucketIndex(i8)) & 65535;
                int i9 = 65535 & sE;
                if (m.g(iM5readUnsignedShortBwKQO78, i9) < 0) {
                    i7 = i8 + 1;
                } else {
                    if (m.g(iM5readUnsignedShortBwKQO78, i9) <= 0) {
                        return i8;
                    }
                    count = i8 - 1;
                }
            }
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getKeyOffsetForBucketIndex(int i6) {
        return this.offsetToMapBuffer + 8 + (i6 * 12);
    }

    private final int getOffsetForDynamicData() {
        return getKeyOffsetForBucketIndex(getCount());
    }

    private final int getTypedValueOffsetForKey(int i6, MapBuffer.DataType dataType) {
        int bucketIndexForKey = getBucketIndexForKey(i6);
        if (bucketIndexForKey == -1) {
            throw new IllegalArgumentException(("Key not found: " + i6).toString());
        }
        MapBuffer.DataType dataType2 = readDataType(bucketIndexForKey);
        if (dataType2 == dataType) {
            return getKeyOffsetForBucketIndex(bucketIndexForKey) + 4;
        }
        throw new IllegalStateException(("Expected " + dataType + " for key: " + i6 + ", found " + dataType2 + " instead.").toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean readBooleanValue(int i6) {
        return readIntValue(i6) == 1;
    }

    private final MapBuffer.DataType readDataType(int i6) {
        int iM5readUnsignedShortBwKQO78 = m5readUnsignedShortBwKQO78(getKeyOffsetForBucketIndex(i6) + 2) & 65535;
        return ReactNativeFeatureFlags.enableAndroidTextMeasurementOptimizations() ? DATA_TYPES[iM5readUnsignedShortBwKQO78] : MapBuffer.DataType.values()[iM5readUnsignedShortBwKQO78];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final double readDoubleValue(int i6) {
        return this.buffer.getDouble(i6);
    }

    private final void readHeader() {
        if (this.buffer.getShort() != ALIGNMENT) {
            this.buffer.order(ByteOrder.LITTLE_ENDIAN);
        }
        this.count = m5readUnsignedShortBwKQO78(this.buffer.position()) & 65535;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int readIntValue(int i6) {
        return this.buffer.getInt(i6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long readLongValue(int i6) {
        return this.buffer.getLong(i6);
    }

    private final List<ReadableMapBuffer> readMapBufferListValue(int i6) {
        ArrayList arrayList = new ArrayList();
        int offsetForDynamicData = getOffsetForDynamicData() + this.buffer.getInt(i6);
        int i7 = this.buffer.getInt(offsetForDynamicData);
        int i8 = offsetForDynamicData + 4;
        int i9 = 0;
        while (i9 < i7) {
            int i10 = this.buffer.getInt(i8 + i9);
            int i11 = i9 + 4;
            arrayList.add(cloneWithOffset(i8 + i11));
            i9 = i11 + i10;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ReadableMapBuffer readMapBufferValue(int i6) {
        return cloneWithOffset(getOffsetForDynamicData() + this.buffer.getInt(i6) + 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String readStringValue(int i6) {
        int offsetForDynamicData = getOffsetForDynamicData() + this.buffer.getInt(i6);
        int i7 = this.buffer.getInt(offsetForDynamicData);
        byte[] bArr = new byte[i7];
        this.buffer.position(offsetForDynamicData + 4);
        this.buffer.get(bArr, 0, i7);
        return new String(bArr, C1711d.f16504b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: readUnsignedShort-BwKQO78, reason: not valid java name */
    public final short m5readUnsignedShortBwKQO78(int i6) {
        return t.e(this.buffer.getShort(i6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence toString$lambda$5(MapBuffer.Entry entry) {
        m.f(entry, "entry");
        StringBuilder sb = new StringBuilder();
        sb.append(entry.getKey());
        sb.append('=');
        switch (WhenMappings.$EnumSwitchMapping$0[entry.getType().ordinal()]) {
            case 1:
                sb.append(entry.getBooleanValue());
                return sb;
            case 2:
                sb.append(entry.getIntValue());
                return sb;
            case 3:
                sb.append(entry.getLongValue());
                return sb;
            case 4:
                sb.append(entry.getDoubleValue());
                return sb;
            case 5:
                sb.append('\"');
                sb.append(entry.getStringValue());
                sb.append('\"');
                return sb;
            case 6:
                sb.append(entry.getMapBufferValue().toString());
                return sb;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public boolean contains(int i6) {
        return getBucketIndexForKey(i6) != -1;
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public MapBuffer.Entry entryAt(int i6) {
        return new MapBufferEntry(getKeyOffsetForBucketIndex(i6));
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ReadableMapBuffer)) {
            return false;
        }
        ByteBuffer byteBuffer = this.buffer;
        ByteBuffer byteBuffer2 = ((ReadableMapBuffer) obj).buffer;
        if (byteBuffer == byteBuffer2) {
            return true;
        }
        byteBuffer.rewind();
        byteBuffer2.rewind();
        return m.b(byteBuffer, byteBuffer2);
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public boolean getBoolean(int i6) {
        return readBooleanValue(getTypedValueOffsetForKey(i6, MapBuffer.DataType.BOOL));
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public int getCount() {
        return this.count;
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public double getDouble(int i6) {
        return readDoubleValue(getTypedValueOffsetForKey(i6, MapBuffer.DataType.DOUBLE));
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public int getInt(int i6) {
        return readIntValue(getTypedValueOffsetForKey(i6, MapBuffer.DataType.INT));
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public int getKeyOffset(int i6) {
        return getBucketIndexForKey(i6);
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public long getLong(int i6) {
        return readLongValue(getTypedValueOffsetForKey(i6, MapBuffer.DataType.LONG));
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public List<ReadableMapBuffer> getMapBufferList(int i6) {
        return readMapBufferListValue(getTypedValueOffsetForKey(i6, MapBuffer.DataType.MAP));
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public String getString(int i6) {
        return readStringValue(getTypedValueOffsetForKey(i6, MapBuffer.DataType.STRING));
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public MapBuffer.DataType getType(int i6) {
        int bucketIndexForKey = getBucketIndexForKey(i6);
        if (bucketIndexForKey != -1) {
            return readDataType(bucketIndexForKey);
        }
        throw new IllegalArgumentException(("Key not found: " + i6).toString());
    }

    public int hashCode() {
        this.buffer.rewind();
        return this.buffer.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<MapBuffer.Entry> iterator() {
        return new AnonymousClass1();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{");
        AbstractC0390o.R(this, sb, null, null, null, 0, null, new Function1() { // from class: com.facebook.react.common.mapbuffer.a
            @Override // kotlin.jvm.functions.Function1
            public final Object d(Object obj) {
                return ReadableMapBuffer.toString$lambda$5((MapBuffer.Entry) obj);
            }
        }, 62, null);
        sb.append('}');
        String string = sb.toString();
        m.e(string, "toString(...)");
        return string;
    }

    @Override // com.facebook.react.common.mapbuffer.MapBuffer
    public ReadableMapBuffer getMapBuffer(int i6) {
        return readMapBufferValue(getTypedValueOffsetForKey(i6, MapBuffer.DataType.MAP));
    }
}
