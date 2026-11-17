package com.google.firebase.messaging;

import com.facebook.react.fabric.mounting.mountitems.IntBufferBatchMountItem;
import com.facebook.react.uimanager.ViewDefaults;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Queue;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: com.google.firebase.messaging.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
abstract class AbstractC1319b {
    private static byte[] a(Queue queue, int i6) {
        if (queue.isEmpty()) {
            return new byte[0];
        }
        byte[] bArr = (byte[]) queue.remove();
        if (bArr.length == i6) {
            return bArr;
        }
        int length = i6 - bArr.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, i6);
        while (length > 0) {
            byte[] bArr2 = (byte[]) queue.remove();
            int iMin = Math.min(length, bArr2.length);
            System.arraycopy(bArr2, 0, bArrCopyOf, i6 - length, iMin);
            length -= iMin;
        }
        return bArrCopyOf;
    }

    public static InputStream b(InputStream inputStream, long j6) {
        return new a(inputStream, j6);
    }

    private static int c(long j6) {
        return j6 > 2147483647L ? ViewDefaults.NUMBER_OF_LINES : j6 < -2147483648L ? androidx.customview.widget.a.INVALID_ID : (int) j6;
    }

    public static byte[] d(InputStream inputStream) {
        return e(inputStream, new ArrayDeque(20), 0);
    }

    private static byte[] e(InputStream inputStream, Queue queue, int i6) throws IOException {
        int iMin = Math.min(8192, Math.max(IntBufferBatchMountItem.INSTRUCTION_UPDATE_LAYOUT, Integer.highestOneBit(i6) * 2));
        while (i6 < 2147483639) {
            int iMin2 = Math.min(iMin, 2147483639 - i6);
            byte[] bArr = new byte[iMin2];
            queue.add(bArr);
            int i7 = 0;
            while (i7 < iMin2) {
                int i8 = inputStream.read(bArr, i7, iMin2 - i7);
                if (i8 == -1) {
                    return a(queue, i6);
                }
                i7 += i8;
                i6 += i8;
            }
            iMin = c(iMin * (iMin < 4096 ? 4 : 2));
        }
        if (inputStream.read() == -1) {
            return a(queue, 2147483639);
        }
        throw new OutOfMemoryError("input is too large to fit in a byte array");
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.google.firebase.messaging.b$a */
    private static final class a extends FilterInputStream {

        /* renamed from: m, reason: collision with root package name */
        private long f13813m;

        /* renamed from: n, reason: collision with root package name */
        private long f13814n;

        a(InputStream inputStream, long j6) {
            super(inputStream);
            this.f13814n = -1L;
            this.f13813m = j6;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int available() {
            return (int) Math.min(((FilterInputStream) this).in.available(), this.f13813m);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void mark(int i6) {
            ((FilterInputStream) this).in.mark(i6);
            this.f13814n = this.f13813m;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            if (this.f13813m == 0) {
                return -1;
            }
            int i6 = ((FilterInputStream) this).in.read();
            if (i6 != -1) {
                this.f13813m--;
            }
            return i6;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void reset() {
            if (!((FilterInputStream) this).in.markSupported()) {
                throw new IOException("Mark not supported");
            }
            if (this.f13814n == -1) {
                throw new IOException("Mark not set");
            }
            ((FilterInputStream) this).in.reset();
            this.f13813m = this.f13814n;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long j6) throws IOException {
            long jSkip = ((FilterInputStream) this).in.skip(Math.min(j6, this.f13813m));
            this.f13813m -= jSkip;
            return jSkip;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i6, int i7) throws IOException {
            long j6 = this.f13813m;
            if (j6 == 0) {
                return -1;
            }
            int i8 = ((FilterInputStream) this).in.read(bArr, i6, (int) Math.min(i7, j6));
            if (i8 != -1) {
                this.f13813m -= i8;
            }
            return i8;
        }
    }
}
