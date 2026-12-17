package com.cccis.cccone.services.attachment.tasks;

import android.text.TextUtils;
import com.cccis.cccone.xrfmobile.services.backgroundTask.IBackgroundTask;
import com.cccis.core.android.tasks.BackgroundTask;
import com.cccis.core.android.tasks.BackgroundTaskPriority;
import com.cccis.framework.core.android.tools.ContractUtils;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AttachmentImportBackgroundTask extends BackgroundTask implements IBackgroundTask {
    private static final long serialVersionUID = -229021743483808710L;
    public final String attachmentId;
    public final List<String> parts;
    public final Long userID;
    public final long workFileID;

    public AttachmentImportBackgroundTask(String str, long j, long j2) {
        this(str, j, BackgroundTaskPriority.Normal, null, Long.valueOf(j2));
    }

    public AttachmentImportBackgroundTask(String str, long j, BackgroundTaskPriority backgroundTaskPriority, Long l) {
        this(str, j, backgroundTaskPriority, null, l);
    }

    public AttachmentImportBackgroundTask(String str, long j, BackgroundTaskPriority backgroundTaskPriority, List<String> list, Long l) {
        super(true);
        ContractUtils.requireFalse(TextUtils.isEmpty(str), "attachmentId  is not valid");
        ContractUtils.requireFalse(j == 0, "workFileID is not valid");
        this.attachmentId = str;
        this.workFileID = j;
        this.parts = list;
        this.priority = backgroundTaskPriority;
        this.userID = l;
    }
}
