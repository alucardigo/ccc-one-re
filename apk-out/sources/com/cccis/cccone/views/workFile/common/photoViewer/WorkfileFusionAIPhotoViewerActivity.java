package com.cccis.cccone.views.workFile.common.photoViewer;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.businessLogic.IWorkfileBusinessLogic;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.p002domainobjects.Vehicle;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModelFactory;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.workFile.common.SharedWorkfileActivityBase;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBaseKt;
import com.cccis.cccone.views.workFile.common.WorkfileKoinFallbackModuleStore;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.models.WorkfileModelKt;
import com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivityKt;
import com.cccis.cccone.views.workFile.photoViewer.controller.WorkfileKMPSyncUtil;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.ui.R;
import com.google.accompanist.insets.WindowInsetsKt;
import java.util.Iterator;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: WorkfileFusionAIPhotoViewerActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0013\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001*B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u0016H\u0014J\u0014\u0010\u001c\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020 H\u0014J\u0012\u0010!\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010 H\u0014J\b\u0010#\u001a\u00020\u0016H\u0002J\b\u0010$\u001a\u00020\u0016H\u0002J\n\u0010%\u001a\u0004\u0018\u00010&H\u0002J\b\u0010'\u001a\u00020\u0016H\u0002J\b\u0010(\u001a\u00020\u0016H\u0002J\b\u0010)\u001a\u00020\u0016H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0010\u001a\u00020\u0011X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014¨\u0006+"}, d2 = {"Lcom/cccis/cccone/views/workFile/common/photoViewer/WorkfileFusionAIPhotoViewerActivity;", "Lcom/cccis/cccone/views/workFile/common/SharedWorkfileActivityBase;", "<init>", "()V", "viewModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/photoViewer/SharedWorkfilePhotoViewerViewModel;", "sharedWorkfileViewModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel;", "wasCameraVisible", "", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getUserSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "setUserSettingsService", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "workfileBusinessLogic", "Lcom/cccis/cccone/businessLogic/IWorkfileBusinessLogic;", "backPressedCallback", "com/cccis/cccone/views/workFile/common/photoViewer/WorkfileFusionAIPhotoViewerActivity$backPressedCallback$1", "Lcom/cccis/cccone/views/workFile/common/photoViewer/WorkfileFusionAIPhotoViewerActivity$backPressedCallback$1;", "inject", "", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "onPause", "createComponent", "parentComponent", "onSaveInstanceState", "outState", "Landroid/os/Bundle;", "onCreate", "savedInstanceState", "configureViewerWindow", "configureRetakeCameraWindow", "syncFusionAIPhotoViewerStateToNative", "Lcom/cccis/cccone/domainobjects/WorkFile;", "dismissViewer", "updatePhotoViewerResult", "finishAfterTransition", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileFusionAIPhotoViewerActivity extends SharedWorkfileActivityBase {

    @Deprecated
    public static final String KEY_CURRENT_PHOTO_GUID = "FusionAIPhotoViewer_currentPhotoGuid";

    @Deprecated
    public static final String KEY_SHOW_CAMERA = "FusionAIPhotoViewer_showCamera";
    private final WorkfileFusionAIPhotoViewerActivity$backPressedCallback$1 backPressedCallback = new OnBackPressedCallback() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity$backPressedCallback$1
        {
            super(true);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel = null;
            if (this.this$0.viewModel != null) {
                SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel2 = this.this$0.viewModel;
                if (sharedWorkfilePhotoViewerViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    sharedWorkfilePhotoViewerViewModel2 = null;
                }
                if (sharedWorkfilePhotoViewerViewModel2.getModel().getValue().getShowCamera()) {
                    SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel3 = this.this$0.viewModel;
                    if (sharedWorkfilePhotoViewerViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    } else {
                        sharedWorkfilePhotoViewerViewModel = sharedWorkfilePhotoViewerViewModel3;
                    }
                    sharedWorkfilePhotoViewerViewModel.onCameraDismissed();
                    this.this$0.configureViewerWindow();
                    return;
                }
            }
            if (this.this$0.viewModel != null) {
                SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel4 = this.this$0.viewModel;
                if (sharedWorkfilePhotoViewerViewModel4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    sharedWorkfilePhotoViewerViewModel = sharedWorkfilePhotoViewerViewModel4;
                }
                sharedWorkfilePhotoViewerViewModel.onDismissed();
                this.this$0.dismissViewer();
                return;
            }
            setEnabled(false);
            this.this$0.getOnBackPressedDispatcher().onBackPressed();
            setEnabled(true);
        }
    };
    private SharedWorkfileViewModel sharedWorkfileViewModel;

    @Inject
    public UserSettingsService userSettingsService;
    private SharedWorkfilePhotoViewerViewModel viewModel;
    private boolean wasCameraVisible;
    private IWorkfileBusinessLogic workfileBusinessLogic;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: WorkfileFusionAIPhotoViewerActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/cccis/cccone/views/workFile/common/photoViewer/WorkfileFusionAIPhotoViewerActivity$Companion;", "", "<init>", "()V", "KEY_CURRENT_PHOTO_GUID", "", "KEY_SHOW_CAMERA", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final UserSettingsService getUserSettingsService() {
        UserSettingsService userSettingsService = this.userSettingsService;
        if (userSettingsService != null) {
            return userSettingsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("userSettingsService");
        return null;
    }

    public final void setUserSettingsService(UserSettingsService userSettingsService) {
        Intrinsics.checkNotNullParameter(userSettingsService, "<set-?>");
        this.userSettingsService = userSettingsService;
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof WorkfileCameraComponent) {
            WorkfileCameraComponent.INSTANCE.inject(instance, (WorkfileCameraComponent) component);
        }
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel = this.viewModel;
        if (sharedWorkfilePhotoViewerViewModel != null) {
            if (sharedWorkfilePhotoViewerViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharedWorkfilePhotoViewerViewModel = null;
            }
            sharedWorkfilePhotoViewerViewModel.syncSharedAttachmentState();
        }
        if (this.sharedWorkfileViewModel != null && this.workfileBusinessLogic != null) {
            syncFusionAIPhotoViewerStateToNative();
        }
        super.onPause();
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if (parentComponent instanceof AuthenticatedActivityComponent) {
            AuthenticatedActivityComponent authenticatedActivityComponent = (AuthenticatedActivityComponent) parentComponent;
            authenticatedActivityComponent.inject(this);
            Parcelable parcelableExtra = getIntent().getParcelableExtra(WorkfileCameraActivityKt.EXTRA_PHOTO_CAPTURE_CONTEXT);
            WorkfilePhotoCaptureContext workfilePhotoCaptureContext = parcelableExtra instanceof WorkfilePhotoCaptureContext ? (WorkfilePhotoCaptureContext) parcelableExtra : null;
            if (workfilePhotoCaptureContext == null) {
                workfilePhotoCaptureContext = new WorkfilePhotoCaptureContext(null, null, null, null, null, false, false, false, false, null, null, null, null, null, false, false, false, 131071, null);
            }
            WorkFile workfile = getWorkfile();
            if (workfile != null) {
                WorkfileCameraComponent workfileCameraComponentCreate = authenticatedActivityComponent.getWorkfileCameraComponentFactory().create(this, workfile, workfilePhotoCaptureContext);
                this.workfileBusinessLogic = workfileCameraComponentCreate.workfileBusinessLogic();
                return workfileCameraComponentCreate;
            }
            TracerKt.getTracerX().traceError("WorkfileFusionAIPhotoViewerActivity#createComponent", new IllegalStateException("Workfile is null while creating WorkfileFusionAIPhotoViewerActivity component for workfileId=" + getWorkfileId()));
        }
        return super.createComponent(parentComponent);
    }

    @Override // com.cccis.cccone.views.workFile.common.WorkfileActivityBase, com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        WorkfilePhotoModel photo;
        AttachmentHeader attachment;
        String guid;
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel = this.viewModel;
        if (sharedWorkfilePhotoViewerViewModel != null) {
            SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel2 = null;
            if (sharedWorkfilePhotoViewerViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                sharedWorkfilePhotoViewerViewModel = null;
            }
            PhotoDetailModel currentPhotoDetail = sharedWorkfilePhotoViewerViewModel.getModel().getValue().getCurrentPhotoDetail();
            if (currentPhotoDetail != null && (photo = currentPhotoDetail.getPhoto()) != null && (attachment = photo.getAttachment()) != null && (guid = attachment.getGuid()) != null) {
                outState.putString(KEY_CURRENT_PHOTO_GUID, guid);
            }
            SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel3 = this.viewModel;
            if (sharedWorkfilePhotoViewerViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                sharedWorkfilePhotoViewerViewModel2 = sharedWorkfilePhotoViewerViewModel3;
            }
            outState.putBoolean(KEY_SHOW_CAMERA, sharedWorkfilePhotoViewerViewModel2.getModel().getValue().getShowCamera());
        }
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        overridePendingTransition(R.anim.slide_in_right, R.anim.hold);
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        String stringExtra = getIntent().getStringExtra(WorkfileFusionAIPhotoViewerActivityKt.EXTRA_WORKFILE_FUSION_AI_PHOTO_VIEWER_SELECTED_PHOTO_GUID);
        if (stringExtra != null) {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(savedInstanceState, stringExtra, null), 3, null);
        } else {
            finishAfterTransition();
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileFusionAIPhotoViewerActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity$onCreate$1", f = "WorkfileFusionAIPhotoViewerActivity.kt", i = {0}, l = {146}, m = "invokeSuspend", n = {"$this$launch"}, nl = {147}, s = {"L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bundle $savedInstanceState;
        final /* synthetic */ String $selectedPhotoGuid;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Bundle bundle, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$savedInstanceState = bundle;
            this.$selectedPhotoGuid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = WorkfileFusionAIPhotoViewerActivity.this.new AnonymousClass1(this.$savedInstanceState, this.$selectedPhotoGuid, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v12, types: [T, com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel] */
        /* JADX WARN: Type inference failed for: r5v19, types: [T, com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WorkfileFusionAIPhotoViewerActivity workfileFusionAIPhotoViewerActivity;
            Object objResolveSharedWorkfileViewModelWithFallback;
            String string;
            Object next;
            AttachmentHeader attachment;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                workfileFusionAIPhotoViewerActivity = WorkfileFusionAIPhotoViewerActivity.this;
                this.L$0 = coroutineScope;
                this.L$1 = workfileFusionAIPhotoViewerActivity;
                this.label = 1;
                objResolveSharedWorkfileViewModelWithFallback = workfileFusionAIPhotoViewerActivity.resolveSharedWorkfileViewModelWithFallback("WorkfileFusionAIPhotoViewerActivity", this);
                if (objResolveSharedWorkfileViewModelWithFallback == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                WorkfileFusionAIPhotoViewerActivity workfileFusionAIPhotoViewerActivity2 = (WorkfileFusionAIPhotoViewerActivity) this.L$1;
                ResultKt.throwOnFailure(obj);
                workfileFusionAIPhotoViewerActivity = workfileFusionAIPhotoViewerActivity2;
                objResolveSharedWorkfileViewModelWithFallback = obj;
            }
            SharedWorkfileViewModel sharedWorkfileViewModel = (SharedWorkfileViewModel) objResolveSharedWorkfileViewModelWithFallback;
            if (sharedWorkfileViewModel != null) {
                workfileFusionAIPhotoViewerActivity.sharedWorkfileViewModel = sharedWorkfileViewModel;
                Bundle bundle = this.$savedInstanceState;
                if (bundle == null || (string = bundle.getString(WorkfileFusionAIPhotoViewerActivity.KEY_CURRENT_PHOTO_GUID)) == null) {
                    string = this.$selectedPhotoGuid;
                }
                Bundle bundle2 = this.$savedInstanceState;
                boolean z = bundle2 != null ? bundle2.getBoolean(WorkfileFusionAIPhotoViewerActivity.KEY_SHOW_CAMERA, false) : false;
                SharedWorkfileViewModel sharedWorkfileViewModel2 = WorkfileFusionAIPhotoViewerActivity.this.sharedWorkfileViewModel;
                if (sharedWorkfileViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sharedWorkfileViewModel");
                    sharedWorkfileViewModel2 = null;
                }
                Iterator<T> it = sharedWorkfileViewModel2.getModel().getValue().getAttachments().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((AttachmentHeader) next).getGuid(), string));
                AttachmentHeader attachmentHeader = (AttachmentHeader) next;
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                SharedWorkfilePhotoViewerModelFactory.Companion companion = SharedWorkfilePhotoViewerModelFactory.INSTANCE;
                SharedWorkfileViewModel sharedWorkfileViewModel3 = WorkfileFusionAIPhotoViewerActivity.this.sharedWorkfileViewModel;
                if (sharedWorkfileViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sharedWorkfileViewModel");
                    sharedWorkfileViewModel3 = null;
                }
                objectRef.element = companion.createInstance(sharedWorkfileViewModel3.getModel().getValue().getAttachments(), attachmentHeader);
                if (z) {
                    objectRef.element = SharedWorkfilePhotoViewerModel.copy$default((SharedWorkfilePhotoViewerModel) objectRef.element, null, null, null, true, false, 23, null);
                }
                WorkfileFusionAIPhotoViewerActivity.this.viewModel = (SharedWorkfilePhotoViewerViewModel) new ViewModelProvider(WorkfileFusionAIPhotoViewerActivity.this, new ViewModelProvider.Factory() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity.onCreate.1.2
                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public /* bridge */ <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
                        return (T) super.create(cls, creationExtras);
                    }

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public /* bridge */ <T extends ViewModel> T create(KClass<T> kClass, CreationExtras creationExtras) {
                        return (T) super.create(kClass, creationExtras);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public <T extends ViewModel> T create(Class<T> modelClass) {
                        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                        return new SharedWorkfilePhotoViewerViewModel(objectRef.element, null, 2, 0 == true ? 1 : 0);
                    }
                }).get(SharedWorkfilePhotoViewerViewModel.class);
                WorkfileFusionAIPhotoViewerActivity workfileFusionAIPhotoViewerActivity3 = WorkfileFusionAIPhotoViewerActivity.this;
                if (z) {
                    SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel = workfileFusionAIPhotoViewerActivity3.viewModel;
                    if (sharedWorkfilePhotoViewerViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        sharedWorkfilePhotoViewerViewModel = null;
                    }
                    PhotoDetailModel currentPhotoDetail = sharedWorkfilePhotoViewerViewModel.getModel().getValue().getCurrentPhotoDetail();
                    WorkfilePhotoModel photo = currentPhotoDetail != null ? currentPhotoDetail.getPhoto() : null;
                    SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel2 = WorkfileFusionAIPhotoViewerActivity.this.viewModel;
                    if (sharedWorkfilePhotoViewerViewModel2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        sharedWorkfilePhotoViewerViewModel2 = null;
                    }
                    sharedWorkfilePhotoViewerViewModel2.getCameraViewModel().setIsRetakeMode(true, (photo == null || (attachment = photo.getAttachment()) == null) ? null : attachment.getLabel());
                    WorkfileFusionAIPhotoViewerActivity.this.configureRetakeCameraWindow();
                } else {
                    workfileFusionAIPhotoViewerActivity3.configureViewerWindow();
                }
                Object setting = WorkfileFusionAIPhotoViewerActivity.this.getUserSettingsService().getSetting(SettingKeys.User.IsFusionAICameraSoundOn, Boxing.boxBoolean(false));
                Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
                final boolean zBooleanValue = ((Boolean) setting).booleanValue();
                final WorkfileFusionAIPhotoViewerActivity workfileFusionAIPhotoViewerActivity4 = WorkfileFusionAIPhotoViewerActivity.this;
                ComponentActivityKt.setContent$default(workfileFusionAIPhotoViewerActivity4, null, ComposableLambdaKt.composableLambdaInstance(-942832519, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity$onCreate$1$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return WorkfileFusionAIPhotoViewerActivity.AnonymousClass1.invokeSuspend$lambda$2(workfileFusionAIPhotoViewerActivity4, zBooleanValue, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }), 1, null);
                return Unit.INSTANCE;
            }
            WorkfileFusionAIPhotoViewerActivity.this.finishAfterTransition();
            return Unit.INSTANCE;
        }

        static final Unit invokeSuspend$lambda$2(final WorkfileFusionAIPhotoViewerActivity workfileFusionAIPhotoViewerActivity, final boolean z, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C189@8362L1086,189@8350L1098:WorkfileFusionAIPhotoViewerActivity.kt#1zedq3");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-942832519, i, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity.onCreate.<anonymous>.<anonymous> (WorkfileFusionAIPhotoViewerActivity.kt:189)");
                }
                ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(419635359, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity$onCreate$1$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkfileFusionAIPhotoViewerActivity.AnonymousClass1.invokeSuspend$lambda$2$0(workfileFusionAIPhotoViewerActivity, z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, 48, 1);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$0(final WorkfileFusionAIPhotoViewerActivity workfileFusionAIPhotoViewerActivity, final boolean z, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C190@8404L1026,190@8384L1046:WorkfileFusionAIPhotoViewerActivity.kt#1zedq3");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(419635359, i, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (WorkfileFusionAIPhotoViewerActivity.kt:190)");
                }
                WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(-280562055, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity$onCreate$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkfileFusionAIPhotoViewerActivity.AnonymousClass1.invokeSuspend$lambda$2$0$0(workfileFusionAIPhotoViewerActivity, z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, 384, 3);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$0$0(final WorkfileFusionAIPhotoViewerActivity workfileFusionAIPhotoViewerActivity, final boolean z, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C193@8545L863,191@8430L978:WorkfileFusionAIPhotoViewerActivity.kt#1zedq3");
            if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
                composer.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-280562055, i, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WorkfileFusionAIPhotoViewerActivity.kt:191)");
                }
                CompositionLocalKt.CompositionLocalProvider(LocalAppDialogCompositionKt.getLocalAppDialog().provides(workfileFusionAIPhotoViewerActivity.getAppDialog()), ComposableLambdaKt.rememberComposableLambda(-1585768007, true, new Function2() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity$onCreate$1$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkfileFusionAIPhotoViewerActivity.AnonymousClass1.invokeSuspend$lambda$2$0$0$0(workfileFusionAIPhotoViewerActivity, z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer, 54), composer, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$0$0$0(final WorkfileFusionAIPhotoViewerActivity workfileFusionAIPhotoViewerActivity, boolean z, Composer composer, int i) {
            ComposerKt.sourceInformation(composer, "C197@8778L87,200@8927L423,194@8575L807:WorkfileFusionAIPhotoViewerActivity.kt#1zedq3");
            if (composer.shouldExecute((i & 3) != 2, i & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1585768007, i, -1, "com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WorkfileFusionAIPhotoViewerActivity.kt:194)");
                }
                SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel = workfileFusionAIPhotoViewerActivity.viewModel;
                if (sharedWorkfilePhotoViewerViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    sharedWorkfilePhotoViewerViewModel = null;
                }
                SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel2 = sharedWorkfilePhotoViewerViewModel;
                ComposerKt.sourceInformationMarkerStart(composer, 790342896, "CC(remember):WorkfileFusionAIPhotoViewerActivity.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(workfileFusionAIPhotoViewerActivity);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity$onCreate$1$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return WorkfileFusionAIPhotoViewerActivity.AnonymousClass1.invokeSuspend$lambda$2$0$0$0$0$0(workfileFusionAIPhotoViewerActivity);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function0 function0 = (Function0) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 790348000, "CC(remember):WorkfileFusionAIPhotoViewerActivity.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(workfileFusionAIPhotoViewerActivity);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerActivity$onCreate$1$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return WorkfileFusionAIPhotoViewerActivity.AnonymousClass1.invokeSuspend$lambda$2$0$0$0$1$0(workfileFusionAIPhotoViewerActivity, ((Boolean) obj).booleanValue());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer(z, sharedWorkfilePhotoViewerViewModel2, null, function0, (Function1) objRememberedValue2, null, null, composer, 0, 100);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$0$0$0$0$0(WorkfileFusionAIPhotoViewerActivity workfileFusionAIPhotoViewerActivity) {
            workfileFusionAIPhotoViewerActivity.dismissViewer();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$0$0$0$1$0(WorkfileFusionAIPhotoViewerActivity workfileFusionAIPhotoViewerActivity, boolean z) {
            if (z) {
                workfileFusionAIPhotoViewerActivity.configureRetakeCameraWindow();
            } else if (workfileFusionAIPhotoViewerActivity.wasCameraVisible) {
                workfileFusionAIPhotoViewerActivity.configureViewerWindow();
            }
            workfileFusionAIPhotoViewerActivity.wasCameraVisible = z;
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void configureViewerWindow() {
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        WindowCompat.setDecorFitsSystemWindows(getWindow(), true);
        decorView.setOnApplyWindowInsetsListener(null);
        decorView.setPadding(0, 0, 0, 0);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), decorView);
        insetsController.setAppearanceLightStatusBars(true);
        insetsController.setAppearanceLightNavigationBars(true);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
            getWindow().setStatusBarContrastEnforced(false);
        }
        decorView.requestApplyInsets();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void configureRetakeCameraWindow() {
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        decorView.setOnApplyWindowInsetsListener(null);
        decorView.setPadding(0, 0, 0, 0);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), decorView);
        if (insetsController != null) {
            insetsController.setAppearanceLightStatusBars(false);
            insetsController.setAppearanceLightNavigationBars(false);
        }
        decorView.requestApplyInsets();
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(ColorKt.m6641toArgb8_81llA(com.cccis.cccone.app.ui.compose.theme.ColorKt.getCameraToolbarBackground()));
    }

    private final WorkFile syncFusionAIPhotoViewerStateToNative() {
        Vehicle vehicle;
        Vehicle vehicle2;
        SharedWorkfileViewModel sharedWorkfileViewModel = this.sharedWorkfileViewModel;
        Long l = null;
        if (sharedWorkfileViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sharedWorkfileViewModel");
            sharedWorkfileViewModel = null;
        }
        IWorkfileBusinessLogic iWorkfileBusinessLogic = this.workfileBusinessLogic;
        if (iWorkfileBusinessLogic == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileBusinessLogic");
            iWorkfileBusinessLogic = null;
        }
        WorkfileKMPSyncUtil workfileKMPSyncUtil = new WorkfileKMPSyncUtil(sharedWorkfileViewModel, iWorkfileBusinessLogic);
        workfileKMPSyncUtil.syncKMPVehicleData();
        workfileKMPSyncUtil.syncKMPAttachments();
        IWorkfileBusinessLogic iWorkfileBusinessLogic2 = this.workfileBusinessLogic;
        if (iWorkfileBusinessLogic2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("workfileBusinessLogic");
            iWorkfileBusinessLogic2 = null;
        }
        WorkFileModel value = iWorkfileBusinessLogic2.getWorkfileState().getValue();
        WorkFile workfile = value != null ? WorkfileModelKt.toWorkfile(value) : null;
        Integer num = (workfile == null || (vehicle2 = workfile.vehicleInfo) == null) ? null : vehicle2.fuelLevel;
        if (workfile != null && (vehicle = workfile.vehicleInfo) != null) {
            l = vehicle.mileageIn;
        }
        Tracer.traceDebug("PhotoViewerLauncher.syncFusionAIPhotoViewerStateToCurrent: Result workfile vehicle - fuelLevel=" + num + ", mileageIn=" + l, new Object[0]);
        return workfile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissViewer() {
        updatePhotoViewerResult();
        WorkfileKoinFallbackModuleStore.INSTANCE.unloadAndClear();
        finishAfterTransition();
    }

    private final void updatePhotoViewerResult() {
        SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel = this.viewModel;
        if (sharedWorkfilePhotoViewerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            sharedWorkfilePhotoViewerViewModel = null;
        }
        sharedWorkfilePhotoViewerViewModel.syncSharedAttachmentState();
        syncFusionAIPhotoViewerStateToNative();
        Intent intent = new Intent();
        intent.putExtra(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, getIntent().getLongExtra(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, -1L));
        intent.putExtra(WorkfileFusionAIPhotoViewerActivityKt.EXTRA_IS_FUSION_AI_PHOTO_VIEWER_RESULT, true);
        Unit unit = Unit.INSTANCE;
        setResult(-1, intent);
    }

    @Override // android.app.Activity
    public void finishAfterTransition() {
        super.finishAfterTransition();
        overridePendingTransition(0, R.anim.slide_out_right);
    }
}
