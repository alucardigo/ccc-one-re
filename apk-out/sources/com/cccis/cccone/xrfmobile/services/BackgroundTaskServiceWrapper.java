package com.cccis.cccone.xrfmobile.services;

import android.content.Context;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.xrfmobile.core.exceptions.CCCException;
import com.cccis.cccone.xrfmobile.services.backgroundTask.IBackgroundTask;
import com.cccis.cccone.xrfmobile.services.backgroundTask.IBackgroundTaskService;
import com.cccis.core.android.tasks.BackgroundTask;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BackgroundTaskServiceWrapper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/cccis/cccone/xrfmobile/services/BackgroundTaskServiceWrapper;", "Lcom/cccis/cccone/xrfmobile/services/backgroundTask/IBackgroundTaskService;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "submitTask", "", "task", "Lcom/cccis/cccone/xrfmobile/services/backgroundTask/IBackgroundTask;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BackgroundTaskServiceWrapper implements IBackgroundTaskService {
    public static final int $stable = 8;
    private final Context context;

    public BackgroundTaskServiceWrapper(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.cccone.xrfmobile.services.backgroundTask.IBackgroundTaskService
    public void submitTask(IBackgroundTask task) throws CCCException {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!(task instanceof BackgroundTask)) {
            throw new CCCException("Unable to submit task as it is not a supported BackgroundTask Type", null, 2, null);
        }
        Context context = this.context;
        if (!(context instanceof CCCOneApplication)) {
            throw new CCCException("Unable to submit task as context must be the App Context", null, 2, null);
        }
        com.cccis.core.android.tasks.IBackgroundTaskService service = ((CCCOneApplication) context).getBackgroundTaskServiceConnection().getService();
        Context context2 = this.context;
        if (service == null) {
            ((CCCOneApplication) context2).getBackgroundTaskServiceConnection().getDisconnectedService().submitTask((BackgroundTask) task);
            return;
        }
        com.cccis.core.android.tasks.IBackgroundTaskService service2 = ((CCCOneApplication) context2).getBackgroundTaskServiceConnection().getService();
        Intrinsics.checkNotNull(service2);
        service2.submitTask((BackgroundTask) task);
    }
}
