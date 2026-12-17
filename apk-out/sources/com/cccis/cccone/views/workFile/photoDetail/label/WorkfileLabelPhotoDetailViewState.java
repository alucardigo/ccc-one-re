package com.cccis.cccone.views.workFile.photoDetail.label;

import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfilePhotoDetailSharingViewState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileLabelPhotoDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012JD\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000eR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0018\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\t\u0010\u0012¨\u0006!"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/label/WorkfileLabelPhotoDetailViewState;", "Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;", "label", "", "isEditable", "", "photoSharingState", "Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailSharingViewState;", "attachmentGuid", "isPrimaryPhoto", "<init>", "(Ljava/lang/String;ZLcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailSharingViewState;Ljava/lang/String;Ljava/lang/Boolean;)V", "getLabel", "()Ljava/lang/String;", "()Z", "getPhotoSharingState", "()Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailSharingViewState;", "getAttachmentGuid", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;ZLcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailSharingViewState;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/cccis/cccone/views/workFile/photoDetail/label/WorkfileLabelPhotoDetailViewState;", "equals", "other", "", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfileLabelPhotoDetailViewState implements WorkfilePhotoDetailViewState {
    public static final int $stable = 0;
    private final String attachmentGuid;
    private final boolean isEditable;
    private final Boolean isPrimaryPhoto;
    private final String label;
    private final WorkfilePhotoDetailSharingViewState photoSharingState;

    public static /* synthetic */ WorkfileLabelPhotoDetailViewState copy$default(WorkfileLabelPhotoDetailViewState workfileLabelPhotoDetailViewState, String str, boolean z, WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState, String str2, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = workfileLabelPhotoDetailViewState.label;
        }
        if ((i & 2) != 0) {
            z = workfileLabelPhotoDetailViewState.isEditable;
        }
        if ((i & 4) != 0) {
            workfilePhotoDetailSharingViewState = workfileLabelPhotoDetailViewState.photoSharingState;
        }
        if ((i & 8) != 0) {
            str2 = workfileLabelPhotoDetailViewState.attachmentGuid;
        }
        if ((i & 16) != 0) {
            bool = workfileLabelPhotoDetailViewState.isPrimaryPhoto;
        }
        Boolean bool2 = bool;
        WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState2 = workfilePhotoDetailSharingViewState;
        return workfileLabelPhotoDetailViewState.copy(str, z, workfilePhotoDetailSharingViewState2, str2, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final WorkfilePhotoDetailSharingViewState getPhotoSharingState() {
        return this.photoSharingState;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsPrimaryPhoto() {
        return this.isPrimaryPhoto;
    }

    public final WorkfileLabelPhotoDetailViewState copy(String label, boolean isEditable, WorkfilePhotoDetailSharingViewState photoSharingState, String attachmentGuid, Boolean isPrimaryPhoto) {
        Intrinsics.checkNotNullParameter(photoSharingState, "photoSharingState");
        Intrinsics.checkNotNullParameter(attachmentGuid, "attachmentGuid");
        return new WorkfileLabelPhotoDetailViewState(label, isEditable, photoSharingState, attachmentGuid, isPrimaryPhoto);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileLabelPhotoDetailViewState)) {
            return false;
        }
        WorkfileLabelPhotoDetailViewState workfileLabelPhotoDetailViewState = (WorkfileLabelPhotoDetailViewState) other;
        return Intrinsics.areEqual(this.label, workfileLabelPhotoDetailViewState.label) && this.isEditable == workfileLabelPhotoDetailViewState.isEditable && Intrinsics.areEqual(this.photoSharingState, workfileLabelPhotoDetailViewState.photoSharingState) && Intrinsics.areEqual(this.attachmentGuid, workfileLabelPhotoDetailViewState.attachmentGuid) && Intrinsics.areEqual(this.isPrimaryPhoto, workfileLabelPhotoDetailViewState.isPrimaryPhoto);
    }

    public int hashCode() {
        String str = this.label;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.isEditable)) * 31) + this.photoSharingState.hashCode()) * 31) + this.attachmentGuid.hashCode()) * 31;
        Boolean bool = this.isPrimaryPhoto;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "WorkfileLabelPhotoDetailViewState(label=" + this.label + ", isEditable=" + this.isEditable + ", photoSharingState=" + this.photoSharingState + ", attachmentGuid=" + this.attachmentGuid + ", isPrimaryPhoto=" + this.isPrimaryPhoto + ")";
    }

    public WorkfileLabelPhotoDetailViewState(String str, boolean z, WorkfilePhotoDetailSharingViewState photoSharingState, String attachmentGuid, Boolean bool) {
        Intrinsics.checkNotNullParameter(photoSharingState, "photoSharingState");
        Intrinsics.checkNotNullParameter(attachmentGuid, "attachmentGuid");
        this.label = str;
        this.isEditable = z;
        this.photoSharingState = photoSharingState;
        this.attachmentGuid = attachmentGuid;
        this.isPrimaryPhoto = bool;
    }

    public final String getLabel() {
        return this.label;
    }

    public final boolean isEditable() {
        return this.isEditable;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState
    public WorkfilePhotoDetailSharingViewState getPhotoSharingState() {
        return this.photoSharingState;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState
    public String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState
    public Boolean isPrimaryPhoto() {
        return this.isPrimaryPhoto;
    }
}
