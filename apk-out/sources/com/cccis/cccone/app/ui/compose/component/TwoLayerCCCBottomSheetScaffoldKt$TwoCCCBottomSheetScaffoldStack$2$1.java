package com.cccis.cccone.app.ui.compose.component;

import androidx.compose.runtime.State;
import androidx.compose.ui.layout.IntrinsicMeasurable;
import androidx.compose.ui.layout.IntrinsicMeasureScope;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: TwoLayerCCCBottomSheetScaffold.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class TwoLayerCCCBottomSheetScaffoldKt$TwoCCCBottomSheetScaffoldStack$2$1 implements MeasurePolicy {
    final /* synthetic */ State<Float> $firstBottomSheetOffset;
    final /* synthetic */ State<Float> $secondBottomSheetOffset;

    TwoLayerCCCBottomSheetScaffoldKt$TwoCCCBottomSheetScaffoldStack$2$1(State<Float> state, State<Float> state2) {
        this.$firstBottomSheetOffset = state;
        this.$secondBottomSheetOffset = state2;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ int maxIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return super.maxIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ int maxIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return super.maxIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ int minIntrinsicHeight(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return super.minIntrinsicHeight(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    public /* bridge */ int minIntrinsicWidth(IntrinsicMeasureScope intrinsicMeasureScope, List<? extends IntrinsicMeasurable> list, int i) {
        return super.minIntrinsicWidth(intrinsicMeasureScope, list, i);
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo1232measure3p2s80s(MeasureScope Layout, final List<? extends Measurable> measurables, final long j) {
        Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        final Placeable placeableMo8057measureBRTryo0 = ((Measurable) CollectionsKt.first((List) measurables)).mo8057measureBRTryo0(j);
        int width = placeableMo8057measureBRTryo0.getWidth();
        int height = placeableMo8057measureBRTryo0.getHeight();
        final State<Float> state = this.$firstBottomSheetOffset;
        final State<Float> state2 = this.$secondBottomSheetOffset;
        return MeasureScope.layout$default(Layout, width, height, null, new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.TwoLayerCCCBottomSheetScaffoldKt$TwoCCCBottomSheetScaffoldStack$2$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TwoLayerCCCBottomSheetScaffoldKt$TwoCCCBottomSheetScaffoldStack$2$1.measure_3p2s80s$lambda$0(placeableMo8057measureBRTryo0, measurables, state, state2, j, (Placeable.PlacementScope) obj);
            }
        }, 4, null);
    }

    static final Unit measure_3p2s80s$lambda$0(Placeable placeable, List list, State state, State state2, long j, Placeable.PlacementScope layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Placeable.PlacementScope.placeRelative$default(layout, placeable, 0, 0, 0.0f, 4, null);
        List listDrop = CollectionsKt.drop(list, 1);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listDrop, 10));
        Iterator it = listDrop.iterator();
        while (it.hasNext()) {
            arrayList.add(((Measurable) it.next()).mo8057measureBRTryo0(Constraints.m9367copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null)));
        }
        ArrayList arrayList2 = arrayList;
        Placeable placeable2 = (Placeable) arrayList2.get(0);
        Placeable placeable3 = (Placeable) arrayList2.get(1);
        Placeable placeable4 = (Placeable) arrayList2.get(2);
        Placeable.PlacementScope.placeRelative$default(layout, placeable2, 0, MathKt.roundToInt(((Number) state.getValue()).floatValue()), 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(layout, placeable3, 0, MathKt.roundToInt(((Number) state2.getValue()).floatValue()), 0.0f, 4, null);
        Placeable.PlacementScope.placeRelative$default(layout, placeable4, (placeable.getWidth() - placeable4.getWidth()) / 2, placeable.getHeight() - placeable4.getHeight(), 0.0f, 4, null);
        return Unit.INSTANCE;
    }
}
