package androidx.camera.viewfinder.compose.internal;

import android.graphics.SurfaceTexture;
import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import androidx.camera.viewfinder.core.impl.RefCounted;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ViewfinderEmbeddedExternalSurface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u000e\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0014"}, d2 = {"Landroidx/camera/viewfinder/compose/internal/ViewfinderEmbeddedExternalSurfaceHolder;", "Landroidx/camera/viewfinder/compose/internal/ViewfinderSurfaceHolder;", "surfaceTexture", "Landroid/graphics/SurfaceTexture;", "<init>", "(Landroid/graphics/SurfaceTexture;)V", "refCountedSurface", "Landroidx/camera/viewfinder/core/impl/RefCounted;", "Landroid/view/Surface;", "getRefCountedSurface", "()Landroidx/camera/viewfinder/core/impl/RefCounted;", "value", "", "isDetached", "()Z", "detach", "", "tryAttach", "textureView", "Landroid/view/TextureView;", "viewfinder-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ViewfinderEmbeddedExternalSurfaceHolder implements ViewfinderSurfaceHolder {
    private boolean isDetached;
    private final RefCounted<Surface> refCountedSurface = new RefCounted<>(false, new Function1() { // from class: androidx.camera.viewfinder.compose.internal.ViewfinderEmbeddedExternalSurfaceHolder$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ViewfinderEmbeddedExternalSurfaceHolder.refCountedSurface$lambda$0(this.f$0, (Surface) obj);
        }
    }, 1, null);
    private final SurfaceTexture surfaceTexture;

    public ViewfinderEmbeddedExternalSurfaceHolder(SurfaceTexture surfaceTexture) {
        this.surfaceTexture = surfaceTexture;
        getRefCountedSurface().initialize(new Surface(surfaceTexture));
    }

    @Override // androidx.camera.viewfinder.compose.internal.ViewfinderSurfaceHolder
    public RefCounted<Surface> getRefCountedSurface() {
        return this.refCountedSurface;
    }

    static final Unit refCountedSurface$lambda$0(ViewfinderEmbeddedExternalSurfaceHolder viewfinderEmbeddedExternalSurfaceHolder, Surface surface) {
        surface.release();
        viewfinderEmbeddedExternalSurfaceHolder.surfaceTexture.release();
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: isDetached, reason: from getter */
    public final boolean getIsDetached() {
        return this.isDetached;
    }

    @Override // androidx.camera.viewfinder.compose.internal.ViewfinderSurfaceHolder
    public void detach() {
        if (this.isDetached) {
            return;
        }
        getRefCountedSurface().release();
        this.isDetached = true;
    }

    public final void tryAttach(TextureView textureView) {
        if (this.isDetached) {
            if (getRefCountedSurface().acquire() != null) {
                textureView.setSurfaceTexture(this.surfaceTexture);
                Log.d("VfEmbeddedSurface", "Reattached " + this.surfaceTexture + " to " + textureView);
                this.isDetached = false;
                return;
            }
            Log.d("VfEmbeddedSurface", "Unable to reattach " + this.surfaceTexture + " to " + textureView + ". Already released.");
            return;
        }
        Log.d("VfEmbeddedSurface", "Unable to reattach " + this.surfaceTexture + " to " + textureView + ". Still attached.");
    }
}
