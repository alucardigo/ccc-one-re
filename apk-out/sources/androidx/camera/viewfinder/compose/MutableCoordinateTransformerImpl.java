package androidx.camera.viewfinder.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.ui.graphics.Matrix;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CoordinateTransformer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R+\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00038V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Landroidx/camera/viewfinder/compose/MutableCoordinateTransformerImpl;", "Landroidx/camera/viewfinder/compose/MutableCoordinateTransformer;", "initialMatrix", "Landroidx/compose/ui/graphics/Matrix;", "<init>", "([FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "<set-?>", "transformMatrix", "getTransformMatrix-sQKQjiQ", "()[F", "setTransformMatrix-58bKbWc", "([F)V", "transformMatrix$delegate", "Landroidx/compose/runtime/MutableState;", "viewfinder-compose"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class MutableCoordinateTransformerImpl implements MutableCoordinateTransformer {

    /* JADX INFO: renamed from: transformMatrix$delegate, reason: from kotlin metadata */
    private final MutableState transformMatrix;

    public /* synthetic */ MutableCoordinateTransformerImpl(float[] fArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(fArr);
    }

    private MutableCoordinateTransformerImpl(float[] fArr) {
        this.transformMatrix = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Matrix.m6829boximpl(fArr), null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.camera.viewfinder.compose.MutableCoordinateTransformer, androidx.camera.viewfinder.compose.CoordinateTransformer
    /* JADX INFO: renamed from: getTransformMatrix-sQKQjiQ */
    public float[] mo1167getTransformMatrixsQKQjiQ() {
        return ((Matrix) this.transformMatrix.getValue()).m6854unboximpl();
    }

    @Override // androidx.camera.viewfinder.compose.MutableCoordinateTransformer
    /* JADX INFO: renamed from: setTransformMatrix-58bKbWc */
    public void mo1171setTransformMatrix58bKbWc(float[] fArr) {
        this.transformMatrix.setValue(Matrix.m6829boximpl(fArr));
    }
}
