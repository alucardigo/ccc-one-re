package com.cccis.cccone.views.home.timeclock.punchFlow;

import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.DialogWindowProvider;
import androidx.lifecycle.ViewModelStore;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.TimeClockPunch;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockSelectRepairOrderViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.roClockIn.TimeClockVinScannerViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectLaborType.TimeClockSelectLaborTypeViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PreDefinedPunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.teamClockIn.SelectTeamViewModel;
import com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions;
import com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt;
import com.cccis.cccone.xrfmobile.core.ui.SharedViewModelStoreOwner;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.Koin;

/* JADX INFO: compiled from: TimeClockPunchFlowHost.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007²\u0006\u0012\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u008a\u008e\u0002²\u0006\u0012\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\tX\u008a\u008e\u0002²\u0006\u0012\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tX\u008a\u008e\u0002²\u0006\u0012\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\tX\u008a\u008e\u0002²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u008e\u0002"}, d2 = {"TimeClockPunchFlowHost", "", "sheetViewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeViewModel;", "actions", "Lcom/cccis/cccone/views/home/timeclock/actions/TimeClockPunchActions;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeViewModel;Lcom/cccis/cccone/views/home/timeclock/actions/TimeClockPunchActions;Landroidx/compose/runtime/Composer;I)V", "androidApp", "roOwner", "Lcom/cccis/cccone/xrfmobile/core/ui/SharedViewModelStoreOwner;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockSelectRepairOrderViewModel;", "laborOwner", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectLaborType/TimeClockSelectLaborTypeViewModel;", "teamOwner", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/teamClockIn/SelectTeamViewModel;", "vinOwner", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/roClockIn/TimeClockVinScannerViewModel;", "vinEntry", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/VinEntry;", "unassignedWorkAccess", "Lcom/cccis/cccone/views/home/timeclock/punchFlow/UnassignedWorkAccess;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockPunchFlowHostKt {

    /* JADX INFO: compiled from: TimeClockPunchFlowHost.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PreDefinedPunchType.values().length];
            try {
                iArr[PreDefinedPunchType.RepairOrders.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PreDefinedPunchType.Teams.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VinEntry.values().length];
            try {
                iArr2[VinEntry.SelectRO.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[VinEntry.SelectLaborType.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static final Unit TimeClockPunchFlowHost$lambda$28(SelectPunchTypeViewModel selectPunchTypeViewModel, TimeClockPunchActions timeClockPunchActions, int i, Composer composer, int i2) {
        TimeClockPunchFlowHost(selectPunchTypeViewModel, timeClockPunchActions, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:105:0x035b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0367  */
    /* JADX WARN: Code duplicated, block: B:109:0x036b  */
    /* JADX WARN: Code duplicated, block: B:114:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:119:0x041b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0453  */
    public static final void TimeClockPunchFlowHost(final SelectPunchTypeViewModel selectPunchTypeViewModel, final TimeClockPunchActions actions, Composer composer, final int i) {
        int i2;
        Object obj;
        final MutableState mutableState;
        MutableState mutableState2;
        final MutableState mutableState3;
        SnapshotStateList snapshotStateList;
        final MutableState mutableState4;
        final MutableState mutableState5;
        boolean z;
        MutableState mutableState6;
        MutableState mutableState7;
        MutableState mutableState8;
        boolean zChanged;
        Object obj2;
        TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1 timeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1;
        Function0<ComposeUiNode> constructor;
        boolean zChanged2;
        TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1 timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1RememberedValue;
        boolean zChanged3;
        TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1 timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1RememberedValue;
        final MutableState mutableState9;
        boolean zChanged4;
        Object objRememberedValue;
        final SelectPunchTypeViewModel sheetViewModel = selectPunchTypeViewModel;
        Intrinsics.checkNotNullParameter(sheetViewModel, "sheetViewModel");
        Intrinsics.checkNotNullParameter(actions, "actions");
        Composer composerStartRestartGroup = composer.startRestartGroup(1855575851);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockPunchFlowHost)N(sheetViewModel,actions)43@2410L66,47@2620L126,57@2921L124,66@3173L110,77@3577L119,81@3718L60,136@5637L96,136@5609L124,140@5772L191,140@5739L224:TimeClockPunchFlowHost.kt#7hypj7");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changedInstance(sheetViewModel) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(actions) ? 32 : 16;
        }
        int i3 = i2;
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            actions = actions;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1855575851, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHost (TimeClockPunchFlowHost.kt:40)");
            }
            String str = "CC(remember):TimeClockPunchFlowHost.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 796972941, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
            boolean zChanged5 = composerStartRestartGroup.changed(sheetViewModel);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt.mutableStateListOf();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final SnapshotStateList snapshotStateList2 = (SnapshotStateList) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 796979721, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
            boolean zChanged6 = composerStartRestartGroup.changed(sheetViewModel);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged6 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState10 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 796989351, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
            boolean zChanged7 = composerStartRestartGroup.changed(sheetViewModel);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged7 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState11 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 796997401, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
            boolean zChanged8 = composerStartRestartGroup.changed(sheetViewModel);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged8 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState12 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 797010338, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
            boolean zChanged9 = composerStartRestartGroup.changed(sheetViewModel);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged9 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState13 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 797014791, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
            boolean zChanged10 = composerStartRestartGroup.changed(sheetViewModel);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged10 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            MutableState mutableState14 = (MutableState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 797076235, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
            boolean zChanged11 = composerStartRestartGroup.changed(snapshotStateList2) | composerStartRestartGroup.changed(mutableState10) | composerStartRestartGroup.changed(mutableState11) | composerStartRestartGroup.changed(mutableState12) | composerStartRestartGroup.changedInstance(actions);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged11 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                obj = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$16$0(snapshotStateList2, actions, mutableState10, mutableState11, mutableState12);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue8;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            BackHandlerKt.BackHandler(true, (Function0) obj, composerStartRestartGroup, 6, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 797080650, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
            boolean zChanged12 = composerStartRestartGroup.changed(mutableState11) | composerStartRestartGroup.changed(mutableState10) | composerStartRestartGroup.changed(mutableState12) | composerStartRestartGroup.changed(mutableState13) | composerStartRestartGroup.changed(mutableState14);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChanged12 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState14;
                objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$17$0(mutableState11, mutableState10, mutableState12, mutableState13, mutableState, (DisposableEffectScope) obj3);
                    }
                };
                mutableState2 = mutableState11;
                mutableState3 = mutableState10;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            } else {
                mutableState2 = mutableState11;
                mutableState = mutableState14;
                mutableState3 = mutableState10;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i4 = i3 & 14;
            EffectsKt.DisposableEffect(sheetViewModel, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue9, composerStartRestartGroup, i4);
            LaborPunchRoute laborPunchRoute = (LaborPunchRoute) CollectionsKt.lastOrNull((List) snapshotStateList2);
            if (laborPunchRoute == null) {
                composerStartRestartGroup.startReplaceGroup(797090295);
                ComposerKt.sourceInformation(composerStartRestartGroup, "154@6229L77,155@6345L820,151@6044L1132");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 797095160, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
                boolean zChangedInstance = composerStartRestartGroup.changedInstance(r3) | composerStartRestartGroup.changedInstance(sheetViewModel);
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$18$0(actions, sheetViewModel, (PunchTypeItem) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                Function1 function1 = (Function1) objRememberedValue10;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 797099615, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
                boolean zChanged13 = composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(snapshotStateList2) | composerStartRestartGroup.changed(mutableState12);
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (zChanged13 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$19$0(snapshotStateList2, mutableState3, mutableState12, (SelectPunchTypeViewModel) obj3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SelectPunchTypeViewKt.SelectPunchTypeView(sheetViewModel, function1, (Function1) objRememberedValue11, null, composerStartRestartGroup, i4, 8);
                composerStartRestartGroup.endReplaceGroup();
                mutableState3 = mutableState3;
                str = "CC(remember):TimeClockPunchFlowHost.kt#9igjgp";
                mutableState2 = mutableState2;
                mutableState4 = mutableState13;
                mutableState5 = mutableState;
                z = true;
                composerStartRestartGroup = composerStartRestartGroup;
                snapshotStateList = snapshotStateList2;
            } else {
                final MutableState mutableState15 = mutableState;
                if (!Intrinsics.areEqual(laborPunchRoute, LaborPunchRoute.SelectRO.INSTANCE)) {
                    mutableState3 = mutableState3;
                    str = "CC(remember):TimeClockPunchFlowHost.kt#9igjgp";
                    snapshotStateList = snapshotStateList2;
                    mutableState2 = mutableState2;
                    if (Intrinsics.areEqual(laborPunchRoute, LaborPunchRoute.SelectLaborType.INSTANCE)) {
                        composerStartRestartGroup.startReplaceGroup(-1057620047);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "");
                        final SharedViewModelStoreOwner<TimeClockSelectLaborTypeViewModel> sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$5 = TimeClockPunchFlowHost$lambda$5(mutableState2);
                        if (sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$5 == null) {
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.startReplaceGroup(-1057586257);
                            composerStartRestartGroup.endReplaceGroup();
                            TimeClockPunchFlowHost$pop(snapshotStateList, mutableState3, mutableState2, mutableState12);
                            mutableState4 = mutableState13;
                            mutableState6 = mutableState15;
                            z = true;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1057480051);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "205@8611L970");
                            Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxHeight$default);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                composerStartRestartGroup = composerStartRestartGroup;
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor2);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -66743542, "C208@8778L5,209@8826L330,216@9194L15,217@9254L286,206@8663L900:TimeClockPunchFlowHost.kt#7hypj7");
                            TimeClockSelectLaborTypeViewModel timeClockSelectLaborTypeViewModel = (TimeClockSelectLaborTypeViewModel) sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$5.getInstance();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1526170886, str);
                            boolean zChanged14 = composerStartRestartGroup.changed(snapshotStateList) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState12);
                            TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$1$1 timeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (zChanged14 || timeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                timeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$1$1RememberedValue = new TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$1$1(snapshotStateList, mutableState3, mutableState2, mutableState12);
                                composerStartRestartGroup.updateRememberedValue(timeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$1$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            Function0 function0 = (Function0) ((KFunction) timeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$1$1RememberedValue);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1526169025, str);
                            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(actions) | composerStartRestartGroup.changedInstance(sheetViewModel);
                            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue12 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda13
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$25$1$0(actions, sheetViewModel);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                            }
                            Function0 function2 = (Function0) objRememberedValue12;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1526157564, str);
                            boolean zChanged15 = composerStartRestartGroup.changed(snapshotStateList) | composerStartRestartGroup.changed(mutableState12);
                            TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$3$1 timeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (zChanged15 || timeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                timeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$3$1RememberedValue = new TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$3$1(snapshotStateList, mutableState12);
                                composerStartRestartGroup.updateRememberedValue(timeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$3$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            Function0 function3 = (Function0) ((KFunction) timeClockPunchFlowHostKt$TimeClockPunchFlowHost$7$3$1RememberedValue);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1526155373, str);
                            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$5) | composerStartRestartGroup.changed(mutableState13) | composerStartRestartGroup.changed(mutableState15);
                            Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                            if (zChangedInstance3 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue13 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda14
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$25$3$0(sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$5, mutableState13, mutableState15);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            mutableState6 = mutableState15;
                            z = true;
                            mutableState4 = mutableState13;
                            TimeClockSelectLaborTypeViewKt.TimeClockSelectLaborTypeView(timeClockSelectLaborTypeViewModel, function0, function2, function3, (Function0) objRememberedValue13, null, composerStartRestartGroup, 0, 32);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        mutableState4 = mutableState13;
                        mutableState5 = mutableState15;
                        str = str;
                        mutableState2 = mutableState2;
                        if (!Intrinsics.areEqual(laborPunchRoute, LaborPunchRoute.SelectTeam.INSTANCE)) {
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.startReplaceGroup(797091991);
                            composerStartRestartGroup.endReplaceGroup();
                            throw new NoWhenBranchMatchedException();
                        }
                        composerStartRestartGroup.startReplaceGroup(-1056445550);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "");
                        SharedViewModelStoreOwner<SelectTeamViewModel> sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$8 = TimeClockPunchFlowHost$lambda$8(mutableState12);
                        if (sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$8 == null) {
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.startReplaceGroup(-1056398120);
                            composerStartRestartGroup.endReplaceGroup();
                            TimeClockPunchFlowHost$pop(snapshotStateList, mutableState3, mutableState2, mutableState12);
                            z = true;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1056284412);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "233@9831L499");
                            Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, null);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxHeight$default2);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                                composerStartRestartGroup = composerStartRestartGroup;
                                ComposablesKt.invalidApplier();
                            }
                            composerStartRestartGroup = composerStartRestartGroup;
                            composerStartRestartGroup.startReusableNode();
                            if (composerStartRestartGroup.getInserting()) {
                                composerStartRestartGroup.createNode(constructor3);
                            } else {
                                composerStartRestartGroup.useNode();
                            }
                            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1889945406, "C236@9993L5,237@10036L253,234@9883L429:TimeClockPunchFlowHost.kt#7hypj7");
                            SelectTeamViewModel selectTeamViewModel = (SelectTeamViewModel) sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$8.getInstance();
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2017247097, str);
                            boolean zChanged16 = composerStartRestartGroup.changed(snapshotStateList) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState12);
                            TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$8$1$1 timeClockPunchFlowHostKt$TimeClockPunchFlowHost$8$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (zChanged16 || timeClockPunchFlowHostKt$TimeClockPunchFlowHost$8$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                timeClockPunchFlowHostKt$TimeClockPunchFlowHost$8$1$1RememberedValue = new TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$8$1$1(snapshotStateList, mutableState3, mutableState2, mutableState12);
                                composerStartRestartGroup.updateRememberedValue(timeClockPunchFlowHostKt$TimeClockPunchFlowHost$8$1$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            Function0 function4 = (Function0) ((KFunction) timeClockPunchFlowHostKt$TimeClockPunchFlowHost$8$1$1RememberedValue);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2017248721, str);
                            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(actions) | composerStartRestartGroup.changedInstance(sheetViewModel);
                            Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
                            if (zChangedInstance4 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue14 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda15
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$26$1$0(actions, sheetViewModel);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            z = true;
                            TimeClockSelectTeamViewKt.TimeClockSelectTeamView(selectTeamViewModel, function4, (Function0) objRememberedValue14, null, composerStartRestartGroup, 0, 8);
                            composerStartRestartGroup = composerStartRestartGroup;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        composerStartRestartGroup.endReplaceGroup();
                    }
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1058843183);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "");
                    final SharedViewModelStoreOwner<TimeClockSelectRepairOrderViewModel> sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2 = TimeClockPunchFlowHost$lambda$2(mutableState3);
                    if (sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2 == null) {
                        composerStartRestartGroup.startReplaceGroup(-1058813361);
                        composerStartRestartGroup.endReplaceGroup();
                        TimeClockPunchFlowHost$pop(snapshotStateList2, mutableState3, mutableState2, mutableState12);
                        mutableState4 = mutableState13;
                        mutableState6 = mutableState15;
                        z = true;
                        composerStartRestartGroup = composerStartRestartGroup;
                        snapshotStateList = snapshotStateList2;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1058706070);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "176@7385L9,177@7439L100,180@7578L93,180@7556L115,184@7689L690");
                        Koin koin = KoinApplicationKt.getKoin(composerStartRestartGroup, 0);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 797133903, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
                        boolean zChanged17 = composerStartRestartGroup.changed(sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2);
                        Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                        if (zChanged17) {
                            mutableState7 = mutableState15;
                        } else {
                            mutableState7 = mutableState15;
                            if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                            }
                            mutableState8 = (MutableState) objRememberedValue15;
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 797138344, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(mutableState8) | composerStartRestartGroup.changedInstance(koin);
                            Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
                            if (!zChanged || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                                obj2 = null;
                                timeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1 = new TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1(koin, mutableState8, null);
                                composerStartRestartGroup.updateRememberedValue(timeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1);
                            } else {
                                timeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1 = objRememberedValue16;
                                obj2 = null;
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            EffectsKt.LaunchedEffect(sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) timeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1, composerStartRestartGroup, 0);
                            Modifier modifierFillMaxHeight$default3 = SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, obj2);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxHeight$default3);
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
                            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
                            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1756435041, "C187@7858L5,195@8323L16,189@7977L307,185@7741L620:TimeClockPunchFlowHost.kt#7hypj7");
                            TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel = (TimeClockSelectRepairOrderViewModel) sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2.getInstance();
                            UnassignedWorkAccess unassignedWorkAccessTimeClockPunchFlowHost$lambda$21 = TimeClockPunchFlowHost$lambda$21(mutableState8);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -774621669, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
                            zChanged2 = composerStartRestartGroup.changed(snapshotStateList2) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState12);
                            timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged2 || timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1RememberedValue = new TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1(snapshotStateList2, mutableState3, mutableState2, mutableState12);
                                composerStartRestartGroup.updateRememberedValue(timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            Function0 function5 = (Function0) ((KFunction) timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1RememberedValue);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -774606778, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
                            zChanged3 = composerStartRestartGroup.changed(snapshotStateList2) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(sheetViewModel);
                            timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged3 || timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                                timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1RememberedValue = new TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1(snapshotStateList2, sheetViewModel, mutableState2);
                                composerStartRestartGroup.updateRememberedValue(timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1RememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            Function0 function6 = (Function0) ((KFunction) timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1RememberedValue);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -774617559, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
                            boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2) | composerStartRestartGroup.changed(mutableState13);
                            mutableState9 = mutableState7;
                            zChanged4 = zChangedInstance5 | composerStartRestartGroup.changed(mutableState9);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged4 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda12
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$24$2$0(sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2, mutableState13, mutableState9);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            z = true;
                            mutableState6 = mutableState9;
                            composerStartRestartGroup = composerStartRestartGroup;
                            snapshotStateList = snapshotStateList2;
                            mutableState4 = mutableState13;
                            TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView(null, timeClockSelectRepairOrderViewModel, function5, function6, (Function0) objRememberedValue, unassignedWorkAccessTimeClockPunchFlowHost$lambda$21, composerStartRestartGroup, 0, 1);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        objRememberedValue15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(UnassignedWorkAccess.Allowed, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                        mutableState8 = (MutableState) objRememberedValue15;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 797138344, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(mutableState8) | composerStartRestartGroup.changedInstance(koin);
                        Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
                        if (zChanged) {
                            obj2 = null;
                            timeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1 = new TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1(koin, mutableState8, null);
                            composerStartRestartGroup.updateRememberedValue(timeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1);
                        } else {
                            obj2 = null;
                            timeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1 = new TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1(koin, mutableState8, null);
                            composerStartRestartGroup.updateRememberedValue(timeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        EffectsKt.LaunchedEffect(sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) timeClockPunchFlowHostKt$TimeClockPunchFlowHost$5$1, composerStartRestartGroup, 0);
                        Modifier modifierFillMaxHeight$default4 = SizeKt.fillMaxHeight$default(Modifier.INSTANCE, 0.0f, 1, obj2);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxHeight$default4);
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
                        Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1756435041, "C187@7858L5,195@8323L16,189@7977L307,185@7741L620:TimeClockPunchFlowHost.kt#7hypj7");
                        TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel2 = (TimeClockSelectRepairOrderViewModel) sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2.getInstance();
                        UnassignedWorkAccess unassignedWorkAccessTimeClockPunchFlowHost$lambda$22 = TimeClockPunchFlowHost$lambda$21(mutableState8);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -774621669, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
                        zChanged2 = composerStartRestartGroup.changed(snapshotStateList2) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changed(mutableState12);
                        timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged2) {
                            timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1RememberedValue = new TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1(snapshotStateList2, mutableState3, mutableState2, mutableState12);
                            composerStartRestartGroup.updateRememberedValue(timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1RememberedValue);
                        } else {
                            timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1RememberedValue = new TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1(snapshotStateList2, mutableState3, mutableState2, mutableState12);
                            composerStartRestartGroup.updateRememberedValue(timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Function0 function7 = (Function0) ((KFunction) timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$1$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -774606778, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
                        zChanged3 = composerStartRestartGroup.changed(snapshotStateList2) | composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(sheetViewModel);
                        timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged3) {
                            timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1RememberedValue = new TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1(snapshotStateList2, sheetViewModel, mutableState2);
                            composerStartRestartGroup.updateRememberedValue(timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1RememberedValue);
                        } else {
                            timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1RememberedValue = new TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1(snapshotStateList2, sheetViewModel, mutableState2);
                            composerStartRestartGroup.updateRememberedValue(timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1RememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        Function0 function8 = (Function0) ((KFunction) timeClockPunchFlowHostKt$TimeClockPunchFlowHost$6$2$1RememberedValue);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -774617559, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
                        boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2) | composerStartRestartGroup.changed(mutableState13);
                        mutableState9 = mutableState7;
                        zChanged4 = zChangedInstance6 | composerStartRestartGroup.changed(mutableState9);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged4) {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$24$2$0(sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2, mutableState13, mutableState9);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda12
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$24$2$0(sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2, mutableState13, mutableState9);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        z = true;
                        mutableState6 = mutableState9;
                        composerStartRestartGroup = composerStartRestartGroup;
                        snapshotStateList = snapshotStateList2;
                        mutableState4 = mutableState13;
                        TimeClockSelectRepairOrderViewKt.TimeClockSelectRepairOrderView(null, timeClockSelectRepairOrderViewModel2, function7, function8, (Function0) objRememberedValue, unassignedWorkAccessTimeClockPunchFlowHost$lambda$22, composerStartRestartGroup, 0, 1);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    composerStartRestartGroup.endReplaceGroup();
                }
                mutableState5 = mutableState6;
            }
            final SharedViewModelStoreOwner<TimeClockVinScannerViewModel> sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$11 = TimeClockPunchFlowHost$lambda$11(mutableState4);
            if (sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$11 != null) {
                composerStartRestartGroup.startReplaceGroup(-1055621105);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*252@10511L19,254@10618L1308,251@10472L1454");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -163561023, str);
                boolean zChanged18 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changed(mutableState5);
                Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
                if (zChanged18 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue18 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$27$0$0(mutableState4, mutableState5);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final MutableState mutableState16 = mutableState2;
                final SnapshotStateList snapshotStateList3 = snapshotStateList;
                final MutableState mutableState17 = mutableState3;
                sheetViewModel = selectPunchTypeViewModel;
                AndroidDialog_androidKt.Dialog((Function0) objRememberedValue18, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-1332214619, z, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$27$1(sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$11, mutableState4, mutableState5, mutableState17, snapshotStateList3, mutableState16, selectPunchTypeViewModel, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 432, 0);
                Unit unit = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1055621106);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$28(sheetViewModel, actions, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    private static final SharedViewModelStoreOwner<TimeClockSelectRepairOrderViewModel> TimeClockPunchFlowHost$lambda$2(MutableState<SharedViewModelStoreOwner<TimeClockSelectRepairOrderViewModel>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimeClockPunchFlowHost$clearRoOwner(MutableState<SharedViewModelStoreOwner<TimeClockSelectRepairOrderViewModel>> mutableState) {
        ViewModelStore viewModelStore;
        SharedViewModelStoreOwner<TimeClockSelectRepairOrderViewModel> sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2 = TimeClockPunchFlowHost$lambda$2(mutableState);
        if (sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2 != null && (viewModelStore = sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2.get$viewModelStore()) != null) {
            viewModelStore.clear();
        }
        mutableState.setValue(null);
    }

    private static final SharedViewModelStoreOwner<TimeClockSelectLaborTypeViewModel> TimeClockPunchFlowHost$lambda$5(MutableState<SharedViewModelStoreOwner<TimeClockSelectLaborTypeViewModel>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimeClockPunchFlowHost$clearLaborOwner(MutableState<SharedViewModelStoreOwner<TimeClockSelectLaborTypeViewModel>> mutableState) {
        ViewModelStore viewModelStore;
        SharedViewModelStoreOwner<TimeClockSelectLaborTypeViewModel> sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$5 = TimeClockPunchFlowHost$lambda$5(mutableState);
        if (sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$5 != null && (viewModelStore = sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$5.get$viewModelStore()) != null) {
            viewModelStore.clear();
        }
        mutableState.setValue(null);
    }

    private static final SharedViewModelStoreOwner<SelectTeamViewModel> TimeClockPunchFlowHost$lambda$8(MutableState<SharedViewModelStoreOwner<SelectTeamViewModel>> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimeClockPunchFlowHost$clearTeamOwner(MutableState<SharedViewModelStoreOwner<SelectTeamViewModel>> mutableState) {
        ViewModelStore viewModelStore;
        SharedViewModelStoreOwner<SelectTeamViewModel> sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$8 = TimeClockPunchFlowHost$lambda$8(mutableState);
        if (sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$8 != null && (viewModelStore = sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$8.get$viewModelStore()) != null) {
            viewModelStore.clear();
        }
        mutableState.setValue(null);
    }

    private static final SharedViewModelStoreOwner<TimeClockVinScannerViewModel> TimeClockPunchFlowHost$lambda$11(MutableState<SharedViewModelStoreOwner<TimeClockVinScannerViewModel>> mutableState) {
        return mutableState.getValue();
    }

    private static final VinEntry TimeClockPunchFlowHost$lambda$14(MutableState<VinEntry> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimeClockPunchFlowHost$clearVinOwner(MutableState<SharedViewModelStoreOwner<TimeClockVinScannerViewModel>> mutableState, MutableState<VinEntry> mutableState2) {
        ViewModelStore viewModelStore;
        SharedViewModelStoreOwner<TimeClockVinScannerViewModel> sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$11 = TimeClockPunchFlowHost$lambda$11(mutableState);
        if (sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$11 != null && (viewModelStore = sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$11.get$viewModelStore()) != null) {
            viewModelStore.clear();
        }
        mutableState.setValue(null);
        mutableState2.setValue(null);
    }

    private static final void TimeClockPunchFlowHost$openVinScanner(MutableState<SharedViewModelStoreOwner<TimeClockVinScannerViewModel>> mutableState, MutableState<VinEntry> mutableState2, VinEntry vinEntry, Function0<TimeClockVinScannerViewModel> function0) {
        if (TimeClockPunchFlowHost$lambda$11(mutableState) == null) {
            mutableState2.setValue(vinEntry);
            mutableState.setValue(new SharedViewModelStoreOwner(function0.invoke()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimeClockPunchFlowHost$enterLaborFlow(SnapshotStateList<LaborPunchRoute> snapshotStateList, SelectPunchTypeViewModel selectPunchTypeViewModel, MutableState<SharedViewModelStoreOwner<TimeClockSelectLaborTypeViewModel>> mutableState) {
        if (Intrinsics.areEqual(CollectionsKt.lastOrNull((List) snapshotStateList), LaborPunchRoute.SelectLaborType.INSTANCE) || TimeClockPunch.INSTANCE.getSingleton().getModel().getValue().getSelectedRepairOrders().isEmpty()) {
            return;
        }
        TimeClockPunchFlowHost$clearLaborOwner(mutableState);
        mutableState.setValue(new SharedViewModelStoreOwner(TimeClockPunch.INSTANCE.selectLaborTypeVM(selectPunchTypeViewModel.getModel().getValue().getRepairOrders())));
        snapshotStateList.add(LaborPunchRoute.SelectLaborType.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimeClockPunchFlowHost$enterTeamFlow(SnapshotStateList<LaborPunchRoute> snapshotStateList, MutableState<SharedViewModelStoreOwner<SelectTeamViewModel>> mutableState) {
        if (Intrinsics.areEqual(CollectionsKt.lastOrNull((List) snapshotStateList), LaborPunchRoute.SelectTeam.INSTANCE)) {
            return;
        }
        TimeClockPunchFlowHost$clearTeamOwner(mutableState);
        mutableState.setValue(new SharedViewModelStoreOwner(TimeClockPunch.INSTANCE.selectTeamVM()));
        snapshotStateList.add(LaborPunchRoute.SelectTeam.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimeClockPunchFlowHost$pop(SnapshotStateList<LaborPunchRoute> snapshotStateList, MutableState<SharedViewModelStoreOwner<TimeClockSelectRepairOrderViewModel>> mutableState, MutableState<SharedViewModelStoreOwner<TimeClockSelectLaborTypeViewModel>> mutableState2, MutableState<SharedViewModelStoreOwner<SelectTeamViewModel>> mutableState3) {
        SelectTeamViewModel selectTeamViewModel;
        TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel;
        TimeClockSelectLaborTypeViewModel timeClockSelectLaborTypeViewModel;
        LaborPunchRoute laborPunchRoute = (LaborPunchRoute) CollectionsKt.removeLastOrNull(snapshotStateList);
        if (Intrinsics.areEqual(laborPunchRoute, LaborPunchRoute.SelectRO.INSTANCE)) {
            TimeClockPunchFlowHost$clearRoOwner(mutableState);
            return;
        }
        if (Intrinsics.areEqual(laborPunchRoute, LaborPunchRoute.SelectLaborType.INSTANCE)) {
            SharedViewModelStoreOwner<TimeClockSelectLaborTypeViewModel> sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$5 = TimeClockPunchFlowHost$lambda$5(mutableState2);
            if (sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$5 != null && (timeClockSelectLaborTypeViewModel = (TimeClockSelectLaborTypeViewModel) sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$5.getInstance()) != null) {
                timeClockSelectLaborTypeViewModel.updatePunch();
            }
            TimeClockPunchFlowHost$clearLaborOwner(mutableState2);
            SharedViewModelStoreOwner<TimeClockSelectRepairOrderViewModel> sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2 = TimeClockPunchFlowHost$lambda$2(mutableState);
            if (sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2 == null || (timeClockSelectRepairOrderViewModel = (TimeClockSelectRepairOrderViewModel) sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2.getInstance()) == null) {
                return;
            }
            timeClockSelectRepairOrderViewModel.updateSelectedRepairOrdersFromPunch();
            return;
        }
        if (!Intrinsics.areEqual(laborPunchRoute, LaborPunchRoute.SelectTeam.INSTANCE)) {
            if (laborPunchRoute != null) {
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        SharedViewModelStoreOwner<SelectTeamViewModel> sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$8 = TimeClockPunchFlowHost$lambda$8(mutableState3);
        if (sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$8 != null && (selectTeamViewModel = (SelectTeamViewModel) sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$8.getInstance()) != null) {
            selectTeamViewModel.updatePunch();
        }
        TimeClockPunchFlowHost$clearTeamOwner(mutableState3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockPunchFlowHost$lambda$16$0(SnapshotStateList snapshotStateList, TimeClockPunchActions timeClockPunchActions, MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        if (snapshotStateList.isEmpty()) {
            timeClockPunchActions.setSelectPunchTypeViewModel(null);
        } else {
            TimeClockPunchFlowHost$pop(snapshotStateList, mutableState, mutableState2, mutableState3);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockPunchFlowHost$lambda$18$0(TimeClockPunchActions timeClockPunchActions, SelectPunchTypeViewModel selectPunchTypeViewModel, PunchTypeItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        timeClockPunchActions.onPunchSelected(item, selectPunchTypeViewModel.getModel().getValue().getProcess());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockPunchFlowHost$lambda$19$0(SnapshotStateList snapshotStateList, MutableState mutableState, MutableState mutableState2, SelectPunchTypeViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        PunchTypeItem selectedPunchTypeItem = vm.getSelectedPunchTypeItem();
        PreDefinedPunchType preDefinedPunchType = selectedPunchTypeItem != null ? selectedPunchTypeItem.getPreDefinedPunchType() : null;
        int i = preDefinedPunchType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[preDefinedPunchType.ordinal()];
        if (i != -1) {
            if (i == 1) {
                SelectPunchTypeModel value = vm.getModel().getValue();
                TimeClockPunchFlowHost$clearRoOwner(mutableState);
                mutableState.setValue(new SharedViewModelStoreOwner(TimeClockPunch.INSTANCE.selectRoVM(value.getRepairOrders(), value.getLastPunchRepairOrderIds())));
                snapshotStateList.add(LaborPunchRoute.SelectRO.INSTANCE);
            } else {
                if (i != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                TimeClockPunchFlowHost$enterTeamFlow(snapshotStateList, mutableState2);
            }
        }
        return Unit.INSTANCE;
    }

    private static final UnassignedWorkAccess TimeClockPunchFlowHost$lambda$21(MutableState<UnassignedWorkAccess> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockPunchFlowHost$lambda$24$2$0(final SharedViewModelStoreOwner sharedViewModelStoreOwner, MutableState mutableState, MutableState mutableState2) {
        ((TimeClockSelectRepairOrderViewModel) sharedViewModelStoreOwner.getInstance()).updatePunch();
        TimeClockPunchFlowHost$openVinScanner(mutableState, mutableState2, VinEntry.SelectRO, new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$24$2$0$0(sharedViewModelStoreOwner);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimeClockVinScannerViewModel TimeClockPunchFlowHost$lambda$24$2$0$0(SharedViewModelStoreOwner sharedViewModelStoreOwner) {
        return TimeClockPunch.INSTANCE.vinScannerVM(((TimeClockSelectRepairOrderViewModel) sharedViewModelStoreOwner.getInstance()).getModel().getValue().getRepairOrders());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockPunchFlowHost$lambda$25$1$0(TimeClockPunchActions timeClockPunchActions, SelectPunchTypeViewModel selectPunchTypeViewModel) {
        timeClockPunchActions.onPunchSelected(TimeClockPunch.INSTANCE.getSingleton().getModel().getValue(), selectPunchTypeViewModel.getModel().getValue().getProcess());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockPunchFlowHost$lambda$25$3$0(final SharedViewModelStoreOwner sharedViewModelStoreOwner, MutableState mutableState, MutableState mutableState2) {
        ((TimeClockSelectLaborTypeViewModel) sharedViewModelStoreOwner.getInstance()).updatePunch();
        TimeClockPunchFlowHost$openVinScanner(mutableState, mutableState2, VinEntry.SelectLaborType, new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$25$3$0$0(sharedViewModelStoreOwner);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimeClockVinScannerViewModel TimeClockPunchFlowHost$lambda$25$3$0$0(SharedViewModelStoreOwner sharedViewModelStoreOwner) {
        return TimeClockPunch.INSTANCE.vinScannerVM(((TimeClockSelectLaborTypeViewModel) sharedViewModelStoreOwner.getInstance()).getModel().getValue().getRepairOrders());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockPunchFlowHost$lambda$26$1$0(TimeClockPunchActions timeClockPunchActions, SelectPunchTypeViewModel selectPunchTypeViewModel) {
        timeClockPunchActions.onPunchSelected(TimeClockPunch.INSTANCE.getSingleton().getModel().getValue(), selectPunchTypeViewModel.getModel().getValue().getProcess());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockPunchFlowHost$lambda$27$0$0(MutableState mutableState, MutableState mutableState2) {
        TimeClockPunchFlowHost$clearVinOwner(mutableState, mutableState2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockPunchFlowHost$lambda$27$1(SharedViewModelStoreOwner sharedViewModelStoreOwner, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final SnapshotStateList snapshotStateList, final MutableState mutableState4, final SelectPunchTypeViewModel selectPunchTypeViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C255@10659L7,256@10690L236,256@10679L247,265@11076L826,264@11030L19,262@10939L977:TimeClockPunchFlowHost.kt#7hypj7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1332214619, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHost.<anonymous>.<anonymous> (TimeClockPunchFlowHost.kt:255)");
            }
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localView);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final View view = (View) objConsume;
            ComposerKt.sourceInformationMarkerStart(composer, -357992111, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(view);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$27$1$0$0(view);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.SideEffect((Function0) objRememberedValue, composer, 0);
            TimeClockVinScannerViewModel timeClockVinScannerViewModel = (TimeClockVinScannerViewModel) sharedViewModelStoreOwner.getInstance();
            ComposerKt.sourceInformationMarkerStart(composer, -357979169, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
            boolean zChanged = composer.changed(mutableState) | composer.changed(mutableState2) | composer.changed(mutableState3) | composer.changed(snapshotStateList) | composer.changed(mutableState4) | composer.changedInstance(selectPunchTypeViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Object obj = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$27$1$1$0(mutableState, mutableState2, mutableState3, snapshotStateList, selectPunchTypeViewModel, mutableState4);
                    }
                };
                composer.updateRememberedValue(obj);
                objRememberedValue2 = obj;
            }
            Function0 function0 = (Function0) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -357981448, "CC(remember):TimeClockPunchFlowHost.kt#9igjgp");
            boolean zChanged2 = composer.changed(mutableState) | composer.changed(mutableState2);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$lambda$27$1$2$0(mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TimeClockVinScannerViewKt.TimeClockVinScannerView(timeClockVinScannerViewModel, function0, (Function0) objRememberedValue3, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockPunchFlowHost$lambda$27$1$0$0(View view) {
        Window window;
        ViewParent parent = view.getParent();
        DialogWindowProvider dialogWindowProvider = parent instanceof DialogWindowProvider ? (DialogWindowProvider) parent : null;
        if (dialogWindowProvider != null && (window = dialogWindowProvider.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockPunchFlowHost$lambda$27$1$2$0(MutableState mutableState, MutableState mutableState2) {
        TimeClockPunchFlowHost$clearVinOwner(mutableState, mutableState2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockPunchFlowHost$lambda$27$1$1$0(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, SnapshotStateList snapshotStateList, SelectPunchTypeViewModel selectPunchTypeViewModel, MutableState mutableState4) {
        TimeClockSelectRepairOrderViewModel timeClockSelectRepairOrderViewModel;
        TimeClockSelectLaborTypeViewModel timeClockSelectLaborTypeViewModel;
        if (TimeClockPunchFlowHost$lambda$11(mutableState) != null) {
            VinEntry vinEntryTimeClockPunchFlowHost$lambda$14 = TimeClockPunchFlowHost$lambda$14(mutableState2);
            TimeClockPunchFlowHost$clearVinOwner(mutableState, mutableState2);
            int i = vinEntryTimeClockPunchFlowHost$lambda$14 == null ? -1 : WhenMappings.$EnumSwitchMapping$1[vinEntryTimeClockPunchFlowHost$lambda$14.ordinal()];
            if (i != -1) {
                if (i == 1) {
                    SharedViewModelStoreOwner<TimeClockSelectRepairOrderViewModel> sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2 = TimeClockPunchFlowHost$lambda$2(mutableState3);
                    if (sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2 != null && (timeClockSelectRepairOrderViewModel = (TimeClockSelectRepairOrderViewModel) sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$2.getInstance()) != null) {
                        timeClockSelectRepairOrderViewModel.updateSelectedRepairOrdersFromPunch();
                    }
                    TimeClockPunchFlowHost$enterLaborFlow(snapshotStateList, selectPunchTypeViewModel, mutableState4);
                } else {
                    if (i != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    SharedViewModelStoreOwner<TimeClockSelectLaborTypeViewModel> sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$5 = TimeClockPunchFlowHost$lambda$5(mutableState4);
                    if (sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$5 != null && (timeClockSelectLaborTypeViewModel = (TimeClockSelectLaborTypeViewModel) sharedViewModelStoreOwnerTimeClockPunchFlowHost$lambda$5.getInstance()) != null) {
                        timeClockSelectLaborTypeViewModel.updateSelectedRepairOrdersFromPunch();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult TimeClockPunchFlowHost$lambda$17$0(final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt$TimeClockPunchFlowHost$lambda$17$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$clearLaborOwner(mutableState);
                TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$clearRoOwner(mutableState2);
                TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$clearTeamOwner(mutableState3);
                TimeClockPunchFlowHostKt.TimeClockPunchFlowHost$clearVinOwner(mutableState4, mutableState5);
            }
        };
    }
}
