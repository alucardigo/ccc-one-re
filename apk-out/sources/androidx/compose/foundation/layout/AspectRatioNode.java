package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.node.LayoutModifierNode;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: AspectRatio.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u0011\u001a\u00020\u0012*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001c\u0010\u001a\u001a\u00020\u001b*\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001bH\u0016J\u001c\u0010\u001f\u001a\u00020\u001b*\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001bH\u0016J\u001c\u0010 \u001a\u00020\u001b*\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001bH\u0016J\u001c\u0010\"\u001a\u00020\u001b*\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001bH\u0016J\u0013\u0010#\u001a\u00020$*\u00020\u0017H\u0002¢\u0006\u0004\b%\u0010&J\u001b\u0010'\u001a\u00020$*\u00020\u00172\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010*J\u001b\u0010+\u001a\u00020$*\u00020\u00172\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010*J\u001b\u0010-\u001a\u00020$*\u00020\u00172\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010*J\u001b\u0010/\u001a\u00020$*\u00020\u00172\u0006\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b0\u0010*R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u00061"}, d2 = {"Landroidx/compose/foundation/layout/AspectRatioNode;", "Landroidx/compose/ui/node/LayoutModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "aspectRatio", "", "matchHeightConstraintsFirst", "", "<init>", "(FZ)V", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "getMatchHeightConstraintsFirst", "()Z", "setMatchHeightConstraintsFirst", "(Z)V", "measure", "Landroidx/compose/ui/layout/MeasureResult;", "Landroidx/compose/ui/layout/MeasureScope;", "measurable", "Landroidx/compose/ui/layout/Measurable;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "minIntrinsicWidth", "", "Landroidx/compose/ui/layout/IntrinsicMeasureScope;", "Landroidx/compose/ui/layout/IntrinsicMeasurable;", "height", "maxIntrinsicWidth", "minIntrinsicHeight", "width", "maxIntrinsicHeight", "findSize", "Landroidx/compose/ui/unit/IntSize;", "findSize-ToXhtMw", "(J)J", "tryMaxWidth", "enforceConstraints", "tryMaxWidth-JN-0ABg", "(JZ)J", "tryMaxHeight", "tryMaxHeight-JN-0ABg", "tryMinWidth", "tryMinWidth-JN-0ABg", "tryMinHeight", "tryMinHeight-JN-0ABg", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class AspectRatioNode extends Modifier.Node implements LayoutModifierNode {
    private float aspectRatio;
    private boolean matchHeightConstraintsFirst;

    public AspectRatioNode(float f, boolean z) {
        this.aspectRatio = f;
        this.matchHeightConstraintsFirst = z;
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    public final boolean getMatchHeightConstraintsFirst() {
        return this.matchHeightConstraintsFirst;
    }

    public final void setAspectRatio(float f) {
        this.aspectRatio = f;
    }

    public final void setMatchHeightConstraintsFirst(boolean z) {
        this.matchHeightConstraintsFirst = z;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    /* JADX INFO: renamed from: measure-3p2s80s */
    public MeasureResult mo1260measure3p2s80s(MeasureScope measureScope, Measurable measurable, long j) {
        long jM1932findSizeToXhtMw = m1932findSizeToXhtMw(j);
        if (!IntSize.m9593equalsimpl0(jM1932findSizeToXhtMw, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
            j = Constraints.INSTANCE.m9387fixedJhjzzOo((int) (jM1932findSizeToXhtMw >> 32), (int) (jM1932findSizeToXhtMw & 4294967295L));
        }
        final Placeable placeableMo8057measureBRTryo0 = measurable.mo8057measureBRTryo0(j);
        return MeasureScope.layout$default(measureScope, placeableMo8057measureBRTryo0.getWidth(), placeableMo8057measureBRTryo0.getHeight(), null, new Function1() { // from class: androidx.compose.foundation.layout.AspectRatioNode$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AspectRatioNode.measure_3p2s80s$lambda$0(placeableMo8057measureBRTryo0, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    static final Unit measure_3p2s80s$lambda$0(Placeable placeable, Placeable.PlacementScope placementScope) {
        Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, 0, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i == Integer.MAX_VALUE) {
            return intrinsicMeasurable.minIntrinsicWidth(i);
        }
        return Math.round(i * this.aspectRatio);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i == Integer.MAX_VALUE) {
            return intrinsicMeasurable.maxIntrinsicWidth(i);
        }
        return Math.round(i * this.aspectRatio);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i == Integer.MAX_VALUE) {
            return intrinsicMeasurable.minIntrinsicHeight(i);
        }
        return Math.round(i / this.aspectRatio);
    }

    @Override // androidx.compose.ui.node.LayoutModifierNode
    public int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, IntrinsicMeasurable intrinsicMeasurable, int i) {
        if (i == Integer.MAX_VALUE) {
            return intrinsicMeasurable.maxIntrinsicHeight(i);
        }
        return Math.round(i / this.aspectRatio);
    }

    /* JADX INFO: renamed from: findSize-ToXhtMw, reason: not valid java name */
    private final long m1932findSizeToXhtMw(long j) {
        if (!this.matchHeightConstraintsFirst) {
            long jM1934tryMaxWidthJN0ABg = m1934tryMaxWidthJN0ABg(j, true);
            if (!IntSize.m9593equalsimpl0(jM1934tryMaxWidthJN0ABg, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1934tryMaxWidthJN0ABg;
            }
            long jM1933tryMaxHeightJN0ABg = m1933tryMaxHeightJN0ABg(j, true);
            if (!IntSize.m9593equalsimpl0(jM1933tryMaxHeightJN0ABg, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1933tryMaxHeightJN0ABg;
            }
            long jM1936tryMinWidthJN0ABg = m1936tryMinWidthJN0ABg(j, true);
            if (!IntSize.m9593equalsimpl0(jM1936tryMinWidthJN0ABg, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1936tryMinWidthJN0ABg;
            }
            long jM1935tryMinHeightJN0ABg = m1935tryMinHeightJN0ABg(j, true);
            if (!IntSize.m9593equalsimpl0(jM1935tryMinHeightJN0ABg, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1935tryMinHeightJN0ABg;
            }
            long jM1934tryMaxWidthJN0ABg2 = m1934tryMaxWidthJN0ABg(j, false);
            if (!IntSize.m9593equalsimpl0(jM1934tryMaxWidthJN0ABg2, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1934tryMaxWidthJN0ABg2;
            }
            long jM1933tryMaxHeightJN0ABg2 = m1933tryMaxHeightJN0ABg(j, false);
            if (!IntSize.m9593equalsimpl0(jM1933tryMaxHeightJN0ABg2, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1933tryMaxHeightJN0ABg2;
            }
            long jM1936tryMinWidthJN0ABg2 = m1936tryMinWidthJN0ABg(j, false);
            if (!IntSize.m9593equalsimpl0(jM1936tryMinWidthJN0ABg2, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1936tryMinWidthJN0ABg2;
            }
            long jM1935tryMinHeightJN0ABg2 = m1935tryMinHeightJN0ABg(j, false);
            if (!IntSize.m9593equalsimpl0(jM1935tryMinHeightJN0ABg2, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1935tryMinHeightJN0ABg2;
            }
        } else {
            long jM1933tryMaxHeightJN0ABg3 = m1933tryMaxHeightJN0ABg(j, true);
            if (!IntSize.m9593equalsimpl0(jM1933tryMaxHeightJN0ABg3, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1933tryMaxHeightJN0ABg3;
            }
            long jM1934tryMaxWidthJN0ABg3 = m1934tryMaxWidthJN0ABg(j, true);
            if (!IntSize.m9593equalsimpl0(jM1934tryMaxWidthJN0ABg3, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1934tryMaxWidthJN0ABg3;
            }
            long jM1935tryMinHeightJN0ABg3 = m1935tryMinHeightJN0ABg(j, true);
            if (!IntSize.m9593equalsimpl0(jM1935tryMinHeightJN0ABg3, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1935tryMinHeightJN0ABg3;
            }
            long jM1936tryMinWidthJN0ABg3 = m1936tryMinWidthJN0ABg(j, true);
            if (!IntSize.m9593equalsimpl0(jM1936tryMinWidthJN0ABg3, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1936tryMinWidthJN0ABg3;
            }
            long jM1933tryMaxHeightJN0ABg4 = m1933tryMaxHeightJN0ABg(j, false);
            if (!IntSize.m9593equalsimpl0(jM1933tryMaxHeightJN0ABg4, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1933tryMaxHeightJN0ABg4;
            }
            long jM1934tryMaxWidthJN0ABg4 = m1934tryMaxWidthJN0ABg(j, false);
            if (!IntSize.m9593equalsimpl0(jM1934tryMaxWidthJN0ABg4, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1934tryMaxWidthJN0ABg4;
            }
            long jM1935tryMinHeightJN0ABg4 = m1935tryMinHeightJN0ABg(j, false);
            if (!IntSize.m9593equalsimpl0(jM1935tryMinHeightJN0ABg4, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1935tryMinHeightJN0ABg4;
            }
            long jM1936tryMinWidthJN0ABg4 = m1936tryMinWidthJN0ABg(j, false);
            if (!IntSize.m9593equalsimpl0(jM1936tryMinWidthJN0ABg4, IntSize.INSTANCE.m9600getZeroYbymL2g())) {
                return jM1936tryMinWidthJN0ABg4;
            }
        }
        return IntSize.INSTANCE.m9600getZeroYbymL2g();
    }

    /* JADX INFO: renamed from: tryMaxWidth-JN-0ABg, reason: not valid java name */
    private final long m1934tryMaxWidthJN0ABg(long j, boolean z) {
        int iRound;
        int iM9377getMaxWidthimpl = Constraints.m9377getMaxWidthimpl(j);
        if (iM9377getMaxWidthimpl == Integer.MAX_VALUE || (iRound = Math.round(iM9377getMaxWidthimpl / this.aspectRatio)) <= 0 || (z && !AspectRatioKt.m1931isSatisfiedByNN6EwU(j, iM9377getMaxWidthimpl, iRound))) {
            return IntSize.INSTANCE.m9600getZeroYbymL2g();
        }
        return IntSize.m9590constructorimpl((((long) iM9377getMaxWidthimpl) << 32) | (((long) iRound) & 4294967295L));
    }

    /* JADX INFO: renamed from: tryMaxHeight-JN-0ABg, reason: not valid java name */
    private final long m1933tryMaxHeightJN0ABg(long j, boolean z) {
        int iRound;
        int iM9376getMaxHeightimpl = Constraints.m9376getMaxHeightimpl(j);
        if (iM9376getMaxHeightimpl == Integer.MAX_VALUE || (iRound = Math.round(iM9376getMaxHeightimpl * this.aspectRatio)) <= 0 || (z && !AspectRatioKt.m1931isSatisfiedByNN6EwU(j, iRound, iM9376getMaxHeightimpl))) {
            return IntSize.INSTANCE.m9600getZeroYbymL2g();
        }
        return IntSize.m9590constructorimpl((((long) iRound) << 32) | (((long) iM9376getMaxHeightimpl) & 4294967295L));
    }

    /* JADX INFO: renamed from: tryMinWidth-JN-0ABg, reason: not valid java name */
    private final long m1936tryMinWidthJN0ABg(long j, boolean z) {
        int iM9379getMinWidthimpl = Constraints.m9379getMinWidthimpl(j);
        int iRound = Math.round(iM9379getMinWidthimpl / this.aspectRatio);
        if (iRound <= 0 || (z && !AspectRatioKt.m1931isSatisfiedByNN6EwU(j, iM9379getMinWidthimpl, iRound))) {
            return IntSize.INSTANCE.m9600getZeroYbymL2g();
        }
        return IntSize.m9590constructorimpl((((long) iM9379getMinWidthimpl) << 32) | (((long) iRound) & 4294967295L));
    }

    /* JADX INFO: renamed from: tryMinHeight-JN-0ABg, reason: not valid java name */
    private final long m1935tryMinHeightJN0ABg(long j, boolean z) {
        int iM9378getMinHeightimpl = Constraints.m9378getMinHeightimpl(j);
        int iRound = Math.round(iM9378getMinHeightimpl * this.aspectRatio);
        if (iRound <= 0 || (z && !AspectRatioKt.m1931isSatisfiedByNN6EwU(j, iRound, iM9378getMinHeightimpl))) {
            return IntSize.INSTANCE.m9600getZeroYbymL2g();
        }
        return IntSize.m9590constructorimpl((((long) iRound) << 32) | (((long) iM9378getMinHeightimpl) & 4294967295L));
    }
}
