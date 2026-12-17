package com.cccis.cccone.services.applicationMigration.steps.attachmentUpload.v20b1;

import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.AttachmentHeaderTagType;
import com.cccis.cccone.services.applicationMigration.steps.IWorkfileAttachmentConvertible;
import kotlin.Metadata;
import sdk.pendo.io.models.SessionData;

/* JADX INFO: compiled from: WorkFileAttachment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001 B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u0016R\u0014\u0010\u0007\u001a\u00020\bX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\tR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\rR\u0015\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\r¨\u0006!"}, d2 = {"Lcom/cccis/cccone/services/applicationMigration/steps/attachmentUpload/v20b1/WorkFileAttachment;", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "Lcom/cccis/cccone/services/applicationMigration/steps/IWorkfileAttachmentConvertible;", "workFileID", "", "<init>", "(J)V", "isSentExternally", "", "()Z", "repairPhaseName", "", "getRepairPhaseName", "()Ljava/lang/String;", "label", "getLabel", "classification", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "getClassification", "()Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "tagType", "Lcom/cccis/cccone/domainobjects/AttachmentHeaderTagType;", "getTagType", "()Lcom/cccis/cccone/domainobjects/AttachmentHeaderTagType;", "internalAttachmentTypeCode", "getInternalAttachmentTypeCode", "getWorkFileID", "()Ljava/lang/Long;", "Ljava/lang/Long;", SessionData.INIT_METADATA, "getMetadata", "toRealWorkfileAttachment", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkFileAttachment extends com.cccis.cccone.p002domainobjects.WorkFileAttachment implements IWorkfileAttachmentConvertible {
    private static final long serialVersionUID = 7460627509560630399L;
    private final AttachmentClassificationType classification;
    private final String internalAttachmentTypeCode;
    private final boolean isSentExternally;
    private final String label;
    private final String metadata;
    private final String repairPhaseName;
    private final AttachmentHeaderTagType tagType;
    private final Long workFileID;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: isSentExternally, reason: from getter */
    public final boolean getIsSentExternally() {
        return this.isSentExternally;
    }

    public final String getRepairPhaseName() {
        return this.repairPhaseName;
    }

    public final String getLabel() {
        return this.label;
    }

    public final AttachmentClassificationType getClassification() {
        return this.classification;
    }

    public final AttachmentHeaderTagType getTagType() {
        return this.tagType;
    }

    public final String getInternalAttachmentTypeCode() {
        return this.internalAttachmentTypeCode;
    }

    public final Long getWorkFileID() {
        return this.workFileID;
    }

    public final String getMetadata() {
        return this.metadata;
    }

    public WorkFileAttachment(long j) {
        super(Long.valueOf(j));
    }

    @Override // com.cccis.cccone.services.applicationMigration.steps.IWorkfileAttachmentConvertible
    public com.cccis.cccone.p002domainobjects.WorkFileAttachment toRealWorkfileAttachment() {
        com.cccis.cccone.p002domainobjects.WorkFileAttachment workFileAttachment = new com.cccis.cccone.p002domainobjects.WorkFileAttachment(this.workFileID);
        workFileAttachment.tagType = this.tagType;
        workFileAttachment.repairPhaseName = this.repairPhaseName;
        workFileAttachment.label = this.label;
        workFileAttachment.classification = this.classification;
        workFileAttachment.isPrimary = this.isPrimary;
        workFileAttachment.isSentExternally = this.isSentExternally;
        workFileAttachment.setIsVisibleCustomer(isVisibleCustomer());
        workFileAttachment.setIsVisibleInsurance(isVisibleInsurance());
        workFileAttachment.internalAttachmentTypeCode = this.internalAttachmentTypeCode;
        workFileAttachment.guid = this.guid;
        workFileAttachment.setDirty(this.isDirty);
        workFileAttachment.isImageBufferDirty = this.isImageBufferDirty;
        return workFileAttachment;
    }
}
