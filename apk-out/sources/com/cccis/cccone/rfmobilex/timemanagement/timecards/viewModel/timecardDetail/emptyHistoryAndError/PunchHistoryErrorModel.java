package com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.emptyHistoryAndError;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PunchHistoryErrorModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u000f"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/emptyHistoryAndError/PunchHistoryErrorModel;", "", LinkHeader.Parameters.Title, "", "message", "retryPrompt", "refreshButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getMessage", "getRetryPrompt", "getRefreshButtonText", "Companion", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PunchHistoryErrorModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String message;
    private final String refreshButtonText;
    private final String retryPrompt;
    private final String title;

    public PunchHistoryErrorModel() {
        this(null, null, null, null, 15, null);
    }

    public PunchHistoryErrorModel(String title, String message, String retryPrompt, String refreshButtonText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(retryPrompt, "retryPrompt");
        Intrinsics.checkNotNullParameter(refreshButtonText, "refreshButtonText");
        this.title = title;
        this.message = message;
        this.retryPrompt = retryPrompt;
        this.refreshButtonText = refreshButtonText;
    }

    public /* synthetic */ PunchHistoryErrorModel(String str, String str2, String str3, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "Failed to get time card details" : str, (i & 2) != 0 ? "Something went wrong" : str2, (i & 4) != 0 ? "Please try again." : str3, (i & 8) != 0 ? "REFRESH" : str4);
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getRetryPrompt() {
        return this.retryPrompt;
    }

    public final String getRefreshButtonText() {
        return this.refreshButtonText;
    }

    /* JADX INFO: compiled from: PunchHistoryErrorModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/emptyHistoryAndError/PunchHistoryErrorModel$Companion;", "", "<init>", "()V", "createDefault", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/emptyHistoryAndError/PunchHistoryErrorModel;", "timemanagement"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PunchHistoryErrorModel createDefault() {
            return new PunchHistoryErrorModel(null, null, null, null, 15, null);
        }
    }
}
