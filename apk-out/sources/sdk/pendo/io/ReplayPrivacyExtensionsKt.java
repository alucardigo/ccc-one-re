package sdk.pendo.io;

import android.view.View;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"applyPendoSRPrivacy", "", "Landroid/view/View;", "action", "Lsdk/pendo/io/PrivacyAction;", "pendoIO_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ReplayPrivacyExtensionsKt {
    public static final void applyPendoSRPrivacy(View view, PrivacyAction action) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        int i = R.id.pnd_replay_privacy;
        String strName = action.name();
        Locale US = Locale.US;
        Intrinsics.checkNotNullExpressionValue(US, "US");
        String lowerCase = strName.toLowerCase(US);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        view.setTag(i, lowerCase);
    }
}
