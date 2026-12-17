package com.cccis.framework.core.common.logs;

import android.util.Log;
import com.cccis.cccone.constants.EventNames;
import com.cccis.framework.core.common.tools.DateTimeUtil;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TraceWatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\n\u0010\u001b\u001a\u00020\u0005H\u0096\u0080\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u0016\u0010\u0019\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/cccis/framework/core/common/logs/TraceLogItem;", "Lcom/cccis/framework/core/common/logs/ITraceLogItem;", "createdDateTime", "Ljava/util/Date;", "message", "", "category", "logLevel", "throwable", "", "<init>", "(Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "getCreatedDateTime", "()Ljava/util/Date;", "getMessage", "()Ljava/lang/String;", "getCategory", "getLogLevel", "getThrowable", "()Ljava/lang/Throwable;", "createdDateTimeDisplay", "getCreatedDateTimeDisplay", "isError", "", "()Z", "stackTrace", "getStackTrace", "toString", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class TraceLogItem implements ITraceLogItem {
    private final String category;
    private final Date createdDateTime;
    private final String logLevel;
    private final String message;
    private final Throwable throwable;

    public TraceLogItem(Date createdDateTime, String message, String str, String logLevel, Throwable th) {
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        this.createdDateTime = createdDateTime;
        this.message = message;
        this.category = str;
        this.logLevel = logLevel;
        this.throwable = th;
    }

    public /* synthetic */ TraceLogItem(Date date, String str, String str2, String str3, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(date, str, str2, str3, (i & 16) != 0 ? null : th);
    }

    @Override // com.cccis.framework.core.common.logs.ITraceLogItem
    public Date getCreatedDateTime() {
        return this.createdDateTime;
    }

    @Override // com.cccis.framework.core.common.logs.ITraceLogItem
    public String getMessage() {
        return this.message;
    }

    @Override // com.cccis.framework.core.common.logs.ITraceLogItem
    public String getCategory() {
        return this.category;
    }

    @Override // com.cccis.framework.core.common.logs.ITraceLogItem
    public String getLogLevel() {
        return this.logLevel;
    }

    @Override // com.cccis.framework.core.common.logs.ITraceLogItem
    public Throwable getThrowable() {
        return this.throwable;
    }

    @Override // com.cccis.framework.core.common.logs.ITraceLogItem
    public String getCreatedDateTimeDisplay() {
        String strConvertToString = DateTimeUtil.convertToString(getCreatedDateTime(), "MM/dd/yy HH:mm:ss");
        return strConvertToString == null ? "" : strConvertToString;
    }

    @Override // com.cccis.framework.core.common.logs.ITraceLogItem
    public boolean isError() {
        return Intrinsics.areEqual(getLogLevel(), EventNames.Categories.EVENT_CATEGORY_NAME_ERROR);
    }

    @Override // com.cccis.framework.core.common.logs.ITraceLogItem
    public String getStackTrace() {
        if (getThrowable() != null) {
            return Log.getStackTraceString(getThrowable());
        }
        return null;
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        String createdDateTimeDisplay = getCreatedDateTimeDisplay();
        String category = getCategory();
        String message = getMessage();
        String logLevel = getLogLevel();
        String str = "}";
        if (isError()) {
            str = ", throwable=" + getThrowable() + ", isError=" + isError() + ", stackTrace=" + getStackTrace() + "}";
        }
        return simpleName + "{created=" + createdDateTimeDisplay + ", category=" + category + ", message=" + message + ", logLevel=" + logLevel + str;
    }
}
