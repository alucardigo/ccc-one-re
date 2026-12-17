package com.cccis.cccone.views.home.timeclock.content;

import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockRingModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockRingViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockSegment;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeClockWorkProgressView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\u0010\u000e\u001a\u001f\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\f\u001a\u00020\rH\u0003¢\u0006\u0002\u0010\u0012\u001a\r\u0010\u0013\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u0014\u001a\r\u0010\u0015\u001a\u00020\tH\u0003¢\u0006\u0002\u0010\u0014\"\u0010\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0002\"\u0010\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006\"\u0010\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0016²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002"}, d2 = {"workProgressStroke", "Landroidx/compose/ui/unit/Dp;", "F", "workProgressSpacing", "workProgressBreak", "Landroidx/compose/ui/graphics/Color;", "J", "workProgressTrack", "TimeClockWorkProgressView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingViewModel;", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingViewModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "TimeClockWorkProgressRing", "model", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingModel;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockRingModel;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "TimeClockWorkProgressInnerPreview", "(Landroidx/compose/runtime/Composer;I)V", "TimeClockWorkProgressOverflowPreview", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockWorkProgressViewKt {
    private static final float workProgressStroke = Dp.m9424constructorimpl(8.0f);
    private static final float workProgressSpacing = Dp.m9424constructorimpl(6.0f);
    private static final long workProgressBreak = ColorKt.Color(4294278144L);
    private static final long workProgressTrack = ColorKt.Color(4293256682L);

    static final Unit TimeClockWorkProgressInnerPreview$lambda$0(int i, Composer composer, int i2) {
        TimeClockWorkProgressInnerPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockWorkProgressOverflowPreview$lambda$0(int i, Composer composer, int i2) {
        TimeClockWorkProgressOverflowPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockWorkProgressRing$lambda$1(TimeClockRingModel timeClockRingModel, Modifier modifier, int i, int i2, Composer composer, int i3) {
        TimeClockWorkProgressRing(timeClockRingModel, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit TimeClockWorkProgressView$lambda$1(TimeClockRingViewModel timeClockRingViewModel, Modifier modifier, int i, int i2, Composer composer, int i3) {
        TimeClockWorkProgressView(timeClockRingViewModel, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void TimeClockWorkProgressView(final TimeClockRingViewModel viewModel, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(1420967982);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockWorkProgressView)N(viewModel,modifier)31@1442L29,32@1476L42:TimeClockWorkProgressView.kt#j2e5ja");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1420967982, i3, -1, "com.cccis.cccone.views.home.timeclock.content.TimeClockWorkProgressView (TimeClockWorkProgressView.kt:30)");
            }
            TimeClockWorkProgressRing(TimeClockWorkProgressView$lambda$0(FlowExtKt.collectAsStateWithLifecycle(viewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7)), modifier, composerStartRestartGroup, i3 & 112, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockWorkProgressViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockWorkProgressViewKt.TimeClockWorkProgressView$lambda$1(viewModel, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TimeClockWorkProgressRing(final TimeClockRingModel timeClockRingModel, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1890255768);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockWorkProgressRing)N(model,modifier)40@1675L2180,40@1647L2208:TimeClockWorkProgressView.kt#j2e5ja");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(timeClockRingModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1890255768, i3, -1, "com.cccis.cccone.views.home.timeclock.content.TimeClockWorkProgressRing (TimeClockWorkProgressView.kt:39)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 235379596, "CC(remember):TimeClockWorkProgressView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(timeClockRingModel);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockWorkProgressViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TimeClockWorkProgressViewKt.TimeClockWorkProgressRing$lambda$0$0(timeClockRingModel, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CanvasKt.Canvas(modifier, (Function1) objRememberedValue, composerStartRestartGroup, (i3 >> 3) & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockWorkProgressViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockWorkProgressViewKt.TimeClockWorkProgressRing$lambda$1(timeClockRingModel, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockWorkProgressRing$lambda$0$0(TimeClockRingModel timeClockRingModel, DrawScope Canvas) {
        DrawScope drawScope;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f = Canvas.mo1631toPx0680j_4(workProgressStroke);
        float f2 = Canvas.mo1631toPx0680j_4(workProgressSpacing);
        float fM6393getMinDimensionimpl = Size.m6393getMinDimensionimpl(Canvas.mo7161getSizeNHjbRc());
        boolean zIsEmpty = timeClockRingModel.getOverflowSegmentPositions().isEmpty();
        if (zIsEmpty) {
            drawScope = Canvas;
        } else {
            Pair<Offset, Size> pairTimeClockWorkProgressRing$lambda$0$0$arcBounds = TimeClockWorkProgressRing$lambda$0$0$arcBounds(fM6393getMinDimensionimpl, Canvas, f / 2.0f);
            long jM6335unboximpl = pairTimeClockWorkProgressRing$lambda$0$0$arcBounds.component1().m6335unboximpl();
            long jM6399unboximpl = pairTimeClockWorkProgressRing$lambda$0$0$arcBounds.component2().m6399unboximpl();
            drawScope = Canvas;
            TimeClockWorkProgressRing$lambda$0$0$drawTrack(drawScope, f, jM6335unboximpl, jM6399unboximpl);
            TimeClockWorkProgressRing$lambda$0$0$drawSegments(drawScope, f, timeClockRingModel.getOverflowSegmentPositions(), jM6335unboximpl, jM6399unboximpl);
        }
        float f3 = f / 2.0f;
        if (!zIsEmpty) {
            f3 = f3 + f + f2;
        }
        Pair<Offset, Size> pairTimeClockWorkProgressRing$lambda$0$0$arcBounds2 = TimeClockWorkProgressRing$lambda$0$0$arcBounds(fM6393getMinDimensionimpl, drawScope, f3);
        long jM6335unboximpl2 = pairTimeClockWorkProgressRing$lambda$0$0$arcBounds2.component1().m6335unboximpl();
        long jM6399unboximpl2 = pairTimeClockWorkProgressRing$lambda$0$0$arcBounds2.component2().m6399unboximpl();
        TimeClockWorkProgressRing$lambda$0$0$drawTrack(drawScope, f, jM6335unboximpl2, jM6399unboximpl2);
        TimeClockWorkProgressRing$lambda$0$0$drawSegments(drawScope, f, timeClockRingModel.getSegmentPositions(), jM6335unboximpl2, jM6399unboximpl2);
        return Unit.INSTANCE;
    }

    private static final Pair<Offset, Size> TimeClockWorkProgressRing$lambda$0$0$arcBounds(float f, DrawScope drawScope, float f2) {
        float f3 = f - (f2 * 2.0f);
        float fIntBitsToFloat = ((Float.intBitsToFloat((int) (drawScope.mo7161getSizeNHjbRc() >> 32)) - f) / 2.0f) + f2;
        return TuplesKt.to(Offset.m6314boximpl(Offset.m6317constructorimpl((((long) Float.floatToRawIntBits(((Float.intBitsToFloat((int) (drawScope.mo7161getSizeNHjbRc() & 4294967295L)) - f) / 2.0f) + f2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32))), Size.m6382boximpl(Size.m6385constructorimpl((((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L))));
    }

    private static final void TimeClockWorkProgressRing$lambda$0$0$drawTrack(DrawScope drawScope, float f, long j, long j2) {
        DrawScope.m7140drawArcyD3GUKo$default(drawScope, workProgressTrack, 0.0f, 360.0f, false, j, j2, 0.0f, new Stroke(f, 0.0f, StrokeCap.INSTANCE.m6961getButtKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
    }

    private static final void TimeClockWorkProgressRing$lambda$0$0$drawSegments(DrawScope drawScope, float f, List<TimeClockSegment> list, long j, long j2) {
        for (TimeClockSegment timeClockSegment : list) {
            if (timeClockSegment.getEndPosition() > timeClockSegment.getStartPosition()) {
                DrawScope.m7140drawArcyD3GUKo$default(drawScope, timeClockSegment.getPunchCategoryType() == PunchType.Break ? workProgressBreak : com.cccis.cccone.app.ui.compose.theme.ColorKt.getGreen(), (((float) timeClockSegment.getStartPosition()) * 360.0f) - 90.0f, ((float) (timeClockSegment.getEndPosition() - timeClockSegment.getStartPosition())) * 360.0f, false, j, j2, 0.0f, new Stroke(f, 0.0f, StrokeCap.INSTANCE.m6961getButtKaPHkGw(), 0, null, 26, null), null, 0, 832, null);
            }
        }
    }

    private static final void TimeClockWorkProgressInnerPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1089367193);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockWorkProgressInnerPreview)97@3957L525:TimeClockWorkProgressView.kt#j2e5ja");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1089367193, i, -1, "com.cccis.cccone.views.home.timeclock.content.TimeClockWorkProgressInnerPreview (TimeClockWorkProgressView.kt:96)");
            }
            TimeClockWorkProgressRing(new TimeClockRingModel(CollectionsKt.listOf((Object[]) new TimeClockSegment[]{new TimeClockSegment(PunchType.Work, "work", 0.0d, 0.25d, 0.25d), new TimeClockSegment(PunchType.Break, "break", 0.25d, 0.42d, 0.17d), new TimeClockSegment(PunchType.Repair, "repair", 0.42d, 0.7d, 0.28d), new TimeClockSegment(PunchType.Work, "zero", 0.7d, 0.7d, 0.0d)}), (List) null, 30240L, 2, (DefaultConstructorMarker) null), SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(110.0f)), composerStartRestartGroup, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockWorkProgressViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockWorkProgressViewKt.TimeClockWorkProgressInnerPreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TimeClockWorkProgressOverflowPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-834767303);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockWorkProgressOverflowPreview)114@4587L682:TimeClockWorkProgressView.kt#j2e5ja");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-834767303, i, -1, "com.cccis.cccone.views.home.timeclock.content.TimeClockWorkProgressOverflowPreview (TimeClockWorkProgressView.kt:113)");
            }
            TimeClockWorkProgressRing(new TimeClockRingModel(CollectionsKt.listOf((Object[]) new TimeClockSegment[]{new TimeClockSegment(PunchType.Work, "work", 0.0d, 0.45d, 0.45d), new TimeClockSegment(PunchType.Break, "break", 0.45d, 0.78d, 0.33d), new TimeClockSegment(PunchType.Repair, "repair", 0.78d, 1.0d, 0.22d)}), CollectionsKt.listOf((Object[]) new TimeClockSegment[]{new TimeClockSegment(PunchType.Work, "overflow-work", 0.0d, 0.26d, 0.26d), new TimeClockSegment(PunchType.Break, "overflow-break", 0.26d, 0.46d, 0.2d)}), 63072L), SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(110.0f)), composerStartRestartGroup, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.content.TimeClockWorkProgressViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockWorkProgressViewKt.TimeClockWorkProgressOverflowPreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final TimeClockRingModel TimeClockWorkProgressView$lambda$0(State<TimeClockRingModel> state) {
        return state.getValue();
    }
}
