package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.Space;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class VehicleConditionRatingBarBinding implements ViewBinding {
    public final ImageView button1;
    public final ImageView button2;
    public final ImageView button3;
    public final ImageView button4;
    public final SeekBar ratingControl;
    private final View rootView;
    public final Space space1;
    public final Space space2;
    public final Space space3;
    public final TextView textExcellent;
    public final TextView textFair;
    public final TextView textGood;
    public final TextView textPoor;

    private VehicleConditionRatingBarBinding(View view, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, SeekBar seekBar, Space space, Space space2, Space space3, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = view;
        this.button1 = imageView;
        this.button2 = imageView2;
        this.button3 = imageView3;
        this.button4 = imageView4;
        this.ratingControl = seekBar;
        this.space1 = space;
        this.space2 = space2;
        this.space3 = space3;
        this.textExcellent = textView;
        this.textFair = textView2;
        this.textGood = textView3;
        this.textPoor = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static VehicleConditionRatingBarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.vehicle_condition_rating_bar, viewGroup);
        return bind(viewGroup);
    }

    public static VehicleConditionRatingBarBinding bind(View view) {
        int i = R.id.button1;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.button2;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R.id.button3;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView3 != null) {
                    i = R.id.button4;
                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView4 != null) {
                        i = R.id.ratingControl;
                        SeekBar seekBar = (SeekBar) ViewBindings.findChildViewById(view, i);
                        if (seekBar != null) {
                            i = R.id.space1;
                            Space space = (Space) ViewBindings.findChildViewById(view, i);
                            if (space != null) {
                                i = R.id.space2;
                                Space space2 = (Space) ViewBindings.findChildViewById(view, i);
                                if (space2 != null) {
                                    i = R.id.space3;
                                    Space space3 = (Space) ViewBindings.findChildViewById(view, i);
                                    if (space3 != null) {
                                        i = R.id.textExcellent;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView != null) {
                                            i = R.id.textFair;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView2 != null) {
                                                i = R.id.textGood;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView3 != null) {
                                                    i = R.id.textPoor;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView4 != null) {
                                                        return new VehicleConditionRatingBarBinding(view, imageView, imageView2, imageView3, imageView4, seekBar, space, space2, space3, textView, textView2, textView3, textView4);
                                                    }
                                                }
                                            }
                                        }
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
