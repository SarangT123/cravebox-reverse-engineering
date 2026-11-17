package d0;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.views.text.TextAttributeProps;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: d0.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1349a {

    /* renamed from: a, reason: collision with root package name */
    private byte[] f14837a;

    /* renamed from: b, reason: collision with root package name */
    private Map f14838b;

    /* renamed from: c, reason: collision with root package name */
    private List f14839c;

    /* renamed from: d, reason: collision with root package name */
    private String f14840d;

    /* renamed from: e, reason: collision with root package name */
    private Integer f14841e;

    /* renamed from: f, reason: collision with root package name */
    private List f14842f;

    /* renamed from: g, reason: collision with root package name */
    private byte[] f14843g;

    private C1349a() {
    }

    private static void h(C1349a c1349a, int i6, int i7, ByteBuffer byteBuffer) {
        if (i6 == 255) {
            j(c1349a, i7, byteBuffer);
            return;
        }
        switch (i6) {
            case 2:
            case 3:
                m(c1349a, i7, byteBuffer, 2);
                break;
            case 4:
            case 5:
                m(c1349a, i7, byteBuffer, 4);
                break;
            case 6:
            case 7:
                m(c1349a, i7, byteBuffer, 16);
                break;
            case 8:
            case 9:
                i(c1349a, i6, i7, byteBuffer);
                break;
            case 10:
                o(c1349a, i7, byteBuffer);
                break;
            default:
                switch (i6) {
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DX /* 20 */:
                        n(c1349a, i7, byteBuffer, 2);
                        break;
                    case TextAttributeProps.TA_KEY_TEXT_SHADOW_OFFSET_DY /* 21 */:
                        n(c1349a, i7, byteBuffer, 16);
                        break;
                    case TextAttributeProps.TA_KEY_IS_HIGHLIGHTED /* 22 */:
                        l(c1349a, i7, byteBuffer, 2);
                        break;
                    default:
                        switch (i6) {
                            case 31:
                                n(c1349a, i7, byteBuffer, 4);
                                break;
                            case IntBufferBatchMountItem.INSTRUCTION_UPDATE_PROPS /* 32 */:
                                l(c1349a, i7, byteBuffer, 4);
                                break;
                            case 33:
                                l(c1349a, i7, byteBuffer, 16);
                                break;
                        }
                }
        }
    }

    private static void i(C1349a c1349a, int i6, int i7, ByteBuffer byteBuffer) {
        if (c1349a.f14840d == null || i6 == 9) {
            byte[] bArr = new byte[i7];
            byteBuffer.get(bArr, 0, i7);
            c1349a.f14840d = new String(bArr, Charset.forName("UTF-8"));
        }
    }

    private static void j(C1349a c1349a, int i6, ByteBuffer byteBuffer) {
        if (i6 < 2) {
            return;
        }
        byte[] bArr = new byte[i6];
        c1349a.f14837a = bArr;
        byteBuffer.get(bArr, 0, i6);
    }

    public static C1349a k(byte[] bArr) {
        int i6;
        C1349a c1349a = new C1349a();
        c1349a.f14843g = bArr;
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        while (byteBufferOrder.remaining() >= 2 && (i6 = byteBufferOrder.get() & 255) != 0) {
            int i7 = i6 - 1;
            int i8 = byteBufferOrder.get() & 255;
            if (byteBufferOrder.remaining() < i7) {
                break;
            }
            h(c1349a, i8, i7, byteBufferOrder.slice().order(ByteOrder.LITTLE_ENDIAN));
            byteBufferOrder.position(byteBufferOrder.position() + i7);
        }
        return c1349a;
    }

    private static void l(C1349a c1349a, int i6, ByteBuffer byteBuffer, int i7) {
        if (i6 < i7) {
            return;
        }
        if (c1349a.f14838b == null) {
            c1349a.f14838b = new HashMap();
        }
        UUID uuidP = p(byteBuffer, i7);
        int i8 = i6 - i7;
        byte[] bArr = new byte[i8];
        byteBuffer.get(bArr, 0, i8);
        c1349a.f14838b.put(uuidP, bArr);
    }

    private static void m(C1349a c1349a, int i6, ByteBuffer byteBuffer, int i7) {
        if (c1349a.f14839c == null) {
            c1349a.f14839c = new ArrayList();
        }
        while (byteBuffer.remaining() >= i7 && byteBuffer.position() < i6) {
            c1349a.f14839c.add(p(byteBuffer, i7));
        }
    }

    private static void n(C1349a c1349a, int i6, ByteBuffer byteBuffer, int i7) {
        if (c1349a.f14842f == null) {
            c1349a.f14842f = new ArrayList();
        }
        while (byteBuffer.remaining() >= i7 && byteBuffer.position() < i6) {
            c1349a.f14842f.add(p(byteBuffer, i7));
        }
    }

    private static void o(C1349a c1349a, int i6, ByteBuffer byteBuffer) {
        if (i6 != 1) {
            return;
        }
        c1349a.f14841e = Integer.valueOf(byteBuffer.get());
    }

    private static UUID p(ByteBuffer byteBuffer, int i6) {
        long j6;
        long j7;
        long j8 = -9223371485494954757L;
        if (i6 == 2) {
            j6 = byteBuffer.getShort() & 65535;
        } else {
            if (i6 != 4) {
                if (i6 != 16) {
                    byteBuffer.position(byteBuffer.position() + i6);
                    return null;
                }
                j8 = byteBuffer.getLong();
                j7 = byteBuffer.getLong();
                return new UUID(j7, j8);
            }
            j6 = byteBuffer.getInt();
        }
        j7 = (j6 << 32) + 4096;
        return new UUID(j7, j8);
    }

    public String a() {
        return this.f14840d;
    }

    public byte[] b() {
        return this.f14837a;
    }

    public byte[] c() {
        return this.f14843g;
    }

    public Map d() {
        return this.f14838b;
    }

    public List e() {
        return this.f14839c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1349a c1349a = (C1349a) obj;
        if (Arrays.equals(this.f14837a, c1349a.f14837a) && Objects.equals(this.f14838b, c1349a.f14838b) && Objects.equals(this.f14839c, c1349a.f14839c) && Objects.equals(this.f14840d, c1349a.f14840d) && Objects.equals(this.f14841e, c1349a.f14841e) && Objects.equals(this.f14842f, c1349a.f14842f)) {
            return Arrays.equals(this.f14843g, c1349a.f14843g);
        }
        return false;
    }

    public List f() {
        return this.f14842f;
    }

    public Integer g() {
        return this.f14841e;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.f14837a) * 31;
        Map map = this.f14838b;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        List list = this.f14839c;
        int iHashCode3 = (iHashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        String str = this.f14840d;
        int iHashCode4 = (iHashCode3 + (str != null ? str.hashCode() : 0)) * 31;
        Integer num = this.f14841e;
        int iHashCode5 = (iHashCode4 + (num != null ? num.hashCode() : 0)) * 31;
        List list2 = this.f14842f;
        return ((iHashCode5 + (list2 != null ? list2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f14843g);
    }

    public String toString() {
        return "AdvertisementData{manufacturerData=" + Arrays.toString(this.f14837a) + ", serviceData=" + this.f14838b + ", serviceUUIDs=" + this.f14839c + ", localName='" + this.f14840d + "', txPowerLevel=" + this.f14841e + ", solicitedServiceUUIDs=" + this.f14842f + ", rawScanRecord=" + Arrays.toString(this.f14843g) + '}';
    }
}
