package com.cccis.cccone.app.camera;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.transition.ChangeBounds;
import android.transition.ChangeImageTransform;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.cccis.cccone.R;
import com.cccis.cccone.app.photoCapture.MultiPhotoCaptureContext;
import com.cccis.cccone.databinding.RfCameraViewBinding;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivityKt;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfilePhotoCaptureControllerKt;
import com.cccis.framework.camera.BasicTransitionListener;
import com.cccis.framework.camera.CameraFragment;
import com.cccis.framework.camera.core.SurfaceContainerView;
import com.cccis.framework.camera.core.TakePhotoResult;
import com.cccis.framework.camera.ui.thumbnails.ThumbnailViewModel;
import com.cccis.framework.camera.ui.thumbnails.TrackableObject;
import com.cccis.framework.core.android.async.CoroutineApplicationScope;
import com.cccis.framework.core.android.net.UriPair;
import com.cccis.framework.core.android.tools.AnimationUtil;
import com.cccis.framework.core.android.tools.ScreenUtil;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: RFCameraFragment.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J$\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/2\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u0012\u00102\u001a\u0002032\b\u00100\u001a\u0004\u0018\u000101H\u0017J\u000e\u00104\u001a\u000203H\u0096@¢\u0006\u0002\u00105J\b\u00106\u001a\u000203H\u0016J\u0010\u00107\u001a\u0002032\u0006\u00108\u001a\u00020\u0018H\u0016J\u001e\u00109\u001a\u0002032\u0006\u0010:\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020<H\u0094@¢\u0006\u0002\u0010=J\b\u0010>\u001a\u000203H\u0016J\u0018\u0010?\u001a\u0002032\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020CH\u0014J\u0018\u0010D\u001a\u00020E2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010@\u001a\u00020AH\u0002J8\u0010F\u001a\u0002032\b\u0010G\u001a\u0004\u0018\u00010\u001b2\u001e\u0010H\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0J\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0J0IH\u0094@¢\u0006\u0002\u0010KJ.\u0010L\u001a\u0002032\u001e\u0010H\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0J\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0J0IH\u0082@¢\u0006\u0002\u0010MR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001b\u0010$\u001a\u00020%8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b&\u0010'¨\u0006N"}, d2 = {"Lcom/cccis/cccone/app/camera/RFCameraFragment;", "Lcom/cccis/framework/camera/CameraFragment;", "Lcom/cccis/cccone/app/camera/IRfCameraControlsDelegate;", "<init>", "()V", "_binding", "Lcom/cccis/cccone/databinding/RfCameraViewBinding;", "binding", "getBinding", "()Lcom/cccis/cccone/databinding/RfCameraViewBinding;", "surfaceView", "Landroid/view/SurfaceView;", "getSurfaceView", "()Landroid/view/SurfaceView;", "surfaceViewContainer", "Lcom/cccis/framework/camera/core/SurfaceContainerView;", "getSurfaceViewContainer", "()Lcom/cccis/framework/camera/core/SurfaceContainerView;", "switchedToFrontCam", "", "maxPhotos", "", "maxPhotosReached", "overlayBounds", "Lcom/cccis/cccone/app/camera/CameraOverlayBounds;", "capturedPhotoUris", "", "", "getCapturedPhotoUris", "()Ljava/util/List;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "getAppDialog", "()Lcom/cccis/framework/ui/android/ApplicationDialog;", "setAppDialog", "(Lcom/cccis/framework/ui/android/ApplicationDialog;)V", "cameraControls", "Lcom/cccis/cccone/app/camera/RFCameraControl;", "getCameraControls", "()Lcom/cccis/cccone/app/camera/RFCameraControl;", "cameraControls$delegate", "Lkotlin/Lazy;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityCreated", "", "onCameraReadyForPreview", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPhotoHelpClicked", "onOverlayBoundsChanged", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onMultiShotPhotoCaptured", "photoGuid", "imageUri", "Lcom/cccis/framework/core/android/net/UriPair;", "(Ljava/lang/String;Lcom/cccis/framework/core/android/net/UriPair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onShutterReleased", "onTakePhotoSuccess", "imageBytes", "", "result", "Lcom/cccis/framework/camera/core/TakePhotoResult;", "createCroppedBitmapFromOverlay", "Landroid/graphics/Bitmap;", "onAfterProcessImage", "attachmentGuid", "images", "Lkotlin/Pair;", "Lcom/cccis/framework/camera/ui/thumbnails/TrackableObject;", "(Ljava/lang/String;Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renderImageToThumbnailTransition", "(Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RFCameraFragment extends CameraFragment implements IRfCameraControlsDelegate {
    public static final int $stable = 8;
    private RfCameraViewBinding _binding;

    @Inject
    public ApplicationDialog appDialog;
    private boolean maxPhotosReached;
    private CameraOverlayBounds overlayBounds;
    private boolean switchedToFrontCam;
    private int maxPhotos = 300;
    private final List<String> capturedPhotoUris = new ArrayList();

    /* JADX INFO: renamed from: cameraControls$delegate, reason: from kotlin metadata */
    private final Lazy cameraControls = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.app.camera.RFCameraFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RFCameraFragment.cameraControls_delegate$lambda$0(this.f$0);
        }
    });

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.RFCameraFragment$onCameraReadyForPreview$1, reason: invalid class name */
    /* JADX INFO: compiled from: RFCameraFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.RFCameraFragment", f = "RFCameraFragment.kt", i = {}, l = {101}, m = "onCameraReadyForPreview", n = {}, nl = {103}, s = {}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFCameraFragment.this.onCameraReadyForPreview(this);
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.RFCameraFragment$onMultiShotPhotoCaptured$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RFCameraFragment.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.RFCameraFragment", f = "RFCameraFragment.kt", i = {0, 0}, l = {120}, m = "onMultiShotPhotoCaptured", n = {"photoGuid", "imageUri"}, nl = {124}, s = {"L$0", "L$1"}, v = 2)
    static final class C08371 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C08371(Continuation<? super C08371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RFCameraFragment.this.onMultiShotPhotoCaptured(null, null, this);
        }
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final RfCameraViewBinding get_binding() {
        return this._binding;
    }

    @Override // com.cccis.framework.camera.CameraFragment
    public SurfaceView getSurfaceView() {
        RfCameraViewBinding rfCameraViewBinding = get_binding();
        Intrinsics.checkNotNull(rfCameraViewBinding);
        SurfaceView surfaceView = rfCameraViewBinding.surfaceView;
        Intrinsics.checkNotNullExpressionValue(surfaceView, "surfaceView");
        return surfaceView;
    }

    @Override // com.cccis.framework.camera.CameraFragment
    public SurfaceContainerView getSurfaceViewContainer() {
        RfCameraViewBinding rfCameraViewBinding = get_binding();
        Intrinsics.checkNotNull(rfCameraViewBinding);
        SurfaceContainerView surfaceViewContainer = rfCameraViewBinding.surfaceViewContainer;
        Intrinsics.checkNotNullExpressionValue(surfaceViewContainer, "surfaceViewContainer");
        return surfaceViewContainer;
    }

    public final List<String> getCapturedPhotoUris() {
        return this.capturedPhotoUris;
    }

    public final ApplicationDialog getAppDialog() {
        ApplicationDialog applicationDialog = this.appDialog;
        if (applicationDialog != null) {
            return applicationDialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appDialog");
        return null;
    }

    public final void setAppDialog(ApplicationDialog applicationDialog) {
        Intrinsics.checkNotNullParameter(applicationDialog, "<set-?>");
        this.appDialog = applicationDialog;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cccis.framework.camera.CameraFragment
    public RFCameraControl getCameraControls() {
        return (RFCameraControl) this.cameraControls.getValue();
    }

    static final RFCameraControl cameraControls_delegate$lambda$0(RFCameraFragment rFCameraFragment) {
        Fragment fragmentFindFragmentById = rFCameraFragment.getChildFragmentManager().findFragmentById(R.id.rf_cameraControls);
        Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type com.cccis.cccone.app.camera.RFCameraControl");
        return (RFCameraControl) fragmentFindFragmentById;
    }

    @Override // com.cccis.framework.camera.CameraFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = (RfCameraViewBinding) DataBindingUtil.inflate(inflater, R.layout.rf_camera_view, container, false);
        RfCameraViewBinding rfCameraViewBinding = get_binding();
        Intrinsics.checkNotNull(rfCameraViewBinding);
        View root = rfCameraViewBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // com.cccis.framework.camera.CameraFragment, androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(Bundle savedInstanceState) {
        Intent intent;
        Intent intent2;
        Bundle extras;
        super.onActivityCreated(savedInstanceState);
        getCameraControls().setPhotoHelpVisibility(getPhotoTitle());
        FragmentActivity activity = getActivity();
        if (activity != null && (intent2 = activity.getIntent()) != null && (extras = intent2.getExtras()) != null) {
            this.maxPhotos = extras.getInt(RFCameraActivityKt.EXTRA_MAX_PHOTOS);
        }
        MultiPhotoCaptureContext multiPhotoCaptureContext = null;
        try {
            FragmentActivity activity2 = getActivity();
            MultiPhotoCaptureContext multiPhotoCaptureContext2 = (activity2 == null || (intent = activity2.getIntent()) == null) ? null : (MultiPhotoCaptureContext) intent.getParcelableExtra(WorkfileCameraActivityKt.EXTRA_PHOTO_CAPTURE_CONTEXT);
            if (multiPhotoCaptureContext2 instanceof MultiPhotoCaptureContext) {
                multiPhotoCaptureContext = multiPhotoCaptureContext2;
            }
        } catch (Exception unused) {
        }
        if (multiPhotoCaptureContext != null) {
            FragmentActivity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.cccis.cccone.app.camera.RFCameraActivity");
            ((RFCameraActivity) activity3).updateTopBar(multiPhotoCaptureContext.getOverlayCameraTitle(), multiPhotoCaptureContext.getUseOverlayFlash());
            getCameraControls().setMultiPhotoCaptureUI(multiPhotoCaptureContext, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.framework.camera.CameraFragment, com.cccis.framework.camera.core.ICameraControllerDelegate
    public Object onCameraReadyForPreview(Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Intent intent;
        Bundle extras;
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
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            anonymousClass1.label = 1;
            if (super.onCameraReadyForPreview(anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        FragmentActivity activity = getActivity();
        if (activity != null && (intent = activity.getIntent()) != null && (extras = intent.getExtras()) != null && extras.getBoolean(RFCameraActivityKt.EXTRA_USE_FRONT_CAMERA) && !this.switchedToFrontCam) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineApplicationScope.INSTANCE.getUiThreadScope(), null, null, new AnonymousClass2(null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.RFCameraFragment$onCameraReadyForPreview$2, reason: invalid class name */
    /* JADX INFO: compiled from: RFCameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.RFCameraFragment$onCameraReadyForPreview$2", f = "RFCameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFCameraFragment.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            RFCameraFragment.this.onSwitchFrontOrBackCamera();
            RFCameraFragment.this.switchedToFrontCam = true;
            return Unit.INSTANCE;
        }
    }

    @Override // com.cccis.cccone.app.camera.IRfCameraControlsDelegate
    public void onPhotoHelpClicked() {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.cccis.cccone.app.camera.RFCameraActivity");
        BottomSheetDialog cameraHelpBottomSheet = ((RFCameraActivity) activity).getCameraHelpBottomSheet();
        if (cameraHelpBottomSheet != null) {
            cameraHelpBottomSheet.show();
        }
    }

    @Override // com.cccis.cccone.app.camera.IRfCameraControlsDelegate
    public void onOverlayBoundsChanged(CameraOverlayBounds data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.overlayBounds = data;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    @Override // com.cccis.framework.camera.CameraFragment
    protected Object onMultiShotPhotoCaptured(String str, UriPair uriPair, Continuation<? super Unit> continuation) {
        C08371 c08371;
        String path;
        if (continuation instanceof C08371) {
            c08371 = (C08371) continuation;
            if ((c08371.label & Integer.MIN_VALUE) != 0) {
                c08371.label -= Integer.MIN_VALUE;
            } else {
                c08371 = new C08371(continuation);
            }
        } else {
            c08371 = new C08371(continuation);
        }
        Object obj = c08371.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c08371.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            c08371.L$0 = SpillingKt.nullOutSpilledVariable(str);
            c08371.L$1 = uriPair;
            c08371.label = 1;
            if (super.onMultiShotPhotoCaptured(str, uriPair, c08371) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uriPair = (UriPair) c08371.L$1;
            ResultKt.throwOnFailure(obj);
        }
        Uri internalUri = uriPair.getInternalUri();
        if (internalUri != null && (path = internalUri.getPath()) != null) {
            Boxing.boxBoolean(this.capturedPhotoUris.add(path));
        }
        this.maxPhotosReached = getPhotosCaptured().get() == this.maxPhotos;
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.camera.CameraFragment, com.cccis.framework.camera.ui.ICameraControlsDelegate
    public void onShutterReleased() {
        if (!this.maxPhotosReached) {
            super.onShutterReleased();
        } else {
            getAppDialog().displayOkAlert(WorkfilePhotoCaptureControllerKt.MAXIMUM_PHOTOS_REACHED_MESSAGE, WorkfilePhotoCaptureControllerKt.UNABLE_TO_ADD_PHOTO_TITLE, new DialogInterface.OnClickListener() { // from class: com.cccis.cccone.app.camera.RFCameraFragment$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    RFCameraFragment rFCameraFragment = this.f$0;
                    BuildersKt__Builders_commonKt.launch$default(rFCameraFragment, null, null, new RFCameraFragment$onShutterReleased$1$1(rFCameraFragment, null), 3, null);
                }
            });
        }
    }

    @Override // com.cccis.framework.camera.CameraFragment
    protected void onTakePhotoSuccess(byte[] imageBytes, TakePhotoResult result) {
        Intrinsics.checkNotNullParameter(imageBytes, "imageBytes");
        Intrinsics.checkNotNullParameter(result, "result");
        CameraOverlayBounds cameraOverlayBounds = this.overlayBounds;
        if (cameraOverlayBounds != null) {
            super.onTakePhotoSuccess(CameraOverlayUtilKt.convertToJpegByteArray(createCroppedBitmapFromOverlay(cameraOverlayBounds, imageBytes)), result);
        } else {
            super.onTakePhotoSuccess(imageBytes, result);
        }
    }

    private final Bitmap createCroppedBitmapFromOverlay(CameraOverlayBounds overlayBounds, byte[] imageBytes) {
        Bitmap bitmapDecodeByteArray;
        if (overlayBounds.getWidth() < overlayBounds.getHeight()) {
            CameraOverlayUtil.Companion companion = CameraOverlayUtil.INSTANCE;
            Bitmap bitmapDecodeByteArray2 = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
            Intrinsics.checkNotNullExpressionValue(bitmapDecodeByteArray2, "decodeByteArray(...)");
            bitmapDecodeByteArray = companion.ensurePortrait(bitmapDecodeByteArray2).getBitmap();
        } else {
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
        }
        CameraOverlayUtil.Companion companion2 = CameraOverlayUtil.INSTANCE;
        Intrinsics.checkNotNull(bitmapDecodeByteArray);
        CropData cropDataFindCropData = companion2.findCropData(bitmapDecodeByteArray, overlayBounds);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, cropDataFindCropData.getX(), cropDataFindCropData.getY(), cropDataFindCropData.getWidth(), cropDataFindCropData.getHeight());
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    @Override // com.cccis.framework.camera.CameraFragment
    protected Object onAfterProcessImage(String str, Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair, Continuation<? super Unit> continuation) {
        Object objRenderImageToThumbnailTransition;
        return (shouldExecuteAnimations() && (objRenderImageToThumbnailTransition = renderImageToThumbnailTransition(pair, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objRenderImageToThumbnailTransition : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.app.camera.RFCameraFragment$renderImageToThumbnailTransition$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RFCameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.app.camera.RFCameraFragment$renderImageToThumbnailTransition$2", f = "RFCameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C08382 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> $images;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08382(Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair, Continuation<? super C08382> continuation) {
            super(2, continuation);
            this.$images = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RFCameraFragment.this.new C08382(this.$images, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08382) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (RFCameraFragment.this.getContext() != null && RFCameraFragment.this._binding != null) {
                ImageView capturedImageView = RFCameraFragment.this.getCapturedImageView();
                if (capturedImageView != null) {
                    Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair = this.$images;
                    capturedImageView.setVisibility(0);
                    capturedImageView.setImageBitmap(pair.getFirst().getItem());
                }
                ChangeBounds changeBounds = new ChangeBounds();
                changeBounds.setInterpolator(new AccelerateDecelerateInterpolator());
                Context contextRequireContext = RFCameraFragment.this.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                long shortAnimationDuration = AnimationUtil.getShortAnimationDuration(contextRequireContext);
                int iConvertDipToPixel = (int) ScreenUtil.convertDipToPixel(contextRequireContext, 50);
                int iConvertDipToPixel2 = (int) ScreenUtil.convertDipToPixel(contextRequireContext, 8);
                RfCameraViewBinding rfCameraViewBinding = RFCameraFragment.this._binding;
                Intrinsics.checkNotNull(rfCameraViewBinding);
                final ConstraintLayout constraintLayout = rfCameraViewBinding.constraintLayout;
                Intrinsics.checkNotNullExpressionValue(constraintLayout, "constraintLayout");
                final ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.clear(R.id.capturedImageView);
                constraintSet.connect(R.id.capturedImageView, 3, R.id.thumbnailsFragment, 3, 0);
                constraintSet.connect(R.id.capturedImageView, 1, R.id.thumbnailsFragment, 1, iConvertDipToPixel2);
                constraintSet.constrainHeight(R.id.capturedImageView, iConvertDipToPixel);
                constraintSet.constrainWidth(R.id.capturedImageView, iConvertDipToPixel);
                if (RFCameraFragment.this.shouldExecuteAnimations()) {
                    constraintSet.applyTo(constraintLayout);
                    TransitionSet duration = new TransitionSet().addTransition(changeBounds).addTransition(new ChangeImageTransform()).addTransition(new Fade(2)).setDuration(shortAnimationDuration);
                    final RFCameraFragment rFCameraFragment = RFCameraFragment.this;
                    final Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair2 = this.$images;
                    duration.addListener((Transition.TransitionListener) new BasicTransitionListener() { // from class: com.cccis.cccone.app.camera.RFCameraFragment.renderImageToThumbnailTransition.2.2
                        @Override // com.cccis.framework.camera.BasicTransitionListener, android.transition.Transition.TransitionListener
                        public void onTransitionEnd(Transition transition) {
                            if (rFCameraFragment.shouldExecuteAnimations()) {
                                rFCameraFragment.getThumbnailList().addThumbnail(new ThumbnailViewModel(pair2.getSecond().getGuid(), pair2.getSecond().getItem()));
                                ImageView capturedImageView2 = rFCameraFragment.getCapturedImageView();
                                if (capturedImageView2 != null) {
                                    capturedImageView2.setImageBitmap(null);
                                    capturedImageView2.setVisibility(4);
                                }
                                constraintSet.clear(R.id.capturedImageView);
                                constraintSet.connect(R.id.capturedImageView, 3, R.id.thumbnailsFragment, 4, 0);
                                constraintSet.connect(R.id.capturedImageView, 4, R.id.constraintLayout, 4, 0);
                                constraintSet.connect(R.id.capturedImageView, 1, R.id.constraintLayout, 1, 0);
                                constraintSet.connect(R.id.capturedImageView, 2, R.id.constraintLayout, 2, 0);
                                constraintSet.constrainHeight(R.id.capturedImageView, constraintLayout.getHeight());
                                constraintSet.constrainWidth(R.id.capturedImageView, constraintLayout.getWidth());
                                constraintSet.applyTo(constraintLayout);
                            }
                        }
                    });
                    TransitionManager.beginDelayedTransition(constraintLayout, duration);
                    ImageView capturedImageView2 = RFCameraFragment.this.getCapturedImageView();
                    if (capturedImageView2 != null) {
                        capturedImageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    }
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object renderImageToThumbnailTransition(Pair<TrackableObject<Bitmap>, TrackableObject<Bitmap>> pair, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C08382(pair, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }
}
