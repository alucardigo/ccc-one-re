package sdk.pendo.io.l7;

import android.view.View;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import sdk.pendo.io.PrivacyAction;
import sdk.pendo.io.R;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¨\u0006\u0003"}, d2 = {"Landroid/view/View;", "Lsdk/pendo/io/PrivacyAction;", "a", "pendoIO_release"}, k = 2, mv = {1, 9, 0})
public final class n {
    public static final PrivacyAction a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object tag = view.getTag(R.id.pnd_replay_privacy);
        String str = tag instanceof String ? (String) tag : null;
        if (str == null) {
            return null;
        }
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = str.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        int iHashCode = lowerCase.hashCode();
        if (iHashCode != -840425211) {
            if (iHashCode != 3344108) {
                if (iHashCode == 93832333 && lowerCase.equals("block")) {
                    return PrivacyAction.BLOCK;
                }
            } else if (lowerCase.equals("mask")) {
                return PrivacyAction.MASK;
            }
        } else if (lowerCase.equals("unmask")) {
            return PrivacyAction.UNMASK;
        }
        return null;
    }
}
