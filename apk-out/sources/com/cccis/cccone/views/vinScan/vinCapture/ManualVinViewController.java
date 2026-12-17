package com.cccis.cccone.views.vinScan.vinCapture;

import android.content.DialogInterface;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.Menu;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.constants.Strings;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.vehicle.StandardVehicle;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.views.vinScan.AddVinToWorkfileSource;
import com.cccis.framework.barcodeScanner.VinCaptureInfo;
import com.cccis.framework.barcodeScanner.errors.VinDecodeError;
import com.cccis.framework.barcodeScanner.errors.VinDecodeErrorType;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.tools.EditTextRequestFocusController;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.tools.ExceptionUtilExtensions;
import com.cccis.framework.ui.R;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.Overlay;
import com.google.android.gms.analytics.ecommerce.Promotion;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ManualVinViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005BK\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\b\u0010\u001c\u001a\u00020\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u001dH\u0014J\b\u0010\u001f\u001a\u00020\u001dH\u0014J\u0010\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016J0\u0010$\u001a\u00020\u001d2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020!H\u0096@¢\u0006\u0002\u0010,J(\u0010-\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u000201H\u0016J(\u00104\u001a\u00020\u001d2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00105\u001a\u0002012\u0006\u00102\u001a\u000201H\u0016J\u0010\u00106\u001a\u00020\u001d2\u0006\u0010.\u001a\u000207H\u0016J\"\u00108\u001a\u00020!2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u0002012\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J\u0016\u0010>\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020@H\u0082@¢\u0006\u0002\u0010AJ\u0010\u0010B\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020@H\u0002J\b\u0010D\u001a\u00020\u001dH\u0002J\b\u0010E\u001a\u00020\u001dH\u0016J\b\u0010F\u001a\u00020\u001dH\u0016J\b\u0010G\u001a\u00020\u001dH\u0016J\b\u0010H\u001a\u00020\u001dH\u0016R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006I"}, d2 = {"Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinViewController;", "Lcom/cccis/cccone/views/vinScan/vinCapture/BaseVinScannerViewController;", "Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinView;", "Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinViewModel;", "Landroid/text/TextWatcher;", "Landroid/widget/TextView$OnEditorActionListener;", "vinScanMode", "Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", Promotion.ACTION_VIEW, "viewModel", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "workFileIdToUpdate", "", "addVinSource", "Lcom/cccis/cccone/views/vinScan/AddVinToWorkfileSource;", "workFileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "<init>", "(Lcom/cccis/cccone/views/vinScan/vinCapture/VinScannerMode;Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinView;Lcom/cccis/cccone/views/vinScan/vinCapture/ManualVinViewModel;Lcom/cccis/framework/ui/android/INavigationController;Ljava/lang/Long;Lcom/cccis/cccone/views/vinScan/AddVinToWorkfileSource;Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;)V", "editTextRequestFocusController", "Lcom/cccis/framework/core/android/tools/EditTextRequestFocusController;", "getEditTextRequestFocusController", "()Lcom/cccis/framework/core/android/tools/EditTextRequestFocusController;", "setEditTextRequestFocusController", "(Lcom/cccis/framework/core/android/tools/EditTextRequestFocusController;)V", "run", "", "onActivated", "onDeactivated", "onPrepareOptionsMenu", "", "menu", "Landroid/view/Menu;", "onVehicleSelected", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "standardVehicle", "Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;", "buildSheetApplied", "(Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;Lcom/cccis/cccone/domainobjects/Vehicle;Lcom/cccis/cccone/domainobjects/vehicle/StandardVehicle;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "beforeTextChanged", "s", "", "start", "", "count", "after", "onTextChanged", "before", "afterTextChanged", "Landroid/text/Editable;", "onEditorAction", "v", "Landroid/widget/TextView;", "actionId", "event", "Landroid/view/KeyEvent;", "decodeManualVin", "vin", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showShortVinError", "shortVin", "requestFocus", "onResume", "onPause", "onDecodeErrorDismissHandler", "onNavAway", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ManualVinViewController extends BaseVinScannerViewController<ManualVinView, ManualVinViewModel> implements TextWatcher, TextView.OnEditorActionListener {
    public static final int $stable = 8;

    @Inject
    public EditTextRequestFocusController editTextRequestFocusController;

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.vinCapture.ManualVinViewController$decodeManualVin$1, reason: invalid class name */
    /* JADX INFO: compiled from: ManualVinViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.vinCapture.ManualVinViewController", f = "ManualVinViewController.kt", i = {0, 0}, l = {142}, m = "decodeManualVin", n = {"vin", "vinCaptureInfo"}, nl = {143}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ManualVinViewController.this.decodeManualVin(null, this);
        }
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        Intrinsics.checkNotNullParameter(s, "s");
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController
    public void onDecodeErrorDismissHandler() {
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController
    public void onNavAway() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManualVinViewController(VinScannerMode vinScanMode, BaseActivity activity, ManualVinView view, ManualVinViewModel viewModel, INavigationController navigator, Long l, AddVinToWorkfileSource addVinToWorkfileSource, IWorkfileRepository workFileRepository) {
        super(vinScanMode, activity, view, viewModel, navigator, l, addVinToWorkfileSource, workFileRepository);
        Intrinsics.checkNotNullParameter(vinScanMode, "vinScanMode");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(workFileRepository, "workFileRepository");
        this.title = "MANUAL VIN";
    }

    public final EditTextRequestFocusController getEditTextRequestFocusController() {
        EditTextRequestFocusController editTextRequestFocusController = this.editTextRequestFocusController;
        if (editTextRequestFocusController != null) {
            return editTextRequestFocusController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("editTextRequestFocusController");
        return null;
    }

    public final void setEditTextRequestFocusController(EditTextRequestFocusController editTextRequestFocusController) {
        Intrinsics.checkNotNullParameter(editTextRequestFocusController, "<set-?>");
        this.editTextRequestFocusController = editTextRequestFocusController;
    }

    @Override // com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController, com.cccis.framework.ui.android.ViewController
    protected void run() {
        super.run();
        setBackIndicatorDrawable(ContextCompat.getDrawable(this.context, R.drawable.icon_close_white));
        ((ManualVinView) this.view).getEditText().addTextChangedListener(this);
        ((ManualVinView) this.view).getEditText().setOnEditorActionListener(this);
    }

    @Override // com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        requestFocus();
    }

    @Override // com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onDeactivated() {
        getEditTextRequestFocusController().clearFocus(((ManualVinView) this.view).getEditText());
        super.onDeactivated();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public boolean onPrepareOptionsMenu(Menu menu) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        if (!super.onPrepareOptionsMenu(menu)) {
            return false;
        }
        hideTorchMenuItem(menu);
        return true;
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController, com.cccis.cccone.views.vinScan.selectModel.ISelectVehicleModelDelegate
    public Object onVehicleSelected(VinCaptureInfo vinCaptureInfo, Vehicle vehicle, StandardVehicle standardVehicle, boolean z, Continuation<? super Unit> continuation) {
        onVehicleDecoded(vinCaptureInfo, vehicle, standardVehicle, z);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s, int start, int before, int count) {
        Intrinsics.checkNotNullParameter(s, "s");
        ((ManualVinViewModel) getViewModel()).setVin(String.valueOf(((ManualVinView) this.view).getEditText().getText()));
        if (((ManualVinViewModel) getViewModel()).getVin().length() < 17) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new C11341(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.vinCapture.ManualVinViewController$onTextChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ManualVinViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.vinCapture.ManualVinViewController$onTextChanged$1", f = "ManualVinViewController.kt", i = {}, l = {111}, m = "invokeSuspend", n = {}, nl = {112}, s = {}, v = 2)
    static final class C11341 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C11341(Continuation<? super C11341> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManualVinViewController.this.new C11341(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11341) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ManualVinViewController manualVinViewController = ManualVinViewController.this;
                this.label = 1;
                if (manualVinViewController.decodeManualVin(((ManualVinViewModel) manualVinViewController.getViewModel()).getVin(), this) == coroutine_suspended) {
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s) {
        Intrinsics.checkNotNullParameter(s, "s");
        ((ManualVinViewModel) getViewModel()).setVin(String.valueOf(((ManualVinView) this.view).getEditText().getText()));
        ((ManualVinView) this.view).getCountTextView().setText(((ManualVinViewModel) getViewModel()).vinLengthText());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView v, int actionId, KeyEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (actionId != 0 && actionId != 5 && actionId != 6) {
            return false;
        }
        ((ManualVinViewModel) getViewModel()).setVin(String.valueOf(((ManualVinView) this.view).getEditText().getText()));
        if (((ManualVinViewModel) getViewModel()).getVin().length() == 17) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new C11331(null), 3, null);
            return true;
        }
        if (((ManualVinViewModel) getViewModel()).getVin().length() >= 17) {
            return true;
        }
        showShortVinError(((ManualVinViewModel) getViewModel()).getVin());
        return false;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.vinCapture.ManualVinViewController$onEditorAction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: ManualVinViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.vinCapture.ManualVinViewController$onEditorAction$1", f = "ManualVinViewController.kt", i = {}, l = {125}, m = "invokeSuspend", n = {}, nl = {126}, s = {}, v = 2)
    static final class C11331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C11331(Continuation<? super C11331> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ManualVinViewController.this.new C11331(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11331) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ManualVinViewController manualVinViewController = ManualVinViewController.this;
                this.label = 1;
                if (manualVinViewController.decodeManualVin(((ManualVinViewModel) manualVinViewController.getViewModel()).getVin(), this) == coroutine_suspended) {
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
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v7 */
    public final Object decodeManualVin(String str, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ManualVinCaptureInfo manualVinCaptureInfo = new ManualVinCaptureInfo(str, ((ManualVinViewModel) getViewModel()).getAnalyticsInfo());
                VinScannerViewModel vinScannerViewModel = (VinScannerViewModel) getViewModel();
                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(manualVinCaptureInfo);
                anonymousClass1.label = 1;
                Object objDecodeVinAsync = decodeVinAsync(str, manualVinCaptureInfo, vinScannerViewModel, anonymousClass1);
                this = objDecodeVinAsync;
                if (objDecodeVinAsync == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this = this;
            }
        } catch (Throwable th) {
            if (ExceptionUtilExtensions.INSTANCE.isDeviceOfflineNetworkError(th)) {
                this.setErrorOverlay(this.appDialog.displayError(th, null, ErrorAlertType.InternetConnection.toString(), new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.vinScan.vinCapture.ManualVinViewController$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        ManualVinViewController.decodeManualVin$lambda$0(this.f$0, dialogInterface);
                    }
                }));
            } else {
                this.setErrorOverlay(this.appDialog.displayError(th, th.getMessage(), Strings.VIN_DECODE_ERROR_TITLE, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.vinScan.vinCapture.ManualVinViewController$$ExternalSyntheticLambda2
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        ManualVinViewController.decodeManualVin$lambda$1(this.f$0, dialogInterface);
                    }
                }));
            }
        }
        return Unit.INSTANCE;
    }

    static final void decodeManualVin$lambda$0(ManualVinViewController manualVinViewController, DialogInterface dialogInterface) {
        manualVinViewController.setErrorOverlay(null);
        manualVinViewController.requestFocus();
    }

    static final void decodeManualVin$lambda$1(ManualVinViewController manualVinViewController, DialogInterface dialogInterface) {
        manualVinViewController.setErrorOverlay(null);
        manualVinViewController.requestFocus();
    }

    private final void showShortVinError(String shortVin) {
        Tracer.traceError(new VinDecodeError(VinDecodeErrorType.VinLessThan17Characters.getErrorMessage(), shortVin, null), "", new Object[0]);
        setErrorOverlay(this.appDialog.displayAlertBar(VinDecodeErrorType.VinLessThan17Characters.getErrorMessage(), Strings.VIN_DECODE_ERROR_TITLE, new DialogInterface.OnDismissListener() { // from class: com.cccis.cccone.views.vinScan.vinCapture.ManualVinViewController$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ManualVinViewController.showShortVinError$lambda$0(this.f$0, dialogInterface);
            }
        }));
    }

    static final void showShortVinError$lambda$0(ManualVinViewController manualVinViewController, DialogInterface dialogInterface) {
        manualVinViewController.setErrorOverlay(null);
        manualVinViewController.requestFocus();
    }

    private final void requestFocus() {
        getEditTextRequestFocusController().requestFocus(((ManualVinView) this.view).getEditText());
    }

    @Override // com.cccis.cccone.views.vinScan.vinCapture.BaseVinScannerViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onResume() {
        if (getErrorOverlay() != null) {
            Overlay errorOverlay = getErrorOverlay();
            if (errorOverlay != null) {
                errorOverlay.dismiss();
            }
            setErrorOverlay(null);
        }
        requestFocus();
        super.onResume();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public void onPause() {
        getEditTextRequestFocusController().clearFocus(((ManualVinView) this.view).getEditText());
        super.onPause();
    }
}
