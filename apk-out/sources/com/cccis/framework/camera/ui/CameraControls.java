package com.cccis.framework.camera.ui;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.camera.camera2.pipe.compat.Camera2DeviceCloserImpl;
import androidx.fragment.app.Fragment;
import com.cccis.framework.camera.R;
import com.cccis.framework.camera.core.CameraFocusState;
import com.cccis.framework.camera.core.FlashMode;
import com.cccis.framework.camera.databinding.CameraControlsViewBinding;
import com.cccis.framework.core.android.tools.ViewUtil;
import com.google.android.gms.analytics.ecommerce.Promotion;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: CameraControls.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010I\u001a\u00020&2\u0006\u0010J\u001a\u00020K2\b\u0010L\u001a\u0004\u0018\u00010M2\b\u0010N\u001a\u0004\u0018\u00010OH\u0016J\u001a\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020&2\b\u0010N\u001a\u0004\u0018\u00010OH\u0016J\b\u0010V\u001a\u00020QH\u0002J\b\u0010W\u001a\u00020QH\u0003J\u0012\u0010X\u001a\u00020Q2\b\b\u0002\u0010Y\u001a\u00020\fH\u0002J\u000e\u0010`\u001a\u00020Q2\u0006\u0010a\u001a\u00020[J\u0006\u0010b\u001a\u00020QJ\u0012\u0010c\u001a\u00020Q2\b\u0010N\u001a\u0004\u0018\u00010OH\u0016J\u0010\u0010d\u001a\u00020Q2\u0006\u0010e\u001a\u00020OH\u0016J\b\u0010f\u001a\u00020QH\u0016J\b\u0010g\u001a\u00020QH\u0016J\b\u0010h\u001a\u00020QH\u0002J\b\u0010i\u001a\u00020QH\u0002J\b\u0010j\u001a\u00020QH\u0002J\b\u0010k\u001a\u00020QH\u0002J\b\u0010l\u001a\u00020QH\u0002J\b\u0010m\u001a\u00020QH\u0002J\b\u0010n\u001a\u00020QH\u0002J\u0010\u0010o\u001a\u00020Q2\u0006\u0010p\u001a\u00020\fH\u0016J\u001a\u0010q\u001a\u00020Q2\b\u0010R\u001a\u0004\u0018\u00010&2\u0006\u0010p\u001a\u00020\fH\u0004J\u0006\u0010r\u001a\u00020QJ\u0010\u0010s\u001a\u00020Q2\b\u0010t\u001a\u0004\u0018\u00010\u0005J\u000e\u0010u\u001a\u00020Q2\u0006\u0010p\u001a\u00020\fJ\u0012\u0010x\u001a\u00020Q2\n\b\u0002\u0010y\u001a\u0004\u0018\u00010zJ\u000e\u0010{\u001a\u00020Q2\u0006\u0010|\u001a\u00020\u0007J\u0006\u0010}\u001a\u00020QJ\u0006\u0010~\u001a\u00020QJ\f\u0010\u007f\u001a\u00020Q*\u00020*H\u0002J\r\u0010\u0080\u0001\u001a\u00020Q*\u00020*H\u0002J\t\u0010\u0081\u0001\u001a\u00020QH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0016\u0010%\u001a\u0004\u0018\u00010&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0016\u0010)\u001a\u0004\u0018\u00010*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0016\u0010-\u001a\u0004\u0018\u00010.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0016\u00101\u001a\u0004\u0018\u0001028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0016\u00105\u001a\u0004\u0018\u00010&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010(R\u0016\u00107\u001a\u0004\u0018\u00010&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010(R\u0016\u00109\u001a\u0004\u0018\u00010:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<R\u0016\u0010=\u001a\u0004\u0018\u00010>8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0016\u0010A\u001a\u0004\u0018\u00010*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010,R\u0016\u0010C\u001a\u0004\u0018\u00010*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bD\u0010,R\u0016\u0010E\u001a\u0004\u0018\u00010.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u00100R\u0016\u0010G\u001a\u0004\u0018\u00010*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010,R\u000e\u0010S\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010T\u001a\u00020UX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\\\u001a\u0004\u0018\u00010[2\b\u0010Z\u001a\u0004\u0018\u00010[@BX\u0086\u000e¢\u0006\n\n\u0002\u0010_\u001a\u0004\b]\u0010^R\u0010\u0010v\u001a\u0004\u0018\u00010wX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0082\u0001"}, d2 = {"Lcom/cccis/framework/camera/ui/CameraControls;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "ZOOM_LEVEL_KEY", "", "currentFocusState", "Lcom/cccis/framework/camera/core/CameraFocusState;", "EXPOSURE_HIDE_AFTER_SHOWN_DELAY_MS", "", "EXPOSURE_HIDE_AFTER_TOUCH_UP_DELAY_MS", "isTapToFocusEnabled", "", "()Z", "setTapToFocusEnabled", "(Z)V", "delegate", "Lcom/cccis/framework/camera/ui/ICameraControlsDelegate;", "getDelegate", "()Lcom/cccis/framework/camera/ui/ICameraControlsDelegate;", "setDelegate", "(Lcom/cccis/framework/camera/ui/ICameraControlsDelegate;)V", "exposureCompensationDefaultValue", "", "getExposureCompensationDefaultValue", "()I", "setExposureCompensationDefaultValue", "(I)V", "shouldDisplayExposureControlOnTap", "getShouldDisplayExposureControlOnTap", "setShouldDisplayExposureControlOnTap", "binding", "Lcom/cccis/framework/camera/databinding/CameraControlsViewBinding;", "getBinding", "()Lcom/cccis/framework/camera/databinding/CameraControlsViewBinding;", "setBinding", "(Lcom/cccis/framework/camera/databinding/CameraControlsViewBinding;)V", "viewFinder", "Landroid/view/View;", "getViewFinder", "()Landroid/view/View;", "selfieButton", "Landroid/widget/Button;", "getSelfieButton", "()Landroid/widget/Button;", "photoLabelContainer", "Landroid/widget/RelativeLayout;", "getPhotoLabelContainer", "()Landroid/widget/RelativeLayout;", "photoTitleLabel", "Landroid/widget/TextView;", "getPhotoTitleLabel", "()Landroid/widget/TextView;", "shutterAnimationView", "getShutterAnimationView", "focusIndicator", "getFocusIndicator", "exposureCompensationControl", "Landroid/widget/SeekBar;", "getExposureCompensationControl", "()Landroid/widget/SeekBar;", "zoomControl", "Lcom/cccis/framework/camera/ui/ZoomControl;", "getZoomControl", "()Lcom/cccis/framework/camera/ui/ZoomControl;", "flashButton", "getFlashButton", "shutterButton", "getShutterButton", "overlayFlashContainer", "getOverlayFlashContainer", "overlayFlashButton", "getOverlayFlashButton", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", Promotion.ACTION_VIEW, "isExposureValueChanging", "hideExposureRunnable", "Ljava/lang/Runnable;", "initializeExposureCompensation", "initializeTapToFocus", "hideExposureControl", "shouldReset", "value", "", "lastZoomLevel", "getLastZoomLevel", "()Ljava/lang/Float;", "Ljava/lang/Float;", "setDefaultZoomLevel", "zoom", "registerZoomListener", "onViewStateRestored", "onSaveInstanceState", "outState", "onResume", "onPause", "initializeFlashButton", "onFlashButtonPressed", "onOverlayFlashButtonPressed", "initializeShutterButton", "onShutterPressed", "initializeSelfieButton", "onSelfieButtonPressed", "toggleUIControlsVisibility", "visible", "setVisibility", "resetExposure", "setPhotoTitle", LinkHeader.Parameters.Title, "setPhotoTitleVisibility", "originalBounds", "Landroid/graphics/Rect;", "displayFocusIndicator", "bounds", "Landroid/graphics/RectF;", "renderFocusIndicatorVisualState", "focusState", "disableControls", "enableControls", "enableControl", "disableControl", "onDestroyView", "FrameworkCamera"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class CameraControls extends Fragment {
    private CameraControlsViewBinding binding;
    private CameraFocusState currentFocusState;
    private ICameraControlsDelegate delegate;
    private int exposureCompensationDefaultValue;
    private boolean isExposureValueChanging;
    private boolean isTapToFocusEnabled;
    private Float lastZoomLevel;
    private Rect originalBounds;
    private final String ZOOM_LEVEL_KEY = "zoom_level";
    private final long EXPOSURE_HIDE_AFTER_SHOWN_DELAY_MS = Camera2DeviceCloserImpl.CAMERA_CLOSE_TIMEOUT_MS;
    private final long EXPOSURE_HIDE_AFTER_TOUCH_UP_DELAY_MS = 3000;
    private boolean shouldDisplayExposureControlOnTap = true;
    private final Runnable hideExposureRunnable = new Runnable() { // from class: com.cccis.framework.camera.ui.CameraControls$$ExternalSyntheticLambda5
        @Override // java.lang.Runnable
        public final void run() {
            CameraControls.hideExposureControl$default(this.f$0, false, 1, null);
        }
    };

    /* JADX INFO: compiled from: CameraControls.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CameraFocusState.values().length];
            try {
                iArr[CameraFocusState.Focusing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CameraFocusState.Focused.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CameraFocusState.FocusFailed.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: isTapToFocusEnabled, reason: from getter */
    public final boolean getIsTapToFocusEnabled() {
        return this.isTapToFocusEnabled;
    }

    public final void setTapToFocusEnabled(boolean z) {
        this.isTapToFocusEnabled = z;
    }

    public ICameraControlsDelegate getDelegate() {
        return this.delegate;
    }

    public void setDelegate(ICameraControlsDelegate iCameraControlsDelegate) {
        this.delegate = iCameraControlsDelegate;
    }

    public final int getExposureCompensationDefaultValue() {
        return this.exposureCompensationDefaultValue;
    }

    public final void setExposureCompensationDefaultValue(int i) {
        this.exposureCompensationDefaultValue = i;
    }

    public final boolean getShouldDisplayExposureControlOnTap() {
        return this.shouldDisplayExposureControlOnTap;
    }

    public final void setShouldDisplayExposureControlOnTap(boolean z) {
        this.shouldDisplayExposureControlOnTap = z;
    }

    protected final CameraControlsViewBinding getBinding() {
        return this.binding;
    }

    protected final void setBinding(CameraControlsViewBinding cameraControlsViewBinding) {
        this.binding = cameraControlsViewBinding;
    }

    public View getViewFinder() {
        CameraControlsViewBinding cameraControlsViewBinding = this.binding;
        if (cameraControlsViewBinding != null) {
            return cameraControlsViewBinding.viewFinder;
        }
        return null;
    }

    public Button getSelfieButton() {
        CameraControlsViewBinding cameraControlsViewBinding = this.binding;
        if (cameraControlsViewBinding != null) {
            return cameraControlsViewBinding.selfieButton;
        }
        return null;
    }

    public RelativeLayout getPhotoLabelContainer() {
        CameraControlsViewBinding cameraControlsViewBinding = this.binding;
        if (cameraControlsViewBinding != null) {
            return cameraControlsViewBinding.photoLabelContainer;
        }
        return null;
    }

    public TextView getPhotoTitleLabel() {
        CameraControlsViewBinding cameraControlsViewBinding = this.binding;
        if (cameraControlsViewBinding != null) {
            return cameraControlsViewBinding.photoTitleLabel;
        }
        return null;
    }

    public View getShutterAnimationView() {
        CameraControlsViewBinding cameraControlsViewBinding = this.binding;
        if (cameraControlsViewBinding != null) {
            return cameraControlsViewBinding.shutterAnimationView;
        }
        return null;
    }

    public View getFocusIndicator() {
        CameraControlsViewBinding cameraControlsViewBinding = this.binding;
        if (cameraControlsViewBinding != null) {
            return cameraControlsViewBinding.focusIndicator;
        }
        return null;
    }

    public SeekBar getExposureCompensationControl() {
        CameraControlsViewBinding cameraControlsViewBinding = this.binding;
        if (cameraControlsViewBinding != null) {
            return cameraControlsViewBinding.exposureCompensationControl;
        }
        return null;
    }

    public ZoomControl getZoomControl() {
        CameraControlsViewBinding cameraControlsViewBinding = this.binding;
        if (cameraControlsViewBinding != null) {
            return cameraControlsViewBinding.zoomControl;
        }
        return null;
    }

    public Button getFlashButton() {
        CameraControlsViewBinding cameraControlsViewBinding = this.binding;
        if (cameraControlsViewBinding != null) {
            return cameraControlsViewBinding.flashButton;
        }
        return null;
    }

    public Button getShutterButton() {
        CameraControlsViewBinding cameraControlsViewBinding = this.binding;
        if (cameraControlsViewBinding != null) {
            return cameraControlsViewBinding.shutterButton;
        }
        return null;
    }

    public RelativeLayout getOverlayFlashContainer() {
        CameraControlsViewBinding cameraControlsViewBinding = this.binding;
        if (cameraControlsViewBinding != null) {
            return cameraControlsViewBinding.overlayFlashButtonContainer;
        }
        return null;
    }

    public Button getOverlayFlashButton() {
        CameraControlsViewBinding cameraControlsViewBinding = this.binding;
        if (cameraControlsViewBinding != null) {
            return cameraControlsViewBinding.overlayFlashButton;
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.camera_controls_view, container, false);
        this.binding = CameraControlsViewBinding.bind(viewInflate);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "also(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initializeFlashButton();
        initializeShutterButton();
        initializeSelfieButton();
        initializeTapToFocus();
        initializeExposureCompensation();
    }

    private final void initializeExposureCompensation() {
        SeekBar exposureCompensationControl = getExposureCompensationControl();
        if (exposureCompensationControl != null) {
            exposureCompensationControl.setVisibility(4);
        }
        SeekBar exposureCompensationControl2 = getExposureCompensationControl();
        if (exposureCompensationControl2 != null) {
            exposureCompensationControl2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.cccis.framework.camera.ui.CameraControls.initializeExposureCompensation.1
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    ICameraControlsDelegate delegate = CameraControls.this.getDelegate();
                    if (delegate != null) {
                        delegate.onExposureCompensationChanged(progress);
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar) {
                    CameraControls.this.isExposureValueChanging = true;
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar) {
                    CameraControls.this.isExposureValueChanging = false;
                    SeekBar exposureCompensationControl3 = CameraControls.this.getExposureCompensationControl();
                    if (exposureCompensationControl3 != null) {
                        exposureCompensationControl3.removeCallbacks(CameraControls.this.hideExposureRunnable);
                    }
                    SeekBar exposureCompensationControl4 = CameraControls.this.getExposureCompensationControl();
                    if (exposureCompensationControl4 != null) {
                        exposureCompensationControl4.postDelayed(CameraControls.this.hideExposureRunnable, CameraControls.this.EXPOSURE_HIDE_AFTER_TOUCH_UP_DELAY_MS);
                    }
                }
            });
        }
    }

    private final void initializeTapToFocus() {
        final View viewFinder = getViewFinder();
        final View focusIndicator = getFocusIndicator();
        if (viewFinder == null || focusIndicator == null) {
            return;
        }
        viewFinder.setOnTouchListener(new View.OnTouchListener() { // from class: com.cccis.framework.camera.ui.CameraControls$$ExternalSyntheticLambda4
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return CameraControls.initializeTapToFocus$lambda$0$0(this.f$0, viewFinder, focusIndicator, view, motionEvent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean initializeTapToFocus$lambda$0$0(CameraControls cameraControls, View view, View view2, View view3, MotionEvent motionEvent) {
        SeekBar exposureCompensationControl;
        float right;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (cameraControls.shouldDisplayExposureControlOnTap) {
                SeekBar exposureCompensationControl2 = cameraControls.getExposureCompensationControl();
                if (exposureCompensationControl2 != null) {
                    exposureCompensationControl2.removeCallbacks(cameraControls.hideExposureRunnable);
                }
                SeekBar exposureCompensationControl3 = cameraControls.getExposureCompensationControl();
                if (exposureCompensationControl3 != null) {
                    exposureCompensationControl3.postDelayed(cameraControls.hideExposureRunnable, cameraControls.EXPOSURE_HIDE_AFTER_SHOWN_DELAY_MS);
                }
            }
            return true;
        }
        if (actionMasked != 1) {
            return false;
        }
        if (cameraControls.isTapToFocusEnabled) {
            PointF pointF = new PointF(motionEvent.getX() - view.getX(), motionEvent.getY() - view.getY());
            float bottom = 0.0f;
            if (pointF.x - (view2.getWidth() / 2) < 0.0f) {
                right = 0.0f;
            } else {
                right = pointF.x + ((float) view2.getWidth()) > ((float) view.getRight()) ? view.getRight() - view2.getWidth() : pointF.x - (view2.getWidth() / 2);
            }
            if (pointF.y - (view2.getHeight() / 2) >= 0.0f) {
                bottom = pointF.y + ((float) view2.getHeight()) > ((float) view.getBottom()) ? view.getBottom() - view2.getHeight() : pointF.y - (view2.getHeight() / 2);
            }
            cameraControls.displayFocusIndicator(new RectF(right, bottom, view2.getWidth() + right, view2.getHeight() + bottom));
            ICameraControlsDelegate delegate = cameraControls.getDelegate();
            if (delegate != null) {
                delegate.onFocalPointChanged(new PointF(motionEvent.getX(), motionEvent.getY()));
            }
            cameraControls.resetExposure();
        }
        if (cameraControls.shouldDisplayExposureControlOnTap && (exposureCompensationControl = cameraControls.getExposureCompensationControl()) != null) {
            exposureCompensationControl.setVisibility(0);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void hideExposureControl$default(CameraControls cameraControls, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: hideExposureControl");
        }
        if ((i & 1) != 0) {
            z = false;
        }
        cameraControls.hideExposureControl(z);
    }

    private final void hideExposureControl(boolean shouldReset) {
        SeekBar exposureCompensationControl;
        if (!this.isExposureValueChanging && (exposureCompensationControl = getExposureCompensationControl()) != null) {
            exposureCompensationControl.setVisibility(4);
        }
        if (shouldReset) {
            resetExposure();
        }
    }

    public final Float getLastZoomLevel() {
        return this.lastZoomLevel;
    }

    public final void setDefaultZoomLevel(float zoom) {
        this.lastZoomLevel = Float.valueOf(zoom);
    }

    public final void registerZoomListener() {
        ZoomControl zoomControl = getZoomControl();
        if (zoomControl != null) {
            zoomControl.setZoomListener(new IZoomListener() { // from class: com.cccis.framework.camera.ui.CameraControls.registerZoomListener.1
                @Override // com.cccis.framework.camera.ui.IZoomListener
                public String onZoomChanged(float zoomLevel) {
                    if (!Intrinsics.areEqual(CameraControls.this.getLastZoomLevel(), zoomLevel)) {
                        CameraControls.this.lastZoomLevel = Float.valueOf(zoomLevel);
                        ICameraControlsDelegate delegate = CameraControls.this.getDelegate();
                        if (delegate != null) {
                            return delegate.onZoomLevelChanged(zoomLevel);
                        }
                    }
                    return null;
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle savedInstanceState) {
        super.onViewStateRestored(savedInstanceState);
        this.lastZoomLevel = savedInstanceState != null ? Float.valueOf(savedInstanceState.getFloat(this.ZOOM_LEVEL_KEY)) : null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        Float f = this.lastZoomLevel;
        if (f != null) {
            outState.putFloat(this.ZOOM_LEVEL_KEY, f.floatValue());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Float f = this.lastZoomLevel;
        if (f != null) {
            float fFloatValue = f.floatValue();
            ICameraControlsDelegate delegate = getDelegate();
            if (delegate != null) {
                delegate.onZoomLevelChanged(fFloatValue);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        ICameraControlsDelegate delegate = getDelegate();
        if (delegate != null) {
            delegate.onResetZoom();
        }
        super.onPause();
    }

    private final void initializeFlashButton() {
        Button flashButton = getFlashButton();
        if (flashButton != null) {
            flashButton.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.framework.camera.ui.CameraControls$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.onFlashButtonPressed();
                }
            });
        }
        Button overlayFlashButton = getOverlayFlashButton();
        if (overlayFlashButton != null) {
            overlayFlashButton.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.framework.camera.ui.CameraControls$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.onOverlayFlashButtonPressed();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFlashButtonPressed() {
        Button flashButton = getFlashButton();
        if (flashButton != null) {
            flashButton.setSelected(!flashButton.isSelected());
            FlashMode flashMode = flashButton.isSelected() ? FlashMode.Torch : FlashMode.Auto;
            ICameraControlsDelegate delegate = getDelegate();
            if (delegate != null) {
                delegate.onFlashModeChanged(flashMode);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOverlayFlashButtonPressed() {
        Button overlayFlashButton = getOverlayFlashButton();
        if (overlayFlashButton != null) {
            overlayFlashButton.setSelected(!overlayFlashButton.isSelected());
            FlashMode flashMode = overlayFlashButton.isSelected() ? FlashMode.Torch : FlashMode.Auto;
            ICameraControlsDelegate delegate = getDelegate();
            if (delegate != null) {
                delegate.onFlashModeChanged(flashMode);
            }
        }
    }

    private final void initializeShutterButton() {
        Button shutterButton = getShutterButton();
        if (shutterButton != null) {
            shutterButton.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.framework.camera.ui.CameraControls$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.onShutterPressed();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onShutterPressed() {
        ICameraControlsDelegate delegate = getDelegate();
        if (delegate != null) {
            delegate.onShutterReleased();
        }
    }

    private final void initializeSelfieButton() {
        final Button selfieButton = getSelfieButton();
        if (selfieButton != null) {
            selfieButton.setOnClickListener(new View.OnClickListener() { // from class: com.cccis.framework.camera.ui.CameraControls$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CameraControls.initializeSelfieButton$lambda$0$0(selfieButton, this, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initializeSelfieButton$lambda$0$0(Button button, CameraControls cameraControls, View view) {
        if (button.isEnabled()) {
            cameraControls.onSelfieButtonPressed();
        }
    }

    private final void onSelfieButtonPressed() {
        ICameraControlsDelegate delegate = getDelegate();
        if (delegate != null) {
            delegate.onSwitchFrontOrBackCamera();
        }
    }

    public void toggleUIControlsVisibility(boolean visible) {
        setVisibility(getZoomControl(), visible);
        setVisibility(getFlashButton(), visible);
        setVisibility(getFocusIndicator(), visible);
        setVisibility(getShutterButton(), visible);
        setVisibility(getPhotoLabelContainer(), visible);
        setVisibility(getExposureCompensationControl(), visible);
    }

    protected final void setVisibility(View view, boolean visible) {
        if (view != null) {
            view.setVisibility(visible ? 0 : 4);
        }
    }

    public final void resetExposure() {
        SeekBar exposureCompensationControl = getExposureCompensationControl();
        if (exposureCompensationControl != null) {
            exposureCompensationControl.setProgress(this.exposureCompensationDefaultValue);
        }
    }

    public final void setPhotoTitle(String title) {
        String str = title;
        if (str != null && !StringsKt.isBlank(str)) {
            TextView photoTitleLabel = getPhotoTitleLabel();
            if (photoTitleLabel != null) {
                photoTitleLabel.setText(str);
            }
            setPhotoTitleVisibility(true);
            return;
        }
        TextView photoTitleLabel2 = getPhotoTitleLabel();
        if (photoTitleLabel2 != null) {
            photoTitleLabel2.setText((CharSequence) null);
        }
        setPhotoTitleVisibility(false);
    }

    public final void setPhotoTitleVisibility(boolean visible) {
        if (!visible) {
            RelativeLayout photoLabelContainer = getPhotoLabelContainer();
            if (photoLabelContainer != null) {
                photoLabelContainer.setVisibility(4);
                return;
            }
            return;
        }
        RelativeLayout photoLabelContainer2 = getPhotoLabelContainer();
        if (photoLabelContainer2 != null) {
            photoLabelContainer2.setVisibility(0);
        }
    }

    public static /* synthetic */ void displayFocusIndicator$default(CameraControls cameraControls, RectF rectF, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: displayFocusIndicator");
        }
        if ((i & 1) != 0) {
            rectF = null;
        }
        cameraControls.displayFocusIndicator(rectF);
    }

    public final void displayFocusIndicator(RectF bounds) {
        Rect rect;
        View focusIndicator = getFocusIndicator();
        if (focusIndicator != null) {
            if (bounds == null && (rect = this.originalBounds) != null) {
                Intrinsics.checkNotNull(rect);
                focusIndicator.setX(rect.left);
                Rect rect2 = this.originalBounds;
                Intrinsics.checkNotNull(rect2);
                focusIndicator.setY(rect2.top);
                return;
            }
            if (bounds != null) {
                float f = bounds.left;
                float f2 = bounds.top;
                if (this.originalBounds == null) {
                    this.originalBounds = ViewUtil.getViewBounds(focusIndicator);
                }
                focusIndicator.animate().x(f).y(f2).start();
            }
        }
    }

    public final void renderFocusIndicatorVisualState(CameraFocusState focusState) {
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        View focusIndicator = getFocusIndicator();
        if (focusIndicator == null || this.currentFocusState == focusState) {
            return;
        }
        this.currentFocusState = focusState;
        int i = WhenMappings.$EnumSwitchMapping$0[focusState.ordinal()];
        if (i == 1) {
            focusIndicator.setEnabled(true);
            focusIndicator.setSelected(false);
        } else if (i == 2) {
            focusIndicator.setEnabled(true);
            focusIndicator.setSelected(true);
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            focusIndicator.setEnabled(false);
            focusIndicator.setSelected(false);
        }
    }

    public final void disableControls() {
        Button flashButton = getFlashButton();
        if (flashButton != null) {
            disableControl(flashButton);
        }
        Button shutterButton = getShutterButton();
        if (shutterButton != null) {
            disableControl(shutterButton);
        }
        Button selfieButton = getSelfieButton();
        if (selfieButton != null) {
            disableControl(selfieButton);
        }
        Button overlayFlashButton = getOverlayFlashButton();
        if (overlayFlashButton != null) {
            disableControl(overlayFlashButton);
        }
    }

    public final void enableControls() {
        Button flashButton = getFlashButton();
        if (flashButton != null) {
            enableControl(flashButton);
        }
        Button shutterButton = getShutterButton();
        if (shutterButton != null) {
            enableControl(shutterButton);
        }
        Button selfieButton = getSelfieButton();
        if (selfieButton != null) {
            enableControl(selfieButton);
        }
        Button overlayFlashButton = getOverlayFlashButton();
        if (overlayFlashButton != null) {
            enableControl(overlayFlashButton);
        }
    }

    private final void enableControl(Button button) {
        button.setEnabled(true);
        button.setClickable(true);
    }

    private final void disableControl(Button button) {
        button.setEnabled(false);
        button.setClickable(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }
}
