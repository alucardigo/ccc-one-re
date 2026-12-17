package com.cccis.cccone.views.home.workerTasks.item;

import com.cccis.framework.core.android.tools.ITimeFormatProvider;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class WorkerTaskItemViewModel_MembersInjector implements MembersInjector<WorkerTaskItemViewModel> {
    private final Provider<ITimeFormatProvider> timeFormatterProvider;

    private WorkerTaskItemViewModel_MembersInjector(Provider<ITimeFormatProvider> provider) {
        this.timeFormatterProvider = provider;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(WorkerTaskItemViewModel workerTaskItemViewModel) {
        injectTimeFormatter(workerTaskItemViewModel, this.timeFormatterProvider.get());
    }

    public static MembersInjector<WorkerTaskItemViewModel> create(Provider<ITimeFormatProvider> provider) {
        return new WorkerTaskItemViewModel_MembersInjector(provider);
    }

    public static void injectTimeFormatter(WorkerTaskItemViewModel workerTaskItemViewModel, ITimeFormatProvider iTimeFormatProvider) {
        workerTaskItemViewModel.timeFormatter = iTimeFormatProvider;
    }
}
