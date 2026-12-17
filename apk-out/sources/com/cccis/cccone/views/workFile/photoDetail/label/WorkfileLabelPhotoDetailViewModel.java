package com.cccis.cccone.views.workFile.photoDetail.label;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.InputFilter;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.WorkfileInputFiltersKt;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoNamedChanged;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfilePhotoDetailSharingViewState;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfileAttachmentViewModel;
import io.ktor.http.LinkHeader;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfileLabelPhotoDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001<BA\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010%\u001a\u00020\u0005H\u0016J\b\u0010&\u001a\u00020\u0002H\u0016J\u0012\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010*\u001a\u00020(H\u0016J\u0010\u0010+\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0017\u0010,\u001a\u00020(2\b\u0010-\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u00020(2\u0006\u00100\u001a\u00020\u0005H\u0016J\u0010\u00101\u001a\u00020(2\u0006\u00102\u001a\u00020\u0005H\u0016J\u0010\u00103\u001a\u0002042\u0006\u00105\u001a\u000204H\u0014J\u0006\u00106\u001a\u000207J\u0016\u00108\u001a\u00020(2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u000207R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\n\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0014R\u0014\u0010\u000b\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0014R\u0014\u0010\f\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0014R\u0014\u0010\r\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0014R\u0017\u0010\u0015\u001a\u00020\u0016¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001b\u001a\u00020\u0005¢\u0006\u000e\n\u0000\u0012\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001b\u0010\u0014R'\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b#\u0010$\u0012\u0004\b \u0010\u0018\u001a\u0004\b!\u0010\"¨\u0006="}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/label/WorkfileLabelPhotoDetailViewModel;", "Lcom/cccis/cccone/views/workFile/photoDetail/viewModel/WorkfilePhotoDetailViewModel;", "Lcom/cccis/cccone/views/workFile/photoDetail/label/WorkfileLabelPhotoDetailViewState;", "Lcom/cccis/cccone/views/workFile/photoDetail/label/IWorkfilePhotoDetailLabelCommandHandler;", "_isEditable", "", "attachment", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;", LinkHeader.Parameters.Title, "", "isAssignment", "isTech", "isCheckListItem", "isCarwiseEnabled", "<init>", "(ZLcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;Ljava/lang/String;ZZZZ)V", "getAttachment", "()Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;", "getTitle", "()Ljava/lang/String;", "()Z", "analytics", "Lcom/cccis/cccone/views/workFile/photoDetail/label/WorkfileLabelPhotoDetailViewModel$Analytics;", "getAnalytics$annotations", "()V", "getAnalytics", "()Lcom/cccis/cccone/views/workFile/photoDetail/label/WorkfileLabelPhotoDetailViewModel$Analytics;", "isEditable", "isEditable$annotations", "labelFilters", "", "Landroid/text/InputFilter;", "getLabelFilters$annotations", "getLabelFilters", "()[Landroid/text/InputFilter;", "labelFilters$delegate", "Lkotlin/Lazy;", "isDirty", "initializeViewState", "onPhotoLabelChanged", "", "label", "trackDirtyStateAnalytics", "updateAttachment", "onIsPrimaryPhotoChanged", "isPrimary", "(Ljava/lang/Boolean;)V", "onShareWithCustomerChanged", "shareWithCustomer", "onShareWithInsuranceChanged", "shareWithInsurance", "syncToModel", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "workfileAttachment", "describeContents", "", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "Analytics", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileLabelPhotoDetailViewModel extends WorkfilePhotoDetailViewModel<WorkfileLabelPhotoDetailViewState> implements IWorkfilePhotoDetailLabelCommandHandler {
    private final boolean _isEditable;
    private final Analytics analytics;
    private final WorkfileAttachmentViewModel attachment;
    private final boolean isAssignment;
    private final boolean isCarwiseEnabled;
    private final boolean isCheckListItem;
    private final boolean isEditable;
    private final boolean isTech;

    /* JADX INFO: renamed from: labelFilters$delegate, reason: from kotlin metadata */
    private final Lazy labelFilters;
    private final String title;
    public static final Parcelable.Creator<WorkfileLabelPhotoDetailViewModel> CREATOR = new Creator();
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WorkfileLabelPhotoDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<WorkfileLabelPhotoDetailViewModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkfileLabelPhotoDetailViewModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            boolean z = true;
            if (parcel.readInt() == 0) {
                z = false;
            }
            WorkfileAttachmentViewModel workfileAttachmentViewModelCreateFromParcel = WorkfileAttachmentViewModel.CREATOR.createFromParcel(parcel);
            boolean z2 = false;
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z2 = true;
            }
            if (parcel.readInt() != 0) {
                z2 = z;
            }
            if (parcel.readInt() != 0) {
                z2 = z;
            }
            if (parcel.readInt() != 0) {
                z2 = z;
            }
            return new WorkfileLabelPhotoDetailViewModel(z, workfileAttachmentViewModelCreateFromParcel, string, z2, z2, z2, z2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final WorkfileLabelPhotoDetailViewModel[] newArray(int i) {
            return new WorkfileLabelPhotoDetailViewModel[i];
        }
    }

    public static /* synthetic */ void getAnalytics$annotations() {
    }

    public static /* synthetic */ void getLabelFilters$annotations() {
    }

    public static /* synthetic */ void isEditable$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this._isEditable ? 1 : 0);
        this.attachment.writeToParcel(dest, flags);
        dest.writeString(this.title);
        dest.writeInt(this.isAssignment ? 1 : 0);
        dest.writeInt(this.isTech ? 1 : 0);
        dest.writeInt(this.isCheckListItem ? 1 : 0);
        dest.writeInt(this.isCarwiseEnabled ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileLabelPhotoDetailViewModel(boolean z, WorkfileAttachmentViewModel attachment, String str, boolean z2, boolean z3, boolean z4, boolean z5) {
        super(attachment, str, z2, z3, z4, z5);
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        this._isEditable = z;
        this.attachment = attachment;
        this.title = str;
        this.isAssignment = z2;
        this.isTech = z3;
        this.isCheckListItem = z4;
        this.isCarwiseEnabled = z5;
        boolean z6 = false;
        this.analytics = new Analytics(z6, 1, null);
        if (z && !getIsTech() && !getIsCheckListItem()) {
            z6 = true;
        }
        this.isEditable = z6;
        this.labelFilters = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.photoDetail.label.WorkfileLabelPhotoDetailViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfileLabelPhotoDetailViewModel.labelFilters_delegate$lambda$0(this.f$0);
            }
        });
        getLiveViewState().setValue(initializeViewState());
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

    /* JADX INFO: compiled from: WorkfileLabelPhotoDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/label/WorkfileLabelPhotoDetailViewModel$Analytics;", "", "didRetake", "", "<init>", "(Z)V", "getDidRetake", "()Z", "setDidRetake", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Analytics {
        public static final int $stable = 8;
        private boolean didRetake;

        public Analytics() {
            this(false, 1, null);
        }

        public Analytics(boolean z) {
            this.didRetake = z;
        }

        public /* synthetic */ Analytics(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? false : z);
        }

        public final boolean getDidRetake() {
            return this.didRetake;
        }

        public final void setDidRetake(boolean z) {
            this.didRetake = z;
        }
    }

    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* JADX INFO: renamed from: isEditable, reason: from getter */
    public final boolean getIsEditable() {
        return this.isEditable;
    }

    public final InputFilter[] getLabelFilters() {
        return (InputFilter[]) this.labelFilters.getValue();
    }

    static final InputFilter[] labelFilters_delegate$lambda$0(WorkfileLabelPhotoDetailViewModel workfileLabelPhotoDetailViewModel) {
        return workfileLabelPhotoDetailViewModel.isEditable ? WorkfileInputFiltersKt.createPhotoLabelInputFilters() : new InputFilter[0];
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public boolean isDirty() {
        String label = getAttachment().getLabel();
        WorkfileLabelPhotoDetailViewState value = getState().getValue();
        return !Intrinsics.areEqual(label, value != null ? value.getLabel() : null);
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public WorkfileLabelPhotoDetailViewState initializeViewState() {
        return new WorkfileLabelPhotoDetailViewState(getAttachment().getLabel(), this.isEditable, new WorkfilePhotoDetailSharingViewState(canShareWithCustomer(), canShareWithInsurance(), getAttachment().getIsVisibleCustomer(), getAttachment().getIsSentExternally(), !getIsTech()), getAttachment().getGuid(), getAttachment().getIsPrimary());
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.label.IWorkfilePhotoDetailLabelCommandHandler
    public void onPhotoLabelChanged(String label) {
        WorkfileLabelPhotoDetailViewState value = getState().getValue();
        if (Intrinsics.areEqual(label, value != null ? value.getLabel() : null)) {
            return;
        }
        updateState(value != null ? WorkfileLabelPhotoDetailViewState.copy$default(value, label, false, null, null, null, 30, null) : null);
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public void trackDirtyStateAnalytics() {
        if (isDirty()) {
            getAnalyticsService().mo11316track(new PhotoNamedChanged(this.analytics.getDidRetake() ? "Retake" : "Edit"));
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    public WorkfileLabelPhotoDetailViewState updateAttachment(WorkfileAttachmentViewModel attachment) {
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        WorkfileLabelPhotoDetailViewState value = getState().getValue();
        if (Intrinsics.areEqual(attachment.getGuid(), value != null ? value.getAttachmentGuid() : null)) {
            return value;
        }
        WorkfileLabelPhotoDetailViewState workfileLabelPhotoDetailViewStateUpdateState = updateState(value != null ? WorkfileLabelPhotoDetailViewState.copy$default(value, null, false, null, attachment.getGuid(), null, 23, null) : null);
        Intrinsics.checkNotNull(workfileLabelPhotoDetailViewStateUpdateState);
        return workfileLabelPhotoDetailViewStateUpdateState;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.license.IPhotoDetailCommandHandler
    public void onIsPrimaryPhotoChanged(Boolean isPrimary) {
        WorkfileLabelPhotoDetailViewState value = getState().getValue();
        if (Intrinsics.areEqual(isPrimary, value != null ? value.isPrimaryPhoto() : null)) {
            return;
        }
        updateState(value != null ? WorkfileLabelPhotoDetailViewState.copy$default(value, null, false, null, null, isPrimary, 15, null) : null);
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.license.IPhotoDetailCommandHandler
    public void onShareWithCustomerChanged(boolean shareWithCustomer) {
        WorkfilePhotoDetailSharingViewState photoSharingState;
        WorkfileLabelPhotoDetailViewState value = getState().getValue();
        if (value == null || (photoSharingState = value.getPhotoSharingState()) == null || shareWithCustomer != photoSharingState.isVisibleCustomer()) {
            updateState(value != null ? WorkfileLabelPhotoDetailViewState.copy$default(value, null, false, WorkfilePhotoDetailSharingViewState.copy$default(value.getPhotoSharingState(), false, false, shareWithCustomer, false, false, 27, null), null, null, 27, null) : null);
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.license.IPhotoDetailCommandHandler
    public void onShareWithInsuranceChanged(boolean shareWithInsurance) {
        WorkfilePhotoDetailSharingViewState photoSharingState;
        WorkfileLabelPhotoDetailViewState value = getState().getValue();
        if (value == null || (photoSharingState = value.getPhotoSharingState()) == null || shareWithInsurance != photoSharingState.isSentExternally()) {
            updateState(value != null ? WorkfileLabelPhotoDetailViewState.copy$default(value, null, false, WorkfilePhotoDetailSharingViewState.copy$default(value.getPhotoSharingState(), false, false, false, shareWithInsurance, false, 23, null), null, null, 27, null) : null);
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel
    protected WorkFileAttachment syncToModel(WorkFileAttachment workfileAttachment) {
        Intrinsics.checkNotNullParameter(workfileAttachment, "workfileAttachment");
        WorkFileAttachment workFileAttachmentSyncToModel = super.syncToModel(workfileAttachment);
        WorkfileLabelPhotoDetailViewState value = getState().getValue();
        workFileAttachmentSyncToModel.label = value != null ? value.getLabel() : null;
        return workFileAttachmentSyncToModel;
    }
}
