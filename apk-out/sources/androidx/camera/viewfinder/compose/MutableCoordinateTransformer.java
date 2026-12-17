package androidx.camera.viewfinder.compose;

import kotlin.Metadata;

/* JADX INFO: compiled from: CoordinateTransformer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Landroidx/camera/viewfinder/compose/MutableCoordinateTransformer;", "Landroidx/camera/viewfinder/compose/CoordinateTransformer;", "transformMatrix", "Landroidx/compose/ui/graphics/Matrix;", "getTransformMatrix-sQKQjiQ", "()[F", "setTransformMatrix-58bKbWc", "([F)V", "viewfinder-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MutableCoordinateTransformer extends CoordinateTransformer {
    @Override // androidx.camera.viewfinder.compose.CoordinateTransformer
    /* JADX INFO: renamed from: getTransformMatrix-sQKQjiQ */
    float[] mo1167getTransformMatrixsQKQjiQ();

    /* JADX INFO: renamed from: setTransformMatrix-58bKbWc, reason: not valid java name */
    void mo1171setTransformMatrix58bKbWc(float[] fArr);
}
