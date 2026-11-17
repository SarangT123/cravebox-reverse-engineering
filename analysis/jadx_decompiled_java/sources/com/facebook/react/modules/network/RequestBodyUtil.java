package com.facebook.react.modules.network;

import H5.C;
import H5.x;
import T4.AbstractC0390o;
import W5.AbstractC0427c;
import W5.E;
import W5.i;
import W5.k;
import android.content.Context;
import android.net.Uri;
import android.util.Base64;
import d5.AbstractC1418b;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.List;
import java.util.ListIterator;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.internal.m;
import m5.AbstractC1715h;
import m5.C1711d;
import m5.C1714g;
import r0.AbstractC1855a;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class RequestBodyUtil {
    private static final String CONTENT_ENCODING_GZIP = "gzip";
    public static final RequestBodyUtil INSTANCE = new RequestBodyUtil();
    private static final String NAME = "RequestBodyUtil";
    private static final String TEMP_FILE_SUFFIX = "temp";

    private RequestBodyUtil() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeQuietly(E e6) {
        try {
            e6.close();
        } catch (RuntimeException e7) {
            throw e7;
        } catch (Exception unused) {
        }
    }

    public static final C create(final x xVar, final InputStream inputStream) {
        m.f(inputStream, "inputStream");
        return new C() { // from class: com.facebook.react.modules.network.RequestBodyUtil.create.1
            @Override // H5.C
            public long contentLength() {
                try {
                    return inputStream.available();
                } catch (IOException unused) {
                    return 0L;
                }
            }

            @Override // H5.C
            public x contentType() {
                return xVar;
            }

            @Override // H5.C
            public void writeTo(i sink) {
                m.f(sink, "sink");
                E e6 = null;
                try {
                    e6 = AbstractC0427c.a().e(inputStream);
                    sink.C(e6);
                } finally {
                    if (e6 != null) {
                        RequestBodyUtil.INSTANCE.closeQuietly(e6);
                    }
                }
            }
        };
    }

    public static final C createGzip(x xVar, String body) throws IOException {
        m.f(body, "body");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            byte[] bytes = body.getBytes(C1711d.f16504b);
            m.e(bytes, "getBytes(...)");
            gZIPOutputStream.write(bytes);
            gZIPOutputStream.close();
            C.a aVar = C.Companion;
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            m.e(byteArray, "toByteArray(...)");
            return C.a.i(aVar, xVar, byteArray, 0, 0, 12, null);
        } catch (IOException unused) {
            return null;
        }
    }

    public static final ProgressRequestBody createProgressRequest(C requestBody, ProgressListener listener) {
        m.f(requestBody, "requestBody");
        m.f(listener, "listener");
        return new ProgressRequestBody(requestBody, listener);
    }

    private final InputStream getDownloadFileInputStream(Context context, Uri uri) throws IOException {
        File fileCreateTempFile = File.createTempFile(NAME, TEMP_FILE_SUFFIX, context.getApplicationContext().getCacheDir());
        fileCreateTempFile.deleteOnExit();
        URL url = new URL(uri.toString());
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        try {
            InputStream inputStreamOpenStream = url.openStream();
            try {
                ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStreamOpenStream);
                try {
                    fileOutputStream.getChannel().transferFrom(readableByteChannelNewChannel, 0L, Long.MAX_VALUE);
                    FileInputStream fileInputStream = new FileInputStream(fileCreateTempFile);
                    AbstractC1418b.a(readableByteChannelNewChannel, null);
                    AbstractC1418b.a(inputStreamOpenStream, null);
                    AbstractC1418b.a(fileOutputStream, null);
                    return fileInputStream;
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public static final C getEmptyBody(String method) {
        m.f(method, "method");
        int iHashCode = method.hashCode();
        if (iHashCode == 79599 ? method.equals("PUT") : iHashCode == 2461856 ? method.equals("POST") : iHashCode == 75900968 && method.equals("PATCH")) {
            return C.Companion.a(null, k.f5305q);
        }
        return null;
    }

    public static final InputStream getFileInputStream(Context context, String fileContentUriStr) {
        List listI;
        m.f(context, "context");
        m.f(fileContentUriStr, "fileContentUriStr");
        try {
            Uri uri = Uri.parse(fileContentUriStr);
            String scheme = uri.getScheme();
            if (scheme != null && AbstractC1715h.H(scheme, "http", false, 2, null)) {
                RequestBodyUtil requestBodyUtil = INSTANCE;
                m.c(uri);
                return requestBodyUtil.getDownloadFileInputStream(context, uri);
            }
            if (!AbstractC1715h.H(fileContentUriStr, "data:", false, 2, null)) {
                return context.getContentResolver().openInputStream(uri);
            }
            List listC = new C1714g(",").c(fileContentUriStr, 0);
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
            return new ByteArrayInputStream(Base64.decode(((String[]) listI.toArray(new String[0]))[1], 0));
        } catch (Exception e6) {
            AbstractC1855a.n("ReactNative", "Could not retrieve file for contentUri " + fileContentUriStr, e6);
            return null;
        }
    }

    public static final boolean isGzipEncoding(String str) {
        return AbstractC1715h.w(CONTENT_ENCODING_GZIP, str, true);
    }
}
