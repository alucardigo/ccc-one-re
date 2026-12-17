package androidx.camera.compose;

import androidx.camera.core.SurfaceRequest;
import androidx.camera.viewfinder.core.ImplementationMode;
import androidx.camera.viewfinder.core.TransformationInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CameraXViewfinder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Landroidx/camera/compose/ViewfinderArgs;", "", "surfaceRequest", "Landroidx/camera/core/SurfaceRequest;", "implementationMode", "Landroidx/camera/viewfinder/core/ImplementationMode;", "transformationInfo", "Landroidx/camera/viewfinder/core/TransformationInfo;", "<init>", "(Landroidx/camera/core/SurfaceRequest;Landroidx/camera/viewfinder/core/ImplementationMode;Landroidx/camera/viewfinder/core/TransformationInfo;)V", "getSurfaceRequest", "()Landroidx/camera/core/SurfaceRequest;", "getImplementationMode", "()Landroidx/camera/viewfinder/core/ImplementationMode;", "getTransformationInfo", "()Landroidx/camera/viewfinder/core/TransformationInfo;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "camera-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
final /* data */ class ViewfinderArgs {
    private final ImplementationMode implementationMode;
    private final SurfaceRequest surfaceRequest;
    private final TransformationInfo transformationInfo;

    public static /* synthetic */ ViewfinderArgs copy$default(ViewfinderArgs viewfinderArgs, SurfaceRequest surfaceRequest, ImplementationMode implementationMode, TransformationInfo transformationInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            surfaceRequest = viewfinderArgs.surfaceRequest;
        }
        if ((i & 2) != 0) {
            implementationMode = viewfinderArgs.implementationMode;
        }
        if ((i & 4) != 0) {
            transformationInfo = viewfinderArgs.transformationInfo;
        }
        return viewfinderArgs.copy(surfaceRequest, implementationMode, transformationInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SurfaceRequest getSurfaceRequest() {
        return this.surfaceRequest;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ImplementationMode getImplementationMode() {
        return this.implementationMode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final TransformationInfo getTransformationInfo() {
        return this.transformationInfo;
    }

    public final ViewfinderArgs copy(SurfaceRequest surfaceRequest, ImplementationMode implementationMode, TransformationInfo transformationInfo) {
        return new ViewfinderArgs(surfaceRequest, implementationMode, transformationInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewfinderArgs)) {
            return false;
        }
        ViewfinderArgs viewfinderArgs = (ViewfinderArgs) other;
        return Intrinsics.areEqual(this.surfaceRequest, viewfinderArgs.surfaceRequest) && this.implementationMode == viewfinderArgs.implementationMode && Intrinsics.areEqual(this.transformationInfo, viewfinderArgs.transformationInfo);
    }

    public int hashCode() {
        return (((this.surfaceRequest.hashCode() * 31) + this.implementationMode.hashCode()) * 31) + this.transformationInfo.hashCode();
    }

    public String toString() {
        return "ViewfinderArgs(surfaceRequest=" + this.surfaceRequest + ", implementationMode=" + this.implementationMode + ", transformationInfo=" + this.transformationInfo + ')';
    }

    public ViewfinderArgs(SurfaceRequest surfaceRequest, ImplementationMode implementationMode, TransformationInfo transformationInfo) {
        this.surfaceRequest = surfaceRequest;
        this.implementationMode = implementationMode;
        this.transformationInfo = transformationInfo;
    }

    public final SurfaceRequest getSurfaceRequest() {
        return this.surfaceRequest;
    }

    public final ImplementationMode getImplementationMode() {
        return this.implementationMode;
    }

    public final TransformationInfo getTransformationInfo() {
        return this.transformationInfo;
    }
}
