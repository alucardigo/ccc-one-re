package com.cccis.cccone.views.feedback;

import com.cccis.cccone.domainObjects.rfcloud.ClientInfo;
import com.cccis.cccone.services.feedback.IAppReviewService;
import com.cccis.cccone.services.feedback.ISubmitFeedbackService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SubmitFeedbackViewModel_MembersInjector implements MembersInjector<SubmitFeedbackViewModel> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<IAppReviewService> appReviewServiceProvider;
    private final Provider<ClientInfo> clientInfoProvider;
    private final Provider<ISubmitFeedbackService> feedbackServiceProvider;

    private SubmitFeedbackViewModel_MembersInjector(Provider<ISubmitFeedbackService> provider, Provider<ClientInfo> provider2, Provider<IAnalyticsService> provider3, Provider<IAppReviewService> provider4) {
        this.feedbackServiceProvider = provider;
        this.clientInfoProvider = provider2;
        this.analyticsServiceProvider = provider3;
        this.appReviewServiceProvider = provider4;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SubmitFeedbackViewModel submitFeedbackViewModel) {
        injectFeedbackService(submitFeedbackViewModel, this.feedbackServiceProvider.get());
        injectClientInfo(submitFeedbackViewModel, this.clientInfoProvider.get());
        injectAnalyticsService(submitFeedbackViewModel, this.analyticsServiceProvider.get());
        injectAppReviewService(submitFeedbackViewModel, this.appReviewServiceProvider.get());
    }

    public static MembersInjector<SubmitFeedbackViewModel> create(Provider<ISubmitFeedbackService> provider, Provider<ClientInfo> provider2, Provider<IAnalyticsService> provider3, Provider<IAppReviewService> provider4) {
        return new SubmitFeedbackViewModel_MembersInjector(provider, provider2, provider3, provider4);
    }

    public static void injectFeedbackService(SubmitFeedbackViewModel submitFeedbackViewModel, ISubmitFeedbackService iSubmitFeedbackService) {
        submitFeedbackViewModel.feedbackService = iSubmitFeedbackService;
    }

    public static void injectClientInfo(SubmitFeedbackViewModel submitFeedbackViewModel, ClientInfo clientInfo) {
        submitFeedbackViewModel.clientInfo = clientInfo;
    }

    public static void injectAnalyticsService(SubmitFeedbackViewModel submitFeedbackViewModel, IAnalyticsService iAnalyticsService) {
        submitFeedbackViewModel.analyticsService = iAnalyticsService;
    }

    public static void injectAppReviewService(SubmitFeedbackViewModel submitFeedbackViewModel, IAppReviewService iAppReviewService) {
        submitFeedbackViewModel.appReviewService = iAppReviewService;
    }
}
