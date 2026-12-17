package sdk.pendo.io.g7;

import android.view.View;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.d7.i;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u0010\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0003\u0010\u0007¨\u0006\b"}, d2 = {"Landroid/view/View;", Promotion.ACTION_VIEW, "", "a", "", "obj", "", "(Ljava/lang/Object;)Ljava/lang/Float;", "pendoIO_release"}, k = 2, mv = {1, 9, 0})
public final class f {
    public static final boolean a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Float fA = a((Object) view);
        return fA != null && fA.floatValue() <= 0.0f;
    }

    private static final Float a(Object obj) {
        i iVar = i.a;
        Object objA = iVar.a(obj, "mBackfaceOpacity");
        if (objA == null) {
            objA = iVar.a(obj, "backfaceOpacity");
        }
        boolean z = objA instanceof Float;
        if (z) {
            return (Float) objA;
        }
        if (z) {
            Float f = (Float) objA;
            f.floatValue();
            return f;
        }
        if (objA instanceof Number) {
            return Float.valueOf(((Number) objA).floatValue());
        }
        return null;
    }
}
