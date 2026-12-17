package sdk.pendo.io.h7;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatToggleButton;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.y;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lsdk/pendo/io/h7/a;", "Lsdk/pendo/io/h7/h;", "Landroidx/appcompat/widget/AppCompatToggleButton;", "", "id", Promotion.ACTION_VIEW, "zIndex", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "a", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class a implements h<AppCompatToggleButton> {
    @Override // sdk.pendo.io.h7.h
    public w a(int id, AppCompatToggleButton view, int zIndex, s privacy) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        Rect rectB = sdk.pendo.io.d7.n.a.b((View) view);
        Drawable background = view.getBackground();
        Drawable drawable = null;
        Drawable current = background != null ? background.getCurrent() : null;
        InsetDrawable insetDrawable = current instanceof InsetDrawable ? (InsetDrawable) current : null;
        Drawable drawable2 = insetDrawable != null ? insetDrawable.getDrawable() : null;
        LayerDrawable layerDrawable = drawable2 instanceof LayerDrawable ? (LayerDrawable) drawable2 : null;
        if (layerDrawable != null) {
            Rect rect = new Rect();
            layerDrawable.getPadding(rect);
            rectB.left += rect.left;
            rectB.top += rect.top;
            rectB.right -= rect.right;
            rectB.bottom -= rect.bottom;
            if (layerDrawable.getNumberOfLayers() > 1) {
                drawable = layerDrawable.getDrawable(layerDrawable.getNumberOfLayers() - 1);
            }
        }
        Drawable drawable3 = drawable;
        sdk.pendo.io.i7.a aVar = sdk.pendo.io.i7.a.a;
        sdk.pendo.io.n7.d dVarA = sdk.pendo.io.i7.a.a(aVar, id + 1, zIndex, rectB, view, (String) null, (Integer) null, 48, (Object) null);
        y yVarA = aVar.a(id + 2, zIndex, privacy, (Rect) null, view);
        yVarA.a(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
        dVarA.a(yVarA);
        if (drawable3 instanceof GradientDrawable) {
            Rect bounds = ((GradientDrawable) drawable3).getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            sdk.pendo.io.n7.d dVar = new sdk.pendo.io.n7.d(id + 3, zIndex, "ToggleDrawable");
            dVar.a(new sdk.pendo.io.n7.h(Integer.valueOf(rectB.bottom - bounds.top), sdk.pendo.io.n7.h.a.LENGTH));
            dVar.l(80);
            dVar.a(sdk.pendo.io.d7.c.a.a(drawable3));
            dVarA.a(dVar);
        }
        return dVarA;
    }
}
