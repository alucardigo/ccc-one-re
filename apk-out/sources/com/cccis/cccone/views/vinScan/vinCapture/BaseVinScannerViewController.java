package com.cccis.cccone.views.vinScan.vinCapture;

import android.content.DialogInterface;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.runtime.ComposerKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.businessLogic.WorkfileBusinessLogic;
import com.cccis.cccone.businessLogic.WorkfileState;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.VinDecodeVehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.views.vinScan.AddVinToWorkfileSource;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModel;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModelKt;
import com.cccis.cccone.views.vinScan.selectModel.ISelectVehicleModelDelegate;
import com.cccis.cccone.views.workFile.events.VehicleChanged;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.framework.barcodeScanner.VinCaptureInfo;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.Overlay;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.squareup.otto.Bus;
import external.sdk.pendo.io.mozilla.javascript.Token;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: BaseVinScanViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u0002*\b\b\u0001\u0010\u0003*\u00020\u00042\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u0002H\u00030\u00052\u00020\u0006BK\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\u0006\u0010\f\u001a\u00028\u0001\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J&\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010\f\u001a\u00020+H\u0084@¢\u0006\u0002\u0010,J\u001a\u0010-\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u0010)\u001a\u00020*H\u0002J\b\u00100\u001a\u00020&H\u0014J\b\u00101\u001a\u00020&H\u0016J\b\u00102\u001a\u00020&H\u0016J(\u00103\u001a\u00020&2\u0006\u0010)\u001a\u00020*2\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u000209J\b\u0010:\u001a\u00020&H\u0002J\u001a\u0010;\u001a\u00020&2\b\u0010.\u001a\u0004\u0018\u00010/2\u0006\u0010)\u001a\u00020*H\u0002J\b\u0010<\u001a\u00020&H\u0016J\u0010\u0010=\u001a\u00020&2\u0006\u0010>\u001a\u00020?H\u0004J0\u0010@\u001a\u00020&2\u0006\u0010)\u001a\u00020*2\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u000209H\u0096@¢\u0006\u0002\u0010AR\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010#\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006B"}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/BaseVinScannerViewController;", "TView", "Landroid/view/View;", "TModel", "Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewModel;", "Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewController;", "Lcom/cccis/cccone/views/vinScan/selectModel/ISelectVehicleModelDelegate;", "vinScanMode", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", Promotion.ACTION_VIEW, "viewModel", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "workFileIdToUpdate", "", "addVinSource", "Lcom/cccis/cccone/views/vinScan/AddVinToWorkfileSource;", "workFileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "<init>", "(Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;Lcom/cccis/framework/ui/android/BaseActivity;Landroid/view/View;Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewModel;Lcom/cccis/framework/ui/android/INavigationController;Ljava/lang/Long;Lcom/cccis/cccone/views/vinScan/AddVinToWorkfileSource;Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;)V", "errorOverlay", "Lcom/cccis/framework/ui/android/Overlay;", "getErrorOverlay", "()Lcom/cccis/framework/ui/android/Overlay;", "setErrorOverlay", "(Lcom/cccis/framework/ui/android/Overlay;)V", "workFile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "getWorkFile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "workFileBusinessLogic", "Lcom/cccis/cccone/businessLogic/WorkfileBusinessLogic;", "nextVC", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "decodeVinAsync", "", "vin", "", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewModel;", "(Ljava/lang/String;Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerViewModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDecodeVinSuccess", "result", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinDecodeResult;", "onDispose", "onNavAway", "onDecodeErrorDismissHandler", "onVehicleDecoded", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "standardVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "buildSheetApplied", "", "trackAddVinSource", "logVinDecodeResult", "onResume", "hideTorchMenuItem", "menu", "Landroid/view/Menu;", "onVehicleSelected", "(Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lcom/cccis/cccone/domainobjects/Vehicle;Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class BaseVinScannerViewController<TView extends View, TModel extends BaseVinScanStepViewModel> extends BaseVinScanStepViewController<TView, TModel> implements ISelectVehicleModelDelegate {
    public static final int $stable = 8;
    private final AddVinToWorkfileSource addVinSource;
    private Overlay errorOverlay;
    private ActivityViewController<?, ?> nextVC;
    private final VinScannerMode vinScanMode;
    private final WorkFile workFile;
    private WorkfileBusinessLogic workFileBusinessLogic;
    private final IWorkfileRepository workFileRepository;

    /* JADX INFO: compiled from: BaseVinScanViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AddVinToWorkfileSource.values().length];
            try {
                iArr[AddVinToWorkfileSource.VehicleTab.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AddVinToWorkfileSource.OptionTab.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AddVinToWorkfileSource.WorkfileMenu.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController$decodeVinAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: BaseVinScanViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController", f = "BaseVinScanViewController.kt", i = {0, 0, 0}, l = {55}, m = "decodeVinAsync", n = {"vin", "vinCaptureInfo", "viewModel"}, nl = {56}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ BaseVinScannerViewController<TView, TModel> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(BaseVinScannerViewController<TView, TModel> baseVinScannerViewController, Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
            this.this$0 = baseVinScannerViewController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.decodeVinAsync(null, null, null, this);
        }
    }

    public void onDecodeErrorDismissHandler() {
    }

    public void onNavAway() {
    }

    @Override // com.cccis.cccone.views.vinScan.selectModel.ISelectVehicleModelDelegate
    public Object onVehicleSelected(VinCaptureInfo vinCaptureInfo, Vehicle vehicle, StandardVehicle standardVehicle, boolean z, Continuation<? super Unit> continuation) {
        return onVehicleSelected$suspendImpl(this, vinCaptureInfo, vehicle, standardVehicle, z, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseVinScannerViewController(VinScannerMode vinScanMode, BaseActivity activity, TView view, TModel viewModel, INavigationController navigator, Long l, AddVinToWorkfileSource addVinToWorkfileSource, IWorkfileRepository workFileRepository) {
        super(activity, view, viewModel, navigator);
        Intrinsics.checkNotNullParameter(vinScanMode, "vinScanMode");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(workFileRepository, "workFileRepository");
        this.vinScanMode = vinScanMode;
        this.addVinSource = addVinToWorkfileSource;
        this.workFileRepository = workFileRepository;
        this.workFile = IWorkfileRepository.getWorkfile$default(workFileRepository, l != null ? l.longValue() : -1L, false, 2, null);
    }

    public final Overlay getErrorOverlay() {
        return this.errorOverlay;
    }

    public final void setErrorOverlay(Overlay overlay) {
        this.errorOverlay = overlay;
    }

    public final WorkFile getWorkFile() {
        return this.workFile;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    protected final Object decodeVinAsync(String str, VinCaptureInfo vinCaptureInfo, VinScannerViewModel vinScannerViewModel, Continuation<? super Unit> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(this, continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(this, continuation);
        }
        Object objDecodeVinAsync = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objDecodeVinAsync);
                LoadingViewController.show$default(getBaseLoadingVC(), BaseVinScanStepViewModelKt.decodeMsg, null, 2, null);
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$1 = vinCaptureInfo;
                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(vinScannerViewModel);
                anonymousClass1.label = 1;
                objDecodeVinAsync = vinScannerViewModel.decodeVinAsync(str, vinCaptureInfo, anonymousClass1);
                if (objDecodeVinAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                vinCaptureInfo = (VinCaptureInfo) anonymousClass1.L$1;
                ResultKt.throwOnFailure(objDecodeVinAsync);
            }
            this.errorOverlay = null;
            onDecodeVinSuccess((VinDecodeResult) objDecodeVinAsync, vinCaptureInfo);
            return Unit.INSTANCE;
        } catch (Exception e) {
            getBaseLoadingVC().hide(new Action() { // from class: com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController$$ExternalSyntheticLambda0
                @Override // com.cccis.framework.core.common.objectmodel.Action
                public final void invoke() {
                    this.f$0.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_ERROR_VINDECODE, EventNames.EVENT_NAME_ERROR_VIN_UNABLE_TO_DECODE, null);
                }
            });
            throw e;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController$onDecodeVinSuccess$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseVinScanViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController$onDecodeVinSuccess$1", f = "BaseVinScanViewController.kt", i = {1, 3, 3, 3, 4, 4}, l = {86, 93, 101, 113, 147, 159, Token.TAGGED_TEMPLATE_LITERAL}, m = "invokeSuspend", n = {"ex", "vinDecodeVehicle", "stdVehicle", "vehicle", "stdVehicle", "vehicle"}, nl = {91, 101, 108, 121, 156, Token.METHOD, 175}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1"}, v = 2)
    static final class C11311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ VinDecodeResult $result;
        final /* synthetic */ VinCaptureInfo $vinCaptureInfo;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ BaseVinScannerViewController<TView, TModel> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11311(BaseVinScannerViewController<TView, TModel> baseVinScannerViewController, VinDecodeResult vinDecodeResult, VinCaptureInfo vinCaptureInfo, Continuation<? super C11311> continuation) {
            super(2, continuation);
            this.this$0 = baseVinScannerViewController;
            this.$result = vinDecodeResult;
            this.$vinCaptureInfo = vinCaptureInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11311(this.this$0, this.$result, this.$vinCaptureInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11311) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00af, code lost:
        
            if (r8.downloadVehiclesWithBuildSheets(r19.$vinCaptureInfo, ((com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController) r8).vinScanMode, r19.this$0.getWorkFile(), r19) == r2) goto L67;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x0319, code lost:
        
            if (r19.this$0.getBaseLoadingVC().hideAsync(r19) == r2) goto L67;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 874
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController.C11311.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    private final void onDecodeVinSuccess(VinDecodeResult result, VinCaptureInfo vinCaptureInfo) {
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new C11311(this, result, vinCaptureInfo, null), 3, null);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDispose() {
        getBaseLoadingVC().dispose();
        super.onDispose();
    }

    public final void onVehicleDecoded(VinCaptureInfo vinCaptureInfo, Vehicle vehicle, StandardVehicle standardVehicle, boolean buildSheetApplied) {
        Intrinsics.checkNotNullParameter(vinCaptureInfo, "vinCaptureInfo");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        trackAddVinSource();
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new C11321(this, vinCaptureInfo, buildSheetApplied, vehicle, standardVehicle, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController$onVehicleDecoded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BaseVinScanViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController$onVehicleDecoded$1", f = "BaseVinScanViewController.kt", i = {}, l = {ComposerKt.compositionLocalMapKey}, m = "invokeSuspend", n = {}, nl = {201}, s = {}, v = 2)
    static final class C11321 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $buildSheetApplied;
        final /* synthetic */ StandardVehicle $standardVehicle;
        final /* synthetic */ Vehicle $vehicle;
        final /* synthetic */ VinCaptureInfo $vinCaptureInfo;
        int label;
        final /* synthetic */ BaseVinScannerViewController<TView, TModel> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11321(BaseVinScannerViewController<TView, TModel> baseVinScannerViewController, VinCaptureInfo vinCaptureInfo, boolean z, Vehicle vehicle, StandardVehicle standardVehicle, Continuation<? super C11321> continuation) {
            super(2, continuation);
            this.this$0 = baseVinScannerViewController;
            this.$vinCaptureInfo = vinCaptureInfo;
            this.$buildSheetApplied = z;
            this.$vehicle = vehicle;
            this.$standardVehicle = standardVehicle;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11321(this.this$0, this.$vinCaptureInfo, this.$buildSheetApplied, this.$vehicle, this.$standardVehicle, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11321) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WorkfileState workfileState;
            WorkFileModel value;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.label = 1;
                    obj = this.this$0.getVinScanProcessorFactory().createInstance(this.$vinCaptureInfo, this.this$0.getWorkFile()).addVinImageAsync(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                WorkFile workFile = (WorkFile) obj;
                workFile.buildSheetApplied = Boxing.boxBoolean(this.$buildSheetApplied);
                ((BaseVinScannerViewController) this.this$0).workFileBusinessLogic = new WorkfileBusinessLogic(workFile, ((BaseVinScannerViewController) this.this$0).workFileRepository);
                WorkfileBusinessLogic workfileBusinessLogic = ((BaseVinScannerViewController) this.this$0).workFileBusinessLogic;
                if (workfileBusinessLogic != null) {
                    workfileBusinessLogic.updateVehicleInfoFromVinDecode(this.$vehicle, this.$vinCaptureInfo.getVin());
                }
                Bus bus = ((BaseVinScannerViewController) this.this$0).eventBus;
                WorkfileBusinessLogic workfileBusinessLogic2 = ((BaseVinScannerViewController) this.this$0).workFileBusinessLogic;
                Object obj2 = null;
                Vehicle vehicleInfo = (workfileBusinessLogic2 == null || (workfileState = workfileBusinessLogic2.getWorkfileState()) == null || (value = workfileState.getValue()) == null) ? null : value.getVehicleInfo();
                StandardVehicle standardVehicle = this.$standardVehicle;
                AddVinToWorkfileSource addVinToWorkfileSource = ((BaseVinScannerViewController) this.this$0).addVinSource;
                List<WorkFileAttachment> attachments = workFile.attachments;
                Intrinsics.checkNotNullExpressionValue(attachments, "attachments");
                for (Object obj3 : attachments) {
                    if (((WorkFileAttachment) obj3).classification == AttachmentClassificationType.VinNumber) {
                        obj2 = obj3;
                        break;
                    }
                }
                bus.post(new VehicleChanged(vehicleInfo, standardVehicle, addVinToWorkfileSource, (WorkFileAttachment) obj2, this.$buildSheetApplied));
                ((BaseActivity) ((BaseVinScannerViewController) this.this$0).activity).finishAfterTransition();
            } catch (Exception e) {
                BaseVinScannerViewController<TView, TModel> baseVinScannerViewController = this.this$0;
                String message = e.getMessage();
                final BaseVinScannerViewController<TView, TModel> baseVinScannerViewController2 = this.this$0;
                baseVinScannerViewController.setErrorOverlay(((BaseVinScannerViewController) baseVinScannerViewController).appDialog.displayError(e, message, Strings.VIN_SAVE_ERROR_TITLE, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController$onVehicleDecoded$1$$ExternalSyntheticLambda0
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        baseVinScannerViewController2.setErrorOverlay(null);
                    }
                }));
            }
            return Unit.INSTANCE;
        }
    }

    private final void trackAddVinSource() {
        AddVinToWorkfileSource addVinToWorkfileSource = this.addVinSource;
        int i = addVinToWorkfileSource == null ? -1 : WhenMappings.$EnumSwitchMapping$0[addVinToWorkfileSource.ordinal()];
        if (i != -1) {
            if (i == 1) {
                this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, EventNames.EVENT_NAME_VEHICLE_VIN_ADDED, null);
            } else if (i == 2) {
                this.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_NAME_VEHICLE, EventNames.EVENT_NAME_VEHICLE_VIN_ADDED, null);
            } else {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                this.analyticsService.mo11317trackEvent("Workfile", EventNames.EVENT_NAME_MENU_VIN_ADDED, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logVinDecodeResult(VinDecodeResult result, VinCaptureInfo vinCaptureInfo) {
        List<VinDecodeVehicle> vehicles;
        String str;
        Class<?> cls;
        String simpleName = (result == null || (cls = result.getClass()) == null) ? null : cls.getSimpleName();
        String string = vinCaptureInfo.getCaptureMode().toString();
        String vin = vinCaptureInfo.getVin();
        boolean z = result instanceof VinDecodeResult.ExistingWorkfiles;
        if (z) {
            vehicles = ((VinDecodeResult.ExistingWorkfiles) result).getVehicles();
        } else {
            vehicles = result instanceof VinDecodeResult.MultipleVehicles ? ((VinDecodeResult.MultipleVehicles) result).getVehicles() : null;
        }
        List<WorkFile> workfiles = z ? ((VinDecodeResult.ExistingWorkfiles) result).getWorkfiles() : null;
        VinDecodeVehicle vehicle = result instanceof VinDecodeResult.SingleVehicle ? ((VinDecodeResult.SingleVehicle) result).getVehicle() : null;
        if (workfiles != null && vehicles != null) {
            str = "workfiles=" + workfiles.size() + " vehicles=" + vehicles.size();
        } else if (vehicles != null) {
            str = "vehicles=" + vehicles.size();
        } else if (vehicle != null) {
            str = "single-vehicle";
        } else {
            str = "";
        }
        Tracer.traceDebug("vin-decoded: mode=" + string + " result=" + simpleName + " vin=" + vin + ServerSentEventKt.SPACE + str, new Object[0]);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onResume() {
        Overlay overlay = this.errorOverlay;
        if (overlay != null) {
            overlay.dismiss();
        }
        this.errorOverlay = null;
        super.onResume();
    }

    protected final void hideTorchMenuItem(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        MenuItem menuItemFindItem = menu.findItem(R.id.action_torch);
        if (menuItemFindItem != null) {
            menuItemFindItem.setVisible(false);
        }
    }

    static /* synthetic */ <TView extends View, TModel extends BaseVinScanStepViewModel> Object onVehicleSelected$suspendImpl(BaseVinScannerViewController<TView, TModel> baseVinScannerViewController, VinCaptureInfo vinCaptureInfo, Vehicle vehicle, StandardVehicle standardVehicle, boolean z, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}
