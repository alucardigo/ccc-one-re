package com.cccis.cccone.views.workFile.areas.tasksTab.detail;

import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkfileTaskDetailViewModel_MembersInjector implements MembersInjector<WorkfileTaskDetailViewModel> {
    private final Provider<ITimeFormatProvider> timeFormatterProvider;

    private WorkfileTaskDetailViewModel_MembersInjector(Provider<ITimeFormatProvider> provider) {
        this.timeFormatterProvider = provider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkfileTaskDetailViewModel workfileTaskDetailViewModel) {
        injectTimeFormatter(workfileTaskDetailViewModel, this.timeFormatterProvider.get());
    }

    public static MembersInjector<WorkfileTaskDetailViewModel> create(Provider<ITimeFormatProvider> provider) {
        return new WorkfileTaskDetailViewModel_MembersInjector(provider);
    }

    public static void injectTimeFormatter(WorkfileTaskDetailViewModel workfileTaskDetailViewModel, ITimeFormatProvider iTimeFormatProvider) {
        workfileTaskDetailViewModel.timeFormatter = iTimeFormatProvider;
    }
}
