package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class ToolbarChecklistDetailBinding implements ViewBinding {
    private final Toolbar rootView;
    public final Button tbButton;
    public final TextView tbTitle;
    public final ImageView tbTrainingBtn;
    public final Toolbar toolbar;

    private ToolbarChecklistDetailBinding(Toolbar toolbar, Button button, TextView textView, ImageView imageView, Toolbar toolbar2) {
        this.rootView = toolbar;
        this.tbButton = button;
        this.tbTitle = textView;
        this.tbTrainingBtn = imageView;
        this.toolbar = toolbar2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public Toolbar getRoot() {
        return this.rootView;
    }

    public static ToolbarChecklistDetailBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ToolbarChecklistDetailBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.toolbar_checklist_detail, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ToolbarChecklistDetailBinding bind(View view) {
        int i = R.id.tb_button;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.tb_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.tb_training_btn;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    Toolbar toolbar = (Toolbar) view;
                    return new ToolbarChecklistDetailBinding(toolbar, button, textView, imageView, toolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
