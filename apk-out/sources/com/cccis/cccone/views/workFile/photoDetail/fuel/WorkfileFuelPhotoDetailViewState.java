package com.cccis.cccone.views.workFile.photoDetail.fuel;

import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.FuelLevelBar;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfilePhotoDetailSharingViewState;
import com.google.firebase.perf.util.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileFuelDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0014JD\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0083\u0004J\n\u0010 \u001a\u00020!HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\tHÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0011R\u0014\u0010\b\u001a\u00020\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\n\u0010\u0014¨\u0006#"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfileFuelPhotoDetailViewState;", "Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;", "fuelLevel", "Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;", "photoSharingState", "Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailSharingViewState;", Constants.ENABLE_DISABLE, "", "attachmentGuid", "", "isPrimaryPhoto", "<init>", "(Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailSharingViewState;ZLjava/lang/String;Ljava/lang/Boolean;)V", "getFuelLevel", "()Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;", "getPhotoSharingState", "()Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailSharingViewState;", "()Z", "getAttachmentGuid", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailSharingViewState;ZLjava/lang/String;Ljava/lang/Boolean;)Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfileFuelPhotoDetailViewState;", "equals", "other", "", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfileFuelPhotoDetailViewState implements WorkfilePhotoDetailViewState {
    public static final int $stable = 0;
    private final String attachmentGuid;
    private final FuelLevelBar.FuelLevel fuelLevel;
    private final boolean isEnabled;
    private final Boolean isPrimaryPhoto;
    private final WorkfilePhotoDetailSharingViewState photoSharingState;

    public static /* synthetic */ WorkfileFuelPhotoDetailViewState copy$default(WorkfileFuelPhotoDetailViewState workfileFuelPhotoDetailViewState, FuelLevelBar.FuelLevel fuelLevel, WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState, boolean z, String str, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            fuelLevel = workfileFuelPhotoDetailViewState.fuelLevel;
        }
        if ((i & 2) != 0) {
            workfilePhotoDetailSharingViewState = workfileFuelPhotoDetailViewState.photoSharingState;
        }
        if ((i & 4) != 0) {
            z = workfileFuelPhotoDetailViewState.isEnabled;
        }
        if ((i & 8) != 0) {
            str = workfileFuelPhotoDetailViewState.attachmentGuid;
        }
        if ((i & 16) != 0) {
            bool = workfileFuelPhotoDetailViewState.isPrimaryPhoto;
        }
        Boolean bool2 = bool;
        boolean z2 = z;
        return workfileFuelPhotoDetailViewState.copy(fuelLevel, workfilePhotoDetailSharingViewState, z2, str, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final FuelLevelBar.FuelLevel getFuelLevel() {
        return this.fuelLevel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final WorkfilePhotoDetailSharingViewState getPhotoSharingState() {
        return this.photoSharingState;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getIsPrimaryPhoto() {
        return this.isPrimaryPhoto;
    }

    public final WorkfileFuelPhotoDetailViewState copy(FuelLevelBar.FuelLevel fuelLevel, WorkfilePhotoDetailSharingViewState photoSharingState, boolean isEnabled, String attachmentGuid, Boolean isPrimaryPhoto) {
        Intrinsics.checkNotNullParameter(photoSharingState, "photoSharingState");
        Intrinsics.checkNotNullParameter(attachmentGuid, "attachmentGuid");
        return new WorkfileFuelPhotoDetailViewState(fuelLevel, photoSharingState, isEnabled, attachmentGuid, isPrimaryPhoto);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileFuelPhotoDetailViewState)) {
            return false;
        }
        WorkfileFuelPhotoDetailViewState workfileFuelPhotoDetailViewState = (WorkfileFuelPhotoDetailViewState) other;
        return this.fuelLevel == workfileFuelPhotoDetailViewState.fuelLevel && Intrinsics.areEqual(this.photoSharingState, workfileFuelPhotoDetailViewState.photoSharingState) && this.isEnabled == workfileFuelPhotoDetailViewState.isEnabled && Intrinsics.areEqual(this.attachmentGuid, workfileFuelPhotoDetailViewState.attachmentGuid) && Intrinsics.areEqual(this.isPrimaryPhoto, workfileFuelPhotoDetailViewState.isPrimaryPhoto);
    }

    public int hashCode() {
        FuelLevelBar.FuelLevel fuelLevel = this.fuelLevel;
        int iHashCode = (((((((fuelLevel == null ? 0 : fuelLevel.hashCode()) * 31) + this.photoSharingState.hashCode()) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + this.attachmentGuid.hashCode()) * 31;
        Boolean bool = this.isPrimaryPhoto;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "WorkfileFuelPhotoDetailViewState(fuelLevel=" + this.fuelLevel + ", photoSharingState=" + this.photoSharingState + ", isEnabled=" + this.isEnabled + ", attachmentGuid=" + this.attachmentGuid + ", isPrimaryPhoto=" + this.isPrimaryPhoto + ")";
    }

    public WorkfileFuelPhotoDetailViewState(FuelLevelBar.FuelLevel fuelLevel, WorkfilePhotoDetailSharingViewState photoSharingState, boolean z, String attachmentGuid, Boolean bool) {
        Intrinsics.checkNotNullParameter(photoSharingState, "photoSharingState");
        Intrinsics.checkNotNullParameter(attachmentGuid, "attachmentGuid");
        this.fuelLevel = fuelLevel;
        this.photoSharingState = photoSharingState;
        this.isEnabled = z;
        this.attachmentGuid = attachmentGuid;
        this.isPrimaryPhoto = bool;
    }

    public final FuelLevelBar.FuelLevel getFuelLevel() {
        return this.fuelLevel;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState
    public WorkfilePhotoDetailSharingViewState getPhotoSharingState() {
        return this.photoSharingState;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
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
