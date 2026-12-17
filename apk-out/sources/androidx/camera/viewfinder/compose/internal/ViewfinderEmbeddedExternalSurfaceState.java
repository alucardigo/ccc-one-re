package androidx.camera.viewfinder.compose.internal;

import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ViewfinderEmbeddedExternalSurface.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J \u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016J\u0010\u0010 \u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0010\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020\u001bH\u0016J\u000e\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&R\u001c\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\r\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006'"}, d2 = {"Landroidx/camera/viewfinder/compose/internal/ViewfinderEmbeddedExternalSurfaceState;", "Landroidx/camera/viewfinder/compose/internal/BaseViewfinderExternalSurfaceState;", "Landroid/view/TextureView$SurfaceTextureListener;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "<init>", "(Lkotlinx/coroutines/CoroutineScope;)V", "surfaceSize", "Landroidx/compose/ui/unit/IntSize;", "getSurfaceSize-YbymL2g", "()J", "setSurfaceSize-ozmzZPI", "(J)V", "J", "matrix", "Landroid/graphics/Matrix;", "getMatrix", "()Landroid/graphics/Matrix;", "viewfinderSurfaceHolder", "Landroidx/camera/viewfinder/compose/internal/ViewfinderEmbeddedExternalSurfaceHolder;", "getViewfinderSurfaceHolder", "()Landroidx/camera/viewfinder/compose/internal/ViewfinderEmbeddedExternalSurfaceHolder;", "setViewfinderSurfaceHolder", "(Landroidx/camera/viewfinder/compose/internal/ViewfinderEmbeddedExternalSurfaceHolder;)V", "onSurfaceTextureAvailable", "", "surfaceTexture", "Landroid/graphics/SurfaceTexture;", "width", "", "height", "onSurfaceTextureSizeChanged", "onSurfaceTextureDestroyed", "", "onSurfaceTextureUpdated", "surface", "tryReattachViewfinderSurfaceHolder", "textureView", "Landroid/view/TextureView;", "viewfinder-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ViewfinderEmbeddedExternalSurfaceState extends BaseViewfinderExternalSurfaceState implements TextureView.SurfaceTextureListener {
    private final Matrix matrix;
    private long surfaceSize;
    private ViewfinderEmbeddedExternalSurfaceHolder viewfinderSurfaceHolder;

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
    }

    public ViewfinderEmbeddedExternalSurfaceState(CoroutineScope coroutineScope) {
        super(coroutineScope);
        this.surfaceSize = IntSize.INSTANCE.m9600getZeroYbymL2g();
        this.matrix = new Matrix();
    }

    /* JADX INFO: renamed from: getSurfaceSize-YbymL2g, reason: not valid java name and from getter */
    public final long getSurfaceSize() {
        return this.surfaceSize;
    }

    /* JADX INFO: renamed from: setSurfaceSize-ozmzZPI, reason: not valid java name */
    public final void m1178setSurfaceSizeozmzZPI(long j) {
        this.surfaceSize = j;
    }

    public final Matrix getMatrix() {
        return this.matrix;
    }

    public final ViewfinderEmbeddedExternalSurfaceHolder getViewfinderSurfaceHolder() {
        return this.viewfinderSurfaceHolder;
    }

    public final void setViewfinderSurfaceHolder(ViewfinderEmbeddedExternalSurfaceHolder viewfinderEmbeddedExternalSurfaceHolder) {
        this.viewfinderSurfaceHolder = viewfinderEmbeddedExternalSurfaceHolder;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int width, int height) {
        ViewfinderEmbeddedExternalSurfaceHolder viewfinderEmbeddedExternalSurfaceHolder = new ViewfinderEmbeddedExternalSurfaceHolder(surfaceTexture);
        this.viewfinderSurfaceHolder = viewfinderEmbeddedExternalSurfaceHolder;
        if (!IntSize.m9593equalsimpl0(this.surfaceSize, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
            surfaceTexture.setDefaultBufferSize(IntSize.m9595getWidthimpl(this.surfaceSize), IntSize.m9594getHeightimpl(this.surfaceSize));
        }
        dispatchSurfaceCreated(viewfinderEmbeddedExternalSurfaceHolder);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int width, int height) {
        if (IntSize.m9593equalsimpl0(this.surfaceSize, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(IntSize.m9595getWidthimpl(this.surfaceSize), IntSize.m9594getHeightimpl(this.surfaceSize));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ViewfinderEmbeddedExternalSurfaceHolder viewfinderEmbeddedExternalSurfaceHolder = this.viewfinderSurfaceHolder;
        if (viewfinderEmbeddedExternalSurfaceHolder == null) {
            return false;
        }
        viewfinderEmbeddedExternalSurfaceHolder.detach();
        return false;
    }

    public final void tryReattachViewfinderSurfaceHolder(TextureView textureView) {
        ViewfinderEmbeddedExternalSurfaceHolder viewfinderEmbeddedExternalSurfaceHolder = this.viewfinderSurfaceHolder;
        if (viewfinderEmbeddedExternalSurfaceHolder != null) {
            viewfinderEmbeddedExternalSurfaceHolder.tryAttach(textureView);
        }
    }
}
