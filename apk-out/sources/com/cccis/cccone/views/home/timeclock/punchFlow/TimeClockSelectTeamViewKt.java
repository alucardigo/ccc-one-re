package com.cccis.cccone.views.home.timeclock.punchFlow;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.DividerKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchVoidReasonType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunch;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PreDefinedPunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.teamClockIn.SelectTeamItemModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.teamClockIn.SelectTeamModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.teamClockIn.SelectTeamViewModel;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeClockSelectTeamView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\u001a;\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0001¢\u0006\u0002\u0010\t\u001a#\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\r\u001a+\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003¢\u0006\u0002\u0010\u0014\u001a\"\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0002\u001a\b\u0010\u0019\u001a\u00020\u001aH\u0002\u001a\r\u0010\u001b\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u001c\u001a\r\u0010\u001d\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u001c\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u001c\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u001c\u001a\r\u0010 \u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u001c¨\u0006!²\u0006\n\u0010\"\u001a\u00020#X\u008a\u0084\u0002"}, d2 = {"TimeClockSelectTeamView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamViewModel;", "onBack", "Lkotlin/Function0;", "onClockIn", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamViewModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "TeamSelectionHeader", LinkHeader.Parameters.Title, "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "TeamSelectionRow", "item", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamItemModel;", "isSelected", "", "onSelect", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamItemModel;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "previewTeam", "id", "", "name", "previewPunch", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/TimeClockPunch;", "TimeClockSelectTeamViewDisabledPreview", "(Landroidx/compose/runtime/Composer;I)V", "TimeClockSelectTeamViewSelectedPreview", "TimeClockSelectTeamViewRoContextPreview", "TimeClockSelectTeamViewReentryPreview", "TimeClockSelectTeamViewLongNamePreview", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamModel;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockSelectTeamViewKt {
    static final Unit TeamSelectionHeader$lambda$2(String str, Function0 function0, int i, Composer composer, int i2) {
        TeamSelectionHeader(str, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TeamSelectionRow$lambda$1(SelectTeamItemModel selectTeamItemModel, boolean z, Function0 function0, int i, Composer composer, int i2) {
        TeamSelectionRow(selectTeamItemModel, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockSelectTeamView$lambda$2(SelectTeamViewModel selectTeamViewModel, Function0 function0, Function0 function1, Modifier modifier, int i, int i2, Composer composer, int i3) {
        TimeClockSelectTeamView(selectTeamViewModel, function0, function1, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit TimeClockSelectTeamViewDisabledPreview$lambda$2(int i, Composer composer, int i2) {
        TimeClockSelectTeamViewDisabledPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockSelectTeamViewLongNamePreview$lambda$2(int i, Composer composer, int i2) {
        TimeClockSelectTeamViewLongNamePreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockSelectTeamViewReentryPreview$lambda$2(int i, Composer composer, int i2) {
        TimeClockSelectTeamViewReentryPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockSelectTeamViewRoContextPreview$lambda$2(int i, Composer composer, int i2) {
        TimeClockSelectTeamViewRoContextPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockSelectTeamViewSelectedPreview$lambda$2(int i, Composer composer, int i2) {
        TimeClockSelectTeamViewSelectedPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x007c  */
    /* JADX WARN: Code duplicated, block: B:41:0x0085 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0087  */
    /* JADX WARN: Code duplicated, block: B:43:0x008c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x0103  */
    /* JADX WARN: Code duplicated, block: B:52:0x010f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0113  */
    /* JADX WARN: Code duplicated, block: B:56:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:60:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:65:0x024e  */
    /* JADX WARN: Code duplicated, block: B:68:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x0333  */
    /* JADX WARN: Code duplicated, block: B:74:0x033f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0343  */
    /* JADX WARN: Code duplicated, block: B:78:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:79:0x03be  */
    /* JADX WARN: Code duplicated, block: B:86:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:89:0x043a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0440  */
    /* JADX WARN: Code duplicated, block: B:94:0x044c  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public static final void TimeClockSelectTeamView(final SelectTeamViewModel viewModel, final Function0<Unit> onBack, Function0<Unit> onClockIn, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        final SelectTeamViewModel selectTeamViewModel;
        final Function0<Unit> function0;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        final State stateCollectAsStateWithLifecycle;
        Function0<ComposeUiNode> constructor;
        Function0<ComposeUiNode> constructor2;
        boolean zChanged;
        Object objRememberedValue;
        int i4;
        TimeClockSelectTeamViewKt$TimeClockSelectTeamView$1$1$2$1 timeClockSelectTeamViewKt$TimeClockSelectTeamView$1$1$2$1RememberedValue;
        Function0<ComposeUiNode> constructor3;
        boolean z2;
        boolean z3;
        Object objRememberedValue2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Intrinsics.checkNotNullParameter(onClockIn, "onClockIn");
        Composer composerStartRestartGroup = composer.startRestartGroup(165222749);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockSelectTeamView)N(viewModel,onBack,onClockIn,modifier)61@3055L29,63@3090L1319:TimeClockSelectTeamView.kt#7hypj7");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClockIn) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (i5 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(165222749, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamView (TimeClockSelectTeamView.kt:60)");
                }
                Modifier modifier4 = companion;
                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier4, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -533228069, "C64@3166L57,66@3233L1170:TimeClockSelectTeamView.kt#7hypj7");
                TeamSelectionHeader(TimeClockSelectTeamView$lambda$0(stateCollectAsStateWithLifecycle).getTitle(), onBack, composerStartRestartGroup, i3 & 112);
                Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1939795148, "C67@3342L358,67@3283L417,82@3947L2,77@3714L679:TimeClockSelectTeamView.kt#7hypj7");
                PaddingValues paddingValuesM2041PaddingValuesa9UjIt4$default = PaddingKt.m2041PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(88.0f), 7, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 75974431, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changedInstance(viewModel);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TimeClockSelectTeamViewKt.TimeClockSelectTeamView$lambda$1$0$0$0(stateCollectAsStateWithLifecycle, viewModel, (LazyListScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                i4 = i3;
                LazyDslKt.LazyColumn(null, null, paddingValuesM2041PaddingValuesa9UjIt4$default, false, null, null, null, false, null, (Function1) objRememberedValue, composerStartRestartGroup, 384, TypedValues.PositionType.TYPE_PERCENT_Y);
                Modifier modifierM1455backgroundbw27NRU$default2 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, null), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6624getWhite0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                Unit unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 75993435, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
                timeClockSelectTeamViewKt$TimeClockSelectTeamView$1$1$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (timeClockSelectTeamViewKt$TimeClockSelectTeamView$1$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    timeClockSelectTeamViewKt$TimeClockSelectTeamView$1$1$2$1RememberedValue = new PointerInputEventHandler() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$TimeClockSelectTeamView$1$1$2$1
                        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                        public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(timeClockSelectTeamViewKt$TimeClockSelectTeamView$1$1$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(SuspendingPointerInputFilterKt.pointerInput(modifierM1455backgroundbw27NRU$default2, unit, (PointerInputEventHandler) timeClockSelectTeamViewKt$TimeClockSelectTeamView$1$1$2$1RememberedValue), Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN4);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1692128293, "C89@4253L107,85@4050L329:TimeClockSelectTeamView.kt#7hypj7");
                String buttonTitle = TimeClockSelectTeamView$lambda$0(stateCollectAsStateWithLifecycle).getButtonTitle();
                boolean zIsButtonEnabled = TimeClockSelectTeamView$lambda$0(stateCollectAsStateWithLifecycle).isButtonEnabled();
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -331673174, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
                selectTeamViewModel = viewModel;
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(selectTeamViewModel);
                if ((i4 & 896) == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z3 = zChangedInstance | z2;
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    function0 = onClockIn;
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeClockSelectTeamViewKt.TimeClockSelectTeamView$lambda$1$0$2$0$0(selectTeamViewModel, function0);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    function0 = onClockIn;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CCCDefaultButtonKt.m10651CCCDefaultButtonA6OwG0Y(modifierFillMaxWidth$default, buttonTitle, zIsButtonEnabled, 0L, 0L, 0L, 0L, null, 0.0f, (Function0) objRememberedValue2, composerStartRestartGroup, 6, TypedValues.PositionType.TYPE_PERCENT_HEIGHT);
                composerStartRestartGroup = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier4;
            } else {
                selectTeamViewModel = viewModel;
                function0 = onClockIn;
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function0<Unit> function1 = function0;
                final SelectTeamViewModel selectTeamViewModel2 = selectTeamViewModel;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeClockSelectTeamViewKt.TimeClockSelectTeamView$lambda$2(selectTeamViewModel2, onBack, function1, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (i5 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(165222749, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamView (TimeClockSelectTeamView.kt:60)");
            }
            Modifier modifier5 = companion;
            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            Modifier modifierM1455backgroundbw27NRU$default3 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(modifier5, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -533228069, "C64@3166L57,66@3233L1170:TimeClockSelectTeamView.kt#7hypj7");
            TeamSelectionHeader(TimeClockSelectTeamView$lambda$0(stateCollectAsStateWithLifecycle).getTitle(), onBack, composerStartRestartGroup, i3 & 112);
            Modifier modifierWeight$default2 = ColumnScope.weight$default(columnScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierWeight$default2);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1939795148, "C67@3342L358,67@3283L417,82@3947L2,77@3714L679:TimeClockSelectTeamView.kt#7hypj7");
            PaddingValues paddingValuesM2041PaddingValuesa9UjIt4$default2 = PaddingKt.m2041PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(88.0f), 7, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 75974431, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changedInstance(viewModel);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TimeClockSelectTeamViewKt.TimeClockSelectTeamView$lambda$1$0$0$0(stateCollectAsStateWithLifecycle, viewModel, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TimeClockSelectTeamViewKt.TimeClockSelectTeamView$lambda$1$0$0$0(stateCollectAsStateWithLifecycle, viewModel, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            i4 = i3;
            LazyDslKt.LazyColumn(null, null, paddingValuesM2041PaddingValuesa9UjIt4$default2, false, null, null, null, false, null, (Function1) objRememberedValue, composerStartRestartGroup, 384, TypedValues.PositionType.TYPE_PERCENT_Y);
            Modifier modifierM1455backgroundbw27NRU$default4 = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(boxScopeInstance3.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, null), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6624getWhite0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
            Unit unit2 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 75993435, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
            timeClockSelectTeamViewKt$TimeClockSelectTeamView$1$1$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (timeClockSelectTeamViewKt$TimeClockSelectTeamView$1$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                timeClockSelectTeamViewKt$TimeClockSelectTeamView$1$1$2$1RememberedValue = new PointerInputEventHandler() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$TimeClockSelectTeamView$1$1$2$1
                    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
                    public final Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(timeClockSelectTeamViewKt$TimeClockSelectTeamView$1$1$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM2045paddingVpY3zN5 = PaddingKt.m2045paddingVpY3zN4(SuspendingPointerInputFilterKt.pointerInput(modifierM1455backgroundbw27NRU$default4, unit2, (PointerInputEventHandler) timeClockSelectTeamViewKt$TimeClockSelectTeamView$1$1$2$1RememberedValue), Dp.m9424constructorimpl(16.0f), Dp.m9424constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN5);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1692128293, "C89@4253L107,85@4050L329:TimeClockSelectTeamView.kt#7hypj7");
            String buttonTitle2 = TimeClockSelectTeamView$lambda$0(stateCollectAsStateWithLifecycle).getButtonTitle();
            boolean zIsButtonEnabled2 = TimeClockSelectTeamView$lambda$0(stateCollectAsStateWithLifecycle).isButtonEnabled();
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -331673174, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
            selectTeamViewModel = viewModel;
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(selectTeamViewModel);
            if ((i4 & 896) == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            z3 = zChangedInstance2 | z2;
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z3) {
                function0 = onClockIn;
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockSelectTeamViewKt.TimeClockSelectTeamView$lambda$1$0$2$0$0(selectTeamViewModel, function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                function0 = onClockIn;
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockSelectTeamViewKt.TimeClockSelectTeamView$lambda$1$0$2$0$0(selectTeamViewModel, function0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CCCDefaultButtonKt.m10651CCCDefaultButtonA6OwG0Y(modifierFillMaxWidth$default2, buttonTitle2, zIsButtonEnabled2, 0L, 0L, 0L, 0L, null, 0.0f, (Function0) objRememberedValue2, composerStartRestartGroup, 6, TypedValues.PositionType.TYPE_PERCENT_HEIGHT);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier5;
        } else {
            selectTeamViewModel = viewModel;
            function0 = onClockIn;
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function0 function2 = function0;
            final SelectTeamViewModel selectTeamViewModel3 = selectTeamViewModel;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectTeamViewKt.TimeClockSelectTeamView$lambda$2(selectTeamViewModel3, onBack, function2, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockSelectTeamView$lambda$1$0$0$0(final State state, final SelectTeamViewModel selectTeamViewModel, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<SelectTeamItemModel> teams = TimeClockSelectTeamView$lambda$0(state).getTeams();
        final Function1 function1 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TimeClockSelectTeamViewKt.TimeClockSelectTeamView$lambda$1$0$0$0$0((SelectTeamItemModel) obj);
            }
        };
        final TimeClockSelectTeamViewKt$TimeClockSelectTeamView$lambda$1$0$0$0$$inlined$items$default$1 timeClockSelectTeamViewKt$TimeClockSelectTeamView$lambda$1$0$0$0$$inlined$items$default$1 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$TimeClockSelectTeamView$lambda$1$0$0$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(SelectTeamItemModel selectTeamItemModel) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((SelectTeamItemModel) obj);
            }
        };
        LazyColumn.items(teams.size(), new Function1<Integer, Object>() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$TimeClockSelectTeamView$lambda$1$0$0$0$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(teams.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$TimeClockSelectTeamView$lambda$1$0$0$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return timeClockSelectTeamViewKt$TimeClockSelectTeamView$lambda$1$0$0$0$$inlined$items$default$1.invoke(teams.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$TimeClockSelectTeamView$lambda$1$0$0$0$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                SelectTeamItemModel selectedTeam;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                boolean z = true;
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final SelectTeamItemModel selectTeamItemModel = (SelectTeamItemModel) teams.get(i);
                composer.startReplaceGroup(-1285109876);
                ComposerKt.sourceInformation(composer, "CN(item)*72@3607L38,69@3426L242:TimeClockSelectTeamView.kt#7hypj7");
                if (!selectTeamItemModel.isSelected() && ((selectedTeam = TimeClockSelectTeamViewKt.TimeClockSelectTeamView$lambda$0(state).getSelectedTeam()) == null || selectTeamItemModel.getId() != selectedTeam.getId())) {
                    z = false;
                }
                ComposerKt.sourceInformationMarkerStart(composer, 374192427, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(selectTeamViewModel) | composer.changedInstance(selectTeamItemModel);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final SelectTeamViewModel selectTeamViewModel2 = selectTeamViewModel;
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$TimeClockSelectTeamView$1$1$1$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            selectTeamViewModel2.updateSelectedTeam(selectTeamItemModel);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                TimeClockSelectTeamViewKt.TeamSelectionRow(selectTeamItemModel, z, (Function0) objRememberedValue, composer, 0);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object TimeClockSelectTeamView$lambda$1$0$0$0$0(SelectTeamItemModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockSelectTeamView$lambda$1$0$2$0$0(SelectTeamViewModel selectTeamViewModel, Function0 function0) {
        selectTeamViewModel.updatePunch();
        function0.invoke();
        return Unit.INSTANCE;
    }

    private static final void TeamSelectionHeader(final String str, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(51964669);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TeamSelectionHeader)N(title,onBack)104@4509L366,115@4880L601,132@5486L46:TimeClockSelectTeamView.kt#7hypj7");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i3 = i2;
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(51964669, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TeamSelectionHeader (TimeClockSelectTeamView.kt:103)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1426687569, "C105@4614L30,106@4653L178,113@4840L29:TimeClockSelectTeamView.kt#7hypj7");
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), composerStartRestartGroup, 6);
            BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape()), Dp.m9424constructorimpl(5.0f)), Dp.m9424constructorimpl(45.0f)), ColorKt.getGrey62(), null, 2, null), composerStartRestartGroup, 0);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(4.0f)), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(44.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2076height3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 278535042, "C116@4933L326,124@5268L207:TimeClockSelectTeamView.kt#7hypj7");
            IconButtonKt.IconButton(function0, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), false, null, null, null, ComposableSingletons$TimeClockSelectTeamViewKt.INSTANCE.m11042getLambda$1004003423$androidApp(), composerStartRestartGroup, ((i3 >> 3) & 14) | 1572864, 60);
            TextKt.m4297TextNvy7gAk(str, boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenter()), ColorKt.getSecondaryText(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, (i3 & 14) | 1597824, 0, 262056);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DividerKt.m3023DivideroMI9zvI(null, ColorKt.getDividerGrey(), Dp.m9424constructorimpl(1.0f), 0.0f, composerStartRestartGroup, 432, 9);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectTeamViewKt.TeamSelectionHeader$lambda$2(str, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TeamSelectionRow(final SelectTeamItemModel selectTeamItemModel, final boolean z, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1595364802);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TeamSelectionRow)N(item,isSelected,onSelect)151@6106L109,156@6301L207,143@5806L702:TimeClockSelectTeamView.kt#7hypj7");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(selectTeamItemModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1595364802, i2, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TeamSelectionRow (TimeClockSelectTeamView.kt:140)");
            }
            long primaryBlue = z ? ColorKt.getPrimaryBlue() : Color.INSTANCE.m6624getWhite0d7_KjU();
            ButtonKt.Button(function0, SizeKt.m2078heightInVpY3zN4$default(PaddingKt.m2045paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(6.0f)), Dp.m9424constructorimpl(56.0f), 0.0f, 2, null), false, RectangleShapeKt.getRectangleShape(), ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(primaryBlue, z ? Color.INSTANCE.m6624getWhite0d7_KjU() : ColorKt.getPrimaryText(), 0L, 0L, composerStartRestartGroup, ButtonDefaults.$stable << 12, 12), null, BorderStrokeKt.m1481BorderStrokecXLIe8U(Dp.m9424constructorimpl(1.0f), ColorKt.getPrimaryBlue()), PaddingKt.m2038PaddingValuesYgX7TsA(Dp.m9424constructorimpl(12.0f), Dp.m9424constructorimpl(10.0f)), null, ComposableLambdaKt.rememberComposableLambda(-996252114, true, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TimeClockSelectTeamViewKt.TeamSelectionRow$lambda$0(selectTeamItemModel, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 6) & 14) | 819465264, 292);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectTeamViewKt.TeamSelectionRow$lambda$1(selectTeamItemModel, z, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit TeamSelectionRow$lambda$0(SelectTeamItemModel selectTeamItemModel, RowScope Button, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C157@6311L191:TimeClockSelectTeamView.kt#7hypj7");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(Button) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-996252114, i2, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TeamSelectionRow.<anonymous> (TimeClockSelectTeamView.kt:157)");
            }
            TextKt.m4297TextNvy7gAk(selectTeamItemModel.getName(), RowScope.weight$default(Button, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, null, TextUnitKt.getSp(16), null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 2, 0, null, null, composer, 24576, 24960, 241644);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static /* synthetic */ SelectTeamItemModel previewTeam$default(int i, String str, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return previewTeam(i, str, z);
    }

    private static final SelectTeamItemModel previewTeam(int i, String str, boolean z) {
        return new SelectTeamItemModel(i, str, z);
    }

    private static final TimeClockPunch previewPunch() {
        return new TimeClockPunch(new PunchTypeItem((String) null, (Long) null, (Long) null, "Default Punch Type", PunchType.Work, (Long) null, (Long) null, (List) null, (EligibleTeam) null, false, false, false, false, (PunchVoidReasonType) null, (List) null, (String) null, (String) null, (PreDefinedPunchType) null, 262119, (DefaultConstructorMarker) null));
    }

    private static final void TimeClockSelectTeamViewDisabledPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1829183385);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockSelectTeamViewDisabledPreview)181@7177L2,182@7201L2,176@6928L282:TimeClockSelectTeamView.kt#7hypj7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1829183385, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewDisabledPreview (TimeClockSelectTeamView.kt:175)");
            }
            SelectTeamViewModel selectTeamViewModel = new SelectTeamViewModel(new SelectTeamModel(CollectionsKt.listOf((Object[]) new SelectTeamItemModel[]{previewTeam$default(1, "Body", false, 4, null), previewTeam$default(2, "Paint", false, 4, null), previewTeam$default(3, "Frame", false, 4, null)}), (SelectTeamItemModel) null, (String) null, false, false, 30, (DefaultConstructorMarker) null), previewPunch());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1203599319, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1203598551, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeClockSelectTeamView(selectTeamViewModel, function0, (Function0) objRememberedValue2, null, composerStartRestartGroup, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectTeamViewKt.TimeClockSelectTeamViewDisabledPreview$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TimeClockSelectTeamViewSelectedPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1989517272);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockSelectTeamViewSelectedPreview)200@7810L2,201@7834L2,190@7391L452:TimeClockSelectTeamView.kt#7hypj7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1989517272, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewSelectedPreview (TimeClockSelectTeamView.kt:188)");
            }
            SelectTeamItemModel selectTeamItemModelPreviewTeam$default = previewTeam$default(2, "Paint", false, 4, null);
            SelectTeamViewModel selectTeamViewModel = new SelectTeamViewModel(new SelectTeamModel(CollectionsKt.listOf((Object[]) new SelectTeamItemModel[]{previewTeam$default(1, "Body", false, 4, null), SelectTeamItemModel.copy$default(selectTeamItemModelPreviewTeam$default, 0, null, true, 3, null), previewTeam$default(3, "Frame", false, 4, null)}), selectTeamItemModelPreviewTeam$default, "CLOCK INTO TEAM", true, false, 16, (DefaultConstructorMarker) null), previewPunch());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -665635254, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -665634486, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeClockSelectTeamView(selectTeamViewModel, function0, (Function0) objRememberedValue2, null, composerStartRestartGroup, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectTeamViewKt.TimeClockSelectTeamViewSelectedPreview$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TimeClockSelectTeamViewRoContextPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(1162309299);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockSelectTeamViewRoContextPreview)219@8452L2,220@8476L2,209@8025L460:TimeClockSelectTeamView.kt#7hypj7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1162309299, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewRoContextPreview (TimeClockSelectTeamView.kt:207)");
            }
            SelectTeamItemModel selectTeamItemModelPreviewTeam$default = previewTeam$default(3, "Frame", false, 4, null);
            SelectTeamViewModel selectTeamViewModel = new SelectTeamViewModel(new SelectTeamModel(CollectionsKt.listOf((Object[]) new SelectTeamItemModel[]{previewTeam$default(1, "Body", false, 4, null), previewTeam$default(2, "Paint", false, 4, null), SelectTeamItemModel.copy$default(selectTeamItemModelPreviewTeam$default, 0, null, true, 3, null)}), selectTeamItemModelPreviewTeam$default, "CLOCK INTO 2 ROS & TEAM", true, false, 16, (DefaultConstructorMarker) null), previewPunch());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 287756085, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 287756853, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeClockSelectTeamView(selectTeamViewModel, function0, (Function0) objRememberedValue2, null, composerStartRestartGroup, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectTeamViewKt.TimeClockSelectTeamViewRoContextPreview$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TimeClockSelectTeamViewReentryPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1920694490);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockSelectTeamViewReentryPreview)238@9075L2,239@9099L2,228@8665L443:TimeClockSelectTeamView.kt#7hypj7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1920694490, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewReentryPreview (TimeClockSelectTeamView.kt:226)");
            }
            SelectTeamViewModel selectTeamViewModel = new SelectTeamViewModel(new SelectTeamModel(CollectionsKt.listOf((Object[]) new SelectTeamItemModel[]{previewTeam$default(1, "Body", false, 4, null), previewTeam$default(2, "Paint", false, 4, null), previewTeam$default(3, "Frame", false, 4, null)}), previewTeam$default(2, "Paint", false, 4, null), "CLOCK INTO TEAM", true, false, 16, (DefaultConstructorMarker) null), previewPunch());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1048548488, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1048549256, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeClockSelectTeamView(selectTeamViewModel, function0, (Function0) objRememberedValue2, null, composerStartRestartGroup, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectTeamViewKt.TimeClockSelectTeamViewReentryPreview$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TimeClockSelectTeamViewLongNamePreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-487957220);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockSelectTeamViewLongNamePreview)257@9660L2,258@9684L2,246@9246L447:TimeClockSelectTeamView.kt#7hypj7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-487957220, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewLongNamePreview (TimeClockSelectTeamView.kt:245)");
            }
            SelectTeamViewModel selectTeamViewModel = new SelectTeamViewModel(new SelectTeamModel(CollectionsKt.listOf((Object[]) new SelectTeamItemModel[]{previewTeam$default(1, "Structural Repair and Advanced Aluminum Reconditioning Team", false, 4, null), previewTeam$default(2, "Paint", false, 4, null), previewTeam$default(3, "Frame", false, 4, null)}), (SelectTeamItemModel) null, (String) null, false, false, 30, (DefaultConstructorMarker) null), previewPunch());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -775438274, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -775437506, "CC(remember):TimeClockSelectTeamView.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeClockSelectTeamView(selectTeamViewModel, function0, (Function0) objRememberedValue2, null, composerStartRestartGroup, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockSelectTeamViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockSelectTeamViewKt.TimeClockSelectTeamViewLongNamePreview$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelectTeamModel TimeClockSelectTeamView$lambda$0(State<SelectTeamModel> state) {
        return state.getValue();
    }
}
