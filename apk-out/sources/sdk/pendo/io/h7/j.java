package sdk.pendo.io.h7;

import android.R;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.z;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lsdk/pendo/io/h7/j;", "Lsdk/pendo/io/h7/h;", "Landroid/widget/ProgressBar;", "", "id", Promotion.ACTION_VIEW, "zIndex", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "a", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class j implements h<ProgressBar> {
    @Override // sdk.pendo.io.h7.h
    public w a(int id, ProgressBar view, int zIndex, s privacy) {
        sdk.pendo.io.n7.i iVarA;
        sdk.pendo.io.n7.p pVar;
        Drawable drawableFindDrawableByLayerId;
        Bitmap bitmapA;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        Rect rectB = sdk.pendo.io.d7.n.a.b(view);
        sdk.pendo.io.i7.a aVar = sdk.pendo.io.i7.a.a;
        int i = id + 1;
        sdk.pendo.io.n7.d dVarA = sdk.pendo.io.i7.a.a(aVar, i, zIndex, new Rect(rectB), view, (String) null, (Integer) null, 48, (Object) null);
        dVarA.c(16);
        if (!(view instanceof RatingBar)) {
            Drawable progressDrawable = view.getProgressDrawable();
            LayerDrawable layerDrawable = progressDrawable instanceof LayerDrawable ? (LayerDrawable) progressDrawable : null;
            if (layerDrawable != null && (drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background)) != null && (bitmapA = sdk.pendo.io.d7.f.a.a(drawableFindDrawableByLayerId, privacy.d(), "ProgressBarBackground")) != null) {
                i = id + 2;
                aVar.a(i, zIndex, new Rect(0, 0, bitmapA.getWidth(), bitmapA.getHeight()), bitmapA, "ProgressBarBackground");
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            sdk.pendo.io.d7.f fVar = sdk.pendo.io.d7.f.a;
            Drawable currentDrawable = view.getCurrentDrawable();
            Bitmap bitmapA2 = fVar.a(currentDrawable != null ? currentDrawable.getCurrent() : null, privacy.d(), "ProgressBarDrawable");
            if (bitmapA2 != null) {
                iVarA = aVar.a(i + 1, zIndex, (Rect) null, bitmapA2, "ProgressBarDrawable");
                iVarA.a(new z(Integer.valueOf(bitmapA2.getWidth()), z.a.LENGTH));
                iVarA.a(new sdk.pendo.io.n7.h(Integer.valueOf(bitmapA2.getHeight()), sdk.pendo.io.n7.h.a.LENGTH));
                pVar = new sdk.pendo.io.n7.p(sdk.pendo.io.n7.p.a.COVER);
                iVarA.a(pVar);
                iVarA.a(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
                dVarA.a(iVarA);
                return dVarA;
            }
            return dVarA;
        }
        if (!view.isIndeterminate()) {
            Bitmap bitmapA3 = sdk.pendo.io.d7.f.a.a(view.getProgressDrawable(), privacy.d(), "ProgressBarDrawable");
            if (bitmapA3 != null) {
                iVarA = aVar.a(i + 1, zIndex, (Rect) null, bitmapA3, "ProgressBarDrawable");
                iVarA.a(new z(Integer.valueOf(bitmapA3.getWidth()), z.a.LENGTH));
                iVarA.a(new sdk.pendo.io.n7.h(Integer.valueOf(bitmapA3.getHeight()), sdk.pendo.io.n7.h.a.LENGTH));
                pVar = new sdk.pendo.io.n7.p(sdk.pendo.io.n7.p.a.COVER);
                iVarA.a(pVar);
                iVarA.a(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
                dVarA.a(iVarA);
                return dVarA;
            }
            return dVarA;
        }
        sdk.pendo.io.d7.f fVar2 = sdk.pendo.io.d7.f.a;
        Drawable indeterminateDrawable = view.getIndeterminateDrawable();
        Bitmap bitmapA4 = fVar2.a(indeterminateDrawable != null ? indeterminateDrawable.getCurrent() : null, privacy.d(), "ProgressBarDrawable");
        if (bitmapA4 != null) {
            iVarA = aVar.a(i + 1, zIndex, (Rect) null, bitmapA4, "ProgressBarDrawable");
            iVarA.a(new z(Integer.valueOf(bitmapA4.getWidth()), z.a.LENGTH));
            iVarA.a(new sdk.pendo.io.n7.h(Integer.valueOf(bitmapA4.getHeight()), sdk.pendo.io.n7.h.a.LENGTH));
            pVar = new sdk.pendo.io.n7.p(sdk.pendo.io.n7.p.a.COVER);
            iVarA.a(pVar);
            iVarA.a(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
            dVarA.a(iVarA);
            return dVarA;
        }
        return dVarA;
    }
}
