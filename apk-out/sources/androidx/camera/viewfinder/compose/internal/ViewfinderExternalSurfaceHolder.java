package androidx.camera.viewfinder.compose.internal;

import android.util.Log;
import android.view.Surface;
import androidx.camera.viewfinder.core.impl.RefCounted;
import androidx.camera.viewfinder.core.impl.SurfaceControlCompat;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ViewfinderExternalSurface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0014\u001a\u00020\u0015H\u0016J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\bR\u000e\u0010\u000b\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Landroidx/camera/viewfinder/compose/internal/ViewfinderExternalSurfaceHolder;", "Landroidx/camera/viewfinder/compose/internal/ViewfinderSurfaceHolder;", "initialSurface", "Landroid/view/Surface;", "width", "", "height", "initialParent", "Landroidx/camera/viewfinder/core/impl/SurfaceControlCompat;", "<init>", "(Landroid/view/Surface;IILandroidx/camera/viewfinder/core/impl/SurfaceControlCompat;)V", "surfaceControl", "refCountedSurface", "Landroidx/camera/viewfinder/core/impl/RefCounted;", "getRefCountedSurface", "()Landroidx/camera/viewfinder/core/impl/RefCounted;", "value", "", "isDetached", "()Z", "detach", "", "tryAttach", "parent", "viewfinder-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ViewfinderExternalSurfaceHolder implements ViewfinderSurfaceHolder {
    private boolean isDetached;
    private final RefCounted<Surface> refCountedSurface;
    private final SurfaceControlCompat surfaceControl;

    public ViewfinderExternalSurfaceHolder(final Surface surface, int i, int i2, SurfaceControlCompat surfaceControlCompat) {
        SurfaceControlCompat surfaceControlCompatCreate = SurfaceControlCompat.INSTANCE.create(surfaceControlCompat, i, i2, "ViewfinderExternalSurfaceHolder-" + hashCode());
        this.surfaceControl = surfaceControlCompatCreate;
        final Surface surfaceNewSurface = surfaceControlCompatCreate.newSurface();
        surfaceNewSurface = surfaceNewSurface == null ? surface : surfaceNewSurface;
        this.refCountedSurface = new RefCounted<>(false, new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderExternalSurfaceHolder$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewfinderExternalSurfaceHolder._init_$lambda$0(this.f$0, surfaceNewSurface, surface, (Surface) obj);
            }
        }, 1, null);
        getRefCountedSurface().initialize(surfaceNewSurface);
    }

    @Override // androidx.camera.viewfinder.compose.internal.ViewfinderSurfaceHolder
    public RefCounted<Surface> getRefCountedSurface() {
        return this.refCountedSurface;
    }

    /* JADX INFO: renamed from: isDetached, reason: from getter */
    public final boolean getIsDetached() {
        return this.isDetached;
    }

    static final Unit _init_$lambda$0(ViewfinderExternalSurfaceHolder viewfinderExternalSurfaceHolder, Surface surface, Surface surface2, Surface surface3) {
        viewfinderExternalSurfaceHolder.surfaceControl.detach();
        if (!Intrinsics.areEqual(surface, surface2)) {
            surface.release();
        }
        return Unit.INSTANCE;
    }

    @Override // androidx.camera.viewfinder.compose.internal.ViewfinderSurfaceHolder
    public void detach() {
        if (this.isDetached) {
            return;
        }
        this.surfaceControl.detach();
        getRefCountedSurface().release();
        this.isDetached = true;
    }

    public final boolean tryAttach(SurfaceControlCompat parent) {
        if (!this.isDetached) {
            throw new IllegalStateException("tryAttach() can only be called when detached".toString());
        }
        Surface surfaceAcquire = getRefCountedSurface().acquire();
        if (surfaceAcquire != null) {
            if (this.surfaceControl.reparent(parent)) {
                Log.d("VfExternalSurface", "Reattached " + surfaceAcquire + " to " + parent);
                this.isDetached = false;
                return true;
            }
            Log.d("VfExternalSurface", "Unable to attach " + surfaceAcquire + " to " + parent);
            getRefCountedSurface().release();
        }
        return false;
    }
}
