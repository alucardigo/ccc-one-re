package androidx.camera.viewfinder.compose.internal;

import android.graphics.Rect;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import androidx.camera.viewfinder.core.impl.SurfaceControlCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ViewfinderExternalSurface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0010\u001a\u00020\u0011J\u0010\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0016J(\u0010!\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\"\u001a\u00020\b2\u0006\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\bH\u0016J\u0010\u0010%\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 H\u0016R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006&"}, d2 = {"Landroidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceState;", "Landroidx/camera/viewfinder/compose/internal/BaseViewfinderExternalSurfaceState;", "Landroid/view/SurfaceHolder$Callback;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "lastWidth", "", "getLastWidth", "()I", "setLastWidth", "(I)V", "lastHeight", "getLastHeight", "setLastHeight", "surfaceView", "Landroid/view/SurfaceView;", "getSurfaceView", "()Landroid/view/SurfaceView;", "setSurfaceView", "(Landroid/view/SurfaceView;)V", "viewfinderSurfaceHolder", "Landroidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceHolder;", "getViewfinderSurfaceHolder", "()Landroidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceHolder;", "setViewfinderSurfaceHolder", "(Landroidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceHolder;)V", "initInternal", "", "surfaceCreated", "holder", "Landroid/view/SurfaceHolder;", "surfaceChanged", "format", "width", "height", "surfaceDestroyed", "viewfinder-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ViewfinderExternalSurfaceState extends BaseViewfinderExternalSurfaceState implements SurfaceHolder.Callback {
    private int lastHeight;
    private int lastWidth;
    public SurfaceView surfaceView;
    private ViewfinderExternalSurfaceHolder viewfinderSurfaceHolder;

    public ViewfinderExternalSurfaceState(CoroutineScope coroutineScope) {
        super(coroutineScope);
        this.lastWidth = -1;
        this.lastHeight = -1;
    }

    public final int getLastWidth() {
        return this.lastWidth;
    }

    public final void setLastWidth(int i) {
        this.lastWidth = i;
    }

    public final int getLastHeight() {
        return this.lastHeight;
    }

    public final void setLastHeight(int i) {
        this.lastHeight = i;
    }

    public final SurfaceView getSurfaceView() {
        SurfaceView surfaceView = this.surfaceView;
        if (surfaceView != null) {
            return surfaceView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
        return null;
    }

    public final void setSurfaceView(SurfaceView surfaceView) {
        this.surfaceView = surfaceView;
    }

    public final ViewfinderExternalSurfaceHolder getViewfinderSurfaceHolder() {
        return this.viewfinderSurfaceHolder;
    }

    public final void setViewfinderSurfaceHolder(ViewfinderExternalSurfaceHolder viewfinderExternalSurfaceHolder) {
        this.viewfinderSurfaceHolder = viewfinderExternalSurfaceHolder;
    }

    public final void initInternal(SurfaceView surfaceView) {
        setSurfaceView(surfaceView);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        Rect surfaceFrame = holder.getSurfaceFrame();
        this.lastWidth = surfaceFrame.width();
        this.lastHeight = surfaceFrame.height();
        SurfaceControlCompat surfaceControlCompatWrap = SurfaceControlCompat.INSTANCE.wrap(getSurfaceView());
        ViewfinderExternalSurfaceHolder viewfinderExternalSurfaceHolder = this.viewfinderSurfaceHolder;
        if (viewfinderExternalSurfaceHolder == null || !viewfinderExternalSurfaceHolder.tryAttach(surfaceControlCompatWrap)) {
            ViewfinderExternalSurfaceHolder viewfinderExternalSurfaceHolder2 = new ViewfinderExternalSurfaceHolder(holder.getSurface(), this.lastWidth, this.lastHeight, surfaceControlCompatWrap);
            this.viewfinderSurfaceHolder = viewfinderExternalSurfaceHolder2;
            dispatchSurfaceCreated(viewfinderExternalSurfaceHolder2);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
        this.lastWidth = width;
        this.lastHeight = height;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        ViewfinderExternalSurfaceHolder viewfinderExternalSurfaceHolder = this.viewfinderSurfaceHolder;
        if (viewfinderExternalSurfaceHolder != null) {
            viewfinderExternalSurfaceHolder.detach();
        }
    }
}
