package com.cccis.cccone.views.workFile.areas.photos.viewModels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.camera.fusionai.FusionAIUtil;
import com.cccis.cccone.app.databinding.SingleLiveEvent;
import com.cccis.cccone.businessLogic.WorkfileBusinessLogic;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.views.workFile.areas.photos.AddPhotosFromLibrary;
import com.cccis.cccone.views.workFile.areas.photos.Launch360FastPhoto;
import com.cccis.cccone.views.workFile.areas.photos.LaunchCamera;
import com.cccis.cccone.views.workFile.areas.photos.ViewEvent;
import com.cccis.cccone.views.workFile.areas.photos.ViewPhoto;
import com.cccis.cccone.views.workFile.areas.photos.analytics.LaunchedFromPhotoTabAddButton;
import com.cccis.cccone.views.workFile.areas.photos.analytics.LaunchedFromPhotoTabAddFromLibrary;
import com.cccis.cccone.views.workFile.areas.photos.analytics.LaunchedFromPhotoTabPlaceholder;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoEnter;
import com.cccis.cccone.views.workFile.models.PhotoSharingChange;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.models.WorkfilePhotosModel;
import com.cccis.framework.camera.ui.thumbnails.CameraThumbnailsViewModelKt;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.android.tools.ResourceResolver;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.base.BindableViewModel;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotosTabViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001DB7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020!J\u000e\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020(J\u0006\u0010)\u001a\u00020!J\u0006\u0010*\u001a\u00020!J\b\u0010+\u001a\u00020!H\u0002J\b\u0010,\u001a\u00020!H\u0002J\u0010\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020/H\u0002J(\u00100\u001a\u0002012\n\b\u0002\u00102\u001a\u0004\u0018\u00010$2\b\b\u0002\u00103\u001a\u00020\u001a2\b\b\u0002\u00104\u001a\u00020\u001aH\u0002J\b\u00105\u001a\u00020$H\u0002J\t\u00106\u001a\u00020\u0003HÂ\u0003J\t\u00107\u001a\u00020\u0005HÂ\u0003J\t\u00108\u001a\u00020\u0007HÂ\u0003J\t\u00109\u001a\u00020\tHÂ\u0003J\t\u0010:\u001a\u00020\u000bHÂ\u0003J\t\u0010;\u001a\u00020\rHÂ\u0003JE\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0014\u0010=\u001a\u00020\u001a2\b\u0010>\u001a\u0004\u0018\u00010?HÖ\u0083\u0004J\n\u0010@\u001a\u00020AHÖ\u0081\u0004J\n\u0010B\u001a\u00020CHÖ\u0081\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006E"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/WorkfilePhotosTabViewModel;", "Lcom/cccis/framework/ui/android/base/BindableViewModel;", "initialState", "Lcom/cccis/cccone/views/workFile/models/WorkfilePhotosModel;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "<init>", "(Lcom/cccis/cccone/views/workFile/models/WorkfilePhotosModel;Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;)V", RemoteConfigConstants.ResponseFieldKey.STATE, "Landroidx/lifecycle/LiveData;", "getState", "()Landroidx/lifecycle/LiveData;", "events", "Lcom/cccis/cccone/views/workFile/areas/photos/ViewEvent;", "getEvents", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/WorkfileBusinessLogic;", "shouldStart360PhotoIntro", "", "getShouldStart360PhotoIntro", "()Z", "currentState", "getCurrentState", "()Lcom/cccis/cccone/views/workFile/models/WorkfilePhotosModel;", "refreshState", "", "onPhotoThumbnailClicked", "thumbnail", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoThumbnailViewModel;", "onAddPhotoClicked", "onSharingTypeChanged", "selectedSharingType", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "onSelectFromLibraryClicked", "goToFastPhoto", "start360PhotoCapture", "start360PhotoIntro", "shouldScrollToBottom", "source", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/ImageSource;", "createLaunchCameraEvent", "Lcom/cccis/cccone/views/workFile/areas/photos/LaunchCamera;", "thumbnailModel", "isMultiShot", "scrollToBottom", "createAdditionalPhotoThumbnailModel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "", "hashCode", "", "toString", "", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class WorkfilePhotosTabViewModel extends BindableViewModel {
    public static final int $stable = 8;
    private final IAnalyticsService analyticsService;
    private final IClientFeatureService clientFeatureService;
    private final LiveData<ViewEvent> events;
    private final WorkfilePhotosModel initialState;
    private final LiveData<WorkfilePhotosModel> state;
    private final UserSettingsService userSettingsService;
    private final WorkFile workfile;
    private final WorkfileBusinessLogic workfileBusinessLogic;
    private final IWorkfileRepository workfileRepository;

    /* JADX INFO: compiled from: WorkfilePhotosTabViewModel.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ImageSource.values().length];
            try {
                iArr[ImageSource.Additional.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ImageSource.Vehicle.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ImageSource.Damage.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ImageSource.Exterior.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final WorkfilePhotosModel getInitialState() {
        return this.initialState;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final WorkFile getWorkfile() {
        return this.workfile;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final UserSettingsService getUserSettingsService() {
        return this.userSettingsService;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    private final IAnalyticsService getAnalyticsService() {
        return this.analyticsService;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    private final IClientFeatureService getClientFeatureService() {
        return this.clientFeatureService;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    private final IWorkfileRepository getWorkfileRepository() {
        return this.workfileRepository;
    }

    public static /* synthetic */ WorkfilePhotosTabViewModel copy$default(WorkfilePhotosTabViewModel workfilePhotosTabViewModel, WorkfilePhotosModel workfilePhotosModel, WorkFile workFile, UserSettingsService userSettingsService, IAnalyticsService iAnalyticsService, IClientFeatureService iClientFeatureService, IWorkfileRepository iWorkfileRepository, int i, Object obj) {
        if ((i & 1) != 0) {
            workfilePhotosModel = workfilePhotosTabViewModel.initialState;
        }
        if ((i & 2) != 0) {
            workFile = workfilePhotosTabViewModel.workfile;
        }
        if ((i & 4) != 0) {
            userSettingsService = workfilePhotosTabViewModel.userSettingsService;
        }
        if ((i & 8) != 0) {
            iAnalyticsService = workfilePhotosTabViewModel.analyticsService;
        }
        if ((i & 16) != 0) {
            iClientFeatureService = workfilePhotosTabViewModel.clientFeatureService;
        }
        if ((i & 32) != 0) {
            iWorkfileRepository = workfilePhotosTabViewModel.workfileRepository;
        }
        IClientFeatureService iClientFeatureService2 = iClientFeatureService;
        IWorkfileRepository iWorkfileRepository2 = iWorkfileRepository;
        return workfilePhotosTabViewModel.copy(workfilePhotosModel, workFile, userSettingsService, iAnalyticsService, iClientFeatureService2, iWorkfileRepository2);
    }

    public final WorkfilePhotosTabViewModel copy(WorkfilePhotosModel initialState, WorkFile workfile, UserSettingsService userSettingsService, IAnalyticsService analyticsService, IClientFeatureService clientFeatureService, IWorkfileRepository workfileRepository) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
        return new WorkfilePhotosTabViewModel(initialState, workfile, userSettingsService, analyticsService, clientFeatureService, workfileRepository);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WorkfilePhotosTabViewModel)) {
            return false;
        }
        WorkfilePhotosTabViewModel workfilePhotosTabViewModel = (WorkfilePhotosTabViewModel) other;
        return Intrinsics.areEqual(this.initialState, workfilePhotosTabViewModel.initialState) && Intrinsics.areEqual(this.workfile, workfilePhotosTabViewModel.workfile) && Intrinsics.areEqual(this.userSettingsService, workfilePhotosTabViewModel.userSettingsService) && Intrinsics.areEqual(this.analyticsService, workfilePhotosTabViewModel.analyticsService) && Intrinsics.areEqual(this.clientFeatureService, workfilePhotosTabViewModel.clientFeatureService) && Intrinsics.areEqual(this.workfileRepository, workfilePhotosTabViewModel.workfileRepository);
    }

    public int hashCode() {
        return (((((((((this.initialState.hashCode() * 31) + this.workfile.hashCode()) * 31) + this.userSettingsService.hashCode()) * 31) + this.analyticsService.hashCode()) * 31) + this.clientFeatureService.hashCode()) * 31) + this.workfileRepository.hashCode();
    }

    public String toString() {
        return "WorkfilePhotosTabViewModel(initialState=" + this.initialState + ", workfile=" + this.workfile + ", userSettingsService=" + this.userSettingsService + ", analyticsService=" + this.analyticsService + ", clientFeatureService=" + this.clientFeatureService + ", workfileRepository=" + this.workfileRepository + ")";
    }

    public WorkfilePhotosTabViewModel(WorkfilePhotosModel initialState, WorkFile workfile, UserSettingsService userSettingsService, IAnalyticsService analyticsService, IClientFeatureService clientFeatureService, IWorkfileRepository workfileRepository) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        Intrinsics.checkNotNullParameter(workfile, "workfile");
        Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
        Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
        this.initialState = initialState;
        this.workfile = workfile;
        this.userSettingsService = userSettingsService;
        this.analyticsService = analyticsService;
        this.clientFeatureService = clientFeatureService;
        this.workfileRepository = workfileRepository;
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.setValue(initialState);
        MediatorLiveData mediatorLiveData2 = mediatorLiveData;
        this.state = mediatorLiveData2;
        this.events = new SingleLiveEvent();
        WorkfileBusinessLogic workfileBusinessLogic = new WorkfileBusinessLogic(workfile, workfileRepository);
        this.workfileBusinessLogic = workfileBusinessLogic;
        Intrinsics.checkNotNull(mediatorLiveData2, "null cannot be cast to non-null type androidx.lifecycle.MediatorLiveData<com.cccis.cccone.views.workFile.models.WorkfilePhotosModel>");
        mediatorLiveData2.addSource(workfileBusinessLogic.getWorkfileState(), new WorkfilePhotosTabViewModelKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.photos.viewModels.WorkfilePhotosTabViewModel$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfilePhotosTabViewModel._init_$lambda$0(this.f$0, (WorkFileModel) obj);
            }
        }));
    }

    public final LiveData<WorkfilePhotosModel> getState() {
        return this.state;
    }

    public final LiveData<ViewEvent> getEvents() {
        return this.events;
    }

    private final boolean getShouldStart360PhotoIntro() {
        return ((Number) this.userSettingsService.getSetting(SettingKeys.User.times360PhotoCaptureIntroShown, 0)).intValue() < 5;
    }

    private final WorkfilePhotosModel getCurrentState() {
        WorkfilePhotosModel value = this.state.getValue();
        if (value != null) {
            return value;
        }
        throw new IllegalStateException("Photos current state is null");
    }

    static final Unit _init_$lambda$0(WorkfilePhotosTabViewModel workfilePhotosTabViewModel, WorkFileModel workFileModel) {
        if (workFileModel != null) {
            workfilePhotosTabViewModel.refreshState();
        }
        return Unit.INSTANCE;
    }

    public final void refreshState() {
        WorkFileModel value = this.workfileBusinessLogic.getWorkfileState().getValue();
        if (value != null) {
            MutableLiveData mutableLiveDataAsMutable = CameraThumbnailsViewModelKt.asMutable(this.state);
            PhotoSharingViewType sharingViewType = getCurrentState().getSharingViewType();
            mutableLiveDataAsMutable.setValue(new WorkfilePhotosModel(value, getCurrentState().isEditable(), getCurrentState().isCarwiseEnabled(), getCurrentState().isCommunicating(), sharingViewType, getCurrentState().getHasChecklistFeature(), getCurrentState().getResources(), FusionAIUtil.isFusionAIPhotoFeatureEnabled(this.clientFeatureService)));
        }
    }

    public final void onPhotoThumbnailClicked(PhotoThumbnailViewModel thumbnail) {
        String guid;
        Intrinsics.checkNotNullParameter(thumbnail, "thumbnail");
        if (thumbnail.getSharingEditMode()) {
            if (!thumbnail.isImageResourceDisplayed() || (guid = thumbnail.getGuid()) == null) {
                return;
            }
            this.workfileBusinessLogic.updateSharingOnAttachment(guid, new PhotoSharingChange(PhotoSharingTypeKt.toSharingType(getCurrentState().getSharingViewType()), !thumbnail.getSharingTypeEnabled()));
            return;
        }
        boolean canCaptureNewPhoto = thumbnail.getCanCaptureNewPhoto();
        LiveData<ViewEvent> liveData = this.events;
        if (canCaptureNewPhoto) {
            WorkfilePhotosTabViewModelKt.trigger(liveData, createLaunchCameraEvent(thumbnail, FusionAIUtil.isFusionAIPhotoFeatureEnabled(this.clientFeatureService), shouldScrollToBottom(thumbnail.getType().toImageSource())));
            this.analyticsService.mo11316track(LaunchedFromPhotoTabPlaceholder.INSTANCE);
        } else {
            WorkfilePhotosTabViewModelKt.trigger(liveData, new ViewPhoto(thumbnail));
        }
    }

    public final void onAddPhotoClicked() {
        WorkfilePhotosTabViewModelKt.trigger(this.events, createLaunchCameraEvent$default(this, null, false, false, 7, null));
        this.analyticsService.mo11316track(LaunchedFromPhotoTabAddButton.INSTANCE);
    }

    public final void onSharingTypeChanged(PhotoSharingViewType selectedSharingType) {
        Intrinsics.checkNotNullParameter(selectedSharingType, "selectedSharingType");
        WorkfilePhotosModel value = this.state.getValue();
        if (value != null) {
            CameraThumbnailsViewModelKt.asMutable(this.state).setValue(WorkfilePhotosModel.copy$default(value, null, false, false, false, selectedSharingType, false, null, false, 239, null));
            refreshState();
        }
    }

    public final void onSelectFromLibraryClicked() {
        WorkfilePhotosTabViewModelKt.trigger(this.events, new AddPhotosFromLibrary(true));
        this.analyticsService.mo11316track(LaunchedFromPhotoTabAddFromLibrary.INSTANCE);
    }

    public final void goToFastPhoto() {
        if (getShouldStart360PhotoIntro()) {
            start360PhotoIntro();
        } else {
            start360PhotoCapture();
        }
        this.analyticsService.mo11316track(FastPhotoEnter.INSTANCE);
    }

    private final void start360PhotoCapture() {
        WorkfilePhotosTabViewModelKt.trigger(this.events, new Launch360FastPhoto(false, 1, null));
    }

    private final void start360PhotoIntro() {
        WorkfilePhotosTabViewModelKt.trigger(this.events, new Launch360FastPhoto(true));
    }

    private final boolean shouldScrollToBottom(ImageSource source) {
        int i = WhenMappings.$EnumSwitchMapping$0[source.ordinal()];
        if (i == 1) {
            return true;
        }
        if (i == 2 || i == 3 || i == 4) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    static /* synthetic */ LaunchCamera createLaunchCameraEvent$default(WorkfilePhotosTabViewModel workfilePhotosTabViewModel, PhotoThumbnailViewModel photoThumbnailViewModel, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            photoThumbnailViewModel = null;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        return workfilePhotosTabViewModel.createLaunchCameraEvent(photoThumbnailViewModel, z, z2);
    }

    private final LaunchCamera createLaunchCameraEvent(PhotoThumbnailViewModel thumbnailModel, boolean isMultiShot, boolean scrollToBottom) {
        if (thumbnailModel == null) {
            thumbnailModel = createAdditionalPhotoThumbnailModel();
        }
        return new LaunchCamera(thumbnailModel, isMultiShot, scrollToBottom);
    }

    private final PhotoThumbnailViewModel createAdditionalPhotoThumbnailModel() {
        return PhotoThumbnailViewModel.Companion.create$default(PhotoThumbnailViewModel.INSTANCE, new PhotoThumbnailType.Additional(null, 1, null), false, PhotoSharingType.All.INSTANCE, null, 0, false, 50, null);
    }

    /* JADX INFO: compiled from: WorkfilePhotosTabViewModel.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001d"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/WorkfilePhotosTabViewModel$Factory;", "", "isEditable", "", "isCarwiseEnabled", "isCommunicating", "resources", "Lcom/cccis/framework/core/android/tools/ResourceResolver;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "<init>", "(ZZZLcom/cccis/framework/core/android/tools/ResourceResolver;Lcom/cccis/cccone/app/AppViewModel;Lcom/cccis/framework/core/android/configuration/UserSettingsService;Lcom/cccis/framework/core/common/analytics/IAnalyticsService;Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;)V", "hasChecklistFeature", "getHasChecklistFeature", "()Z", "create", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/WorkfilePhotosTabViewModel;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "sharingType", "Lcom/cccis/cccone/views/workFile/areas/photos/viewModels/PhotoSharingViewType;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Factory {
        public static final int $stable = 8;
        private final IAnalyticsService analyticsService;
        private final AppViewModel appViewModel;
        private final IClientFeatureService clientFeatureService;
        private final boolean isCarwiseEnabled;
        private final boolean isCommunicating;
        private final boolean isEditable;
        private final ResourceResolver resources;
        private final UserSettingsService userSettingsService;
        private final IWorkfileRepository workfileRepository;

        public Factory(boolean z, boolean z2, boolean z3, ResourceResolver resources, AppViewModel appViewModel, UserSettingsService userSettingsService, IAnalyticsService analyticsService, IClientFeatureService clientFeatureService, IWorkfileRepository workfileRepository) {
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(userSettingsService, "userSettingsService");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(clientFeatureService, "clientFeatureService");
            Intrinsics.checkNotNullParameter(workfileRepository, "workfileRepository");
            this.isEditable = z;
            this.isCarwiseEnabled = z2;
            this.isCommunicating = z3;
            this.resources = resources;
            this.appViewModel = appViewModel;
            this.userSettingsService = userSettingsService;
            this.analyticsService = analyticsService;
            this.clientFeatureService = clientFeatureService;
            this.workfileRepository = workfileRepository;
        }

        private final boolean getHasChecklistFeature() {
            return this.appViewModel.hasChecklistFeature();
        }

        public final WorkfilePhotosTabViewModel create(WorkFile workfile, PhotoSharingViewType sharingType) {
            Intrinsics.checkNotNullParameter(workfile, "workfile");
            Intrinsics.checkNotNullParameter(sharingType, "sharingType");
            IWorkfileRepository iWorkfileRepository = this.workfileRepository;
            return new WorkfilePhotosTabViewModel(new WorkfilePhotosModel(WorkFileModel.INSTANCE.fromWorkfile(workfile), this.isEditable, this.isCarwiseEnabled, this.isCommunicating, sharingType, getHasChecklistFeature(), this.resources, FusionAIUtil.isFusionAIPhotoFeatureEnabled(this.clientFeatureService)), workfile, this.userSettingsService, this.analyticsService, this.clientFeatureService, iWorkfileRepository);
        }

        public final WorkfilePhotosTabViewModel create(WorkFile workfile) {
            Intrinsics.checkNotNullParameter(workfile, "workfile");
            return create(workfile, PhotoSharingType.All.INSTANCE);
        }
    }
}
