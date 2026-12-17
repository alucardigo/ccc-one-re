package androidx.camera.viewfinder.compose;

import androidx.compose.ui.graphics.Matrix;
import kotlin.Metadata;

/* JADX INFO: compiled from: CoordinateTransformer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\t\u001a\u00020\n*\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Landroidx/camera/viewfinder/compose/IdentityCoordinateTransformer;", "Landroidx/camera/viewfinder/compose/CoordinateTransformer;", "<init>", "()V", "transformMatrix", "Landroidx/compose/ui/graphics/Matrix;", "getTransformMatrix-sQKQjiQ", "()[F", "[F", "transform", "Landroidx/compose/ui/geometry/Offset;", "transform-MK-Hz9U", "(J)J", "viewfinder-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IdentityCoordinateTransformer implements CoordinateTransformer {
    public static final IdentityCoordinateTransformer INSTANCE = new IdentityCoordinateTransformer();
    private static final float[] transformMatrix = Matrix.m6831constructorimpl$default(null, 1, null);
    public static final int $stable = 8;

    @Override // androidx.camera.viewfinder.compose.CoordinateTransformer
    /* JADX INFO: renamed from: transform-MK-Hz9U */
    public long mo1168transformMKHz9U(long j) {
        return j;
    }

    private IdentityCoordinateTransformer() {
    }

    @Override // androidx.camera.viewfinder.compose.CoordinateTransformer
    /* JADX INFO: renamed from: getTransformMatrix-sQKQjiQ */
    public float[] mo1167getTransformMatrixsQKQjiQ() {
        return transformMatrix;
    }
}
