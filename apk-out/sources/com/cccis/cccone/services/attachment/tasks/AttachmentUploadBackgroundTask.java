package com.cccis.cccone.services.attachment.tasks;

import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.xrfmobile.services.backgroundTask.IBackgroundTask;
import com.cccis.core.android.tasks.BackgroundTask;
import com.cccis.core.android.tasks.BackgroundTaskPriority;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public final class AttachmentUploadBackgroundTask extends BackgroundTask implements IBackgroundTask {
    private static final long serialVersionUID = -7200548446516979913L;
    public final String attachmentId;
    public final boolean isImageBufferDirty;
    public final List<String> parts;
    public final WorkFileAttachment workFileAttachment;
    public final long workFileID;

    public AttachmentUploadBackgroundTask(WorkFileAttachment workFileAttachment) {
        this(workFileAttachment, BackgroundTaskPriority.Normal);
    }

    public AttachmentUploadBackgroundTask(WorkFileAttachment workFileAttachment, BackgroundTaskPriority backgroundTaskPriority) {
        super(true);
        this.attachmentId = workFileAttachment.guid;
        this.workFileID = workFileAttachment.workFileID.longValue();
        this.workFileAttachment = workFileAttachment;
        this.parts = workFileAttachment.parts;
        this.isImageBufferDirty = workFileAttachment.isImageBufferDirty;
        this.priority = backgroundTaskPriority;
    }
}
