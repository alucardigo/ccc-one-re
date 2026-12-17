package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.framework.camera.ui.ZoomControl;

/* JADX INFO: loaded from: classes6.dex */
public final class FastPhotoCameraControlsViewBinding implements ViewBinding {
    public final SeekBar exposureCompensationControl;
    public final Button flashButton;
    public final View focusIndicator;
    public final FrameLayout footerView;
    public final ImageButton imageButtonArrowLeft;
    public final ImageButton imageButtonArrowRight;
    public final ImageButton imageButtonWalkingLeft;
    public final ImageButton imageButtonWalkingRight;
    public final LinearLayout pagingLeftContainer;
    public final LinearLayout pagingRightContainer;
    public final RelativeLayout photoLabelContainer;
    public final TextView photoTitleLabel;
    public final Button retakeButton;
    private final ConstraintLayout rootView;
    public final Button selfieButton;
    public final View shutterAnimationView;
    public final Button shutterButton;
    public final FrameLayout shutterButtonContainer;
    public final View viewFinder;
    public final ZoomControl zoomControl;

    private FastPhotoCameraControlsViewBinding(ConstraintLayout constraintLayout, SeekBar seekBar, Button button, View view, FrameLayout frameLayout, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, ImageButton imageButton4, LinearLayout linearLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout, TextView textView, Button button2, Button button3, View view2, Button button4, FrameLayout frameLayout2, View view3, ZoomControl zoomControl) {
        this.rootView = constraintLayout;
        this.exposureCompensationControl = seekBar;
        this.flashButton = button;
        this.focusIndicator = view;
        this.footerView = frameLayout;
        this.imageButtonArrowLeft = imageButton;
        this.imageButtonArrowRight = imageButton2;
        this.imageButtonWalkingLeft = imageButton3;
        this.imageButtonWalkingRight = imageButton4;
        this.pagingLeftContainer = linearLayout;
        this.pagingRightContainer = linearLayout2;
        this.photoLabelContainer = relativeLayout;
        this.photoTitleLabel = textView;
        this.retakeButton = button2;
        this.selfieButton = button3;
        this.shutterAnimationView = view2;
        this.shutterButton = button4;
        this.shutterButtonContainer = frameLayout2;
        this.viewFinder = view3;
        this.zoomControl = zoomControl;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FastPhotoCameraControlsViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static FastPhotoCameraControlsViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.fast_photo_camera_controls_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static FastPhotoCameraControlsViewBinding bind(View view) {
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
                    i = R.id.imageButtonArrowLeft;
                    ImageButton imageButton = (ImageButton) ViewBindings.findChildViewById(view, i);
                    if (imageButton != null) {
                        i = R.id.imageButtonArrowRight;
                        ImageButton imageButton2 = (ImageButton) ViewBindings.findChildViewById(view, i);
                        if (imageButton2 != null) {
                            i = R.id.imageButtonWalkingLeft;
                            ImageButton imageButton3 = (ImageButton) ViewBindings.findChildViewById(view, i);
                            if (imageButton3 != null) {
                                i = R.id.imageButtonWalkingRight;
                                ImageButton imageButton4 = (ImageButton) ViewBindings.findChildViewById(view, i);
                                if (imageButton4 != null) {
                                    i = R.id.pagingLeftContainer;
                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                    if (linearLayout != null) {
                                        i = R.id.pagingRightContainer;
                                        LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.photoLabelContainer;
                                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                            if (relativeLayout != null) {
                                                i = R.id.photoTitleLabel;
                                                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView != null) {
                                                    i = R.id.retakeButton;
                                                    Button button2 = (Button) ViewBindings.findChildViewById(view, i);
                                                    if (button2 != null) {
                                                        i = R.id.selfieButton;
                                                        Button button3 = (Button) ViewBindings.findChildViewById(view, i);
                                                        if (button3 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.shutterAnimationView))) != null) {
                                                            i = R.id.shutterButton;
                                                            Button button4 = (Button) ViewBindings.findChildViewById(view, i);
                                                            if (button4 != null) {
                                                                i = R.id.shutterButtonContainer;
                                                                FrameLayout frameLayout2 = (FrameLayout) ViewBindings.findChildViewById(view, i);
                                                                if (frameLayout2 != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.viewFinder))) != null) {
                                                                    i = R.id.zoomControl;
                                                                    ZoomControl zoomControl = (ZoomControl) ViewBindings.findChildViewById(view, i);
                                                                    if (zoomControl != null) {
                                                                        return new FastPhotoCameraControlsViewBinding((ConstraintLayout) view, seekBar, button, viewFindChildViewById, frameLayout, imageButton, imageButton2, imageButton3, imageButton4, linearLayout, linearLayout2, relativeLayout, textView, button2, button3, viewFindChildViewById2, button4, frameLayout2, viewFindChildViewById3, zoomControl);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
