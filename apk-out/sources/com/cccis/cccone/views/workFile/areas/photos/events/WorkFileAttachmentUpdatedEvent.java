package com.cccis.cccone.views.workFile.areas.photos.events;

import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.models.WorkFileModel;

/* JADX INFO: loaded from: classes7.dex */
public final class WorkFileAttachmentUpdatedEvent {
    public final WorkFileModel workFile;
    public final WorkFileAttachment workFileAttachment;

    public WorkFileAttachmentUpdatedEvent(WorkFileAttachment workFileAttachment, WorkFileModel workFileModel) {
        this.workFileAttachment = workFileAttachment;
        this.workFile = workFileModel;
    }
}
