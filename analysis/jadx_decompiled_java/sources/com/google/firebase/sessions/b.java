package com.google.firebase.sessions;

import E3.C0291b;
import E3.C0301l;
import E3.G;
import E3.H;
import E3.L;
import E3.V;
import E3.Z;
import E3.a0;
import E3.b0;
import E3.c0;
import H3.h;
import T4.AbstractC0390o;
import X4.i;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import androidx.datastore.core.CorruptionException;
import com.google.firebase.sessions.b;
import g5.InterfaceC1490a;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.m;
import o5.K;
import r3.InterfaceC1868b;
import s3.InterfaceC1894e;
import x.AbstractC2035a;
import y.C2073i;
import y.InterfaceC2062D;
import y.InterfaceC2072h;
import y.x;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public interface b {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    public interface a {
        a a(i iVar);

        a b(com.google.firebase.f fVar);

        b build();

        a c(InterfaceC1894e interfaceC1894e);

        a d(InterfaceC1868b interfaceC1868b);

        a e(i iVar);

        a f(Context context);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: com.google.firebase.sessions.b$b, reason: collision with other inner class name */
    public interface InterfaceC0217b {

        /* renamed from: a, reason: collision with root package name */
        public static final a f14157a = a.f14158a;

        /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
        /* renamed from: com.google.firebase.sessions.b$b$a */
        public static final class a {

            /* renamed from: a, reason: collision with root package name */
            static final /* synthetic */ a f14158a = new a();

            private a() {
            }

            private final InterfaceC2072h f(InterfaceC2062D interfaceC2062D, z.b bVar, List list, K k6, InterfaceC1490a interfaceC1490a) {
                return h() ? x.f18076a.a(interfaceC2062D, bVar, list, k6, interfaceC1490a) : C2073i.f17841a.a(interfaceC2062D, bVar, list, k6, interfaceC1490a);
            }

            static /* synthetic */ InterfaceC2072h g(a aVar, InterfaceC2062D interfaceC2062D, z.b bVar, List list, K k6, InterfaceC1490a interfaceC1490a, int i6, Object obj) {
                if ((i6 & 4) != 0) {
                    list = AbstractC0390o.i();
                }
                return aVar.f(interfaceC2062D, bVar, list, k6, interfaceC1490a);
            }

            private final boolean h() {
                try {
                    System.loadLibrary("datastore_shared_counter");
                    return true;
                } catch (SecurityException | UnsatisfiedLinkError unused) {
                    return false;
                }
            }

            private final void i(File file) throws IOException {
                File parentFile = file.getParentFile();
                if (parentFile == null) {
                    return;
                }
                if (parentFile.exists() && !parentFile.isDirectory() && m.b(parentFile.getName(), "firebaseSessions") && !parentFile.delete()) {
                    throw new IOException("Failed to delete conflicting file: " + parentFile);
                }
                if (parentFile.isDirectory()) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 26) {
                    try {
                        Files.createDirectories(parentFile.toPath(), new FileAttribute[0]);
                        return;
                    } catch (Exception e6) {
                        throw new IOException("Failed to create directory: " + parentFile, e6);
                    }
                }
                if (parentFile.mkdirs() || parentFile.isDirectory()) {
                    return;
                }
                throw new IOException("Failed to create directory: " + parentFile);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final h k(CorruptionException ex) {
                m.f(ex, "ex");
                Log.w("FirebaseSessions", "CorruptionException in session configs DataStore", ex);
                return H3.i.f1894a.b();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final File l(Context context) throws IOException {
                File fileA = AbstractC2035a.a(context, "firebaseSessions/sessionConfigsDataStore.data");
                f14158a.i(fileA);
                return fileA;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final G n(H h6, CorruptionException ex) {
                m.f(ex, "ex");
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", ex);
                return h6.b();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final File o(Context context) throws IOException {
                File fileA = AbstractC2035a.a(context, "firebaseSessions/sessionDataStore.data");
                f14158a.i(fileA);
                return fileA;
            }

            public final C0291b e(com.google.firebase.f firebaseApp) {
                m.f(firebaseApp, "firebaseApp");
                return L.f671a.b(firebaseApp);
            }

            public final InterfaceC2072h j(final Context appContext, i blockingDispatcher) {
                m.f(appContext, "appContext");
                m.f(blockingDispatcher, "blockingDispatcher");
                return g(this, H3.i.f1894a, new z.b(new Function1() { // from class: E3.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object d(Object obj) {
                        return b.InterfaceC0217b.a.k((CorruptionException) obj);
                    }
                }), null, o5.L.a(blockingDispatcher), new InterfaceC1490a() { // from class: E3.p
                    @Override // g5.InterfaceC1490a
                    public final Object invoke() {
                        return b.InterfaceC0217b.a.l(appContext);
                    }
                }, 4, null);
            }

            public final InterfaceC2072h m(final Context appContext, i blockingDispatcher, final H sessionDataSerializer) {
                m.f(appContext, "appContext");
                m.f(blockingDispatcher, "blockingDispatcher");
                m.f(sessionDataSerializer, "sessionDataSerializer");
                return g(this, sessionDataSerializer, new z.b(new Function1() { // from class: E3.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object d(Object obj) {
                        return b.InterfaceC0217b.a.n(sessionDataSerializer, (CorruptionException) obj);
                    }
                }), null, o5.L.a(blockingDispatcher), new InterfaceC1490a() { // from class: E3.r
                    @Override // g5.InterfaceC1490a
                    public final Object invoke() {
                        return b.InterfaceC0217b.a.o(appContext);
                    }
                }, 4, null);
            }

            public final Z p() {
                return a0.f771a;
            }

            public final b0 q() {
                return c0.f814a;
            }
        }
    }

    C0301l a();

    V b();
}
