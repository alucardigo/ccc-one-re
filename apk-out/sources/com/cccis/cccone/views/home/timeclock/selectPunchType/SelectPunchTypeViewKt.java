package com.cccis.cccone.views.home.timeclock.selectPunchType;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.selection.SelectableGroupKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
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
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.RectangleShapeKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.Context_ExtKt;
import com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.domainObjects.PunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PreDefinedPunchType;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.PunchTypeItem;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SelectPunchTypeView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aG\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\f2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0007¢\u0006\u0002\u0010\u0011\u001a-\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u000f\u001a\u00020\u00102\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0016H\u0001¢\u0006\u0002\u0010\u0017\u001a)\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\r2\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\fH\u0001¢\u0006\u0002\u0010\u001b\u001a\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\rH\u0002\u001a\f\u0010\u001e\u001a\u00020\u001f*\u00020\rH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006 ²\u0006\n\u0010!\u001a\u00020\"X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0014X\u008a\u008e\u0002"}, d2 = {"RO_LOADING_TITLE", "", "RO_LOAD_ERROR", "PUNCH_TYPE_LOADING_TITLE", "PUNCH_TYPE_LOAD_ERROR", "PUNCH_TYPE_ERROR_BANNER_TITLE", "SHOP_TIME_LABEL", "SelectPunchTypeView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeViewModel;", "onClockIn", "Lkotlin/Function1;", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;", "onNavigateToRepairFlow", "modifier", "Landroidx/compose/ui/Modifier;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeViewModel;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "SelectPunchTypeErrorContent", "isRefreshing", "", "onRefresh", "Lkotlin/Function0;", "(ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "PunchTypeItemRow", "item", "onSelect", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/PunchTypeItem;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "punchTypeIconRes", "", "iconKind", "Lcom/cccis/cccone/views/home/timeclock/selectPunchType/PunchTypeIconKind;", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockPunch/selectPunchType/SelectPunchTypeModel;", "isLoadingRepairOrders", "isRefreshingPunchTypes"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class SelectPunchTypeViewKt {
    private static final String PUNCH_TYPE_ERROR_BANNER_TITLE = "Oops! Something went wrong";
    private static final String PUNCH_TYPE_LOADING_TITLE = "Loading...";
    private static final String PUNCH_TYPE_LOAD_ERROR = "An error occurred getting punch types";
    private static final String RO_LOADING_TITLE = "Loading repair orders...";
    private static final String RO_LOAD_ERROR = "Unable to load repair orders.";
    public static final String SHOP_TIME_LABEL = "shop time";

    /* JADX INFO: compiled from: SelectPunchTypeView.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PunchType.values().length];
            try {
                iArr[PunchType.Repair.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PunchTypeIconKind.values().length];
            try {
                iArr2[PunchTypeIconKind.PaidBreak.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[PunchTypeIconKind.UnpaidBreak.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PunchTypeIconKind.RepairOrders.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PunchTypeIconKind.Team.ordinal()] = 4;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PunchTypeIconKind.ShopTime.ordinal()] = 5;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PunchTypeIconKind.Work.ordinal()] = 6;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    static final Unit PunchTypeItemRow$lambda$2(PunchTypeItem punchTypeItem, Function1 function1, int i, Composer composer, int i2) {
        PunchTypeItemRow(punchTypeItem, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SelectPunchTypeErrorContent$lambda$1(boolean z, Modifier modifier, Function0 function0, int i, int i2, Composer composer, int i3) {
        SelectPunchTypeErrorContent(z, modifier, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SelectPunchTypeView$lambda$11(SelectPunchTypeViewModel selectPunchTypeViewModel, Function1 function1, Function1 function2, Modifier modifier, int i, int i2, Composer composer, int i3) {
        SelectPunchTypeView(selectPunchTypeViewModel, function1, function2, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:103:0x0594  */
    /* JADX WARN: Code duplicated, block: B:106:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:107:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:111:0x0669  */
    /* JADX WARN: Code duplicated, block: B:115:0x0687  */
    /* JADX WARN: Code duplicated, block: B:119:0x0706  */
    /* JADX WARN: Code duplicated, block: B:122:0x0712  */
    /* JADX WARN: Code duplicated, block: B:123:0x0716  */
    /* JADX WARN: Code duplicated, block: B:129:0x077a  */
    /* JADX WARN: Code duplicated, block: B:132:0x07b2  */
    /* JADX WARN: Code duplicated, block: B:133:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:136:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:141:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:145:0x0829  */
    /* JADX WARN: Code duplicated, block: B:147:0x082f  */
    /* JADX WARN: Code duplicated, block: B:149:0x083b  */
    /* JADX WARN: Code duplicated, block: B:152:0x0845  */
    /* JADX WARN: Code duplicated, block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    /* JADX WARN: Code duplicated, block: B:41:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0090  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:51:0x0104  */
    /* JADX WARN: Code duplicated, block: B:56:0x0132  */
    /* JADX WARN: Code duplicated, block: B:61:0x015a  */
    /* JADX WARN: Code duplicated, block: B:66:0x0183  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:81:0x0279  */
    /* JADX WARN: Code duplicated, block: B:84:0x0285  */
    /* JADX WARN: Code duplicated, block: B:85:0x0289  */
    /* JADX WARN: Code duplicated, block: B:88:0x0329  */
    /* JADX WARN: Code duplicated, block: B:91:0x0335  */
    /* JADX WARN: Code duplicated, block: B:92:0x0339  */
    /* JADX WARN: Code duplicated, block: B:95:0x0487  */
    /* JADX WARN: Code duplicated, block: B:99:0x04d8  */
    public static final void SelectPunchTypeView(final SelectPunchTypeViewModel viewModel, final Function1<? super PunchTypeItem, Unit> onClockIn, final Function1<? super SelectPunchTypeViewModel, Unit> onNavigateToRepairFlow, Modifier modifier, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        boolean z;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        State stateCollectAsStateWithLifecycle;
        Activity activity;
        final ApplicationDialog applicationDialog;
        Object objRememberedValue;
        final CoroutineScope coroutineScope;
        boolean zChanged;
        Object objRememberedValue2;
        final MutableState mutableState;
        boolean zChanged2;
        Object objRememberedValue3;
        final MutableState mutableState2;
        boolean zChanged3;
        Object objRememberedValue4;
        final LoadingViewController loadingViewController;
        boolean zChangedInstance;
        Object objRememberedValue5;
        boolean zChanged4;
        SelectPunchTypeViewKt$SelectPunchTypeView$2$1 selectPunchTypeViewKt$SelectPunchTypeView$2$1RememberedValue;
        Function0<ComposeUiNode> constructor;
        int i3;
        ColumnScopeInstance columnScopeInstance;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> constructor3;
        Function0<ComposeUiNode> constructor4;
        boolean z2;
        boolean z3;
        boolean z4;
        Object objRememberedValue6;
        boolean zChangedInstance2;
        Object objRememberedValue7;
        boolean zChanged5;
        Object objRememberedValue8;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onClockIn, "onClockIn");
        Intrinsics.checkNotNullParameter(onNavigateToRepairFlow, "onNavigateToRepairFlow");
        Composer composerStartRestartGroup = composer.startRestartGroup(1703047014);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SelectPunchTypeView)N(viewModel,onClockIn,onNavigateToRepairFlow,modifier)78@3950L29,79@4012L7,81@4132L7,82@4156L24,83@4214L45,84@4294L45,85@4360L91,88@4484L49,88@4456L77,93@4601L232,93@4569L264,103@4839L5747:SelectPunchTypeView.kt#qe2o6l");
        int i4 = (i & 6) == 0 ? (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onClockIn) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onNavigateToRepairFlow) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                if (i5 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1703047014, i4, -1, "com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeView (SelectPunchTypeView.kt:77)");
                }
                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                activity = Context_ExtKt.activity((Context) objConsume);
                if (activity != null) {
                    throw new IllegalStateException("SelectPunchTypeView requires an Activity host".toString());
                }
                ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localAppDialog);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                applicationDialog = (ApplicationDialog) objConsume2;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 245656915, "CC(remember):SelectPunchTypeView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(viewModel);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 245659475, "CC(remember):SelectPunchTypeView.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(viewModel);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState2 = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 245661633, "CC(remember):SelectPunchTypeView.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(activity);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = LoadingViewController.INSTANCE.create(activity, RO_LOADING_TITLE);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                loadingViewController = (LoadingViewController) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 245665559, "CC(remember):SelectPunchTypeView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(loadingViewController);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SelectPunchTypeViewKt.SelectPunchTypeView$lambda$8$0(loadingViewController, (DisposableEffectScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.DisposableEffect(loadingViewController, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue5, composerStartRestartGroup, 0);
                Exception exception = SelectPunchTypeView$lambda$0(stateCollectAsStateWithLifecycle).getException();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 245669486, "CC(remember):SelectPunchTypeView.kt#9igjgp");
                zChanged4 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changedInstance(applicationDialog);
                selectPunchTypeViewKt$SelectPunchTypeView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged4 || selectPunchTypeViewKt$SelectPunchTypeView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    selectPunchTypeViewKt$SelectPunchTypeView$2$1RememberedValue = new SelectPunchTypeViewKt$SelectPunchTypeView$2$1(stateCollectAsStateWithLifecycle, applicationDialog, null);
                    composerStartRestartGroup.updateRememberedValue(selectPunchTypeViewKt$SelectPunchTypeView$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(exception, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) selectPunchTypeViewKt$SelectPunchTypeView$2$1RememberedValue, composerStartRestartGroup, 0);
                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(16.0f), 7, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier modifier4 = companion;
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                i3 = i4;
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
                columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1641021826, "C110@5023L743:SelectPunchTypeView.kt#qe2o6l");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1999269212, "C114@5167L30,115@5210L202,122@5425L30,123@5468L176,129@5657L30,130@5700L56:SelectPunchTypeView.kt#qe2o6l");
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), composerStartRestartGroup, 6);
                BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape()), Dp.m9424constructorimpl(5.0f)), Dp.m9424constructorimpl(45.0f)), ColorKt.getGrey62(), null, 2, null), composerStartRestartGroup, 0);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), composerStartRestartGroup, 6);
                TextKt.m4297TextNvy7gAk(SelectPunchTypeView$lambda$0(stateCollectAsStateWithLifecycle).getTitle(), null, ColorKt.getSecondaryText(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597824, 0, 262058);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), composerStartRestartGroup, 6);
                DividerKt.m3624HorizontalDivider9IZ8Weo(null, Dp.m9424constructorimpl(1.0f), ColorKt.getDividerGrey(), composerStartRestartGroup, 432, 1);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (SelectPunchTypeView$lambda$0(stateCollectAsStateWithLifecycle).getException() != null) {
                    composerStartRestartGroup.startReplaceGroup(-1640380034);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "137@5979L1037,134@5819L1212");
                    boolean zSelectPunchTypeView$lambda$5 = SelectPunchTypeView$lambda$5(mutableState2);
                    Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1055468541, "CC(remember):SelectPunchTypeView.kt#9igjgp");
                    zChanged5 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(loadingViewController) | composerStartRestartGroup.changedInstance(applicationDialog) | composerStartRestartGroup.changedInstance(viewModel);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged5 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SelectPunchTypeViewKt.SelectPunchTypeView$lambda$10$1$0(coroutineScope, mutableState2, loadingViewController, applicationDialog, viewModel);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function0);
                        objRememberedValue8 = function0;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    SelectPunchTypeErrorContent(zSelectPunchTypeView$lambda$5, modifierWeight$default, (Function0) objRememberedValue8, composerStartRestartGroup, 0, 0);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1639076763);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "163@7209L21,159@7061L913,183@7988L2582");
                    Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(SelectableGroupKt.selectableGroup(ScrollKt.verticalScroll$default(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null)), Dp.m9424constructorimpl(32.0f), Dp.m9424constructorimpl(20.0f));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(8.0f));
                    Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, centerHorizontally2, composerStartRestartGroup, 54);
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
                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1279533467, "C169@7504L161,174@7682L30:SelectPunchTypeView.kt#qe2o6l");
                    TextKt.m4297TextNvy7gAk(viewModel.getInstructionMessage(), null, ColorKt.getSecondaryText(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 24960, 0, 262122);
                    SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f)), composerStartRestartGroup, 6);
                    composerStartRestartGroup.startReplaceGroup(-872551640);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*178@7878L41,176@7788L154");
                    for (PunchTypeItem punchTypeItem : SelectPunchTypeView$lambda$0(stateCollectAsStateWithLifecycle).getPunchTypeItems()) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -716215717, "CC(remember):SelectPunchTypeView.kt#9igjgp");
                        zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
                        objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                        if (!zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue7 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SelectPunchTypeViewKt.SelectPunchTypeView$lambda$10$2$0$0$0(viewModel, (PunchTypeItem) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        PunchTypeItemRow(punchTypeItem, (Function1) objRememberedValue7, composerStartRestartGroup, 0);
                    }
                    composerStartRestartGroup.endReplaceGroup();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierM2045paddingVpY3zN5 = PaddingKt.m2045paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(32.0f), Dp.m9424constructorimpl(12.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN5);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor4);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                    ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1804793680, "C193@8433L2104,188@8168L2388:SelectPunchTypeView.kt#qe2o6l");
                    String buttonTitle = SelectPunchTypeView$lambda$0(stateCollectAsStateWithLifecycle).getButtonTitle();
                    if (SelectPunchTypeView$lambda$0(stateCollectAsStateWithLifecycle).isButtonEnabled() || SelectPunchTypeView$lambda$2(mutableState)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    float fM9424constructorimpl = Dp.m9424constructorimpl(45.0f);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 196774679, "CC(remember):SelectPunchTypeView.kt#9igjgp");
                    boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(loadingViewController) | composerStartRestartGroup.changedInstance(applicationDialog);
                    if ((i3 & 896) == 256) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zChangedInstance3 | z3 | ((i3 & 112) == 32);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (!z4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        Function0 function1 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SelectPunchTypeViewKt.SelectPunchTypeView$lambda$10$3$0$0(viewModel, coroutineScope, onNavigateToRepairFlow, onClockIn, mutableState, loadingViewController, applicationDialog);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function1);
                        objRememberedValue6 = function1;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CCCDefaultButtonKt.m10651CCCDefaultButtonA6OwG0Y(modifierFillMaxWidth$default2, buttonTitle, z2, 0L, 0L, 0L, 0L, null, fM9424constructorimpl, (Function0) objRememberedValue6, composerStartRestartGroup, 100663302, 248);
                    composerStartRestartGroup = composerStartRestartGroup;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                }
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
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SelectPunchTypeViewKt.SelectPunchTypeView$lambda$11(viewModel, onClockIn, onNavigateToRepairFlow, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        modifier2 = modifier;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i5 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1703047014, i4, -1, "com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeView (SelectPunchTypeView.kt:77)");
            }
            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localContext2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            activity = Context_ExtKt.activity((Context) objConsume3);
            if (activity != null) {
                throw new IllegalStateException("SelectPunchTypeView requires an Activity host".toString());
            }
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog2 = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localAppDialog2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            applicationDialog = (ApplicationDialog) objConsume4;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 245656915, "CC(remember):SelectPunchTypeView.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(viewModel);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 245659475, "CC(remember):SelectPunchTypeView.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(viewModel);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            } else {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState2 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 245661633, "CC(remember):SelectPunchTypeView.kt#9igjgp");
            zChanged3 = composerStartRestartGroup.changed(activity);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (!zChanged3) {
                objRememberedValue4 = LoadingViewController.INSTANCE.create(activity, RO_LOADING_TITLE);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = LoadingViewController.INSTANCE.create(activity, RO_LOADING_TITLE);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            loadingViewController = (LoadingViewController) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 245665559, "CC(remember):SelectPunchTypeView.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(loadingViewController);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue5 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SelectPunchTypeViewKt.SelectPunchTypeView$lambda$8$0(loadingViewController, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SelectPunchTypeViewKt.SelectPunchTypeView$lambda$8$0(loadingViewController, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.DisposableEffect(loadingViewController, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue5, composerStartRestartGroup, 0);
            Exception exception2 = SelectPunchTypeView$lambda$0(stateCollectAsStateWithLifecycle).getException();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 245669486, "CC(remember):SelectPunchTypeView.kt#9igjgp");
            zChanged4 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changedInstance(applicationDialog);
            selectPunchTypeViewKt$SelectPunchTypeView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged4) {
                selectPunchTypeViewKt$SelectPunchTypeView$2$1RememberedValue = new SelectPunchTypeViewKt$SelectPunchTypeView$2$1(stateCollectAsStateWithLifecycle, applicationDialog, null);
                composerStartRestartGroup.updateRememberedValue(selectPunchTypeViewKt$SelectPunchTypeView$2$1RememberedValue);
            } else {
                selectPunchTypeViewKt$SelectPunchTypeView$2$1RememberedValue = new SelectPunchTypeViewKt$SelectPunchTypeView$2$1(stateCollectAsStateWithLifecycle, applicationDialog, null);
                composerStartRestartGroup.updateRememberedValue(selectPunchTypeViewKt$SelectPunchTypeView$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(exception2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) selectPunchTypeViewKt$SelectPunchTypeView$2$1RememberedValue, composerStartRestartGroup, 0);
            Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxHeight$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(16.0f), 7, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier modifier5 = companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default2);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            i3 = i4;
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
            Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1641021826, "C110@5023L743:SelectPunchTypeView.kt#qe2o6l");
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Horizontal centerHorizontally3 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy6 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally3, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default3);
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
            Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyColumnMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1999269212, "C114@5167L30,115@5210L202,122@5425L30,123@5468L176,129@5657L30,130@5700L56:SelectPunchTypeView.kt#qe2o6l");
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), composerStartRestartGroup, 6);
            BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2095width3ABfNKs(SizeKt.m2076height3ABfNKs(ClipKt.clip(Modifier.INSTANCE, RoundedCornerShapeKt.getCircleShape()), Dp.m9424constructorimpl(5.0f)), Dp.m9424constructorimpl(45.0f)), ColorKt.getGrey62(), null, 2, null), composerStartRestartGroup, 0);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), composerStartRestartGroup, 6);
            TextKt.m4297TextNvy7gAk(SelectPunchTypeView$lambda$0(stateCollectAsStateWithLifecycle).getTitle(), null, ColorKt.getSecondaryText(), null, TextUnitKt.getSp(16), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597824, 0, 262058);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(10.0f)), composerStartRestartGroup, 6);
            DividerKt.m3624HorizontalDivider9IZ8Weo(null, Dp.m9424constructorimpl(1.0f), ColorKt.getDividerGrey(), composerStartRestartGroup, 432, 1);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (SelectPunchTypeView$lambda$0(stateCollectAsStateWithLifecycle).getException() != null) {
                composerStartRestartGroup.startReplaceGroup(-1640380034);
                ComposerKt.sourceInformation(composerStartRestartGroup, "137@5979L1037,134@5819L1212");
                boolean zSelectPunchTypeView$lambda$6 = SelectPunchTypeView$lambda$5(mutableState2);
                Modifier modifierWeight$default2 = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1055468541, "CC(remember):SelectPunchTypeView.kt#9igjgp");
                zChanged5 = composerStartRestartGroup.changed(mutableState2) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(loadingViewController) | composerStartRestartGroup.changedInstance(applicationDialog) | composerStartRestartGroup.changedInstance(viewModel);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (!zChanged5) {
                    Function0 function2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SelectPunchTypeViewKt.SelectPunchTypeView$lambda$10$1$0(coroutineScope, mutableState2, loadingViewController, applicationDialog, viewModel);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function2);
                    objRememberedValue8 = function2;
                } else {
                    Function0 function3 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SelectPunchTypeViewKt.SelectPunchTypeView$lambda$10$1$0(coroutineScope, mutableState2, loadingViewController, applicationDialog, viewModel);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function3);
                    objRememberedValue8 = function3;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SelectPunchTypeErrorContent(zSelectPunchTypeView$lambda$6, modifierWeight$default2, (Function0) objRememberedValue8, composerStartRestartGroup, 0, 0);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-1639076763);
                ComposerKt.sourceInformation(composerStartRestartGroup, "163@7209L21,159@7061L913,183@7988L2582");
                Modifier modifierM2045paddingVpY3zN6 = PaddingKt.m2045paddingVpY3zN4(SelectableGroupKt.selectableGroup(ScrollKt.verticalScroll$default(ColumnScope.weight$default(columnScopeInstance, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null)), Dp.m9424constructorimpl(32.0f), Dp.m9424constructorimpl(20.0f));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_5 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(8.0f));
                Alignment.Horizontal centerHorizontally4 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy7 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_5, centerHorizontally4, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN6);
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
                Composer composerM5689constructorimpl7 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl7, measurePolicyColumnMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance6 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1279533467, "C169@7504L161,174@7682L30:SelectPunchTypeView.kt#qe2o6l");
                TextKt.m4297TextNvy7gAk(viewModel.getInstructionMessage(), null, ColorKt.getSecondaryText(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 24960, 0, 262122);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(12.0f)), composerStartRestartGroup, 6);
                composerStartRestartGroup.startReplaceGroup(-872551640);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*178@7878L41,176@7788L154");
                while (r9.hasNext()) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -716215717, "CC(remember):SelectPunchTypeView.kt#9igjgp");
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2) {
                        objRememberedValue7 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SelectPunchTypeViewKt.SelectPunchTypeView$lambda$10$2$0$0$0(viewModel, (PunchTypeItem) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        objRememberedValue7 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SelectPunchTypeViewKt.SelectPunchTypeView$lambda$10$2$0$0$0(viewModel, (PunchTypeItem) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    PunchTypeItemRow(punchTypeItem, (Function1) objRememberedValue7, composerStartRestartGroup, 0);
                }
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierM2045paddingVpY3zN7 = PaddingKt.m2045paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(32.0f), Dp.m9424constructorimpl(12.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy8 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN7);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor4);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl8 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl8, measurePolicyColumnMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance7 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1804793680, "C193@8433L2104,188@8168L2388:SelectPunchTypeView.kt#qe2o6l");
                String buttonTitle2 = SelectPunchTypeView$lambda$0(stateCollectAsStateWithLifecycle).getButtonTitle();
                if (SelectPunchTypeView$lambda$0(stateCollectAsStateWithLifecycle).isButtonEnabled()) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                float fM9424constructorimpl2 = Dp.m9424constructorimpl(45.0f);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 196774679, "CC(remember):SelectPunchTypeView.kt#9igjgp");
                boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(loadingViewController) | composerStartRestartGroup.changedInstance(applicationDialog);
                if ((i3 & 896) == 256) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zChangedInstance4 | z3 | ((i3 & 112) == 32);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (!z4) {
                    Function0 function4 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SelectPunchTypeViewKt.SelectPunchTypeView$lambda$10$3$0$0(viewModel, coroutineScope, onNavigateToRepairFlow, onClockIn, mutableState, loadingViewController, applicationDialog);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function4);
                    objRememberedValue6 = function4;
                } else {
                    Function0 function5 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SelectPunchTypeViewKt.SelectPunchTypeView$lambda$10$3$0$0(viewModel, coroutineScope, onNavigateToRepairFlow, onClockIn, mutableState, loadingViewController, applicationDialog);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function5);
                    objRememberedValue6 = function5;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CCCDefaultButtonKt.m10651CCCDefaultButtonA6OwG0Y(modifierFillMaxWidth$default4, buttonTitle2, z2, 0L, 0L, 0L, 0L, null, fM9424constructorimpl2, (Function0) objRememberedValue6, composerStartRestartGroup, 100663302, 248);
                composerStartRestartGroup = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
            }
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
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SelectPunchTypeViewKt.SelectPunchTypeView$lambda$11(viewModel, onClockIn, onNavigateToRepairFlow, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean SelectPunchTypeView$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SelectPunchTypeView$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean SelectPunchTypeView$lambda$5(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SelectPunchTypeView$lambda$6(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectPunchTypeView$lambda$10$1$0(CoroutineScope coroutineScope, MutableState mutableState, LoadingViewController loadingViewController, ApplicationDialog applicationDialog, SelectPunchTypeViewModel selectPunchTypeViewModel) {
        if (!SelectPunchTypeView$lambda$5(mutableState)) {
            SelectPunchTypeView$lambda$6(mutableState, true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SelectPunchTypeViewKt$SelectPunchTypeView$3$2$1$1(loadingViewController, applicationDialog, selectPunchTypeViewModel, mutableState, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectPunchTypeView$lambda$10$2$0$0$0(SelectPunchTypeViewModel selectPunchTypeViewModel, PunchTypeItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        selectPunchTypeViewModel.onPunchTypeItemSelected(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SelectPunchTypeView$lambda$10$3$0$0(SelectPunchTypeViewModel selectPunchTypeViewModel, CoroutineScope coroutineScope, Function1 function1, Function1 function2, MutableState mutableState, LoadingViewController loadingViewController, ApplicationDialog applicationDialog) {
        selectPunchTypeViewModel.updatePunch();
        PunchTypeItem selectedPunchTypeItem = selectPunchTypeViewModel.getSelectedPunchTypeItem();
        if (selectedPunchTypeItem == null) {
            return Unit.INSTANCE;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[selectedPunchTypeItem.getType().ordinal()];
        if (i == 1 && selectedPunchTypeItem.getPreDefinedPunchType() == PreDefinedPunchType.RepairOrders) {
            if (SelectPunchTypeView$lambda$2(mutableState)) {
                return Unit.INSTANCE;
            }
            SelectPunchTypeView$lambda$3(mutableState, true);
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SelectPunchTypeViewKt$SelectPunchTypeView$3$4$1$1$1(loadingViewController, applicationDialog, function1, selectPunchTypeViewModel, mutableState, null), 3, null);
        } else if (i == 1) {
            function1.invoke(selectPunchTypeViewModel);
        } else {
            function2.invoke(selectedPunchTypeItem);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    /* JADX WARN: Code duplicated, block: B:25:0x004f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:34:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:39:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:45:0x00da  */
    /* JADX WARN: Code duplicated, block: B:46:0x00de  */
    /* JADX WARN: Code duplicated, block: B:49:0x0229  */
    /* JADX WARN: Code duplicated, block: B:51:0x022f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0239  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void SelectPunchTypeErrorContent(final boolean z, Modifier modifier, final Function0<Unit> onRefresh, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        Function0<ComposeUiNode> constructor;
        int i5;
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2000366478);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SelectPunchTypeErrorContent)N(isRefreshing,modifier,onRefresh)241@10741L1103:SelectPunchTypeView.kt#qe2o6l");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(onRefresh)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i4 = i3;
            if ((i4 & 147) != 146) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                if (i6 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-2000366478, i4, -1, "com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeErrorContent (SelectPunchTypeView.kt:240)");
                }
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null);
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1400097756, "C247@10948L53,246@10919L177,251@11105L30,252@11144L126,257@11279L30,258@11318L215,264@11542L30,265@11581L257:SelectPunchTypeView.kt#qe2o6l");
                ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_timeclock_punchin, composerStartRestartGroup, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | 432, 120);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), composerStartRestartGroup, 6);
                TextKt.m4297TextNvy7gAk("Failed to get punch types", null, ColorKt.getPrimaryText(), null, TextUnitKt.getSp(18), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 24966, 0, 262122);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), composerStartRestartGroup, 6);
                TextKt.m4297TextNvy7gAk("Something went wrong\nPlease try again.", null, ColorKt.getSecondaryText(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 24966, 0, 261098);
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), composerStartRestartGroup, 6);
                Modifier modifier5 = modifier4;
                CCCDefaultButtonKt.m10651CCCDefaultButtonA6OwG0Y(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(140.0f)), Dp.m9424constructorimpl(40.0f)), "REFRESH", !z, 0L, 0L, 0L, 0L, RectangleShapeKt.getRectangleShape(), 0.0f, onRefresh, composerStartRestartGroup, ((i4 << 21) & 1879048192) | 12582966, 376);
                composerStartRestartGroup = composerStartRestartGroup;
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
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SelectPunchTypeViewKt.SelectPunchTypeErrorContent$lambda$1(z, modifier3, onRefresh, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        modifier2 = modifier;
        if ((i & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(onRefresh)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        }
        i4 = i3;
        if ((i4 & 147) != 146) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z2, i4 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i6 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2000366478, i4, -1, "com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeErrorContent (SelectPunchTypeView.kt:240)");
            }
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(modifier4, 0.0f, 1, null);
            Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical center2 = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(center2, centerHorizontally2, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default2);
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
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1400097756, "C247@10948L53,246@10919L177,251@11105L30,252@11144L126,257@11279L30,258@11318L215,264@11542L30,265@11581L257:SelectPunchTypeView.kt#qe2o6l");
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_timeclock_punchin, composerStartRestartGroup, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(64.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | 432, 120);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), composerStartRestartGroup, 6);
            TextKt.m4297TextNvy7gAk("Failed to get punch types", null, ColorKt.getPrimaryText(), null, TextUnitKt.getSp(18), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 24966, 0, 262122);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(16.0f)), composerStartRestartGroup, 6);
            TextKt.m4297TextNvy7gAk("Something went wrong\nPlease try again.", null, ColorKt.getSecondaryText(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 24966, 0, 261098);
            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f)), composerStartRestartGroup, 6);
            Modifier modifier6 = modifier4;
            CCCDefaultButtonKt.m10651CCCDefaultButtonA6OwG0Y(SizeKt.m2076height3ABfNKs(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(140.0f)), Dp.m9424constructorimpl(40.0f)), "REFRESH", !z, 0L, 0L, 0L, 0L, RectangleShapeKt.getRectangleShape(), 0.0f, onRefresh, composerStartRestartGroup, ((i4 << 21) & 1879048192) | 12582966, 376);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier6;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SelectPunchTypeViewKt.SelectPunchTypeErrorContent$lambda$1(z, modifier3, onRefresh, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void PunchTypeItemRow(final PunchTypeItem item, final Function1<? super PunchTypeItem, Unit> onSelect, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(onSelect, "onSelect");
        Composer composerStartRestartGroup = composer.startRestartGroup(-308779259);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PunchTypeItemRow)N(item,onSelect)294@12487L18,285@12153L856:SelectPunchTypeView.kt#qe2o6l");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(item) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onSelect) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-308779259, i2, -1, "com.cccis.cccone.views.home.timeclock.selectPunchType.PunchTypeItemRow (SelectPunchTypeView.kt:281)");
            }
            long primaryBlue = item.isSelected() ? ColorKt.getPrimaryBlue() : Color.INSTANCE.m6624getWhite0d7_KjU();
            long jM6624getWhite0d7_KjU = item.isSelected() ? Color.INSTANCE.m6624getWhite0d7_KjU() : ColorKt.getPrimaryText();
            long jM6624getWhite0d7_KjU2 = item.isSelected() ? Color.INSTANCE.m6624getWhite0d7_KjU() : ColorKt.getGrey46();
            Modifier modifierM1466borderxT4_qwU = BorderKt.m1466borderxT4_qwU(BackgroundKt.m1455backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f))), primaryBlue, null, 2, null), Dp.m9424constructorimpl(1.0f), ColorKt.getPrimaryBlue(), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f)));
            boolean zIsSelected = item.isSelected();
            Role roleM8610boximpl = Role.m8610boximpl(Role.INSTANCE.m8622getRadioButtono7Vup1c());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -384104681, "CC(remember):SelectPunchTypeView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(item) | ((i2 & 112) == 32);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SelectPunchTypeViewKt.PunchTypeItemRow$lambda$0$0(onSelect, item);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM2044padding3ABfNKs = PaddingKt.m2044padding3ABfNKs(SelectableKt.m2319selectableoSLSa3U$default(modifierM1466borderxT4_qwU, zIsSelected, false, roleM8610boximpl, null, (Function0) objRememberedValue, 10, null), Dp.m9424constructorimpl(12.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1248286598, "C301@12711L44,300@12683L196,306@12888L115:SelectPunchTypeView.kt#qe2o6l");
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(punchTypeIconRes(item), composerStartRestartGroup, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f)), jM6624getWhite0d7_KjU2, composerStartRestartGroup, Painter.$stable | 432, 0);
            TextKt.m4297TextNvy7gAk(item.getSelectionDisplayName(), null, jM6624getWhite0d7_KjU, null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 24576, 0, 262122);
            composerStartRestartGroup = composerStartRestartGroup;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SelectPunchTypeViewKt.PunchTypeItemRow$lambda$2(item, onSelect, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PunchTypeItemRow$lambda$0$0(Function1 function1, PunchTypeItem punchTypeItem) {
        function1.invoke(punchTypeItem);
        return Unit.INSTANCE;
    }

    private static final int punchTypeIconRes(PunchTypeItem punchTypeItem) {
        switch (WhenMappings.$EnumSwitchMapping$1[iconKind(punchTypeItem).ordinal()]) {
            case 1:
                return R.drawable.ic_timeclock_break_paid;
            case 2:
                return R.drawable.ic_timeclock_break_unpaid;
            case 3:
                return R.drawable.ic_timeclock_repair_orders;
            case 4:
                return R.drawable.ic_timeclock_team;
            case 5:
                return R.drawable.ic_timeclock_shop_time;
            case 6:
                return R.drawable.ic_timeclock_punch_type;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    private static final PunchTypeIconKind iconKind(PunchTypeItem punchTypeItem) {
        if (punchTypeItem.getType() == PunchType.Break && punchTypeItem.isPaid()) {
            return PunchTypeIconKind.PaidBreak;
        }
        if (punchTypeItem.getType() == PunchType.Break) {
            return PunchTypeIconKind.UnpaidBreak;
        }
        if (punchTypeItem.getPreDefinedPunchType() == PreDefinedPunchType.RepairOrders) {
            return PunchTypeIconKind.RepairOrders;
        }
        if (punchTypeItem.getPreDefinedPunchType() == PreDefinedPunchType.Teams) {
            return PunchTypeIconKind.Team;
        }
        return StringsKt.equals(punchTypeItem.getName(), SHOP_TIME_LABEL, true) ? PunchTypeIconKind.ShopTime : PunchTypeIconKind.Work;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult SelectPunchTypeView$lambda$8$0(final LoadingViewController loadingViewController, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.cccis.cccone.views.home.timeclock.selectPunchType.SelectPunchTypeViewKt$SelectPunchTypeView$lambda$8$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                loadingViewController.dispose();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SelectPunchTypeModel SelectPunchTypeView$lambda$0(State<SelectPunchTypeModel> state) {
        return state.getValue();
    }
}
