package com.cccis.cccone.views.workFile.photoDetail.viewModel;

import android.os.Parcelable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.license.IPhotoDetailCommandHandler;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfileAttachmentViewModel;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfileAttachmentViewModelKt;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import io.ktor.http.LinkHeader;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoDetailViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005BC\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u001c\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u001dJ\u0015\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010)J\u0017\u0010*\u001a\u0004\u0018\u00018\u00002\b\u0010(\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010+J\u0006\u00102\u001a\u00020\u000bJ\u0006\u00103\u001a\u00020\u000bJ\u0006\u00104\u001a\u00020\u000bJ\u0006\u00105\u001a\u00020\u000bJ\u0015\u00106\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00020\u0007H&¢\u0006\u0002\u00107J\b\u00108\u001a\u00020'H&J\b\u00109\u001a\u00020\u000bH&J\u0006\u0010:\u001a\u00020;J\u0010\u0010<\u001a\u00020'2\u0006\u0010=\u001a\u00020>H\u0016J\u0010\u0010?\u001a\u00020;2\u0006\u0010@\u001a\u00020;H\u0014R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0015R\u0014\u0010\f\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0015R\u0014\u0010\r\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0015R\u0014\u0010\u000e\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001fX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0017\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000#8F¢\u0006\u0006\u001a\u0004\b$\u0010%R#\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b-\u0010!R\u0019\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0#8F¢\u0006\u0006\u001a\u0004\b1\u0010%¨\u0006A"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoDetail/viewModel/WorkfilePhotoDetailViewModel;", "T", "Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;", "Landroidx/lifecycle/ViewModel;", "Landroid/os/Parcelable;", "Lcom/cccis/cccone/views/workFile/photoDetail/license/IPhotoDetailCommandHandler;", "attachment", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;", LinkHeader.Parameters.Title, "", "isAssignment", "", "isTech", "isCheckListItem", "isCarwiseEnabled", "<init>", "(Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;Ljava/lang/String;ZZZZ)V", "getAttachment", "()Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;", "getTitle", "()Ljava/lang/String;", "()Z", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalyticsService", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalyticsService", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "initializeViewState", "()Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;", "liveViewState", "Landroidx/lifecycle/MutableLiveData;", "getLiveViewState", "()Landroidx/lifecycle/MutableLiveData;", RemoteConfigConstants.ResponseFieldKey.STATE, "Landroidx/lifecycle/LiveData;", "getState", "()Landroidx/lifecycle/LiveData;", "setState", "", "newState", "(Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;)V", "updateState", "(Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;)Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;", "_attachmentGuid", "get_attachmentGuid", "_attachmentGuid$delegate", "Lkotlin/Lazy;", "attachmentGuid", "getAttachmentGuid", "canShareWithCustomer", "canShareWithInsurance", "isRetakePhotoAllowed", "isDeletePhotoAllowed", "updateAttachment", "(Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfileAttachmentViewModel;)Lcom/cccis/cccone/views/workFile/photoDetail/fuel/WorkfilePhotoDetailViewState;", "trackDirtyStateAnalytics", "isDirty", "convertToModel", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "syncViewStateToWorkfile", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "syncToModel", "workfileAttachment", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class WorkfilePhotoDetailViewModel<T extends WorkfilePhotoDetailViewState> extends ViewModel implements Parcelable, IPhotoDetailCommandHandler {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: _attachmentGuid$delegate, reason: from kotlin metadata */
    private final Lazy _attachmentGuid;

    @Inject
    public IAnalyticsService analyticsService;
    private final WorkfileAttachmentViewModel attachment;
    private final boolean isAssignment;
    private final boolean isCarwiseEnabled;
    private final boolean isCheckListItem;
    private final boolean isTech;
    private final MutableLiveData<T> liveViewState;
    private final String title;

    public abstract T initializeViewState();

    public final boolean isDeletePhotoAllowed() {
        return true;
    }

    public abstract boolean isDirty();

    public abstract void trackDirtyStateAnalytics();

    public abstract T updateAttachment(WorkfileAttachmentViewModel attachment);

    public WorkfilePhotoDetailViewModel(WorkfileAttachmentViewModel attachment, String str, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        this.attachment = attachment;
        this.title = str;
        this.isAssignment = z;
        this.isTech = z2;
        this.isCheckListItem = z3;
        this.isCarwiseEnabled = z4;
        this.liveViewState = new MutableLiveData<>();
        this._attachmentGuid = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WorkfilePhotoDetailViewModel._attachmentGuid_delegate$lambda$0(this.f$0);
            }
        });
    }

    public WorkfileAttachmentViewModel getAttachment() {
        return this.attachment;
    }

    public /* synthetic */ WorkfilePhotoDetailViewModel(WorkfileAttachmentViewModel workfileAttachmentViewModel, String str, boolean z, boolean z2, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(workfileAttachmentViewModel, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? false : z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3, (i & 32) != 0 ? false : z4);
    }

    public String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: isAssignment, reason: from getter */
    public boolean getIsAssignment() {
        return this.isAssignment;
    }

    /* JADX INFO: renamed from: isTech, reason: from getter */
    public boolean getIsTech() {
        return this.isTech;
    }

    /* JADX INFO: renamed from: isCheckListItem, reason: from getter */
    public boolean getIsCheckListItem() {
        return this.isCheckListItem;
    }

    /* JADX INFO: renamed from: isCarwiseEnabled, reason: from getter */
    public boolean getIsCarwiseEnabled() {
        return this.isCarwiseEnabled;
    }

    public final IAnalyticsService getAnalyticsService() {
        IAnalyticsService iAnalyticsService = this.analyticsService;
        if (iAnalyticsService != null) {
            return iAnalyticsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsService");
        return null;
    }

    public final void setAnalyticsService(IAnalyticsService iAnalyticsService) {
        Intrinsics.checkNotNullParameter(iAnalyticsService, "<set-?>");
        this.analyticsService = iAnalyticsService;
    }

    protected final MutableLiveData<T> getLiveViewState() {
        return this.liveViewState;
    }

    public final LiveData<T> getState() {
        return this.liveViewState;
    }

    private final void setState(T newState) {
        T value = this.liveViewState.getValue();
        this.liveViewState.setValue(newState);
        if (Intrinsics.areEqual(value != null ? value.getAttachmentGuid() : null, newState.getAttachmentGuid())) {
            return;
        }
        get_attachmentGuid().setValue(newState.getAttachmentGuid());
    }

    public final T updateState(T newState) {
        if (newState == null) {
            return null;
        }
        setState(newState);
        return newState;
    }

    static final MutableLiveData _attachmentGuid_delegate$lambda$0(WorkfilePhotoDetailViewModel workfilePhotoDetailViewModel) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(workfilePhotoDetailViewModel.getAttachment().getGuid());
        return mutableLiveData;
    }

    private final MutableLiveData<String> get_attachmentGuid() {
        return (MutableLiveData) this._attachmentGuid.getValue();
    }

    public final LiveData<String> getAttachmentGuid() {
        return get_attachmentGuid();
    }

    public final boolean canShareWithCustomer() {
        return getIsCarwiseEnabled() && !getIsTech();
    }

    public final boolean canShareWithInsurance() {
        return getIsAssignment() && !getIsTech();
    }

    public final boolean isRetakePhotoAllowed() {
        return (getIsTech() || getIsCheckListItem()) ? false : true;
    }

    public final WorkFileAttachment convertToModel() {
        return syncToModel(WorkfileAttachmentViewModelKt.toAttachment(getAttachment()));
    }

    public void syncViewStateToWorkfile(IWorkfileBusinessLogic workfileBusinessLogic) {
        Intrinsics.checkNotNullParameter(workfileBusinessLogic, "workfileBusinessLogic");
        workfileBusinessLogic.updateAttachment(convertToModel());
    }

    protected WorkFileAttachment syncToModel(WorkFileAttachment workfileAttachment) {
        Intrinsics.checkNotNullParameter(workfileAttachment, "workfileAttachment");
        T value = getState().getValue();
        if (value != null) {
            workfileAttachment.guid = value.getAttachmentGuid();
            workfileAttachment.isPrimary = value.isPrimaryPhoto();
            workfileAttachment.copySetIsVisibleInsurance(value.getPhotoSharingState().isSentExternally(), workfileAttachment.getOriginalTagType());
            workfileAttachment.copySetIsVisibleCustomer(value.getPhotoSharingState().isVisibleCustomer(), Boolean.valueOf(workfileAttachment.getOriginalIsVisibleCustomer()));
        }
        return workfileAttachment;
    }
}
