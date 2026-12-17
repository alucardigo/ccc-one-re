package sdk.pendo.io.j7;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.tabs.TabLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.d7.f;
import sdk.pendo.io.d7.n;
import sdk.pendo.io.h7.h;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.n7.d;
import sdk.pendo.io.n7.i;
import sdk.pendo.io.n7.v;
import sdk.pendo.io.n7.w;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lsdk/pendo/io/j7/b;", "Lsdk/pendo/io/h7/h;", "Lcom/google/android/material/tabs/TabLayout;", "", "id", Promotion.ACTION_VIEW, "zIndex", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "a", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class b implements h<TabLayout> {
    @Override // sdk.pendo.io.h7.h
    public w a(int id, TabLayout view, int zIndex, s privacy) {
        TabLayout.TabView tabView;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        n nVar = n.a;
        Rect rectB = nVar.b(view);
        sdk.pendo.io.i7.a aVar = sdk.pendo.io.i7.a.a;
        d dVarA = sdk.pendo.io.i7.a.a(aVar, id + 1, zIndex, rectB, view, (String) null, (Integer) null, 48, (Object) null);
        TabLayout.Tab tabAt = view.getTabAt(view.getSelectedTabPosition());
        if (tabAt != null && (tabView = tabAt.view) != null) {
            Rect rectB2 = nVar.b(tabView);
            Bitmap bitmapA = f.a.a(view.getTabSelectedIndicator().getCurrent(), privacy.d(), "TabViewIndicator");
            if (bitmapA != null) {
                Rect bounds = view.getTabSelectedIndicator().getCurrent().getBounds();
                Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
                int scrollX = (rectB.left + bounds.left) - view.getScrollX();
                i iVarA = aVar.a(id + 2, zIndex, new Rect(rectB2.left, (rectB2.top + rectB2.bottom) - bitmapA.getHeight(), bitmapA.getWidth(), bitmapA.getHeight()), bitmapA, "TabViewIndicator");
                iVarA.a(new v(v.a.ABSOLUTE));
                iVarA.c(Integer.valueOf(scrollX));
                dVarA.a(iVarA);
            }
        }
        return dVarA;
    }
}
