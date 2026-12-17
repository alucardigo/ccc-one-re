package com.cccis.cccone.views.logs;

import com.cccis.cccone.app.error.FirebaseErrorReportingTree;
import com.cccis.framework.core.common.logs.TraceLogItem;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RFLogs.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/views/logs/RFTraceLogItem;", "Lcom/cccis/framework/core/common/logs/TraceLogItem;", "createdDateTime", "Ljava/util/Date;", "message", "", "category", "logLevel", "throwable", "", "<init>", "(Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "isExpectedError", "", "()Z", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RFTraceLogItem extends TraceLogItem {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFTraceLogItem(Date createdDateTime, String message, String str, String logLevel, Throwable th) {
        super(createdDateTime, message, str, logLevel, th);
        Intrinsics.checkNotNullParameter(createdDateTime, "createdDateTime");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
    }

    public /* synthetic */ RFTraceLogItem(Date date, String str, String str2, String str3, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(date, str, str2, str3, (i & 16) != 0 ? null : th);
    }

    @Override // com.cccis.framework.core.common.logs.ITraceLogItem
    public boolean isExpectedError() {
        if (!isError() || getThrowable() == null) {
            return false;
        }
        FirebaseErrorReportingTree.Companion companion = FirebaseErrorReportingTree.INSTANCE;
        Throwable throwable = getThrowable();
        Intrinsics.checkNotNull(throwable);
        return companion.shouldSendErrorAsEvent(throwable);
    }
}
