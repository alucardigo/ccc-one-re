package com.cccis.cccone.services.applicationMigration.steps;

import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MigrateBackgroundTaskStepController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\n\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016R\u0014\u0010\u0005\u001a\u00020\u0006X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\u0012X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/cccis/cccone/services/applicationMigration/steps/AttachmentUploadBackgroundTask;", "Lcom/cccis/cccone/services/applicationMigration/steps/BackgroundTask;", "Lcom/cccis/cccone/services/applicationMigration/steps/IAttachmentUploadBackgroundTaskConvertible;", "<init>", "()V", "attachmentId", "", "getAttachmentId", "()Ljava/lang/String;", "workFileID", "", "getWorkFileID", "()J", "workFileAttachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "getWorkFileAttachment", "()Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "isImageBufferDirty", "", "()Z", "toRealAttachmentUploadBackgroundTask", "Lcom/cccis/cccone/services/attachment/tasks/AttachmentUploadBackgroundTask;", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AttachmentUploadBackgroundTask extends BackgroundTask implements IAttachmentUploadBackgroundTaskConvertible {
    private static final long serialVersionUID = 6194361819138204669L;
    private final String attachmentId = "";
    private final boolean isImageBufferDirty;
    private final WorkFileAttachment workFileAttachment;
    private final long workFileID;
    public static final int $stable = 8;

    public final String getAttachmentId() {
        return this.attachmentId;
    }

    public final long getWorkFileID() {
        return this.workFileID;
    }

    public final WorkFileAttachment getWorkFileAttachment() {
        return this.workFileAttachment;
    }

    /* JADX INFO: renamed from: isImageBufferDirty, reason: from getter */
    public final boolean getIsImageBufferDirty() {
        return this.isImageBufferDirty;
    }

    @Override // com.cccis.cccone.services.applicationMigration.steps.IAttachmentUploadBackgroundTaskConvertible
    public com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTask toRealAttachmentUploadBackgroundTask() {
        Object obj = this.workFileAttachment;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.cccis.cccone.services.applicationMigration.steps.IWorkfileAttachmentConvertible");
        WorkFileAttachment realWorkfileAttachment = ((IWorkfileAttachmentConvertible) obj).toRealWorkfileAttachment();
        if (realWorkfileAttachment == null) {
            return null;
        }
        realWorkfileAttachment.isImageBufferDirty = true;
        return new com.cccis.cccone.services.attachment.tasks.AttachmentUploadBackgroundTask(realWorkfileAttachment);
    }
}
