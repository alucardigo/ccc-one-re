package com.cccis.cccone.views.workFile.photoDetail.license;

import com.cccis.cccone.p002domainobjects.LicensePlateHelper;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState;
import com.google.firebase.perf.util.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.LocalDate;

/* JADX INFO: compiled from: WorkfileLicensePlatePhotoDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00030\bHÆ\u0003J\t\u0010*\u001a\u00020\nHÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u0010\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001cJj\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0002\u0010/J\u0014\u00100\u001a\u00020\f2\b\u00101\u001a\u0004\u0018\u000102HÖ\u0083\u0004J\n\u00103\u001a\u000204HÖ\u0081\u0004J\n\u00105\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u001aR\u0014\u0010\r\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0096\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u000e\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u0003X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0012R\u0011\u0010 \u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\"\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\b¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017¨\u00066"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewState;", "Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;", "stateCode", "", "plateNumber", "expirationDate", "Lorg/threeten/bp/LocalDate;", "stateCodes", "", "photoSharingState", "Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailSharingViewState;", Constants.ENABLE_DISABLE, "", "attachmentGuid", "isPrimaryPhoto", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/threeten/bp/LocalDate;Ljava/util/List;Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailSharingViewState;ZLjava/lang/String;Ljava/lang/Boolean;)V", "getStateCode", "()Ljava/lang/String;", "getPlateNumber", "getExpirationDate", "()Lorg/threeten/bp/LocalDate;", "getStateCodes", "()Ljava/util/List;", "getPhotoSharingState", "()Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailSharingViewState;", "()Z", "getAttachmentGuid", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "hintText", "getHintText", "minDate", "getMinDate", "maxDate", "getMaxDate", "stateDropDownItems", "getStateDropDownItems", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Lorg/threeten/bp/LocalDate;Ljava/util/List;Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfilePhotoDetailSharingViewState;ZLjava/lang/String;Ljava/lang/Boolean;)Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewState;", "equals", "other", "", "hashCode", "", "toString", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfileLicensePlatePhotoDetailViewState implements WorkfilePhotoDetailViewState {
    public static final int $stable = 8;
    private final String attachmentGuid;
    private final LocalDate expirationDate;
    private final String hintText;
    private final boolean isEnabled;
    private final Boolean isPrimaryPhoto;
    private final LocalDate maxDate;
    private final LocalDate minDate;
    private final WorkfilePhotoDetailSharingViewState photoSharingState;
    private final String plateNumber;
    private final String stateCode;
    private final List<String> stateCodes;
    private final List<String> stateDropDownItems;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WorkfileLicensePlatePhotoDetailViewState copy$default(WorkfileLicensePlatePhotoDetailViewState workfileLicensePlatePhotoDetailViewState, String str, String str2, LocalDate localDate, List list, WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState, boolean z, String str3, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            str = workfileLicensePlatePhotoDetailViewState.stateCode;
        }
        if ((i & 2) != 0) {
            str2 = workfileLicensePlatePhotoDetailViewState.plateNumber;
        }
        if ((i & 4) != 0) {
            localDate = workfileLicensePlatePhotoDetailViewState.expirationDate;
        }
        if ((i & 8) != 0) {
            list = workfileLicensePlatePhotoDetailViewState.stateCodes;
        }
        if ((i & 16) != 0) {
            workfilePhotoDetailSharingViewState = workfileLicensePlatePhotoDetailViewState.photoSharingState;
        }
        if ((i & 32) != 0) {
            z = workfileLicensePlatePhotoDetailViewState.isEnabled;
        }
        if ((i & 64) != 0) {
            str3 = workfileLicensePlatePhotoDetailViewState.attachmentGuid;
        }
        if ((i & 128) != 0) {
            bool = workfileLicensePlatePhotoDetailViewState.isPrimaryPhoto;
        }
        String str4 = str3;
        Boolean bool2 = bool;
        WorkfilePhotoDetailSharingViewState workfilePhotoDetailSharingViewState2 = workfilePhotoDetailSharingViewState;
        boolean z2 = z;
        return workfileLicensePlatePhotoDetailViewState.copy(str, str2, localDate, list, workfilePhotoDetailSharingViewState2, z2, str4, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStateCode() {
        return this.stateCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlateNumber() {
        return this.plateNumber;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final LocalDate getExpirationDate() {
        return this.expirationDate;
    }

    public final List<String> component4() {
        return this.stateCodes;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final WorkfilePhotoDetailSharingViewState getPhotoSharingState() {
        return this.photoSharingState;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAttachmentGuid() {
        return this.attachmentGuid;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Boolean getIsPrimaryPhoto() {
        return this.isPrimaryPhoto;
    }

    public final WorkfileLicensePlatePhotoDetailViewState copy(String stateCode, String plateNumber, LocalDate expirationDate, List<String> stateCodes, WorkfilePhotoDetailSharingViewState photoSharingState, boolean isEnabled, String attachmentGuid, Boolean isPrimaryPhoto) {
        Intrinsics.checkNotNullParameter(stateCode, "stateCode");
        Intrinsics.checkNotNullParameter(stateCodes, "stateCodes");
        Intrinsics.checkNotNullParameter(photoSharingState, "photoSharingState");
        Intrinsics.checkNotNullParameter(attachmentGuid, "attachmentGuid");
        return new WorkfileLicensePlatePhotoDetailViewState(stateCode, plateNumber, expirationDate, stateCodes, photoSharingState, isEnabled, attachmentGuid, isPrimaryPhoto);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfileLicensePlatePhotoDetailViewState)) {
            return false;
        }
        WorkfileLicensePlatePhotoDetailViewState workfileLicensePlatePhotoDetailViewState = (WorkfileLicensePlatePhotoDetailViewState) other;
        return Intrinsics.areEqual(this.stateCode, workfileLicensePlatePhotoDetailViewState.stateCode) && Intrinsics.areEqual(this.plateNumber, workfileLicensePlatePhotoDetailViewState.plateNumber) && Intrinsics.areEqual(this.expirationDate, workfileLicensePlatePhotoDetailViewState.expirationDate) && Intrinsics.areEqual(this.stateCodes, workfileLicensePlatePhotoDetailViewState.stateCodes) && Intrinsics.areEqual(this.photoSharingState, workfileLicensePlatePhotoDetailViewState.photoSharingState) && this.isEnabled == workfileLicensePlatePhotoDetailViewState.isEnabled && Intrinsics.areEqual(this.attachmentGuid, workfileLicensePlatePhotoDetailViewState.attachmentGuid) && Intrinsics.areEqual(this.isPrimaryPhoto, workfileLicensePlatePhotoDetailViewState.isPrimaryPhoto);
    }

    public int hashCode() {
        int iHashCode = this.stateCode.hashCode() * 31;
        String str = this.plateNumber;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        LocalDate localDate = this.expirationDate;
        int iHashCode3 = (((((((((iHashCode2 + (localDate == null ? 0 : localDate.hashCode())) * 31) + this.stateCodes.hashCode()) * 31) + this.photoSharingState.hashCode()) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + this.attachmentGuid.hashCode()) * 31;
        Boolean bool = this.isPrimaryPhoto;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "WorkfileLicensePlatePhotoDetailViewState(stateCode=" + this.stateCode + ", plateNumber=" + this.plateNumber + ", expirationDate=" + this.expirationDate + ", stateCodes=" + this.stateCodes + ", photoSharingState=" + this.photoSharingState + ", isEnabled=" + this.isEnabled + ", attachmentGuid=" + this.attachmentGuid + ", isPrimaryPhoto=" + this.isPrimaryPhoto + ")";
    }

    public WorkfileLicensePlatePhotoDetailViewState(String stateCode, String str, LocalDate localDate, List<String> stateCodes, WorkfilePhotoDetailSharingViewState photoSharingState, boolean z, String attachmentGuid, Boolean bool) {
        Intrinsics.checkNotNullParameter(stateCode, "stateCode");
        Intrinsics.checkNotNullParameter(stateCodes, "stateCodes");
        Intrinsics.checkNotNullParameter(photoSharingState, "photoSharingState");
        Intrinsics.checkNotNullParameter(attachmentGuid, "attachmentGuid");
        this.stateCode = stateCode;
        this.plateNumber = str;
        this.expirationDate = localDate;
        this.stateCodes = stateCodes;
        this.photoSharingState = photoSharingState;
        this.isEnabled = z;
        this.attachmentGuid = attachmentGuid;
        this.isPrimaryPhoto = bool;
        this.hintText = "Expires";
        this.minDate = LicensePlateHelper.INSTANCE.getMinLicenseExpirationDate();
        this.maxDate = LicensePlateHelper.INSTANCE.getMaxLicenseExpirationDate();
        this.stateDropDownItems = CollectionsKt.toList(stateCodes);
    }

    public final String getStateCode() {
        return this.stateCode;
    }

    public final String getPlateNumber() {
        return this.plateNumber;
    }

    public final LocalDate getExpirationDate() {
        return this.expirationDate;
    }

    public final List<String> getStateCodes() {
        return this.stateCodes;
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

    public final String getHintText() {
        return this.hintText;
    }

    public final LocalDate getMinDate() {
        return this.minDate;
    }

    public final LocalDate getMaxDate() {
        return this.maxDate;
    }

    public final List<String> getStateDropDownItems() {
        return this.stateDropDownItems;
    }
}
