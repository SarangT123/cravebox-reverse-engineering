package com.facebook.soloader;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.ClosedByInterruptException;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public abstract class s {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    protected static class a extends UnsatisfiedLinkError {
        a(String str) {
            super(str);
        }
    }

    public static String[] a(h hVar) {
        return hVar instanceof i ? c((i) hVar) : b(hVar);
    }

    private static String[] b(h hVar) {
        long j6;
        long jF;
        long jG;
        long jG2;
        long jG3;
        long j7;
        long jG4;
        long j8;
        long jD;
        long j9;
        long jD2;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        long jG5 = g(hVar, byteBufferAllocate, 0L);
        if (jG5 != 1179403647) {
            throw new a("file is not ELF: magic is 0x" + Long.toHexString(jG5) + ", it should be " + Long.toHexString(1179403647L));
        }
        boolean z6 = h(hVar, byteBufferAllocate, 4L) == 1;
        long j10 = 5;
        if (h(hVar, byteBufferAllocate, 5L) == 2) {
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
        }
        long jG6 = z6 ? g(hVar, byteBufferAllocate, 28L) : d(hVar, byteBufferAllocate, 32L);
        if (z6) {
            j6 = 44;
            jF = f(hVar, byteBufferAllocate, 44L);
        } else {
            j6 = 44;
            jF = f(hVar, byteBufferAllocate, 56L);
        }
        int iF = f(hVar, byteBufferAllocate, z6 ? 42L : 54L);
        boolean z7 = z6;
        long j11 = 40;
        if (jF == 65535) {
            long jG7 = z7 ? g(hVar, byteBufferAllocate, 32L) : d(hVar, byteBufferAllocate, 40L);
            jF = z7 ? g(hVar, byteBufferAllocate, jG7 + 28) : g(hVar, byteBufferAllocate, jG7 + j6);
        }
        long j12 = jG6;
        long j13 = 0;
        while (true) {
            if (j13 >= jF) {
                jG = 0;
                break;
            }
            if ((z7 ? g(hVar, byteBufferAllocate, j12) : g(hVar, byteBufferAllocate, j12)) == 2) {
                jG = z7 ? g(hVar, byteBufferAllocate, j12 + 4) : d(hVar, byteBufferAllocate, j12 + 8);
            } else {
                j12 += iF;
                j13++;
                j11 = j11;
            }
        }
        long j14 = j11;
        if (jG == 0) {
            throw new a("ELF file does not contain dynamic linking information");
        }
        long j15 = jG;
        long jG8 = 0;
        int i6 = 0;
        while (true) {
            long jG9 = z7 ? g(hVar, byteBufferAllocate, j15) : d(hVar, byteBufferAllocate, j15);
            long j16 = j10;
            if (jG9 == 1) {
                if (i6 == Integer.MAX_VALUE) {
                    throw new a("malformed DT_NEEDED section");
                }
                i6++;
            } else if (jG9 == j16) {
                jG8 = z7 ? g(hVar, byteBufferAllocate, j15 + 4) : d(hVar, byteBufferAllocate, j15 + 8);
            }
            j15 += z7 ? 8L : 16L;
            if (jG9 == 0) {
                if (jG8 == 0) {
                    throw new a("Dynamic section string-table not found");
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= jF) {
                        jG2 = 0;
                        break;
                    }
                    if (z7) {
                        j7 = jG6;
                        jG4 = g(hVar, byteBufferAllocate, j7);
                    } else {
                        j7 = jG6;
                        jG4 = g(hVar, byteBufferAllocate, j7);
                    }
                    if (jG4 == 1) {
                        if (z7) {
                            j8 = jF;
                            jD = g(hVar, byteBufferAllocate, j7 + 8);
                        } else {
                            j8 = jF;
                            jD = d(hVar, byteBufferAllocate, j7 + 16);
                        }
                        if (z7) {
                            j9 = jD;
                            jD2 = g(hVar, byteBufferAllocate, j7 + 20);
                        } else {
                            j9 = jD;
                            jD2 = d(hVar, byteBufferAllocate, j7 + j14);
                        }
                        if (j9 <= jG8 && jG8 < j9 + jD2) {
                            jG2 = (z7 ? g(hVar, byteBufferAllocate, j7 + 4) : d(hVar, byteBufferAllocate, j7 + 8)) + (jG8 - j9);
                        }
                    } else {
                        j8 = jF;
                    }
                    jG6 = j7 + iF;
                    i7++;
                    jF = j8;
                }
                if (jG2 == 0) {
                    throw new a("did not find file offset of DT_STRTAB table");
                }
                String[] strArr = new String[i6];
                int i8 = 0;
                do {
                    jG3 = z7 ? g(hVar, byteBufferAllocate, jG) : d(hVar, byteBufferAllocate, jG);
                    if (jG3 == 1) {
                        strArr[i8] = e(hVar, byteBufferAllocate, (z7 ? g(hVar, byteBufferAllocate, jG + 4) : d(hVar, byteBufferAllocate, jG + 8)) + jG2);
                        if (i8 == Integer.MAX_VALUE) {
                            throw new a("malformed DT_NEEDED section");
                        }
                        i8++;
                    }
                    jG += z7 ? 8L : 16L;
                } while (jG3 != 0);
                if (i8 == i6) {
                    return strArr;
                }
                throw new a("malformed DT_NEEDED section");
            }
            j10 = j16;
        }
    }

    private static String[] c(i iVar) throws ClosedByInterruptException {
        int i6 = 0;
        while (true) {
            try {
                return b(iVar);
            } catch (ClosedByInterruptException e6) {
                i6++;
                if (i6 > 4) {
                    throw e6;
                }
                Thread.interrupted();
                p.c("MinElf", "retrying extract_DT_NEEDED due to ClosedByInterruptException", e6);
                iVar.f();
            }
        }
    }

    private static long d(h hVar, ByteBuffer byteBuffer, long j6) {
        i(hVar, byteBuffer, 8, j6);
        return byteBuffer.getLong();
    }

    private static String e(h hVar, ByteBuffer byteBuffer, long j6) {
        StringBuilder sb = new StringBuilder();
        while (true) {
            long j7 = 1 + j6;
            short sH = h(hVar, byteBuffer, j6);
            if (sH == 0) {
                return sb.toString();
            }
            sb.append((char) sH);
            j6 = j7;
        }
    }

    private static int f(h hVar, ByteBuffer byteBuffer, long j6) {
        i(hVar, byteBuffer, 2, j6);
        return byteBuffer.getShort() & 65535;
    }

    private static long g(h hVar, ByteBuffer byteBuffer, long j6) {
        i(hVar, byteBuffer, 4, j6);
        return byteBuffer.getInt() & 4294967295L;
    }

    private static short h(h hVar, ByteBuffer byteBuffer, long j6) {
        i(hVar, byteBuffer, 1, j6);
        return (short) (byteBuffer.get() & 255);
    }

    private static void i(h hVar, ByteBuffer byteBuffer, int i6, long j6) {
        int iB;
        byteBuffer.position(0);
        byteBuffer.limit(i6);
        while (byteBuffer.remaining() > 0 && (iB = hVar.B(byteBuffer, j6)) != -1) {
            j6 += iB;
        }
        if (byteBuffer.remaining() > 0) {
            throw new a("ELF file truncated");
        }
        byteBuffer.position(0);
    }
}
