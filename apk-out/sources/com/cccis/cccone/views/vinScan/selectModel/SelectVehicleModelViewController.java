package com.cccis.cccone.views.vinScan.selectModel;

import android.view.View;
import android.widget.AdapterView;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.vehicle.ITrimVehicle;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController;
import com.cccis.cccone.views.vinScan.common.BuildSheetInfo;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerMode;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.framework.barcodeScanner.VinCaptureInfo;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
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

/* JADX INFO: compiled from: SelectVehicleModelViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u0000 '2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001'B9\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0013\u001a\u00020\u0014H\u0014J&\u0010\u0015\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J0\u0010\u001c\u001a\u00020\u00142\f\u0010\u001d\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001e2\b\u0010\u000b\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J\u0016\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010&R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006("}, d2 = {"Lcom/cccis/cccone/views/vinScan/selectModel/SelectVehicleModelViewController;", "Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewController;", "Lcom/cccis/cccone/views/vinScan/selectModel/SelectVehicleModelView;", "Lcom/cccis/cccone/views/vinScan/selectModel/SelectVehicleModelViewModel;", "Landroid/widget/AdapterView$OnItemClickListener;", "vinScanMode", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", Promotion.ACTION_VIEW, "viewModel", "delegate", "Lcom/cccis/cccone/views/vinScan/selectModel/ISelectVehicleModelDelegate;", "<init>", "(Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/views/vinScan/selectModel/SelectVehicleModelView;Lcom/cccis/cccone/views/vinScan/selectModel/SelectVehicleModelViewModel;Lcom/cccis/cccone/views/vinScan/selectModel/ISelectVehicleModelDelegate;)V", "getDelegate", "()Lcom/cccis/cccone/views/vinScan/selectModel/ISelectVehicleModelDelegate;", "onActivated", "", "bindViewData", "vehicleModels", "", "Lcom/cccis/cccone/domainobjects/vehicle/ITrimVehicle;", "vin", "", "primaryVehicleDescription", "onItemClick", "parent", "Landroid/widget/AdapterView;", "Landroid/view/View;", "position", "", "id", "", "onModelSelected", "selectedVehicle", "(Lcom/cccis/cccone/domainobjects/vehicle/ITrimVehicle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SelectVehicleModelViewController extends BaseVinScanStepViewController<SelectVehicleModelView, SelectVehicleModelViewModel> implements AdapterView.OnItemClickListener {
    private final ISelectVehicleModelDelegate delegate;
    private final VinScannerMode vinScanMode;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.selectModel.SelectVehicleModelViewController$onModelSelected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SelectVehicleModelViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.selectModel.SelectVehicleModelViewController", f = "SelectVehicleModelViewController.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1}, l = {99, 103}, m = "onModelSelected", n = {"selectedVehicle", "standardVehicle", "vehicle", "buildSheetApplied", "it", "$i$a$-let-SelectVehicleModelViewController$onModelSelected$2", "selectedVehicle", "standardVehicle", "vehicle", "buildSheetApplied"}, nl = {100, 110}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C11251 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C11251(Continuation<? super C11251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SelectVehicleModelViewController.this.onModelSelected(null, this);
        }
    }

    public final ISelectVehicleModelDelegate getDelegate() {
        return this.delegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SelectVehicleModelViewController(VinScannerMode vinScanMode, BaseActivity activity, INavigationController navigator, SelectVehicleModelView view, SelectVehicleModelViewModel viewModel, ISelectVehicleModelDelegate iSelectVehicleModelDelegate) {
        super(activity, view, viewModel, navigator);
        Intrinsics.checkNotNullParameter(vinScanMode, "vinScanMode");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.vinScanMode = vinScanMode;
        this.delegate = iSelectVehicleModelDelegate;
        this.title = "Select Model";
    }

    @Override // com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        ((SelectVehicleModelView) this.view).getModelsList().setOnItemClickListener(this);
        bindViewData(getViewModel().getVehicles(), getViewModel().getVin(), getViewModel().getPrimaryVehicleDescription());
    }

    private final void bindViewData(List<? extends ITrimVehicle> vehicleModels, String vin, String primaryVehicleDescription) {
        ((SelectVehicleModelView) this.view).getVehicleDescriptionTextView().setText(primaryVehicleDescription);
        ((SelectVehicleModelView) this.view).getVinTextView().setText(vin);
        ((SelectVehicleModelView) this.view).setDataSource(vin, vehicleModels);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.selectModel.SelectVehicleModelViewController$onItemClick$1, reason: invalid class name */
    /* JADX INFO: compiled from: SelectVehicleModelViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.selectModel.SelectVehicleModelViewController$onItemClick$1", f = "SelectVehicleModelViewController.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, nl = {71}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $position;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(int i, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$position = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SelectVehicleModelViewController.this.new AnonymousClass1(this.$position, continuation);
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
                SelectVehicleModelViewController selectVehicleModelViewController = SelectVehicleModelViewController.this;
                this.label = 1;
                if (selectVehicleModelViewController.onModelSelected(selectVehicleModelViewController.getViewModel().getVehicles().get(this.$position), this) == coroutine_suspended) {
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

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        ((SelectVehicleModelView) this.view).getModelsList().setOnItemClickListener(null);
        TActivity activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        BuildersKt__Builders_commonKt.launch$default((CoroutineScope) activity, null, null, new AnonymousClass1(position, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x014a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x017c, code lost:
    
        if (r3.onVehicleSelected(r4, r2, r1, r11, r5) == r9) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onModelSelected(com.cccis.cccone.p002domainobjects.vehicle.ITrimVehicle r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) {
        /*
            Method dump skipped, instruction units count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.vinScan.selectModel.SelectVehicleModelViewController.onModelSelected(com.cccis.cccone.domainobjects.vehicle.ITrimVehicle, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.selectModel.SelectVehicleModelViewController$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SelectVehicleModelViewController.kt */
    @Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0082\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"¨\u0006#"}, d2 = {"Lcom/cccis/cccone/views/vinScan/selectModel/SelectVehicleModelViewController$Factory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/views/vinScan/selectModel/SelectVehicleModelViewController;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "vehicles", "", "Lcom/cccis/cccone/domainobjects/vehicle/ITrimVehicle;", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "vinScanMode", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;", "buildSheetInfo", "Lcom/cccis/cccone/views/vinScan/common/BuildSheetInfo;", "delegate", "Lcom/cccis/cccone/views/vinScan/selectModel/ISelectVehicleModelDelegate;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "selectedWF", "Lcom/cccis/cccone/domainobjects/WorkFile;", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "estimateSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SelectVehicleModelViewController createInstance(BaseActivity activity, INavigationController navigator, List<? extends ITrimVehicle> vehicles, VinCaptureInfo vinCaptureInfo, VinScannerMode vinScanMode, BuildSheetInfo buildSheetInfo, ISelectVehicleModelDelegate delegate, IAnalyticsService analyticsService, AppViewModel appViewModel, WorkFile selectedWF, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimateSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider, BuildSheetUtil buildSheetUtil) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            Intrinsics.checkNotNullParameter(vehicles, "vehicles");
            Intrinsics.checkNotNullParameter(vinCaptureInfo, "vinCaptureInfo");
            Intrinsics.checkNotNullParameter(vinScanMode, "vinScanMode");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
            Intrinsics.checkNotNullParameter(estimateSessionManager, "estimateSessionManager");
            Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
            Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
            return new SelectVehicleModelViewController(vinScanMode, activity, navigator, new SelectVehicleModelView(activity, null, 0, 6, null), new SelectVehicleModelViewModel(selectedWF, vehicles, vinCaptureInfo, buildSheetInfo, analyticsService, appViewModel, estimatingApiProvider, estimateSessionManager, workfileLockPromptProvider, buildSheetUtil), delegate);
        }
    }
}
