package com.cccis.framework.core.common.logs;

import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: compiled from: TraceWatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0014\u0010\f\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\tR\u0014\u0010\u000e\u001a\u0004\u0018\u00010\u000fX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\tR\u0012\u0010\u0014\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\tR\u0012\u0010\u0016\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0018R\u0012\u0010\u0019\u001a\u00020\u0017X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/cccis/framework/core/common/logs/ITraceLogItem;", "", "createdDateTime", "Ljava/util/Date;", "getCreatedDateTime", "()Ljava/util/Date;", "message", "", "getMessage", "()Ljava/lang/String;", "logLevel", "getLogLevel", "category", "getCategory", "throwable", "", "getThrowable", "()Ljava/lang/Throwable;", "stackTrace", "getStackTrace", "createdDateTimeDisplay", "getCreatedDateTimeDisplay", "isExpectedError", "", "()Z", "isError", "FrameworkCore"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface ITraceLogItem {
    String getCategory();

    Date getCreatedDateTime();

    String getCreatedDateTimeDisplay();

    String getLogLevel();

    String getMessage();

    String getStackTrace();

    Throwable getThrowable();

    boolean isError();

    boolean isExpectedError();
}
