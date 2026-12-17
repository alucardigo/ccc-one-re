package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.cccone.views.vinScan.VinScanGuidelineView;
import com.cccis.cccone.views.vinScan.vinCapture.CaptureView;
import com.cccis.framework.camera.ui.ZoomControl;
import com.cccis.framework.ui.widget.SeekBarRotator;

/* JADX INFO: loaded from: classes6.dex */
public final class VinScannerViewBinding implements ViewBinding {
    public final CaptureView captureView;
    public final ImageView previewImage;
    private final ConstraintLayout rootView;
    public final SwitchCompat switch1;
    public final VinScanGuidelineView vinScanGuidelineView;
    public final ZoomControl zoomControl;
    public final SeekBarRotator zoomControlRotator;

    private VinScannerViewBinding(ConstraintLayout constraintLayout, CaptureView captureView, ImageView imageView, SwitchCompat switchCompat, VinScanGuidelineView vinScanGuidelineView, ZoomControl zoomControl, SeekBarRotator seekBarRotator) {
        this.rootView = constraintLayout;
        this.captureView = captureView;
        this.previewImage = imageView;
        this.switch1 = switchCompat;
        this.vinScanGuidelineView = vinScanGuidelineView;
        this.zoomControl = zoomControl;
        this.zoomControlRotator = seekBarRotator;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static VinScannerViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static VinScannerViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.vin_scanner_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static VinScannerViewBinding bind(View view) {
        int i = R.id.captureView;
        CaptureView captureView = (CaptureView) ViewBindings.findChildViewById(view, i);
        if (captureView != null) {
            i = R.id.previewImage;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.switch1;
                SwitchCompat switchCompat = (SwitchCompat) ViewBindings.findChildViewById(view, i);
                if (switchCompat != null) {
                    i = R.id.vinScanGuidelineView;
                    VinScanGuidelineView vinScanGuidelineView = (VinScanGuidelineView) ViewBindings.findChildViewById(view, i);
                    if (vinScanGuidelineView != null) {
                        i = R.id.zoomControl;
                        ZoomControl zoomControl = (ZoomControl) ViewBindings.findChildViewById(view, i);
                        if (zoomControl != null) {
                            i = R.id.zoomControlRotator;
                            SeekBarRotator seekBarRotator = (SeekBarRotator) ViewBindings.findChildViewById(view, i);
                            if (seekBarRotator != null) {
                                return new VinScannerViewBinding((ConstraintLayout) view, captureView, imageView, switchCompat, vinScanGuidelineView, zoomControl, seekBarRotator);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
