package com.cccis.cccone.views.navigationHub.location_search;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.cccis.cccone.R;
import com.cccis.cccone.databinding.LocationSearchItemBinding;

/* JADX INFO: loaded from: classes6.dex */
public class LocationSearchItemView extends LinearLayout {
    protected static final int DEFAULT_BG_COLOR_REF = 17170443;
    protected static final int SELECTED_TEXT_COLOR_REF = 17170443;
    private LocationSearchItemBinding binding;
    protected static final int SELECTED_BG_COLOR_REF = R.color.primaryBlue;
    protected static final int DEFAULT_TEXT_COLOR_REF = R.color.primaryText;
    static int defaultBgColor = -1;
    static int selectedBgColor = -1;
    static int defaultTextColor = -1;
    static int selectedTextColor = -1;

    public LocationSearchItemView(Context context) {
        super(context);
        init();
    }

    public LocationSearchItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public LocationSearchItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    public LocationSearchItemView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init();
    }

    public void init() {
        this.binding = LocationSearchItemBinding.inflate(LayoutInflater.from(getContext()), this, true);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        Context context = getContext();
        defaultBgColor = ContextCompat.getColor(context, android.R.color.white);
        selectedBgColor = ContextCompat.getColor(context, SELECTED_BG_COLOR_REF);
        defaultTextColor = ContextCompat.getColor(context, DEFAULT_TEXT_COLOR_REF);
        selectedTextColor = ContextCompat.getColor(context, android.R.color.white);
        setBackgroundColor(defaultBgColor);
        this.binding.locationSearchItemLabel.setTextColor(defaultTextColor);
    }

    public void setTextLabel(String str) {
        this.binding.locationSearchItemLabel.setText(str);
        this.binding.locationSearchItemLabel.forceLayout();
        this.binding.locationSearchItemLabel.invalidate();
        invalidate();
    }

    @Override // android.view.View
    public void setSelected(boolean z) {
        if (z) {
            setBackgroundColor(selectedBgColor);
            this.binding.locationSearchItemLabel.setTextColor(selectedTextColor);
        } else {
            setBackgroundColor(defaultBgColor);
            this.binding.locationSearchItemLabel.setTextColor(defaultTextColor);
        }
        super.setSelected(z);
    }

    public boolean isCurrentlySelected() {
        return this.binding.locationSearchItemLabel.getCurrentTextColor() == ContextCompat.getColor(getContext(), android.R.color.white);
    }
}
