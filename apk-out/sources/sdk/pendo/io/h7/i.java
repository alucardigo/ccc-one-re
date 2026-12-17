package sdk.pendo.io.h7;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.l7.u;
import sdk.pendo.io.l7.x;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.y;
import sdk.pendo.io.n7.z;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u000b*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u000bB\u0007¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, d2 = {"Lsdk/pendo/io/h7/i;", "Landroid/view/View;", "T", "Lsdk/pendo/io/h7/h;", "", "id", Promotion.ACTION_VIEW, "zIndex", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "a", "(ILandroid/view/View;ILsdk/pendo/io/l7/s;)Lsdk/pendo/io/n7/w;", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class i<T extends View> implements h<T> {
    @Override // sdk.pendo.io.h7.h
    public w a(int id, T view, int zIndex, s privacy) {
        w dVar;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        Rect rectB = sdk.pendo.io.d7.n.a.b(view);
        if (view.getClass().getSimpleName().equals("View")) {
            sdk.pendo.io.i7.a aVar = sdk.pendo.io.i7.a.a;
            sdk.pendo.io.n7.d dVarA = sdk.pendo.io.i7.a.a(aVar, id + 1, zIndex, rectB, view, (String) null, (Integer) null, 48, (Object) null);
            Bitmap bitmapA = sdk.pendo.io.d7.f.a.a(view, privacy.d(), "ViewBackground");
            if (bitmapA != null) {
                sdk.pendo.io.n7.i iVarA = aVar.a(id + 2, zIndex, (Rect) null, bitmapA, "ViewBackground");
                iVarA.a(new z(100, z.a.PERCENT));
                iVarA.a(new sdk.pendo.io.n7.h(100, sdk.pendo.io.n7.h.a.PERCENT));
                iVarA.a(new sdk.pendo.io.n7.p(sdk.pendo.io.n7.p.a.FILL));
                dVarA.a(iVarA);
            }
            return dVarA;
        }
        boolean zA = privacy.a();
        if (x.a.j()) {
            String simpleName = view.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            y yVar = new y(id + 1, zIndex, simpleName, null, 8, null);
            yVar.d(view.getClass().getSimpleName());
            yVar.e(Integer.valueOf(Math.min(40, view.getHeight())));
            yVar.o(17);
            dVar = yVar;
        } else {
            String simpleName2 = view.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName2, "getSimpleName(...)");
            dVar = new sdk.pendo.io.n7.d(id + 1, zIndex, simpleName2);
        }
        dVar.a(rectB);
        if (zA) {
            u.a(dVar, 0);
            return dVar;
        }
        dVar.a((Integer) (-3355444));
        return dVar;
    }
}
