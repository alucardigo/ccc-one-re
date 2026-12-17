package com.cccis.cccone.app.camera.fusionai;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterExitTransitionKt;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorKt;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavBackStackEntryKt;
import androidx.navigation.NavDeepLink;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavType;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import androidx.navigation.compose.NavHostKt;
import com.cccis.cccone.app.camera.fusionai.dataDetectors.AndroidFusionAIPlatformDataDetectionEngineRegistry;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.constants.SettingKeys;
import com.cccis.cccone.onecore.domainObjects.attachment.AttachmentHeader;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.rfmobilex.fusionai.viewModels.camera.FusionAICameraMode;
import com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraModelFactory;
import com.cccis.cccone.rfmobilex.workfilecommon.camera.WorkfileFusionAICameraViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoDetail.PhotoDetailModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.SharedWorkfilePhotoViewerViewModel;
import com.cccis.cccone.rfmobilex.workfilecommon.photoViewer.WorkfilePhotoModel;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.workFile.common.SharedWorkfileActivityBase;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBaseKt;
import com.cccis.cccone.views.workFile.common.WorkfileKoinFallbackModuleStore;
import com.cccis.cccone.views.workFile.common.photoViewer.WorkfileFusionAIPhotoViewerKt;
import com.cccis.cccone.views.workFile.photoCapture.CameraMode;
import com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContextKt;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivityKt;
import com.cccis.cccone.views.workFile.photoViewer.controller.WorkfileKMPSyncUtil;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.cccone.xrfmobile.app.domainObject.AttachmentClassificationType_ExtKt;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.framework.core.android.configuration.UserSettingsService;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.ui.R;
import com.google.accompanist.insets.WindowInsetsKt;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: WorkfileFusionAICameraActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0018\u001a\u00020\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J2\u0010\u001b\u001a\u00020\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0007H\u0082@¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020\u00112\u0006\u0010%\u001a\u00020\u001aH\u0014J\b\u0010&\u001a\u00020\u0011H\u0014J\b\u0010'\u001a\u00020\u0011H\u0016J\b\u0010(\u001a\u00020\u0011H\u0002J\b\u0010)\u001a\u00020\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006*"}, d2 = {"Lcom/cccis/cccone/app/camera/fusionai/WorkfileFusionAICameraActivity;", "Lcom/cccis/cccone/views/workFile/common/SharedWorkfileActivityBase;", "<init>", "()V", "navHostController", "Landroidx/navigation/NavHostController;", "wasViewerRetakeCameraVisible", "", "sharedWorkfileViewModel", "Lcom/cccis/cccone/rfmobilex/workfilecommon/SharedWorkfileViewModel;", "userSettingsService", "Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "getUserSettingsService", "()Lcom/cccis/framework/core/android/configuration/UserSettingsService;", "setUserSettingsService", "(Lcom/cccis/framework/core/android/configuration/UserSettingsService;)V", "inject", "", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "initializeContent", "captureContext", "Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;", "selectedAttachmentType", "Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;", "workfileId", "", "isChecklistCapture", "(Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;Lcom/cccis/cccone/onecore/domainObjects/attachment/AttachmentClassificationType;JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSaveInstanceState", "outState", "onDestroy", "finish", "configureViewerWindow", "configureCameraWindow", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileFusionAICameraActivity extends SharedWorkfileActivityBase {
    public static final int $stable = 8;
    private NavHostController navHostController;
    private SharedWorkfileViewModel sharedWorkfileViewModel;

    @Inject
    public UserSettingsService userSettingsService;
    private boolean wasViewerRetakeCameraVisible;

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initializeContent$lambda$0$0$0$0$0$0$5$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initializeContent$lambda$0$0$0$0$0$0$6$0(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int initializeContent$lambda$0$0$0$0$0$0$8$0(int i) {
        return i;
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
                return authenticatedActivityComponent.getWorkfileCameraComponentFactory().create(this, workfile, workfilePhotoCaptureContext);
            }
            TracerKt.getTracerX().traceError("WorkfileFusionAICameraActivity#createComponent", new IllegalStateException("Workfile is null while creating WorkfileFusionAICameraActivity component for workfileId=" + getWorkfileId()));
        }
        return super.createComponent(parentComponent);
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        AttachmentClassificationType classificationType;
        super.onCreate(savedInstanceState);
        getWindow().setNavigationBarColor(ColorKt.m6641toArgb8_81llA(com.cccis.cccone.app.ui.compose.theme.ColorKt.getCameraToolbarBackground()));
        overridePendingTransition(R.anim.slide_in_bottom, R.anim.hold);
        Parcelable parcelableExtra = getIntent().getParcelableExtra(WorkfileCameraActivityKt.EXTRA_PHOTO_CAPTURE_CONTEXT);
        WorkfilePhotoCaptureContext workfilePhotoCaptureContext = parcelableExtra instanceof WorkfilePhotoCaptureContext ? (WorkfilePhotoCaptureContext) parcelableExtra : null;
        com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType sharedAttachmentClassificationType = (workfilePhotoCaptureContext == null || (classificationType = workfilePhotoCaptureContext.getClassificationType()) == null) ? null : AttachmentClassificationType_ExtKt.toSharedAttachmentClassificationType(classificationType);
        Parcelable parcelableExtra2 = getIntent().getParcelableExtra(WorkfileCameraActivityKt.EXTRA_PHOTO_CAPTURE_CONTEXT);
        WorkfilePhotoCaptureContext workfilePhotoCaptureContext2 = parcelableExtra2 instanceof WorkfilePhotoCaptureContext ? (WorkfilePhotoCaptureContext) parcelableExtra2 : null;
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(workfilePhotoCaptureContext2, sharedAttachmentClassificationType, getIntent().getLongExtra(WorkfileActivityBaseKt.EXTRA_WORKFILE_ID, -1L), workfilePhotoCaptureContext2 != null ? workfilePhotoCaptureContext2.getIsChecklist() : false, null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileFusionAICameraActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$onCreate$1", f = "WorkfileFusionAICameraActivity.kt", i = {0, 1}, l = {132, 136}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, nl = {133, 137}, s = {"L$0", "L$0"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkfilePhotoCaptureContext $captureContext;
        final /* synthetic */ boolean $isChecklistCapture;
        final /* synthetic */ com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType $selectedAttachmentType;
        final /* synthetic */ long $workfileId;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(WorkfilePhotoCaptureContext workfilePhotoCaptureContext, com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType attachmentClassificationType, long j, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$captureContext = workfilePhotoCaptureContext;
            this.$selectedAttachmentType = attachmentClassificationType;
            this.$workfileId = j;
            this.$isChecklistCapture = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = WorkfileFusionAICameraActivity.this.new AnonymousClass1(this.$captureContext, this.$selectedAttachmentType, this.$workfileId, this.$isChecklistCapture, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
        
            if (r9.this$0.initializeContent(r9.$captureContext, r9.$selectedAttachmentType, r9.$workfileId, r9.$isChecklistCapture, r9) == r1) goto L19;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = r9.L$0
                kotlinx.coroutines.CoroutineScope r0 = (kotlinx.coroutines.CoroutineScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r9.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L26
                if (r2 == r4) goto L1e
                if (r2 != r3) goto L16
                kotlin.ResultKt.throwOnFailure(r10)
                goto L6c
            L16:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L1e:
                java.lang.Object r2 = r9.L$1
                com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity r2 = (com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity) r2
                kotlin.ResultKt.throwOnFailure(r10)
                goto L3d
            L26:
                kotlin.ResultKt.throwOnFailure(r10)
                com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity r2 = com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity.this
                r10 = r9
                kotlin.coroutines.Continuation r10 = (kotlin.coroutines.Continuation) r10
                r9.L$0 = r0
                r9.L$1 = r2
                r9.label = r4
                java.lang.String r4 = "WorkfileFusionAICameraActivity"
                java.lang.Object r10 = com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity.access$resolveSharedWorkfileViewModelWithFallback(r2, r4, r10)
                if (r10 != r1) goto L3d
                goto L6b
            L3d:
                com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel r10 = (com.cccis.cccone.rfmobilex.workfilecommon.SharedWorkfileViewModel) r10
                if (r10 != 0) goto L49
                com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity r9 = com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity.this
                r9.finish()
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            L49:
                com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity.access$setSharedWorkfileViewModel$p(r2, r10)
                com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity r2 = com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity.this
                r10 = r3
                com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext r3 = r9.$captureContext
                com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType r4 = r9.$selectedAttachmentType
                long r5 = r9.$workfileId
                boolean r7 = r9.$isChecklistCapture
                r8 = r9
                kotlin.coroutines.Continuation r8 = (kotlin.coroutines.Continuation) r8
                java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r9.L$0 = r0
                r0 = 0
                r9.L$1 = r0
                r9.label = r10
                java.lang.Object r9 = com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity.access$initializeContent(r2, r3, r4, r5, r7, r8)
                if (r9 != r1) goto L6c
            L6b:
                return r1
            L6c:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object initializeContent(final WorkfilePhotoCaptureContext workfilePhotoCaptureContext, final com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType attachmentClassificationType, final long j, final boolean z, Continuation<? super Unit> continuation) {
        Object setting = getUserSettingsService().getSetting(SettingKeys.User.IsFusionAICameraSoundOn, Boxing.boxBoolean(false));
        Intrinsics.checkNotNullExpressionValue(setting, "getSetting(...)");
        final boolean zBooleanValue = ((Boolean) setting).booleanValue();
        final AndroidFusionAIPlatformDataDetectionEngineRegistry androidFusionAIPlatformDataDetectionEngineRegistry = new AndroidFusionAIPlatformDataDetectionEngineRegistry();
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1358699692, true, new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return WorkfileFusionAICameraActivity.initializeContent$lambda$0(this.f$0, workfilePhotoCaptureContext, attachmentClassificationType, z, androidFusionAIPlatformDataDetectionEngineRegistry, j, zBooleanValue, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
        return Unit.INSTANCE;
    }

    static final Unit initializeContent$lambda$0(final WorkfileFusionAICameraActivity workfileFusionAICameraActivity, final WorkfilePhotoCaptureContext workfilePhotoCaptureContext, final com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType attachmentClassificationType, final boolean z, final AndroidFusionAIPlatformDataDetectionEngineRegistry androidFusionAIPlatformDataDetectionEngineRegistry, final long j, final boolean z2, Composer composer, int i) {
        CreationExtras.Empty defaultViewModelCreationExtras;
        ComposerKt.sourceInformation(composer, "C153@7404L1368,175@8805L23,177@8854L8491,177@8842L8503:WorkfileFusionAICameraActivity.kt#taq6j");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1358699692, i, -1, "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity.initializeContent.<anonymous> (WorkfileFusionAICameraActivity.kt:153)");
            }
            ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$initializeContent$2$viewModel$1
                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public /* bridge */ <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
                    return (T) super.create(cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public /* bridge */ <T extends ViewModel> T create(KClass<T> kClass, CreationExtras creationExtras) {
                    return (T) super.create(kClass, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public <T extends ViewModel> T create(Class<T> modelClass) {
                    WorkfilePhotoCaptureContext workfilePhotoCaptureContext2;
                    FusionAICameraMode fusionAICameraMode;
                    CameraMode cameraMode;
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    WorkfileFusionAICameraModelFactory workfileFusionAICameraModelFactory = new WorkfileFusionAICameraModelFactory();
                    WorkfilePhotoCaptureContext workfilePhotoCaptureContext3 = workfilePhotoCaptureContext;
                    if ((workfilePhotoCaptureContext3 != null && workfilePhotoCaptureContext3.getIsRetake()) || (workfilePhotoCaptureContext2 = workfilePhotoCaptureContext) == null || (cameraMode = workfilePhotoCaptureContext2.getCameraMode()) == null || (fusionAICameraMode = WorkfilePhotoCaptureContextKt.toFusionAICameraMode(cameraMode)) == null) {
                        fusionAICameraMode = FusionAICameraMode.MANUAL;
                    }
                    SharedWorkfileViewModel sharedWorkfileViewModel = workfileFusionAICameraActivity.sharedWorkfileViewModel;
                    if (sharedWorkfileViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sharedWorkfileViewModel");
                        sharedWorkfileViewModel = null;
                    }
                    List<AttachmentHeader> attachments = sharedWorkfileViewModel.getModel().getValue().getAttachments();
                    com.cccis.cccone.onecore.domainObjects.attachment.AttachmentClassificationType attachmentClassificationType2 = attachmentClassificationType;
                    boolean z3 = true;
                    boolean z4 = z;
                    WorkfilePhotoCaptureContext workfilePhotoCaptureContext4 = workfilePhotoCaptureContext;
                    if (workfilePhotoCaptureContext4 == null || !workfilePhotoCaptureContext4.getIsRetake()) {
                        z3 = false;
                    }
                    WorkfilePhotoCaptureContext workfilePhotoCaptureContext5 = workfilePhotoCaptureContext;
                    if (workfilePhotoCaptureContext5 == null || workfilePhotoCaptureContext5.getAllowsMultiplePhotoCapture() != z3) {
                        z3 = false;
                    }
                    return new WorkfileFusionAICameraViewModel(workfileFusionAICameraModelFactory.createInstance(fusionAICameraMode, attachments, attachmentClassificationType2, z4, z3, z3), androidFusionAIPlatformDataDetectionEngineRegistry);
                }
            };
            ComposerKt.sourceInformationMarkerStart(composer, 1729797275, "CC(viewModel)N(viewModelStoreOwner,key,factory,extras)56@2573L7,67@2981L63:ViewModel.kt#3tja67");
            ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composer, 6);
            if (current == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            if (current instanceof HasDefaultViewModelProviderFactory) {
                defaultViewModelCreationExtras = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras = CreationExtras.Empty.INSTANCE;
            }
            ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) Reflection.getOrCreateKotlinClass(WorkfileFusionAICameraViewModel.class), current, (String) null, factory, defaultViewModelCreationExtras, composer, 0, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel = (WorkfileFusionAICameraViewModel) viewModel;
            workfileFusionAICameraActivity.navHostController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
            ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(1133592390, true, new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0(this.f$0, j, workfileFusionAICameraViewModel, z2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeContent$lambda$0$0(final WorkfileFusionAICameraActivity workfileFusionAICameraActivity, final long j, final WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C178@8892L8439,178@8872L8459:WorkfileFusionAICameraActivity.kt#taq6j");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1133592390, i, -1, "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity.initializeContent.<anonymous>.<anonymous> (WorkfileFusionAICameraActivity.kt:178)");
            }
            WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(-1990268244, true, new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0(this.f$0, j, workfileFusionAICameraViewModel, z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeContent$lambda$0$0$0(final WorkfileFusionAICameraActivity workfileFusionAICameraActivity, final long j, final WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C182@9092L8221,179@8914L8399:WorkfileFusionAICameraActivity.kt#taq6j");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1990268244, i, -1, "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity.initializeContent.<anonymous>.<anonymous>.<anonymous> (WorkfileFusionAICameraActivity.kt:179)");
            }
            ProvidedValue[] providedValueArr = new ProvidedValue[2];
            providedValueArr[0] = LocalAppDialogCompositionKt.getLocalAppDialog().provides(workfileFusionAICameraActivity.getAppDialog());
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            NavHostController navHostController = workfileFusionAICameraActivity.navHostController;
            if (navHostController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostController = null;
            }
            providedValueArr[1] = localNavController.provides(navHostController);
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, ComposableLambdaKt.rememberComposableLambda(-1449136276, true, new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0(this.f$0, j, workfileFusionAICameraViewModel, z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeContent$lambda$0$0$0$0(final WorkfileFusionAICameraActivity workfileFusionAICameraActivity, final long j, final WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, final boolean z, Composer composer, int i) {
        NavHostController navHostController;
        ComposerKt.sourceInformation(composer, "C187@9358L7933,183@9118L8173:WorkfileFusionAICameraActivity.kt#taq6j");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1449136276, i, -1, "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity.initializeContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WorkfileFusionAICameraActivity.kt:183)");
            }
            NavHostController navHostController2 = workfileFusionAICameraActivity.navHostController;
            if (navHostController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostController = null;
            } else {
                navHostController = navHostController2;
            }
            NavigationRoutes.FusionAICamera fusionAICamera = NavigationRoutes.FusionAICamera.INSTANCE;
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1050540887, "CC(remember):WorkfileFusionAICameraActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workfileFusionAICameraActivity) | composer.changed(j) | composer.changedInstance(workfileFusionAICameraViewModel) | composer.changed(z);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function1 function1 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0(this.f$0, j, workfileFusionAICameraViewModel, z, (NavGraphBuilder) obj);
                    }
                };
                composer.updateRememberedValue(function1);
                objRememberedValue = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NavHostKt.NavHost(navHostController, fusionAICamera, modifierFillMaxSize$default, (Alignment) null, (KClass<?>) null, (Map<KType, NavType<?>>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, (Function1<? super NavGraphBuilder, Unit>) objRememberedValue, composer, 384, 0, 2040);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeContent$lambda$0$0$0$0$0$0(final WorkfileFusionAICameraActivity workfileFusionAICameraActivity, final long j, final WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, final boolean z, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        Function1 function1 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$0((AnimatedContentTransitionScope) obj);
            }
        };
        Function1 function2 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$1((AnimatedContentTransitionScope) obj);
            }
        };
        Function1 function3 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$2((AnimatedContentTransitionScope) obj);
            }
        };
        Function1 function4 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$3((AnimatedContentTransitionScope) obj);
            }
        };
        ComposableLambda composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(1492314093, true, new Function4() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$4(this.f$0, j, workfileFusionAICameraViewModel, z, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.FusionAICamera.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) function1, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) function2, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) function3, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) function4, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaComposableLambdaInstance);
        Function1 function5 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$5((AnimatedContentTransitionScope) obj);
            }
        };
        Function1 function6 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$6((AnimatedContentTransitionScope) obj);
            }
        };
        Function1 function7 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$7((AnimatedContentTransitionScope) obj);
            }
        };
        Function1 function8 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$8((AnimatedContentTransitionScope) obj);
            }
        };
        ComposableLambda composableLambdaComposableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(-1172805468, true, new Function4() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$9(this.f$0, z, workfileFusionAICameraViewModel, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.WorkfileFusionAIPhotoViewer.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) function5, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) function6, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) function7, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) function8, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaComposableLambdaInstance2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnterTransition initializeContent$lambda$0$0$0$0$0$0$0(AnimatedContentTransitionScope composable) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        return EnterTransition.INSTANCE.getNone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExitTransition initializeContent$lambda$0$0$0$0$0$0$1(AnimatedContentTransitionScope composable) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        return ExitTransition.INSTANCE.getNone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnterTransition initializeContent$lambda$0$0$0$0$0$0$2(AnimatedContentTransitionScope composable) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        return EnterTransition.INSTANCE.getNone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExitTransition initializeContent$lambda$0$0$0$0$0$0$3(AnimatedContentTransitionScope composable) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        return ExitTransition.INSTANCE.getNone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeContent$lambda$0$0$0$0$0$0$4(final WorkfileFusionAICameraActivity workfileFusionAICameraActivity, long j, WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, boolean z, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)194@9824L95,194@9803L116,203@10303L635,214@10990L12,198@9953L1083:WorkfileFusionAICameraActivity.kt#taq6j");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1492314093, i, -1, "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity.initializeContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WorkfileFusionAICameraActivity.kt:194)");
        }
        Unit unit = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, -405231636, "CC(remember):WorkfileFusionAICameraActivity.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(workfileFusionAICameraActivity);
        WorkfileFusionAICameraActivity$initializeContent$2$1$1$1$1$1$5$1$1 workfileFusionAICameraActivity$initializeContent$2$1$1$1$1$1$5$1$1RememberedValue = composer.rememberedValue();
        if (zChangedInstance || workfileFusionAICameraActivity$initializeContent$2$1$1$1$1$1$5$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            workfileFusionAICameraActivity$initializeContent$2$1$1$1$1$1$5$1$1RememberedValue = new WorkfileFusionAICameraActivity$initializeContent$2$1$1$1$1$1$5$1$1(workfileFusionAICameraActivity, null);
            composer.updateRememberedValue(workfileFusionAICameraActivity$initializeContent$2$1$1$1$1$1$5$1$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) workfileFusionAICameraActivity$initializeContent$2$1$1$1$1$1$5$1$1RememberedValue, composer, 6);
        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer, -405215768, "CC(remember):WorkfileFusionAICameraActivity.kt#9igjgp");
        boolean zChangedInstance2 = composer.changedInstance(workfileFusionAICameraActivity);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function2() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$4$1$0(this.f$0, (String) obj, ((Boolean) obj2).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function2 function2 = (Function2) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -405194407, "CC(remember):WorkfileFusionAICameraActivity.kt#9igjgp");
        boolean zChangedInstance3 = composer.changedInstance(workfileFusionAICameraActivity);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$4$2$0(this.f$0);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        WorkfileFusionAICameraViewKt.WorkfileFusionAICameraView(j, workfileFusionAICameraViewModel, modifierFillMaxSize$default, 0, z, null, function2, (Function0) objRememberedValue2, composer, 384, 40);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeContent$lambda$0$0$0$0$0$0$4$1$0(WorkfileFusionAICameraActivity workfileFusionAICameraActivity, String guid, boolean z) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        workfileFusionAICameraActivity.setResult(-1, new Intent().putExtra(WorkfileFusionAICameraActivityKt.EXTRA_FUSION_AI_CAPTURED_PHOTO_GUID, guid));
        if (z) {
            workfileFusionAICameraActivity.finish();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeContent$lambda$0$0$0$0$0$0$4$2$0(WorkfileFusionAICameraActivity workfileFusionAICameraActivity) {
        workfileFusionAICameraActivity.finish();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnterTransition initializeContent$lambda$0$0$0$0$0$0$5(AnimatedContentTransitionScope composable) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        return EnterExitTransitionKt.slideInVertically(AnimationSpecKt.tween$default(500, 0, null, 6, null), new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$5$0(((Integer) obj).intValue()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExitTransition initializeContent$lambda$0$0$0$0$0$0$6(AnimatedContentTransitionScope composable) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        return EnterExitTransitionKt.slideOutVertically(AnimationSpecKt.tween$default(500, 0, null, 6, null), new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$6$0(((Integer) obj).intValue()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnterTransition initializeContent$lambda$0$0$0$0$0$0$7(AnimatedContentTransitionScope composable) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        return EnterTransition.INSTANCE.getNone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExitTransition initializeContent$lambda$0$0$0$0$0$0$8(AnimatedContentTransitionScope composable) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        return EnterExitTransitionKt.slideOutVertically(AnimationSpecKt.tween$default(500, 0, null, 6, null), new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$8$0(((Integer) obj).intValue()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeContent$lambda$0$0$0$0$0$0$9(final WorkfileFusionAICameraActivity workfileFusionAICameraActivity, boolean z, final WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        CreationExtras.Empty defaultViewModelCreationExtras;
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation(composer, "CN(backStackEntry)239@12438L95,239@12417L116,245@12813L790,270@14464L2736,262@13943L469,258@13637L3597:WorkfileFusionAICameraActivity.kt#taq6j");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1172805468, i, -1, "com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity.initializeContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WorkfileFusionAICameraActivity.kt:239)");
        }
        Unit unit = Unit.INSTANCE;
        ComposerKt.sourceInformationMarkerStart(composer, -1784620765, "CC(remember):WorkfileFusionAICameraActivity.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(workfileFusionAICameraActivity);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = (Function2) new WorkfileFusionAICameraActivity$initializeContent$2$1$1$1$1$1$10$1$1(workfileFusionAICameraActivity, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue, composer, 6);
        final SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModel = (SharedWorkfilePhotoViewerModel) JsonKt.Json$default(null, new Function1<JsonBuilder, Unit>() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$initializeContent$lambda$0$0$0$0$0$0$9$$inlined$fromJson$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JsonBuilder jsonBuilder) {
                invoke2(jsonBuilder);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(JsonBuilder Json) {
                Intrinsics.checkNotNullParameter(Json, "$this$Json");
                Json.setIgnoreUnknownKeys(true);
            }
        }, 1, null).decodeFromString(SharedWorkfilePhotoViewerModel.INSTANCE.serializer(), ((NavigationRoutes.WorkfileFusionAIPhotoViewer) NavBackStackEntryKt.toRoute(backStackEntry, Reflection.getOrCreateKotlinClass(NavigationRoutes.WorkfileFusionAIPhotoViewer.class))).getModelJson());
        NavBackStackEntry navBackStackEntry = backStackEntry;
        ViewModelProvider.Factory factory = new ViewModelProvider.Factory() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$initializeContent$2$1$1$1$1$1$10$viewerViewModel$1
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public /* bridge */ <T extends ViewModel> T create(Class<T> cls, CreationExtras creationExtras) {
                return (T) super.create(cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public /* bridge */ <T extends ViewModel> T create(KClass<T> kClass, CreationExtras creationExtras) {
                return (T) super.create(kClass, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                return new SharedWorkfilePhotoViewerViewModel(sharedWorkfilePhotoViewerModel, workfileFusionAICameraViewModel);
            }
        };
        int i2 = (i >> 3) & 14;
        ComposerKt.sourceInformationMarkerStart(composer, 1729797275, "CC(viewModel)N(viewModelStoreOwner,key,factory,extras)56@2573L7,67@2981L63:ViewModel.kt#3tja67");
        if (navBackStackEntry instanceof HasDefaultViewModelProviderFactory) {
            defaultViewModelCreationExtras = navBackStackEntry.getDefaultViewModelCreationExtras();
        } else {
            defaultViewModelCreationExtras = CreationExtras.Empty.INSTANCE;
        }
        ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) Reflection.getOrCreateKotlinClass(SharedWorkfilePhotoViewerViewModel.class), navBackStackEntry, (String) null, factory, defaultViewModelCreationExtras, composer, (i2 << 3) & 112, 0);
        ComposerKt.sourceInformationMarkerEnd(composer);
        final SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel = (SharedWorkfilePhotoViewerViewModel) viewModel;
        Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
        ComposerKt.sourceInformationMarkerStart(composer, -1784553292, "CC(remember):WorkfileFusionAICameraActivity.kt#9igjgp");
        boolean zChangedInstance2 = composer.changedInstance(workfileFusionAICameraViewModel) | composer.changedInstance(workfileFusionAICameraActivity) | composer.changedInstance(sharedWorkfilePhotoViewerViewModel) | composer.changedInstance(sharedWorkfilePhotoViewerModel);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$9$1$0(workfileFusionAICameraViewModel, workfileFusionAICameraActivity, sharedWorkfilePhotoViewerViewModel, sharedWorkfilePhotoViewerModel);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        Function0 function0 = (Function0) objRememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1784572231, "CC(remember):WorkfileFusionAICameraActivity.kt#9igjgp");
        boolean zChangedInstance3 = composer.changedInstance(workfileFusionAICameraActivity);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.app.camera.fusionai.WorkfileFusionAICameraActivity$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WorkfileFusionAICameraActivity.initializeContent$lambda$0$0$0$0$0$0$9$2$0(this.f$0, ((Boolean) obj).booleanValue());
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        WorkfileFusionAIPhotoViewerKt.WorkfileFusionAIPhotoViewer(z, sharedWorkfilePhotoViewerViewModel, modifierFillMaxSize$default, function0, (Function1) objRememberedValue3, null, null, composer, 384, 96);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeContent$lambda$0$0$0$0$0$0$9$2$0(WorkfileFusionAICameraActivity workfileFusionAICameraActivity, boolean z) {
        if (z) {
            workfileFusionAICameraActivity.configureCameraWindow();
        } else if (workfileFusionAICameraActivity.wasViewerRetakeCameraVisible) {
            workfileFusionAICameraActivity.configureViewerWindow();
        }
        workfileFusionAICameraActivity.wasViewerRetakeCameraVisible = z;
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit initializeContent$lambda$0$0$0$0$0$0$9$1$0(WorkfileFusionAICameraViewModel workfileFusionAICameraViewModel, WorkfileFusionAICameraActivity workfileFusionAICameraActivity, SharedWorkfilePhotoViewerViewModel sharedWorkfilePhotoViewerViewModel, SharedWorkfilePhotoViewerModel sharedWorkfilePhotoViewerModel) {
        WorkfilePhotoModel photo;
        AttachmentHeader attachment;
        WorkfilePhotoModel photo2;
        AttachmentHeader attachment2;
        workfileFusionAICameraViewModel.onPhotoViewerDismissed();
        IDaggerComponent daggerComponent = workfileFusionAICameraActivity.getDaggerComponent();
        NavHostController navHostController = null;
        WorkfileCameraComponent workfileCameraComponent = daggerComponent instanceof WorkfileCameraComponent ? (WorkfileCameraComponent) daggerComponent : null;
        if (workfileCameraComponent != null) {
            SharedWorkfileViewModel sharedWorkfileViewModel = workfileFusionAICameraActivity.sharedWorkfileViewModel;
            if (sharedWorkfileViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sharedWorkfileViewModel");
                sharedWorkfileViewModel = null;
            }
            new WorkfileKMPSyncUtil(sharedWorkfileViewModel, workfileCameraComponent.workfileBusinessLogic()).syncKMPVehicleData();
        }
        byte[] lastCapturedImageThumbnail = sharedWorkfilePhotoViewerViewModel.getCameraViewModel().getModel().getValue().getLastCapturedImageThumbnail();
        if (lastCapturedImageThumbnail != null) {
            PhotoDetailModel currentPhotoDetail = sharedWorkfilePhotoViewerModel.getCurrentPhotoDetail();
            String guid = (currentPhotoDetail == null || (photo2 = currentPhotoDetail.getPhoto()) == null || (attachment2 = photo2.getAttachment()) == null) ? null : attachment2.getGuid();
            PhotoDetailModel currentPhotoDetail2 = sharedWorkfilePhotoViewerViewModel.getModel().getValue().getCurrentPhotoDetail();
            String guid2 = (currentPhotoDetail2 == null || (photo = currentPhotoDetail2.getPhoto()) == null || (attachment = photo.getAttachment()) == null) ? null : attachment.getGuid();
            if (guid != null && guid2 != null && !Intrinsics.areEqual(guid, guid2)) {
                workfileFusionAICameraViewModel.getCameraViewModel().replaceSessionCapturedPhotoGuid(guid, guid2, lastCapturedImageThumbnail);
            } else {
                if (guid2 == null) {
                    guid2 = workfileFusionAICameraViewModel.getCameraViewModel().getModel().getValue().getLastThumbnailImageGuid();
                }
                workfileFusionAICameraViewModel.getCameraViewModel().setLastCapturedThumbnailState(guid2, lastCapturedImageThumbnail);
            }
        }
        NavHostController navHostController2 = workfileFusionAICameraActivity.navHostController;
        if (navHostController2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navHostController");
        } else {
            navHostController = navHostController2;
        }
        navHostController.popBackStack();
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.views.workFile.common.WorkfileActivityBase, com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        WorkFile workfile = getWorkfile();
        if (workfile != null) {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new WorkfileFusionAICameraActivity$onSaveInstanceState$1$1(this, workfile, null), 3, null);
        }
    }

    @Override // com.cccis.cccone.views.workFile.common.WorkfileActivityBase, com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Activity
    public void finish() {
        try {
            IDaggerComponent daggerComponent = getDaggerComponent();
            SharedWorkfileViewModel sharedWorkfileViewModel = null;
            WorkfileCameraComponent workfileCameraComponent = daggerComponent instanceof WorkfileCameraComponent ? (WorkfileCameraComponent) daggerComponent : null;
            if (workfileCameraComponent != null && this.sharedWorkfileViewModel != null) {
                SharedWorkfileViewModel sharedWorkfileViewModel2 = this.sharedWorkfileViewModel;
                if (sharedWorkfileViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sharedWorkfileViewModel");
                    sharedWorkfileViewModel2 = null;
                }
                WorkfileKMPSyncUtil workfileKMPSyncUtil = new WorkfileKMPSyncUtil(sharedWorkfileViewModel2, workfileCameraComponent.workfileBusinessLogic());
                SharedWorkfileViewModel sharedWorkfileViewModel3 = this.sharedWorkfileViewModel;
                if (sharedWorkfileViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sharedWorkfileViewModel");
                } else {
                    sharedWorkfileViewModel = sharedWorkfileViewModel3;
                }
                if (sharedWorkfileViewModel.getFusionAISessionCache().getSessionState().getValue().getVehicleDetectedDataSet()) {
                    workfileKMPSyncUtil.syncKMPVehicleData();
                }
                if (WorkfileKoinFallbackModuleStore.INSTANCE.isActive()) {
                    workfileKMPSyncUtil.syncKMPAttachments();
                }
            }
        } catch (Exception e) {
            TracerKt.getTracerX().traceError("WorkfileFusionAICameraActivity#finish", e);
        }
        super.finish();
        overridePendingTransition(R.anim.hold, R.anim.slide_out_bottom);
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
    public final void configureCameraWindow() {
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        decorView.setOnApplyWindowInsetsListener(null);
        decorView.setPadding(0, 0, 0, 0);
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(getWindow(), decorView);
        insetsController.setAppearanceLightStatusBars(false);
        insetsController.setAppearanceLightNavigationBars(false);
        decorView.requestApplyInsets();
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(ColorKt.m6641toArgb8_81llA(com.cccis.cccone.app.ui.compose.theme.ColorKt.getCameraToolbarBackground()));
    }
}
