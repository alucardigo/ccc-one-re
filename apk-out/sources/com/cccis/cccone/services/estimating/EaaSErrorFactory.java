package com.cccis.cccone.services.estimating;

import com.cccis.cccone.p002domainobjects.LockInformation;
import com.cccis.cccone.p002domainobjects.UserLockInformation;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import com.google.firebase.messaging.Constants;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: EaaSErrorFactory.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/cccis/cccone/services/estimating/EaaSErrorFactory;", "", "<init>", "()V", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EaaSErrorFactory {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: EaaSErrorFactory.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002J0\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\n\u0010\r\u001a\u00060\u000ej\u0002`\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0011\u001a\u00020\u0005¨\u0006\u0012"}, d2 = {"Lcom/cccis/cccone/services/estimating/EaaSErrorFactory$Companion;", "", "<init>", "()V", "containsError", "", "string1", "", "string2", "errorCode", "createError", "Lcom/cccis/cccone/services/estimating/EaaSError;", "message", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorBody", "overrideAttempted", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        private final boolean containsError(String string1, String string2, String errorCode) {
            return (string1 != null && StringsKt.contains$default((CharSequence) string1, (CharSequence) errorCode, false, 2, (Object) null)) || (string2 != null && StringsKt.contains$default((CharSequence) string2, (CharSequence) errorCode, false, 2, (Object) null));
        }

        public static /* synthetic */ EaaSError createError$default(Companion companion, String str, Exception exc, String str2, boolean z, int i, Object obj) {
            if ((i & 4) != 0) {
                str2 = null;
            }
            if ((i & 8) != 0) {
                z = false;
            }
            return companion.createError(str, exc, str2, z);
        }

        public final EaaSError createError(String message, Exception error, String errorBody, boolean overrideAttempted) {
            AspDotNetErrorResponse aspDotNetErrorResponse;
            Map<String, String[]> errors;
            String[] strArr;
            String str;
            Map<String, String[]> errors2;
            String[] strArr2;
            String str2;
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(error, "error");
            Object objDeserialize = errorBody != null ? new JsonSerializer().deserialize(errorBody, AspDotNetErrorResponse.class) : null;
            if (containsError(error.getLocalizedMessage(), errorBody, "ERR-1214")) {
                return new EaaSEstimateLinesExistError(message, error);
            }
            if (containsError(error.getLocalizedMessage(), errorBody, "ERR-1227")) {
                return new BuildSheetGeneralError(message, error);
            }
            if (containsError(error.getLocalizedMessage(), errorBody, "ERR-1256")) {
                return new BuildSheetNotFoundError(message, error);
            }
            if (containsError(error.getLocalizedMessage(), errorBody, "ERR-1109")) {
                return new EaaSInvalidSessionError(message, error);
            }
            if (containsError(error.getLocalizedMessage(), errorBody, "ERR-1200")) {
                return new EaaSWorkfileAccessError(error);
            }
            if (containsError(error.getLocalizedMessage(), errorBody, "ERR-1198")) {
                UserLockInformation userLockInformation = new UserLockInformation();
                AspDotNetErrorResponse aspDotNetErrorResponse2 = (AspDotNetErrorResponse) objDeserialize;
                if (aspDotNetErrorResponse2 != null && (errors2 = aspDotNetErrorResponse2.getErrors()) != null && (strArr2 = errors2.get("ERR-1198")) != null && (str2 = (String) ArraysKt.first(strArr2)) != null) {
                    userLockInformation.setDisplayName(StringsKt.substringAfter$default(str2, "Workfile is locked by ", (String) null, 2, (Object) null));
                }
                LockInformation lockInformation = new LockInformation();
                lockInformation.setLockedByUser(userLockInformation);
                return new EaaSWorkfileLockedError(message, lockInformation, error, errorBody, overrideAttempted);
            }
            if (containsError(error.getLocalizedMessage(), errorBody, "ERR-1000") && (aspDotNetErrorResponse = (AspDotNetErrorResponse) objDeserialize) != null && (errors = aspDotNetErrorResponse.getErrors()) != null && (strArr = errors.get("ERR-1000")) != null && (str = (String) ArraysKt.first(strArr)) != null) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) "error from cloud during commitworkfiledataasync. unable to save workfile due to mandatory tasks not being completed", false, 2, (Object) null)) {
                    return new EaaSWorkfileSaveError("Unable to save workfile due to mandatory tasks not being completed", error);
                }
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "Conflict - ", 0, false, 6, (Object) null);
                if (iIndexOf$default != -1) {
                    String strSubstring = str.substring(iIndexOf$default + 11, str.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    return new EaaSSessionOpenConflictError(strSubstring, error);
                }
            }
            return new EaaSError(message, error, errorBody);
        }
    }
}
