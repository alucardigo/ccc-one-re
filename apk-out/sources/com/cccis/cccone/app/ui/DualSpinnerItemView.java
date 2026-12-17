package com.cccis.cccone.app.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.cccis.cccone.databinding.SpinnerDualItemViewBinding;

/* JADX INFO: loaded from: classes6.dex */
public class DualSpinnerItemView extends LinearLayout {
    private SpinnerDualItemViewBinding binding;

    public DualSpinnerItemView(Context context) {
        super(context);
        init(null, 0);
    }

    public DualSpinnerItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(attributeSet, 0);
    }

    public DualSpinnerItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(attributeSet, i);
    }

    private void init(AttributeSet attributeSet, int i) {
        this.binding = SpinnerDualItemViewBinding.inflate(LayoutInflater.from(getContext()), this, true);
    }

    public TextView getTextView1() {
        return this.binding.text1;
    }

    public TextView getTextView2() {
        return this.binding.text2;
    }
}
