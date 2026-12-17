package com.cccis.cccone.views.vinScan.vinCapture;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.widget.FrameLayout;
import com.cccis.cccone.R;
import com.cccis.framework.core.common.api.Tracer;

/* JADX INFO: loaded from: classes6.dex */
public final class CaptureView extends FrameLayout implements SurfaceHolder.Callback {
    private SurfaceView surfaceView;

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
    }

    public CaptureView(Context context) {
        super(context);
        init();
    }

    public CaptureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init();
    }

    public CaptureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        Tracer.traceDebug("CaptureView::surfaceCreated", new Object[0]);
    }

    private void init() {
        LayoutInflater.from(getContext()).inflate(R.layout.video_capture_view, this);
        SurfaceView surfaceView = (SurfaceView) findViewById(R.id.surfaceView);
        this.surfaceView = surfaceView;
        surfaceView.getHolder().addCallback(this);
    }

    public SurfaceView getSurfaceView() {
        return this.surfaceView;
    }
}
