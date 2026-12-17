package com.cccis.cccone.views.workFile;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.WorkfileLoadingViewBinding;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.ui.CloudImageView;
import com.cccis.framework.ui.LoadingCloudStyle;
import com.cccis.framework.ui.LoadingCloudView;
import com.cccis.framework.ui.widget.CCCImageView;

/* JADX INFO: loaded from: classes7.dex */
public class WorkfileLoadingView extends LinearLayout {
    private WorkfileLoadingViewBinding binding;
    public final LoadingCloudView loadingCloudView;

    public WorkfileLoadingView(Context context) {
        super(context);
        this.loadingCloudView = init(context);
    }

    public WorkfileLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.loadingCloudView = init(context);
    }

    public WorkfileLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.loadingCloudView = init(context);
    }

    private LoadingCloudView init(Context context) {
        this.binding = WorkfileLoadingViewBinding.inflate(LayoutInflater.from(context), this, true);
        LoadingCloudView loadingCloudView = new LoadingCloudView(context, null, 0, LoadingCloudStyle.Outlined);
        loadingCloudView.getCloudImage().setImageTintList(ColorResCache.getColorStateList(context, R.color.primaryBlue));
        loadingCloudView.setLoadingCirclesColor(ColorResCache.getOrResolve(context, R.color.primaryBlue));
        this.binding.loadingImageContainer.addView(loadingCloudView);
        this.binding.loadingImageContainer.setVisibility(0);
        this.binding.imageView.setVisibility(8);
        this.binding.workfilePrimaryImage.setErrorIconDrawableRes(com.cccis.framework.ui.R.drawable.camera_error_centered);
        this.binding.workfilePrimaryImage.setErrorBackgroundColorRes(R.color.primaryBg);
        return loadingCloudView;
    }

    public CloudImageView getWorkfilePrimaryImage() {
        return this.binding.workfilePrimaryImage;
    }

    public TextView getVehicleOwnerNameTextView() {
        return this.binding.vehicleOwnerName;
    }

    public TextView getVehicleDetailsTextView() {
        return this.binding.vehicleDetails;
    }

    public TextView getJobNumberTextView() {
        return this.binding.jobNumber;
    }

    public FrameLayout getLoadingImageContainer() {
        return this.binding.loadingImageContainer;
    }

    public CCCImageView getImageView() {
        return this.binding.imageView;
    }
}
