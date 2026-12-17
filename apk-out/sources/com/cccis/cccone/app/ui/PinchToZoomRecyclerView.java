package com.cccis.cccone.app.ui;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PinchToZoomRecyclerView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0003*+,B\u0013\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001d\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB%\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\nH\u0014J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0017J\u0010\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020(H\u0014R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lcom/cccis/cccone/app/ui/PinchToZoomRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mActivePointerId", "mScaleDetector", "Landroid/view/ScaleGestureDetector;", "mScaleFactor", "", "maxWidth", "maxHeight", "mLastTouchX", "mLastTouchY", "mPosX", "mPosY", "width", "height", "minScale", "maxScale", "gestureDetector", "Landroid/view/GestureDetector;", "onMeasure", "", "widthMeasureSpec", "heightMeasureSpec", "onInterceptTouchEvent", "", "ev", "Landroid/view/MotionEvent;", "onTouchEvent", "onDraw", "canvas", "Landroid/graphics/Canvas;", "dispatchDraw", "ScaleListener", "GestureListener", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PinchToZoomRecyclerView extends RecyclerView {
    private static final int INVALID_POINTER_ID = -1;
    private GestureDetector gestureDetector;
    private float height;
    private int mActivePointerId;
    private float mLastTouchX;
    private float mLastTouchY;
    private float mPosX;
    private float mPosY;
    private ScaleGestureDetector mScaleDetector;
    private float mScaleFactor;
    private float maxHeight;
    private float maxScale;
    private float maxWidth;
    private float minScale;
    private float width;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchToZoomRecyclerView(Context context) {
        super(context);
        Intrinsics.checkNotNull(context);
        this.mActivePointerId = -1;
        this.mScaleFactor = 1.0f;
        this.minScale = 1.0f;
        this.maxScale = 1.5f;
        if (isInEditMode()) {
            return;
        }
        this.mScaleDetector = new ScaleGestureDetector(getContext(), new ScaleListener());
        this.gestureDetector = new GestureDetector(getContext(), new GestureListener());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchToZoomRecyclerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNull(context);
        this.mActivePointerId = -1;
        this.mScaleFactor = 1.0f;
        this.minScale = 1.0f;
        this.maxScale = 1.5f;
        if (isInEditMode()) {
            return;
        }
        this.mScaleDetector = new ScaleGestureDetector(getContext(), new ScaleListener());
        this.gestureDetector = new GestureDetector(getContext(), new GestureListener());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchToZoomRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNull(context);
        this.mActivePointerId = -1;
        this.mScaleFactor = 1.0f;
        this.minScale = 1.0f;
        this.maxScale = 1.5f;
        if (isInEditMode()) {
            return;
        }
        this.mScaleDetector = new ScaleGestureDetector(getContext(), new ScaleListener());
        this.gestureDetector = new GestureDetector(getContext(), new GestureListener());
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.width = View.MeasureSpec.getSize(widthMeasureSpec);
        this.height = View.MeasureSpec.getSize(heightMeasureSpec);
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            return super.onInterceptTouchEvent(ev);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0088 A[PHI: r2
  0x0088: PHI (r2v5 float) = (r2v3 float), (r2v4 float) binds: [B:26:0x0086, B:29:0x008f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        super.onTouchEvent(ev);
        int action = ev.getAction();
        ScaleGestureDetector scaleGestureDetector = this.mScaleDetector;
        Intrinsics.checkNotNull(scaleGestureDetector);
        scaleGestureDetector.onTouchEvent(ev);
        GestureDetector gestureDetector = this.gestureDetector;
        Intrinsics.checkNotNull(gestureDetector);
        gestureDetector.onTouchEvent(ev);
        int i = action & 255;
        if (i == 0) {
            float x = ev.getX();
            float y = ev.getY();
            this.mLastTouchX = x;
            this.mLastTouchY = y;
            this.mActivePointerId = ev.getPointerId(0);
        } else if (i == 1) {
            this.mActivePointerId = -1;
        } else if (i == 2) {
            int i2 = (action & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            float x2 = ev.getX(i2);
            float y2 = ev.getY(i2);
            float f = x2 - this.mLastTouchX;
            float f2 = y2 - this.mLastTouchY;
            float f3 = this.mPosX + f;
            this.mPosX = f3;
            float f4 = this.mPosY + f2;
            this.mPosY = f4;
            float f5 = 0.0f;
            if (f3 > 0.0f) {
                this.mPosX = 0.0f;
            } else {
                float f6 = this.maxWidth;
                if (f3 < f6) {
                    this.mPosX = f6;
                }
            }
            if (f4 > 0.0f) {
                this.mPosY = f5;
            } else {
                f5 = this.maxHeight;
                if (f4 < f5) {
                    this.mPosY = f5;
                }
            }
            this.mLastTouchX = x2;
            this.mLastTouchY = y2;
            invalidate();
        } else if (i == 3) {
            this.mActivePointerId = -1;
        } else if (i == 6) {
            int i3 = (action & MotionEventCompat.ACTION_POINTER_INDEX_MASK) >> 8;
            if (ev.getPointerId(i3) == this.mActivePointerId) {
                int i4 = i3 == 0 ? 1 : 0;
                this.mLastTouchX = ev.getX(i4);
                this.mLastTouchY = ev.getY(i4);
                this.mActivePointerId = ev.getPointerId(i4);
            }
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        canvas.save();
        canvas.translate(this.mPosX, this.mPosY);
        float f = this.mScaleFactor;
        canvas.scale(f, f);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        canvas.save();
        if (this.mScaleFactor == 1.0f) {
            this.mPosX = 0.0f;
            this.mPosY = 0.0f;
        }
        canvas.translate(this.mPosX, this.mPosY);
        float f = this.mScaleFactor;
        canvas.scale(f, f);
        super.dispatchDraw(canvas);
        canvas.restore();
        invalidate();
    }

    /* JADX INFO: compiled from: PinchToZoomRecyclerView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/app/ui/PinchToZoomRecyclerView$ScaleListener;", "Landroid/view/ScaleGestureDetector$SimpleOnScaleGestureListener;", "<init>", "(Lcom/cccis/cccone/app/ui/PinchToZoomRecyclerView;)V", "onScale", "", "detector", "Landroid/view/ScaleGestureDetector;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private final class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public ScaleListener() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            Intrinsics.checkNotNullParameter(detector, "detector");
            PinchToZoomRecyclerView.this.mScaleFactor *= detector.getScaleFactor();
            PinchToZoomRecyclerView pinchToZoomRecyclerView = PinchToZoomRecyclerView.this;
            pinchToZoomRecyclerView.mScaleFactor = Math.max(1.0f, Math.min(pinchToZoomRecyclerView.mScaleFactor, 3.0f));
            PinchToZoomRecyclerView pinchToZoomRecyclerView2 = PinchToZoomRecyclerView.this;
            pinchToZoomRecyclerView2.maxWidth = pinchToZoomRecyclerView2.width - (PinchToZoomRecyclerView.this.width * PinchToZoomRecyclerView.this.mScaleFactor);
            PinchToZoomRecyclerView pinchToZoomRecyclerView3 = PinchToZoomRecyclerView.this;
            pinchToZoomRecyclerView3.maxHeight = pinchToZoomRecyclerView3.height - (PinchToZoomRecyclerView.this.height * PinchToZoomRecyclerView.this.mScaleFactor);
            PinchToZoomRecyclerView.this.invalidate();
            return true;
        }
    }

    /* JADX INFO: compiled from: PinchToZoomRecyclerView.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/cccis/cccone/app/ui/PinchToZoomRecyclerView$GestureListener;", "Landroid/view/GestureDetector$SimpleOnGestureListener;", "<init>", "(Lcom/cccis/cccone/app/ui/PinchToZoomRecyclerView;)V", "onDoubleTap", "", "e", "Landroid/view/MotionEvent;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
    private final class GestureListener extends GestureDetector.SimpleOnGestureListener {
        public GestureListener() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e) {
            Intrinsics.checkNotNullParameter(e, "e");
            PinchToZoomRecyclerView pinchToZoomRecyclerView = PinchToZoomRecyclerView.this;
            float f = pinchToZoomRecyclerView.mScaleFactor;
            float f2 = PinchToZoomRecyclerView.this.maxScale;
            PinchToZoomRecyclerView pinchToZoomRecyclerView2 = PinchToZoomRecyclerView.this;
            pinchToZoomRecyclerView.mScaleFactor = f == f2 ? pinchToZoomRecyclerView2.minScale : pinchToZoomRecyclerView2.maxScale;
            PinchToZoomRecyclerView.this.invalidate();
            return false;
        }
    }
}
