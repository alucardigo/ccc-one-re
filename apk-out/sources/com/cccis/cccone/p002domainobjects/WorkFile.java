package com.cccis.cccone.p002domainobjects;

import com.cccis.cccone.p002domainobjects.workfile.assignmentFeature.AssignmentFeature;
import com.cccis.cccone.p002domainobjects.workfile.predictTotalLoss.TotalLossPredictionResult;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class WorkFile {
    public static String INTERNAL_ATTACHMENT_TYPE_CODE_SOP = "S";
    public Date assignmentReceivedDate;
    public Boolean buildSheetApplied;
    public CentralReviewStatus centralReviewStatus;
    public Date createdDateTime;
    public Long customerVisitID;
    public Integer dashboardLightsAfter;
    public Integer dashboardLightsBefore;
    public EstimateInfo estimateInfo;
    public String estimateSupplementNumber;
    public AssignmentFeature features;
    public boolean hasQuickChatMessage;
    public Long id;
    public CustomerVisitStageType initialStage;
    public boolean isCarwiseEnabled;
    public boolean isCommunicating;
    public boolean isEstimateLocked;
    public boolean isNative;
    public String jobNumber;
    public boolean linesExist;
    public transient Boolean originalBuildSheetApplied;
    public transient String originalVehicleJson;
    public String primaryPhotoGuid;
    public int repairFacilityID;
    public String repairOrderNumber;
    public String serviceWriterDisplayName;
    public Integer serviceWriterWorkerID;
    public CustomerVisitStageType stage;
    public FileStatus status;
    public TotalLossPredictionResult totalLossPredictionResult;
    public Vehicle vehicleInfo;
    public Date vehicleScheduledOutDateTime;
    public Claim claimInfo = new Claim();
    public List<WorkfileContact> contacts = new ArrayList();
    public List<Note> notes = new ArrayList();
    public List<WorkFileAttachment> attachments = new ArrayList();
    public List<RepairPhase> repairPhases = new ArrayList();
    public List<WorkFileSopPhase> sopPhases = new ArrayList();
    public List<WorkfileDocument> documents = new ArrayList();
    public List<WorkerTask> workerTasks = new ArrayList();

    public WorkfileDocument getDocumentByType(WorkfileDocumentType workfileDocumentType) {
        return WorkfileExtensions.documentFor(this, workfileDocumentType);
    }

    public void upsertDocument(String str, WorkfileDocumentType workfileDocumentType) {
        WorkfileExtensions.pushDocument(this, str, workfileDocumentType);
    }

    public void addAttachment(WorkFileAttachment workFileAttachment) {
        WorkfileExtensions.pushAttachment(this, workFileAttachment);
    }

    public boolean updateSopItem(WorkFileSopItem workFileSopItem) {
        return WorkfileExtensions.updateItem(this, workFileSopItem);
    }

    public WorkFileSopItem getSopItem(int i) {
        return WorkfileExtensions.getItem(this, i);
    }

    public boolean equals(Object obj) {
        return WorkfileExtensions.equal(this, obj);
    }

    public int hashCode() {
        return WorkfileExtensions.hashingCode(this);
    }

    public void ensureSharingDefaults() {
        WorkfileExtensions.ensureAttachmentsSharingDefaults(this);
    }

    public List<WorkfileContact> getContactsList(boolean z) {
        return WorkfileExtensions.contactsList(this, z);
    }

    public WorkfileContact getPrimaryContact(boolean z) {
        return WorkfileExtensions.primaryContact(this, z);
    }

    public WorkfileContact getOwner(boolean z) {
        return WorkfileExtensions.owner(this, z);
    }
}
