package com.cccis.cccone.app.ui.views.alerts.error;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cccis.cccone.databinding.ErrorAlertViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public class ErrorAlertView extends LinearLayout {
    private ErrorAlertViewBinding binding;

    public ErrorAlertView(Context context) {
        super(context);
        init(null, 0);
    }

    public ErrorAlertView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet, 0);
    }

    public ErrorAlertView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet, i);
    }

    private void init(AttributeSet attributeSet, int i) {
        this.binding = ErrorAlertViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }

    public TextView getTitleTextView() {
        return this.binding.alertTitle;
    }

    public TextView getSubTitleTextView() {
        return this.binding.alertSubTitle;
    }

    public ImageView getDropDownImage() {
        return this.binding.dropDownImage;
    }

    public FrameLayout getLoadingImageContainer() {
        return this.binding.loadingImageContainer;
    }

    public ImageView getImageView() {
        return this.binding.imageView;
    }
}
