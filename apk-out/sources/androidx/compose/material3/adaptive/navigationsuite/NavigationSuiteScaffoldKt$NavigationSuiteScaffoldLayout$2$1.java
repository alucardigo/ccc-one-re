package androidx.compose.material3.adaptive.navigationsuite;

import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.layout.LayoutIdKt;
import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.util.ListUtilsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationSuiteScaffold.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class NavigationSuiteScaffoldKt$NavigationSuiteScaffoldLayout$2$1 implements MeasurePolicy {
    final /* synthetic */ State<Float> $animationProgress$delegate;
    final /* synthetic */ String $navigationSuiteType;
    final /* synthetic */ Alignment.Horizontal $primaryActionContentHorizontalAlignment;

    NavigationSuiteScaffoldKt$NavigationSuiteScaffoldLayout$2$1(String str, State<Float> state, Alignment.Horizontal horizontal) {
        this.$navigationSuiteType = str;
        this.$animationProgress$delegate = state;
        this.$primaryActionContentHorizontalAlignment = horizontal;
    }

    @Override // androidx.compose.ui.layout.MeasurePolicy
    /* JADX INFO: renamed from: measure-3p2s80s */
    public final MeasureResult mo1232measure3p2s80s(final MeasureScope measureScope, List<? extends Measurable> list, long j) {
        long jM9367copyZbe2FdA$default;
        long jM9367copyZbe2FdA$default2 = Constraints.m9367copyZbe2FdA$default(j, 0, 0, 0, 0, 10, null);
        List<? extends Measurable> list2 = list;
        int size = list2.size();
        for (int i = 0; i < size; i++) {
            Measurable measurable = list.get(i);
            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable), "navigationSuite")) {
                final Placeable placeableMo8057measureBRTryo0 = measurable.mo8057measureBRTryo0(jM9367copyZbe2FdA$default2);
                int size2 = list2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    Measurable measurable2 = list.get(i2);
                    if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable2), "primaryActionContent")) {
                        final Placeable placeableMo8057measureBRTryo1 = measurable2.mo8057measureBRTryo0(jM9367copyZbe2FdA$default2);
                        final boolean zM4587isNavigationBarGFNPO58 = NavigationSuiteScaffoldKt.m4587isNavigationBarGFNPO58(this.$navigationSuiteType);
                        final int iM9376getMaxHeightimpl = Constraints.m9376getMaxHeightimpl(j);
                        final int iM9377getMaxWidthimpl = Constraints.m9377getMaxWidthimpl(j);
                        int size3 = list2.size();
                        for (int i3 = 0; i3 < size3; i3++) {
                            Measurable measurable3 = list.get(i3);
                            if (Intrinsics.areEqual(LayoutIdKt.getLayoutId(measurable3), "content")) {
                                if (zM4587isNavigationBarGFNPO58) {
                                    jM9367copyZbe2FdA$default = Constraints.m9367copyZbe2FdA$default(j, 0, 0, iM9376getMaxHeightimpl - ((int) (placeableMo8057measureBRTryo0.getHeight() * NavigationSuiteScaffoldKt.NavigationSuiteScaffoldLayout_7VEDjxc$lambda$5(this.$animationProgress$delegate))), iM9376getMaxHeightimpl - ((int) (placeableMo8057measureBRTryo0.getHeight() * NavigationSuiteScaffoldKt.NavigationSuiteScaffoldLayout_7VEDjxc$lambda$5(this.$animationProgress$delegate))), 3, null);
                                } else {
                                    jM9367copyZbe2FdA$default = Constraints.m9367copyZbe2FdA$default(j, iM9377getMaxWidthimpl - ((int) (placeableMo8057measureBRTryo0.getWidth() * NavigationSuiteScaffoldKt.NavigationSuiteScaffoldLayout_7VEDjxc$lambda$5(this.$animationProgress$delegate))), iM9377getMaxWidthimpl - ((int) (placeableMo8057measureBRTryo0.getWidth() * NavigationSuiteScaffoldKt.NavigationSuiteScaffoldLayout_7VEDjxc$lambda$5(this.$animationProgress$delegate))), 0, 0, 12, null);
                                }
                                final Placeable placeableMo8057measureBRTryo2 = measurable3.mo8057measureBRTryo0(jM9367copyZbe2FdA$default);
                                final Alignment.Horizontal horizontal = this.$primaryActionContentHorizontalAlignment;
                                final State<Float> state = this.$animationProgress$delegate;
                                return MeasureScope.layout$default(measureScope, iM9377getMaxWidthimpl, iM9376getMaxHeightimpl, null, new Function1() { // from class: androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffoldKt$NavigationSuiteScaffoldLayout$2$1$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return NavigationSuiteScaffoldKt$NavigationSuiteScaffoldLayout$2$1.measure_3p2s80s$lambda$3(zM4587isNavigationBarGFNPO58, placeableMo8057measureBRTryo2, placeableMo8057measureBRTryo0, iM9376getMaxHeightimpl, horizontal, measureScope, iM9377getMaxWidthimpl, placeableMo8057measureBRTryo1, state, (Placeable.PlacementScope) obj);
                                    }
                                }, 4, null);
                            }
                        }
                        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
                        throw new KotlinNothingValueException();
                    }
                }
                ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
                throw new KotlinNothingValueException();
            }
        }
        ListUtilsKt.throwNoSuchElementException("Collection contains no element matching the predicate.");
        throw new KotlinNothingValueException();
    }

    static final Unit measure_3p2s80s$lambda$3(boolean z, Placeable placeable, Placeable placeable2, int i, Alignment.Horizontal horizontal, MeasureScope measureScope, int i2, Placeable placeable3, State state, Placeable.PlacementScope placementScope) {
        int width;
        if (z) {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, 0, 0, 0.0f, 4, null);
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, 0, i - ((int) (placeable2.getHeight() * NavigationSuiteScaffoldKt.NavigationSuiteScaffoldLayout_7VEDjxc$lambda$5(state))), 0.0f, 4, null);
            if (Intrinsics.areEqual(horizontal, Alignment.INSTANCE.getStart())) {
                width = measureScope.mo1625roundToPx0680j_4(NavigationSuiteScaffoldKt.PrimaryActionContentPadding);
            } else {
                width = Intrinsics.areEqual(horizontal, Alignment.INSTANCE.getCenterHorizontally()) ? (i2 - placeable3.getWidth()) / 2 : (i2 - placeable3.getWidth()) - measureScope.mo1625roundToPx0680j_4(NavigationSuiteScaffoldKt.PrimaryActionContentPadding);
            }
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable3, width, ((i - placeable3.getHeight()) - measureScope.mo1625roundToPx0680j_4(NavigationSuiteScaffoldKt.PrimaryActionContentPadding)) - ((int) (placeable2.getHeight() * NavigationSuiteScaffoldKt.NavigationSuiteScaffoldLayout_7VEDjxc$lambda$5(state))), 0.0f, 4, null);
        } else {
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable2, (int) (0.0f - (placeable2.getWidth() * (1.0f - NavigationSuiteScaffoldKt.NavigationSuiteScaffoldLayout_7VEDjxc$lambda$5(state)))), 0, 0.0f, 4, null);
            Placeable.PlacementScope.placeRelative$default(placementScope, placeable, (int) (placeable2.getWidth() * NavigationSuiteScaffoldKt.NavigationSuiteScaffoldLayout_7VEDjxc$lambda$5(state)), 0, 0.0f, 4, null);
        }
        return Unit.INSTANCE;
    }
}
