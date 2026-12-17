package com.cccis.framework.core.common.exceptions;

import com.cccis.cccone.services.workfile.WorkfileErrorKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppExceptions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\u0011B'\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/cccis/framework/core/common/exceptions/WorkfileLoadException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "type", "Lcom/cccis/framework/core/common/exceptions/WorkfileLoadException$Type;", "throwable", "", "info", "", "<init>", "(Lcom/cccis/framework/core/common/exceptions/WorkfileLoadException$Type;Ljava/lang/Throwable;Ljava/lang/String;)V", "getType", "()Lcom/cccis/framework/core/common/exceptions/WorkfileLoadException$Type;", "getThrowable", "()Ljava/lang/Throwable;", "getInfo", "()Ljava/lang/String;", "Type", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileLoadException extends Exception {
    private final String info;
    private final Throwable throwable;
    private final Type type;

    public WorkfileLoadException(Type type, Throwable th, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.throwable = th;
        this.info = str;
    }

    public /* synthetic */ WorkfileLoadException(Type type, Throwable th, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(type, (i & 2) != 0 ? null : th, (i & 4) != 0 ? "" : str);
    }

    public final String getInfo() {
        return this.info;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final Type getType() {
        return this.type;
    }

    /* JADX INFO: compiled from: AppExceptions.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\t\u001a\u00020\nj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\u000b"}, d2 = {"Lcom/cccis/framework/core/common/exceptions/WorkfileLoadException$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Generic", "Exception", "Closed", "IncorrectLocation", "CentralReviewActionRequired", "message", "", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public enum Type {
        Generic,
        Exception,
        Closed,
        IncorrectLocation,
        CentralReviewActionRequired;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        /* JADX INFO: compiled from: AppExceptions.kt */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Type.values().length];
                try {
                    iArr[Type.Closed.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Type.IncorrectLocation.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Type.CentralReviewActionRequired.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public final String message() {
            int i = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return WorkfileErrorKt.WORKFILE_CLOSED_ERROR_MESSAGE;
            }
            if (i == 2) {
                return WorkfileErrorKt.WORKFILE_LOCATION_ERROR_MESSAGE;
            }
            if (i == 3) {
                return WorkfileErrorKt.WORKFILE_CENTRAL_REVIEW_ACTION_REQUIRED_MESSAGE;
            }
            return WorkfileErrorKt.FAST_ID_WORKFILE_GENERAL_ERROR_MESSAGE;
        }
    }
}
