package sdk.pendo.io.h7;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.core.view.GravityCompat;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.z;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lsdk/pendo/io/h7/e;", "Lsdk/pendo/io/h7/h;", "Landroid/widget/ImageView;", "", "id", Promotion.ACTION_VIEW, "zIndex", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "a", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class e implements h<ImageView> {

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            try {
                iArr[ImageView.ScaleType.MATRIX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_START.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x007b  */
    /* JADX WARN: Code duplicated, block: B:20:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x01be  */
    /* JADX WARN: Code duplicated, block: B:49:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:52:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:55:0x0203  */
    /* JADX WARN: Code duplicated, block: B:56:0x020c  */
    @Override // sdk.pendo.io.h7.h
    public w a(int id, ImageView view, int zIndex, s privacy) {
        int width;
        int height;
        sdk.pendo.io.n7.p pVar;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        Rect rectB = sdk.pendo.io.d7.n.a.b(view);
        sdk.pendo.io.i7.a aVar = sdk.pendo.io.i7.a.a;
        sdk.pendo.io.n7.d dVarA = sdk.pendo.io.i7.a.a(aVar, id + 1, zIndex, rectB, view, (String) null, (Integer) null, 48, (Object) null);
        dVarA.b(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
        dVarA.b(1);
        dVarA.c(16);
        Bitmap bitmapA = sdk.pendo.io.d7.f.a.a(view, privacy.d(), "ImageView" + view.getClass().getSimpleName());
        if (bitmapA != null) {
            Drawable drawable = view.getDrawable();
            if (drawable != null) {
                Integer numValueOf = Integer.valueOf(drawable.getIntrinsicWidth());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    width = numValueOf.intValue();
                } else {
                    width = bitmapA.getWidth();
                }
            } else {
                width = bitmapA.getWidth();
            }
            if (drawable != null) {
                Integer numValueOf2 = Integer.valueOf(drawable.getIntrinsicHeight());
                if (numValueOf2.intValue() <= 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    height = numValueOf2.intValue();
                } else {
                    height = bitmapA.getHeight();
                }
            } else {
                height = bitmapA.getHeight();
            }
            sdk.pendo.io.n7.i iVarA = aVar.a(id + 2, zIndex, (Rect) null, bitmapA, "ImageView" + view.getClass().getSimpleName());
            ImageView.ScaleType scaleType = view.getScaleType();
            switch (scaleType == null ? -1 : b.a[scaleType.ordinal()]) {
                case 1:
                    RectF rectF = new RectF(0.0f, 0.0f, width, height);
                    view.getImageMatrix().mapRect(rectF);
                    iVarA.a(new z(Integer.valueOf((int) rectF.width()), z.a.LENGTH));
                    iVarA.a(new sdk.pendo.io.n7.h(Integer.valueOf((int) rectF.height()), sdk.pendo.io.n7.h.a.LENGTH));
                    iVarA.a((sdk.pendo.io.n7.p) null);
                    if (!view.getCropToPadding() && (view.getPaddingStart() != 0 || view.getPaddingTop() != 0 || view.getPaddingEnd() != 0 || view.getPaddingBottom() != 0)) {
                        iVarA.a(-view.getPaddingStart(), -view.getPaddingTop(), -view.getPaddingEnd(), -view.getPaddingBottom());
                    }
                    ImageView.ScaleType scaleType2 = view.getScaleType();
                    i = scaleType2 != null ? b.a[scaleType2.ordinal()] : -1;
                    if (i != 5) {
                        if (i == 6) {
                            dVarA.b(GravityCompat.END);
                            i2 = 80;
                        }
                        dVarA.a(iVarA);
                    } else {
                        dVarA.b(GravityCompat.START);
                        i2 = 48;
                    }
                    dVarA.c(i2);
                    dVarA.a(iVarA);
                    break;
                case 2:
                    iVarA.a(new z(100, z.a.PERCENT));
                    iVarA.a(new sdk.pendo.io.n7.h(100, sdk.pendo.io.n7.h.a.PERCENT));
                    pVar = new sdk.pendo.io.n7.p(sdk.pendo.io.n7.p.a.COVER);
                    break;
                case 3:
                    iVarA.a(new z(100, z.a.PERCENT));
                    iVarA.a(new sdk.pendo.io.n7.h(100, sdk.pendo.io.n7.h.a.PERCENT));
                    pVar = new sdk.pendo.io.n7.p(sdk.pendo.io.n7.p.a.SCALE_DOWN);
                    break;
                case 4:
                case 5:
                case 6:
                    iVarA.a(new z(100, z.a.PERCENT));
                    iVarA.a(new sdk.pendo.io.n7.h(100, sdk.pendo.io.n7.h.a.PERCENT));
                    pVar = new sdk.pendo.io.n7.p(sdk.pendo.io.n7.p.a.CONTAIN);
                    break;
                case 7:
                    iVarA.a(new z(100, z.a.PERCENT));
                    iVarA.a(new sdk.pendo.io.n7.h(100, sdk.pendo.io.n7.h.a.PERCENT));
                    pVar = new sdk.pendo.io.n7.p(sdk.pendo.io.n7.p.a.FILL);
                    break;
                default:
                    iVarA.a(new z(Integer.valueOf(width), z.a.LENGTH));
                    iVarA.a(new sdk.pendo.io.n7.h(Integer.valueOf(height), sdk.pendo.io.n7.h.a.LENGTH));
                    iVarA.a((sdk.pendo.io.n7.p) null);
                    if (!view.getCropToPadding()) {
                        iVarA.a(-view.getPaddingStart(), -view.getPaddingTop(), -view.getPaddingEnd(), -view.getPaddingBottom());
                    }
                    ImageView.ScaleType scaleType3 = view.getScaleType();
                    if (scaleType3 != null) {
                    }
                    if (i != 5) {
                        if (i == 6) {
                            dVarA.b(GravityCompat.END);
                            i2 = 80;
                        }
                        dVarA.a(iVarA);
                    } else {
                        dVarA.b(GravityCompat.START);
                        i2 = 48;
                    }
                    dVarA.c(i2);
                    dVarA.a(iVarA);
                    break;
            }
            iVarA.a(pVar);
            if (!view.getCropToPadding()) {
                iVarA.a(-view.getPaddingStart(), -view.getPaddingTop(), -view.getPaddingEnd(), -view.getPaddingBottom());
            }
            ImageView.ScaleType scaleType4 = view.getScaleType();
            if (scaleType4 != null) {
            }
            if (i != 5) {
                if (i == 6) {
                    dVarA.b(GravityCompat.END);
                    i2 = 80;
                }
                dVarA.a(iVarA);
            } else {
                dVarA.b(GravityCompat.START);
                i2 = 48;
            }
            dVarA.c(i2);
            dVarA.a(iVarA);
        }
        return dVarA;
    }
}
