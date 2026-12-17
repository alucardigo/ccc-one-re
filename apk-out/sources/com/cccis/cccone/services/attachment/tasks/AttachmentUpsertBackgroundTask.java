package com.cccis.cccone.services.attachment.tasks;

import com.cccis.cccone.p002domainobjects.AttachmentType;
import com.cccis.cccone.xrfmobile.services.backgroundTask.IBackgroundTask;
import com.cccis.core.android.tasks.BackgroundTask;
import com.cccis.core.android.tasks.BackgroundTaskPriority;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AttachmentUpsertBackgroundTask extends BackgroundTask implements IBackgroundTask {
    private static final long serialVersionUID = 2508319278091773443L;
    public final String attachmentID;
    public final AttachmentType attachmentType;
    public final String extension;
    public final List<String> parts;

    public AttachmentUpsertBackgroundTask(String str, AttachmentType attachmentType, String str2) {
        this(str, attachmentType, str2, null, BackgroundTaskPriority.Normal);
    }

    public AttachmentUpsertBackgroundTask(String str, AttachmentType attachmentType, String str2, List<String> list, BackgroundTaskPriority backgroundTaskPriority) {
        super(true);
        this.attachmentID = str;
        this.extension = str2;
        this.attachmentType = attachmentType;
        this.parts = list;
        this.priority = backgroundTaskPriority;
    }
}
