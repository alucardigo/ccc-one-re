package com.cccis.cccone.views.vinScan.createWorkfile;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import androidx.window.reflection.WindowExtensionsConstants;
import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.error.ErrorAnalyticsLabelKt;
import com.cccis.cccone.app.net.EstimatingApiProvider;
import com.cccis.cccone.app.preferences.IRFSharedPreferences;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.services.estimating.EstimatingSessionManager;
import com.cccis.cccone.views.vinScan.VinScanProcessor;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController;
import com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewModelKt;
import com.cccis.cccone.views.vinScan.common.BuildSheetInfo;
import com.cccis.cccone.views.vinScan.vinCapture.ManualVinAnalyticsInfo;
import com.cccis.cccone.views.vinScan.vinCapture.ManualVinCaptureInfo;
import com.cccis.cccone.views.workFile.IWorkfileLauncher;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoCaptured;
import com.cccis.cccone.views.workFile.areas.photos.analytics.PhotoCapturedMethod;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.common.WorkfileLockPromptProvider;
import com.cccis.cccone.views.workFile.photoCapture.CaptureMethodLabel;
import com.cccis.cccone.views.workFile.photoCapture.PlaceholderLabel;
import com.cccis.framework.barcodeScanner.VinCaptureInfo;
import com.cccis.framework.core.android.async.UIThreadExecutor;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.core.android.tools.EditTextRequestFocusController;
import com.cccis.framework.core.android.tools.PhoneUtil;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.objectmodel.Action;
import com.cccis.framework.core.common.regEx.RegEx;
import com.cccis.framework.core.common.regEx.RegExPatterns;
import com.cccis.framework.core.common.strings.MaskFormatter;
import com.cccis.framework.ui.android.BaseActivity;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import sdk.pendo.io.network.responses.AuthTokenErrorResponse;

/* JADX INFO: compiled from: CreateWorkfileViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 _2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001_B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\b\u0010-\u001a\u00020.H\u0014J\b\u0010/\u001a\u00020.H\u0014J\u0010\u00100\u001a\u00020.2\u0006\u00101\u001a\u000202H\u0002J\u0010\u00103\u001a\u00020.2\u0006\u00101\u001a\u000202H\u0002J\u0010\u00104\u001a\u00020.2\u0006\u00101\u001a\u000202H\u0002J\u0010\u00105\u001a\u00020.2\u0006\u00101\u001a\u000202H\u0002J\u0010\u00106\u001a\u00020.2\u0006\u00101\u001a\u000202H\u0002J*\u00107\u001a\u00020.2\b\u00108\u001a\u0004\u0018\u0001092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;H\u0002J*\u0010>\u001a\u00020.2\b\u00108\u001a\u0004\u0018\u0001092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;H\u0002J*\u0010?\u001a\u00020.2\b\u00108\u001a\u0004\u0018\u0001092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;H\u0002J*\u0010@\u001a\u00020.2\b\u00108\u001a\u0004\u0018\u0001092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;H\u0002J*\u0010A\u001a\u00020.2\b\u00108\u001a\u0004\u0018\u0001092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;H\u0002J\u0010\u0010B\u001a\u00020.2\u0006\u0010C\u001a\u00020DH\u0002J\u000e\u0010E\u001a\u00020.H\u0082@¢\u0006\u0002\u0010FJ\u0016\u0010G\u001a\u00020.2\u0006\u0010H\u001a\u00020\u0016H\u0082@¢\u0006\u0002\u0010IJ\u0010\u0010J\u001a\u0002022\u0006\u0010K\u001a\u000202H\u0002J\b\u0010L\u001a\u000202H\u0002J*\u0010M\u001a\u00020.2\u0006\u0010N\u001a\u00020O2\b\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020TH\u0002J \u0010U\u001a\u00020.2\u0006\u0010V\u001a\u00020O2\u0006\u0010Q\u001a\u00020R2\u0006\u0010S\u001a\u00020TH\u0002J\u0010\u0010W\u001a\u00020.2\u0006\u0010V\u001a\u00020OH\u0002J\u0010\u0010X\u001a\u00020.2\u0006\u0010V\u001a\u00020OH\u0002J\u0010\u0010Y\u001a\u00020.2\u0006\u0010V\u001a\u00020OH\u0002J\b\u0010Z\u001a\u00020.H\u0002J\b\u0010[\u001a\u00020.H\u0002J\b\u0010\\\u001a\u00020;H\u0007J\b\u0010]\u001a\u00020;H\u0007J\b\u0010^\u001a\u00020;H\u0007R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001e\u0010#\u001a\u00020$8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020*X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006`"}, d2 = {"Lcom/cccis/cccone/views/vinScan/createWorkfile/CreateWorkfileViewController;", "Lcom/cccis/cccone/views/vinScan/common/BaseVinScanStepViewController;", "Lcom/cccis/cccone/views/vinScan/createWorkfile/CreateWorkfileView;", "Lcom/cccis/cccone/views/vinScan/createWorkfile/CreateWorkfileViewModel;", "Lkotlinx/coroutines/CoroutineScope;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", Promotion.ACTION_VIEW, "viewModel", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/cccone/views/vinScan/createWorkfile/CreateWorkfileView;Lcom/cccis/cccone/views/vinScan/createWorkfile/CreateWorkfileViewModel;)V", "loadingVC", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "getLoadingVC", "()Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "createWorkfileInProgress", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getCreateWorkfileInProgress", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "didCreateWorkfile", "launchedWorkfile", "workfileCreated", "Lcom/cccis/cccone/domainobjects/WorkFile;", "workfileLauncher", "Lcom/cccis/cccone/views/workFile/IWorkfileLauncher;", "getWorkfileLauncher", "()Lcom/cccis/cccone/views/workFile/IWorkfileLauncher;", "setWorkfileLauncher", "(Lcom/cccis/cccone/views/workFile/IWorkfileLauncher;)V", "editTextRequestFocusController", "Lcom/cccis/framework/core/android/tools/EditTextRequestFocusController;", "getEditTextRequestFocusController", "()Lcom/cccis/framework/core/android/tools/EditTextRequestFocusController;", "setEditTextRequestFocusController", "(Lcom/cccis/framework/core/android/tools/EditTextRequestFocusController;)V", "sharedPref", "Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "getSharedPref", "()Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;", "setSharedPref", "(Lcom/cccis/cccone/app/preferences/IRFSharedPreferences;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "run", "", "onActivated", "onFirstNameFocusChanged", "hasFocus", "", "onLastNameFocusChanged", "onCompanyNameFocusChanged", "onPhoneNumberFocusChanged", "onEmailFocusChanged", "onFirstNameChanged", "s", "", "start", "", "before", "count", "onLastNameChanged", "onCompanyNameChanged", "onEmailChanged", "onPhoneNumberChanged", "onCreateWorkfilePressed", "sender", "Landroid/widget/Button;", "createWorkfileAsync", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchWorkfileAsync", "workfile", "(Lcom/cccis/cccone/domainobjects/WorkFile;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateRequiredFields", "showErrors", "validateAllFields", "setError", "errorHint", "", AuthTokenErrorResponse.AUTHTOKEN_ERROR_MESSAGE, WindowExtensionsConstants.LAYOUT_PACKAGE, "Lcom/google/android/material/textfield/TextInputLayout;", "editText", "Lcom/google/android/material/textfield/TextInputEditText;", "resetField", "hint", "resetFirstName", "resetLastName", "resetCompanyName", "resetRequiredFieldsWithName", "resetRequiredFieldsWithCompany", "indicatorRed", "midGrey", "primaryText", "Factory", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CreateWorkfileViewController extends BaseVinScanStepViewController<CreateWorkfileView, CreateWorkfileViewModel> implements CoroutineScope {
    private final CoroutineContext coroutineContext;
    private final AtomicBoolean createWorkfileInProgress;
    private final AtomicBoolean didCreateWorkfile;

    @Inject
    public EditTextRequestFocusController editTextRequestFocusController;
    private final AtomicBoolean launchedWorkfile;
    private final LoadingViewController loadingVC;

    @Inject
    public IRFSharedPreferences sharedPref;
    private WorkFile workfileCreated;

    @Inject
    public IWorkfileLauncher workfileLauncher;

    /* JADX INFO: renamed from: Factory, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$createWorkfileAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: CreateWorkfileViewController.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController", f = "CreateWorkfileViewController.kt", i = {1}, l = {245, 270}, m = "createWorkfileAsync", n = {"workfile"}, nl = {247, 271}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CreateWorkfileViewController.this.createWorkfileAsync(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateWorkfileViewController(BaseActivity activity, CreateWorkfileView view, CreateWorkfileViewModel viewModel) {
        super(activity, view, viewModel, null, 8, null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.loadingVC = getBaseLoadingVC();
        this.createWorkfileInProgress = new AtomicBoolean(false);
        this.didCreateWorkfile = new AtomicBoolean(false);
        this.launchedWorkfile = new AtomicBoolean(false);
        this.coroutineContext = activity.getCoroutineContext();
        this.title = "Vehicle Owner";
        view.setDataSource(viewModel);
    }

    public final LoadingViewController getLoadingVC() {
        return this.loadingVC;
    }

    public final AtomicBoolean getCreateWorkfileInProgress() {
        return this.createWorkfileInProgress;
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

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController, com.cccis.framework.ui.android.ViewController
    protected void run() {
        super.run();
        addViewController(this.loadingVC);
        ((CreateWorkfileView) this.view).getCreateWorkfileBtn().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateWorkfileViewController createWorkfileViewController = this.f$0;
                createWorkfileViewController.onCreateWorkfilePressed(((CreateWorkfileView) createWorkfileViewController.view).getCreateWorkfileBtn());
            }
        });
        ((CreateWorkfileView) this.view).getFirstNameEditText().addTextChangedListener(new TextWatcher() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$run$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                this.this$0.onFirstNameChanged(s, 0, 0, 0);
            }
        });
        ((CreateWorkfileView) this.view).getLastNameEditText().addTextChangedListener(new TextWatcher() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$run$$inlined$addTextChangedListener$default$2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                this.this$0.onLastNameChanged(s, 0, 0, 0);
            }
        });
        ((CreateWorkfileView) this.view).getCompanyNameEditText().addTextChangedListener(new TextWatcher() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$run$$inlined$addTextChangedListener$default$3
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                this.this$0.onCompanyNameChanged(s, 0, 0, 0);
            }
        });
        ((CreateWorkfileView) this.view).getEmailEditText().addTextChangedListener(new TextWatcher() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$run$$inlined$addTextChangedListener$default$4
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                this.this$0.onEmailChanged(s, 0, 0, 0);
            }
        });
        ((CreateWorkfileView) this.view).getPhoneNumberEditText().addTextChangedListener(new TextWatcher() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$run$$inlined$addTextChangedListener$default$5
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                this.this$0.onPhoneNumberChanged(s, 0, 0, 0);
            }
        });
        ((CreateWorkfileView) this.view).getFirstNameEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.onFirstNameFocusChanged(z);
            }
        });
        ((CreateWorkfileView) this.view).getLastNameEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$$ExternalSyntheticLambda2
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.onLastNameFocusChanged(z);
            }
        });
        ((CreateWorkfileView) this.view).getCompanyNameEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$$ExternalSyntheticLambda3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.onCompanyNameFocusChanged(z);
            }
        });
        ((CreateWorkfileView) this.view).getPhoneNumberEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$$ExternalSyntheticLambda4
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.onPhoneNumberFocusChanged(z);
            }
        });
        ((CreateWorkfileView) this.view).getEmailEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$$ExternalSyntheticLambda5
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                this.f$0.onEmailFocusChanged(z);
            }
        });
    }

    @Override // com.cccis.cccone.views.vinScan.common.BaseVinScanStepViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        ((CreateWorkfileView) this.view).setupEditTexts();
        ((CreateWorkfileView) this.view).getClearableEditTextController().initializeAsFocused(((CreateWorkfileView) this.view).getFirstNameEditText());
        getEditTextRequestFocusController().requestFocus(((CreateWorkfileView) this.view).getFirstNameEditText());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFirstNameFocusChanged(boolean hasFocus) {
        if (hasFocus) {
            resetFirstName("First Name *");
        }
        ((CreateWorkfileView) this.view).getClearableEditTextController().onFocusChange(((CreateWorkfileView) this.view).getFirstNameEditText(), hasFocus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLastNameFocusChanged(boolean hasFocus) {
        if (hasFocus) {
            resetLastName("Last Name *");
        }
        ((CreateWorkfileView) this.view).getClearableEditTextController().onFocusChange(((CreateWorkfileView) this.view).getLastNameEditText(), hasFocus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCompanyNameFocusChanged(boolean hasFocus) {
        ((CreateWorkfileView) this.view).getClearableEditTextController().onFocusChange(((CreateWorkfileView) this.view).getCompanyNameEditText(), hasFocus);
        if (hasFocus) {
            Editable text = ((CreateWorkfileView) this.view).getCompanyNameEditText().getText();
            if (text == null || text.length() == 0) {
                resetRequiredFieldsWithName();
            } else {
                resetRequiredFieldsWithCompany();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPhoneNumberFocusChanged(boolean hasFocus) {
        if (hasFocus) {
            resetField("Phone Number", ((CreateWorkfileView) this.view).getPhoneNumberTextInputLayout(), ((CreateWorkfileView) this.view).getPhoneNumberEditText());
            getEditTextRequestFocusController().requestFocus(((CreateWorkfileView) this.view).getPhoneNumberEditText());
        }
        ((CreateWorkfileView) this.view).getClearableEditTextController().onFocusChange(((CreateWorkfileView) this.view).getPhoneNumberEditText(), hasFocus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onEmailFocusChanged(boolean hasFocus) {
        if (hasFocus) {
            resetField("Email", ((CreateWorkfileView) this.view).getEmailTextInputLayout(), ((CreateWorkfileView) this.view).getEmailEditText());
            getEditTextRequestFocusController().requestFocus(((CreateWorkfileView) this.view).getEmailEditText());
        }
        ((CreateWorkfileView) this.view).getClearableEditTextController().onFocusChange(((CreateWorkfileView) this.view).getEmailEditText(), hasFocus);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFirstNameChanged(CharSequence s, int start, int before, int count) {
        getViewModel().setFirstName(String.valueOf(((CreateWorkfileView) this.view).getFirstNameEditText().getText()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onLastNameChanged(CharSequence s, int start, int before, int count) {
        getViewModel().setLastName(String.valueOf(((CreateWorkfileView) this.view).getLastNameEditText().getText()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCompanyNameChanged(CharSequence s, int start, int before, int count) {
        getViewModel().setCompanyName(String.valueOf(((CreateWorkfileView) this.view).getCompanyNameEditText().getText()));
        Editable text = ((CreateWorkfileView) this.view).getCompanyNameEditText().getText();
        if (text == null || text.length() == 0) {
            resetRequiredFieldsWithName();
        } else {
            resetRequiredFieldsWithCompany();
        }
        validateRequiredFields(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onEmailChanged(CharSequence s, int start, int before, int count) {
        getViewModel().setEmail(String.valueOf(((CreateWorkfileView) this.view).getEmailEditText().getText()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onPhoneNumberChanged(CharSequence s, int start, int before, int count) {
        String str = new MaskFormatter("(###) ###-#### x########").format(PhoneUtil.getUnformattedPhoneNumber(String.valueOf(((CreateWorkfileView) this.view).getPhoneNumberEditText().getText())));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        if (!StringsKt.equals(String.valueOf(s), str, true)) {
            ((CreateWorkfileView) this.view).getPhoneNumberEditText().setText(str);
            ((CreateWorkfileView) this.view).getPhoneNumberEditText().setSelection(str.length());
        }
        getViewModel().setPhoneNumber(String.valueOf(((CreateWorkfileView) this.view).getPhoneNumberEditText().getText()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCreateWorkfilePressed(Button sender) {
        if (!this.createWorkfileInProgress.get()) {
            this.createWorkfileInProgress.set(true);
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new C11231(null), 3, null);
        } else if (this.didCreateWorkfile.get()) {
            ((BaseActivity) this.activity).finishAfterTransition();
            WorkFile workFile = this.workfileCreated;
            if (workFile != null) {
                BuildersKt__Builders_commonKt.launch$default(this, null, null, new CreateWorkfileViewController$onCreateWorkfilePressed$2$1(this, workFile, null), 3, null);
            }
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$onCreateWorkfilePressed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CreateWorkfileViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$onCreateWorkfilePressed$1", f = "CreateWorkfileViewController.kt", i = {}, l = {218}, m = "invokeSuspend", n = {}, nl = {219}, s = {}, v = 2)
    static final class C11231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C11231(Continuation<? super C11231> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreateWorkfileViewController.this.new C11231(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (CreateWorkfileViewController.this.createWorkfileAsync(this) == coroutine_suspended) {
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
    /* JADX WARN: Code duplicated, block: B:76:0x01be  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    public final Object createWorkfileAsync(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        final CreateWorkfileViewController createWorkfileViewController;
        final WorkFile workFile;
        WorkFile workFile2;
        Exception exc;
        WorkFile workFile3;
        final Exception exc2;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objCreateWorkfileAsync = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objCreateWorkfileAsync);
            ((CreateWorkfileView) this.view).yieldAllFocus();
            this.keyboardManager.hideKeyboard();
            UIThreadExecutor.execute(new Runnable() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    ((CreateWorkfileView) this.f$0.view).getFocusHandle().requestFocus();
                }
            }, 1L);
            if (!validateAllFields()) {
                this.createWorkfileInProgress.set(false);
                return Unit.INSTANCE;
            }
            LoadingViewController.show$default(this.loadingVC, BaseVinScanStepViewModelKt.createOpportunityMsg, null, 2, null);
            try {
                CreateWorkfileViewModel viewModel = getViewModel();
                anonymousClass2.label = 1;
                objCreateWorkfileAsync = viewModel.createWorkfileAsync(anonymousClass2);
                if (objCreateWorkfileAsync == coroutine_suspended) {
                }
                return coroutine_suspended;
            } catch (Exception e) {
                e = e;
                createWorkfileViewController = this;
                exc2 = e;
                createWorkfileViewController.createWorkfileInProgress.set(false);
                if (!createWorkfileViewController.isDisposed) {
                    createWorkfileViewController.loadingVC.hide(new Action() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$$ExternalSyntheticLambda8
                        @Override // com.cccis.framework.core.common.objectmodel.Action
                        public final void invoke() {
                            this.f$0.appDialog.displayError(exc2, "Unable to create Workfile");
                        }
                    });
                }
            }
        } else {
            if (i == 1) {
                try {
                    ResultKt.throwOnFailure(objCreateWorkfileAsync);
                } catch (Exception e2) {
                    exc2 = e2;
                    createWorkfileViewController = this;
                    createWorkfileViewController.createWorkfileInProgress.set(false);
                    if (!createWorkfileViewController.isDisposed) {
                        createWorkfileViewController.loadingVC.hide(new Action() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$$ExternalSyntheticLambda8
                            @Override // com.cccis.framework.core.common.objectmodel.Action
                            public final void invoke() {
                                this.f$0.appDialog.displayError(exc2, "Unable to create Workfile");
                            }
                        });
                    }
                }
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                workFile3 = (WorkFile) anonymousClass2.L$0;
                try {
                    ResultKt.throwOnFailure(objCreateWorkfileAsync);
                    createWorkfileViewController = this;
                } catch (Exception e3) {
                    exc = e3;
                    createWorkfileViewController = this;
                    try {
                        Tracer.traceError(exc, "An error occurred while trying to apply build sheet for VIN: " + createWorkfileViewController.getViewModel().getVehicle().vin, new Object[0]);
                        createWorkfileViewController.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, EventNames.EVENT_NAME_BUILD_SHEET_ERROR_APPLY, ErrorAnalyticsLabelKt.getErrorAnalyticsLabel(exc));
                    } catch (Exception e4) {
                        e = e4;
                        exc2 = e;
                        createWorkfileViewController.createWorkfileInProgress.set(false);
                        if (!createWorkfileViewController.isDisposed) {
                            createWorkfileViewController.loadingVC.hide(new Action() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$$ExternalSyntheticLambda8
                                @Override // com.cccis.framework.core.common.objectmodel.Action
                                public final void invoke() {
                                    this.f$0.appDialog.displayError(exc2, "Unable to create Workfile");
                                }
                            });
                        }
                    }
                }
            }
            workFile = workFile3;
            createWorkfileViewController.analyticsService.mo11317trackEvent("Workfile", EventNames.EVENT_NAME_WORKFILE_LAUNCHED, createWorkfileViewController.getViewModel().getVinCaptureInfo().getCaptureMode().analyticsLabel());
            createWorkfileViewController.loadingVC.hide(new Action() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$$ExternalSyntheticLambda7
                @Override // com.cccis.framework.core.common.objectmodel.Action
                public final void invoke() {
                    CreateWorkfileViewController createWorkfileViewController2 = this.f$0;
                    BuildersKt__Builders_commonKt.launch$default(createWorkfileViewController2, null, null, new CreateWorkfileViewController$createWorkfileAsync$3$1(createWorkfileViewController2, workFile, null), 3, null);
                }
            });
            return Unit.INSTANCE;
        }
        workFile = (WorkFile) objCreateWorkfileAsync;
        if (workFile == null) {
            return Unit.INSTANCE;
        }
        this.didCreateWorkfile.set(true);
        this.workfileCreated = workFile;
        if (!this.isDisposed) {
            if (!(getViewModel().getVinCaptureInfo() instanceof ManualVinCaptureInfo)) {
                this.analyticsService.mo11316track(new PhotoCaptured(new PlaceholderLabel(AttachmentClassificationType.VinNumber, Boxing.boxBoolean(false))));
                this.analyticsService.mo11316track(new PhotoCapturedMethod(CaptureMethodLabel.VinScan.INSTANCE));
            }
            if (getViewModel().getVinCaptureInfo() instanceof ManualVinCaptureInfo) {
                VinCaptureInfo vinCaptureInfo = getViewModel().getVinCaptureInfo();
                Intrinsics.checkNotNull(vinCaptureInfo, "null cannot be cast to non-null type com.cccis.cccone.views.vinScan.vinCapture.ManualVinCaptureInfo");
                if (((ManualVinCaptureInfo) vinCaptureInfo).getAnalyticsInfo() != null) {
                    IAnalyticsService iAnalyticsService = this.analyticsService;
                    VinCaptureInfo vinCaptureInfo2 = getViewModel().getVinCaptureInfo();
                    Intrinsics.checkNotNull(vinCaptureInfo2, "null cannot be cast to non-null type com.cccis.cccone.views.vinScan.vinCapture.ManualVinCaptureInfo");
                    ManualVinAnalyticsInfo analyticsInfo = ((ManualVinCaptureInfo) vinCaptureInfo2).getAnalyticsInfo();
                    iAnalyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, EventNames.EVENT_NAME_VEHICLE_MANUAL_VIN_ENTRY, analyticsInfo != null ? analyticsInfo.entryReason() : null);
                }
            }
            if (getBuildSheetUtil().isBuildSheetsEnabled()) {
                LoadingViewController.show$default(this.loadingVC, getViewModel().getBuildSheetTitle(), null, 2, null);
                try {
                    Vehicle vehicleInfo = workFile.vehicleInfo;
                    Intrinsics.checkNotNullExpressionValue(vehicleInfo, "vehicleInfo");
                    anonymousClass2.L$0 = workFile;
                    anonymousClass2.label = 2;
                    createWorkfileViewController = this;
                    workFile2 = workFile;
                    try {
                        if (createWorkfileViewController.applyBuildSheet(workFile2, vehicleInfo, null, "opportunity", anonymousClass2) != coroutine_suspended) {
                            workFile3 = workFile2;
                            workFile = workFile3;
                        }
                        return coroutine_suspended;
                    } catch (Exception e5) {
                        e = e5;
                        exc = e;
                        workFile3 = workFile2;
                        Tracer.traceError(exc, "An error occurred while trying to apply build sheet for VIN: " + createWorkfileViewController.getViewModel().getVehicle().vin, new Object[0]);
                        createWorkfileViewController.analyticsService.mo11317trackEvent(EventNames.Categories.EVENT_CATEGORY_VIN_SCAN, EventNames.EVENT_NAME_BUILD_SHEET_ERROR_APPLY, ErrorAnalyticsLabelKt.getErrorAnalyticsLabel(exc));
                    }
                } catch (Exception e6) {
                    e = e6;
                    createWorkfileViewController = this;
                    workFile2 = workFile;
                }
            } else {
                createWorkfileViewController = this;
            }
            createWorkfileViewController.analyticsService.mo11317trackEvent("Workfile", EventNames.EVENT_NAME_WORKFILE_LAUNCHED, createWorkfileViewController.getViewModel().getVinCaptureInfo().getCaptureMode().analyticsLabel());
            createWorkfileViewController.loadingVC.hide(new Action() { // from class: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$$ExternalSyntheticLambda7
                @Override // com.cccis.framework.core.common.objectmodel.Action
                public final void invoke() {
                    CreateWorkfileViewController createWorkfileViewController2 = this.f$0;
                    BuildersKt__Builders_commonKt.launch$default(createWorkfileViewController2, null, null, new CreateWorkfileViewController$createWorkfileAsync$3$1(createWorkfileViewController2, workFile, null), 3, null);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$launchWorkfileAsync$2, reason: invalid class name */
    /* JADX INFO: compiled from: CreateWorkfileViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$launchWorkfileAsync$2", f = "CreateWorkfileViewController.kt", i = {}, l = {301, 307}, m = "invokeSuspend", n = {}, nl = {303, 308}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkFile $workfile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WorkFile workFile, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$workfile = workFile;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CreateWorkfileViewController.this.new AnonymousClass2(this.$workfile, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
        
            if (r6.this$0.getWorkfileLauncher().launchWorkfileAsync(r6.$workfile, r6) == r0) goto L25;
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
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1c
                if (r1 != r2) goto L14
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L12
                goto L70
            L12:
                r7 = move-exception
                goto L7c
            L14:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1c:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L31
            L20:
                kotlin.ResultKt.throwOnFailure(r7)
                r7 = r6
                kotlin.coroutines.Continuation r7 = (kotlin.coroutines.Continuation) r7
                r6.label = r3
                r4 = 150(0x96, double:7.4E-322)
                java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r7)
                if (r7 != r0) goto L31
                goto L6f
            L31:
                com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController r7 = com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.this
                boolean r7 = com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.m11293access$isDisposed$p$s1282905654(r7)
                if (r7 != 0) goto L93
                com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController r7 = com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.this
                android.app.Activity r7 = com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.m11291access$getActivity$p$s1282905654(r7)
                com.cccis.framework.ui.android.BaseActivity r7 = (com.cccis.framework.ui.android.BaseActivity) r7
                boolean r7 = r7.isDestroyed()
                if (r7 != 0) goto L93
                com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController r7 = com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.this
                java.util.concurrent.atomic.AtomicBoolean r7 = com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.access$getLaunchedWorkfile$p(r7)
                boolean r7 = r7.get()
                if (r7 != 0) goto L93
                com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController r7 = com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.this
                java.util.concurrent.atomic.AtomicBoolean r7 = com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.access$getLaunchedWorkfile$p(r7)
                r7.set(r3)
                com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController r7 = com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.this     // Catch: java.lang.Exception -> L12
                com.cccis.cccone.views.workFile.IWorkfileLauncher r7 = r7.getWorkfileLauncher()     // Catch: java.lang.Exception -> L12
                com.cccis.cccone.domainobjects.WorkFile r1 = r6.$workfile     // Catch: java.lang.Exception -> L12
                r3 = r6
                kotlin.coroutines.Continuation r3 = (kotlin.coroutines.Continuation) r3     // Catch: java.lang.Exception -> L12
                r6.label = r2     // Catch: java.lang.Exception -> L12
                java.lang.Object r7 = r7.launchWorkfileAsync(r1, r3)     // Catch: java.lang.Exception -> L12
                if (r7 != r0) goto L70
            L6f:
                return r0
            L70:
                com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController r7 = com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.this     // Catch: java.lang.Exception -> L12
                android.app.Activity r7 = com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.m11291access$getActivity$p$s1282905654(r7)     // Catch: java.lang.Exception -> L12
                com.cccis.framework.ui.android.BaseActivity r7 = (com.cccis.framework.ui.android.BaseActivity) r7     // Catch: java.lang.Exception -> L12
                r7.finishAfterTransition()     // Catch: java.lang.Exception -> L12
                goto L93
            L7c:
                com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController r0 = com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.this
                java.util.concurrent.atomic.AtomicBoolean r0 = com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.access$getLaunchedWorkfile$p(r0)
                r1 = 0
                r0.set(r1)
                com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController r6 = com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.this
                com.cccis.framework.ui.android.ApplicationDialog r6 = com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.m11292access$getAppDialog$p$s1282905654(r6)
                java.lang.Throwable r7 = (java.lang.Throwable) r7
                java.lang.String r0 = "Failed to load workfile"
                r6.displayError(r7, r0)
            L93:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object launchWorkfileAsync(WorkFile workFile, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(workFile, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    private final boolean validateRequiredFields(boolean showErrors) {
        String str;
        TextInputEditText companyNameEditText = ((CreateWorkfileView) this.view).getCompanyNameEditText();
        TextInputEditText firstNameEditText = ((CreateWorkfileView) this.view).getFirstNameEditText();
        TextInputEditText lastNameEditText = ((CreateWorkfileView) this.view).getLastNameEditText();
        Editable text = companyNameEditText.getText();
        String string = text != null ? text.toString() : null;
        Editable text2 = firstNameEditText.getText();
        String string2 = text2 != null ? text2.toString() : null;
        Editable text3 = lastNameEditText.getText();
        String string3 = text3 != null ? text3.toString() : null;
        String str2 = string;
        if (str2 == null || str2.length() == 0) {
            TextInputLayout firstNameTextInputLayout = ((CreateWorkfileView) this.view).getFirstNameTextInputLayout();
            String str3 = string2;
            if (str3 != null && str3.length() != 0) {
                resetFirstName("First Name");
            } else if (showErrors) {
                setError("First Name *", "First Name is required.", firstNameTextInputLayout, firstNameEditText);
            }
            TextInputLayout lastNameTextInputLayout = ((CreateWorkfileView) this.view).getLastNameTextInputLayout();
            String str4 = string3;
            if (str4 != null && str4.length() != 0) {
                resetLastName("Last Name");
            } else if (showErrors) {
                setError("Last Name *", "Last Name is required.", lastNameTextInputLayout, lastNameEditText);
            }
            resetCompanyName("Company Name");
        } else {
            resetCompanyName("Company Name *");
        }
        if (str2 != null && str2.length() != 0) {
            return true;
        }
        String str5 = string2;
        return (str5 == null || str5.length() == 0 || (str = string3) == null || str.length() == 0) ? false : true;
    }

    private final boolean validateAllFields() {
        boolean zValidateRequiredFields = validateRequiredFields(true);
        CharSequence error = ((CreateWorkfileView) this.view).getPhoneNumberEditText().getError();
        if (error == null || error.length() == 0) {
            String strValueOf = String.valueOf(((CreateWorkfileView) this.view).getPhoneNumberEditText().getText());
            if (strValueOf.length() > 0 && !RegEx.isMatch(strValueOf, RegExPatterns.RegularExpressionPhoneNumber)) {
                ((CreateWorkfileView) this.view).getPhoneNumberTextInputLayout().setError("Phone Number is invalid.");
                ((CreateWorkfileView) this.view).getPhoneNumberEditText().setTextColor(indicatorRed());
                zValidateRequiredFields = false;
            }
        } else {
            zValidateRequiredFields = false;
        }
        CharSequence error2 = ((CreateWorkfileView) this.view).getEmailEditText().getError();
        if (error2 != null && error2.length() != 0) {
            return false;
        }
        String strValueOf2 = String.valueOf(((CreateWorkfileView) this.view).getEmailEditText().getText());
        if (strValueOf2.length() <= 0 || RegEx.isMatch(strValueOf2, RegExPatterns.RegularExpressionEmail)) {
            return zValidateRequiredFields;
        }
        ((CreateWorkfileView) this.view).getEmailTextInputLayout().setError("Email Address is invalid.");
        ((CreateWorkfileView) this.view).getEmailEditText().setTextColor(indicatorRed());
        return false;
    }

    private final void setError(String errorHint, String errorMessage, TextInputLayout layout, TextInputEditText editText) {
        layout.setHint("");
        layout.setError(errorMessage);
        editText.setHint(errorHint);
        editText.setHintTextColor(indicatorRed());
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$resetField$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: CreateWorkfileViewController.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$resetField$1", f = "CreateWorkfileViewController.kt", i = {}, l = {384}, m = "invokeSuspend", n = {}, nl = {385}, s = {}, v = 2)
    static final class C11241 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ TextInputEditText $editText;
        final /* synthetic */ String $hint;
        final /* synthetic */ TextInputLayout $layout;
        int label;
        final /* synthetic */ CreateWorkfileViewController this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11241(TextInputEditText textInputEditText, CreateWorkfileViewController createWorkfileViewController, TextInputLayout textInputLayout, String str, Continuation<? super C11241> continuation) {
            super(2, continuation);
            this.$editText = textInputEditText;
            this.this$0 = createWorkfileViewController;
            this.$layout = textInputLayout;
            this.$hint = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C11241(this.$editText, this.this$0, this.$layout, this.$hint, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11241) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(1L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            this.$editText.setHint("");
            this.$editText.setHintTextColor(ColorStateList.valueOf(this.this$0.midGrey()));
            this.$editText.setTextColor(this.this$0.primaryText());
            this.$layout.setError(null);
            this.$layout.setHint(this.$hint);
            return Unit.INSTANCE;
        }
    }

    private final void resetField(String hint, TextInputLayout layout, TextInputEditText editText) {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C11241(editText, this, layout, hint, null), 3, null);
    }

    private final void resetFirstName(String hint) {
        resetField(hint, ((CreateWorkfileView) this.view).getFirstNameTextInputLayout(), ((CreateWorkfileView) this.view).getFirstNameEditText());
    }

    private final void resetLastName(String hint) {
        resetField(hint, ((CreateWorkfileView) this.view).getLastNameTextInputLayout(), ((CreateWorkfileView) this.view).getLastNameEditText());
    }

    private final void resetCompanyName(String hint) {
        resetField(hint, ((CreateWorkfileView) this.view).getCompanyNameTextInputLayout(), ((CreateWorkfileView) this.view).getCompanyNameEditText());
    }

    private final void resetRequiredFieldsWithName() {
        resetFirstName("First Name *");
        resetLastName("Last Name *");
        resetCompanyName("Company Name");
    }

    private final void resetRequiredFieldsWithCompany() {
        resetFirstName("First Name");
        resetLastName("Last Name");
        resetCompanyName("Company Name *");
    }

    public final int indicatorRed() {
        ColorResCache.Companion companion = ColorResCache.INSTANCE;
        Context activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        return companion.getOrResolve(activity, R.color.indicator_red);
    }

    public final int midGrey() {
        ColorResCache.Companion companion = ColorResCache.INSTANCE;
        Context activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        return companion.getOrResolve(activity, R.color.midGrey);
    }

    public final int primaryText() {
        ColorResCache.Companion companion = ColorResCache.INSTANCE;
        Context activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        return companion.getOrResolve(activity, R.color.primaryText);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.vinScan.createWorkfile.CreateWorkfileViewController$Factory, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CreateWorkfileViewController.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jb\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b¨\u0006\u001c"}, d2 = {"Lcom/cccis/cccone/views/vinScan/createWorkfile/CreateWorkfileViewController$Factory;", "", "<init>", "()V", "createInstance", "Lcom/cccis/cccone/views/vinScan/createWorkfile/CreateWorkfileViewController;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "vehicle", "Lcom/cccis/cccone/domainobjects/Vehicle;", "vinCaptureInfo", "Lcom/cccis/framework/barcodeScanner/VinCaptureInfo;", "buildSheetInfo", "Lcom/cccis/cccone/views/vinScan/common/BuildSheetInfo;", "vinScanProcessorFactory", "Lcom/cccis/cccone/views/vinScan/VinScanProcessor$Factory;", "analyticsService", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "estimatingApiProvider", "Lcom/cccis/cccone/app/net/EstimatingApiProvider;", "estimateSessionManager", "Lcom/cccis/cccone/services/estimating/EstimatingSessionManager;", "workfileLockPromptProvider", "Lcom/cccis/cccone/views/workFile/common/WorkfileLockPromptProvider;", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CreateWorkfileViewController createInstance(BaseActivity activity, Vehicle vehicle, VinCaptureInfo vinCaptureInfo, BuildSheetInfo buildSheetInfo, VinScanProcessor.Factory vinScanProcessorFactory, IAnalyticsService analyticsService, AppViewModel appViewModel, EstimatingApiProvider estimatingApiProvider, EstimatingSessionManager estimateSessionManager, WorkfileLockPromptProvider workfileLockPromptProvider, BuildSheetUtil buildSheetUtil) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(vehicle, "vehicle");
            Intrinsics.checkNotNullParameter(vinCaptureInfo, "vinCaptureInfo");
            Intrinsics.checkNotNullParameter(vinScanProcessorFactory, "vinScanProcessorFactory");
            Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
            Intrinsics.checkNotNullParameter(appViewModel, "appViewModel");
            Intrinsics.checkNotNullParameter(estimatingApiProvider, "estimatingApiProvider");
            Intrinsics.checkNotNullParameter(estimateSessionManager, "estimateSessionManager");
            Intrinsics.checkNotNullParameter(workfileLockPromptProvider, "workfileLockPromptProvider");
            Intrinsics.checkNotNullParameter(buildSheetUtil, "buildSheetUtil");
            return new CreateWorkfileViewController(activity, new CreateWorkfileView(activity, null, 0, 6, null), new CreateWorkfileViewModel(vehicle, vinCaptureInfo, buildSheetInfo, vinScanProcessorFactory, analyticsService, appViewModel, estimatingApiProvider, estimateSessionManager, workfileLockPromptProvider, buildSheetUtil));
        }
    }
}
