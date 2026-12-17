package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class OpenSourceLibLicenseBinding implements ViewBinding {
    private final ScrollView rootView;
    public final TextView text1;

    private OpenSourceLibLicenseBinding(ScrollView scrollView, TextView textView) {
        this.rootView = scrollView;
        this.text1 = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ScrollView getRoot() {
        return this.rootView;
    }

    public static OpenSourceLibLicenseBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static OpenSourceLibLicenseBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.open_source_lib_license, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static OpenSourceLibLicenseBinding bind(View view) {
        TextView textView = (TextView) ViewBindings.findChildViewById(view, android.R.id.text1);
        if (textView != null) {
            return new OpenSourceLibLicenseBinding((ScrollView) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(android.R.id.text1)));
    }
}
