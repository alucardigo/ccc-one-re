package sdk.pendo.io.i7;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.d7.l;
import sdk.pendo.io.d7.n;
import sdk.pendo.io.e7.b;
import sdk.pendo.io.e7.c;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.l7.t;
import sdk.pendo.io.l7.u;
import sdk.pendo.io.n7.d;
import sdk.pendo.io.n7.g;
import sdk.pendo.io.n7.i;
import sdk.pendo.io.n7.v;
import sdk.pendo.io.n7.x;
import sdk.pendo.io.n7.y;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b$\u0010%J9\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\rJ9\u0010\f\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\f\u0010\u0014JG\u0010\f\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00152\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\f\u0010\u0018JE\u0010\f\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\u00152\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0019\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\f\u0010\u001aJW\u0010\f\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u001e\u001a\u00020\u00022\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\f\u0010#¨\u0006&"}, d2 = {"Lsdk/pendo/io/i7/a;", "", "", "id", "zIndex", "Lsdk/pendo/io/l7/s;", "privacy", "Landroid/graphics/Rect;", FirebaseAnalytics.Param.LOCATION, "Landroid/widget/TextView;", Promotion.ACTION_VIEW, "Lsdk/pendo/io/n7/y;", "a", "(IILsdk/pendo/io/l7/s;Landroid/graphics/Rect;Landroid/widget/TextView;)Lsdk/pendo/io/n7/y;", "locationOnScreen", "Landroid/graphics/Bitmap;", "bitmap", "", "elementName", "Lsdk/pendo/io/n7/i;", "(IILandroid/graphics/Rect;Landroid/graphics/Bitmap;Ljava/lang/String;)Lsdk/pendo/io/n7/i;", "Landroid/view/View;", "backgroundColorOverride", "Lsdk/pendo/io/n7/d;", "(IILandroid/graphics/Rect;Landroid/view/View;Ljava/lang/String;Ljava/lang/Integer;)Lsdk/pendo/io/n7/d;", "blockDepth", "(IILandroid/graphics/Rect;Landroid/view/View;Ljava/lang/String;I)Lsdk/pendo/io/n7/d;", "nodeId", "width", "height", "backgroundColor", "", "backgroundColorOpacity", "left", "top", "(IIIIIFII)Lsdk/pendo/io/n7/d;", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class a {
    public static final a a = new a();

    private a() {
    }

    public final d a(int id, int zIndex, Rect locationOnScreen, View view, String elementName, int blockDepth) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        d dVarA = a(id, zIndex, locationOnScreen, view, elementName, Integer.valueOf(t.INSTANCE.a(blockDepth)));
        u.a(dVarA, blockDepth);
        return dVarA;
    }

    public static /* synthetic */ d a(a aVar, int i, int i2, Rect rect, View view, String str, int i3, int i4, Object obj) {
        if ((i4 & 16) != 0) {
            str = view.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(str, "getSimpleName(...)");
        }
        String str2 = str;
        if ((i4 & 32) != 0) {
            i3 = 0;
        }
        return aVar.a(i, i2, rect, view, str2, i3);
    }

    public final d a(int id, int zIndex, Rect locationOnScreen, View view, String elementName, Integer backgroundColorOverride) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        d dVar = new d(id, zIndex, elementName);
        dVar.a(locationOnScreen);
        if (backgroundColorOverride == null) {
            backgroundColorOverride = sdk.pendo.io.d7.a.a.a(view);
        }
        dVar.a(backgroundColorOverride);
        dVar.a(c.a.a(view));
        dVar.a(b.a.a(view));
        dVar.a(sdk.pendo.io.e7.a.a.a(view));
        dVar.b(Integer.valueOf((int) view.getElevation()));
        dVar.a(Float.valueOf(view.getAlpha()));
        return dVar;
    }

    public static /* synthetic */ d a(a aVar, int i, int i2, Rect rect, View view, String str, Integer num, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            str = view.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(str, "getSimpleName(...)");
        }
        String str2 = str;
        if ((i3 & 32) != 0) {
            num = null;
        }
        return aVar.a(i, i2, rect, view, str2, num);
    }

    public final i a(int id, int zIndex, Rect locationOnScreen, Bitmap bitmap, String elementName) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(elementName, "elementName");
        i iVar = new i(id, zIndex, bitmap, elementName);
        iVar.a(locationOnScreen);
        iVar.a((v) null);
        return iVar;
    }

    public final y a(int id, int zIndex, s privacy, Rect location, TextView view) {
        int i;
        Bitmap bitmapA;
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        Intrinsics.checkNotNullParameter(view, "view");
        String simpleName = view.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        y yVar = new y(id, zIndex, simpleName, null, 8, null);
        l lVar = l.a;
        String strA = lVar.a(view, privacy);
        if (strA == null) {
            strA = "";
        }
        if (lVar.a(strA) && (bitmapA = sdk.pendo.io.d7.b.a(view)) != null) {
            g gVar = new g(id, zIndex, bitmapA, "FontIcon");
            gVar.a(location);
            return gVar;
        }
        yVar.d(strA);
        float fA = (int) l.a(lVar, view, 0, 2, (Object) null);
        yVar.a((fA / Resources.getSystem().getDisplayMetrics().heightPixels) * 90.0f);
        yVar.c(lVar.c(view));
        yVar.a(lVar.d(view));
        yVar.a(lVar.e(view));
        yVar.d(Integer.valueOf(lVar.f(view)));
        yVar.b(Float.valueOf(view.getLetterSpacing() * fA));
        yVar.l(view.getGravity());
        yVar.k(view.getGravity());
        n nVar = n.a;
        yVar.e(nVar.b(view));
        x xVarA = nVar.a(view);
        yVar.a(xVarA);
        String value = xVarA.getValue();
        if (Intrinsics.areEqual(value, x.a.LEFT.getCss())) {
            i = 3;
        } else {
            if (!Intrinsics.areEqual(value, x.a.CENTER.getCss())) {
                if (Intrinsics.areEqual(value, x.a.RIGHT.getCss())) {
                    i = 5;
                }
                yVar.b("1");
                yVar.f(lVar.b(view));
                yVar.p(view.getLineHeight());
                yVar.f(Integer.valueOf(view.getLayout().getLineCount()));
                yVar.a(location);
                yVar.a((v) null);
                return yVar;
            }
            i = 17;
        }
        yVar.b(i);
        yVar.b("1");
        yVar.f(lVar.b(view));
        yVar.p(view.getLineHeight());
        yVar.f(Integer.valueOf(view.getLayout().getLineCount()));
        yVar.a(location);
        yVar.a((v) null);
        return yVar;
    }

    public final d a(int nodeId, int zIndex, int width, int height, int backgroundColor, float backgroundColorOpacity, int left, int top) {
        d dVar = new d(nodeId, zIndex, "touch_outside");
        dVar.a(new Rect(left, top, width, height));
        dVar.a(Integer.valueOf(backgroundColor));
        dVar.a(Float.valueOf(backgroundColorOpacity));
        return dVar;
    }
}
