package sdk.pendo.io.h7;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RadioButton;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.y;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lsdk/pendo/io/h7/k;", "Lsdk/pendo/io/h7/h;", "Landroid/widget/RadioButton;", "", "id", Promotion.ACTION_VIEW, "zIndex", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "a", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class k implements h<RadioButton> {
    @Override // sdk.pendo.io.h7.h
    public w a(int id, RadioButton view, int zIndex, s privacy) {
        int paddingEnd;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        boolean z = view.getLayoutDirection() == 1;
        Rect rectB = sdk.pendo.io.d7.n.a.b((View) view);
        sdk.pendo.io.i7.a aVar = sdk.pendo.io.i7.a.a;
        int i = id + 1;
        sdk.pendo.io.n7.d dVarA = sdk.pendo.io.i7.a.a(aVar, i, zIndex, new Rect(rectB), view, (String) null, (Integer) null, 48, (Object) null);
        dVarA.c(view.getGravity());
        sdk.pendo.io.d7.f fVar = sdk.pendo.io.d7.f.a;
        Drawable drawableA = sdk.pendo.io.d7.c.a.a(view);
        sdk.pendo.io.n7.i iVarA = null;
        Bitmap bitmapA = fVar.a(drawableA != null ? drawableA.getCurrent() : null, privacy.d(), "RadioButtonDrawable");
        if (bitmapA != null) {
            i = id + 2;
            iVarA = aVar.a(i, zIndex, new Rect(0, 0, bitmapA.getWidth(), bitmapA.getHeight()), bitmapA, "RadioButtonDrawable");
        }
        y yVarA = aVar.a(1 + i, zIndex, privacy, (Rect) null, view);
        if (z) {
            yVarA.g(view.getPaddingEnd());
            paddingEnd = view.getPaddingStart();
        } else {
            yVarA.g(view.getPaddingStart());
            paddingEnd = view.getPaddingEnd();
        }
        yVarA.f(paddingEnd);
        yVarA.h(view.getPaddingTop());
        yVarA.e(view.getPaddingBottom());
        if (z) {
            dVarA.a(yVarA);
            if (iVarA != null) {
                dVarA.a(iVarA);
            }
            return dVarA;
        }
        if (iVarA != null) {
            dVarA.a(iVarA);
        }
        dVarA.a(yVarA);
        return dVarA;
    }
}
