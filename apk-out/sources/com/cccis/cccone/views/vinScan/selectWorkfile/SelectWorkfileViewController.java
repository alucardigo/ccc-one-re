package com.cccis.cccone.views.vinScan.selectWorkfile;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.CustomerVisitStageType;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.VinDecodeVehicle;
import com.cccis.cccone.p002domainobjects.VinDecodeVehicle_ExtKt;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.views.vinScan.VinScanProcessor;
import com.cccis.cccone.views.vinScan.VinScanProcessorKt;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModelKt;
import com.cccis.cccone.views.vinScan.common.BuildSheetInfo;
import com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController;
import com.cccis.cccone.views.vinScan.selectModel.ISelectVehicleModelDelegate;
import com.cccis.cccone.views.vinScan.selectModel.SelectVehicleModelViewController;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerMode;
import com.cccis.cccone.views.workFile.IWorkfileLauncher;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.framework.barcodeScanner.VinCaptureInfo;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.exceptions.CCCBusinessLogicException;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import external.sdk.pendo.io.mozilla.javascript.Token;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SelectWorkfileViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 >2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0001>B/\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u001e\u001a\u00020\u001fH\u0014J\b\u0010 \u001a\u00020\u001fH\u0014J\b\u0010!\u001a\u00020\u001fH\u0002J0\u0010\"\u001a\u00020\u001f2\f\u0010#\u001a\b\u0012\u0002\b\u0003\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0016J*\u0010+\u001a\u00020\u001f2\u0006\u0010,\u001a\u00020-2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u000201H\u0082@¢\u0006\u0002\u00102J:\u00103\u001a\u00020\u001f2\u0006\u00104\u001a\u0002052\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00106\u001a\u0002072\u0006\u0010\u0006\u001a\u00020\u00072\b\u00108\u001a\u0004\u0018\u00010-H\u0096@¢\u0006\u0002\u00109J0\u0010:\u001a\u00020\u001f2\u0006\u00106\u001a\u0002072\u0006\u00104\u001a\u0002052\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u0010;\u001a\u000201H\u0096@¢\u0006\u0002\u0010<J\u0006\u0010=\u001a\u00020\u001fR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00198\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006?"}, d2 = {"Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileViewController;", "Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewController;", "Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileView;", "Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileViewModel;", "Landroid/widget/AdapterView$OnItemClickListener;", "Lcom/cccis/cccone/views/vinScan/selectModel/ISelectVehicleModelDelegate;", "vinScanMode", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", Promotion.ACTION_VIEW, "navigationController", "Lcom/cccis/framework/ui/android/INavigationController;", "viewModel", "<init>", "(Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileView;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileViewModel;)V", "loadingVC", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "workfileLauncher", "Lcom/cccis/cccone/views/workFile/IWorkfileLauncher;", "getWorkfileLauncher", "()Lcom/cccis/cccone/views/workFile/IWorkfileLauncher;", "setWorkfileLauncher", "(Lcom/cccis/cccone/views/workFile/IWorkfileLauncher;)V", "sharedPref", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "getSharedPref", "()Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "setSharedPref", "(Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;)V", "run", "", "onActivated", "bindViewData", "onItemClick", "parent", "Landroid/widget/AdapterView;", "itemView", "Landroid/view/View;", "position", "", "id", "", "processWorkFileAsync", "workFile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "standardVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "shouldApplyBuildSheet", "", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSingleVehicleSelected", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "selectedWF", "(Lcom/cccis/cccone/domainobjects/Vehicle;Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onVehicleSelected", "buildSheetApplied", "(Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lcom/cccis/cccone/domainobjects/Vehicle;Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCreateWorkfile", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SelectWorkfileViewController extends BaseVinScanStepViewController<SelectWorkfileView, SelectWorkfileViewModel> implements AdapterView.OnItemClickListener, ISelectVehicleModelDelegate {
    private final LoadingViewController loadingVC;

    @Inject
    public IRFSharedPreferences sharedPref;
    private final VinScannerMode vinScanMode;

    @Inject
    public IWorkfileLauncher workfileLauncher;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$onVehicleSelected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectWorkfileViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController", f = "SelectWorkfileViewController.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {271, 280}, m = "onVehicleSelected", n = {"vinCaptureInfo", "vehicle", "standardVehicle", "theWorkFile", "it", "buildSheetApplied", "$i$a$-let-SelectWorkfileViewController$onVehicleSelected$2", "vinCaptureInfo", "vehicle", "standardVehicle", "theWorkFile", "it", "buildSheetApplied", "$i$a$-let-SelectWorkfileViewController$onVehicleSelected$2"}, nl = {280, 281}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0"}, v = 2)
    static final class C11271 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C11271(Continuation<? super C11271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelectWorkfileViewController.this.onVehicleSelected(null, null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$processWorkFileAsync$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectWorkfileViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController", f = "SelectWorkfileViewController.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {153, 157, 184, 205}, m = "processWorkFileAsync", n = {"workFile", "standardVehicle", "shouldApplyBuildSheet", "isAssignment", "workFile", "standardVehicle", "processWorkfile", "it", "shouldApplyBuildSheet", "isAssignment", "$i$a$-let-SelectWorkfileViewController$processWorkFileAsync$2", "workFile", "standardVehicle", "processWorkfile", "shouldApplyBuildSheet", "isAssignment", "workFile", "standardVehicle", "ex", "shouldApplyBuildSheet", "isAssignment"}, nl = {155, Token.LETEXPR, 204, 229}, s = {"L$0", "L$1", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "Z$0", "I$0", "L$0", "L$1", "L$2", "Z$0", "I$0"}, v = 2)
    static final class C11281 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C11281(Continuation<? super C11281> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelectWorkfileViewController.this.processWorkFileAsync(null, null, false, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectWorkfileViewController(VinScannerMode vinScanMode, BaseActivity activity, SelectWorkfileView view, INavigationController navigationController, SelectWorkfileViewModel viewModel) {
        super(activity, view, viewModel, navigationController);
        Intrinsics.checkNotNullParameter(vinScanMode, "vinScanMode");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(navigationController, "navigationController");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.vinScanMode = vinScanMode;
        this.loadingVC = getBaseLoadingVC();
        this.title = "Select Workfile";
    }

    public final IWorkfileLauncher getWorkfileLauncher() {
        IWorkfileLauncher iWorkfileLauncher = this.workfileLauncher;
        if (iWorkfileLauncher != null) {
            return iWorkfileLauncher;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileLauncher");
        return null;
    }

    public final void setWorkfileLauncher(IWorkfileLauncher iWorkfileLauncher) {
        Intrinsics.checkNotNullParameter(iWorkfileLauncher, "<set-?>");
        this.workfileLauncher = iWorkfileLauncher;
    }

    public final IRFSharedPreferences getSharedPref() {
        IRFSharedPreferences iRFSharedPreferences = this.sharedPref;
        if (iRFSharedPreferences != null) {
            return iRFSharedPreferences;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sharedPref");
        return null;
    }

    public final void setSharedPref(IRFSharedPreferences iRFSharedPreferences) {
        Intrinsics.checkNotNullParameter(iRFSharedPreferences, "<set-?>");
        this.sharedPref = iRFSharedPreferences;
    }

    @Override // com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController, com.cccis.framework.ui.android.ViewController
    protected void run() {
        super.run();
        addViewController(this.loadingVC);
        ((SelectWorkfileView) this.view).getNewWorkfileBtn().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onCreateWorkfile();
            }
        });
    }

    @Override // com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        ((SelectWorkfileView) this.view).getWorkfilesList().setOnItemClickListener(this);
        bindViewData();
    }

    private final void bindViewData() {
        ((SelectWorkfileView) this.view).setDataSource(getViewModel().getWorkFileViewModels());
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View itemView, int position, long id) {
        ((SelectWorkfileView) this.view).getWorkfilesList().setOnItemClickListener(null);
        List<SelectWorkfileCellViewModel> viewModels = ((SelectWorkfileView) this.view).getViewModels();
        SelectWorkfileCellViewModel selectWorkfileCellViewModel = viewModels != null ? viewModels.get(position) : null;
        if (selectWorkfileCellViewModel == null) {
            throw new IllegalStateException("Required value was null.".toString());
        }
        getViewModel().setSelectedWorkFile(selectWorkfileCellViewModel);
        if (selectWorkfileCellViewModel.getWorkfile().stage != CustomerVisitStageType.CUSTOMER_VISIT_STAGE_ASSIGNMENT) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass4(selectWorkfileCellViewModel, null), 3, null);
            return;
        }
        if (getViewModel().getVinDecodeVehicles().size() > 1) {
            if (getBuildSheetUtil().isBuildSheetsEnabled()) {
                TActivity activity = this.activity;
                Intrinsics.checkNotNullExpressionValue(activity, "activity");
                BuildersKt__Builders_commonKt.launch$default((CoroutineScope) activity, null, null, new C11261(selectWorkfileCellViewModel, null), 3, null);
                return;
            } else {
                List<VinDecodeVehicle> vinDecodeVehicles = getViewModel().getVinDecodeVehicles();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(vinDecodeVehicles, 10));
                Iterator<T> it = vinDecodeVehicles.iterator();
                while (it.hasNext()) {
                    arrayList.add(VinDecodeVehicle_ExtKt.toStandardVehicle((VinDecodeVehicle) it.next()));
                }
                presentVehicleSelect(arrayList, getViewModel().getVinCaptureInfo(), VinScannerMode.AddVehicle, this, selectWorkfileCellViewModel.getWorkfile());
                return;
            }
        }
        LoadingViewController.show$default(this.loadingVC, BaseVinScanStepViewModelKt.createOpportunityMsg, null, 2, null);
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getDefaultThreadScope(), null, null, new AnonymousClass3(selectWorkfileCellViewModel, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$onItemClick$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectWorkfileViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$onItemClick$1", f = "SelectWorkfileViewController.kt", i = {}, l = {102}, m = "invokeSuspend", n = {}, nl = {107}, s = {}, v = 2)
    static final class C11261 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SelectWorkfileCellViewModel $selectedWorkFileVM;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11261(SelectWorkfileCellViewModel selectWorkfileCellViewModel, Continuation<? super C11261> continuation) {
            super(2, continuation);
            this.$selectedWorkFileVM = selectWorkfileCellViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelectWorkfileViewController.this.new C11261(this.$selectedWorkFileVM, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11261) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r7v8 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SelectWorkfileViewController selectWorkfileViewController = SelectWorkfileViewController.this;
                    this.label = 1;
                    Object objDownloadVehiclesWithBuildSheets = selectWorkfileViewController.downloadVehiclesWithBuildSheets(selectWorkfileViewController.getViewModel().getVinCaptureInfo(), VinScannerMode.AddVehicle, this.$selectedWorkFileVM.getWorkfile(), this);
                    this = objDownloadVehiclesWithBuildSheets;
                    if (objDownloadVehiclesWithBuildSheets == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    this = this;
                }
            } catch (Exception unused) {
                SelectWorkfileViewController selectWorkfileViewController2 = SelectWorkfileViewController.this;
                List<VinDecodeVehicle> vinDecodeVehicles = selectWorkfileViewController2.getViewModel().getVinDecodeVehicles();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(vinDecodeVehicles, 10));
                Iterator<T> it = vinDecodeVehicles.iterator();
                while (it.hasNext()) {
                    arrayList.add(VinDecodeVehicle_ExtKt.toStandardVehicle((VinDecodeVehicle) it.next()));
                }
                selectWorkfileViewController2.presentVehicleSelect(arrayList, SelectWorkfileViewController.this.getViewModel().getVinCaptureInfo(), VinScannerMode.AddVehicle, SelectWorkfileViewController.this, this.$selectedWorkFileVM.getWorkfile());
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$onItemClick$3, reason: invalid class name */
    /* JADX INFO: compiled from: SelectWorkfileViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$onItemClick$3", f = "SelectWorkfileViewController.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, nl = {136}, s = {}, v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SelectWorkfileCellViewModel $selectedWorkFileVM;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(SelectWorkfileCellViewModel selectWorkfileCellViewModel, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$selectedWorkFileVM = selectWorkfileCellViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelectWorkfileViewController.this.new AnonymousClass3(this.$selectedWorkFileVM, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SelectWorkfileViewController selectWorkfileViewController = SelectWorkfileViewController.this;
                WorkFile workfile = this.$selectedWorkFileVM.getWorkfile();
                VinDecodeVehicle vinDecodeVehicle = (VinDecodeVehicle) CollectionsKt.firstOrNull((List) SelectWorkfileViewController.this.getViewModel().getVinDecodeVehicles());
                StandardVehicle standardVehicle = vinDecodeVehicle != null ? VinDecodeVehicle_ExtKt.toStandardVehicle(vinDecodeVehicle) : null;
                this.label = 1;
                if (selectWorkfileViewController.processWorkFileAsync(workfile, standardVehicle, SelectWorkfileViewController.this.getBuildSheetUtil().isBuildSheetsEnabled(), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$onItemClick$4, reason: invalid class name */
    /* JADX INFO: compiled from: SelectWorkfileViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$onItemClick$4", f = "SelectWorkfileViewController.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, nl = {142}, s = {}, v = 2)
    static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ SelectWorkfileCellViewModel $selectedWorkFileVM;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(SelectWorkfileCellViewModel selectWorkfileCellViewModel, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$selectedWorkFileVM = selectWorkfileCellViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelectWorkfileViewController.this.new AnonymousClass4(this.$selectedWorkFileVM, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (SelectWorkfileViewController.this.processWorkFileAsync(this.$selectedWorkFileVM.getWorkfile(), null, false, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:61:0x0132 A[Catch: Exception -> 0x0127, TryCatch #5 {Exception -> 0x0127, blocks: (B:55:0x011d, B:59:0x012e, B:61:0x0132, B:64:0x013e, B:66:0x0168, B:68:0x017d, B:70:0x0198, B:72:0x019e, B:73:0x01a1, B:76:0x01cf), top: B:102:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0168 A[Catch: Exception -> 0x0127, TryCatch #5 {Exception -> 0x0127, blocks: (B:55:0x011d, B:59:0x012e, B:61:0x0132, B:64:0x013e, B:66:0x0168, B:68:0x017d, B:70:0x0198, B:72:0x019e, B:73:0x01a1, B:76:0x01cf), top: B:102:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:68:0x017d A[Catch: Exception -> 0x0127, TryCatch #5 {Exception -> 0x0127, blocks: (B:55:0x011d, B:59:0x012e, B:61:0x0132, B:64:0x013e, B:66:0x0168, B:68:0x017d, B:70:0x0198, B:72:0x019e, B:73:0x01a1, B:76:0x01cf), top: B:102:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0198 A[Catch: Exception -> 0x0127, TryCatch #5 {Exception -> 0x0127, blocks: (B:55:0x011d, B:59:0x012e, B:61:0x0132, B:64:0x013e, B:66:0x0168, B:68:0x017d, B:70:0x0198, B:72:0x019e, B:73:0x01a1, B:76:0x01cf), top: B:102:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:71:0x019d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0212, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r3, r4, r6) == r8) goto L89;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object processWorkFileAsync(com.cccis.cccone.p002domainobjects.WorkFile r17, com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle r18, boolean r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instruction units count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.processWorkFileAsync(com.cccis.cccone.domainobjects.WorkFile, com.cccis.cccone.domainobjects.vehicle.StandardVehicle, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object processWorkFileAsync$default(SelectWorkfileViewController selectWorkfileViewController, WorkFile workFile, StandardVehicle standardVehicle, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            standardVehicle = null;
        }
        return selectWorkfileViewController.processWorkFileAsync(workFile, standardVehicle, z, continuation);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$processWorkFileAsync$3, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectWorkfileViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$processWorkFileAsync$3", f = "SelectWorkfileViewController.kt", i = {}, l = {192, 195}, m = "invokeSuspend", n = {}, nl = {194, 196}, s = {}, v = 2)
    static final class C11293 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkFile $processWorkfile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11293(WorkFile workFile, Continuation<? super C11293> continuation) {
            super(2, continuation);
            this.$processWorkfile = workFile;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelectWorkfileViewController.this.new C11293(this.$processWorkfile, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11293) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0073, code lost:
        
            if (r7.launchWorkfileAsync(r1, r6) == r0) goto L27;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L21
                if (r1 == r3) goto L1d
                if (r1 != r2) goto L15
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L12
                goto L76
            L12:
                r7 = move-exception
                goto L97
            L15:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1d:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L60
            L21:
                kotlin.ResultKt.throwOnFailure(r7)
                com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController r7 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.this
                com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r7 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.access$getLoadingVC$p(r7)
                boolean r7 = r7.isShowing()
                if (r7 == 0) goto L3c
                com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController r7 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.this
                com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r7 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.access$getLoadingVC$p(r7)
                r1 = 0
                r4 = 3
                r5 = 0
                com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController.hide$default(r7, r1, r5, r4, r5)
            L3c:
                com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController r7 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.this
                boolean r7 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.m11297access$isDisposed$p$s1845822006(r7)
                if (r7 != 0) goto Lb7
                com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController r7 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.this
                android.app.Activity r7 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.m11294access$getActivity$p$s1845822006(r7)
                com.cccis.framework.ui.android.BaseActivity r7 = (com.cccis.framework.ui.android.BaseActivity) r7
                boolean r7 = r7.isDestroyed()
                if (r7 != 0) goto Lb7
                r7 = r6
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r6.label = r3
                r3 = 350(0x15e, double:1.73E-321)
                java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r3, r7)
                if (r7 != r0) goto L60
                goto L75
            L60:
                com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController r7 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.this     // Catch: java.lang.Exception -> L12
                com.cccis.cccone.views.workFile.IWorkfileLauncher r7 = r7.getWorkfileLauncher()     // Catch: java.lang.Exception -> L12
                com.cccis.cccone.domainobjects.WorkFile r1 = r6.$processWorkfile     // Catch: java.lang.Exception -> L12
                if (r1 == 0) goto L8b
                r3 = r6
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3     // Catch: java.lang.Exception -> L12
                r6.label = r2     // Catch: java.lang.Exception -> L12
                java.lang.Object r7 = r7.launchWorkfileAsync(r1, r3)     // Catch: java.lang.Exception -> L12
                if (r7 != r0) goto L76
            L75:
                return r0
            L76:
                com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController r7 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.this     // Catch: java.lang.Exception -> L12
                com.cccis.cccone.app.preferences.IRFSharedPreferences r7 = r7.getSharedPref()     // Catch: java.lang.Exception -> L12
                r7.newWorkFileCreated()     // Catch: java.lang.Exception -> L12
                com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController r7 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.this     // Catch: java.lang.Exception -> L12
                android.app.Activity r7 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.m11294access$getActivity$p$s1845822006(r7)     // Catch: java.lang.Exception -> L12
                com.cccis.framework.ui.android.BaseActivity r7 = (com.cccis.framework.ui.android.BaseActivity) r7     // Catch: java.lang.Exception -> L12
                r7.finishAfterTransition()     // Catch: java.lang.Exception -> L12
                goto Lb7
            L8b:
                java.lang.String r7 = "Required value was null."
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Exception -> L12
                java.lang.String r7 = r7.toString()     // Catch: java.lang.Exception -> L12
                r0.<init>(r7)     // Catch: java.lang.Exception -> L12
                throw r0     // Catch: java.lang.Exception -> L12
            L97:
                com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController r0 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.this
                com.cccis.framework.ui.android.ApplicationDialog r0 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.m11295access$getAppDialog$p$s1845822006(r0)
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                java.lang.String r1 = "Failed to load workfile."
                r0.displayError(r7, r1)
                com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController r7 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.this
                android.view.View r7 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.m11296access$getView$p$s1845822006(r7)
                com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileView r7 = (com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileView) r7
                android.widget.ListView r7 = r7.getWorkfilesList()
                com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController r6 = com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.this
                android.widget.AdapterView$OnItemClickListener r6 = (android.widget.AdapterView.OnItemClickListener) r6
                r7.setOnItemClickListener(r6)
            Lb7:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.C11293.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$processWorkFileAsync$4, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectWorkfileViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$processWorkFileAsync$4", f = "SelectWorkfileViewController.kt", i = {}, l = {210}, m = "invokeSuspend", n = {}, nl = {212}, s = {}, v = 2)
    static final class C11304 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Exception $ex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11304(Exception exc, Continuation<? super C11304> continuation) {
            super(2, continuation);
            this.$ex = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelectWorkfileViewController.this.new C11304(this.$ex, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11304) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!SelectWorkfileViewController.this.isDisposed && !((BaseActivity) SelectWorkfileViewController.this.activity).isDestroyed()) {
                    this.label = 1;
                    if (SelectWorkfileViewController.this.loadingVC.hideAsync(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (VinScanProcessorKt.isAssignmentConversionFailed(this.$ex) || VinScanProcessorKt.isConvertedAssignmentWorkfileLoadFailed(this.$ex)) {
                ApplicationDialog applicationDialog = SelectWorkfileViewController.this.appDialog;
                String message = this.$ex.getMessage();
                final SelectWorkfileViewController selectWorkfileViewController = SelectWorkfileViewController.this;
                applicationDialog.displayOkAlert(message, EventNames.Categories.EVENT_CATEGORY_NAME_ERROR, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$processWorkFileAsync$4$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i2) {
                        SelectWorkfileViewController.C11304.invokeSuspend$lambda$0(selectWorkfileViewController, dialogInterface, i2);
                    }
                });
            } else {
                SelectWorkfileViewController.this.appDialog.displayError(this.$ex, "Failed to load workfile.");
                ((SelectWorkfileView) SelectWorkfileViewController.this.view).getWorkfilesList().setOnItemClickListener(SelectWorkfileViewController.this);
            }
            return Unit.INSTANCE;
        }

        static final void invokeSuspend$lambda$0(SelectWorkfileViewController selectWorkfileViewController, DialogInterface dialogInterface, int i) {
            INavigationController navigator;
            INavigationController navigator2 = selectWorkfileViewController.getNavigator();
            if (((navigator2 != null ? navigator2.getTopViewController() : null) instanceof SelectVehicleModelViewController) && (navigator = selectWorkfileViewController.getNavigator()) != null) {
                navigator.popViewController();
            }
            INavigationController navigator3 = selectWorkfileViewController.getNavigator();
            if (navigator3 != null) {
                navigator3.popViewController();
            }
        }
    }

    @Override // com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController
    public Object onSingleVehicleSelected(Vehicle vehicle, StandardVehicle standardVehicle, VinCaptureInfo vinCaptureInfo, VinScannerMode vinScannerMode, WorkFile workFile, Continuation<? super Unit> continuation) {
        if ((workFile != null ? workFile.stage : null) == CustomerVisitStageType.CUSTOMER_VISIT_STAGE_ASSIGNMENT) {
            Object objOnVehicleSelected = onVehicleSelected(vinCaptureInfo, vehicle, standardVehicle, false, continuation);
            return objOnVehicleSelected == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnVehicleSelected : Unit.INSTANCE;
        }
        Object objOnSingleVehicleSelected = super.onSingleVehicleSelected(vehicle, standardVehicle, vinCaptureInfo, vinScannerMode, workFile, continuation);
        return objOnSingleVehicleSelected == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnSingleVehicleSelected : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00d8, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r5, r6, r0) == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x010c, code lost:
    
        if (processWorkFileAsync(r14, r12, r4, r0) == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x010e, code lost:
    
        return r1;
     */
    @Override // com.cccis.cccone.views.vinScan.selectModel.ISelectVehicleModelDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onVehicleSelected(com.cccis.framework.barcodeScanner.VinCaptureInfo r10, com.cccis.cccone.p002domainobjects.Vehicle r11, com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle r12, boolean r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController.onVehicleSelected(com.cccis.framework.barcodeScanner.VinCaptureInfo, com.cccis.cccone.domainobjects.Vehicle, com.cccis.cccone.domainobjects.vehicle.StandardVehicle, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onCreateWorkfile() {
        CreateWorkfileViewController createWorkfileViewControllerCreateInstance;
        if (getViewModel().getVinDecodeVehicles().size() == 1) {
            CreateWorkfileViewController.Companion companion = CreateWorkfileViewController.INSTANCE;
            TActivity activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            Vehicle vehicle = ((VinDecodeVehicle) CollectionsKt.first((List) getViewModel().getVinDecodeVehicles())).toVehicle(getViewModel().getVinCaptureInfo().getVin());
            Intrinsics.checkNotNullExpressionValue(vehicle, "toVehicle(...)");
            VinCaptureInfo vinCaptureInfo = getViewModel().getVinCaptureInfo();
            BuildSheetInfo buildSheetInfo = getViewModel().getBuildSheetInfo();
            VinScanProcessor.Factory vinScanProcessorFactory = getVinScanProcessorFactory();
            IAnalyticsService analyticsService = this.analyticsService;
            Intrinsics.checkNotNullExpressionValue(analyticsService, "analyticsService");
            createWorkfileViewControllerCreateInstance = companion.createInstance((BaseActivity) activity, vehicle, vinCaptureInfo, buildSheetInfo, vinScanProcessorFactory, analyticsService, getAppViewModel(), getEstimatingApiProvider(), getEstimateSessionManager(), getWorkfileLockPromptProvider(), getBuildSheetUtil());
        } else {
            if (getViewModel().getVinDecodeVehicles().size() > 1) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass1(null), 3, null);
            } else {
                Tracer.traceError(new CCCBusinessLogicException(getClass().getSimpleName() + " No vehicles were decoded.", null, 0, 6, null), "no vehicles for create-workfile", new Object[0]);
            }
            createWorkfileViewControllerCreateInstance = null;
        }
        if (createWorkfileViewControllerCreateInstance != null) {
            INavigationController navigator = getNavigator();
            if (navigator == null) {
                throw new IllegalStateException("Required value was null.".toString());
            }
            navigator.pushViewController(createWorkfileViewControllerCreateInstance);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$onCreateWorkfile$1, reason: invalid class name */
    /* JADX INFO: compiled from: SelectWorkfileViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$onCreateWorkfile$1", f = "SelectWorkfileViewController.kt", i = {}, l = {305}, m = "invokeSuspend", n = {}, nl = {306}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelectWorkfileViewController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SelectWorkfileViewController selectWorkfileViewController = SelectWorkfileViewController.this;
                this.label = 1;
                if (selectWorkfileViewController.onMultipleVehiclesDecoded(selectWorkfileViewController.getViewModel().getVinDecodeVehicles(), SelectWorkfileViewController.this.getViewModel().getVinCaptureInfo(), SelectWorkfileViewController.this.vinScanMode, null, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewController$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SelectWorkfileViewController.kt */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jz\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 ¨\u0006!"}, d2 = {"Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileViewController$Factory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileViewController;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "navigationController", "Lcom/cccis/framework/ui/android/INavigationController;", "workFiles", "", "Lcom/cccis/cccone/domainobjects/WorkFile;", "vehicles", "Lcom/cccis/cccone/domainobjects/VinDecodeVehicle;", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "viewModelFactory", "Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileViewModel$Factory;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "vinScanMode", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "estimateSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SelectWorkfileViewController createInstance(BaseActivity activity, INavigationController navigationController, List<? extends WorkFile> workFiles, List<? extends VinDecodeVehicle> vehicles, VinCaptureInfo vinCaptureInfo, SelectWorkfileViewModel.Factory viewModelFactory, AppViewModel appViewModel, VinScannerMode vinScanMode, IAnalyticsService analyticsService, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimateSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider, BuildSheetUtil buildSheetUtil) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(navigationController, "navigationController");
            Intrinsics.checkNotNullParameter(workFiles, "workFiles");
            Intrinsics.checkNotNullParameter(vehicles, "vehicles");
            Intrinsics.checkNotNullParameter(vinCaptureInfo, "vinCaptureInfo");
            Intrinsics.checkNotNullParameter(viewModelFactory, "viewModelFactory");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(vinScanMode, "vinScanMode");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
            Intrinsics.checkNotNullParameter(estimateSessionManager, "estimateSessionManager");
            Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
            Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
            return new SelectWorkfileViewController(vinScanMode, activity, new SelectWorkfileView(activity, null, 0, 6, null), navigationController, viewModelFactory.createInstance(workFiles, vehicles, vinCaptureInfo, appViewModel, analyticsService, estimatingApiProvider, estimateSessionManager, workfileLockPromptProvider, buildSheetUtil));
        }
    }
}
