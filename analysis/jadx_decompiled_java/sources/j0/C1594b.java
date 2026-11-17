package j0;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.m;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: j0.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1594b implements InterfaceC1593a {

    /* renamed from: b, reason: collision with root package name */
    public static final a f15885b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final File f15886a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    /* renamed from: j0.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final C1594b a(File file) {
            m.f(file, "file");
            return new C1594b(file, null);
        }

        public final C1594b b(File file) {
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (file != null) {
                return new C1594b(file, defaultConstructorMarker);
            }
            return null;
        }

        private a() {
        }
    }

    public /* synthetic */ C1594b(File file, DefaultConstructorMarker defaultConstructorMarker) {
        this(file);
    }

    public static final C1594b b(File file) {
        return f15885b.a(file);
    }

    public static final C1594b c(File file) {
        return f15885b.b(file);
    }

    @Override // j0.InterfaceC1593a
    public InputStream a() {
        return new FileInputStream(this.f15886a);
    }

    public final File d() {
        return this.f15886a;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C1594b)) {
            return false;
        }
        return m.b(this.f15886a, ((C1594b) obj).f15886a);
    }

    public int hashCode() {
        return this.f15886a.hashCode();
    }

    @Override // j0.InterfaceC1593a
    public long size() {
        return this.f15886a.length();
    }

    private C1594b(File file) {
        this.f15886a = file;
    }
}
