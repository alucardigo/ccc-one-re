package com.cccis.cccone.services.feedback;

import com.cccis.cccone.app.async.ResultXor;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubmitFeedbackService.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0014\u0010\u0011\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0083\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u0002X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/cccis/cccone/services/feedback/SubmitFeedbackResult;", "Lcom/cccis/cccone/app/async/ResultXor;", "", "result", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "Lcom/cccis/cccone/services/feedback/FeedbackError;", "<init>", "(Ljava/lang/Boolean;Lcom/cccis/cccone/services/feedback/FeedbackError;)V", "getResult", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getError", "()Lcom/cccis/cccone/services/feedback/FeedbackError;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Lcom/cccis/cccone/services/feedback/FeedbackError;)Lcom/cccis/cccone/services/feedback/SubmitFeedbackResult;", "equals", "other", "", "hashCode", "", "toString", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubmitFeedbackResult extends ResultXor<Boolean> {
    public static final int $stable = 8;
    private final FeedbackError error;
    private final Boolean result;

    /* JADX WARN: Multi-variable type inference failed */
    public SubmitFeedbackResult() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ SubmitFeedbackResult copy$default(SubmitFeedbackResult submitFeedbackResult, Boolean bool, FeedbackError feedbackError, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = submitFeedbackResult.result;
        }
        if ((i & 2) != 0) {
            feedbackError = submitFeedbackResult.error;
        }
        return submitFeedbackResult.copy(bool, feedbackError);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getResult() {
        return this.result;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final FeedbackError getError() {
        return this.error;
    }

    public final SubmitFeedbackResult copy(Boolean result, FeedbackError error) {
        return new SubmitFeedbackResult(result, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubmitFeedbackResult)) {
            return false;
        }
        SubmitFeedbackResult submitFeedbackResult = (SubmitFeedbackResult) other;
        return Intrinsics.areEqual(this.result, submitFeedbackResult.result) && Intrinsics.areEqual(this.error, submitFeedbackResult.error);
    }

    public int hashCode() {
        Boolean bool = this.result;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        FeedbackError feedbackError = this.error;
        return iHashCode + (feedbackError != null ? feedbackError.hashCode() : 0);
    }

    public String toString() {
        return "SubmitFeedbackResult(result=" + this.result + ", error=" + this.error + ")";
    }

    public /* synthetic */ SubmitFeedbackResult(Boolean bool, FeedbackError feedbackError, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : bool, (i & 2) != 0 ? null : feedbackError);
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public Boolean getResult() {
        return this.result;
    }

    @Override // com.cccis.cccone.app.async.ResultXor, com.cccis.cccone.app.async.IResult
    public FeedbackError getError() {
        return this.error;
    }

    public SubmitFeedbackResult(Boolean bool, FeedbackError feedbackError) {
        super(bool, feedbackError);
        this.result = bool;
        this.error = feedbackError;
    }
}
