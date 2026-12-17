package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class AppointmentsItemViewBinding implements ViewBinding {
    public final FrameLayout appointItemRoot;
    public final ConstraintLayout constraintLayout;
    public final TextView description;
    public final View divider;
    public final TextView insuranceLabel;
    public final ImageView ivCalendar;
    public final TextView nameLabel;
    public final View progressView;
    private final FrameLayout rootView;
    public final RelativeLayout shadowFrame;
    public final TextView startTime;
    public final TextView vehicleLabel;

    private AppointmentsItemViewBinding(FrameLayout frameLayout, FrameLayout frameLayout2, ConstraintLayout constraintLayout, TextView textView, View view, TextView textView2, ImageView imageView, TextView textView3, View view2, RelativeLayout relativeLayout, TextView textView4, TextView textView5) {
        this.rootView = frameLayout;
        this.appointItemRoot = frameLayout2;
        this.constraintLayout = constraintLayout;
        this.description = textView;
        this.divider = view;
        this.insuranceLabel = textView2;
        this.ivCalendar = imageView;
        this.nameLabel = textView3;
        this.progressView = view2;
        this.shadowFrame = relativeLayout;
        this.startTime = textView4;
        this.vehicleLabel = textView5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static AppointmentsItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static AppointmentsItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.appointments_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static AppointmentsItemViewBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.constraintLayout;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.description;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.divider))) != null) {
                i = R.id.insurance_label;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.iv_calendar;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.name_label;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.progress_view))) != null) {
                            i = R.id.shadowFrame;
                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                            if (relativeLayout != null) {
                                i = R.id.startTime;
                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView4 != null) {
                                    i = R.id.vehicle_label;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView5 != null) {
                                        return new AppointmentsItemViewBinding(frameLayout, frameLayout, constraintLayout, textView, viewFindChildViewById, textView2, imageView, textView3, viewFindChildViewById2, relativeLayout, textView4, textView5);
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
