package com.cccis.cccone.app.error;

import androidx.core.os.EnvironmentCompat;
import com.cccis.cccone.constants.EventNames;
import io.ktor.sse.ServerSentEventKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FirebaseErrorReportingTree.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a-\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0004\"\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0002\u0010\u0006\u001a/\u0010\u0007\u001a\u00020\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\u00012\u0016\u0010\u0003\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00050\u0004\"\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\n\u001a\u0016\u0010\u000b\u001a\u00020\f*\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0002¨\u0006\u000e"}, d2 = {"getFormattedMessage", "", "message", "args", "", "", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "formattedMessage", "", "formatString", "(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", "toEventData", "Lcom/cccis/cccone/app/error/EventData;", "label", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FirebaseErrorReportingTreeKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String getFormattedMessage(String str, Object... objArr) {
        if (objArr.length == 0) {
            return str;
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        String str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        return str2;
    }

    public static final String formattedMessage(Throwable th, String formatString, Object... args) {
        String str;
        Intrinsics.checkNotNullParameter(th, "<this>");
        Intrinsics.checkNotNullParameter(formatString, "formatString");
        Intrinsics.checkNotNullParameter(args, "args");
        String formattedMessage = getFormattedMessage(formatString, Arrays.copyOf(args, args.length));
        String message = th.getMessage();
        if (message == null || StringsKt.isBlank(message)) {
            str = ServerSentEventKt.COLON;
        } else {
            str = ": " + th.getMessage();
        }
        String strRemoveSuffix = StringsKt.removeSuffix(formattedMessage, (CharSequence) str);
        String str2 = strRemoveSuffix;
        if (StringsKt.lastIndexOf$default((CharSequence) str2, '.', 0, false, 6, (Object) null) == StringsKt.getLastIndex(str2)) {
            return StringsKt.substringBeforeLast$default(strRemoveSuffix, '.', (String) null, 2, (Object) null);
        }
        return StringsKt.substringAfterLast$default(strRemoveSuffix, '.', (String) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EventData toEventData(Throwable th, String str) {
        String simpleName = th.getClass().getSimpleName();
        if (str == null && (str = th.getMessage()) == null) {
            str = EnvironmentCompat.MEDIA_UNKNOWN;
        }
        Intrinsics.checkNotNull(simpleName);
        return new EventData(EventNames.Categories.EVENT_CATEGORY_NAME_ERROR, simpleName, str);
    }
}
