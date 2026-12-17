package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.camera.ui.ZoomControl;
import com.cccis.framework.ui.widget.SeekBarRotator;

/* JADX INFO: loaded from: classes6.dex */
public final class RfCameraControlsViewBinding implements ViewBinding {
    public final SeekBar exposureCompensationControl;
    public final Button flashButton;
    public final View focusIndicator;
    public final FrameLayout footerView;
    public final ComposeView overlayComposeView;
    public final Button overlayFlashButton;
    public final RelativeLayout overlayFlashButtonContainer;
    public final RelativeLayout photoLabelContainer;
    public final ImageView photoLabelHelp;
    public final TextView photoTitleLabel;
    private final ConstraintLayout rootView;
    public final Button selfieButton;
    public final View shutterAnimationView;
    public final Button shutterButton;
    public final View viewFinder;
    public final ZoomControl zoomControl;
    public final SeekBarRotator zoomControlRotator;

    private RfCameraControlsViewBinding(ConstraintLayout constraintLayout, SeekBar seekBar, Button button, View view, FrameLayout frameLayout, ComposeView composeView, Button button2, RelativeLayout relativeLayout, RelativeLayout relativeLayout2, ImageView imageView, TextView textView, Button button3, View view2, Button button4, View view3, ZoomControl zoomControl, SeekBarRotator seekBarRotator) {
        this.rootView = constraintLayout;
        this.exposureCompensationControl = seekBar;
        this.flashButton = button;
        this.focusIndicator = view;
        this.footerView = frameLayout;
        this.overlayComposeView = composeView;
        this.overlayFlashButton = button2;
        this.overlayFlashButtonContainer = relativeLayout;
        this.photoLabelContainer = relativeLayout2;
        this.photoLabelHelp = imageView;
        this.photoTitleLabel = textView;
        this.selfieButton = button3;
        this.shutterAnimationView = view2;
        this.shutterButton = button4;
        this.viewFinder = view3;
        this.zoomControl = zoomControl;
        this.zoomControlRotator = seekBarRotator;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static RfCameraControlsViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static RfCameraControlsViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.rf_camera_controls_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static RfCameraControlsViewBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        int i = R.id.exposureCompensationControl;
        SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i);
        if (seekBar != null) {
            i = R.id.flashButton;
            Button button = (Button) ViewBindings.findChildViewById(view, i);
            if (button != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.focusIndicator))) != null) {
                i = R.id.footerView;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.overlayComposeView;
                    ComposeView composeView = (ComposeView) ViewBindings.findChildViewById(view, i);
                    if (composeView != null) {
                        i = R.id.overlayFlashButton;
                        Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                        if (button2 != null) {
                            i = R.id.overlayFlashButtonContainer;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                            if (relativeLayout != null) {
                                i = R.id.photoLabelContainer;
                                RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                if (relativeLayout2 != null) {
                                    i = R.id.photoLabelHelp;
                                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                    if (imageView != null) {
                                        i = R.id.photoTitleLabel;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView != null) {
                                            i = R.id.selfieButton;
                                            Button button3 = (Button) ViewBindings.findChildViewById(view, i);
                                            if (button3 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.shutterAnimationView))) != null) {
                                                i = R.id.shutterButton;
                                                Button button4 = (Button) ViewBindings.findChildViewById(view, i);
                                                if (button4 != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.viewFinder))) != null) {
                                                    i = R.id.zoomControl;
                                                    ZoomControl zoomControl = (ZoomControl) ViewBindings.findChildViewById(view, i);
                                                    if (zoomControl != null) {
                                                        i = R.id.zoomControlRotator;
                                                        SeekBarRotator seekBarRotator = (SeekBarRotator) ViewBindings.findChildViewById(view, i);
                                                        if (seekBarRotator != null) {
                                                            return new RfCameraControlsViewBinding((ConstraintLayout) view, seekBar, button, viewFindChildViewById, frameLayout, composeView, button2, relativeLayout, relativeLayout2, imageView, textView, button3, viewFindChildViewById2, button4, viewFindChildViewById3, zoomControl, seekBarRotator);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
