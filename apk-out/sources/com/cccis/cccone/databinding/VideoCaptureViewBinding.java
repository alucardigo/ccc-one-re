package com.cccis.cccone.databinding;

import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.cccis.cccone.R;

/* JADX INFO: loaded from: classes6.dex */
public final class VideoCaptureViewBinding implements ViewBinding {
    private final View rootView;
    public final TextView statusView;
    public final SurfaceView surfaceView;

    private VideoCaptureViewBinding(View view, TextView textView, SurfaceView surfaceView) {
        this.rootView = view;
        this.statusView = textView;
        this.surfaceView = surfaceView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static VideoCaptureViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException("parent");
        }
        layoutInflater.inflate(R.layout.video_capture_view, viewGroup);
        return bind(viewGroup);
    }

    public static VideoCaptureViewBinding bind(View view) {
        int i = R.id.status_view;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.surfaceView;
            SurfaceView surfaceView = (SurfaceView) ViewBindings.findChildViewById(view, i);
            if (surfaceView != null) {
                return new VideoCaptureViewBinding(view, textView, surfaceView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
