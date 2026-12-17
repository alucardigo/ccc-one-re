package com.cccis.cccone.views.feedback;

import androidx.lifecycle.ViewModel;
import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.services.feedback.IAppReviewService;
import com.cccis.cccone.services.feedback.ISubmitFeedbackService;
import com.cccis.cccone.services.feedback.SubmitFeedbackResult;
import com.cccis.cccone.views.feedback.analytics.FeedbackPostponedEvent;
import com.cccis.cccone.views.feedback.analytics.FeedbackSatisfaction;
import com.cccis.cccone.views.feedback.analytics.FeedbackSource;
import com.cccis.cccone.views.feedback.analytics.FeedbackSubmittedEvent;
import com.cccis.cccone.views.feedback.analytics.ReviewSatisfactionResultEvent;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SubmitFeedbackViewModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\"\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001dH\u0086@¢\u0006\u0002\u0010$J\u000e\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(J\u0006\u0010)\u001a\u00020&J\u0006\u0010*\u001a\u00020&J\u0006\u0010+\u001a\u00020&J\u0006\u0010,\u001a\u00020&J\u0006\u0010-\u001a\u00020&J\u0006\u0010.\u001a\u00020&R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006/"}, d2 = {"Lcom/cccis/cccone/views/feedback/SubmitFeedbackViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "feedbackService", "Lcom/cccis/cccone/services/feedback/ISubmitFeedbackService;", "getFeedbackService", "()Lcom/cccis/cccone/services/feedback/ISubmitFeedbackService;", "setFeedbackService", "(Lcom/cccis/cccone/services/feedback/ISubmitFeedbackService;)V", "clientInfo", "Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "getClientInfo", "()Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;", "setClientInfo", "(Lcom/cccis/cccone/domainObjects/rfcloud/ClientInfo;)V", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalyticsService", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "appReviewService", "Lcom/cccis/cccone/services/feedback/IAppReviewService;", "getAppReviewService", "()Lcom/cccis/cccone/services/feedback/IAppReviewService;", "setAppReviewService", "(Lcom/cccis/cccone/services/feedback/IAppReviewService;)V", "feedback", "", "getFeedback", "()Ljava/lang/String;", "setFeedback", "(Ljava/lang/String;)V", "submitFeedbackAsync", "Lcom/cccis/cccone/services/feedback/SubmitFeedbackResult;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackSubmitFeedbackEvent", "", "source", "Lcom/cccis/cccone/views/feedback/analytics/FeedbackSource;", "trackReviewPostponedEvent", "setAskMeLaterReviewDate", "setFeedbackSuccessReviewDate", "trackDissatisfiedEvent", "trackNeutralEvent", "trackSatisfiedEvent", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SubmitFeedbackViewModel extends ViewModel {
    public static final int $stable = 8;

    @Inject
    public IAnalyticsService analyticsService;

    @Inject
    public IAppReviewService appReviewService;

    @Inject
    public ClientInfo clientInfo;
    private String feedback = "";

    @Inject
    public ISubmitFeedbackService feedbackService;

    public final ISubmitFeedbackService getFeedbackService() {
        ISubmitFeedbackService iSubmitFeedbackService = this.feedbackService;
        if (iSubmitFeedbackService != null) {
            return iSubmitFeedbackService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedbackService");
        return null;
    }

    public final void setFeedbackService(ISubmitFeedbackService iSubmitFeedbackService) {
        Intrinsics.checkNotNullParameter(iSubmitFeedbackService, "<set-?>");
        this.feedbackService = iSubmitFeedbackService;
    }

    public final ClientInfo getClientInfo() {
        ClientInfo clientInfo = this.clientInfo;
        if (clientInfo != null) {
            return clientInfo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clientInfo");
        return null;
    }

    public final void setClientInfo(ClientInfo clientInfo) {
        Intrinsics.checkNotNullParameter(clientInfo, "<set-?>");
        this.clientInfo = clientInfo;
    }

    public final IAnalyticsService getAnalyticsService() {
        IAnalyticsService iAnalyticsService = this.analyticsService;
        if (iAnalyticsService != null) {
            return iAnalyticsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsService");
        return null;
    }

    public final void setAnalyticsService(IAnalyticsService iAnalyticsService) {
        Intrinsics.checkNotNullParameter(iAnalyticsService, "<set-?>");
        this.analyticsService = iAnalyticsService;
    }

    public final IAppReviewService getAppReviewService() {
        IAppReviewService iAppReviewService = this.appReviewService;
        if (iAppReviewService != null) {
            return iAppReviewService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appReviewService");
        return null;
    }

    public final void setAppReviewService(IAppReviewService iAppReviewService) {
        Intrinsics.checkNotNullParameter(iAppReviewService, "<set-?>");
        this.appReviewService = iAppReviewService;
    }

    public final String getFeedback() {
        return this.feedback;
    }

    public final void setFeedback(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.feedback = str;
    }

    public final Object submitFeedbackAsync(String str, Continuation<? super SubmitFeedbackResult> continuation) {
        return getFeedbackService().submitFeedbackAsync(SubmitFeedbackViewModelKt.getAdditionalInfoWithSubmitFeedback(getClientInfo()) + str, continuation);
    }

    public final void trackSubmitFeedbackEvent(FeedbackSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        getAnalyticsService().mo11316track(new FeedbackSubmittedEvent(source));
    }

    public final void trackReviewPostponedEvent() {
        getAnalyticsService().mo11316track(FeedbackPostponedEvent.INSTANCE);
    }

    public final void setAskMeLaterReviewDate() {
        getAppReviewService().setNextAppReviewDate(30L);
    }

    public final void setFeedbackSuccessReviewDate() {
        getAppReviewService().setNextAppReviewDate(365L);
    }

    public final void trackDissatisfiedEvent() {
        getAnalyticsService().mo11316track(new ReviewSatisfactionResultEvent(FeedbackSatisfaction.Dissatisfied));
    }

    public final void trackNeutralEvent() {
        getAnalyticsService().mo11316track(new ReviewSatisfactionResultEvent(FeedbackSatisfaction.Neutral));
    }

    public final void trackSatisfiedEvent() {
        getAnalyticsService().mo11316track(new ReviewSatisfactionResultEvent(FeedbackSatisfaction.Satisfied));
    }
}
