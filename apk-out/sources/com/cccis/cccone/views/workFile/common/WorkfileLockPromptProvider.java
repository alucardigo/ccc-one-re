package com.cccis.cccone.views.workFile.common;

import android.content.Context;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.app.ui.compose.Context_ExtKt;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.ApplicationDialog;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileLockPrompt.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "Lcom/cccis/cccone/views/workFile/common/IWorkfileLockPromptProvider;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "<init>", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/app/AppViewModel;)V", "get", "Lcom/cccis/cccone/views/workFile/common/IWorkfileLockPrompt;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileLockPromptProvider implements IWorkfileLockPromptProvider {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final AppViewModel appViewModel;

    @Inject
    public WorkfileLockPromptProvider(IAnalyticsService analyticsService, AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
        this.analyticsService = analyticsService;
        this.appViewModel = appViewModel;
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileLockPromptProvider
    public IWorkfileLockPrompt get() throws CCCException {
        Context foregroundActivity = CCCOneApplication.INSTANCE.getInstance().getForegroundActivity();
        if (foregroundActivity == null) {
            throw new CCCException("Unable to get current Activity", null, 2, null);
        }
        ApplicationDialog applicationDialogAppDialog = Context_ExtKt.appDialog(foregroundActivity);
        if (applicationDialogAppDialog == null) {
            throw new CCCException("Unable to get current appDialog", null, 2, null);
        }
        return new WorkfileLockPrompt(foregroundActivity, applicationDialogAppDialog, this.analyticsService, this.appViewModel);
    }
}
