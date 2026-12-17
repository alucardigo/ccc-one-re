package com.cccis.cccone.views.workFile.areas.photos.fastPhoto360;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.FastPhotoCameraControlsViewBinding;
import com.cccis.framework.camera.ui.CameraControls;
import com.cccis.framework.camera.ui.ICameraControlsDelegate;
import com.cccis.framework.camera.ui.ZoomControl;
import com.google.android.gms.analytics.ecommerce.Promotion;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FastPhotoCameraControls.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0016J$\u0010@\u001a\u00020\u001b2\u0006\u0010A\u001a\u00020B2\b\u0010C\u001a\u0004\u0018\u00010D2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u001a\u0010G\u001a\u00020=2\u0006\u0010H\u001a\u00020\u001b2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u0010\u0010I\u001a\u00020=2\u0006\u0010J\u001a\u00020KH\u0016J\u0018\u0010L\u001a\u00020=2\u0006\u0010M\u001a\u00020K2\b\b\u0002\u0010N\u001a\u00020KJ\u0018\u0010O\u001a\u00020=2\u0006\u0010M\u001a\u00020K2\b\b\u0002\u0010N\u001a\u00020KJ\u001a\u0010P\u001a\u00020=2\b\u0010Q\u001a\u0004\u0018\u00010R2\u0006\u0010M\u001a\u00020KH\u0002J\b\u0010S\u001a\u00020=H\u0002J\b\u0010T\u001a\u00020=H\u0002J\b\u0010U\u001a\u00020=H\u0002J\b\u0010V\u001a\u00020=H\u0002J\u000e\u0010W\u001a\u00020=2\u0006\u0010J\u001a\u00020KJ\u000e\u0010X\u001a\u00020=2\u0006\u0010J\u001a\u00020KR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\rR\u0014\u0010\u0016\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\rR\u0011\u0010\u0018\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0013R\u0014\u0010\u001a\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\tR\u0014\u0010 \u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u0014\u0010(\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u001dR\u0014\u0010*\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010\u001dR\u0014\u0010,\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00100\u001a\u0002018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u0014\u00104\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\tR\u0014\u00106\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010\tR\u0012\u00108\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0004\n\u0002\u0010:R\u0012\u0010;\u001a\u0004\u0018\u000109X\u0082\u000e¢\u0006\u0004\n\u0002\u0010:¨\u0006Y"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/photos/fastPhoto360/FastPhotoCameraControls;", "Lcom/cccis/framework/camera/ui/CameraControls;", "<init>", "()V", "fastPhotoBinding", "Lcom/cccis/cccone/databinding/FastPhotoCameraControlsViewBinding;", "retakeButton", "Landroid/widget/Button;", "getRetakeButton", "()Landroid/widget/Button;", "imageButtonArrowLeft", "Landroid/widget/ImageButton;", "getImageButtonArrowLeft", "()Landroid/widget/ImageButton;", "imageButtonWalkingLeft", "getImageButtonWalkingLeft", "pagingLeftContainer", "Landroid/widget/LinearLayout;", "getPagingLeftContainer", "()Landroid/widget/LinearLayout;", "imageButtonArrowRight", "getImageButtonArrowRight", "imageButtonWalkingRight", "getImageButtonWalkingRight", "pagingRightContainer", "getPagingRightContainer", "viewFinder", "Landroid/view/View;", "getViewFinder", "()Landroid/view/View;", "selfieButton", "getSelfieButton", "photoLabelContainer", "Landroid/widget/RelativeLayout;", "getPhotoLabelContainer", "()Landroid/widget/RelativeLayout;", "photoTitleLabel", "Landroid/widget/TextView;", "getPhotoTitleLabel", "()Landroid/widget/TextView;", "shutterAnimationView", "getShutterAnimationView", "focusIndicator", "getFocusIndicator", "zoomControl", "Lcom/cccis/framework/camera/ui/ZoomControl;", "getZoomControl", "()Lcom/cccis/framework/camera/ui/ZoomControl;", "exposureCompensationControl", "Landroid/widget/SeekBar;", "getExposureCompensationControl", "()Landroid/widget/SeekBar;", "shutterButton", "getShutterButton", "flashButton", "getFlashButton", "disabledTint", "", "Ljava/lang/Integer;", "enabledTint", "onAttach", "", "context", "Landroid/content/Context;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", Promotion.ACTION_VIEW, "toggleUIControlsVisibility", "visible", "", "setLeftPagerEnabledState", "enabled", "shouldTint", "setRightPagerEnabledState", "applyTint", "drawable", "Landroid/graphics/drawable/Drawable;", "initializeRetakeButton", "onRetakePressed", "configureStyle", "registerHandlers", "setRightPagerVisibility", "setLeftPagerVisibility", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class FastPhotoCameraControls extends CameraControls {
    public static final int $stable = 8;
    private Integer disabledTint;
    private Integer enabledTint;
    private FastPhotoCameraControlsViewBinding fastPhotoBinding;

    public final Button getRetakeButton() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        Button retakeButton = fastPhotoCameraControlsViewBinding.retakeButton;
        Intrinsics.checkNotNullExpressionValue(retakeButton, "retakeButton");
        return retakeButton;
    }

    private final ImageButton getImageButtonArrowLeft() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        ImageButton imageButtonArrowLeft = fastPhotoCameraControlsViewBinding.imageButtonArrowLeft;
        Intrinsics.checkNotNullExpressionValue(imageButtonArrowLeft, "imageButtonArrowLeft");
        return imageButtonArrowLeft;
    }

    private final ImageButton getImageButtonWalkingLeft() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        ImageButton imageButtonWalkingLeft = fastPhotoCameraControlsViewBinding.imageButtonWalkingLeft;
        Intrinsics.checkNotNullExpressionValue(imageButtonWalkingLeft, "imageButtonWalkingLeft");
        return imageButtonWalkingLeft;
    }

    public final LinearLayout getPagingLeftContainer() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        LinearLayout pagingLeftContainer = fastPhotoCameraControlsViewBinding.pagingLeftContainer;
        Intrinsics.checkNotNullExpressionValue(pagingLeftContainer, "pagingLeftContainer");
        return pagingLeftContainer;
    }

    private final ImageButton getImageButtonArrowRight() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        ImageButton imageButtonArrowRight = fastPhotoCameraControlsViewBinding.imageButtonArrowRight;
        Intrinsics.checkNotNullExpressionValue(imageButtonArrowRight, "imageButtonArrowRight");
        return imageButtonArrowRight;
    }

    private final ImageButton getImageButtonWalkingRight() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        ImageButton imageButtonWalkingRight = fastPhotoCameraControlsViewBinding.imageButtonWalkingRight;
        Intrinsics.checkNotNullExpressionValue(imageButtonWalkingRight, "imageButtonWalkingRight");
        return imageButtonWalkingRight;
    }

    public final LinearLayout getPagingRightContainer() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        LinearLayout pagingRightContainer = fastPhotoCameraControlsViewBinding.pagingRightContainer;
        Intrinsics.checkNotNullExpressionValue(pagingRightContainer, "pagingRightContainer");
        return pagingRightContainer;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public View getViewFinder() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        View viewFinder = fastPhotoCameraControlsViewBinding.viewFinder;
        Intrinsics.checkNotNullExpressionValue(viewFinder, "viewFinder");
        return viewFinder;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public Button getSelfieButton() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        Button selfieButton = fastPhotoCameraControlsViewBinding.selfieButton;
        Intrinsics.checkNotNullExpressionValue(selfieButton, "selfieButton");
        return selfieButton;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public RelativeLayout getPhotoLabelContainer() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        RelativeLayout photoLabelContainer = fastPhotoCameraControlsViewBinding.photoLabelContainer;
        Intrinsics.checkNotNullExpressionValue(photoLabelContainer, "photoLabelContainer");
        return photoLabelContainer;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public TextView getPhotoTitleLabel() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        TextView photoTitleLabel = fastPhotoCameraControlsViewBinding.photoTitleLabel;
        Intrinsics.checkNotNullExpressionValue(photoTitleLabel, "photoTitleLabel");
        return photoTitleLabel;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public View getShutterAnimationView() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        View shutterAnimationView = fastPhotoCameraControlsViewBinding.shutterAnimationView;
        Intrinsics.checkNotNullExpressionValue(shutterAnimationView, "shutterAnimationView");
        return shutterAnimationView;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public View getFocusIndicator() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        View focusIndicator = fastPhotoCameraControlsViewBinding.focusIndicator;
        Intrinsics.checkNotNullExpressionValue(focusIndicator, "focusIndicator");
        return focusIndicator;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public ZoomControl getZoomControl() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        ZoomControl zoomControl = fastPhotoCameraControlsViewBinding.zoomControl;
        Intrinsics.checkNotNullExpressionValue(zoomControl, "zoomControl");
        return zoomControl;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public SeekBar getExposureCompensationControl() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        SeekBar exposureCompensationControl = fastPhotoCameraControlsViewBinding.exposureCompensationControl;
        Intrinsics.checkNotNullExpressionValue(exposureCompensationControl, "exposureCompensationControl");
        return exposureCompensationControl;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public Button getShutterButton() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        Button shutterButton = fastPhotoCameraControlsViewBinding.shutterButton;
        Intrinsics.checkNotNullExpressionValue(shutterButton, "shutterButton");
        return shutterButton;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public Button getFlashButton() {
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBinding = this.fastPhotoBinding;
        if (fastPhotoCameraControlsViewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fastPhotoBinding");
            fastPhotoCameraControlsViewBinding = null;
        }
        Button flashButton = fastPhotoCameraControlsViewBinding.flashButton;
        Intrinsics.checkNotNullExpressionValue(flashButton, "flashButton");
        return flashButton;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.disabledTint = Integer.valueOf(getResources().getColor(R.color.secondaryGreen, null));
        this.enabledTint = Integer.valueOf(getResources().getColor(R.color.white, null));
    }

    @Override // com.cccis.framework.camera.ui.CameraControls, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.fast_photo_camera_controls_view, container, false);
        FastPhotoCameraControlsViewBinding fastPhotoCameraControlsViewBindingBind = FastPhotoCameraControlsViewBinding.bind(viewInflate);
        Intrinsics.checkNotNullExpressionValue(fastPhotoCameraControlsViewBindingBind, "bind(...)");
        this.fastPhotoBinding = fastPhotoCameraControlsViewBindingBind;
        Intrinsics.checkNotNullExpressionValue(viewInflate, "also(...)");
        return viewInflate;
    }

    @Override // com.cccis.framework.camera.ui.CameraControls, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initializeRetakeButton();
        registerHandlers();
        configureStyle();
    }

    @Override // com.cccis.framework.camera.ui.CameraControls
    public void toggleUIControlsVisibility(boolean visible) {
        super.toggleUIControlsVisibility(visible);
        setVisibility(getRetakeButton(), visible);
    }

    public static /* synthetic */ void setLeftPagerEnabledState$default(FastPhotoCameraControls fastPhotoCameraControls, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        fastPhotoCameraControls.setLeftPagerEnabledState(z, z2);
    }

    public final void setLeftPagerEnabledState(boolean enabled, boolean shouldTint) {
        if (shouldTint) {
            applyTint(getImageButtonArrowLeft().getDrawable(), enabled);
            applyTint(getImageButtonWalkingLeft().getDrawable(), enabled);
        }
        getImageButtonArrowLeft().setEnabled(enabled);
        getImageButtonWalkingLeft().setEnabled(enabled);
        getPagingLeftContainer().setEnabled(enabled);
    }

    public static /* synthetic */ void setRightPagerEnabledState$default(FastPhotoCameraControls fastPhotoCameraControls, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        fastPhotoCameraControls.setRightPagerEnabledState(z, z2);
    }

    public final void setRightPagerEnabledState(boolean enabled, boolean shouldTint) {
        if (shouldTint) {
            applyTint(getImageButtonArrowRight().getDrawable(), enabled);
            applyTint(getImageButtonWalkingRight().getDrawable(), enabled);
        }
        getImageButtonArrowRight().setEnabled(enabled);
        getImageButtonWalkingRight().setEnabled(enabled);
        getPagingRightContainer().setEnabled(enabled);
    }

    private final void applyTint(Drawable drawable, boolean enabled) {
        Integer num = enabled ? this.enabledTint : this.disabledTint;
        if (drawable == null || num == null) {
            return;
        }
        DrawableCompat.wrap(drawable).setTint(num.intValue());
    }

    private final void initializeRetakeButton() {
        getRetakeButton().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraControls$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.onRetakePressed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRetakePressed() {
        IFastPhotoCameraControlsDelegate iFastPhotoCameraControlsDelegateAsFastPhotoCameraControlsDelegate;
        ICameraControlsDelegate delegate = getDelegate();
        if (delegate == null || (iFastPhotoCameraControlsDelegateAsFastPhotoCameraControlsDelegate = FastPhotoCameraControlsKt.asFastPhotoCameraControlsDelegate(delegate)) == null) {
            return;
        }
        iFastPhotoCameraControlsDelegateAsFastPhotoCameraControlsDelegate.onRetakePhoto();
    }

    private final void configureStyle() {
        FastPhotoCameraControlsKt.mutateCurrentDrawable(getImageButtonArrowLeft());
        FastPhotoCameraControlsKt.mutateCurrentDrawable(getImageButtonWalkingLeft());
        FastPhotoCameraControlsKt.mutateCurrentDrawable(getImageButtonArrowRight());
        FastPhotoCameraControlsKt.mutateCurrentDrawable(getImageButtonWalkingRight());
    }

    private final void registerHandlers() {
        getPagingLeftContainer().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraControls$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FastPhotoCameraControls.registerHandlers$lambda$0(this.f$0, view);
            }
        });
        getPagingRightContainer().setOnClickListener(new View.OnClickListener() { // from class: com.cccis.cccone.views.workFile.areas.photos.fastPhoto360.FastPhotoCameraControls$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FastPhotoCameraControls.registerHandlers$lambda$1(this.f$0, view);
            }
        });
    }

    static final void registerHandlers$lambda$0(FastPhotoCameraControls fastPhotoCameraControls, View view) {
        IFastPhotoCameraControlsDelegate iFastPhotoCameraControlsDelegateAsFastPhotoCameraControlsDelegate;
        ICameraControlsDelegate delegate = fastPhotoCameraControls.getDelegate();
        if (delegate == null || (iFastPhotoCameraControlsDelegateAsFastPhotoCameraControlsDelegate = FastPhotoCameraControlsKt.asFastPhotoCameraControlsDelegate(delegate)) == null) {
            return;
        }
        IFastPhotoCameraControlsDelegate.onSkipLeft$default(iFastPhotoCameraControlsDelegateAsFastPhotoCameraControlsDelegate, false, 1, null);
    }

    static final void registerHandlers$lambda$1(FastPhotoCameraControls fastPhotoCameraControls, View view) {
        IFastPhotoCameraControlsDelegate iFastPhotoCameraControlsDelegateAsFastPhotoCameraControlsDelegate;
        ICameraControlsDelegate delegate = fastPhotoCameraControls.getDelegate();
        if (delegate == null || (iFastPhotoCameraControlsDelegateAsFastPhotoCameraControlsDelegate = FastPhotoCameraControlsKt.asFastPhotoCameraControlsDelegate(delegate)) == null) {
            return;
        }
        IFastPhotoCameraControlsDelegate.onSkipRight$default(iFastPhotoCameraControlsDelegateAsFastPhotoCameraControlsDelegate, false, 1, null);
    }

    public final void setRightPagerVisibility(boolean visible) {
        setVisibility(getPagingRightContainer(), visible);
    }

    public final void setLeftPagerVisibility(boolean visible) {
        setVisibility(getPagingLeftContainer(), visible);
    }
}
