package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class DiagnosticReportsHeaderBinding implements ViewBinding {
    public final CardView diagnosticReportsHeader;
    public final View headerDivider;
    public final TextView headerText;
    public final TextView itemCount;
    private final CardView rootView;

    private DiagnosticReportsHeaderBinding(CardView cardView, CardView cardView2, View view, TextView textView, TextView textView2) {
        this.rootView = cardView;
        this.diagnosticReportsHeader = cardView2;
        this.headerDivider = view;
        this.headerText = textView;
        this.itemCount = textView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public CardView getRoot() {
        return this.rootView;
    }

    public static DiagnosticReportsHeaderBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DiagnosticReportsHeaderBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.diagnostic_reports_header, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DiagnosticReportsHeaderBinding bind(View view) {
        CardView cardView = (CardView) view;
        int i = R.id.headerDivider;
        View viewFindChildViewById = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById != null) {
            i = R.id.headerText;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.itemCount;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    return new DiagnosticReportsHeaderBinding(cardView, cardView, viewFindChildViewById, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
