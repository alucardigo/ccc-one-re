package com.cccis.cccone.views.workFile.photoCapture.controller;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.activity.OnBackPressedCallback;
import androidx.fragment.app.Fragment;
import com.cccis.cccone.R;
import com.cccis.cccone.app.CCCOneApplication;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.p002domainobjects.WorkFile;
import com.cccis.cccone.p002domainobjects.workfile.IWorkfileRepository;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.workFile.areas.photos.analytics.AdditionalPhotosCaptured;
import com.cccis.cccone.views.workFile.common.IWorkfileStateController;
import com.cccis.cccone.views.workFile.models.WorkFileModel;
import com.cccis.cccone.views.workFile.photoCapture.WorkfileCameraComponent;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext;
import com.cccis.framework.camera.CameraActivity;
import com.cccis.framework.camera.CameraActivityKt;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.serialization.JsonSerializer;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;

/* JADX INFO: compiled from: WorkfileCameraActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000*\u0001'\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0012\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0014J\u0010\u0010-\u001a\u00020*2\u0006\u0010.\u001a\u00020/H\u0016J\u001a\u00100\u001a\u00020*2\u0006\u00101\u001a\u0002022\b\u00103\u001a\u0004\u0018\u000104H\u0016J\u0014\u00105\u001a\u0004\u0018\u0001042\b\u00106\u001a\u0004\u0018\u000104H\u0016J\b\u00107\u001a\u00020*H\u0014J\u0010\u00108\u001a\u00020*H\u0090@¢\u0006\u0004\b9\u0010:J\b\u0010;\u001a\u00020*H\u0002J\b\u0010<\u001a\u00020*H\u0016J\u0010\u0010=\u001a\u00020*2\u0006\u0010>\u001a\u00020,H\u0014J\u0010\u0010?\u001a\u00020*2\u0006\u0010+\u001a\u00020,H\u0014J\b\u0010@\u001a\u00020AH\u0002R\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0018X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0016@\u0016X\u0097.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\u0002X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0010\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0004\n\u0002\u0010(¨\u0006B"}, d2 = {"Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfileCameraActivity;", "Lcom/cccis/framework/camera/CameraActivity;", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfileCameraFragment;", "Lcom/cccis/cccone/views/workFile/common/IWorkfileStateController;", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "()V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "activity", "Landroid/app/Activity;", "getActivity", "()Landroid/app/Activity;", "workfile", "Lcom/cccis/cccone/domainobjects/WorkFile;", "getWorkfile", "()Lcom/cccis/cccone/domainobjects/WorkFile;", "workfileId", "", "getWorkfileId", "()J", "layoutResourceID", "", "getLayoutResourceID", "()I", "workfileRepository", "Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "getWorkfileRepository", "()Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;", "setWorkfileRepository", "(Lcom/cccis/cccone/domainobjects/workfile/IWorkfileRepository;)V", "cameraFragment", "getCameraFragment", "()Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfileCameraFragment;", "setCameraFragment", "(Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfileCameraFragment;)V", "backPressedCallback", "com/cccis/cccone/views/workFile/photoCapture/controller/WorkfileCameraActivity$backPressedCallback$1", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfileCameraActivity$backPressedCallback$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onAttachFragment", "fragment", "Landroidx/fragment/app/Fragment;", "inject", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "onDonePressed", "onBackPressedInternal", "onBackPressedInternal$androidApp", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trackAnalytics", "updateActivityResult", "onSaveInstanceState", "outState", "onRestoreInstanceState", "createCaptureContext", "Lcom/cccis/cccone/views/workFile/photoCapture/WorkfilePhotoCaptureContext;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class WorkfileCameraActivity extends CameraActivity<WorkfileCameraFragment> implements IWorkfileStateController, CoroutineScope {
    public static final int $stable = 8;
    private WorkfileCameraFragment cameraFragment;

    @Inject
    public IWorkfileRepository workfileRepository;
    private final CoroutineContext coroutineContext = JobKt__JobKt.Job$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain());
    private final int layoutResourceID = R.layout.activity_workfile_camera;
    private final WorkfileCameraActivity$backPressedCallback$1 backPressedCallback = new OnBackPressedCallback() { // from class: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity$backPressedCallback$1
        {
            super(true);
        }

        @Override // androidx.activity.OnBackPressedCallback
        public void handleOnBackPressed() {
            BuildersKt__Builders_commonKt.launch$default(this.this$0, null, null, new WorkfileCameraActivity$backPressedCallback$1$handleOnBackPressed$1(this.this$0, null), 3, null);
        }
    };

    public Object onBackPressedInternal$androidApp(Continuation<? super Unit> continuation) {
        return onBackPressedInternal$suspendImpl(this, continuation);
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController
    public /* bridge */ Long getWorkfileIdFromIntent(Intent intent) {
        return super.getWorkfileIdFromIntent(intent);
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController, com.cccis.cccone.views.workFile.common.IWorkfileStateRestorer
    public /* bridge */ WorkFile loadWorkfileFromRepository(long j) {
        return super.loadWorkfileFromRepository(j);
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController, com.cccis.cccone.views.workFile.common.IWorkfileStateSaver
    public /* bridge */ Object saveWorkfileToRepository(WorkFile workFile, Continuation<? super Unit> continuation) {
        return super.saveWorkfileToRepository(workFile, continuation);
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController
    public /* bridge */ void traceMissingParamErrorAndFinish(String str) {
        super.traceMissingParamErrorAndFinish(str);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, kotlinx.coroutines.CoroutineScope
    /* JADX INFO: renamed from: getCoroutineContext, reason: from getter */
    public CoroutineContext getJob() {
        return this.coroutineContext;
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController
    public Activity getActivity() {
        return this;
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController
    public WorkFile getWorkfile() {
        return loadWorkfileFromRepository(getWorkfileId());
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController
    public long getWorkfileId() {
        Long workfileIdFromIntent = getWorkfileIdFromIntent(getIntent());
        if (workfileIdFromIntent != null) {
            return workfileIdFromIntent.longValue();
        }
        throw new IllegalArgumentException("WorkfileId is required");
    }

    @Override // com.cccis.framework.camera.CameraActivity
    protected int getLayoutResourceID() {
        return this.layoutResourceID;
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController
    public IWorkfileRepository getWorkfileRepository() {
        IWorkfileRepository iWorkfileRepository = this.workfileRepository;
        if (iWorkfileRepository != null) {
            return iWorkfileRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileRepository");
        return null;
    }

    @Override // com.cccis.cccone.views.workFile.common.IWorkfileStateController
    public void setWorkfileRepository(IWorkfileRepository iWorkfileRepository) {
        Intrinsics.checkNotNullParameter(iWorkfileRepository, "<set-?>");
        this.workfileRepository = iWorkfileRepository;
    }

    protected final WorkfileCameraFragment getCameraFragment() {
        return this.cameraFragment;
    }

    protected final void setCameraFragment(WorkfileCameraFragment workfileCameraFragment) {
        this.cameraFragment = workfileCameraFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.cccis.framework.camera.CameraActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getOnBackPressedDispatcher().addCallback(this, this.backPressedCallback);
        if (savedInstanceState == null) {
            Tracer.traceInfo("onCreate called with no saved state with workfileId= " + getWorkfileId(), new Object[0]);
        } else {
            Tracer.traceInfo("onCreate called with saved state with workfileId= " + getWorkfileId(), new Object[0]);
        }
        CCCOneApplication.INSTANCE.getCCCOneApplication(this).registerPhotoCaptureActivityType(getClass());
    }

    @Override // com.cccis.framework.camera.CameraActivity, androidx.fragment.app.FragmentActivity
    public void onAttachFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.onAttachFragment(fragment);
        if (fragment instanceof WorkfileCameraFragment) {
            inject(fragment, getDaggerComponent());
            this.cameraFragment = (WorkfileCameraFragment) fragment;
            if (getDaggerComponent() == null) {
                Tracer.traceError(new CCCException("Null DaggerComponent", null, 2, null), "injected cameraFragment using NULL daggerComponent", new Object[0]);
            } else {
                Tracer.traceInfo("injected cameraFragment using valid daggerComponent", new Object[0]);
            }
        }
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
            if (getWorkfile() != null) {
                Tracer.traceInfo("created WorkfileCameraComponent", new Object[0]);
                WorkFile workfile = getWorkfile();
                Intrinsics.checkNotNull(workfile);
                return ((AuthenticatedActivityComponent) parentComponent).getWorkfileCameraComponentFactory().create(this, workfile, createCaptureContext());
            }
            Tracer.traceError(new CCCException("Workfile is null", null, 2, null), "Workfile is null during createComponent for WorkfileCameraActivity", new Object[0]);
        }
        return super.createComponent(parentComponent);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity$onDonePressed$1, reason: invalid class name */
    /* JADX INFO: compiled from: WorkfileCameraActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity$onDonePressed$1", f = "WorkfileCameraActivity.kt", i = {}, l = {106}, m = "invokeSuspend", n = {}, nl = {107}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WorkfileCameraActivity.this.new AnonymousClass1(continuation);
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
                this.label = 1;
                if (WorkfileCameraActivity.this.onBackPressedInternal$androidApp(this) == coroutine_suspended) {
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

    @Override // com.cccis.framework.camera.CameraActivity
    protected void onDonePressed() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    static /* synthetic */ Object onBackPressedInternal$suspendImpl(WorkfileCameraActivity workfileCameraActivity, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getDefault(), new WorkfileCameraActivity$onBackPressedInternal$2(workfileCameraActivity, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackAnalytics() {
        Long duration;
        WorkfileCameraFragment workfileCameraFragment = this.cameraFragment;
        if (workfileCameraFragment != null) {
            getAnalyticsService().mo11316track(new AdditionalPhotosCaptured(workfileCameraFragment.getNumberPhotosTaken()));
        }
        WorkfileCameraFragment workfileCameraFragment2 = this.cameraFragment;
        if (workfileCameraFragment2 == null || (duration = workfileCameraFragment2.getDuration()) == null) {
            return;
        }
        getAnalyticsService().mo11323trackTiming(EventNames.Categories.EVENT_CATEGORY_NAME_PHOTOS, duration.longValue(), EventNames.EVENT_NAME_ADDITIONAL_PHOTO_CAPTURED_DURATION, null);
    }

    public void updateActivityResult() {
        WorkfileCameraFragment workfileCameraFragment = this.cameraFragment;
        if (workfileCameraFragment != null && workfileCameraFragment.getIsMultiShot() && workfileCameraFragment.getPhotosCaptured().get() > 0) {
            WorkFileModel value = workfileCameraFragment.getWorkfileBusinessLogic().getWorkfileState().getValue();
            Intrinsics.checkNotNull(value);
            String strSerialize = new JsonSerializer().serialize(value.getAttachments());
            Intent intent = new Intent();
            intent.putExtra(WorkfileCameraActivityKt.WORKFILE_CAMERA_ACTIVITY_RESULT, strSerialize);
            intent.putExtra(WorkfileCameraActivityKt.WORKFILE_CAMERA_NEW_PHOTOS_CAPTURED_QUANTITY, workfileCameraFragment.getPhotosCaptured());
            intent.putExtra(CameraActivityKt.EXTRA_CUSTOM_CAMERA_FLAG, true);
            setResult(-1, intent);
            return;
        }
        setResult(0);
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        WorkFile workfile = getWorkfile();
        if (workfile != null) {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new WorkfileCameraActivity$onSaveInstanceState$1$1(this, workfile, null), 3, null);
        }
        WorkfileCameraFragment workfileCameraFragment = this.cameraFragment;
        if (workfileCameraFragment != null) {
            outState.putInt(WorkfileCameraActivityKt.SAVED_STATE_PHOTOS_CAPTURED, workfileCameraFragment.getPhotosCaptured().get());
        }
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(savedInstanceState, "savedInstanceState");
        super.onRestoreInstanceState(savedInstanceState);
        WorkfileCameraFragment workfileCameraFragment = this.cameraFragment;
        if (workfileCameraFragment != null) {
            workfileCameraFragment.setPhotoCaptured(savedInstanceState.getInt(WorkfileCameraActivityKt.SAVED_STATE_PHOTOS_CAPTURED, 0));
        }
    }

    private final WorkfilePhotoCaptureContext createCaptureContext() {
        Bundle extras = getIntent().getExtras();
        Intrinsics.checkNotNull(extras);
        Parcelable parcelable = extras.getParcelable(WorkfileCameraActivityKt.EXTRA_PHOTO_CAPTURE_CONTEXT);
        Intrinsics.checkNotNull(parcelable);
        return (WorkfilePhotoCaptureContext) parcelable;
    }
}
