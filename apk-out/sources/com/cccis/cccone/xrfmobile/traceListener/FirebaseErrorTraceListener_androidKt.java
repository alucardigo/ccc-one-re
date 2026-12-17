package com.cccis.cccone.xrfmobile.traceListener;

import androidx.core.os.EnvironmentCompat;
import com.cccis.cccone.constants.EventNames;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: FirebaseErrorTraceListener.android.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0016\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\u0005"}, d2 = {"toEventData", "Lcom/cccis/cccone/xrfmobile/traceListener/EventData;", "", "label", "", "shared"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FirebaseErrorTraceListener_androidKt {
    public static final EventData toEventData(Object obj, String str) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (!(obj instanceof Throwable)) {
            return null;
        }
        String simpleName = Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName();
        if (simpleName == null) {
            simpleName = obj.toString();
        }
        if (str == null && (str = ((Throwable) obj).getMessage()) == null) {
            str = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        return new EventData(EventNames.Categories.EVENT_CATEGORY_NAME_ERROR, simpleName, str);
    }
}
