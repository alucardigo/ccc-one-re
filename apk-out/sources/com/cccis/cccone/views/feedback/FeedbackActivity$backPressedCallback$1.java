package com.cccis.cccone.views.feedback;

import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.Fragment;
import kotlin.Metadata;

/* JADX INFO: compiled from: FeedbackActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/cccis/cccone/views/feedback/FeedbackActivity$backPressedCallback$1", "Landroidx/activity/OnBackPressedCallback;", "handleOnBackPressed", "", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FeedbackActivity$backPressedCallback$1 extends OnBackPressedCallback {
    final /* synthetic */ FeedbackActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FeedbackActivity$backPressedCallback$1(FeedbackActivity feedbackActivity) {
        super(true);
        this.this$0 = feedbackActivity;
    }

    @Override // androidx.activity.OnBackPressedCallback
    public void handleOnBackPressed() {
        Fragment fragmentFindFragmentByTag = this.this$0.getSupportFragmentManager().findFragmentByTag(FeedbackSubmitFragment.TAG);
        FeedbackSubmitFragment feedbackSubmitFragment = fragmentFindFragmentByTag instanceof FeedbackSubmitFragment ? (FeedbackSubmitFragment) fragmentFindFragmentByTag : null;
        if (feedbackSubmitFragment == null || !feedbackSubmitFragment.hasComments()) {
            this.this$0.proceedWithDefaultBack();
        } else {
            this.this$0.showDiscardCommentDialog();
        }
    }
}
