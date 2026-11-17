package Y2;

import W2.AbstractC0409j;
import Y2.h;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
class i implements d {

    /* renamed from: d, reason: collision with root package name */
    private static final Charset f5610d = Charset.forName("UTF-8");

    /* renamed from: a, reason: collision with root package name */
    private final File f5611a;

    /* renamed from: b, reason: collision with root package name */
    private final int f5612b;

    /* renamed from: c, reason: collision with root package name */
    private h f5613c;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements h.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ byte[] f5614a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int[] f5615b;

        a(byte[] bArr, int[] iArr) {
            this.f5614a = bArr;
            this.f5615b = iArr;
        }

        @Override // Y2.h.d
        public void a(InputStream inputStream, int i6) throws IOException {
            try {
                inputStream.read(this.f5614a, this.f5615b[0], i6);
                int[] iArr = this.f5615b;
                iArr[0] = iArr[0] + i6;
            } finally {
                inputStream.close();
            }
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        public final byte[] f5617a;

        /* renamed from: b, reason: collision with root package name */
        public final int f5618b;

        b(byte[] bArr, int i6) {
            this.f5617a = bArr;
            this.f5618b = i6;
        }
    }

    i(File file, int i6) {
        this.f5611a = file;
        this.f5612b = i6;
    }

    private void f(long j6, String str) {
        if (this.f5613c == null) {
            return;
        }
        if (str == null) {
            str = "null";
        }
        try {
            int i6 = this.f5612b / 4;
            if (str.length() > i6) {
                str = "..." + str.substring(str.length() - i6);
            }
            this.f5613c.t(String.format(Locale.US, "%d %s%n", Long.valueOf(j6), str.replaceAll("\r", " ").replaceAll(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, " ")).getBytes(f5610d));
            while (!this.f5613c.R() && this.f5613c.n0() > this.f5612b) {
                this.f5613c.g0();
            }
        } catch (IOException e6) {
            T2.g.f().e("There was a problem writing to the Crashlytics log.", e6);
        }
    }

    private b g() {
        if (!this.f5611a.exists()) {
            return null;
        }
        h();
        h hVar = this.f5613c;
        if (hVar == null) {
            return null;
        }
        int[] iArr = {0};
        byte[] bArr = new byte[hVar.n0()];
        try {
            this.f5613c.F(new a(bArr, iArr));
        } catch (IOException e6) {
            T2.g.f().e("A problem occurred while reading the Crashlytics log file.", e6);
        }
        return new b(bArr, iArr[0]);
    }

    private void h() {
        if (this.f5613c == null) {
            try {
                this.f5613c = new h(this.f5611a);
            } catch (IOException e6) {
                T2.g.f().e("Could not open log file: " + this.f5611a, e6);
            }
        }
    }

    @Override // Y2.d
    public void a() throws IOException {
        AbstractC0409j.f(this.f5613c, "There was a problem closing the Crashlytics log file.");
        this.f5613c = null;
    }

    @Override // Y2.d
    public String b() {
        byte[] bArrC = c();
        if (bArrC != null) {
            return new String(bArrC, f5610d);
        }
        return null;
    }

    @Override // Y2.d
    public byte[] c() {
        b bVarG = g();
        if (bVarG == null) {
            return null;
        }
        int i6 = bVarG.f5618b;
        byte[] bArr = new byte[i6];
        System.arraycopy(bVarG.f5617a, 0, bArr, 0, i6);
        return bArr;
    }

    @Override // Y2.d
    public void d() throws IOException {
        a();
        this.f5611a.delete();
    }

    @Override // Y2.d
    public void e(long j6, String str) {
        h();
        f(j6, str);
    }
}
