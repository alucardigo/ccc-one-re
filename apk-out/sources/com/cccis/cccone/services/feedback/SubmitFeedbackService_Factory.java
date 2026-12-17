package com.cccis.cccone.services.feedback;

import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SubmitFeedbackService_Factory implements Factory<SubmitFeedbackService> {
    private final Provider<SubmitFeedbackApi> submitFeedbackApiProvider;
    private final Provider<Long> userIDProvider;

    private SubmitFeedbackService_Factory(Provider<SubmitFeedbackApi> provider, Provider<Long> provider2) {
        this.submitFeedbackApiProvider = provider;
        this.userIDProvider = provider2;
    }

    @Override // javax.inject.Provider, jakarta.inject.Provider
    public SubmitFeedbackService get() {
        return newInstance(this.submitFeedbackApiProvider.get(), this.userIDProvider.get().longValue());
    }

    public static SubmitFeedbackService_Factory create(Provider<SubmitFeedbackApi> provider, Provider<Long> provider2) {
        return new SubmitFeedbackService_Factory(provider, provider2);
    }

    public static SubmitFeedbackService newInstance(SubmitFeedbackApi submitFeedbackApi, long j) {
        return new SubmitFeedbackService(submitFeedbackApi, j);
    }
}
