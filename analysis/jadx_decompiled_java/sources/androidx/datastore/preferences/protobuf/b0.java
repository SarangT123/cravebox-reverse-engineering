package androidx.datastore.preferences.protobuf;

import com.facebook.react.views.text.TextAttributeProps;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
abstract class b0 {

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    class a implements b {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ AbstractC0591f f8391a;

        a(AbstractC0591f abstractC0591f) {
            this.f8391a = abstractC0591f;
        }

        @Override // androidx.datastore.preferences.protobuf.b0.b
        public byte a(int i6) {
            return this.f8391a.d(i6);
        }

        @Override // androidx.datastore.preferences.protobuf.b0.b
        public int size() {
            return this.f8391a.size();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    private interface b {
        byte a(int i6);

        int size();
    }

    static String a(AbstractC0591f abstractC0591f) {
        return b(new a(abstractC0591f));
    }

    static String b(b bVar) {
        StringBuilder sb = new StringBuilder(bVar.size());
        for (int i6 = 0; i6 < bVar.size(); i6++) {
            byte bA = bVar.a(i6);
            if (bA == 34) {
                sb.append("\\\"");
            } else if (bA == 39) {
                sb.append("\\'");
            } else if (bA != 92) {
                switch (bA) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case TextAttributeProps.TA_KEY_ALIGNMENT /* 12 */:
                        sb.append("\\f");
                        break;
                    case TextAttributeProps.TA_KEY_BEST_WRITING_DIRECTION /* 13 */:
                        sb.append("\\r");
                        break;
                    default:
                        if (bA < 32 || bA > 126) {
                            sb.append('\\');
                            sb.append((char) (((bA >>> 6) & 3) + 48));
                            sb.append((char) (((bA >>> 3) & 7) + 48));
                            sb.append((char) ((bA & 7) + 48));
                            break;
                        } else {
                            sb.append((char) bA);
                            break;
                        }
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    static String c(String str) {
        return a(AbstractC0591f.m(str));
    }
}
