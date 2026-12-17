package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class DiagnosticDetailScandataCellViewBinding implements ViewBinding {
    private final CardView rootView;
    public final TextView scanDataLabel;
    public final TextView scanDataText;
    public final ImageView scandataExpandArrow;
    public final LinearLayout scandataExpandFooter;

    private DiagnosticDetailScandataCellViewBinding(CardView cardView, TextView textView, TextView textView2, ImageView imageView, LinearLayout linearLayout) {
        this.rootView = cardView;
        this.scanDataLabel = textView;
        this.scanDataText = textView2;
        this.scandataExpandArrow = imageView;
        this.scandataExpandFooter = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static DiagnosticDetailScandataCellViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DiagnosticDetailScandataCellViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.diagnostic_detail_scandata_cell_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DiagnosticDetailScandataCellViewBinding bind(View view) {
        int i = R.id.scan_data_label;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.scan_data_text;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView2 != null) {
                i = R.id.scandata_expand_arrow;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.scandata_expand_footer;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        return new DiagnosticDetailScandataCellViewBinding((CardView) view, textView, textView2, imageView, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
