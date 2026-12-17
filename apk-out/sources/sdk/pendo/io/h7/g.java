package sdk.pendo.io.h7;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.card.MaterialCardView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.l7.s;
import sdk.pendo.io.n7.w;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\r"}, d2 = {"Lsdk/pendo/io/h7/g;", "Lsdk/pendo/io/h7/h;", "Lcom/google/android/material/card/MaterialCardView;", "", "id", Promotion.ACTION_VIEW, "zIndex", "Lsdk/pendo/io/l7/s;", "privacy", "Lsdk/pendo/io/n7/w;", "a", "<init>", "()V", "pendoIO_release"}, k = 1, mv = {1, 9, 0})
public final class g implements h<MaterialCardView> {
    @Override // sdk.pendo.io.h7.h
    public w a(int id, MaterialCardView view, int zIndex, s privacy) {
        Bitmap bitmapA;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(privacy, "privacy");
        Rect rectB = sdk.pendo.io.d7.n.a.b(view);
        sdk.pendo.io.i7.a aVar = sdk.pendo.io.i7.a.a;
        sdk.pendo.io.n7.d dVarA = sdk.pendo.io.i7.a.a(aVar, id + 1, zIndex, rectB, view, (String) null, (Integer) null, 48, (Object) null);
        if (view.isChecked() && view.getForeground() != null && (bitmapA = sdk.pendo.io.d7.f.a.a(view.getForeground(), privacy.d(), "ForegroundImageBitmap")) != null) {
            dVarA.a(aVar.a(id + 2, zIndex, rectB, bitmapA, "ForegroundImageBitmap"));
        }
        return dVarA;
    }
}
