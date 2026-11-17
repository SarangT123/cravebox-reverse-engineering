package E;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    private final b f576a;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class a extends b {

        /* renamed from: a, reason: collision with root package name */
        private final TextView f577a;

        /* renamed from: b, reason: collision with root package name */
        private final d f578b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f579c = true;

        a(TextView textView) {
            this.f577a = textView;
            this.f578b = new d(textView);
        }

        private InputFilter[] f(InputFilter[] inputFilterArr) {
            int length = inputFilterArr.length;
            for (InputFilter inputFilter : inputFilterArr) {
                if (inputFilter == this.f578b) {
                    return inputFilterArr;
                }
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length);
            inputFilterArr2[length] = this.f578b;
            return inputFilterArr2;
        }

        private SparseArray g(InputFilter[] inputFilterArr) {
            SparseArray sparseArray = new SparseArray(1);
            for (int i6 = 0; i6 < inputFilterArr.length; i6++) {
                InputFilter inputFilter = inputFilterArr[i6];
                if (inputFilter instanceof d) {
                    sparseArray.put(i6, inputFilter);
                }
            }
            return sparseArray;
        }

        private InputFilter[] h(InputFilter[] inputFilterArr) {
            SparseArray sparseArrayG = g(inputFilterArr);
            if (sparseArrayG.size() == 0) {
                return inputFilterArr;
            }
            int length = inputFilterArr.length;
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length - sparseArrayG.size()];
            int i6 = 0;
            for (int i7 = 0; i7 < length; i7++) {
                if (sparseArrayG.indexOfKey(i7) < 0) {
                    inputFilterArr2[i6] = inputFilterArr[i7];
                    i6++;
                }
            }
            return inputFilterArr2;
        }

        private TransformationMethod j(TransformationMethod transformationMethod) {
            return transformationMethod instanceof h ? ((h) transformationMethod).a() : transformationMethod;
        }

        private void k() {
            this.f577a.setFilters(a(this.f577a.getFilters()));
        }

        private TransformationMethod m(TransformationMethod transformationMethod) {
            return ((transformationMethod instanceof h) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new h(transformationMethod);
        }

        @Override // E.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return !this.f579c ? h(inputFilterArr) : f(inputFilterArr);
        }

        @Override // E.f.b
        public boolean b() {
            return this.f579c;
        }

        @Override // E.f.b
        void c(boolean z6) {
            if (z6) {
                l();
            }
        }

        @Override // E.f.b
        void d(boolean z6) {
            this.f579c = z6;
            l();
            k();
        }

        @Override // E.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return this.f579c ? m(transformationMethod) : j(transformationMethod);
        }

        void i(boolean z6) {
            this.f579c = z6;
        }

        void l() {
            this.f577a.setTransformationMethod(e(this.f577a.getTransformationMethod()));
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b {
        b() {
        }

        abstract InputFilter[] a(InputFilter[] inputFilterArr);

        public abstract boolean b();

        abstract void c(boolean z6);

        abstract void d(boolean z6);

        abstract TransformationMethod e(TransformationMethod transformationMethod);
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private static class c extends b {

        /* renamed from: a, reason: collision with root package name */
        private final a f580a;

        c(TextView textView) {
            this.f580a = new a(textView);
        }

        private boolean f() {
            return !androidx.emoji2.text.f.i();
        }

        @Override // E.f.b
        InputFilter[] a(InputFilter[] inputFilterArr) {
            return f() ? inputFilterArr : this.f580a.a(inputFilterArr);
        }

        @Override // E.f.b
        public boolean b() {
            return this.f580a.b();
        }

        @Override // E.f.b
        void c(boolean z6) {
            if (f()) {
                return;
            }
            this.f580a.c(z6);
        }

        @Override // E.f.b
        void d(boolean z6) {
            if (f()) {
                this.f580a.i(z6);
            } else {
                this.f580a.d(z6);
            }
        }

        @Override // E.f.b
        TransformationMethod e(TransformationMethod transformationMethod) {
            return f() ? transformationMethod : this.f580a.e(transformationMethod);
        }
    }

    public f(TextView textView, boolean z6) {
        r.f.g(textView, "textView cannot be null");
        if (z6) {
            this.f576a = new a(textView);
        } else {
            this.f576a = new c(textView);
        }
    }

    public InputFilter[] a(InputFilter[] inputFilterArr) {
        return this.f576a.a(inputFilterArr);
    }

    public boolean b() {
        return this.f576a.b();
    }

    public void c(boolean z6) {
        this.f576a.c(z6);
    }

    public void d(boolean z6) {
        this.f576a.d(z6);
    }

    public TransformationMethod e(TransformationMethod transformationMethod) {
        return this.f576a.e(transformationMethod);
    }
}
