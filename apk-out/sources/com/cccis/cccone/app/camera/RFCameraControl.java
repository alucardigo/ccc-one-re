package com.cccis.cccone.app.camera;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.cccis.cccone.R;
import com.cccis.cccone.app.photoCapture.MultiPhotoCaptureContext;
import com.cccis.cccone.databinding.RfCameraControlsViewBinding;
import com.cccis.framework.camera.CameraActivityKt;
import com.cccis.framework.camera.ui.CameraControls;
import com.cccis.framework.camera.ui.ICameraControlsDelegate;
import com.cccis.framework.camera.ui.ZoomControl;
import com.cccis.framework.ui.widget.SeekBarRotator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RFCameraControl.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u00106\u001a\u00020\u000f2\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\u0010\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010@J\u0016\u0010A\u001a\u00020>2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020EJ\f\u0010F\u001a\u00020E*\u00020GH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0016\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0011R\u0014\u0010 \u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\u0011R\u0014\u0010\"\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0014\u0010&\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0014\u0010*\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u0015R\u0014\u0010,\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0015R\u0014\u0010.\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010\u0019R\u0014\u00100\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u0015R\u0014\u00102\u001a\u0002038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u0006H"}, d2 = {"Lcom/cccis/cccone/app/camera/RFCameraControl;", "Lcom/cccis/framework/camera/ui/CameraControls;", "<init>", "()V", "rfCameraControlsBinding", "Lcom/cccis/cccone/databinding/RfCameraControlsViewBinding;", "damagePhotoHelp", "Landroid/widget/ImageView;", "getDamagePhotoHelp", "()Landroid/widget/ImageView;", "overlayComposeView", "Landroidx/compose/ui/platform/ComposeView;", "getOverlayComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "viewFinder", "Landroid/view/View;", "getViewFinder", "()Landroid/view/View;", "selfieButton", "Landroid/widget/Button;", "getSelfieButton", "()Landroid/widget/Button;", "photoLabelContainer", "Landroid/widget/RelativeLayout;", "getPhotoLabelContainer", "()Landroid/widget/RelativeLayout;", "photoTitleLabel", "Landroid/widget/TextView;", "getPhotoTitleLabel", "()Landroid/widget/TextView;", "shutterAnimationView", "getShutterAnimationView", "focusIndicator", "getFocusIndicator", "zoomControl", "Lcom/cccis/framework/camera/ui/ZoomControl;", "getZoomControl", "()Lcom/cccis/framework/camera/ui/ZoomControl;", "exposureCompensationControl", "Landroid/widget/SeekBar;", "getExposureCompensationControl", "()Landroid/widget/SeekBar;", "shutterButton", "getShutterButton", "flashButton", "getFlashButton", "overlayFlashContainer", "getOverlayFlashContainer", "overlayFlashButton", "getOverlayFlashButton", "zoomControlRotator", "Lcom/cccis/framework/ui/widget/SeekBarRotator;", "getZoomControlRotator", "()Lcom/cccis/framework/ui/widget/SeekBarRotator;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "setPhotoHelpVisibility", "", CameraActivityKt.EXTRA_PHOTO_TITLE, "", "setMultiPhotoCaptureUI", "ctx", "Lcom/cccis/cccone/app/photoCapture/MultiPhotoCaptureContext;", "delegate", "Lcom/cccis/cccone/app/camera/IRfCameraControlsDelegate;", "asRFCameraControlsDelegate", "Lcom/cccis/framework/camera/ui/ICameraControlsDelegate;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RFCameraControl extends CameraControls {
    public static final int $stable = 8;
    private RfCameraControlsViewBinding rfCameraControlsBinding;

    private final ImageView getDamagePhotoHelp() {
        RfCameraControlsViewBinding rfCameraControlsViewBinding = this.rfCameraControlsBinding;
        if (rfCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rfCameraControlsBinding");
            rfCameraControlsViewBinding = null;
        }
        ImageView photoLabelHelp = rfCameraControlsViewBinding.photoLabelHelp;
        Intrinsics.checkNotNullExpressionValue(photoLabelHelp, "photoLabelHelp");
        return photoLabelHelp;
    }

    private final ComposeView getOverlayComposeView() {
        RfCameraControlsViewBinding rfCameraControlsViewBinding = this.rfCameraControlsBinding;
        if (rfCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rfCameraControlsBinding");
            rfCameraControlsViewBinding = null;
        }
        ComposeView overlayComposeView = rfCameraControlsViewBinding.overlayComposeView;
        Intrinsics.checkNotNullExpressionValue(overlayComposeView, "overlayComposeView");
        return overlayComposeView;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public View getViewFinder() {
        RfCameraControlsViewBinding rfCameraControlsViewBinding = this.rfCameraControlsBinding;
        if (rfCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rfCameraControlsBinding");
            rfCameraControlsViewBinding = null;
        }
        View viewFinder = rfCameraControlsViewBinding.viewFinder;
        Intrinsics.checkNotNullExpressionValue(viewFinder, "viewFinder");
        return viewFinder;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public Button getSelfieButton() {
        RfCameraControlsViewBinding rfCameraControlsViewBinding = this.rfCameraControlsBinding;
        if (rfCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rfCameraControlsBinding");
            rfCameraControlsViewBinding = null;
        }
        Button selfieButton = rfCameraControlsViewBinding.selfieButton;
        Intrinsics.checkNotNullExpressionValue(selfieButton, "selfieButton");
        return selfieButton;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public RelativeLayout getPhotoLabelContainer() {
        RfCameraControlsViewBinding rfCameraControlsViewBinding = this.rfCameraControlsBinding;
        if (rfCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rfCameraControlsBinding");
            rfCameraControlsViewBinding = null;
        }
        RelativeLayout photoLabelContainer = rfCameraControlsViewBinding.photoLabelContainer;
        Intrinsics.checkNotNullExpressionValue(photoLabelContainer, "photoLabelContainer");
        return photoLabelContainer;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public TextView getPhotoTitleLabel() {
        RfCameraControlsViewBinding rfCameraControlsViewBinding = this.rfCameraControlsBinding;
        if (rfCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rfCameraControlsBinding");
            rfCameraControlsViewBinding = null;
        }
        TextView photoTitleLabel = rfCameraControlsViewBinding.photoTitleLabel;
        Intrinsics.checkNotNullExpressionValue(photoTitleLabel, "photoTitleLabel");
        return photoTitleLabel;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public View getShutterAnimationView() {
        RfCameraControlsViewBinding rfCameraControlsViewBinding = this.rfCameraControlsBinding;
        if (rfCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rfCameraControlsBinding");
            rfCameraControlsViewBinding = null;
        }
        View shutterAnimationView = rfCameraControlsViewBinding.shutterAnimationView;
        Intrinsics.checkNotNullExpressionValue(shutterAnimationView, "shutterAnimationView");
        return shutterAnimationView;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public View getFocusIndicator() {
        RfCameraControlsViewBinding rfCameraControlsViewBinding = this.rfCameraControlsBinding;
        if (rfCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rfCameraControlsBinding");
            rfCameraControlsViewBinding = null;
        }
        View focusIndicator = rfCameraControlsViewBinding.focusIndicator;
        Intrinsics.checkNotNullExpressionValue(focusIndicator, "focusIndicator");
        return focusIndicator;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public ZoomControl getZoomControl() {
        RfCameraControlsViewBinding rfCameraControlsViewBinding = this.rfCameraControlsBinding;
        if (rfCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rfCameraControlsBinding");
            rfCameraControlsViewBinding = null;
        }
        ZoomControl zoomControl = rfCameraControlsViewBinding.zoomControl;
        Intrinsics.checkNotNullExpressionValue(zoomControl, "zoomControl");
        return zoomControl;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public SeekBar getExposureCompensationControl() {
        RfCameraControlsViewBinding rfCameraControlsViewBinding = this.rfCameraControlsBinding;
        if (rfCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rfCameraControlsBinding");
            rfCameraControlsViewBinding = null;
        }
        SeekBar exposureCompensationControl = rfCameraControlsViewBinding.exposureCompensationControl;
        Intrinsics.checkNotNullExpressionValue(exposureCompensationControl, "exposureCompensationControl");
        return exposureCompensationControl;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public Button getShutterButton() {
        RfCameraControlsViewBinding rfCameraControlsViewBinding = this.rfCameraControlsBinding;
        if (rfCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rfCameraControlsBinding");
            rfCameraControlsViewBinding = null;
        }
        Button shutterButton = rfCameraControlsViewBinding.shutterButton;
        Intrinsics.checkNotNullExpressionValue(shutterButton, "shutterButton");
        return shutterButton;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public Button getFlashButton() {
        RfCameraControlsViewBinding rfCameraControlsViewBinding = this.rfCameraControlsBinding;
        if (rfCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rfCameraControlsBinding");
            rfCameraControlsViewBinding = null;
        }
        Button flashButton = rfCameraControlsViewBinding.flashButton;
        Intrinsics.checkNotNullExpressionValue(flashButton, "flashButton");
        return flashButton;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public RelativeLayout getOverlayFlashContainer() {
        RfCameraControlsViewBinding rfCameraControlsViewBinding = this.rfCameraControlsBinding;
        if (rfCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rfCameraControlsBinding");
            rfCameraControlsViewBinding = null;
        }
        RelativeLayout overlayFlashButtonContainer = rfCameraControlsViewBinding.overlayFlashButtonContainer;
        Intrinsics.checkNotNullExpressionValue(overlayFlashButtonContainer, "overlayFlashButtonContainer");
        return overlayFlashButtonContainer;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public Button getOverlayFlashButton() {
        RfCameraControlsViewBinding rfCameraControlsViewBinding = this.rfCameraControlsBinding;
        if (rfCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rfCameraControlsBinding");
            rfCameraControlsViewBinding = null;
        }
        Button overlayFlashButton = rfCameraControlsViewBinding.overlayFlashButton;
        Intrinsics.checkNotNullExpressionValue(overlayFlashButton, "overlayFlashButton");
        return overlayFlashButton;
    }

    private final SeekBarRotator getZoomControlRotator() {
        RfCameraControlsViewBinding rfCameraControlsViewBinding = this.rfCameraControlsBinding;
        if (rfCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rfCameraControlsBinding");
            rfCameraControlsViewBinding = null;
        }
        SeekBarRotator zoomControlRotator = rfCameraControlsViewBinding.zoomControlRotator;
        Intrinsics.checkNotNullExpressionValue(zoomControlRotator, "zoomControlRotator");
        return zoomControlRotator;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.rf_camera_controls_view, container, false);
        RfCameraControlsViewBinding rfCameraControlsViewBindingBind = RfCameraControlsViewBinding.bind(viewInflate);
        Intrinsics.checkNotNullExpressionValue(rfCameraControlsViewBindingBind, "bind(...)");
        this.rfCameraControlsBinding = rfCameraControlsViewBindingBind;
        Intrinsics.checkNotNullExpressionValue(viewInflate, "also(...)");
        return viewInflate;
    }

    public final void setPhotoHelpVisibility(String photoTitle) {
        String str = photoTitle;
        if (str != null && str.length() != 0 && StringsKt.contains((CharSequence) str, (CharSequence) "damage", true)) {
            getDamagePhotoHelp().setVisibility(0);
            getDamagePhotoHelp().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.app.camera.RFCameraControl$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RFCameraControl.setPhotoHelpVisibility$lambda$0(this.f$0, view);
                }
            });
        } else {
            getDamagePhotoHelp().setVisibility(4);
            getDamagePhotoHelp().setOnClickListener(null);
        }
    }

    static final void setPhotoHelpVisibility$lambda$0(RFCameraControl rFCameraControl, View view) {
        IRfCameraControlsDelegate iRfCameraControlsDelegateAsRFCameraControlsDelegate;
        ICameraControlsDelegate delegate = rFCameraControl.getDelegate();
        if (delegate == null || (iRfCameraControlsDelegateAsRFCameraControlsDelegate = rFCameraControl.asRFCameraControlsDelegate(delegate)) == null) {
            return;
        }
        iRfCameraControlsDelegateAsRFCameraControlsDelegate.onPhotoHelpClicked();
    }

    public final void setMultiPhotoCaptureUI(MultiPhotoCaptureContext ctx, IRfCameraControlsDelegate delegate) {
        Resources resources;
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        getZoomControl().setVisibility(ctx.getZoomVisibility());
        getFocusIndicator().setVisibility(ctx.getFocusIndicatorVisibility());
        getExposureCompensationControl().setVisibility(ctx.getExposureControlVisibility());
        getSelfieButton().setVisibility(ctx.getSelfieButtonVisibility());
        setShouldDisplayExposureControlOnTap(ctx.getShouldDisplayExposureControlOnTap());
        CameraOverlayUtil.INSTANCE.setOverlay(getOverlayComposeView(), ctx.getCameraOverlayType(), delegate);
        getFlashButton().setVisibility(ctx.getUseOverlayFlash() ? 4 : 0);
        getOverlayFlashContainer().setVisibility(ctx.getUseOverlayFlash() ? 0 : 4);
        if (ctx.getUseOverlayFlash()) {
            Context context = getContext();
            int i = (int) (64.0f * ((context == null || (resources = context.getResources()) == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? 2.0f : displayMetrics.density));
            ViewGroup.LayoutParams layoutParams = getZoomControlRotator().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = i * 5;
            layoutParams2.bottomMargin = i;
            getZoomControlRotator().setLayoutParams(layoutParams2);
        }
    }

    private final IRfCameraControlsDelegate asRFCameraControlsDelegate(ICameraControlsDelegate iCameraControlsDelegate) {
        Intrinsics.checkNotNull(iCameraControlsDelegate, "null cannot be cast to non-null type com.cccis.cccone.app.camera.IRfCameraControlsDelegate");
        return (IRfCameraControlsDelegate) iCameraControlsDelegate;
    }
}
