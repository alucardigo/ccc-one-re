package com.cccis.cccone.views.home.timeclock.detail;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.EligibleTeam;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchVoidReasonType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PreDefinedPunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.ClockOutPunchHistoryItemModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.IPunchHistoryItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.PunchHistoryAlert;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.PunchHistoryAlertSeverity;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.PunchHistoryItemModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeCardDetailCalendarDateItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.TimeGapPunchHistoryItemModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.emptyHistoryAndError.PunchHistoryEmptyModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.emptyHistoryAndError.PunchHistoryErrorModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.roPunchHistoryDetail.ROPunchHistoryDetailItemModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.roPunchHistoryDetail.ROPunchHistoryDetailModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timecardDetail.roPunchHistoryDetail.ROPunchHistoryDetailViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: DetailPreviews.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u0003\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002\u001ah\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\n2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u000fH\u0000\u001a\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005H\u0000\u001a\b\u0010\u0018\u001a\u00020\u0019H\u0000\u001a\r\u0010\u001a\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u001b\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u001c\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u001d\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\r\u0010\u001f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\r\u0010 \u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\r\u0010!\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\r\u0010\"\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002\u001a\r\u0010#\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0002¨\u0006$"}, d2 = {"TimeCardDetailViewPreview", "", "(Landroidx/compose/runtime/Composer;I)V", "ROPunchHistoryDetailViewPreview", "samplePunchHistoryItems", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/IPunchHistoryItem;", "samplePunchHistoryItem", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryItemModel;", "id", "", "name", "punchType", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/domainObjects/PunchType;", "isPaid", "", "punchInTime", "duration", "note", "alert", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/PunchHistoryAlert;", "hasRepairOrders", "sampleCalendarItems", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/TimeCardDetailCalendarDateItem;", "sampleROPunchHistoryDetailItem", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timecardDetail/roPunchHistoryDetail/ROPunchHistoryDetailItemModel;", "PunchHistoryItemViewPreview", "PunchHistoryBreakItemViewPreview", "ClockOutPunchHistoryItemViewPreview", "TimeGapPunchHistoryItemViewPreview", "PunchHistoryEmptyViewPreview", "PunchHistoryErrorViewPreview", "PunchHistoryViewPreview", "ROPunchHistoryDetailItemViewPreview", "TimeCardDetailDateTabViewPreview", "TimeCardDetailDateTabBarViewPreview", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class DetailPreviewsKt {
    static final Unit ClockOutPunchHistoryItemViewPreview$lambda$0(int i, Composer composer, int i2) {
        ClockOutPunchHistoryItemViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PunchHistoryBreakItemViewPreview$lambda$0(int i, Composer composer, int i2) {
        PunchHistoryBreakItemViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PunchHistoryEmptyViewPreview$lambda$0(int i, Composer composer, int i2) {
        PunchHistoryEmptyViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PunchHistoryErrorViewPreview$lambda$1(int i, Composer composer, int i2) {
        PunchHistoryErrorViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PunchHistoryItemViewPreview$lambda$1(int i, Composer composer, int i2) {
        PunchHistoryItemViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PunchHistoryViewPreview$lambda$1(int i, Composer composer, int i2) {
        PunchHistoryViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ROPunchHistoryDetailItemViewPreview$lambda$0(int i, Composer composer, int i2) {
        ROPunchHistoryDetailItemViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ROPunchHistoryDetailViewPreview$lambda$1(int i, Composer composer, int i2) {
        ROPunchHistoryDetailViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeCardDetailDateTabBarViewPreview$lambda$1(int i, Composer composer, int i2) {
        TimeCardDetailDateTabBarViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeCardDetailDateTabViewPreview$lambda$0(int i, Composer composer, int i2) {
        TimeCardDetailDateTabViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeCardDetailViewPreview$lambda$1(int i, Composer composer, int i2) {
        TimeCardDetailViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeGapPunchHistoryItemViewPreview$lambda$0(int i, Composer composer, int i2) {
        TimeGapPunchHistoryItemViewPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    private static final void TimeCardDetailViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(910157253);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeCardDetailViewPreview)35@2536L1575:DetailPreviews.kt#4ah4c0");
        if (composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(910157253, i, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailViewPreview (DetailPreviews.kt:34)");
            }
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1455backgroundbw27NRU$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -410354948, "C40@2683L2,40@2700L2,40@2653L50,43@2814L2,41@2712L115,45@2836L1269:DetailPreviews.kt#4ah4c0");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -567427075, "CC(remember):DetailPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -567426531, "CC(remember):DetailPreviews.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeCardDetailViewKt.TimeCardDetailHeader(function0, (Function0) objRememberedValue2, composerStartRestartGroup, 54);
            List<TimeCardDetailCalendarDateItem> listSampleCalendarItems = sampleCalendarItems();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -567422883, "CC(remember):DetailPreviews.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DetailPreviewsKt.TimeCardDetailViewPreview$lambda$0$2$0((TimeCardDetailCalendarDateItem) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DetailHistoryViewsKt.TimeCardDetailDateTabBarView(listSampleCalendarItems, (Function1) objRememberedValue3, null, composerStartRestartGroup, 48, 4);
            Modifier modifierM2047paddingqDBjuR0 = PaddingKt.m2047paddingqDBjuR0(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(13.0f), Dp.m9424constructorimpl(20.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2047paddingqDBjuR0);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1758047197, "C76@4078L2,51@3040L1055:DetailPreviews.kt#4ah4c0");
            List listListOf = CollectionsKt.listOf((Object[]) new IPunchHistoryItem[]{samplePunchHistoryItem$default("clocked_in", "2 Repair Orders", PunchType.Work, false, null, null, null, null, false, TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null), samplePunchHistoryItem$default("break", "Lunch (30 min)", PunchType.Break, false, "12:10 PM", "18m", null, null, false, 456, null), new TimeGapPunchHistoryItemModel("gap", "Time Gap", "2:04 PM", "2:21 PM"), new ClockOutPunchHistoryItemModel("clock-out", "Clocked Out", "5:32 PM")});
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -56679037, "CC(remember):DetailPreviews.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DetailPreviewsKt.TimeCardDetailViewPreview$lambda$0$3$0$0((PunchHistoryItemModel) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DetailHistoryViewsKt.PunchHistoryView(listListOf, (Function1) objRememberedValue4, null, composerStartRestartGroup, 48, 4);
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
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailPreviewsKt.TimeCardDetailViewPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeCardDetailViewPreview$lambda$0$2$0(TimeCardDetailCalendarDateItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeCardDetailViewPreview$lambda$0$3$0$0(PunchHistoryItemModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final void ROPunchHistoryDetailViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-571445057);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ROPunchHistoryDetailViewPreview)99@4803L2,85@4242L570:DetailPreviews.kt#4ah4c0");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-571445057, i, -1, "com.cccis.cccone.views.home.timeclock.detail.ROPunchHistoryDetailViewPreview (DetailPreviews.kt:84)");
            }
            ROPunchHistoryDetailViewModel rOPunchHistoryDetailViewModel = new ROPunchHistoryDetailViewModel(new ROPunchHistoryDetailModel(CollectionsKt.listOf((Object[]) new ROPunchHistoryDetailItemModel[]{sampleROPunchHistoryDetailItem(), new ROPunchHistoryDetailItemModel(1002L, (String) null, "456790", "2020 Toyota Camry", (String) null, "Refinish Labor", 18, (DefaultConstructorMarker) null)}), (String) null, 2, (DefaultConstructorMarker) null));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 597133473, "CC(remember):DetailPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeCardDetailViewKt.ROPunchHistoryDetailView(rOPunchHistoryDetailViewModel, (Function0) objRememberedValue, composerStartRestartGroup, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailPreviewsKt.ROPunchHistoryDetailViewPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final List<IPunchHistoryItem> samplePunchHistoryItems() {
        return CollectionsKt.listOf((Object[]) new IPunchHistoryItem[]{samplePunchHistoryItem$default(null, "2 Repair Orders", null, false, null, null, null, null, true, 253, null), samplePunchHistoryItem$default("break", "Unusually Long Name Break Type for testing purposes", PunchType.Break, false, "12:10 PM", "18m", null, null, false, 448, null), new TimeGapPunchHistoryItemModel("gap", "Time Gap", "2:04 PM", "2:21 PM"), new ClockOutPunchHistoryItemModel("clock-out", "Clocked Out", "5:32 PM")});
    }

    public static /* synthetic */ PunchHistoryItemModel samplePunchHistoryItem$default(String str, String str2, PunchType punchType, boolean z, String str3, String str4, String str5, PunchHistoryAlert punchHistoryAlert, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "work";
        }
        if ((i & 2) != 0) {
            str2 = "Repair Order";
        }
        if ((i & 4) != 0) {
            punchType = PunchType.Repair;
        }
        if ((i & 8) != 0) {
            z = true;
        }
        if ((i & 16) != 0) {
            str3 = "8:04 AM";
        }
        if ((i & 32) != 0) {
            str4 = "3h 12m";
        }
        if ((i & 64) != 0) {
            str5 = null;
        }
        if ((i & 128) != 0) {
            punchHistoryAlert = null;
        }
        if ((i & 256) != 0) {
            z2 = false;
        }
        boolean z3 = z2;
        PunchHistoryAlert punchHistoryAlert2 = punchHistoryAlert;
        String str6 = str5;
        String str7 = str4;
        String str8 = str3;
        boolean z4 = z;
        return samplePunchHistoryItem(str, str2, punchType, z4, str8, str7, str6, punchHistoryAlert2, z3);
    }

    public static final PunchHistoryItemModel samplePunchHistoryItem(String id, String name, PunchType punchType, boolean z, String punchInTime, String str, String str2, PunchHistoryAlert punchHistoryAlert, boolean z2) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(punchType, "punchType");
        Intrinsics.checkNotNullParameter(punchInTime, "punchInTime");
        return new PunchHistoryItemModel(id, name, new PunchTypeItem(id, (Long) null, (Long) null, name, punchType, (Long) null, (Long) null, (List) null, (EligibleTeam) null, false, z, Intrinsics.areEqual(id, "work"), false, (PunchVoidReasonType) null, (List) null, "2026-07-07T08:04:00Z", (String) null, punchType == PunchType.Repair ? PreDefinedPunchType.RepairOrders : null, 95206, (DefaultConstructorMarker) null), punchInTime, str, "CCC Demo Repair", str2, punchHistoryAlert, z2, false);
    }

    public static final List<TimeCardDetailCalendarDateItem> sampleCalendarItems() {
        return CollectionsKt.listOf((Object[]) new TimeCardDetailCalendarDateItem[]{new TimeCardDetailCalendarDateItem("d1", new LocalDateTime(2026, 7, 1, 0, 0, 0, 0, 96, (DefaultConstructorMarker) null), "Wed", "1", false), new TimeCardDetailCalendarDateItem("d2", new LocalDateTime(2026, 7, 2, 0, 0, 0, 0, 96, (DefaultConstructorMarker) null), "Thu", "2", false), new TimeCardDetailCalendarDateItem("d3", new LocalDateTime(2026, 7, 3, 0, 0, 0, 0, 96, (DefaultConstructorMarker) null), "Fri", "3", false), new TimeCardDetailCalendarDateItem("d4", new LocalDateTime(2026, 7, 4, 0, 0, 0, 0, 96, (DefaultConstructorMarker) null), "Sat", "4", false), new TimeCardDetailCalendarDateItem("d5", new LocalDateTime(2026, 7, 5, 0, 0, 0, 0, 96, (DefaultConstructorMarker) null), "Sun", "5", false), new TimeCardDetailCalendarDateItem("d6", new LocalDateTime(2026, 7, 6, 0, 0, 0, 0, 96, (DefaultConstructorMarker) null), "Mon", "6", false), new TimeCardDetailCalendarDateItem("d7", new LocalDateTime(2026, 7, 7, 0, 0, 0, 0, 96, (DefaultConstructorMarker) null), "Tue", "7", true)});
    }

    public static final ROPunchHistoryDetailItemModel sampleROPunchHistoryDetailItem() {
        return new ROPunchHistoryDetailItemModel(1001L, (String) null, "456789", "2022 Honda Accord", (String) null, "Body Labor", 18, (DefaultConstructorMarker) null);
    }

    private static final void PunchHistoryItemViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2132172262);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PunchHistoryItemViewPreview)188@7918L771:DetailPreviews.kt#4ah4c0");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2132172262, i, -1, "com.cccis.cccone.views.home.timeclock.detail.PunchHistoryItemViewPreview (DetailPreviews.kt:187)");
            }
            Modifier modifierM2044padding3ABfNKs = PaddingKt.m2044padding3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2044padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -255355500, "C197@8318L2,192@8044L287,206@8670L2,199@8340L343:DetailPreviews.kt#4ah4c0");
            PunchHistoryItemModel punchHistoryItemModelSamplePunchHistoryItem$default = samplePunchHistoryItem$default(null, null, null, false, null, null, "Customer waiting at front counter", new PunchHistoryAlert("Missing labor type", PunchHistoryAlertSeverity.Standard), false, 319, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1377244178, "CC(remember):DetailPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DetailPreviewsKt.PunchHistoryItemViewPreview$lambda$0$0$0((PunchHistoryItemModel) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DetailHistoryViewsKt.PunchHistoryItemView(punchHistoryItemModelSamplePunchHistoryItem$default, (Function1) objRememberedValue, null, composerStartRestartGroup, 48, 4);
            PunchHistoryItemModel punchHistoryItemModelSamplePunchHistoryItem$default2 = samplePunchHistoryItem$default("severe", "2 Repair Orders", null, false, null, null, null, new PunchHistoryAlert("Clocked in over threshold", PunchHistoryAlertSeverity.High), true, 124, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1377255442, "CC(remember):DetailPreviews.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DetailPreviewsKt.PunchHistoryItemViewPreview$lambda$0$1$0((PunchHistoryItemModel) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DetailHistoryViewsKt.PunchHistoryItemView(punchHistoryItemModelSamplePunchHistoryItem$default2, (Function1) objRememberedValue2, null, composerStartRestartGroup, 48, 4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailPreviewsKt.PunchHistoryItemViewPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PunchHistoryItemViewPreview$lambda$0$0$0(PunchHistoryItemModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PunchHistoryItemViewPreview$lambda$0$1$0(PunchHistoryItemModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final void PunchHistoryBreakItemViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(51995267);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PunchHistoryBreakItemViewPreview)214@8835L327:DetailPreviews.kt#4ah4c0");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(51995267, i, -1, "com.cccis.cccone.views.home.timeclock.detail.PunchHistoryBreakItemViewPreview (DetailPreviews.kt:213)");
            }
            DetailHistoryViewsKt.PunchHistoryBreakItemView(samplePunchHistoryItem$default("break", "Lunch (30 min)", PunchType.Break, false, "12:10 PM", "18m", null, null, false, 448, null), PaddingKt.m2044padding3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), composerStartRestartGroup, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailPreviewsKt.PunchHistoryBreakItemViewPreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void ClockOutPunchHistoryItemViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(2092024730);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ClockOutPunchHistoryItemViewPreview)230@9311L243:DetailPreviews.kt#4ah4c0");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2092024730, i, -1, "com.cccis.cccone.views.home.timeclock.detail.ClockOutPunchHistoryItemViewPreview (DetailPreviews.kt:229)");
            }
            DetailHistoryViewsKt.ClockOutPunchHistoryItemView(new ClockOutPunchHistoryItemModel("clock-out", "Clocked Out", "5:32 PM"), PaddingKt.m2044padding3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), composerStartRestartGroup, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailPreviewsKt.ClockOutPunchHistoryItemViewPreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TimeGapPunchHistoryItemViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2125608723);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeGapPunchHistoryItemViewPreview)243@9702L266:DetailPreviews.kt#4ah4c0");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2125608723, i, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeGapPunchHistoryItemViewPreview (DetailPreviews.kt:242)");
            }
            DetailHistoryViewsKt.TimeGapPunchHistoryItemView(new TimeGapPunchHistoryItemModel("gap", "Time Gap", "10:15 AM", "10:42 AM"), PaddingKt.m2044padding3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), composerStartRestartGroup, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailPreviewsKt.TimeGapPunchHistoryItemViewPreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void PunchHistoryEmptyViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-708311992);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PunchHistoryEmptyViewPreview)257@10126L69:DetailPreviews.kt#4ah4c0");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-708311992, i, -1, "com.cccis.cccone.views.home.timeclock.detail.PunchHistoryEmptyViewPreview (DetailPreviews.kt:256)");
            }
            DetailHistoryViewsKt.PunchHistoryEmptyView(PunchHistoryEmptyModel.INSTANCE.createDefault(), null, composerStartRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailPreviewsKt.PunchHistoryEmptyViewPreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void PunchHistoryErrorViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-368883731);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PunchHistoryErrorViewPreview)265@10450L2,263@10353L106:DetailPreviews.kt#4ah4c0");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-368883731, i, -1, "com.cccis.cccone.views.home.timeclock.detail.PunchHistoryErrorViewPreview (DetailPreviews.kt:262)");
            }
            PunchHistoryErrorModel punchHistoryErrorModelCreateDefault = PunchHistoryErrorModel.INSTANCE.createDefault();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1985024495, "CC(remember):DetailPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DetailHistoryViewsKt.PunchHistoryErrorView(punchHistoryErrorModelCreateDefault, (Function0) objRememberedValue, null, composerStartRestartGroup, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailPreviewsKt.PunchHistoryErrorViewPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void PunchHistoryViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1107718163);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PunchHistoryViewPreview)274@10702L2,272@10612L99:DetailPreviews.kt#4ah4c0");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1107718163, i, -1, "com.cccis.cccone.views.home.timeclock.detail.PunchHistoryViewPreview (DetailPreviews.kt:271)");
            }
            List<IPunchHistoryItem> listSamplePunchHistoryItems = samplePunchHistoryItems();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 634738799, "CC(remember):DetailPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DetailPreviewsKt.PunchHistoryViewPreview$lambda$0$0((PunchHistoryItemModel) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DetailHistoryViewsKt.PunchHistoryView(listSamplePunchHistoryItems, (Function1) objRememberedValue, null, composerStartRestartGroup, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailPreviewsKt.PunchHistoryViewPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PunchHistoryViewPreview$lambda$0$0(PunchHistoryItemModel it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    private static final void ROPunchHistoryDetailItemViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(369084908);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ROPunchHistoryDetailItemViewPreview)281@10860L85:DetailPreviews.kt#4ah4c0");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(369084908, i, -1, "com.cccis.cccone.views.home.timeclock.detail.ROPunchHistoryDetailItemViewPreview (DetailPreviews.kt:280)");
            }
            DetailHistoryViewsKt.ROPunchHistoryDetailItemView(sampleROPunchHistoryDetailItem(), null, composerStartRestartGroup, 0, 2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailPreviewsKt.ROPunchHistoryDetailItemViewPreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TimeCardDetailDateTabViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(287748086);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeCardDetailDateTabViewPreview)289@11061L311:DetailPreviews.kt#4ah4c0");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(287748086, i, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailDateTabViewPreview (DetailPreviews.kt:288)");
            }
            DetailHistoryViewsKt.TimeCardDetailDateTabView(new TimeCardDetailCalendarDateItem("today", new LocalDateTime(2026, 7, 7, 0, 0, 0, 0, 96, (DefaultConstructorMarker) null), "Tue", "7", true), PaddingKt.m2044padding3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), composerStartRestartGroup, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailPreviewsKt.TimeCardDetailDateTabViewPreview$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TimeCardDetailDateTabBarViewPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-93862759);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeCardDetailDateTabBarViewPreview)306@11585L2,304@11491L103:DetailPreviews.kt#4ah4c0");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-93862759, i, -1, "com.cccis.cccone.views.home.timeclock.detail.TimeCardDetailDateTabBarViewPreview (DetailPreviews.kt:303)");
            }
            List<TimeCardDetailCalendarDateItem> listSampleCalendarItems = sampleCalendarItems();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -7793637, "CC(remember):DetailPreviews.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DetailPreviewsKt.TimeCardDetailDateTabBarViewPreview$lambda$0$0((TimeCardDetailCalendarDateItem) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            DetailHistoryViewsKt.TimeCardDetailDateTabBarView(listSampleCalendarItems, (Function1) objRememberedValue, null, composerStartRestartGroup, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.detail.DetailPreviewsKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return DetailPreviewsKt.TimeCardDetailDateTabBarViewPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeCardDetailDateTabBarViewPreview$lambda$0$0(TimeCardDetailCalendarDateItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }
}
