package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class SelectVehicleModelViewBinding implements ViewBinding {
    public final View anchor;
    public final View materialCardDivider;
    public final ListView modelsList;
    private final LinearLayout rootView;
    public final TextView vehicleDescription;
    public final TextView vinTextView;

    private SelectVehicleModelViewBinding(LinearLayout linearLayout, View view, View view2, ListView listView, TextView textView, TextView textView2) {
        this.rootView = linearLayout;
        this.anchor = view;
        this.materialCardDivider = view2;
        this.modelsList = listView;
        this.vehicleDescription = textView;
        this.vinTextView = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static SelectVehicleModelViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SelectVehicleModelViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.select_vehicle_model_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static SelectVehicleModelViewBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.anchor;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.material_card_divider))) != null) {
            i = R.id.modelsList;
            ListView listView = (ListView) ViewBindings.findChildViewById(view, i);
            if (listView != null) {
                i = R.id.vehicleDescription;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.vinTextView;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        return new SelectVehicleModelViewBinding((LinearLayout) view, viewFindChildViewById2, viewFindChildViewById, listView, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
