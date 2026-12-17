package com.cccis.framework.ui.views.logs;

import com.cccis.framework.core.android.tools.KeyboardManager;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.app.SharedStateManager;
import com.cccis.framework.core.common.logs.ITraceWatcher;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity_MembersInjector;
import dagger.MembersInjector;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class LogsActivity_MembersInjector implements MembersInjector<LogsActivity> {
    private final Provider<IAnalyticsService> analyticsServiceProvider;
    private final Provider<ApplicationDialog> appDialogProvider;
    private final Provider<KeyboardManager> keyboardManagerProvider;
    private final Provider<SharedStateManager> sharedStateManagerProvider;
    private final Provider<ITraceWatcher> traceWatcherProvider;

    private LogsActivity_MembersInjector(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<ITraceWatcher> provider5) {
        this.appDialogProvider = provider;
        this.keyboardManagerProvider = provider2;
        this.sharedStateManagerProvider = provider3;
        this.analyticsServiceProvider = provider4;
        this.traceWatcherProvider = provider5;
    }

    @Override // dagger.MembersInjector
    public void injectMembers(LogsActivity logsActivity) {
        BaseActivity_MembersInjector.injectAppDialog(logsActivity, this.appDialogProvider.get());
        BaseActivity_MembersInjector.injectKeyboardManager(logsActivity, this.keyboardManagerProvider.get());
        BaseActivity_MembersInjector.injectSharedStateManager(logsActivity, this.sharedStateManagerProvider.get());
        BaseActivity_MembersInjector.injectAnalyticsService(logsActivity, this.analyticsServiceProvider.get());
        injectTraceWatcher(logsActivity, this.traceWatcherProvider.get());
    }

    public static MembersInjector<LogsActivity> create(Provider<ApplicationDialog> provider, Provider<KeyboardManager> provider2, Provider<SharedStateManager> provider3, Provider<IAnalyticsService> provider4, Provider<ITraceWatcher> provider5) {
        return new LogsActivity_MembersInjector(provider, provider2, provider3, provider4, provider5);
    }

    public static void injectTraceWatcher(LogsActivity logsActivity, ITraceWatcher iTraceWatcher) {
        logsActivity.traceWatcher = iTraceWatcher;
    }
}
