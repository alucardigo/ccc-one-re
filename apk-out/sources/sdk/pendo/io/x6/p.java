package sdk.pendo.io.x6;

import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.views.custom.PendoBackCapture;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001c\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0001H\u0000¨\u0006\u0006"}, d2 = {"Landroid/view/View;", "", "x", "y", "", "a", "pendoIO_release"}, k = 2, mv = {1, 9, 0})
public final class p {
    public static final boolean a(View view, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (!(view instanceof sdk.pendo.io.s5.b) && !(view instanceof PendoBackCapture) && view.isShown() && view.getVisibility() == 0) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i3 = iArr[0];
            if (i <= view.getWidth() + i3 && i3 <= i) {
                int i4 = iArr[1];
                if (i2 <= view.getHeight() + i4 && i4 <= i2) {
                    return true;
                }
            }
        }
        return false;
    }
}
