package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class JumpstartGroupBottomsheetPickerItemBinding implements ViewBinding {
    public final TextView bottomsheetItem;
    private final TextView rootView;

    private JumpstartGroupBottomsheetPickerItemBinding(TextView textView, TextView textView2) {
        this.rootView = textView;
        this.bottomsheetItem = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public TextView getRoot() {
        return this.rootView;
    }

    public static JumpstartGroupBottomsheetPickerItemBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static JumpstartGroupBottomsheetPickerItemBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.jumpstart_group_bottomsheet_picker_item, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static JumpstartGroupBottomsheetPickerItemBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        TextView textView = (TextView) view;
        return new JumpstartGroupBottomsheetPickerItemBinding(textView, textView);
    }
}
