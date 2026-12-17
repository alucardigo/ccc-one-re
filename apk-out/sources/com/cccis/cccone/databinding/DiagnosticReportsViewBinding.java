package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;
import com.cccis.cccone.views.diagnostic.history.scan.DiagnosticsFilterGroup;

/* JADX INFO: loaded from: classes6.dex */
public final class DiagnosticReportsViewBinding implements ViewBinding {
    public final DiagnosticsFilterGroup diagnosticChipFilters;
    public final ImageView emptyImageView;
    public final TextView emptyTextDescription;
    public final TextView emptyTextView;
    public final LinearLayout noScanResultsRoot;
    private final RelativeLayout rootView;
    public final RecyclerView scanReportsRecyclerView;

    private DiagnosticReportsViewBinding(RelativeLayout relativeLayout, DiagnosticsFilterGroup diagnosticsFilterGroup, ImageView imageView, TextView textView, TextView textView2, LinearLayout linearLayout, RecyclerView recyclerView) {
        this.rootView = relativeLayout;
        this.diagnosticChipFilters = diagnosticsFilterGroup;
        this.emptyImageView = imageView;
        this.emptyTextDescription = textView;
        this.emptyTextView = textView2;
        this.noScanResultsRoot = linearLayout;
        this.scanReportsRecyclerView = recyclerView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static DiagnosticReportsViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DiagnosticReportsViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.diagnostic_reports_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DiagnosticReportsViewBinding bind(View view) {
        int i = R.id.diagnosticChipFilters;
        DiagnosticsFilterGroup diagnosticsFilterGroup = (DiagnosticsFilterGroup) ViewBindings.findChildViewById(view, i);
        if (diagnosticsFilterGroup != null) {
            i = R.id.empty_image_view;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.empty_text_description;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.empty_text_view;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.noScanResultsRoot;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.scanReportsRecyclerView;
                            RecyclerView recyclerView = (RecyclerView) ViewBindings.findChildViewById(view, i);
                            if (recyclerView != null) {
                                return new DiagnosticReportsViewBinding((RelativeLayout) view, diagnosticsFilterGroup, imageView, textView, textView2, linearLayout, recyclerView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
