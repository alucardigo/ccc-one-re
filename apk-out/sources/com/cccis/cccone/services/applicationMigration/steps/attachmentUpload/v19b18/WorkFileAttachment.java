package com.cccis.cccone.services.applicationMigration.steps.attachmentUpload.v19b18;

import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.AttachmentHeaderTagType;
import com.cccis.cccone.services.applicationMigration.steps.IWorkfileAttachmentConvertible;
import kotlin.Metadata;
import sdk.pendo.io.models.SessionData;

/* JADX INFO: compiled from: WorkFileAttachment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001-B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010,\u001a\u00020\u0001H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u000f\"\u0004\b#\u0010\u0011R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010)\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010\u0011¨\u0006."}, d2 = {"Lcom/cccis/cccone/services/applicationMigration/steps/attachmentUpload/v19b18/WorkFileAttachment;", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "Lcom/cccis/cccone/services/applicationMigration/steps/IWorkfileAttachmentConvertible;", "workFileID", "", "<init>", "(J)V", "isSentExternally", "", "()Z", "setSentExternally", "(Z)V", "repairPhaseName", "", "getRepairPhaseName", "()Ljava/lang/String;", "setRepairPhaseName", "(Ljava/lang/String;)V", "label", "getLabel", "setLabel", "classification", "Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "getClassification", "()Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;", "setClassification", "(Lcom/cccis/cccone/domainobjects/AttachmentClassificationType;)V", "tagType", "Lcom/cccis/cccone/domainobjects/AttachmentHeaderTagType;", "getTagType", "()Lcom/cccis/cccone/domainobjects/AttachmentHeaderTagType;", "setTagType", "(Lcom/cccis/cccone/domainobjects/AttachmentHeaderTagType;)V", "internalAttachmentTypeCode", "getInternalAttachmentTypeCode", "setInternalAttachmentTypeCode", "getWorkFileID", "()Ljava/lang/Long;", "setWorkFileID", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", SessionData.INIT_METADATA, "getMetadata", "setMetadata", "toRealWorkfileAttachment", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkFileAttachment extends com.cccis.cccone.p002domainobjects.WorkFileAttachment implements IWorkfileAttachmentConvertible {
    private static final long serialVersionUID = 2290381148178792244L;
    private AttachmentClassificationType classification;
    private String internalAttachmentTypeCode;
    private boolean isSentExternally;
    private String label;
    private String metadata;
    private String repairPhaseName;
    private AttachmentHeaderTagType tagType;
    private Long workFileID;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: isSentExternally, reason: from getter */
    public final boolean getIsSentExternally() {
        return this.isSentExternally;
    }

    public final void setSentExternally(boolean z) {
        this.isSentExternally = z;
    }

    public final String getRepairPhaseName() {
        return this.repairPhaseName;
    }

    public final void setRepairPhaseName(String str) {
        this.repairPhaseName = str;
    }

    public final String getLabel() {
        return this.label;
    }

    public final void setLabel(String str) {
        this.label = str;
    }

    public final AttachmentClassificationType getClassification() {
        return this.classification;
    }

    public final void setClassification(AttachmentClassificationType attachmentClassificationType) {
        this.classification = attachmentClassificationType;
    }

    public final AttachmentHeaderTagType getTagType() {
        return this.tagType;
    }

    public final void setTagType(AttachmentHeaderTagType attachmentHeaderTagType) {
        this.tagType = attachmentHeaderTagType;
    }

    public final String getInternalAttachmentTypeCode() {
        return this.internalAttachmentTypeCode;
    }

    public final void setInternalAttachmentTypeCode(String str) {
        this.internalAttachmentTypeCode = str;
    }

    public final Long getWorkFileID() {
        return this.workFileID;
    }

    public final void setWorkFileID(Long l) {
        this.workFileID = l;
    }

    public final String getMetadata() {
        return this.metadata;
    }

    public final void setMetadata(String str) {
        this.metadata = str;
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
