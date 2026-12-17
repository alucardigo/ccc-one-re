package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.cccis.cccone.R;
import com.google.android.material.chip.Chip;

/* JADX INFO: loaded from: classes6.dex */
public final class DiagnosticFilterCloseableBinding implements ViewBinding {
    private final Chip rootView;

    private DiagnosticFilterCloseableBinding(Chip chip) {
        this.rootView = chip;
    }

    @Override // androidx.viewbinding.ViewBinding
    public Chip getRoot() {
        return this.rootView;
    }

    public static DiagnosticFilterCloseableBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DiagnosticFilterCloseableBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.diagnostic_filter_closeable, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DiagnosticFilterCloseableBinding bind(View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        return new DiagnosticFilterCloseableBinding((Chip) view);
    }
}
