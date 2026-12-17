package sdk.pendo.io.h7;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.widget.SeekBar;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.n7.v;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.z;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ(\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016J)\u0010\n\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\n\u0010\r¨\u0006\u0010"}, d2 = {"Lsdk/pendo/io/h7/l;", "Lsdk/pendo/io/h7/h;", "Landroid/widget/SeekBar;", "", "id", Promotion.ACTION_VIEW, "zIndex", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "a", "trackWidth", "thumbWidth", "(Landroid/widget/SeekBar;Ljava/lang/Integer;I)I", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class l implements h<SeekBar> {
    @Override // sdk.pendo.io.h7.h
    public w a(int id, SeekBar view, int zIndex, s privacy) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        Rect rectB = sdk.pendo.io.d7.n.a.b(view);
        sdk.pendo.io.i7.a aVar = sdk.pendo.io.i7.a.a;
        int i = id + 1;
        sdk.pendo.io.n7.d dVarA = sdk.pendo.io.i7.a.a(aVar, i, zIndex, new Rect(rectB), view, (String) null, (Integer) null, 48, (Object) null);
        dVarA.c(16);
        sdk.pendo.io.d7.f fVar = sdk.pendo.io.d7.f.a;
        Bitmap bitmapA = fVar.a(view.getProgressDrawable().getCurrent(), privacy.d(), "SeekbarTrack");
        if (bitmapA != null) {
            i = id + 2;
            sdk.pendo.io.n7.i iVarA = aVar.a(i, zIndex, (Rect) null, bitmapA, "SeekbarTrack");
            bitmap = bitmapA;
            iVarA.a(new z(Integer.valueOf(bitmap.getWidth()), z.a.LENGTH));
            iVarA.a(new sdk.pendo.io.n7.h(Integer.valueOf(bitmap.getHeight()), sdk.pendo.io.n7.h.a.LENGTH));
            iVarA.a(new sdk.pendo.io.n7.p(sdk.pendo.io.n7.p.a.COVER));
            iVarA.a(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
            dVarA.a(iVarA);
        } else {
            bitmap = bitmapA;
        }
        Bitmap bitmapA2 = fVar.a(view.getThumb().getCurrent(), privacy.d(), "Seekbar");
        if (bitmapA2 != null) {
            sdk.pendo.io.n7.i iVarA2 = aVar.a(i + 1, zIndex, (Rect) null, bitmapA2, "Seekbar");
            iVarA2.a(new z(Integer.valueOf(bitmapA2.getWidth()), z.a.LENGTH));
            iVarA2.a(new sdk.pendo.io.n7.h(Integer.valueOf(bitmapA2.getHeight()), sdk.pendo.io.n7.h.a.LENGTH));
            iVarA2.a(new sdk.pendo.io.n7.p(sdk.pendo.io.n7.p.a.COVER));
            iVarA2.a(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
            iVarA2.c(Integer.valueOf(a(view, bitmap != null ? Integer.valueOf(bitmap.getWidth()) : null, bitmapA2.getWidth())));
            iVarA2.a(new v(v.a.ABSOLUTE));
            dVarA.a(iVarA2);
        }
        return dVarA;
    }

    public final int a(SeekBar view, Integer trackWidth, int thumbWidth) {
        float progress;
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            int min = Build.VERSION.SDK_INT >= 26 ? view.getMin() : 0;
            int max = view.getMax() - min;
            progress = max > 0 ? (view.getProgress() - min) / max : 0.0f;
        } catch (Exception unused) {
            progress = 1.0f;
        }
        if (trackWidth == null) {
            return 0;
        }
        return ((int) (trackWidth.intValue() * progress)) - (thumbWidth / 2);
    }
}
