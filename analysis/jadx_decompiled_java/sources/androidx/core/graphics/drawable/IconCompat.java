package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.AdaptiveIconDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
/* loaded from: classes.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k, reason: collision with root package name */
    static final PorterDuff.Mode f8007k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a, reason: collision with root package name */
    public int f8008a;

    /* renamed from: b, reason: collision with root package name */
    Object f8009b;

    /* renamed from: c, reason: collision with root package name */
    public byte[] f8010c;

    /* renamed from: d, reason: collision with root package name */
    public Parcelable f8011d;

    /* renamed from: e, reason: collision with root package name */
    public int f8012e;

    /* renamed from: f, reason: collision with root package name */
    public int f8013f;

    /* renamed from: g, reason: collision with root package name */
    public ColorStateList f8014g;

    /* renamed from: h, reason: collision with root package name */
    PorterDuff.Mode f8015h;

    /* renamed from: i, reason: collision with root package name */
    public String f8016i;

    /* renamed from: j, reason: collision with root package name */
    public String f8017j;

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class a {
        static int a(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.a(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getResId", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e6) {
                Log.e("IconCompat", "Unable to get icon resource", e6);
                return 0;
            } catch (NoSuchMethodException e7) {
                Log.e("IconCompat", "Unable to get icon resource", e7);
                return 0;
            } catch (InvocationTargetException e8) {
                Log.e("IconCompat", "Unable to get icon resource", e8);
                return 0;
            }
        }

        static String b(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.b(obj);
            }
            try {
                return (String) obj.getClass().getMethod("getResPackage", null).invoke(obj, null);
            } catch (IllegalAccessException e6) {
                Log.e("IconCompat", "Unable to get icon package", e6);
                return null;
            } catch (NoSuchMethodException e7) {
                Log.e("IconCompat", "Unable to get icon package", e7);
                return null;
            } catch (InvocationTargetException e8) {
                Log.e("IconCompat", "Unable to get icon package", e8);
                return null;
            }
        }

        static int c(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.c(obj);
            }
            try {
                return ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
            } catch (IllegalAccessException e6) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e6);
                return -1;
            } catch (NoSuchMethodException e7) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e7);
                return -1;
            } catch (InvocationTargetException e8) {
                Log.e("IconCompat", "Unable to get icon type " + obj, e8);
                return -1;
            }
        }

        static Uri d(Object obj) {
            if (Build.VERSION.SDK_INT >= 28) {
                return c.d(obj);
            }
            try {
                return (Uri) obj.getClass().getMethod("getUri", null).invoke(obj, null);
            } catch (IllegalAccessException e6) {
                Log.e("IconCompat", "Unable to get icon uri", e6);
                return null;
            } catch (NoSuchMethodException e7) {
                Log.e("IconCompat", "Unable to get icon uri", e7);
                return null;
            } catch (InvocationTargetException e8) {
                Log.e("IconCompat", "Unable to get icon uri", e8);
                return null;
            }
        }

        static Drawable e(Icon icon, Context context) {
            return icon.loadDrawable(context);
        }

        static Icon f(IconCompat iconCompat, Context context) {
            Icon iconCreateWithBitmap;
            switch (iconCompat.f8008a) {
                case -1:
                    return (Icon) iconCompat.f8009b;
                case 0:
                default:
                    throw new IllegalArgumentException("Unknown type");
                case 1:
                    iconCreateWithBitmap = Icon.createWithBitmap((Bitmap) iconCompat.f8009b);
                    break;
                case 2:
                    iconCreateWithBitmap = Icon.createWithResource(iconCompat.f(), iconCompat.f8012e);
                    break;
                case 3:
                    iconCreateWithBitmap = Icon.createWithData((byte[]) iconCompat.f8009b, iconCompat.f8012e, iconCompat.f8013f);
                    break;
                case 4:
                    iconCreateWithBitmap = Icon.createWithContentUri((String) iconCompat.f8009b);
                    break;
                case 5:
                    if (Build.VERSION.SDK_INT < 26) {
                        iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.a((Bitmap) iconCompat.f8009b, false));
                        break;
                    } else {
                        iconCreateWithBitmap = b.b((Bitmap) iconCompat.f8009b);
                        break;
                    }
                case 6:
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 30) {
                        iconCreateWithBitmap = d.a(iconCompat.h());
                        break;
                    } else {
                        if (context == null) {
                            throw new IllegalArgumentException("Context is required to resolve the file uri of the icon: " + iconCompat.h());
                        }
                        InputStream inputStreamI = iconCompat.i(context);
                        if (inputStreamI == null) {
                            throw new IllegalStateException("Cannot load adaptive icon from uri: " + iconCompat.h());
                        }
                        if (i6 < 26) {
                            iconCreateWithBitmap = Icon.createWithBitmap(IconCompat.a(BitmapFactory.decodeStream(inputStreamI), false));
                            break;
                        } else {
                            iconCreateWithBitmap = b.b(BitmapFactory.decodeStream(inputStreamI));
                            break;
                        }
                    }
            }
            ColorStateList colorStateList = iconCompat.f8014g;
            if (colorStateList != null) {
                iconCreateWithBitmap.setTintList(colorStateList);
            }
            PorterDuff.Mode mode = iconCompat.f8015h;
            if (mode != IconCompat.f8007k) {
                iconCreateWithBitmap.setTintMode(mode);
            }
            return iconCreateWithBitmap;
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class b {
        static Drawable a(Drawable drawable, Drawable drawable2) {
            return new AdaptiveIconDrawable(drawable, drawable2);
        }

        static Icon b(Bitmap bitmap) {
            return Icon.createWithAdaptiveBitmap(bitmap);
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class c {
        static int a(Object obj) {
            return ((Icon) obj).getResId();
        }

        static String b(Object obj) {
            return ((Icon) obj).getResPackage();
        }

        static int c(Object obj) {
            return ((Icon) obj).getType();
        }

        static Uri d(Object obj) {
            return ((Icon) obj).getUri();
        }
    }

    /* compiled from: r8-map-id-2cb8faa7e5824c5a688f124f245fcb26eb4dbad5921f75c40cd1c2aa7fbaa52c */
    static class d {
        static Icon a(Uri uri) {
            return Icon.createWithAdaptiveBitmapContentUri(uri);
        }
    }

    public IconCompat() {
        this.f8008a = -1;
        this.f8010c = null;
        this.f8011d = null;
        this.f8012e = 0;
        this.f8013f = 0;
        this.f8014g = null;
        this.f8015h = f8007k;
        this.f8016i = null;
    }

    static Bitmap a(Bitmap bitmap, boolean z6) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f6 = iMin;
        float f7 = 0.5f * f6;
        float f8 = 0.9166667f * f7;
        if (z6) {
            float f9 = 0.010416667f * f6;
            paint.setColor(0);
            paint.setShadowLayer(f9, 0.0f, f6 * 0.020833334f, 1023410176);
            canvas.drawCircle(f7, f7, f8, paint);
            paint.setShadowLayer(f9, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f7, f7, f8, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f7, f7, f8, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat b(Bitmap bitmap) {
        r.b.c(bitmap);
        IconCompat iconCompat = new IconCompat(1);
        iconCompat.f8009b = bitmap;
        return iconCompat;
    }

    public static IconCompat c(Resources resources, String str, int i6) {
        r.b.c(str);
        if (i6 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f8012e = i6;
        if (resources != null) {
            try {
                iconCompat.f8009b = resources.getResourceName(i6);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f8009b = str;
        }
        iconCompat.f8017j = str;
        return iconCompat;
    }

    private static String n(int i6) {
        switch (i6) {
            case 1:
                return "BITMAP";
            case 2:
                return "RESOURCE";
            case 3:
                return "DATA";
            case 4:
                return "URI";
            case 5:
                return "BITMAP_MASKABLE";
            case 6:
                return "URI_MASKABLE";
            default:
                return "UNKNOWN";
        }
    }

    public Bitmap d() {
        int i6 = this.f8008a;
        if (i6 == -1) {
            Object obj = this.f8009b;
            if (obj instanceof Bitmap) {
                return (Bitmap) obj;
            }
            return null;
        }
        if (i6 == 1) {
            return (Bitmap) this.f8009b;
        }
        if (i6 == 5) {
            return a((Bitmap) this.f8009b, true);
        }
        throw new IllegalStateException("called getBitmap() on " + this);
    }

    public int e() {
        int i6 = this.f8008a;
        if (i6 == -1) {
            return a.a(this.f8009b);
        }
        if (i6 == 2) {
            return this.f8012e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String f() {
        int i6 = this.f8008a;
        if (i6 == -1) {
            return a.b(this.f8009b);
        }
        if (i6 == 2) {
            String str = this.f8017j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f8009b).split(":", -1)[0] : this.f8017j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public int g() {
        int i6 = this.f8008a;
        return i6 == -1 ? a.c(this.f8009b) : i6;
    }

    public Uri h() {
        int i6 = this.f8008a;
        if (i6 == -1) {
            return a.d(this.f8009b);
        }
        if (i6 == 4 || i6 == 6) {
            return Uri.parse((String) this.f8009b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public InputStream i(Context context) {
        Uri uriH = h();
        String scheme = uriH.getScheme();
        if ("content".equals(scheme) || "file".equals(scheme)) {
            try {
                return context.getContentResolver().openInputStream(uriH);
            } catch (Exception e6) {
                Log.w("IconCompat", "Unable to load image from URI: " + uriH, e6);
                return null;
            }
        }
        try {
            return new FileInputStream(new File((String) this.f8009b));
        } catch (FileNotFoundException e7) {
            Log.w("IconCompat", "Unable to load image from path: " + uriH, e7);
            return null;
        }
    }

    public void j() {
        this.f8015h = PorterDuff.Mode.valueOf(this.f8016i);
        switch (this.f8008a) {
            case -1:
                Parcelable parcelable = this.f8011d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                this.f8009b = parcelable;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                Parcelable parcelable2 = this.f8011d;
                if (parcelable2 != null) {
                    this.f8009b = parcelable2;
                    return;
                }
                byte[] bArr = this.f8010c;
                this.f8009b = bArr;
                this.f8008a = 3;
                this.f8012e = 0;
                this.f8013f = bArr.length;
                return;
            case 2:
            case 4:
            case 6:
                String str = new String(this.f8010c, Charset.forName("UTF-16"));
                this.f8009b = str;
                if (this.f8008a == 2 && this.f8017j == null) {
                    this.f8017j = str.split(":", -1)[0];
                    return;
                }
                return;
            case 3:
                this.f8009b = this.f8010c;
                return;
        }
    }

    public void k(boolean z6) {
        this.f8016i = this.f8015h.name();
        switch (this.f8008a) {
            case -1:
                if (z6) {
                    throw new IllegalArgumentException("Can't serialize Icon created with IconCompat#createFromIcon");
                }
                this.f8011d = (Parcelable) this.f8009b;
                return;
            case 0:
            default:
                return;
            case 1:
            case 5:
                if (!z6) {
                    this.f8011d = (Parcelable) this.f8009b;
                    return;
                }
                Bitmap bitmap = (Bitmap) this.f8009b;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmap.compress(Bitmap.CompressFormat.PNG, 90, byteArrayOutputStream);
                this.f8010c = byteArrayOutputStream.toByteArray();
                return;
            case 2:
                this.f8010c = ((String) this.f8009b).getBytes(Charset.forName("UTF-16"));
                return;
            case 3:
                this.f8010c = (byte[]) this.f8009b;
                return;
            case 4:
            case 6:
                this.f8010c = this.f8009b.toString().getBytes(Charset.forName("UTF-16"));
                return;
        }
    }

    public Icon l() {
        return m(null);
    }

    public Icon m(Context context) {
        return a.f(this, context);
    }

    public String toString() {
        if (this.f8008a == -1) {
            return String.valueOf(this.f8009b);
        }
        StringBuilder sb = new StringBuilder("Icon(typ=");
        sb.append(n(this.f8008a));
        switch (this.f8008a) {
            case 1:
            case 5:
                sb.append(" size=");
                sb.append(((Bitmap) this.f8009b).getWidth());
                sb.append("x");
                sb.append(((Bitmap) this.f8009b).getHeight());
                break;
            case 2:
                sb.append(" pkg=");
                sb.append(this.f8017j);
                sb.append(" id=");
                sb.append(String.format("0x%08x", Integer.valueOf(e())));
                break;
            case 3:
                sb.append(" len=");
                sb.append(this.f8012e);
                if (this.f8013f != 0) {
                    sb.append(" off=");
                    sb.append(this.f8013f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb.append(" uri=");
                sb.append(this.f8009b);
                break;
        }
        if (this.f8014g != null) {
            sb.append(" tint=");
            sb.append(this.f8014g);
        }
        if (this.f8015h != f8007k) {
            sb.append(" mode=");
            sb.append(this.f8015h);
        }
        sb.append(")");
        return sb.toString();
    }

    IconCompat(int i6) {
        this.f8010c = null;
        this.f8011d = null;
        this.f8012e = 0;
        this.f8013f = 0;
        this.f8014g = null;
        this.f8015h = f8007k;
        this.f8016i = null;
        this.f8008a = i6;
    }
}
