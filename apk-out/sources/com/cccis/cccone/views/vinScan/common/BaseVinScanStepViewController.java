package com.cccis.cccone.views.vinScan.common;

import android.content.DialogInterface;
import android.view.View;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.error.ErrorAnalyticsLabelKt;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.VinDecodeVehicle;
import com.cccis.cccone.p002domainobjects.VinDecodeVehicle_ExtKt;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.vehicle.ITrimVehicle;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicleResponse;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.services.vehicle.IVehicleService;
import com.cccis.cccone.views.vinScan.VinScanProcessor;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModel;
import com.cccis.cccone.views.vinScan.selectModel.ISelectVehicleModelDelegate;
import com.cccis.cccone.views.vinScan.selectModel.SelectVehicleModelViewController;
import com.cccis.cccone.views.vinScan.selectWorkfile.SelectWorkfileViewModel;
import com.cccis.cccone.views.vinScan.vinCapture.ManualVinViewController;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerMode;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerViewController;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.framework.barcodeScanner.VinCaptureInfo;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.google.android.gms.analytics.ecommerce.Promotion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: BaseVinScanStepViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u0002H\u00010\u0005B+\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00028\u0000\u0012\u0006\u0010\t\u001a\u00028\u0001\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\b\u0010C\u001a\u00020DH\u0015J\b\u0010E\u001a\u00020DH\u0015J\b\u0010F\u001a\u00020DH\u0015J6\u0010G\u001a\u00020D2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020J0I2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010PH\u0086@¢\u0006\u0002\u0010QJ:\u0010R\u001a\u00020D2\u0006\u0010S\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010V2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020N2\b\u0010W\u001a\u0004\u0018\u00010PH\u0096@¢\u0006\u0002\u0010XJ\u0006\u0010Y\u001a\u00020DJ\u0016\u0010Z\u001a\u00020V2\u0006\u0010[\u001a\u00020\\H\u0086@¢\u0006\u0002\u0010]J\u001c\u0010^\u001a\b\u0012\u0004\u0012\u00020V0I2\u0006\u0010_\u001a\u00020\\H\u0086@¢\u0006\u0002\u0010]J(\u0010`\u001a\u00020D2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010PH\u0086@¢\u0006\u0002\u0010aJ8\u0010b\u001a\u00020D2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020J0I2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020N2\b\u0010c\u001a\u0004\u0018\u00010d2\b\u0010e\u001a\u0004\u0018\u00010PJ(\u0010f\u001a\u00020D2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010PH\u0082@¢\u0006\u0002\u0010aJ>\u0010g\u001a\u00020D2\u0006\u0010_\u001a\u00020\\2\f\u0010H\u001a\b\u0012\u0004\u0012\u00020V0I2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020N2\b\u0010O\u001a\u0004\u0018\u00010PH\u0082@¢\u0006\u0002\u0010hJ0\u0010i\u001a\u00020j2\u0006\u0010k\u001a\u00020P2\u0006\u0010S\u001a\u00020T2\b\u0010U\u001a\u0004\u0018\u00010V2\u0006\u0010l\u001a\u00020\\H\u0086@¢\u0006\u0002\u0010mR\u001c\u0010\t\u001a\u00028\u0001X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0012\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001e\u0010\u001f\u001a\u00020 8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001e\u0010%\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010+\u001a\u00020,8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001e\u00101\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001e\u00107\u001a\u0002088\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u0011\u0010=\u001a\u00020>¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u000e\u0010A\u001a\u00020BX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006n"}, d2 = {"Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewController;", "TView", "Landroid/view/View;", "TModel", "Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewModel;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Lcom/cccis/framework/ui/android/BaseActivity;", "activity", Promotion.ACTION_VIEW, "viewModel", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewModel;Lcom/cccis/framework/ui/android/INavigationController;)V", "getViewModel", "()Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewModel;", "setViewModel", "(Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewModel;)V", "Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewModel;", "selectWorkfileViewModelFactory", "Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileViewModel$Factory;", "getSelectWorkfileViewModelFactory", "()Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileViewModel$Factory;", "setSelectWorkfileViewModelFactory", "(Lcom/cccis/cccone/views/vinScan/selectWorkfile/SelectWorkfileViewModel$Factory;)V", "vinScanProcessorFactory", "Lcom/cccis/cccone/views/vinScan/VinScanProcessor$Factory;", "getVinScanProcessorFactory", "()Lcom/cccis/cccone/views/vinScan/VinScanProcessor$Factory;", "setVinScanProcessorFactory", "(Lcom/cccis/cccone/views/vinScan/VinScanProcessor$Factory;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "estimateSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "getEstimateSessionManager", "()Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "setEstimateSessionManager", "(Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;)V", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "getEstimatingApiProvider", "()Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "setEstimatingApiProvider", "(Lcom/cccis/cccone/app/net/EstimatingApiProvider;)V", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "getWorkfileLockPromptProvider", "()Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "setWorkfileLockPromptProvider", "(Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;)V", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "getBuildSheetUtil", "()Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "setBuildSheetUtil", "(Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;)V", "baseLoadingVC", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "getBaseLoadingVC", "()Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "vehicleService", "Lcom/cccis/cccone/services/vehicle/IVehicleService;", "run", "", "onActivated", "onDeactivated", "onMultipleVehiclesDecoded", "vehicles", "", "Lcom/cccis/cccone/domainobjects/vehicle/ITrimVehicle;", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "vinScanMode", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;", "workFile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "(Ljava/util/List;Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSingleVehicleSelected", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "standardVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "selectedWF", "(Lcom/cccis/cccone/domainobjects/Vehicle;Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onEmptyResult", "getStandardVehicle", "standardVehicleId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getStandardVehicles", "vin", "downloadVehiclesWithBuildSheets", "(Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "presentVehicleSelect", "delegate", "Lcom/cccis/cccone/views/vinScan/selectModel/ISelectVehicleModelDelegate;", "selectedWorkFile", "getStandardVehiclesWithBuildSheets", "onGetStandardVehiclesWithBuildSheetsSuccess", "(Ljava/lang/String;Ljava/util/List;Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "applyBuildSheet", "", "workfile", "label", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lcom/cccis/cccone/domainobjects/Vehicle;Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BaseVinScanStepViewController<TView extends View, TModel extends BaseVinScanStepViewModel> extends ActivityViewController<BaseActivity, TView> {
    public static final int $stable = 8;

    @Inject
    public AppViewModel appViewModel;
    private final LoadingViewController baseLoadingVC;

    @Inject
    public BuildSheetUtil buildSheetUtil;

    @Inject
    public EstimatingSessionManager estimateSessionManager;

    @Inject
    public EstimatingApiProvider estimatingApiProvider;

    @Inject
    public SelectWorkfileViewModel.Factory selectWorkfileViewModelFactory;
    private final IVehicleService vehicleService;
    private TModel viewModel;

    @Inject
    public VinScanProcessor.Factory vinScanProcessorFactory;

    @Inject
    public WorkfileLockPromptProvider workfileLockPromptProvider;

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController$downloadVehiclesWithBuildSheets$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseVinScanStepViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController", f = "BaseVinScanStepViewController.kt", i = {0, 0, 0, 1, 1, 1, 2, 2, 2}, l = {188, 191, 191}, m = "downloadVehiclesWithBuildSheets", n = {"vinCaptureInfo", "vinScanMode", "workFile", "vinCaptureInfo", "vinScanMode", "workFile", "vinCaptureInfo", "vinScanMode", "workFile"}, nl = {191, 193, 193}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ BaseVinScanStepViewController<TView, TModel> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BaseVinScanStepViewController<TView, TModel> baseVinScanStepViewController, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = baseVinScanStepViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.downloadVehiclesWithBuildSheets(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController$getStandardVehicles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseVinScanStepViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController", f = "BaseVinScanStepViewController.kt", i = {0}, l = {176}, m = "getStandardVehicles", n = {"vin"}, nl = {-1}, s = {"L$0"}, v = 2)
    static final class C11191 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ BaseVinScanStepViewController<TView, TModel> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11191(BaseVinScanStepViewController<TView, TModel> baseVinScanStepViewController, Continuation<? super C11191> continuation) {
            super(continuation);
            this.this$0 = baseVinScanStepViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.getStandardVehicles(null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController$getStandardVehiclesWithBuildSheets$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseVinScanStepViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController", f = "BaseVinScanStepViewController.kt", i = {0, 0, 0, 1, 1, 1, 1, 1}, l = {234, 239}, m = "getStandardVehiclesWithBuildSheets", n = {"vinCaptureInfo", "vinScanMode", "workFile", "vinCaptureInfo", "vinScanMode", "workFile", "response", "vehicles"}, nl = {235, 246}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4"}, v = 2)
    static final class C11201 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ BaseVinScanStepViewController<TView, TModel> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11201(BaseVinScanStepViewController<TView, TModel> baseVinScanStepViewController, Continuation<? super C11201> continuation) {
            super(continuation);
            this.this$0 = baseVinScanStepViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.getStandardVehiclesWithBuildSheets(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController$onMultipleVehiclesDecoded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseVinScanStepViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController", f = "BaseVinScanStepViewController.kt", i = {0, 0, 0, 0}, l = {96}, m = "onMultipleVehiclesDecoded", n = {"vehicles", "vinCaptureInfo", "vinScanMode", "workFile"}, nl = {97}, s = {"L$0", "L$1", "L$2", "L$3"}, v = 2)
    static final class C11211 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ BaseVinScanStepViewController<TView, TModel> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11211(BaseVinScanStepViewController<TView, TModel> baseVinScanStepViewController, Continuation<? super C11211> continuation) {
            super(continuation);
            this.this$0 = baseVinScanStepViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.onMultipleVehiclesDecoded(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController$onSingleVehicleSelected$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseVinScanStepViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController", f = "BaseVinScanStepViewController.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {129, 134}, m = "onSingleVehicleSelected$suspendImpl", n = {"$this", "vehicle", "standardVehicle", "vinCaptureInfo", "vinScanMode", "selectedWF", "buildSheetApplied", "it", "$i$a$-let-BaseVinScanStepViewController$onSingleVehicleSelected$2", "$this", "vehicle", "standardVehicle", "vinCaptureInfo", "vinScanMode", "selectedWF", "buildSheetApplied"}, nl = {130, 153}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6"}, v = 2)
    static final class C11221<TView extends View, TModel extends BaseVinScanStepViewModel> extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ BaseVinScanStepViewController<TView, TModel> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11221(BaseVinScanStepViewController<TView, TModel> baseVinScanStepViewController, Continuation<? super C11221> continuation) {
            super(continuation);
            this.this$0 = baseVinScanStepViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseVinScanStepViewController.onSingleVehicleSelected$suspendImpl(this.this$0, null, null, null, null, null, this);
        }
    }

    public Object onSingleVehicleSelected(Vehicle vehicle, StandardVehicle standardVehicle, VinCaptureInfo vinCaptureInfo, VinScannerMode vinScannerMode, WorkFile workFile, Continuation<? super Unit> continuation) {
        return onSingleVehicleSelected$suspendImpl(this, vehicle, standardVehicle, vinCaptureInfo, vinScannerMode, workFile, continuation);
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
    }

    public /* synthetic */ BaseVinScanStepViewController(BaseActivity baseActivity, View view, BaseVinScanStepViewModel baseVinScanStepViewModel, INavigationController iNavigationController, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(baseActivity, view, baseVinScanStepViewModel, (i & 8) != 0 ? null : iNavigationController);
    }

    public final TModel getViewModel() {
        return this.viewModel;
    }

    public final void setViewModel(TModel tmodel) {
        Intrinsics.checkNotNullParameter(tmodel, "<set-?>");
        this.viewModel = tmodel;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseVinScanStepViewController(BaseActivity activity, TView view, TModel viewModel, INavigationController iNavigationController) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        BaseActivity baseActivity = activity;
        super(baseActivity, view, iNavigationController);
        this.viewModel = viewModel;
        this.baseLoadingVC = LoadingViewController.INSTANCE.create(baseActivity, BaseVinScanStepViewModelKt.createOpportunityMsg);
        this.vehicleService = this.viewModel.getVehicleService();
    }

    public final SelectWorkfileViewModel.Factory getSelectWorkfileViewModelFactory() {
        SelectWorkfileViewModel.Factory factory = this.selectWorkfileViewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("selectWorkfileViewModelFactory");
        return null;
    }

    public final void setSelectWorkfileViewModelFactory(SelectWorkfileViewModel.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.selectWorkfileViewModelFactory = factory;
    }

    public final VinScanProcessor.Factory getVinScanProcessorFactory() {
        VinScanProcessor.Factory factory = this.vinScanProcessorFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("vinScanProcessorFactory");
        return null;
    }

    public final void setVinScanProcessorFactory(VinScanProcessor.Factory factory) {
        Intrinsics.checkNotNullParameter(factory, "<set-?>");
        this.vinScanProcessorFactory = factory;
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

    public final EstimatingSessionManager getEstimateSessionManager() {
        EstimatingSessionManager estimatingSessionManager = this.estimateSessionManager;
        if (estimatingSessionManager != null) {
            return estimatingSessionManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("estimateSessionManager");
        return null;
    }

    public final void setEstimateSessionManager(EstimatingSessionManager estimatingSessionManager) {
        Intrinsics.checkNotNullParameter(estimatingSessionManager, "<set-?>");
        this.estimateSessionManager = estimatingSessionManager;
    }

    public final EstimatingApiProvider getEstimatingApiProvider() {
        EstimatingApiProvider estimatingApiProvider = this.estimatingApiProvider;
        if (estimatingApiProvider != null) {
            return estimatingApiProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("estimatingApiProvider");
        return null;
    }

    public final void setEstimatingApiProvider(EstimatingApiProvider estimatingApiProvider) {
        Intrinsics.checkNotNullParameter(estimatingApiProvider, "<set-?>");
        this.estimatingApiProvider = estimatingApiProvider;
    }

    public final WorkfileLockPromptProvider getWorkfileLockPromptProvider() {
        WorkfileLockPromptProvider workfileLockPromptProvider = this.workfileLockPromptProvider;
        if (workfileLockPromptProvider != null) {
            return workfileLockPromptProvider;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileLockPromptProvider");
        return null;
    }

    public final void setWorkfileLockPromptProvider(WorkfileLockPromptProvider workfileLockPromptProvider) {
        Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "<set-?>");
        this.workfileLockPromptProvider = workfileLockPromptProvider;
    }

    public final BuildSheetUtil getBuildSheetUtil() {
        BuildSheetUtil buildSheetUtil = this.buildSheetUtil;
        if (buildSheetUtil != null) {
            return buildSheetUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("buildSheetUtil");
        return null;
    }

    public final void setBuildSheetUtil(BuildSheetUtil buildSheetUtil) {
        Intrinsics.checkNotNullParameter(buildSheetUtil, "<set-?>");
        this.buildSheetUtil = buildSheetUtil;
    }

    public final LoadingViewController getBaseLoadingVC() {
        return this.baseLoadingVC;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        if ((this instanceof VinScannerViewController) || (this instanceof ManualVinViewController)) {
            return;
        }
        String str = this.title;
        if (str == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        setTitle(str);
        setHasMenuOptions(false);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDeactivated() {
        super.onDeactivated();
        if ((this instanceof VinScannerViewController) || (this instanceof ManualVinViewController)) {
            return;
        }
        this.keyboardManager.hideKeyboard();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object onMultipleVehiclesDecoded(List<? extends ITrimVehicle> list, VinCaptureInfo vinCaptureInfo, VinScannerMode vinScannerMode, WorkFile workFile, Continuation<? super Unit> continuation) {
        C11211 c11211;
        List<? extends ITrimVehicle> list2;
        VinCaptureInfo vinCaptureInfo2;
        VinScannerMode vinScannerMode2;
        WorkFile workFile2;
        if (continuation instanceof C11211) {
            c11211 = (C11211) continuation;
            if ((c11211.label & Integer.MIN_VALUE) != 0) {
                c11211.label -= Integer.MIN_VALUE;
            } else {
                c11211 = new C11211(this, continuation);
            }
        } else {
            c11211 = new C11211(this, continuation);
        }
        Object obj = c11211.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11211.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (getBuildSheetUtil().isBuildSheetsEnabled()) {
                try {
                    c11211.L$0 = list;
                    c11211.L$1 = vinCaptureInfo;
                    c11211.L$2 = vinScannerMode;
                    c11211.L$3 = workFile;
                    c11211.label = 1;
                    if (downloadVehiclesWithBuildSheets(vinCaptureInfo, vinScannerMode, workFile, c11211) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception unused) {
                    list2 = list;
                    vinCaptureInfo2 = vinCaptureInfo;
                    vinScannerMode2 = vinScannerMode;
                    workFile2 = workFile;
                    presentVehicleSelect(list2, vinCaptureInfo2, vinScannerMode2, (ISelectVehicleModelDelegate) (this instanceof ISelectVehicleModelDelegate ? this : null), workFile2);
                }
            } else {
                presentVehicleSelect(list, vinCaptureInfo, vinScannerMode, (ISelectVehicleModelDelegate) (this instanceof ISelectVehicleModelDelegate ? this : null), workFile);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            WorkFile workFile3 = (WorkFile) c11211.L$3;
            vinScannerMode2 = (VinScannerMode) c11211.L$2;
            VinCaptureInfo vinCaptureInfo3 = (VinCaptureInfo) c11211.L$1;
            List<? extends ITrimVehicle> list3 = (List) c11211.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception unused2) {
                workFile2 = workFile3;
                vinCaptureInfo2 = vinCaptureInfo3;
                list2 = list3;
                presentVehicleSelect(list2, vinCaptureInfo2, vinScannerMode2, (ISelectVehicleModelDelegate) (this instanceof ISelectVehicleModelDelegate ? this : null), workFile2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x013c, code lost:
    
        if (((com.cccis.cccone.views.vinScan.selectModel.ISelectVehicleModelDelegate) r11).onVehicleSelected(r13, r10, r9, r1, r5) == r6) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r22v0, types: [com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController, com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController<TView extends android.view.View, TModel extends com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModel>, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ <TView extends android.view.View, TModel extends com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModel> java.lang.Object onSingleVehicleSelected$suspendImpl(com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController<TView, TModel> r22, com.cccis.cccone.p002domainobjects.Vehicle r23, com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle r24, com.cccis.framework.barcodeScanner.VinCaptureInfo r25, com.cccis.cccone.views.vinScan.vinCapture.VinScannerMode r26, com.cccis.cccone.p002domainobjects.WorkFile r27, kotlin.coroutines.Continuation<? super kotlin.Unit> r28) {
        /*
            Method dump skipped, instruction units count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController.onSingleVehicleSelected$suspendImpl(com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController, com.cccis.cccone.domainobjects.Vehicle, com.cccis.cccone.domainobjects.vehicle.StandardVehicle, com.cccis.framework.barcodeScanner.VinCaptureInfo, com.cccis.cccone.views.vinScan.vinCapture.VinScannerMode, com.cccis.cccone.domainobjects.WorkFile, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void onEmptyResult() {
        LoadingViewController.hide$default(this.baseLoadingVC, false, null, 3, null);
        this.appDialog.displayAlertBar("VIN does not match any valid pattern", Strings.VIN_DECODE_ERROR_TITLE, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.f$0.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_ERROR_VINDECODE, EventNames.EVENT_NAME_ERROR_VIN_INVALID_PATTERN_MATCH, "manual");
            }
        });
    }

    public final Object getStandardVehicle(String str, Continuation<? super StandardVehicle> continuation) {
        LoadingViewController.show$default(this.baseLoadingVC, BaseVinScanStepViewModelKt.decodeMsg, null, 2, null);
        return this.vehicleService.getStandardVehicle(str, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object getStandardVehicles(String str, Continuation<? super List<StandardVehicle>> continuation) {
        C11191 c11191;
        if (continuation instanceof C11191) {
            c11191 = (C11191) continuation;
            if ((c11191.label & Integer.MIN_VALUE) != 0) {
                c11191.label -= Integer.MIN_VALUE;
            } else {
                c11191 = new C11191(this, continuation);
            }
        } else {
            c11191 = new C11191(this, continuation);
        }
        Object standardVehicles = c11191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c11191.label;
        if (i == 0) {
            ResultKt.throwOnFailure(standardVehicles);
            LoadingViewController.show$default(this.baseLoadingVC, BaseVinScanStepViewModelKt.decodeMsg, null, 2, null);
            IVehicleService iVehicleService = this.vehicleService;
            c11191.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c11191.label = 1;
            standardVehicles = iVehicleService.getStandardVehicles(str, false, c11191);
            if (standardVehicles == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(standardVehicles);
        }
        return ((StandardVehicleResponse) standardVehicles).getStandardVehicles();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00af, code lost:
    
        if (r11 == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00dc, code lost:
    
        if (r2.hideAsync(r0) == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController, com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController<TView extends android.view.View, TModel extends com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModel>] */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.cccis.framework.barcodeScanner.VinCaptureInfo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object downloadVehiclesWithBuildSheets(com.cccis.framework.barcodeScanner.VinCaptureInfo r11, com.cccis.cccone.views.vinScan.vinCapture.VinScannerMode r12, com.cccis.cccone.p002domainobjects.WorkFile r13, kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController.downloadVehiclesWithBuildSheets(com.cccis.framework.barcodeScanner.VinCaptureInfo, com.cccis.cccone.views.vinScan.vinCapture.VinScannerMode, com.cccis.cccone.domainobjects.WorkFile, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void presentVehicleSelect(List<? extends ITrimVehicle> vehicles, VinCaptureInfo vinCaptureInfo, VinScannerMode vinScanMode, ISelectVehicleModelDelegate delegate, WorkFile selectedWorkFile) {
        Intrinsics.checkNotNullParameter(vehicles, "vehicles");
        Intrinsics.checkNotNullParameter(vinCaptureInfo, "vinCaptureInfo");
        Intrinsics.checkNotNullParameter(vinScanMode, "vinScanMode");
        INavigationController navigator = getNavigator();
        if (navigator != null) {
            SelectVehicleModelViewController.Companion factory = SelectVehicleModelViewController.INSTANCE;
            TActivity activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            INavigationController navigator2 = getNavigator();
            Intrinsics.checkNotNull(navigator2);
            BuildSheetInfo buildSheetInfo = this.viewModel.getBuildSheetInfo();
            IAnalyticsService analyticsService = this.analyticsService;
            Intrinsics.checkNotNullExpressionValue(analyticsService, "analyticsService");
            navigator.pushViewController(factory.createInstance((BaseActivity) activity, navigator2, vehicles, vinCaptureInfo, vinScanMode, buildSheetInfo, delegate, analyticsService, getAppViewModel(), selectedWorkFile, getEstimatingApiProvider(), getEstimateSessionManager(), getWorkfileLockPromptProvider(), getBuildSheetUtil()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00da, code lost:
    
        if (r1.onGetStandardVehiclesWithBuildSheetsSuccess(r2, r3, r10, r5, r6, r4) == r0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getStandardVehiclesWithBuildSheets(com.cccis.framework.barcodeScanner.VinCaptureInfo r10, com.cccis.cccone.views.vinScan.vinCapture.VinScannerMode r11, com.cccis.cccone.p002domainobjects.WorkFile r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController.getStandardVehiclesWithBuildSheets(com.cccis.framework.barcodeScanner.VinCaptureInfo, com.cccis.cccone.views.vinScan.vinCapture.VinScannerMode, com.cccis.cccone.domainobjects.WorkFile, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onGetStandardVehiclesWithBuildSheetsSuccess(String str, List<StandardVehicle> list, VinCaptureInfo vinCaptureInfo, VinScannerMode vinScannerMode, WorkFile workFile, Continuation<? super Unit> continuation) {
        if (list.size() > 1) {
            presentVehicleSelect(list, vinCaptureInfo, vinScannerMode, (ISelectVehicleModelDelegate) (this instanceof ISelectVehicleModelDelegate ? this : null), workFile);
        } else if (list.size() == 1) {
            StandardVehicle standardVehicle = (StandardVehicle) CollectionsKt.first((List) list);
            BuildSheetInfo buildSheetInfo = this.viewModel.getBuildSheetInfo();
            if (buildSheetInfo != null ? Intrinsics.areEqual(buildSheetInfo.isConfidenceHigh(), Boxing.boxBoolean(false)) : false) {
                this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, EventNames.EVENT_NAME_BUILD_SHEET_VIN_NOT_CONFIDENT, BaseVinScanStepViewControllerKt.toAnalyticsLabel(vinScannerMode, workFile));
                int size = this.viewModel.getVinDecodeVehicles().size();
                TModel tmodel = this.viewModel;
                if (size > 1) {
                    List<VinDecodeVehicle> vinDecodeVehicles = tmodel.getVinDecodeVehicles();
                    ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(vinDecodeVehicles, 10));
                    Iterator<T> it = vinDecodeVehicles.iterator();
                    while (it.hasNext()) {
                        arrayList.add(VinDecodeVehicle_ExtKt.toStandardVehicle((VinDecodeVehicle) it.next()));
                    }
                    presentVehicleSelect(arrayList, vinCaptureInfo, vinScannerMode, (ISelectVehicleModelDelegate) (this instanceof ISelectVehicleModelDelegate ? this : null), workFile);
                } else if (tmodel.getVinDecodeVehicles().size() == 1) {
                    Vehicle vehicle = standardVehicle.toVehicle(str);
                    vehicle.isVehicleDecodedFromVin = true;
                    Object objOnSingleVehicleSelected = onSingleVehicleSelected(vehicle, standardVehicle, vinCaptureInfo, vinScannerMode, workFile, continuation);
                    return objOnSingleVehicleSelected == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnSingleVehicleSelected : Unit.INSTANCE;
                }
            } else {
                Vehicle vehicle2 = standardVehicle.toVehicle(str);
                vehicle2.isVehicleDecodedFromVin = true;
                Object objOnSingleVehicleSelected2 = onSingleVehicleSelected(vehicle2, standardVehicle, vinCaptureInfo, vinScannerMode, workFile, continuation);
                return objOnSingleVehicleSelected2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOnSingleVehicleSelected2 : Unit.INSTANCE;
            }
        } else {
            onEmptyResult();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController$applyBuildSheet$2, reason: invalid class name */
    /* JADX INFO: compiled from: BaseVinScanStepViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController$applyBuildSheet$2", f = "BaseVinScanStepViewController.kt", i = {0, 1, 1, 2, 2}, l = {332, 348, 351}, m = "invokeSuspend", n = {"buildSheetApplied", "cancellationEx", "buildSheetApplied", "ex", "buildSheetApplied"}, nl = {334, 349, 352}, s = {"I$0", "L$0", "I$0", "L$0", "I$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $label;
        final /* synthetic */ StandardVehicle $standardVehicle;
        final /* synthetic */ Vehicle $vehicle;
        final /* synthetic */ WorkFile $workfile;
        int I$0;
        Object L$0;
        int label;
        final /* synthetic */ BaseVinScanStepViewController<TView, TModel> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(BaseVinScanStepViewController<TView, TModel> baseVinScanStepViewController, WorkFile workFile, Vehicle vehicle, StandardVehicle standardVehicle, String str, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = baseVinScanStepViewController;
            this.$workfile = workFile;
            this.$vehicle = vehicle;
            this.$standardVehicle = standardVehicle;
            this.$label = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$workfile, this.$vehicle, this.$standardVehicle, this.$label, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:45:0x00ec  */
        /* JADX WARN: Code duplicated, block: B:50:0x00f8  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v10 */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r12v10 */
        /* JADX WARN: Type inference failed for: r12v12, types: [int] */
        /* JADX WARN: Type inference failed for: r12v17, types: [boolean] */
        /* JADX WARN: Type inference failed for: r12v20 */
        /* JADX WARN: Type inference failed for: r12v21 */
        /* JADX WARN: Type inference failed for: r12v4 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Exception e;
            ?? BooleanValue;
            int i;
            ?? r0;
            int i2;
            BaseVinScanStepViewController<TView, TModel> baseVinScanStepViewController;
            ?? r1;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i3 = this.label;
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(obj);
                    LoadingViewController.show$default(this.this$0.getBaseLoadingVC(), this.this$0.getViewModel().getBuildSheetTitle(), null, 2, null);
                    try {
                        this.I$0 = 0;
                        this.label = 1;
                        obj = this.this$0.getViewModel().tryApplyBuildSheet(this.$workfile, this.$vehicle, this.$standardVehicle, this);
                        if (obj != coroutine_suspended) {
                            i = 0;
                        }
                    } catch (CancellationException e2) {
                        e = e2;
                        i = 0;
                        this.L$0 = SpillingKt.nullOutSpilledVariable(e);
                        this.I$0 = i;
                        this.label = 2;
                        if (this.this$0.getBaseLoadingVC().hideAsync(this) != coroutine_suspended) {
                            i2 = i;
                            Tracer.traceInfo("Apply build sheets was cancelled by user", new Object[0]);
                            r1 = i2;
                            BooleanValue = r1;
                            return Boxing.boxBoolean(BooleanValue != 0);
                        }
                        return coroutine_suspended;
                    } catch (Exception e3) {
                        e = e3;
                        BooleanValue = 0;
                        this.L$0 = e;
                        this.I$0 = BooleanValue;
                        this.label = 3;
                        if (this.this$0.getBaseLoadingVC().hideAsync(this) != coroutine_suspended) {
                            r0 = BooleanValue;
                            Exception exc = e;
                            Tracer.traceError(exc, "An error occurred while trying to apply build sheet", new Object[0]);
                            ((BaseVinScanStepViewController) this.this$0).analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, EventNames.EVENT_NAME_BUILD_SHEET_ERROR_APPLY, ErrorAnalyticsLabelKt.getErrorAnalyticsLabel(exc));
                            r1 = r0;
                            BooleanValue = r1;
                            return Boxing.boxBoolean(BooleanValue != 0);
                        }
                        return coroutine_suspended;
                    }
                    return coroutine_suspended;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        int i4 = this.I$0;
                        ResultKt.throwOnFailure(obj);
                        i2 = i4;
                        Tracer.traceInfo("Apply build sheets was cancelled by user", new Object[0]);
                        r1 = i2;
                        BooleanValue = r1;
                        return Boxing.boxBoolean(BooleanValue != 0);
                    }
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i5 = this.I$0;
                    e = (Exception) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    r0 = i5;
                    Exception exc2 = e;
                    Tracer.traceError(exc2, "An error occurred while trying to apply build sheet", new Object[0]);
                    ((BaseVinScanStepViewController) this.this$0).analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, EventNames.EVENT_NAME_BUILD_SHEET_ERROR_APPLY, ErrorAnalyticsLabelKt.getErrorAnalyticsLabel(exc2));
                    r1 = r0;
                    BooleanValue = r1;
                    return Boxing.boxBoolean(BooleanValue != 0);
                }
                i = this.I$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (CancellationException e4) {
                    e = e4;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(e);
                    this.I$0 = i;
                    this.label = 2;
                    if (this.this$0.getBaseLoadingVC().hideAsync(this) != coroutine_suspended) {
                        i2 = i;
                        Tracer.traceInfo("Apply build sheets was cancelled by user", new Object[0]);
                        r1 = i2;
                        BooleanValue = r1;
                        return Boxing.boxBoolean(BooleanValue != 0);
                    }
                    return coroutine_suspended;
                } catch (Exception e5) {
                    int i6 = i;
                    e = e5;
                    BooleanValue = i6 == true ? 1 : 0;
                    this.L$0 = e;
                    this.I$0 = BooleanValue;
                    this.label = 3;
                    if (this.this$0.getBaseLoadingVC().hideAsync(this) != coroutine_suspended) {
                        r0 = BooleanValue;
                        Exception exc3 = e;
                        Tracer.traceError(exc3, "An error occurred while trying to apply build sheet", new Object[0]);
                        ((BaseVinScanStepViewController) this.this$0).analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, EventNames.EVENT_NAME_BUILD_SHEET_ERROR_APPLY, ErrorAnalyticsLabelKt.getErrorAnalyticsLabel(exc3));
                        r1 = r0;
                        BooleanValue = r1;
                        return Boxing.boxBoolean(BooleanValue != 0);
                    }
                    return coroutine_suspended;
                }
                if (BooleanValue != 0) {
                    ((BaseVinScanStepViewController) baseVinScanStepViewController).analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, EventNames.EVENT_NAME_BUILD_SHEET_APPLY_SUCCESS, this.$label);
                } else {
                    ((BaseVinScanStepViewController) baseVinScanStepViewController).analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, EventNames.EVENT_NAME_BUILD_SHEET_APPLY_NOT_USED, this.$label);
                }
            } catch (CancellationException e6) {
                i = BooleanValue == true ? 1 : 0;
                e = e6;
                this.L$0 = SpillingKt.nullOutSpilledVariable(e);
                this.I$0 = i;
                this.label = 2;
                if (this.this$0.getBaseLoadingVC().hideAsync(this) != coroutine_suspended) {
                    i2 = i;
                    Tracer.traceInfo("Apply build sheets was cancelled by user", new Object[0]);
                    r1 = i2;
                    BooleanValue = r1;
                }
                return coroutine_suspended;
            } catch (Exception e7) {
                e = e7;
                this.L$0 = e;
                this.I$0 = BooleanValue;
                this.label = 3;
                if (this.this$0.getBaseLoadingVC().hideAsync(this) != coroutine_suspended) {
                    r0 = BooleanValue;
                    Exception exc4 = e;
                    Tracer.traceError(exc4, "An error occurred while trying to apply build sheet", new Object[0]);
                    ((BaseVinScanStepViewController) this.this$0).analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, EventNames.EVENT_NAME_BUILD_SHEET_ERROR_APPLY, ErrorAnalyticsLabelKt.getErrorAnalyticsLabel(exc4));
                    r1 = r0;
                    BooleanValue = r1;
                }
                return coroutine_suspended;
            }
            BooleanValue = ((Boolean) obj).booleanValue();
            baseVinScanStepViewController = this.this$0;
            return Boxing.boxBoolean(BooleanValue != 0);
        }
    }

    public final Object applyBuildSheet(WorkFile workFile, Vehicle vehicle, StandardVehicle standardVehicle, String str, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(this, workFile, vehicle, standardVehicle, str, null), continuation);
    }
}
