package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360;

import android.animation.Animator;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.ViewCompat;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.views.alerts.error.ErrorAlertType;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.databinding.FastPhotoCameraViewBinding;
import com.cccis.cccone.p002domainobjects.AttachmentClassificationType;
import com.cccis.cccone.p002domainobjects.WorkFileAttachment;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.complete.FastPhotoCompleteActivityKt;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureItemModel;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureViewModel;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.viewModel.FastPhotoCaptureViewModelKt;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget.FastPhotoTransitionItemModel;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget.FastPhotoTransitionModel;
import com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.widget.FastPhotoTransitionView;
import com.cccis.cccone.views.workFile.photoCapture.WorkfilePhotoCaptureContext;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity;
import com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment;
import com.cccis.framework.camera.ICameraToolbarHost;
import com.cccis.framework.camera.core.SurfaceContainerView;
import com.cccis.framework.camera.ui.thumbnails.TrackableObject;
import com.cccis.framework.core.android.imaging.ImageUtil;
import com.cccis.framework.core.android.net.NetworkConnectivityService;
import com.cccis.framework.core.common.analytics.IAnalyticsService;
import com.cccis.framework.core.common.api.Tracer;
import com.cccis.framework.core.common.dependencyInjection.IInjector;
import com.cccis.framework.core.common.exceptions.CCCException;
import com.cccis.framework.core.common.exceptions.InvalidServerSessionException;
import com.cccis.framework.core.common.tools.ExceptionUtilKt;
import com.cccis.framework.ui.android.ApplicationDialog;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: FastPhotoCameraFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0010\u0003\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010!\u001a\u00020\u001bH\u0014J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u0011\u001a\u00020\u0012J$\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010+H\u0016J\u0012\u0010@\u001a\u00020#2\b\u0010*\u001a\u0004\u0018\u00010+H\u0017J\u0016\u0010I\u001a\u00020#2\u0006\u0010J\u001a\u00020KH\u0082@¢\u0006\u0002\u0010LJ\b\u0010M\u001a\u00020#H\u0002J\u0010\u0010N\u001a\u00020#2\u0006\u0010O\u001a\u00020KH\u0002J\b\u0010P\u001a\u00020#H\u0002J'\u0010Q\u001a\u00020#2\u0006\u0010R\u001a\u00020\u001b2\u0006\u0010S\u001a\u00020\u001d2\b\u0010T\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0002\u0010UJ\u0010\u0010V\u001a\u00020#2\u0006\u0010J\u001a\u00020KH\u0002J\u0018\u0010W\u001a\u0004\u0018\u00010X2\u0006\u0010Y\u001a\u00020KH\u0082@¢\u0006\u0002\u0010LJ&\u0010Z\u001a\u00020#2\u0006\u0010J\u001a\u00020K2\b\b\u0002\u0010[\u001a\u00020\u001d2\n\b\u0002\u0010\\\u001a\u0004\u0018\u00010XH\u0002J\b\u0010]\u001a\u00020#H\u0002J\b\u0010^\u001a\u00020#H\u0002J\b\u0010_\u001a\u00020#H\u0016J\b\u0010`\u001a\u00020#H\u0002J\u001c\u0010a\u001a\u00020#2\u0006\u0010b\u001a\u00020c2\n\u0010d\u001a\u00060ej\u0002`fH\u0014J@\u0010g\u001a\u00020#2\b\u0010h\u001a\u0004\u0018\u00010c2\u0006\u0010i\u001a\u00020j2\u001e\u0010k\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020n0m\u0012\n\u0012\b\u0012\u0004\u0012\u00020n0m0lH\u0094@¢\u0006\u0002\u0010oJ\b\u0010p\u001a\u00020#H\u0002J\u0018\u0010q\u001a\u00020#2\u0006\u0010r\u001a\u00020\u001b2\u0006\u0010s\u001a\u00020\u0019H\u0002J\u0006\u0010t\u001a\u00020#J\u0018\u0010u\u001a\u00020#2\u0006\u0010r\u001a\u00020\u001b2\u0006\u0010s\u001a\u00020\u0019H\u0002J\b\u0010v\u001a\u00020\u001dH\u0002J\b\u0010w\u001a\u00020\u001dH\u0002J\b\u0010x\u001a\u00020#H\u0014J\u0010\u0010y\u001a\u00020#2\u0006\u0010z\u001a\u00020\u001dH\u0016J\u0010\u0010{\u001a\u00020#2\u0006\u0010z\u001a\u00020\u001dH\u0016J\u0018\u0010|\u001a\u00020#2\u0006\u0010d\u001a\u00020}2\u0006\u0010~\u001a\u00020cH\u0002J\b\u0010\u007f\u001a\u00020#H\u0016J\t\u0010\u0080\u0001\u001a\u00020\u001dH\u0002J\u0014\u0010\u0081\u0001\u001a\u00020#2\t\b\u0002\u0010\u0082\u0001\u001a\u00020\u001dH\u0002J\u0014\u0010\u0083\u0001\u001a\u00020#2\t\b\u0002\u0010\u0082\u0001\u001a\u00020\u001dH\u0002J\t\u0010\u0084\u0001\u001a\u00020#H\u0002J\t\u0010\u0085\u0001\u001a\u00020#H\u0002J\u0011\u0010\u0086\u0001\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0003\u0010\u0087\u0001J\t\u0010\u0088\u0001\u001a\u00020#H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\u0004\u0018\u00010\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u001d8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u0016\u0010,\u001a\u0004\u0018\u00010-8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u001b\u00100\u001a\u0002018TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b2\u00103R\u0014\u00106\u001a\u0002078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u0014\u0010:\u001a\u0002078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u00109R\u0014\u0010<\u001a\u00020=8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?R\u0014\u0010A\u001a\u00020B8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u0014\u0010E\u001a\u00020F8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006\u0089\u0001"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoCameraFragment;", "Lcom/cccis/cccone/views/workFile/photoCapture/controller/WorkfileCameraFragment;", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/IFastPhotoCameraControlsDelegate;", "<init>", "()V", "analytics", "Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "getAnalytics", "()Lcom/cccis/framework/core/common/analytics/IAnalyticsService;", "setAnalytics", "(Lcom/cccis/framework/core/common/analytics/IAnalyticsService;)V", "networkConnectivityService", "Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "getNetworkConnectivityService", "()Lcom/cccis/framework/core/android/net/NetworkConnectivityService;", "setNetworkConnectivityService", "(Lcom/cccis/framework/core/android/net/NetworkConnectivityService;)V", "viewModel", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureViewModel;", "_binding", "Lcom/cccis/cccone/databinding/FastPhotoCameraViewBinding;", "binding", "getBinding", "()Lcom/cccis/cccone/databinding/FastPhotoCameraViewBinding;", "fastPhotoDuration", "", "shutterReleasedCount", "", "isShowingCamera", "", "shouldDisplayPhotoCountLabel", "getShouldDisplayPhotoCountLabel", "()Z", "getCameraControlsLayoutId", "setViewModel", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "photoTransitionView", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoTransitionView;", "getPhotoTransitionView", "()Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/widget/FastPhotoTransitionView;", "cameraControls", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoCameraControls;", "getCameraControls", "()Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoCameraControls;", "cameraControls$delegate", "Lkotlin/Lazy;", "pagingLeftContainer", "Landroid/widget/LinearLayout;", "getPagingLeftContainer", "()Landroid/widget/LinearLayout;", "pagingRightContainer", "getPagingRightContainer", "retakeButton", "Landroid/widget/Button;", "getRetakeButton", "()Landroid/widget/Button;", "onActivityCreated", "surfaceView", "Landroid/view/SurfaceView;", "getSurfaceView", "()Landroid/view/SurfaceView;", "surfaceViewContainer", "Lcom/cccis/framework/camera/core/SurfaceContainerView;", "getSurfaceViewContainer", "()Lcom/cccis/framework/camera/core/SurfaceContainerView;", "renderUI", "fastPhotoItem", "Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;", "(Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/viewModel/FastPhotoCaptureItemModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetDoneButton", "updatePagerButtonState", "currentItem", "hideCamera", "onCameraOpened", "cameraId", "isFlashSupported", "shouldResetZoom", "(IZLjava/lang/Boolean;)V", "showCamera", "loadFastPhotoImage", "Landroid/graphics/Bitmap;", "item", "showPhoto", "allowRetake", "bitmap", "startSession", "endSession", "onShutterReleased", "disablePaging", "onProcessImageError", "guid", "", "ex", "Ljava/lang/Exception;", "Lkotlin/Exception;", "onAfterProcessImage", "attachmentGuid", "attachment", "Lcom/cccis/cccone/domainobjects/WorkFileAttachment;", "images", "Lkotlin/Pair;", "Lcom/cccis/framework/camera/ui/thumbnails/TrackableObject;", "", "(Ljava/lang/String;Lcom/cccis/cccone/domainobjects/WorkFileAttachment;Lkotlin/Pair;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onFinishFastPhotoCapture", "trackFastPhotoCompleteEvents", "count", "milliSec", "onCancelFastPhotoCapture", "trackFastPhotoIncompleteEvents", "canSkipLeft", "canSkipRight", "observeLivePhotoCounter", "onSkipLeft", "isManual", "onSkipRight", "onRenderError", "", "errorString", "onRetakePhoto", "isRetakeAllowedOffline", "disableRightPager", "shouldTint", "disableLeftPager", "hideLeftPager", "hideRightPager", "hideDone", "()Lkotlin/Unit;", "onDestroyView", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoCameraFragment extends WorkfileCameraFragment implements IFastPhotoCameraControlsDelegate {
    public static final int $stable = 8;
    private FastPhotoCameraViewBinding _binding;

    @Inject
    public IAnalyticsService analytics;

    /* JADX INFO: renamed from: cameraControls$delegate, reason: from kotlin metadata */
    private final Lazy cameraControls = LazyKt.lazy(new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return FastPhotoCameraFragment.cameraControls_delegate$lambda$0(this.f$0);
        }
    });
    private long fastPhotoDuration;
    private boolean isShowingCamera;

    @Inject
    public NetworkConnectivityService networkConnectivityService;
    private int shutterReleasedCount;
    private FastPhotoCaptureViewModel viewModel;

    @Override // com.cccis.framework.camera.CameraFragment
    /* JADX INFO: renamed from: getShouldDisplayPhotoCountLabel */
    protected boolean getShouldDisplayThumbnails() {
        return true;
    }

    @Override // com.cccis.framework.camera.CameraFragment
    protected void observeLivePhotoCounter() {
    }

    public final IAnalyticsService getAnalytics() {
        IAnalyticsService iAnalyticsService = this.analytics;
        if (iAnalyticsService != null) {
            return iAnalyticsService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    public final void setAnalytics(IAnalyticsService iAnalyticsService) {
        Intrinsics.checkNotNullParameter(iAnalyticsService, "<set-?>");
        this.analytics = iAnalyticsService;
    }

    public final NetworkConnectivityService getNetworkConnectivityService() {
        NetworkConnectivityService networkConnectivityService = this.networkConnectivityService;
        if (networkConnectivityService != null) {
            return networkConnectivityService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("networkConnectivityService");
        return null;
    }

    public final void setNetworkConnectivityService(NetworkConnectivityService networkConnectivityService) {
        Intrinsics.checkNotNullParameter(networkConnectivityService, "<set-?>");
        this.networkConnectivityService = networkConnectivityService;
    }

    /* JADX INFO: renamed from: getBinding, reason: from getter */
    private final FastPhotoCameraViewBinding get_binding() {
        return this._binding;
    }

    @Override // com.cccis.framework.camera.CameraFragment
    protected int getCameraControlsLayoutId() {
        return R.id.fast_photo_cameraControls;
    }

    public final void setViewModel(FastPhotoCaptureViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.viewModel = viewModel;
    }

    @Override // com.cccis.framework.camera.CameraFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this._binding = (FastPhotoCameraViewBinding) DataBindingUtil.inflate(inflater, R.layout.fast_photo_camera_view, container, false);
        FastPhotoCameraViewBinding fastPhotoCameraViewBinding = get_binding();
        Intrinsics.checkNotNull(fastPhotoCameraViewBinding);
        View root = fastPhotoCameraViewBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FastPhotoTransitionView getPhotoTransitionView() {
        FastPhotoCameraViewBinding fastPhotoCameraViewBinding = get_binding();
        if (fastPhotoCameraViewBinding != null) {
            return fastPhotoCameraViewBinding.photoTransitionView;
        }
        return null;
    }

    static final FastPhotoCameraControls cameraControls_delegate$lambda$0(FastPhotoCameraFragment fastPhotoCameraFragment) {
        Fragment fragmentFindFragmentById = fastPhotoCameraFragment.getChildFragmentManager().findFragmentById(R.id.fast_photo_cameraControls);
        Intrinsics.checkNotNull(fragmentFindFragmentById, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraControls");
        return (FastPhotoCameraControls) fragmentFindFragmentById;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cccis.framework.camera.CameraFragment
    public FastPhotoCameraControls getCameraControls() {
        return (FastPhotoCameraControls) this.cameraControls.getValue();
    }

    private final LinearLayout getPagingLeftContainer() {
        return getCameraControls().getPagingLeftContainer();
    }

    private final LinearLayout getPagingRightContainer() {
        return getCameraControls().getPagingRightContainer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Button getRetakeButton() {
        return getCameraControls().getRetakeButton();
    }

    @Override // com.cccis.framework.camera.CameraFragment, androidx.fragment.app.Fragment
    @Deprecated(message = "Deprecated in Java")
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        FastPhotoCaptureViewModel fastPhotoCaptureViewModel = this.viewModel;
        if (fastPhotoCaptureViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fastPhotoCaptureViewModel = null;
        }
        fastPhotoCaptureViewModel.getPhotos().observe(getViewLifecycleOwner(), new FastPhotoCameraFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FastPhotoCameraFragment.onActivityCreated$lambda$0(this.f$0, (List) obj);
            }
        }));
        startSession();
    }

    static final Unit onActivityCreated$lambda$0(FastPhotoCameraFragment fastPhotoCameraFragment, List list) {
        fastPhotoCameraFragment.updatePhotoCounter(list.size());
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.camera.CameraFragment
    public SurfaceView getSurfaceView() {
        FastPhotoCameraViewBinding fastPhotoCameraViewBinding = get_binding();
        Intrinsics.checkNotNull(fastPhotoCameraViewBinding);
        SurfaceView surfaceView = fastPhotoCameraViewBinding.surfaceView;
        Intrinsics.checkNotNullExpressionValue(surfaceView, "surfaceView");
        return surfaceView;
    }

    @Override // com.cccis.framework.camera.CameraFragment
    public SurfaceContainerView getSurfaceViewContainer() {
        FastPhotoCameraViewBinding fastPhotoCameraViewBinding = get_binding();
        Intrinsics.checkNotNull(fastPhotoCameraViewBinding);
        SurfaceContainerView surfaceViewContainer = fastPhotoCameraViewBinding.surfaceViewContainer;
        Intrinsics.checkNotNullExpressionValue(surfaceViewContainer, "surfaceViewContainer");
        return surfaceViewContainer;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$renderUI$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FastPhotoCameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$renderUI$2", f = "FastPhotoCameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C11772 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FastPhotoCaptureItemModel $fastPhotoItem;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11772(FastPhotoCaptureItemModel fastPhotoCaptureItemModel, Continuation<? super C11772> continuation) {
            super(2, continuation);
            this.$fastPhotoItem = fastPhotoCaptureItemModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FastPhotoCameraFragment.this.new C11772(this.$fastPhotoItem, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11772) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FastPhotoCameraFragment.this.getCaptureContext().setClassificationType(this.$fastPhotoItem.getAttachmentType());
            WorkfilePhotoCaptureContext captureContext = FastPhotoCameraFragment.this.getCaptureContext();
            WorkFileAttachment attachment = this.$fastPhotoItem.getAttachment();
            captureContext.setImageGuid(attachment != null ? attachment.guid : null);
            WorkfilePhotoCaptureContext captureContext2 = FastPhotoCameraFragment.this.getCaptureContext();
            WorkFileAttachment attachment2 = this.$fastPhotoItem.getAttachment();
            captureContext2.setPrimary(attachment2 != null ? attachment2.isPrimary : null);
            FastPhotoTransitionView photoTransitionView = FastPhotoCameraFragment.this.getPhotoTransitionView();
            if (photoTransitionView != null) {
                ViewGroup.LayoutParams layoutParams = photoTransitionView.getLayoutParams();
                Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
                photoTransitionView.setImageLayoutParams(layoutParams);
            }
            WorkFileAttachment attachment3 = this.$fastPhotoItem.getAttachment();
            FastPhotoCameraFragment fastPhotoCameraFragment = FastPhotoCameraFragment.this;
            if (attachment3 != null) {
                fastPhotoCameraFragment.getCaptureContext().setRetake(true);
                FastPhotoCameraFragment.showPhoto$default(FastPhotoCameraFragment.this, this.$fastPhotoItem, false, null, 6, null);
            } else {
                fastPhotoCameraFragment.getCaptureContext().setRetake(false);
                FastPhotoCameraFragment.this.showCamera(this.$fastPhotoItem);
            }
            FastPhotoCameraFragment.this.resetDoneButton();
            FastPhotoCameraFragment.this.updatePagerButtonState(this.$fastPhotoItem);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object renderUI(FastPhotoCaptureItemModel fastPhotoCaptureItemModel, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C11772(fastPhotoCaptureItemModel, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetDoneButton() {
        ICameraToolbarHost cameraToolbarHost = getCameraToolbarHost();
        if (cameraToolbarHost != null) {
            cameraToolbarHost.setDoneButtonVisible(true);
        }
        ICameraToolbarHost cameraToolbarHost2 = getCameraToolbarHost();
        if (cameraToolbarHost2 != null) {
            cameraToolbarHost2.setDoneButtonEnabled(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updatePagerButtonState(FastPhotoCaptureItemModel currentItem) {
        FastPhotoCaptureViewModel fastPhotoCaptureViewModel = this.viewModel;
        FastPhotoCaptureViewModel fastPhotoCaptureViewModel2 = null;
        if (fastPhotoCaptureViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fastPhotoCaptureViewModel = null;
        }
        boolean z = fastPhotoCaptureViewModel.getFastPhotoItems().indexOf(currentItem) == 0;
        FastPhotoCaptureViewModel fastPhotoCaptureViewModel3 = this.viewModel;
        if (fastPhotoCaptureViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fastPhotoCaptureViewModel3 = null;
        }
        int iIndexOf = fastPhotoCaptureViewModel3.getFastPhotoItems().indexOf(currentItem);
        FastPhotoCaptureViewModel fastPhotoCaptureViewModel4 = this.viewModel;
        if (fastPhotoCaptureViewModel4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            fastPhotoCaptureViewModel2 = fastPhotoCaptureViewModel4;
        }
        boolean z2 = iIndexOf == fastPhotoCaptureViewModel2.getFastPhotoItems().size() - 1;
        getPagingLeftContainer().setVisibility(z ? 8 : 0);
        getPagingRightContainer().setVisibility(z2 ? 4 : 0);
        getCameraControls().setLeftPagerEnabledState(true, true);
        getCameraControls().setRightPagerEnabledState(true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideCamera() {
        getCameraControls().setPhotoTitleVisibility(false);
        getCameraControls().toggleUIControlsVisibility(false);
        getCameraControls().setShouldDisplayExposureControlOnTap(false);
    }

    @Override // com.cccis.framework.camera.CameraFragment, com.cccis.framework.camera.core.ICameraControllerDelegate
    public void onCameraOpened(int cameraId, boolean isFlashSupported, Boolean shouldResetZoom) {
        super.onCameraOpened(cameraId, isFlashSupported, shouldResetZoom);
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$onCameraOpened$1, reason: invalid class name */
    /* JADX INFO: compiled from: FastPhotoCameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$onCameraOpened$1", f = "FastPhotoCameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FastPhotoCameraFragment.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                FastPhotoCameraFragment.this.resetDoneButton();
                FastPhotoCameraFragment.this.shutterReleasedCount = 0;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showCamera(final FastPhotoCaptureItemModel fastPhotoItem) {
        getSurfaceView().setAlpha(1.0f);
        this.isShowingCamera = true;
        FastPhotoTransitionView photoTransitionView = getPhotoTransitionView();
        if (photoTransitionView != null) {
            photoTransitionView.animate().setDuration(500L).alpha(0.0f).setListener(new BasicAnimatorListener(this) { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$showCamera$1$1
                @Override // com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.BasicAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.BasicAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.BasicAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                {
                    super(this);
                }

                @Override // com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.BasicAnimatorListener, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    FastPhotoCameraFragment fastPhotoCameraFragment = getFragmentRef().get();
                    if (fastPhotoCameraFragment != null) {
                        fastPhotoCameraFragment.isShowingCamera = false;
                        FastPhotoTransitionView photoTransitionView2 = fastPhotoCameraFragment.getPhotoTransitionView();
                        if (photoTransitionView2 != null) {
                            photoTransitionView2.setVisibility(4);
                        }
                        FastPhotoTransitionView photoTransitionView3 = fastPhotoCameraFragment.getPhotoTransitionView();
                        if (photoTransitionView3 != null) {
                            photoTransitionView3.clearAnimation();
                        }
                        fastPhotoCameraFragment.getCameraControls().getFocusIndicator().setVisibility(0);
                        fastPhotoCameraFragment.getCameraControls().getZoomControl().setVisibility(0);
                        fastPhotoCameraFragment.getCameraControls().getFlashButton().setVisibility(0);
                        fastPhotoCameraFragment.getCameraControls().setShouldDisplayExposureControlOnTap(true);
                    }
                }
            });
        }
        View view = getView();
        if (view != null) {
            ViewCompat.postOnAnimation(view, new Runnable() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    FastPhotoCameraFragment.showCamera$lambda$1$0(this.f$0, fastPhotoItem);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showCamera$lambda$1$0(FastPhotoCameraFragment fastPhotoCameraFragment, FastPhotoCaptureItemModel fastPhotoCaptureItemModel) {
        fastPhotoCameraFragment.updatePagerButtonState(fastPhotoCaptureItemModel);
        fastPhotoCameraFragment.getCameraControls().setPhotoTitleVisibility(true);
        fastPhotoCameraFragment.getCameraControls().setPhotoTitle(fastPhotoCaptureItemModel.getLabel());
        fastPhotoCameraFragment.getCameraControls().getRetakeButton().setVisibility(4);
        fastPhotoCameraFragment.getCameraControls().getShutterButton().setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object loadFastPhotoImage(FastPhotoCaptureItemModel fastPhotoCaptureItemModel, Continuation<? super Bitmap> continuation) {
        return fastPhotoCaptureItemModel.loadImage(continuation);
    }

    static /* synthetic */ void showPhoto$default(FastPhotoCameraFragment fastPhotoCameraFragment, FastPhotoCaptureItemModel fastPhotoCaptureItemModel, boolean z, Bitmap bitmap, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            bitmap = null;
        }
        fastPhotoCameraFragment.showPhoto(fastPhotoCaptureItemModel, z, bitmap);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$showPhoto$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FastPhotoCameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$showPhoto$1", f = "FastPhotoCameraFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C11781 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $allowRetake;
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ FastPhotoCaptureItemModel $fastPhotoItem;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C11781(FastPhotoCaptureItemModel fastPhotoCaptureItemModel, Bitmap bitmap, boolean z, Continuation<? super C11781> continuation) {
            super(2, continuation);
            this.$fastPhotoItem = fastPhotoCaptureItemModel;
            this.$bitmap = bitmap;
            this.$allowRetake = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FastPhotoCameraFragment.this.new C11781(this.$fastPhotoItem, this.$bitmap, this.$allowRetake, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11781) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    FastPhotoCameraFragment.this.hideCamera();
                    FastPhotoCameraFragment.this.getSurfaceView().setAlpha(0.0f);
                    FastPhotoTransitionItemModel fastPhotoTransitionItemModel = new FastPhotoTransitionItemModel(this.$fastPhotoItem, new FastPhotoCameraFragment$showPhoto$1$centerItem$1(FastPhotoCameraFragment.this), this.$bitmap, false, false, true, null, 64, null);
                    FastPhotoTransitionView photoTransitionView = FastPhotoCameraFragment.this.getPhotoTransitionView();
                    if (photoTransitionView != null) {
                        final FastPhotoCameraFragment fastPhotoCameraFragment = FastPhotoCameraFragment.this;
                        FastPhotoTransitionView.reset$default(photoTransitionView, 0, 1, null);
                        photoTransitionView.render(new FastPhotoTransitionModel(null, fastPhotoTransitionItemModel, null, 5, null), null, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$showPhoto$1$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return FastPhotoCameraFragment.C11781.invokeSuspend$lambda$0$0(fastPhotoCameraFragment, (Throwable) obj2);
                            }
                        });
                    }
                    FastPhotoCameraFragment.this.getCameraControls().setPhotoTitle(this.$fastPhotoItem.getLabel());
                    FastPhotoCameraFragment.this.getCameraControls().setShouldDisplayExposureControlOnTap(true ^ this.$allowRetake);
                    if (this.$allowRetake) {
                        FastPhotoCameraFragment.this.getRetakeButton().setVisibility(0);
                    }
                } catch (Exception e) {
                    ApplicationDialog appDialog = FastPhotoCameraFragment.this.getAppDialog();
                    WorkFileAttachment attachment = this.$fastPhotoItem.getAttachment();
                    appDialog.displayError(new CCCException("Failed to load image for 360FastPhoto.  Guid: " + (attachment != null ? attachment.guid : null), e), FastPhotoCaptureViewModelKt.DISPLAY_PHOTO_ERROR_MESSAGE);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0(FastPhotoCameraFragment fastPhotoCameraFragment, Throwable th) {
            String str;
            if (!ExceptionUtilKt.isDeviceOfflineNetworkError(th)) {
                if (ExceptionUtilKt.unwrappedExceptionIsType(th, (Class<?>) InvalidServerSessionException.class)) {
                    str = InvalidServerSessionException.ERROR_MESSAGE;
                } else {
                    str = FastPhotoCaptureViewModelKt.DISPLAY_PHOTO_ERROR_MESSAGE;
                }
                fastPhotoCameraFragment.onRenderError(th, str);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPhoto(FastPhotoCaptureItemModel fastPhotoItem, boolean allowRetake, Bitmap bitmap) {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C11781(fastPhotoItem, bitmap, allowRetake, null), 3, null);
    }

    private final void startSession() {
        FastPhotoCaptureViewModel fastPhotoCaptureViewModel = this.viewModel;
        if (fastPhotoCaptureViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fastPhotoCaptureViewModel = null;
        }
        fastPhotoCaptureViewModel.beginSession();
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C11791(null), 3, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$startSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FastPhotoCameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$startSession$1", f = "FastPhotoCameraFragment.kt", i = {0, 0}, l = {280}, m = "invokeSuspend", n = {"startItem", "$i$a$-let-FastPhotoCameraFragment$startSession$1$1"}, nl = {281}, s = {"L$0", "I$0"}, v = 2)
    static final class C11791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        int label;

        C11791(Continuation<? super C11791> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FastPhotoCameraFragment.this.new C11791(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FastPhotoCaptureViewModel fastPhotoCaptureViewModel = FastPhotoCameraFragment.this.viewModel;
                if (fastPhotoCaptureViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    fastPhotoCaptureViewModel = null;
                }
                FastPhotoCaptureItemModel value = fastPhotoCaptureViewModel.getCurrentItem().getValue();
                if (value != null) {
                    FastPhotoCameraFragment fastPhotoCameraFragment = FastPhotoCameraFragment.this;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(value);
                    this.I$0 = 0;
                    this.label = 1;
                    if (fastPhotoCameraFragment.renderUI(value, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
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
    public final void endSession() {
        FastPhotoCaptureViewModel fastPhotoCaptureViewModel = this.viewModel;
        FastPhotoCaptureViewModel fastPhotoCaptureViewModel2 = null;
        if (fastPhotoCaptureViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fastPhotoCaptureViewModel = null;
        }
        fastPhotoCaptureViewModel.endSession();
        FastPhotoCaptureViewModel fastPhotoCaptureViewModel3 = this.viewModel;
        if (fastPhotoCaptureViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            fastPhotoCaptureViewModel2 = fastPhotoCaptureViewModel3;
        }
        Long sessionDuration = fastPhotoCaptureViewModel2.getSessionDuration();
        this.fastPhotoDuration = sessionDuration != null ? sessionDuration.longValue() : 0L;
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment, com.cccis.framework.camera.CameraFragment, com.cccis.framework.camera.ui.ICameraControlsDelegate
    public void onShutterReleased() {
        int i = this.shutterReleasedCount + 1;
        this.shutterReleasedCount = i;
        if (i > 1 || getRetakeButton().getVisibility() == 0) {
            return;
        }
        ICameraToolbarHost cameraToolbarHost = getCameraToolbarHost();
        if (cameraToolbarHost != null) {
            cameraToolbarHost.setDoneButtonEnabled(false);
        }
        disablePaging();
        super.onShutterReleased();
    }

    private final void disablePaging() {
        disableLeftPager$default(this, false, 1, null);
        disableRightPager$default(this, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment
    public void onProcessImageError(String guid, Exception ex) {
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(ex, "ex");
        super.onProcessImageError(guid, ex);
        FastPhotoCaptureViewModel fastPhotoCaptureViewModel = this.viewModel;
        if (fastPhotoCaptureViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fastPhotoCaptureViewModel = null;
        }
        fastPhotoCaptureViewModel.clearAttachmentForGuid(guid);
    }

    @Override // com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraFragment
    protected Object onAfterProcessImage(String str, WorkFileAttachment workFileAttachment, Pair<TrackableObject<byte[]>, TrackableObject<byte[]>> pair, Continuation<? super Unit> continuation) {
        Bitmap bitmapDecodeByteArray = ImageUtil.decodeByteArray(pair.getFirst().getItem());
        Intrinsics.checkNotNullExpressionValue(bitmapDecodeByteArray, "decodeByteArray(...)");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new AnonymousClass2(workFileAttachment, bitmapDecodeByteArray, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$onAfterProcessImage$2, reason: invalid class name */
    /* JADX INFO: compiled from: FastPhotoCameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$onAfterProcessImage$2", f = "FastPhotoCameraFragment.kt", i = {0}, l = {344}, m = "invokeSuspend", n = {"item"}, nl = {347}, s = {"L$0"}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WorkFileAttachment $attachment;
        final /* synthetic */ Bitmap $image;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(WorkFileAttachment workFileAttachment, Bitmap bitmap, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$attachment = workFileAttachment;
            this.$image = bitmap;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FastPhotoCameraFragment.this.new AnonymousClass2(this.$attachment, this.$image, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FastPhotoCaptureItemModel fastPhotoCaptureItemModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FastPhotoCaptureItemModel fastPhotoCaptureItemModel2 = new FastPhotoCaptureItemModel(this.$attachment, FastPhotoCameraFragment.this.getCaptureContext().getClassificationType().toString(), FastPhotoCameraFragment.this.getCaptureContext().getClassificationType());
                KeyEventDispatcher.Component activity = FastPhotoCameraFragment.this.getActivity();
                IInjector iInjector = activity instanceof IInjector ? (IInjector) activity : null;
                if (iInjector != null) {
                    iInjector.inject(fastPhotoCaptureItemModel2, iInjector.getDaggerComponent());
                }
                FastPhotoCaptureViewModel fastPhotoCaptureViewModel = FastPhotoCameraFragment.this.viewModel;
                if (fastPhotoCaptureViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    fastPhotoCaptureViewModel = null;
                }
                fastPhotoCaptureViewModel.insertOrUpdateCapturedPhoto(fastPhotoCaptureItemModel2);
                FastPhotoCameraFragment.disableRightPager$default(FastPhotoCameraFragment.this, false, 1, null);
                FastPhotoCameraFragment.this.hideLeftPager();
                FastPhotoTransitionView photoTransitionView = FastPhotoCameraFragment.this.getPhotoTransitionView();
                if (photoTransitionView != null) {
                    ViewGroup.LayoutParams layoutParams = FastPhotoCameraFragment.this.getSurfaceView().getLayoutParams();
                    Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
                    photoTransitionView.setImageLayoutParams(layoutParams);
                }
                FastPhotoCameraFragment.this.showPhoto(fastPhotoCaptureItemModel2, false, this.$image);
                this.L$0 = fastPhotoCaptureItemModel2;
                this.label = 1;
                if (DelayKt.delay(750L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                fastPhotoCaptureItemModel = fastPhotoCaptureItemModel2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fastPhotoCaptureItemModel = (FastPhotoCaptureItemModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            AttachmentClassificationType attachmentType = fastPhotoCaptureItemModel.getAttachmentType();
            AttachmentClassificationType attachmentClassificationType = AttachmentClassificationType.RightFront;
            FastPhotoCameraFragment fastPhotoCameraFragment = FastPhotoCameraFragment.this;
            if (attachmentType == attachmentClassificationType) {
                fastPhotoCameraFragment.onFinishFastPhotoCapture();
            } else {
                fastPhotoCameraFragment.onSkipRight(false);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$onFinishFastPhotoCapture$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FastPhotoCameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$onFinishFastPhotoCapture$1", f = "FastPhotoCameraFragment.kt", i = {}, l = {361}, m = "invokeSuspend", n = {}, nl = {363}, s = {}, v = 2)
    static final class C11761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C11761(Continuation<? super C11761> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FastPhotoCameraFragment.this.new C11761(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            FastPhotoCaptureViewModel fastPhotoCaptureViewModel = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FastPhotoCameraFragment.this.endSession();
                FastPhotoCameraFragment fastPhotoCameraFragment = FastPhotoCameraFragment.this;
                FastPhotoCaptureViewModel fastPhotoCaptureViewModel2 = fastPhotoCameraFragment.viewModel;
                if (fastPhotoCaptureViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    fastPhotoCaptureViewModel2 = null;
                }
                fastPhotoCameraFragment.trackFastPhotoCompleteEvents(fastPhotoCaptureViewModel2.getSessionPhotosCount(), FastPhotoCameraFragment.this.fastPhotoDuration);
                FragmentActivity activity = FastPhotoCameraFragment.this.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity");
                this.label = 1;
                if (((WorkfileCameraActivity) activity).onBackPressedInternal$androidApp(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FragmentActivity activity2 = FastPhotoCameraFragment.this.getActivity();
            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type android.content.Context");
            FragmentActivity fragmentActivity = activity2;
            int i2 = (int) (FastPhotoCameraFragment.this.fastPhotoDuration / 1000);
            FastPhotoCaptureViewModel fastPhotoCaptureViewModel3 = FastPhotoCameraFragment.this.viewModel;
            if (fastPhotoCaptureViewModel3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                fastPhotoCaptureViewModel = fastPhotoCaptureViewModel3;
            }
            int sessionPhotosCount = fastPhotoCaptureViewModel.getSessionPhotosCount();
            FragmentActivity activity3 = FastPhotoCameraFragment.this.getActivity();
            Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity");
            FastPhotoCompleteActivityKt.startFastPhotoCompleteActivity(fragmentActivity, i2, sessionPhotosCount, ((WorkfileCameraActivity) activity3).getWorkfileId());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFinishFastPhotoCapture() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C11761(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackFastPhotoCompleteEvents(int count, long milliSec) {
        getAnalytics().mo11316track(FastPhotoExit.INSTANCE);
        getAnalytics().mo11316track(FastPhotoExitComplete.INSTANCE);
        getAnalytics().mo11316track(new FastPhotoExitPhotoCount(count));
        getAnalytics().mo11323trackTiming(EventNames.Categories.EVENT_CATEGORY_NAME_PHOTOS, milliSec, EventNames.EVENT_NAME_FAST_PHOTO_WIZARD_COMPLETE_DURATION, null);
    }

    /* JADX INFO: renamed from: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$onCancelFastPhotoCapture$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FastPhotoCameraFragment.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$onCancelFastPhotoCapture$1", f = "FastPhotoCameraFragment.kt", i = {}, l = {388}, m = "invokeSuspend", n = {}, nl = {389}, s = {}, v = 2)
    static final class C11751 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C11751(Continuation<? super C11751> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FastPhotoCameraFragment.this.new C11751(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C11751) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FastPhotoCameraFragment.this.endSession();
                FastPhotoCameraFragment fastPhotoCameraFragment = FastPhotoCameraFragment.this;
                FastPhotoCaptureViewModel fastPhotoCaptureViewModel = fastPhotoCameraFragment.viewModel;
                if (fastPhotoCaptureViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    fastPhotoCaptureViewModel = null;
                }
                fastPhotoCameraFragment.trackFastPhotoIncompleteEvents(fastPhotoCaptureViewModel.getSessionPhotosCount(), FastPhotoCameraFragment.this.fastPhotoDuration);
                FragmentActivity activity = FastPhotoCameraFragment.this.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.cccis.cccone.views.workFile.photoCapture.controller.WorkfileCameraActivity");
                this.label = 1;
                if (((WorkfileCameraActivity) activity).onBackPressedInternal$androidApp(this) == coroutine_suspended) {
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

    public final void onCancelFastPhotoCapture() {
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new C11751(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackFastPhotoIncompleteEvents(int count, long milliSec) {
        getAnalytics().mo11316track(FastPhotoExit.INSTANCE);
        getAnalytics().mo11316track(FastPhotoExitIncomplete.INSTANCE);
        getAnalytics().mo11316track(new FastPhotoExitPhotoCount(count));
        getAnalytics().mo11323trackTiming(EventNames.Categories.EVENT_CATEGORY_NAME_PHOTOS, milliSec, EventNames.EVENT_NAME_FAST_PHOTO_WIZARD_INCOMPLETE_DURATION, null);
    }

    private final boolean canSkipLeft() {
        return !this.isShowingCamera;
    }

    private final boolean canSkipRight() {
        return !this.isShowingCamera;
    }

    @Override // com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.IFastPhotoCameraControlsDelegate
    public void onSkipLeft(final boolean isManual) {
        if (canSkipLeft()) {
            try {
                hideDone();
                disableLeftPager(true);
                hideRightPager();
                hideCamera();
                FastPhotoTransitionView photoTransitionView = getPhotoTransitionView();
                if (photoTransitionView != null) {
                    photoTransitionView.reset(1);
                }
                FastPhotoCaptureViewModel fastPhotoCaptureViewModel = this.viewModel;
                if (fastPhotoCaptureViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    fastPhotoCaptureViewModel = null;
                }
                FastPhotoCaptureItemModel prevFastPhotoItem = fastPhotoCaptureViewModel.getPrevFastPhotoItem(true);
                FastPhotoTransitionItemModel transitionModel$default = prevFastPhotoItem != null ? FastPhotoCameraFragmentKt.toTransitionModel$default(prevFastPhotoItem, false, false, new FastPhotoCameraFragment$onSkipLeft$leftItem$1(this), true, 3, null) : null;
                FastPhotoCaptureViewModel fastPhotoCaptureViewModel2 = this.viewModel;
                if (fastPhotoCaptureViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    fastPhotoCaptureViewModel2 = null;
                }
                FastPhotoCaptureItemModel value = fastPhotoCaptureViewModel2.getCurrentItem().getValue();
                FastPhotoTransitionItemModel transitionModel$default2 = value != null ? FastPhotoCameraFragmentKt.toTransitionModel$default(value, false, false, new FastPhotoCameraFragment$onSkipLeft$centerItem$1(this), null, 8, null) : null;
                FastPhotoTransitionView photoTransitionView2 = getPhotoTransitionView();
                if (photoTransitionView2 != null) {
                    FastPhotoTransitionView.render$default(photoTransitionView2, new FastPhotoTransitionModel(transitionModel$default, transitionModel$default2, null, 4, null), new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FastPhotoCameraFragment.onSkipLeft$lambda$0(this.f$0, isManual);
                        }
                    }, null, 4, null);
                }
            } catch (Exception e) {
                onRenderError(e, FastPhotoCaptureViewModelKt.DISPLAY_PHOTO_ERROR_MESSAGE);
            }
        }
    }

    static final Unit onSkipLeft$lambda$0(FastPhotoCameraFragment fastPhotoCameraFragment, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(fastPhotoCameraFragment, null, null, new FastPhotoCameraFragment$onSkipLeft$1$1(fastPhotoCameraFragment, z, null), 3, null);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.IFastPhotoCameraControlsDelegate
    public void onSkipRight(final boolean isManual) {
        if (canSkipRight()) {
            try {
                hideDone();
                disableRightPager(true);
                hideLeftPager();
                hideCamera();
                FastPhotoTransitionView photoTransitionView = getPhotoTransitionView();
                if (photoTransitionView != null) {
                    FastPhotoTransitionView.reset$default(photoTransitionView, 0, 1, null);
                }
                FastPhotoCaptureViewModel fastPhotoCaptureViewModel = this.viewModel;
                if (fastPhotoCaptureViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    fastPhotoCaptureViewModel = null;
                }
                FastPhotoCaptureItemModel value = fastPhotoCaptureViewModel.getCurrentItem().getValue();
                FastPhotoTransitionItemModel transitionModel$default = value != null ? FastPhotoCameraFragmentKt.toTransitionModel$default(value, false, false, new FastPhotoCameraFragment$onSkipRight$centerItem$1(this), null, 8, null) : null;
                FastPhotoCaptureViewModel fastPhotoCaptureViewModel2 = this.viewModel;
                if (fastPhotoCaptureViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    fastPhotoCaptureViewModel2 = null;
                }
                FastPhotoCaptureItemModel nextFastPhotoItem = fastPhotoCaptureViewModel2.getNextFastPhotoItem(true);
                FastPhotoTransitionItemModel transitionModel$default2 = nextFastPhotoItem != null ? FastPhotoCameraFragmentKt.toTransitionModel$default(nextFastPhotoItem, false, false, new FastPhotoCameraFragment$onSkipRight$rightItem$1(this), false, 3, null) : null;
                FastPhotoTransitionView photoTransitionView2 = getPhotoTransitionView();
                if (photoTransitionView2 != null) {
                    FastPhotoTransitionView.render$default(photoTransitionView2, new FastPhotoTransitionModel(null, transitionModel$default, transitionModel$default2, 1, null), new Function0() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraFragment$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FastPhotoCameraFragment.onSkipRight$lambda$0(this.f$0, isManual);
                        }
                    }, null, 4, null);
                }
            } catch (Exception e) {
                onRenderError(e, FastPhotoCaptureViewModelKt.DISPLAY_PHOTO_ERROR_MESSAGE);
            }
        }
    }

    static final Unit onSkipRight$lambda$0(FastPhotoCameraFragment fastPhotoCameraFragment, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(fastPhotoCameraFragment, null, null, new FastPhotoCameraFragment$onSkipRight$1$1(fastPhotoCameraFragment, z, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRenderError(Throwable ex, String errorString) {
        getAppDialog().displayError(ex, errorString, null);
    }

    @Override // com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.IFastPhotoCameraControlsDelegate
    public void onRetakePhoto() {
        Tracer.traceDebug("Retaking photo", new Object[0]);
        if (!isRetakeAllowedOffline()) {
            getAppDialog().displayAlertBar("Unable to retake while offline. Please connect to the internet and try again.", ErrorAlertType.InternetConnection.toString());
            return;
        }
        FastPhotoCaptureViewModel fastPhotoCaptureViewModel = this.viewModel;
        if (fastPhotoCaptureViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fastPhotoCaptureViewModel = null;
        }
        FastPhotoCaptureItemModel value = fastPhotoCaptureViewModel.getCurrentItem().getValue();
        if (value != null) {
            showCamera(value);
            this.shutterReleasedCount = 0;
        }
    }

    private final boolean isRetakeAllowedOffline() {
        FastPhotoCaptureViewModel fastPhotoCaptureViewModel = this.viewModel;
        if (fastPhotoCaptureViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            fastPhotoCaptureViewModel = null;
        }
        FastPhotoCaptureItemModel value = fastPhotoCaptureViewModel.getCurrentItem().getValue();
        return (value != null ? value.getAttachment() : null) != null && getNetworkConnectivityService().isDeviceOnline();
    }

    private final void disableRightPager(boolean shouldTint) {
        getCameraControls().setRightPagerEnabledState(false, shouldTint);
    }

    static /* synthetic */ void disableRightPager$default(FastPhotoCameraFragment fastPhotoCameraFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        fastPhotoCameraFragment.disableRightPager(z);
    }

    private final void disableLeftPager(boolean shouldTint) {
        getCameraControls().setLeftPagerEnabledState(false, shouldTint);
    }

    static /* synthetic */ void disableLeftPager$default(FastPhotoCameraFragment fastPhotoCameraFragment, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        fastPhotoCameraFragment.disableLeftPager(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideLeftPager() {
        getCameraControls().setLeftPagerVisibility(false);
    }

    private final void hideRightPager() {
        getCameraControls().setRightPagerVisibility(false);
    }

    private final Unit hideDone() {
        ICameraToolbarHost cameraToolbarHost = getCameraToolbarHost();
        if (cameraToolbarHost == null) {
            return null;
        }
        cameraToolbarHost.setDoneButtonVisible(false);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.framework.camera.CameraFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }
}
