package y;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import g5.InterfaceC1490a;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: y.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2063E {

    /* renamed from: b, reason: collision with root package name */
    public static final a f17781b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final NativeSharedCounter f17782c = new NativeSharedCounter();

    /* renamed from: a, reason: collision with root package name */
    private final long f17783a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: y.E$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final C2063E b(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
            int fd = parcelFileDescriptor.getFd();
            if (c().nativeTruncateFile(fd) != 0) {
                throw new IOException("Failed to truncate counter file");
            }
            long jNativeCreateSharedCounter = c().nativeCreateSharedCounter(fd);
            if (jNativeCreateSharedCounter >= 0) {
                return new C2063E(jNativeCreateSharedCounter, null);
            }
            throw new IOException("Failed to mmap counter file");
        }

        public final C2063E a(InterfaceC1490a produceFile) throws Throwable {
            ParcelFileDescriptor parcelFileDescriptorOpen;
            kotlin.jvm.internal.m.f(produceFile, "produceFile");
            try {
                parcelFileDescriptorOpen = ParcelFileDescriptor.open((File) produceFile.invoke(), 939524096);
                try {
                    C2063E c2063eB = b(parcelFileDescriptorOpen);
                    if (parcelFileDescriptorOpen != null) {
                        parcelFileDescriptorOpen.close();
                    }
                    return c2063eB;
                } catch (Throwable th) {
                    th = th;
                    if (parcelFileDescriptorOpen != null) {
                        parcelFileDescriptorOpen.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                parcelFileDescriptorOpen = null;
            }
        }

        public final NativeSharedCounter c() {
            return C2063E.f17782c;
        }

        public final void d() {
            System.loadLibrary("datastore_shared_counter");
        }

        private a() {
        }
    }

    public /* synthetic */ C2063E(long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6);
    }

    public final int b() {
        return f17782c.nativeGetCounterValue(this.f17783a);
    }

    public final int c() {
        return f17782c.nativeIncrementAndGetCounterValue(this.f17783a);
    }

    private C2063E(long j6) {
        this.f17783a = j6;
    }
}
