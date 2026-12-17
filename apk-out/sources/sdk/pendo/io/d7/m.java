package sdk.pendo.io.d7;

import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u001aV\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002!\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00022!\u0010\t\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002H\u0000¨\u0006\f"}, d2 = {"", "text", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", FirebaseAnalytics.Param.INDEX, "", "isUnderlined", "isStruck", "", "a", "pendoIO_release"}, k = 2, mv = {1, 9, 0})
public final class m {
    public static final CharSequence a(String text, Function1<? super Integer, Boolean> isUnderlined, Function1<? super Integer, Boolean> isStruck) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(isUnderlined, "isUnderlined");
        Intrinsics.checkNotNullParameter(isStruck, "isStruck");
        StringBuilder sb = new StringBuilder();
        int length = text.length();
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (i < length) {
            boolean zBooleanValue = isUnderlined.invoke(Integer.valueOf(i)).booleanValue();
            boolean zBooleanValue2 = isStruck.invoke(Integer.valueOf(i)).booleanValue();
            if (z && !zBooleanValue2) {
                sb.append("</pendo_s>");
            }
            if (z2 && !zBooleanValue) {
                sb.append("</pendo_u>");
            }
            if (!z2 && zBooleanValue) {
                sb.append("<pendo_u>");
            }
            if (!z && zBooleanValue2) {
                sb.append("<pendo_s>");
            }
            sb.append(text.charAt(i));
            i++;
            z2 = zBooleanValue;
            z = zBooleanValue2;
        }
        if (z) {
            sb.append("</pendo_s>");
        }
        if (z2) {
            sb.append("</pendo_u>");
        }
        return sb;
    }
}
