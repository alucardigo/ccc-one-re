package com.cccis.cccone.views.workFile.photoDetail.fuel;

import android.os.Parcel;
import android.os.Parcelable;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.FuelLevelBar;
import com.cccis.cccone.views.workFile.areas.common.widget.fuelLevel.FuelLevelBarDataBindingKt;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoFuelChanged;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.models.WorkfileModelKt;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfilePhotoDetailSharingViewState;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfileVehiclePhotoDetailEditor;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfileAttachmentViewModel;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileFuelDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004BK\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\b\u0010\u0018\u001a\u00020\fH\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0017\u0010 \u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0002\u0010\"J\u0010\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010&\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\fH\u0016J\u0010\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\fH\u0016J\u0006\u0010*\u001a\u00020\u0006J\u0016\u0010+\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0006R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0017R\u0014\u0010\r\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0017R\u0014\u0010\u000e\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0017R\u0014\u0010\u000f\u001a\u00020\fX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0017¨\u0006/"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfileFuelDetailViewModel;", "Lcom/cccis/cccone/views/workFile/photoDetail/viewModel/WorkfilePhotoDetailViewModel;", "Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfileFuelPhotoDetailViewState;", "Lcom/cccis/cccone/views/workFile/photoDetail/fuel/IWorkfileFuelPhotoCommandHandler;", "Lcom/cccis/cccone/views/workFile/photoViewer/presenter/IWorkfileVehiclePhotoDetailEditor;", "_fuelLevel", "", "attachment", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;", LinkHeader.Parameters.Title, "", "isAssignment", "", "isTech", "isCheckListItem", "isCarwiseEnabled", "<init>", "(Ljava/lang/Integer;Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;Ljava/lang/String;ZZZZ)V", "Ljava/lang/Integer;", "getAttachment", "()Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;", "getTitle", "()Ljava/lang/String;", "()Z", "isDirty", "initializeViewState", "trackDirtyStateAnalytics", "", "syncViewStateToWorkfile", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "updateAttachment", "onIsPrimaryPhotoChanged", "isPrimary", "(Ljava/lang/Boolean;)V", "onFuelLevelChanged", "fuelLevel", "Lcom/cccis/cccone/views/workFile/areas/common/widget/fuelLevel/FuelLevelBar$FuelLevel;", "onShareWithCustomerChanged", "shareWithCustomer", "onShareWithInsuranceChanged", "shareWithInsurance", "describeContents", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileFuelDetailViewModel extends WorkfilePhotoDetailViewModel<WorkfileFuelPhotoDetailViewState> implements IWorkfileFuelPhotoCommandHandler, IWorkfileVehiclePhotoDetailEditor {
    private final Integer _fuelLevel;
    private final WorkfileAttachmentViewModel attachment;
    private final boolean isAssignment;
    private final boolean isCarwiseEnabled;
    private final boolean isCheckListItem;
    private final boolean isTech;
    private final String title;
    public static final Parcelable.Creator<WorkfileFuelDetailViewModel> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WorkfileFuelDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<WorkfileFuelDetailViewModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkfileFuelDetailViewModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            WorkfileAttachmentViewModel workfileAttachmentViewModelCreateFromParcel = WorkfileAttachmentViewModel.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            boolean z = true;
            boolean z2 = false;
            if (parcel.readInt() == 0) {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            if (parcel.readInt() != 0) {
                z2 = z;
            }
            return new WorkfileFuelDetailViewModel(numValueOf, workfileAttachmentViewModelCreateFromParcel, string, z, z2, z2, parcel.readInt() != 0 ? z : false);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkfileFuelDetailViewModel[] newArray(int i) {
            return new WorkfileFuelDetailViewModel[i];
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this._fuelLevel;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
        this.attachment.writeToParcel(dest, flags);
        dest.writeString(this.title);
        dest.writeInt(this.isAssignment ? 1 : 0);
        dest.writeInt(this.isTech ? 1 : 0);
        dest.writeInt(this.isCheckListItem ? 1 : 0);
        dest.writeInt(this.isCarwiseEnabled ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileFuelDetailViewModel(Integer num, WorkfileAttachmentViewModel attachment, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        super(attachment, str, z, z2, z3, z4);
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        this._fuelLevel = num;
        this.attachment = attachment;
        this.title = str;
        this.isAssignment = z;
        this.isTech = z2;
        this.isCheckListItem = z3;
        this.isCarwiseEnabled = z4;
        getLiveViewState().setValue(initializeViewState());
    }

    public /* synthetic */ WorkfileFuelDetailViewModel(Integer num, WorkfileAttachmentViewModel workfileAttachmentViewModel, String str, boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(num, workfileAttachmentViewModel, str, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? false : z3, (i & 64) != 0 ? false : z4);
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public WorkfileAttachmentViewModel getAttachment() {
        return this.attachment;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public String getTitle() {
        return this.title;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    /* JADX INFO: renamed from: isAssignment, reason: from getter */
    public boolean getIsAssignment() {
        return this.isAssignment;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    /* JADX INFO: renamed from: isTech, reason: from getter */
    public boolean getIsTech() {
        return this.isTech;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    /* JADX INFO: renamed from: isCheckListItem, reason: from getter */
    public boolean getIsCheckListItem() {
        return this.isCheckListItem;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    /* JADX INFO: renamed from: isCarwiseEnabled, reason: from getter */
    public boolean getIsCarwiseEnabled() {
        return this.isCarwiseEnabled;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public boolean isDirty() {
        Integer num = this._fuelLevel;
        WorkfileFuelPhotoDetailViewState value = getState().getValue();
        return !Intrinsics.areEqual(num, FuelLevelBarDataBindingKt.m11313toInt(value != null ? value.getFuelLevel() : null));
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public WorkfileFuelPhotoDetailViewState initializeViewState() {
        return new WorkfileFuelPhotoDetailViewState(FuelLevelBarDataBindingKt.toFuelLevel(this._fuelLevel), new WorkfilePhotoDetailSharingViewState(canShareWithCustomer(), canShareWithInsurance(), getAttachment().getIsVisibleCustomer(), getAttachment().getIsSentExternally(), !getIsTech()), !getIsTech(), getAttachment().getGuid(), getAttachment().getIsPrimary());
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public void trackDirtyStateAnalytics() {
        if (isDirty()) {
            getAnalyticsService().mo11315track(PhotoFuelChanged.INSTANCE);
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public void syncViewStateToWorkfile(IWorkfileBusinessLogic workfileBusinessLogic) {
        Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
        WorkFileModel value = workfileBusinessLogic.getWorkfileState().getValue();
        Vehicle vehicleCopy = WorkfileModelKt.copy(value != null ? value.getVehicleInfo() : null);
        if (vehicleCopy == null) {
            return;
        }
        WorkfileFuelPhotoDetailViewState value2 = getState().getValue();
        if (value2 != null) {
            vehicleCopy.fuelLevel = FuelLevelBarDataBindingKt.m11313toInt(value2.getFuelLevel());
            IWorkfileBusinessLogic.updateVehicleInfo$default(workfileBusinessLogic, vehicleCopy, false, 2, null);
        }
        super.syncViewStateToWorkfile(workfileBusinessLogic);
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public WorkfileFuelPhotoDetailViewState updateAttachment(WorkfileAttachmentViewModel attachment) {
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        WorkfileFuelPhotoDetailViewState value = getState().getValue();
        if (Intrinsics.areEqual(attachment.getGuid(), value != null ? value.getAttachmentGuid() : null)) {
            return value;
        }
        WorkfileFuelPhotoDetailViewState workfileFuelPhotoDetailViewStateUpdateState = updateState(value != null ? WorkfileFuelPhotoDetailViewState.copy$default(value, null, null, false, attachment.getGuid(), null, 23, null) : null);
        Intrinsics.checkNotNull(workfileFuelPhotoDetailViewStateUpdateState);
        return workfileFuelPhotoDetailViewStateUpdateState;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.license.IPhotoDetailCommandHandler
    public void onIsPrimaryPhotoChanged(Boolean isPrimary) {
        WorkfileFuelPhotoDetailViewState value = getState().getValue();
        if (Intrinsics.areEqual(isPrimary, value != null ? value.isPrimaryPhoto() : null)) {
            return;
        }
        updateState(value != null ? WorkfileFuelPhotoDetailViewState.copy$default(value, null, null, false, null, isPrimary, 15, null) : null);
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.fuel.IWorkfileFuelPhotoCommandHandler
    public void onFuelLevelChanged(FuelLevelBar.FuelLevel fuelLevel) {
        Intrinsics.checkNotNullParameter(fuelLevel, "fuelLevel");
        WorkfileFuelPhotoDetailViewState value = getState().getValue();
        if (fuelLevel == (value != null ? value.getFuelLevel() : null)) {
            return;
        }
        updateState(value != null ? WorkfileFuelPhotoDetailViewState.copy$default(value, fuelLevel, null, false, null, null, 30, null) : null);
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.license.IPhotoDetailCommandHandler
    public void onShareWithCustomerChanged(boolean shareWithCustomer) {
        WorkfilePhotoDetailSharingViewState photoSharingState;
        WorkfileFuelPhotoDetailViewState value = getState().getValue();
        if (value == null || (photoSharingState = value.getPhotoSharingState()) == null || shareWithCustomer != photoSharingState.isVisibleCustomer()) {
            updateState(value != null ? WorkfileFuelPhotoDetailViewState.copy$default(value, null, WorkfilePhotoDetailSharingViewState.copy$default(value.getPhotoSharingState(), false, false, shareWithCustomer, false, false, 27, null), false, null, null, 29, null) : null);
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.license.IPhotoDetailCommandHandler
    public void onShareWithInsuranceChanged(boolean shareWithInsurance) {
        WorkfilePhotoDetailSharingViewState photoSharingState;
        WorkfileFuelPhotoDetailViewState value = getState().getValue();
        if (value == null || (photoSharingState = value.getPhotoSharingState()) == null || shareWithInsurance != photoSharingState.isSentExternally()) {
            updateState(value != null ? WorkfileFuelPhotoDetailViewState.copy$default(value, null, WorkfilePhotoDetailSharingViewState.copy$default(value.getPhotoSharingState(), false, false, false, shareWithInsurance, false, 23, null), false, null, null, 29, null) : null);
        }
    }
}
