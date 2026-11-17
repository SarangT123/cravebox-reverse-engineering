package com.facebook.react.devsupport;

import T4.AbstractC0390o;
import W5.C0432h;
import java.io.EOFException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import m5.AbstractC1715h;
import m5.C1714g;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class MultipartStreamReader {
    private static final String CRLF = "\r\n";
    public static final Companion Companion = new Companion(null);
    private final String boundary;
    private long lastProgressEvent;
    private final W5.j source;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface ChunkListener {
        void onChunkComplete(Map<String, String> map, C0432h c0432h, boolean z6);

        void onChunkProgress(Map<String, String> map, long j6, long j7);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public MultipartStreamReader(W5.j source, String boundary) {
        kotlin.jvm.internal.m.f(source, "source");
        kotlin.jvm.internal.m.f(boundary, "boundary");
        this.source = source;
        this.boundary = boundary;
    }

    private final void emitChunk(C0432h c0432h, boolean z6, ChunkListener chunkListener) throws EOFException {
        long jG0 = c0432h.g0(W5.k.f5304p.b("\r\n\r\n"));
        if (jG0 == -1) {
            chunkListener.onChunkComplete(T4.E.g(), c0432h, z6);
            return;
        }
        C0432h c0432h2 = new C0432h();
        C0432h c0432h3 = new C0432h();
        c0432h.read(c0432h2, jG0);
        c0432h.skip(r0.e());
        c0432h.K(c0432h3);
        chunkListener.onChunkComplete(parseHeaders(c0432h2), c0432h3, z6);
    }

    private final void emitProgress(Map<String, String> map, long j6, boolean z6, ChunkListener chunkListener) {
        if (chunkListener == null || map == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.lastProgressEvent > 16 || z6) {
            this.lastProgressEvent = jCurrentTimeMillis;
            chunkListener.onChunkProgress(map, j6, Long.parseLong(map.getOrDefault("Content-Length", "0")));
        }
    }

    private final Map<String, String> parseHeaders(C0432h c0432h) {
        List listI;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List listC = new C1714g(CRLF).c(c0432h.c0(), 0);
        if (listC.isEmpty()) {
            listI = AbstractC0390o.i();
        } else {
            ListIterator listIterator = listC.listIterator(listC.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listI = AbstractC0390o.c0(listC, listIterator.nextIndex() + 1);
                    break;
                }
            }
            listI = AbstractC0390o.i();
        }
        for (String str : (String[]) listI.toArray(new String[0])) {
            int iX = AbstractC1715h.X(str, ":", 0, false, 6, null);
            if (iX != -1) {
                String strSubstring = str.substring(0, iX);
                kotlin.jvm.internal.m.e(strSubstring, "substring(...)");
                int length = strSubstring.length() - 1;
                int i6 = 0;
                boolean z6 = false;
                while (i6 <= length) {
                    boolean z7 = kotlin.jvm.internal.m.g(strSubstring.charAt(!z6 ? i6 : length), 32) <= 0;
                    if (z6) {
                        if (!z7) {
                            break;
                        }
                        length--;
                    } else if (z7) {
                        i6++;
                    } else {
                        z6 = true;
                    }
                }
                String string = strSubstring.subSequence(i6, length + 1).toString();
                String strSubstring2 = str.substring(iX + 1);
                kotlin.jvm.internal.m.e(strSubstring2, "substring(...)");
                int length2 = strSubstring2.length() - 1;
                int i7 = 0;
                boolean z8 = false;
                while (i7 <= length2) {
                    boolean z9 = kotlin.jvm.internal.m.g(strSubstring2.charAt(!z8 ? i7 : length2), 32) <= 0;
                    if (z8) {
                        if (!z9) {
                            break;
                        }
                        length2--;
                    } else if (z9) {
                        i7++;
                    } else {
                        z8 = true;
                    }
                }
                linkedHashMap.put(string, strSubstring2.subSequence(i7, length2 + 1).toString());
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00cb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean readAllParts(com.facebook.react.devsupport.MultipartStreamReader.ChunkListener r26) throws java.io.EOFException {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.devsupport.MultipartStreamReader.readAllParts(com.facebook.react.devsupport.MultipartStreamReader$ChunkListener):boolean");
    }
}
