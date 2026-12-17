package androidx.camera.viewfinder.compose;

import androidx.compose.ui.graphics.Matrix;
import kotlin.Metadata;

/* JADX INFO: compiled from: CoordinateTransformer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"MutableCoordinateTransformer", "Landroidx/camera/viewfinder/compose/MutableCoordinateTransformer;", "matrix", "Landroidx/compose/ui/graphics/Matrix;", "MutableCoordinateTransformer-58bKbWc", "([F)Landroidx/camera/viewfinder/compose/MutableCoordinateTransformer;", "viewfinder-compose"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CoordinateTransformerKt {
    /* JADX INFO: renamed from: MutableCoordinateTransformer-58bKbWc$default, reason: not valid java name */
    public static /* synthetic */ MutableCoordinateTransformer m1170MutableCoordinateTransformer58bKbWc$default(float[] fArr, int i, Object obj) {
        if ((i & 1) != 0) {
            fArr = Matrix.m6831constructorimpl$default(null, 1, null);
        }
        return m1169MutableCoordinateTransformer58bKbWc(fArr);
    }

    /* JADX INFO: renamed from: MutableCoordinateTransformer-58bKbWc, reason: not valid java name */
    public static final MutableCoordinateTransformer m1169MutableCoordinateTransformer58bKbWc(float[] fArr) {
        return new MutableCoordinateTransformerImpl(fArr, null);
    }
}
