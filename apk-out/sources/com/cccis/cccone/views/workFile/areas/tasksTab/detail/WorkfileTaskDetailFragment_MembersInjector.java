package com.cccis.cccone.views.workFile.areas.tasksTab.detail;

import com.cccis.framework.core.common.analytics.IAnalyticsService;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileTaskDetailFragment_MembersInjector implements MembersInjector<WorkfileTaskDetailFragment> {
    private final Provider<IAnalyticsService> analyticsProvider;

    private WorkfileTaskDetailFragment_MembersInjector(Provider<IAnalyticsService> provider) {
        this.analyticsProvider = provider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkfileTaskDetailFragment workfileTaskDetailFragment) {
        injectAnalytics(workfileTaskDetailFragment, this.analyticsProvider.get());
    }

    public static MembersInjector<WorkfileTaskDetailFragment> create(Provider<IAnalyticsService> provider) {
        return new WorkfileTaskDetailFragment_MembersInjector(provider);
    }

    public static void injectAnalytics(WorkfileTaskDetailFragment workfileTaskDetailFragment, IAnalyticsService iAnalyticsService) {
        workfileTaskDetailFragment.analytics = iAnalyticsService;
    }
}
