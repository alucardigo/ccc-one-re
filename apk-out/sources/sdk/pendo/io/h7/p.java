package sdk.pendo.io.h7;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.n7.w;
import sdk.pendo.io.n7.z;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lsdk/pendo/io/h7/p;", "Lsdk/pendo/io/h7/h;", "Landroid/widget/TextView;", "", "id", Promotion.ACTION_VIEW, "zIndex", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "a", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class p implements h<TextView> {
    /* JADX WARN: Type inference failed for: r12v4, types: [T, java.lang.Object, sdk.pendo.io.n7.i, sdk.pendo.io.n7.w] */
    /* JADX WARN: Type inference failed for: r12v6, types: [T, java.lang.Object, sdk.pendo.io.n7.i, sdk.pendo.io.n7.w] */
    @Override // sdk.pendo.io.h7.h
    public w a(int id, TextView view, int zIndex, s privacy) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        Rect rectB = sdk.pendo.io.d7.n.a.b((View) view);
        sdk.pendo.io.i7.a aVar = sdk.pendo.io.i7.a.a;
        int i = id + 1;
        sdk.pendo.io.n7.d dVarA = sdk.pendo.io.i7.a.a(aVar, i, zIndex, rectB, view, (String) null, (Integer) null, 48, (Object) null);
        dVarA.b(view.getPaddingStart(), view.getPaddingTop(), view.getPaddingEnd(), view.getPaddingBottom());
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        sdk.pendo.io.d7.f fVar = sdk.pendo.io.d7.f.a;
        Bitmap bitmapA = fVar.a(view.getCompoundDrawables()[0], privacy.d(), "CheckedTextViewStartDrawable");
        if (bitmapA != null) {
            int i2 = id + 2;
            ?? A = aVar.a(i2, zIndex, (Rect) null, bitmapA, "CheckedTextViewStartDrawable");
            A.a(new z(Integer.valueOf(bitmapA.getWidth()), z.a.LENGTH));
            A.a(new sdk.pendo.io.n7.h(Integer.valueOf(bitmapA.getHeight()), sdk.pendo.io.n7.h.a.LENGTH));
            A.a(new sdk.pendo.io.n7.p(sdk.pendo.io.n7.p.a.COVER));
            A.l(16);
            A.f(view.getCompoundDrawablePadding());
            objectRef.element = A;
            Intrinsics.checkNotNull(A);
            dVarA.a((w) A);
            i = i2;
        }
        dVarA.a(aVar.a(i + 1, zIndex, privacy, (Rect) null, view));
        Bitmap bitmapA2 = fVar.a(view.getCompoundDrawables()[2], privacy.d(), "CheckedTextViewEndDrawable");
        if (bitmapA2 != null) {
            ?? A2 = aVar.a(i + 2, zIndex, (Rect) null, bitmapA2, "CheckedTextViewEndDrawable");
            A2.a(new z(Integer.valueOf(bitmapA2.getWidth()), z.a.LENGTH));
            A2.a(new sdk.pendo.io.n7.h(Integer.valueOf(bitmapA2.getHeight()), sdk.pendo.io.n7.h.a.LENGTH));
            A2.a(new sdk.pendo.io.n7.p(sdk.pendo.io.n7.p.a.COVER));
            A2.l(16);
            A2.g(view.getCompoundDrawablePadding());
            objectRef2.element = A2;
            Intrinsics.checkNotNull(A2);
            dVarA.a((w) A2);
        }
        return dVarA;
    }
}
