package f3;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* renamed from: f3.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1467a implements d {

    /* renamed from: a, reason: collision with root package name */
    private final int f15368a;

    /* renamed from: b, reason: collision with root package name */
    private final d[] f15369b;

    /* renamed from: c, reason: collision with root package name */
    private final C1468b f15370c;

    public C1467a(int i6, d... dVarArr) {
        this.f15368a = i6;
        this.f15369b = dVarArr;
        this.f15370c = new C1468b(i6);
    }

    @Override // f3.d
    public StackTraceElement[] a(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= this.f15368a) {
            return stackTraceElementArr;
        }
        StackTraceElement[] stackTraceElementArrA = stackTraceElementArr;
        for (d dVar : this.f15369b) {
            if (stackTraceElementArrA.length <= this.f15368a) {
                break;
            }
            stackTraceElementArrA = dVar.a(stackTraceElementArr);
        }
        return stackTraceElementArrA.length > this.f15368a ? this.f15370c.a(stackTraceElementArrA) : stackTraceElementArrA;
    }
}
