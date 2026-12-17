package com.cccis.cccone.services.applicationMigration.steps;

import android.content.Context;
import com.cccis.cccone.app.tasks.BackgroundTaskServiceConnection;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.services.applicationMigration.ApplicationMigrationStep;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.core.android.tasks.IBackgroundTaskService;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.base.ForApplication;
import com.cccis.framework.core.android.configuration.ApplicationSettingsService;
import com.cccis.framework.core.common.api.Tracer;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: compiled from: MigrateBackgroundTaskStepController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B+\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0010J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/services/applicationMigration/steps/MigrateBackgroundTaskStepController;", "Lcom/cccis/cccone/services/applicationMigration/ApplicationMigrationStep;", "context", "Landroid/content/Context;", "backgroundTaskServiceConnection", "Lcom/cccis/cccone/app/tasks/BackgroundTaskServiceConnection;", "appSettingsService", "Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "<init>", "(Landroid/content/Context;Lcom/cccis/cccone/app/tasks/BackgroundTaskServiceConnection;Lcom/cccis/framework/core/android/configuration/ApplicationSettingsService;Lcom/cccis/cccone/services/attachment/AttachmentService;)V", "getBackgroundTaskServiceConnection", "()Lcom/cccis/cccone/app/tasks/BackgroundTaskServiceConnection;", "getTargetVersionCode", "", "()Ljava/lang/Integer;", "shouldExecute", "", "execute", "", "getBackgroundTaskService", "Lcom/cccis/core/android/tasks/IBackgroundTaskService;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class MigrateBackgroundTaskStepController implements ApplicationMigrationStep {
    public static final int $stable = 8;
    private final ApplicationSettingsService appSettingsService;
    private final AttachmentService attachmentService;
    private final BackgroundTaskServiceConnection backgroundTaskServiceConnection;
    private final Context context;

    @Override // com.cccis.cccone.services.applicationMigration.ApplicationMigrationStep
    public Integer getTargetVersionCode() {
        return null;
    }

    @Inject
    public MigrateBackgroundTaskStepController(@ForApplication Context context, BackgroundTaskServiceConnection backgroundTaskServiceConnection, ApplicationSettingsService appSettingsService, AttachmentService attachmentService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(backgroundTaskServiceConnection, "backgroundTaskServiceConnection");
        Intrinsics.checkNotNullParameter(appSettingsService, "appSettingsService");
        Intrinsics.checkNotNullParameter(attachmentService, "attachmentService");
        this.context = context;
        this.backgroundTaskServiceConnection = backgroundTaskServiceConnection;
        this.appSettingsService = appSettingsService;
        this.attachmentService = attachmentService;
    }

    public final BackgroundTaskServiceConnection getBackgroundTaskServiceConnection() {
        return this.backgroundTaskServiceConnection;
    }

    @Override // com.cccis.cccone.services.applicationMigration.ApplicationMigrationStep
    public boolean shouldExecute() {
        return !((Boolean) this.appSettingsService.getSetting(SettingKeys.Application.DidMigrate_BackgroundTaskToService, false)).booleanValue();
    }

    @Override // com.cccis.framework.ui.android.Controller
    public void execute() throws Exception {
        com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTask realAttachmentUploadBackgroundTask;
        CustomSecureFileSystemCache customSecureFileSystemCache = new CustomSecureFileSystemCache(this.context);
        ArrayList arrayList = new ArrayList();
        Object obj = customSecureFileSystemCache.get2(List.class, "backgroundTask.taskList");
        List<Serializable> list = obj instanceof List ? (List) obj : null;
        if (list != null) {
            for (Serializable serializable : list) {
                if ((serializable instanceof IAttachmentUploadBackgroundTaskConvertible) && (realAttachmentUploadBackgroundTask = ((IAttachmentUploadBackgroundTaskConvertible) serializable).toRealAttachmentUploadBackgroundTask()) != null) {
                    arrayList.add(realAttachmentUploadBackgroundTask);
                    String attachmentId = realAttachmentUploadBackgroundTask.attachmentId;
                    Intrinsics.checkNotNullExpressionValue(attachmentId, "attachmentId");
                    BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getIoThreadScope(), null, null, new MigrateBackgroundTaskStepController$execute$1$1$1(this, attachmentId, realAttachmentUploadBackgroundTask, null), 3, null);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            if (customSecureFileSystemCache.put("backgroundTask.taskList", arrayList)) {
                Tracer.traceInfo("successfully serialized taskList (with %d items).", Integer.valueOf(arrayList.size()));
            } else {
                throw new Exception("failed to serialize taskList.");
            }
        }
        this.appSettingsService.setSetting(SettingKeys.Application.DidMigrate_BackgroundTaskToService, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final IBackgroundTaskService getBackgroundTaskService() {
        IBackgroundTaskService service = this.backgroundTaskServiceConnection.getService();
        if (service != null) {
            return service;
        }
        IBackgroundTaskService disconnectedService = this.backgroundTaskServiceConnection.getDisconnectedService();
        Intrinsics.checkNotNullExpressionValue(disconnectedService, "getDisconnectedService(...)");
        return disconnectedService;
    }
}
