package com.cccis.cccone.app.ui.views.alerts.loading;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cccis.cccone.databinding.LoadingViewBinding;
import com.cccis.framework.core.android.tools.ColorResCache;
import com.cccis.framework.ui.LoadingCloudView;

/* JADX INFO: loaded from: classes6.dex */
public class LoadingView extends LinearLayout {
    private static final int TOP_PADDING_BELOW_INSET_DP = 10;
    private LoadingViewBinding binding;

    public LoadingCloudView getLoadingCloudView() {
        return this.binding.loadingCloudView;
    }

    public FrameLayout getLoadingCloudViewContainer() {
        return this.binding.loadingCloudViewContainer;
    }

    public TextView getAlertTitle() {
        return this.binding.alertTitle;
    }

    public LoadingView(Context context) {
        super(context);
        init(context);
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public LoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    private void init(Context context) {
        this.binding = LoadingViewBinding.inflate(LayoutInflater.from(context), this, true);
        if (Build.VERSION.SDK_INT >= 35) {
            applyTopInsetPadding();
        }
    }

    private void applyTopInsetPadding() {
        final int iRound = Math.round(getResources().getDisplayMetrics().density * 10.0f);
        this.binding.getRoot().setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.cccis.cccone.app.ui.views.alerts.loading.LoadingView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                return LoadingView.lambda$applyTopInsetPadding$0(iRound, view, windowInsets);
            }
        });
    }

    static /* synthetic */ WindowInsets lambda$applyTopInsetPadding$0(int i, View view, WindowInsets windowInsets) {
        view.setPadding(view.getPaddingLeft(), Math.max(windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.systemBars()).top, windowInsets.getInsets(WindowInsets.Type.displayCutout()).top) + i, view.getPaddingRight(), view.getPaddingBottom());
        return windowInsets;
    }

    public void setTitle(String str) {
        this.binding.alertTitle.setText(str);
    }

    public void setMessage(String str) {
        if (str == null || str.isEmpty()) {
            this.binding.alertMessage.setVisibility(8);
        } else {
            this.binding.alertMessage.setText(str);
            this.binding.alertMessage.setVisibility(0);
        }
    }

    public void setLoadingCloudView(int i, int i2) {
        LoadingCloudView loadingCloudView = this.binding.loadingCloudView;
        loadingCloudView.setLoadingCirclesColor(ColorResCache.getOrResolve(getContext(), i));
        loadingCloudView.getCloudImage().setColorFilter(ColorResCache.getOrResolve(getContext(), i2));
    }
}
