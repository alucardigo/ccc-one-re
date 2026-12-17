package com.cccis.cccone.views.workFile.photoViewer.controller;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.clientFeature.IClientFeatureService;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerAdapter;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerItem;
import com.cccis.cccone.views.workFile.areas.common.bottomSheet.BottomSheetPickerView;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBase;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBaseKt;
import com.cccis.cccone.views.workFile.photoDetail.fuel.WorkfilePhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.license.IPhotoLicenseStateHandler;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfileLicensePlatePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoDetail.license.WorkfileLicensePlatePhotoDetailViewState;
import com.cccis.cccone.views.workFile.photoDetail.viewModel.WorkfilePhotoDetailViewModel;
import com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent;
import com.cccis.cccone.views.workFile.photoViewer.presenter.IWorkfilePhotoViewerPresenter;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModel;
import com.cccis.cccone.views.workFile.photoViewer.viewModel.WorkfilePhotoViewerViewModelFactory;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.widget.bottomSheet.CCCBottomSheetDialog;
import com.google.firebase.messaging.Constants;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkfilePhotoViewerActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000µ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001)\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0014J\u0010\u0010/\u001a\u00020,2\u0006\u00100\u001a\u000201H\u0016J\"\u00102\u001a\u00020,2\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u0002042\b\u00106\u001a\u0004\u0018\u000107H\u0015J+\u00108\u001a\u00020,2\u0006\u00103\u001a\u0002042\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u00070:2\u0006\u0010;\u001a\u00020<H\u0016¢\u0006\u0002\u0010=J\u0010\u0010>\u001a\u00020,2\u0006\u0010?\u001a\u00020.H\u0014J\u0010\u0010@\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0014J\u0012\u0010A\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.H\u0002J\u001a\u0010B\u001a\u00020,2\u0006\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u0014\u0010G\u001a\u0004\u0018\u00010F2\b\u0010H\u001a\u0004\u0018\u00010FH\u0016J\b\u0010I\u001a\u00020,H\u0002J\b\u0010J\u001a\u00020,H\u0016J\u0018\u0010K\u001a\u00020,2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020OH\u0016J\u0010\u0010P\u001a\u0002042\u0006\u0010N\u001a\u00020OH\u0002J\u001c\u0010Q\u001a\b\u0012\u0004\u0012\u00020S0R2\f\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00070RH\u0002J\u0018\u0010U\u001a\u00020,2\u0006\u0010V\u001a\u00020\u00072\u0006\u0010L\u001a\u00020MH\u0016J\b\u0010W\u001a\u00020,H\u0002J\b\u0010X\u001a\u00020,H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u0010\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0004\n\u0002\u0010*¨\u0006Y"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoViewer/controller/WorkfilePhotoViewerActivity;", "Lcom/cccis/cccone/views/workFile/common/WorkfileActivityBase;", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/IWorkfilePhotoViewerHost;", "Lcom/cccis/cccone/views/workFile/photoDetail/license/IPhotoLicenseStateHandler;", "<init>", "()V", "selectedPhotoGuid", "", "isSinglePhoto", "", "workfilePhotoViewerController", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/WorkfilePhotoViewerController;", "bottomDialog", "Lcom/cccis/framework/ui/widget/bottomSheet/CCCBottomSheetDialog;", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "viewModel", "Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfilePhotoViewerViewModel;", "getViewModel", "()Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfilePhotoViewerViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/workFile/photoViewer/viewModel/WorkfilePhotoViewerViewModel;)V", "presenter", "Lcom/cccis/cccone/views/workFile/photoViewer/presenter/IWorkfilePhotoViewerPresenter;", "getPresenter", "()Lcom/cccis/cccone/views/workFile/photoViewer/presenter/IWorkfilePhotoViewerPresenter;", "setPresenter", "(Lcom/cccis/cccone/views/workFile/photoViewer/presenter/IWorkfilePhotoViewerPresenter;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "clientFeatureService", "Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "getClientFeatureService", "()Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;", "setClientFeatureService", "(Lcom/cccis/cccone/services/clientFeature/IClientFeatureService;)V", "backPressedCallback", "com/cccis/cccone/views/workFile/photoViewer/controller/WorkfilePhotoViewerActivity$backPressedCallback$1", "Lcom/cccis/cccone/views/workFile/photoViewer/controller/WorkfilePhotoViewerActivity$backPressedCallback$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onAttachFragment", "fragment", "Landroidx/fragment/app/Fragment;", "onActivityResult", "requestCode", "", "resultCode", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "Landroid/content/Intent;", "onRequestPermissionsResult", "permissions", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "onSaveInstanceState", "outState", "onRestoreInstanceState", "restoreSelectedPhotoGuid", "inject", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "injectViewModel", "dismissViewer", "showLicenseStateBottomSheet", "vm", "Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewModel;", "vs", "Lcom/cccis/cccone/views/workFile/photoDetail/license/WorkfileLicensePlatePhotoDetailViewState;", "findSelectedStateIndex", "createPickerItems", "", "Lcom/cccis/cccone/views/workFile/areas/common/bottomSheet/BottomSheetPickerItem;", RemoteConfigConstants.ResponseFieldKey.ENTRIES, "onLicenseStateItemClicked", "stateCode", "updatePhotoViewerResult", "finishAfterTransition", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfilePhotoViewerActivity extends WorkfileActivityBase implements IWorkfilePhotoViewerHost, IPhotoLicenseStateHandler {
    public static final int $stable = 8;

    @Inject
    public AppViewModel appViewModel;
    private final WorkfilePhotoViewerActivity$backPressedCallback$1 backPressedCallback = new WorkfilePhotoViewerActivity$backPressedCallback$1(this);
    private CCCBottomSheetDialog bottomDialog;

    @Inject
    public IClientFeatureService clientFeatureService;
    private boolean isSinglePhoto;
    public IWorkfilePhotoViewerPresenter presenter;
    private String selectedPhotoGuid;
    public WorkfilePhotoViewerViewModel viewModel;
    private IWorkfileBusinessLogic workfileBusinessLogic;
    private WorkfilePhotoViewerController workfilePhotoViewerController;

    public final WorkfilePhotoViewerViewModel getViewModel() {
        WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel = this.viewModel;
        if (workfilePhotoViewerViewModel != null) {
            return workfilePhotoViewerViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final void setViewModel(WorkfilePhotoViewerViewModel workfilePhotoViewerViewModel) {
        Intrinsics.checkNotNullParameter(workfilePhotoViewerViewModel, "<set-?>");
        this.viewModel = workfilePhotoViewerViewModel;
    }

    public final IWorkfilePhotoViewerPresenter getPresenter() {
        IWorkfilePhotoViewerPresenter iWorkfilePhotoViewerPresenter = this.presenter;
        if (iWorkfilePhotoViewerPresenter != null) {
            return iWorkfilePhotoViewerPresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }

    public final void setPresenter(IWorkfilePhotoViewerPresenter iWorkfilePhotoViewerPresenter) {
        Intrinsics.checkNotNullParameter(iWorkfilePhotoViewerPresenter, "<set-?>");
        this.presenter = iWorkfilePhotoViewerPresenter;
    }

    public final AppViewModel getAppViewModel() {
        AppViewModel appViewModel = this.appViewModel;
        if (appViewModel != null) {
            return appViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appViewModel");
        return null;
    }

    public final void setAppViewModel(AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(appViewModel, "<set-?>");
        this.appViewModel = appViewModel;
    }

    public final IClientFeatureService getClientFeatureService() {
        IClientFeatureService iClientFeatureService = this.clientFeatureService;
        if (iClientFeatureService != null) {
            return iClientFeatureService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clientFeatureService");
        return null;
    }

    public final void setClientFeatureService(IClientFeatureService iClientFeatureService) {
        Intrinsics.checkNotNullParameter(iClientFeatureService, "<set-?>");
        this.clientFeatureService = iClientFeatureService;
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        overridePendingTransition(R.anim.slide_in_right, R.anim.hold);
        restoreSelectedPhotoGuid(savedInstanceState);
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        EdgeToEdgeUtil.configureSystemBarsColor$default(EdgeToEdgeUtil.INSTANCE, this, com.cccis.cccone.R.color.white, false, 4, null);
        try {
            setContentView(com.cccis.cccone.R.layout.activity_photo_viewer);
        } catch (RuntimeException e) {
            Tracer.traceError(e, "Cannot render layout of photo viewer activity", new Object[0]);
            finishAfterTransition();
        }
        injectViewModel();
        WorkfilePhotoViewerController workfilePhotoViewerController = this.workfilePhotoViewerController;
        if (workfilePhotoViewerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfilePhotoViewerController");
            workfilePhotoViewerController = null;
        }
        workfilePhotoViewerController.execute();
        addDisposable(workfilePhotoViewerController);
        IDaggerComponent daggerComponent = workfilePhotoViewerController.getDaggerComponent();
        Intrinsics.checkNotNull(daggerComponent, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.photoViewer.WorkfilePhotoGalleryComponent");
        addDisposable(((WorkfilePhotoGalleryComponent) daggerComponent).getWorkfileViewModel());
    }

    @Override // androidx.fragment.app.FragmentActivity
    public void onAttachFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.onAttachFragment(fragment);
        if (fragment instanceof WorkfilePhotoViewerFragment) {
            inject(fragment, getDaggerComponent());
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        WorkfilePhotoViewerController workfilePhotoViewerController = this.workfilePhotoViewerController;
        if (workfilePhotoViewerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfilePhotoViewerController");
            workfilePhotoViewerController = null;
        }
        workfilePhotoViewerController.onActivityResult(requestCode, resultCode, data);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        WorkfilePhotoViewerController workfilePhotoViewerController = this.workfilePhotoViewerController;
        if (workfilePhotoViewerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfilePhotoViewerController");
            workfilePhotoViewerController = null;
        }
        workfilePhotoViewerController.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // com.cccis.cccone.views.workFile.common.WorkfileActivityBase, com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        LiveData<String> attachmentGuid;
        String value;
        List<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> value2;
        Intrinsics.checkNotNullParameter(outState, "outState");
        WorkfilePhotoViewerController workfilePhotoViewerController = this.workfilePhotoViewerController;
        if (workfilePhotoViewerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfilePhotoViewerController");
            workfilePhotoViewerController = null;
        }
        workfilePhotoViewerController.onSaveInstanceState(outState);
        if (getWorkfile() != null && (value2 = getViewModel().getAttachmentsLiveData().getValue()) != null) {
            Iterator<T> it = value2.iterator();
            while (it.hasNext()) {
                WorkfilePhotoDetailViewModel workfilePhotoDetailViewModel = (WorkfilePhotoDetailViewModel) it.next();
                IWorkfileBusinessLogic iWorkfileBusinessLogic = this.workfileBusinessLogic;
                if (iWorkfileBusinessLogic == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("workfileBusinessLogic");
                    iWorkfileBusinessLogic = null;
                }
                workfilePhotoDetailViewModel.syncViewStateToWorkfile(iWorkfileBusinessLogic);
            }
        }
        WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState> workfilePhotoDetailViewModel2 = getViewModel().getSelectedPhotoDetail().get();
        if (workfilePhotoDetailViewModel2 != null && (attachmentGuid = workfilePhotoDetailViewModel2.getAttachmentGuid()) != null && (value = attachmentGuid.getValue()) != null) {
            outState.putString("saved_selectedPhotoGuid", value);
        }
        super.onSaveInstanceState(outState);
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        WorkfilePhotoViewerController workfilePhotoViewerController = this.workfilePhotoViewerController;
        if (workfilePhotoViewerController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfilePhotoViewerController");
            workfilePhotoViewerController = null;
        }
        workfilePhotoViewerController.onRestoreInstanceState(savedInstanceState);
    }

    private final void restoreSelectedPhotoGuid(Bundle savedInstanceState) {
        Bundle extras;
        if (savedInstanceState == null) {
            Intent intent = getIntent();
            this.selectedPhotoGuid = (intent == null || (extras = intent.getExtras()) == null) ? null : extras.getString("selectedPhotoGuid");
        } else if (savedInstanceState.containsKey("saved_selectedPhotoGuid")) {
            this.selectedPhotoGuid = savedInstanceState.getString("saved_selectedPhotoGuid");
        }
        if (this.selectedPhotoGuid == null) {
            traceMissingParamErrorAndFinish("SelectedPhotoGuid");
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof WorkfilePhotoGalleryComponent) {
            WorkfilePhotoGalleryComponent.INSTANCE.inject(instance, (WorkfilePhotoGalleryComponent) component);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        Bundle extras;
        if (parentComponent instanceof AuthenticatedActivityComponent) {
            WorkFile workfile = getWorkfile();
            String str = this.selectedPhotoGuid;
            if (workfile != null && str != null) {
                Intent intent = getIntent();
                this.isSinglePhoto = (intent == null || (extras = intent.getExtras()) == null) ? false : extras.getBoolean("isSinglePhoto");
                WorkfilePhotoViewerActivity workfilePhotoViewerActivity = this;
                this.workfilePhotoViewerController = new WorkfilePhotoViewerController(workfilePhotoViewerActivity);
                setViewModel((WorkfilePhotoViewerViewModel) new WorkfilePhotoViewerViewModelFactory(workfile, str, getAppViewModel(), workfilePhotoViewerActivity, getClientFeatureService(), this.isSinglePhoto).create(WorkfilePhotoViewerViewModel.class));
                WorkfilePhotoGalleryComponent.Factory workfilePhotoGalleryComponentFactory = ((AuthenticatedActivityComponent) parentComponent).getWorkfilePhotoGalleryComponentFactory();
                WorkfilePhotoViewerViewModel viewModel = getViewModel();
                WorkfilePhotoViewerActivity workfilePhotoViewerActivity2 = this;
                WorkfilePhotoViewerController workfilePhotoViewerController = this.workfilePhotoViewerController;
                if (workfilePhotoViewerController == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("workfilePhotoViewerController");
                    workfilePhotoViewerController = null;
                }
                WorkfilePhotoGalleryComponent workfilePhotoGalleryComponentCreate = workfilePhotoGalleryComponentFactory.create(viewModel, workfile, workfilePhotoViewerActivity2, workfilePhotoViewerController);
                this.workfileBusinessLogic = workfilePhotoGalleryComponentCreate.getWorkfileBusinessLogic();
                setPresenter(workfilePhotoGalleryComponentCreate.getPresenter());
                return workfilePhotoGalleryComponentCreate;
            }
        }
        return super.createComponent(parentComponent);
    }

    private final void injectViewModel() {
        inject(getViewModel(), getDaggerComponent());
        List<WorkfilePhotoDetailViewModel<WorkfilePhotoDetailViewState>> value = getViewModel().getAttachmentsLiveData().getValue();
        if (value != null) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                inject((WorkfilePhotoDetailViewModel) it.next(), getDaggerComponent());
            }
        }
    }

    @Override // com.cccis.cccone.views.workFile.photoViewer.controller.IWorkfilePhotoViewerHost
    public void dismissViewer() {
        this.backPressedCallback.handleOnBackPressed();
    }

    @Override // com.cccis.cccone.views.workFile.photoViewer.controller.IWorkfilePhotoViewerHost
    public void showLicenseStateBottomSheet(WorkfileLicensePlatePhotoDetailViewModel vm, WorkfileLicensePlatePhotoDetailViewState vs) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(vs, "vs");
        WorkfilePhotoViewerActivity workfilePhotoViewerActivity = this;
        CCCBottomSheetDialog cCCBottomSheetDialogInitContentView = new CCCBottomSheetDialog(workfilePhotoViewerActivity, com.cccis.cccone.R.style.BottomSheetDialogTheme).initContentView(new BottomSheetPickerView(workfilePhotoViewerActivity, com.cccis.cccone.R.string.vehicleCardFieldState).initBottomSheetPickerAdapter(new BottomSheetPickerAdapter(createPickerItems(vs.getStateDropDownItems()), this, findSelectedStateIndex(vs), true).initViewModel(vm)));
        this.bottomDialog = cCCBottomSheetDialogInitContentView;
        if (cCCBottomSheetDialogInitContentView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
            cCCBottomSheetDialogInitContentView = null;
        }
        cCCBottomSheetDialogInitContentView.show();
    }

    private final int findSelectedStateIndex(WorkfileLicensePlatePhotoDetailViewState vs) {
        return vs.getStateCodes().indexOf(vs.getStateCode());
    }

    private final List<BottomSheetPickerItem> createPickerItems(List<String> entries) {
        List<String> list = entries;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (String str : list) {
            arrayList.add(new BottomSheetPickerItem(0L, str, str));
        }
        return arrayList;
    }

    @Override // com.cccis.cccone.views.workFile.photoDetail.license.IPhotoLicenseStateHandler
    public void onLicenseStateItemClicked(String stateCode, WorkfileLicensePlatePhotoDetailViewModel vm) {
        Intrinsics.checkNotNullParameter(stateCode, "stateCode");
        Intrinsics.checkNotNullParameter(vm, "vm");
        CCCBottomSheetDialog cCCBottomSheetDialog = this.bottomDialog;
        if (cCCBottomSheetDialog != null) {
            if (cCCBottomSheetDialog == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomDialog");
                cCCBottomSheetDialog = null;
            }
            cCCBottomSheetDialog.dismiss();
        }
        vm.onStateCodeChanged(stateCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePhotoViewerResult() {
        Intent intent = new Intent();
        intent.putExtra(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, getViewModel().getWorkfileId());
        Unit unit = Unit.INSTANCE;
        setResult(-1, intent);
    }

    @Override // android.app.Activity
    public void finishAfterTransition() {
        super.finishAfterTransition();
        overridePendingTransition(0, R.anim.slide_out_right);
    }
}
