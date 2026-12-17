package com.cccis.cccone.views.feedback;

import kotlin.Metadata;

/* JADX INFO: compiled from: FeedbackActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&R\u0018\u0010\r\u001a\u00020\u000eX¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0012\u001a\u00020\u000eX¦\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006\u0014À\u0006\u0003"}, d2 = {"Lcom/cccis/cccone/views/feedback/FeedbackListener;", "", "onCancel", "", "onSubmit", "feedback", "", "onLeaveFeedback", "onSatisfied", "onDissatisfied", "onNeutral", "onAskMeLater", "launchGooglePlayReview", "isThankYouFinishing", "", "()Z", "setThankYouFinishing", "(Z)V", FeedbackActivityKt.IS_APP_REVIEW_UI_DISPLAYING, "setAppReviewUIShowing", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public interface FeedbackListener {
    boolean isAppReviewUIShowing();

    boolean isThankYouFinishing();

    void launchGooglePlayReview();

    void onAskMeLater();

    void onCancel();

    void onDissatisfied();

    void onLeaveFeedback();

    void onNeutral();

    void onSatisfied();

    void onSubmit(String feedback);

    void setAppReviewUIShowing(boolean z);

    void setThankYouFinishing(boolean z);
}
