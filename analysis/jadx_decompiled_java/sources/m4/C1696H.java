package m4;

import android.os.ParcelUuid;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: m4.H, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1696H {

    /* renamed from: a, reason: collision with root package name */
    public static final UUID f16437a = UUID.fromString("00000000-0000-1000-8000-00805F9B34FB");

    private byte[] a(byte[] bArr, int i6, int i7) {
        byte[] bArr2 = new byte[i7];
        System.arraycopy(bArr, i6, bArr2, 0, i7);
        return bArr2;
    }

    private int c(byte[] bArr, int i6, int i7, int i8, List list) {
        while (i7 > 0) {
            list.add(e(a(bArr, i6, i8)));
            i7 -= i8;
            i6 += i8;
        }
        return i6;
    }

    private int d(byte[] bArr, int i6, int i7, int i8, List list) {
        while (i7 > 0) {
            list.add(e(a(bArr, i6, i8)));
            i7 -= i8;
            i6 += i8;
        }
        return i6;
    }

    private static ParcelUuid e(byte[] bArr) {
        long j6;
        if (bArr == null) {
            throw new IllegalArgumentException("uuidBytes cannot be null");
        }
        int length = bArr.length;
        if (length != 2 && length != 4 && length != 16) {
            throw new IllegalArgumentException("uuidBytes length invalid - " + length);
        }
        if (length == 16) {
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            return new ParcelUuid(new UUID(byteBufferOrder.getLong(8), byteBufferOrder.getLong(0)));
        }
        if (length == 2) {
            j6 = (bArr[0] & 255) + ((bArr[1] & 255) << 8);
        } else {
            j6 = ((bArr[3] & 255) << 24) + (bArr[0] & 255) + ((bArr[1] & 255) << 8) + ((bArr[2] & 255) << 16);
        }
        UUID uuid = f16437a;
        return new ParcelUuid(new UUID(uuid.getMostSignificantBits() + (j6 << 32), uuid.getLeastSignificantBits()));
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public n4.e b(byte[] r17) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m4.C1696H.b(byte[]):n4.e");
    }
}
