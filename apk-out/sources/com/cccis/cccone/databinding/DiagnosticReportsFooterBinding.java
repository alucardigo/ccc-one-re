package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class DiagnosticReportsFooterBinding implements ViewBinding {
    public final LinearLayout contentContainerView;
    public final CardView diagnosticReportsFooter;
    public final View emptyFooterSpace;
    public final TextView footerWarning;
    public final ImageView iconView;
    public final ConstraintLayout materialCardContent;
    private final CardView rootView;

    private DiagnosticReportsFooterBinding(CardView cardView, LinearLayout linearLayout, CardView cardView2, View view, TextView textView, ImageView imageView, ConstraintLayout constraintLayout) {
        this.rootView = cardView;
        this.contentContainerView = linearLayout;
        this.diagnosticReportsFooter = cardView2;
        this.emptyFooterSpace = view;
        this.footerWarning = textView;
        this.iconView = imageView;
        this.materialCardContent = constraintLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static DiagnosticReportsFooterBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DiagnosticReportsFooterBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.diagnostic_reports_footer, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DiagnosticReportsFooterBinding bind(View view) {
        int i = R.id.contentContainerView;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            CardView cardView = (CardView) view;
            i = R.id.emptyFooterSpace;
            View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
            if (viewFindChildViewById != null) {
                i = R.id.footerWarning;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.iconView;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView != null) {
                        i = R.id.material_card_content;
                        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(view, i);
                        if (constraintLayout != null) {
                            return new DiagnosticReportsFooterBinding(cardView, linearLayout, cardView, viewFindChildViewById, textView, imageView, constraintLayout);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
