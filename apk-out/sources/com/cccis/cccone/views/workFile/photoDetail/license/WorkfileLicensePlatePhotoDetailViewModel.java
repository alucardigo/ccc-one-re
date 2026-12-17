package com.cccis.cccone.views.workFile.photoDetail.license;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.InputFilter;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.views.workFile.WorkfileInputFiltersKt;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoLicensePlateChanged;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoLicensePlateExpirationChanged;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoLicenseStateChanged;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.models.WorkfileModelKt;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfileVehiclePhotoDetailEditor;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfileAttachmentViewModel;
import com.cccis.framework.core.android.tools.StringExtensionsKt;
import com.cccis.framework.core.common.tools.DateExtensionsKt;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.threeten.bp.LocalDate;

/* JADX INFO: compiled from: WorkfileLicensePlatePhotoDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004Bs\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020\u0011H\u0016J\b\u0010'\u001a\u00020\u0011H\u0002J\b\u0010(\u001a\u00020\u0011H\u0002J\b\u0010)\u001a\u00020\u0011H\u0002J\n\u0010*\u001a\u0004\u0018\u00010\u0002H\u0016J\u0010\u0010+\u001a\u00020%2\u0006\u0010,\u001a\u00020-H\u0016J\u0010\u0010.\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0017\u0010/\u001a\u00020%2\b\u00100\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u00101J\u0010\u00102\u001a\u00020%2\u0006\u00103\u001a\u00020\u0011H\u0016J\u0010\u00104\u001a\u00020%2\u0006\u00105\u001a\u00020\u0011H\u0016J\u0010\u00106\u001a\u00020%2\u0006\u00107\u001a\u00020\u0006H\u0016J\u0012\u00108\u001a\u00020%2\b\u00109\u001a\u0004\u0018\u00010\u0006H\u0016J\u0012\u0010:\u001a\u00020%2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\u0006\u0010=\u001a\u00020>J\u0016\u0010?\u001a\u00020%2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020>R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0010\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u001bR\u0014\u0010\u0012\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u001bR\u0014\u0010\u0013\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u001bR\u0014\u0010\u0014\u001a\u00020\u0011X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u001bR\u001f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d¢\u0006\u0010\n\u0002\u0010#\u0012\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006C"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewModel;", "Lcom/cccis/cccone/views/workFile/photoDetail/viewModel/WorkfilePhotoDetailViewModel;", "Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewState;", "Lcom/cccis/cccone/views/workFile/photoDetail/license/ILicensePlateUIActionHandler;", "Lcom/cccis/cccone/views/workFile/photoViewer/presenter/IWorkfileVehiclePhotoDetailEditor;", "_stateCode", "", "defaultStateCode", "_plateNumber", "_expirationDate", "Ljava/util/Date;", "_stateCodes", "", "attachment", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;", LinkHeader.Parameters.Title, "isAssignment", "", "isTech", "isCheckListItem", "isCarwiseEnabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/List;Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;Ljava/lang/String;ZZZZ)V", "getAttachment", "()Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;", "getTitle", "()Ljava/lang/String;", "()Z", "licenseFilters", "", "Landroid/text/InputFilter;", "getLicenseFilters$annotations", "()V", "getLicenseFilters", "()[Landroid/text/InputFilter;", "[Landroid/text/InputFilter;", "trackDirtyStateAnalytics", "", "isDirty", "stateCodeChanged", "plateNumberChanged", "expirationDateChanged", "initializeViewState", "syncViewStateToWorkfile", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "updateAttachment", "onIsPrimaryPhotoChanged", "isPrimary", "(Ljava/lang/Boolean;)V", "onShareWithCustomerChanged", "shareWithCustomer", "onShareWithInsuranceChanged", "shareWithInsurance", "onStateCodeChanged", "stateCode", "onPlateNumberChanged", "plateNumber", "onExpirationDateChanged", "expirationDate", "Lorg/threeten/bp/LocalDate;", "describeContents", "", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileLicensePlatePhotoDetailViewModel extends WorkfilePhotoDetailViewModel<WorkfileLicensePlatePhotoDetailViewState> implements ILicensePlateUIActionHandler, IWorkfileVehiclePhotoDetailEditor {
    private final Date _expirationDate;
    private final String _plateNumber;
    private final String _stateCode;
    private final List<String> _stateCodes;
    private final WorkfileAttachmentViewModel attachment;
    private final String defaultStateCode;
    private final boolean isAssignment;
    private final boolean isCarwiseEnabled;
    private final boolean isCheckListItem;
    private final boolean isTech;
    private final InputFilter[] licenseFilters;
    private final String title;
    public static final Parcelable.Creator<WorkfileLicensePlatePhotoDetailViewModel> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WorkfileLicensePlatePhotoDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<WorkfileLicensePlatePhotoDetailViewModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkfileLicensePlatePhotoDetailViewModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            Date date = (Date) parcel.readSerializable();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            WorkfileAttachmentViewModel workfileAttachmentViewModelCreateFromParcel = WorkfileAttachmentViewModel.CREATOR.createFromParcel(parcel);
            String string4 = parcel.readString();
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
            return new WorkfileLicensePlatePhotoDetailViewModel(string, string2, string3, date, arrayListCreateStringArrayList, workfileAttachmentViewModelCreateFromParcel, string4, z, z2, z2, parcel.readInt() != 0 ? z : false);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkfileLicensePlatePhotoDetailViewModel[] newArray(int i) {
            return new WorkfileLicensePlatePhotoDetailViewModel[i];
        }
    }

    public static /* synthetic */ void getLicenseFilters$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this._stateCode);
        dest.writeString(this.defaultStateCode);
        dest.writeString(this._plateNumber);
        dest.writeSerializable(this._expirationDate);
        dest.writeStringList(this._stateCodes);
        this.attachment.writeToParcel(dest, flags);
        dest.writeString(this.title);
        dest.writeInt(this.isAssignment ? 1 : 0);
        dest.writeInt(this.isTech ? 1 : 0);
        dest.writeInt(this.isCheckListItem ? 1 : 0);
        dest.writeInt(this.isCarwiseEnabled ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileLicensePlatePhotoDetailViewModel(String _stateCode, String defaultStateCode, String str, Date date, List<String> _stateCodes, WorkfileAttachmentViewModel attachment, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        super(attachment, str2, z, z2, z3, z4);
        Intrinsics.checkNotNullParameter(_stateCode, "_stateCode");
        Intrinsics.checkNotNullParameter(defaultStateCode, "defaultStateCode");
        Intrinsics.checkNotNullParameter(_stateCodes, "_stateCodes");
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        this._stateCode = _stateCode;
        this.defaultStateCode = defaultStateCode;
        this._plateNumber = str;
        this._expirationDate = date;
        this._stateCodes = _stateCodes;
        this.attachment = attachment;
        this.title = str2;
        this.isAssignment = z;
        this.isTech = z2;
        this.isCheckListItem = z3;
        this.isCarwiseEnabled = z4;
        getLiveViewState().setValue(initializeViewState());
        this.licenseFilters = WorkfileInputFiltersKt.createLicensePlateInputFilters();
    }

    public /* synthetic */ WorkfileLicensePlatePhotoDetailViewModel(String str, String str2, String str3, Date date, List list, WorkfileAttachmentViewModel workfileAttachmentViewModel, String str4, boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, date, list, workfileAttachmentViewModel, str4, (i & 128) != 0 ? false : z, (i & 256) != 0 ? false : z2, (i & 512) != 0 ? false : z3, (i & 1024) != 0 ? false : z4);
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

    public final InputFilter[] getLicenseFilters() {
        return this.licenseFilters;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public void trackDirtyStateAnalytics() {
        if (stateCodeChanged()) {
            getAnalyticsService().mo11315track(PhotoLicenseStateChanged.INSTANCE);
        }
        if (plateNumberChanged()) {
            getAnalyticsService().mo11315track(PhotoLicensePlateChanged.INSTANCE);
        }
        if (expirationDateChanged()) {
            getAnalyticsService().mo11315track(PhotoLicensePlateExpirationChanged.INSTANCE);
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public boolean isDirty() {
        LocalDate expirationDate;
        if (stateCodeChanged()) {
            return true;
        }
        String str = this._plateNumber;
        WorkfileLicensePlatePhotoDetailViewState value = getState().getValue();
        Date date = null;
        if (!Intrinsics.areEqual(str, value != null ? value.getPlateNumber() : null)) {
            return true;
        }
        Date date2 = this._expirationDate;
        WorkfileLicensePlatePhotoDetailViewState value2 = getState().getValue();
        if (value2 != null && (expirationDate = value2.getExpirationDate()) != null) {
            date = DateExtensionsKt.toDate(expirationDate);
        }
        return !Intrinsics.areEqual(date2, date);
    }

    private final boolean stateCodeChanged() {
        WorkfileLicensePlatePhotoDetailViewState value = getState().getValue();
        return !Intrinsics.areEqual(value != null ? value.getStateCode() : null, this._stateCode);
    }

    private final boolean plateNumberChanged() {
        WorkfileLicensePlatePhotoDetailViewState value = getState().getValue();
        return !Intrinsics.areEqual(value != null ? value.getPlateNumber() : null, this._plateNumber);
    }

    private final boolean expirationDateChanged() {
        LocalDate expirationDate;
        WorkfileLicensePlatePhotoDetailViewState value = getState().getValue();
        return !Intrinsics.areEqual((value == null || (expirationDate = value.getExpirationDate()) == null) ? null : DateExtensionsKt.toDate(expirationDate), this._expirationDate);
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public WorkfileLicensePlatePhotoDetailViewState initializeViewState() {
        String upperCase;
        String str = this._stateCode;
        String str2 = this._plateNumber;
        if (str2 != null) {
            upperCase = str2.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = null;
        }
        Date date = this._expirationDate;
        return new WorkfileLicensePlatePhotoDetailViewState(str, upperCase, date != null ? DateExtensionsKt.toLocalDate(date) : null, this._stateCodes, new WorkfilePhotoDetailSharingViewState(canShareWithCustomer(), canShareWithInsurance(), getAttachment().getIsVisibleCustomer(), getAttachment().getIsSentExternally(), !getIsTech()), !getIsTech(), getAttachment().getGuid(), getAttachment().getIsPrimary());
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public void syncViewStateToWorkfile(IWorkfileBusinessLogic workfileBusinessLogic) {
        Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
        WorkFileModel value = workfileBusinessLogic.getWorkfileState().getValue();
        Vehicle vehicleCopy = WorkfileModelKt.copy(value != null ? value.getVehicleInfo() : null);
        if (vehicleCopy == null) {
            return;
        }
        WorkfileLicensePlatePhotoDetailViewState value2 = getState().getValue();
        if (value2 != null) {
            LocalDate expirationDate = value2.getExpirationDate();
            vehicleCopy.licensePlateExpirationDate = expirationDate != null ? DateExtensionsKt.toDate(expirationDate) : null;
            vehicleCopy.licensePlateNumber = StringExtensionsKt.nullIfBlank(value2.getPlateNumber());
            if (stateCodeChanged()) {
                vehicleCopy.licensePlateStateCode = value2.getStateCode();
            } else if (isDirty() && vehicleCopy.licensePlateStateCode == null) {
                vehicleCopy.licensePlateStateCode = this.defaultStateCode;
            }
            IWorkfileBusinessLogic.updateVehicleInfo$default(workfileBusinessLogic, vehicleCopy, false, 2, null);
        }
        super.syncViewStateToWorkfile(workfileBusinessLogic);
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public WorkfileLicensePlatePhotoDetailViewState updateAttachment(WorkfileAttachmentViewModel attachment) {
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        WorkfileLicensePlatePhotoDetailViewState value = getState().getValue();
        WorkfileLicensePlatePhotoDetailViewState workfileLicensePlatePhotoDetailViewStateUpdateState = updateState(value != null ? WorkfileLicensePlatePhotoDetailViewState.copy$default(value, null, null, null, null, null, false, attachment.getGuid(), null, 191, null) : null);
        Intrinsics.checkNotNull(workfileLicensePlatePhotoDetailViewStateUpdateState);
        return workfileLicensePlatePhotoDetailViewStateUpdateState;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.license.IPhotoDetailCommandHandler
    public void onIsPrimaryPhotoChanged(Boolean isPrimary) {
        WorkfileLicensePlatePhotoDetailViewState value = getState().getValue();
        if (Intrinsics.areEqual(isPrimary, value != null ? value.isPrimaryPhoto() : null)) {
            return;
        }
        updateState(value != null ? WorkfileLicensePlatePhotoDetailViewState.copy$default(value, null, null, null, null, null, false, null, isPrimary, 127, null) : null);
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.license.IPhotoDetailCommandHandler
    public void onShareWithCustomerChanged(boolean shareWithCustomer) {
        WorkfilePhotoDetailSharingViewState photoSharingState;
        WorkfileLicensePlatePhotoDetailViewState value = getState().getValue();
        if (value == null || (photoSharingState = value.getPhotoSharingState()) == null || shareWithCustomer != photoSharingState.isVisibleCustomer()) {
            updateState(value != null ? WorkfileLicensePlatePhotoDetailViewState.copy$default(value, null, null, null, null, WorkfilePhotoDetailSharingViewState.copy$default(value.getPhotoSharingState(), false, false, shareWithCustomer, false, false, 27, null), false, null, null, 239, null) : null);
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.license.IPhotoDetailCommandHandler
    public void onShareWithInsuranceChanged(boolean shareWithInsurance) {
        WorkfilePhotoDetailSharingViewState photoSharingState;
        WorkfileLicensePlatePhotoDetailViewState value = getState().getValue();
        if (value == null || (photoSharingState = value.getPhotoSharingState()) == null || shareWithInsurance != photoSharingState.isSentExternally()) {
            updateState(value != null ? WorkfileLicensePlatePhotoDetailViewState.copy$default(value, null, null, null, null, WorkfilePhotoDetailSharingViewState.copy$default(value.getPhotoSharingState(), false, false, false, shareWithInsurance, false, 23, null), false, null, null, 239, null) : null);
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.license.ILicensePlateUIActionHandler
    public void onStateCodeChanged(String stateCode) {
        Intrinsics.checkNotNullParameter(stateCode, "stateCode");
        WorkfileLicensePlatePhotoDetailViewState value = getState().getValue();
        if (Intrinsics.areEqual(stateCode, value != null ? value.getStateCode() : null)) {
            return;
        }
        updateState(value != null ? WorkfileLicensePlatePhotoDetailViewState.copy$default(value, stateCode, null, null, null, null, false, null, null, 254, null) : null);
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.license.ILicensePlateUIActionHandler
    public void onPlateNumberChanged(String plateNumber) {
        WorkfileLicensePlatePhotoDetailViewState value = getState().getValue();
        if (Intrinsics.areEqual(plateNumber, value != null ? value.getPlateNumber() : null)) {
            return;
        }
        updateState(value != null ? WorkfileLicensePlatePhotoDetailViewState.copy$default(value, null, plateNumber, null, null, null, false, null, null, 253, null) : null);
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.license.ILicensePlateUIActionHandler
    public void onExpirationDateChanged(LocalDate expirationDate) {
        WorkfileLicensePlatePhotoDetailViewState value = getState().getValue();
        if (Intrinsics.areEqual(expirationDate, value != null ? value.getExpirationDate() : null)) {
            return;
        }
        updateState(value != null ? WorkfileLicensePlatePhotoDetailViewState.copy$default(value, null, null, expirationDate, null, null, false, null, null, 251, null) : null);
    }
}
