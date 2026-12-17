package androidx.camera.viewfinder.compose.internal;

import android.content.Context;
import android.view.SurfaceView;
import kotlin.Metadata;

/* JADX INFO: compiled from: ViewfinderExternalSurface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R(\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1", "Landroid/view/SurfaceView;", "value", "Landroidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceState;", "attachedState", "getAttachedState", "()Landroidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceState;", "setAttachedState", "(Landroidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceState;)V", "viewfinder-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1 extends SurfaceView {
    private ViewfinderExternalSurfaceState attachedState;

    ViewfinderExternalSurfaceKt$ViewfinderExternalSurface$1$1$1(Context context) {
        super(context);
    }

    public final ViewfinderExternalSurfaceState getAttachedState() {
        return this.attachedState;
    }

    public final void setAttachedState(ViewfinderExternalSurfaceState viewfinderExternalSurfaceState) {
        if (viewfinderExternalSurfaceState == null) {
            ViewfinderExternalSurfaceState viewfinderExternalSurfaceState2 = this.attachedState;
            if (viewfinderExternalSurfaceState2 != null) {
                getHolder().removeCallback(viewfinderExternalSurfaceState2);
            }
        } else {
            getHolder().addCallback(viewfinderExternalSurfaceState);
        }
        this.attachedState = viewfinderExternalSurfaceState;
    }
}
