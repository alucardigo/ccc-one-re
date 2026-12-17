package com.cccis.cccone.views.workFile.areas.checklistTab.sopItemDetail.dashLights;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.AbsListView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.cccis.cccone.databinding.WorkFileChecklistSopitemDetailDashlightItemViewBinding;
import com.cccis.framework.ui.R;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;

/* JADX INFO: loaded from: classes7.dex */
public class DashLightItemView extends ConstraintLayout implements PropertyChangeListener {
    private DashLightViewModel _viewModel;
    private WorkFileChecklistSopitemDetailDashlightItemViewBinding binding;

    public DashLightItemView(Context context) {
        super(context);
        init(null, 0);
    }

    public DashLightItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet, 0);
    }

    public DashLightItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet, i);
    }

    public void setViewModel(DashLightViewModel dashLightViewModel) {
        this._viewModel = dashLightViewModel;
        this.binding.imageView.setImageDrawable(DashLightImageUtil.getImageDrawable(getContext(), dashLightViewModel.getDashLight()));
        this.binding.textView.setText(dashLightViewModel.name);
        dashLightViewModel.removePropertyChangedListener(this);
        dashLightViewModel.addPropertyChangedListener(this);
        applyStyle();
    }

    private void init(AttributeSet attributeSet, int i) {
        this.binding = WorkFileChecklistSopitemDetailDashlightItemViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }

    @Override // java.beans.PropertyChangeListener
    public void propertyChange(PropertyChangeEvent propertyChangeEvent) {
        if (propertyChangeEvent.getPropertyName().equalsIgnoreCase("isSelected")) {
            applyStyle();
        }
    }

    private void applyStyle() {
        if (this._viewModel.isSelected()) {
            setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.red_selected, null));
            this.binding.textView.setTextColor(-1);
            this.binding.imageView.setColorFilter(-1);
        } else {
            setBackground(ResourcesCompat.getDrawable(getResources(), R.drawable.gray_normal, null));
            this.binding.textView.setTextColor(ContextCompat.getColor(getContext(), com.cccis.cccone.R.color.primaryText));
            this.binding.imageView.setColorFilter(ContextCompat.getColor(getContext(), com.cccis.cccone.R.color.midGrey));
        }
        setLayoutParams(new AbsListView.LayoutParams(-2, -2));
    }
}
