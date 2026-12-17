package com.cccis.cccone.views.home.timeclock;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPaddingKt;
import androidx.compose.foundation.layout.WindowInsets_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CardDefaults;
import androidx.compose.material3.CardKt;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.profileinstaller.ProfileVerifier;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.sheet.CCCModalSheetKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchValidationErrorModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardHeaderModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ActiveClockedOutContentViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ClockedInContentViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.ClockedOutContentViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.OnBreakContentViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockContentViewModelBase;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockErrorContentViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockCardContent.TimeClockGeofenceErrorContentViewModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.punchConfirmation.PunchInConfirmationModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.timeClockPunch.selectPunchType.SelectPunchTypeViewModel;
import com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActions;
import com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActionsKt;
import com.cccis.cccone.views.home.timeclock.content.ActiveClockedOutContentViewKt;
import com.cccis.cccone.views.home.timeclock.content.ClockedInWorkContentViewKt;
import com.cccis.cccone.views.home.timeclock.content.InactiveClockedOutContentViewKt;
import com.cccis.cccone.views.home.timeclock.content.OnBreakContentViewKt;
import com.cccis.cccone.views.home.timeclock.content.TimeClockErrorContentViewKt;
import com.cccis.cccone.views.home.timeclock.content.TimeClockLocationErrorContentViewKt;
import com.cccis.cccone.views.home.timeclock.content.TimeClockLocationPendingContentViewKt;
import com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchFlowHostKt;
import com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt;
import com.cccis.cccone.xrfmobile.services.geoLocation.GeoLocationServiceWrapper;
import com.cccis.cccone.xrfmobile.services.location.IGeoLocationService;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: TimeClockHomeCardView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\u001a\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0000\u001a%\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0007¢\u0006\u0002\u0010\r\u001a \u0010\u000e\u001a\u00020\b2\u0011\u0010\u000f\u001a\r\u0012\u0004\u0012\u00020\b0\f¢\u0006\u0002\b\u0010H\u0003¢\u0006\u0002\u0010\u0011\u001a5\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00042\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0001¢\u0006\u0002\u0010\u0019\u001a\u0085\u0001\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\f2\u0006\u0010#\u001a\u00020\u00042\b\b\u0002\u0010$\u001a\u00020\u00042\b\b\u0002\u0010%\u001a\u00020\u0004H\u0001¢\u0006\u0002\u0010&\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006'²\u0006\n\u0010\u0015\u001a\u00020(X\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u0084\u0002²\u0006\n\u0010$\u001a\u00020\u0004X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0004X\u008a\u008e\u0002"}, d2 = {"FORGOT_TO_CLOCK_OUT_TITLE", "", "FORGOT_TO_CLOCK_OUT_MESSAGE", "shouldPresentForgotToClockOutDialog", "", "hasPastTimeCardActivePunch", "isDialogPending", "TimeClockHomeCardView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardViewModel;", "onOpenDetail", "Lkotlin/Function0;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TimeClockCard", "content", "Landroidx/compose/runtime/Composable;", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "TimeClockHeaderRow", "modifier", "Landroidx/compose/ui/Modifier;", "model", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardHeaderModel;", "showDetailsButton", "onShowDetail", "(Landroidx/compose/ui/Modifier;Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardHeaderModel;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TimeClockContentSlot", "contentViewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockContentViewModelBase;", "onClockIn", "onClockOut", "onBreak", "onResume", "onSwitchWork", "onRefresh", "shouldShowBreak", "hasEverAskedLocation", "isLocationRecheckInFlight", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/timeClockCardContent/TimeClockContentViewModelBase;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZZLandroidx/compose/runtime/Composer;II)V", "androidApp", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardModel;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockHomeCardViewKt {
    public static final String FORGOT_TO_CLOCK_OUT_MESSAGE = "It appears you forgot to clock out of your last punch. You can punch-in today, but talk to your manager, so they correct your timecard.";
    public static final String FORGOT_TO_CLOCK_OUT_TITLE = "Forgot to Clock Out";

    static final Unit TimeClockCard$lambda$1(Function2 function2, int i, Composer composer, int i2) {
        TimeClockCard(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockContentSlot$lambda$0(TimeClockContentViewModelBase timeClockContentViewModelBase, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, boolean z, boolean z2, boolean z3, int i, int i2, Composer composer, int i3) {
        TimeClockContentSlot(timeClockContentViewModelBase, function0, function1, function2, function3, function4, function5, z, z2, z3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit TimeClockHeaderRow$lambda$1(Modifier modifier, TimeClockHomeCardHeaderModel timeClockHomeCardHeaderModel, boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        TimeClockHeaderRow(modifier, timeClockHomeCardHeaderModel, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit TimeClockHomeCardView$lambda$18(TimeClockHomeCardViewModel timeClockHomeCardViewModel, Function0 function0, int i, int i2, Composer composer, int i3) {
        TimeClockHomeCardView(timeClockHomeCardViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final boolean shouldPresentForgotToClockOutDialog(boolean z, boolean z2) {
        return z && z2;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:108:0x0421  */
    /* JADX WARN: Code duplicated, block: B:110:0x0427  */
    /* JADX WARN: Code duplicated, block: B:113:0x0430  */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0087  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:44:0x0127  */
    /* JADX WARN: Code duplicated, block: B:47:0x014c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0171  */
    /* JADX WARN: Code duplicated, block: B:57:0x0199  */
    /* JADX WARN: Code duplicated, block: B:60:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:66:0x0203  */
    /* JADX WARN: Code duplicated, block: B:73:0x0256  */
    /* JADX WARN: Code duplicated, block: B:76:0x028e  */
    /* JADX WARN: Code duplicated, block: B:80:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:82:0x0319  */
    /* JADX WARN: Code duplicated, block: B:85:0x0332  */
    /* JADX WARN: Code duplicated, block: B:86:0x033c  */
    /* JADX WARN: Code duplicated, block: B:90:0x035f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0382  */
    /* JADX WARN: Code duplicated, block: B:95:0x0390  */
    /* JADX WARN: Code duplicated, block: B:99:0x03b3  */
    public static final void TimeClockHomeCardView(final TimeClockHomeCardViewModel timeClockHomeCardViewModel, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        final Function0<Unit> function1;
        boolean z;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0<Unit> function2;
        final State stateCollectAsStateWithLifecycle;
        ApplicationDialog applicationDialog;
        final TimeClockPunchActions timeClockPunchActionsRememberTimeClockPunchActions;
        Scope scopeCurrentKoinScope;
        boolean zChanged;
        Object objRememberedValue;
        final IGeoLocationService iGeoLocationService;
        Object objRememberedValue2;
        final CoroutineScope coroutineScope;
        Object objRememberedValue3;
        final LocationRecheckHandle locationRecheckHandle;
        boolean zChangedInstance;
        Object objRememberedValue4;
        final Function0 function3;
        boolean zChanged2;
        Object objRememberedValue5;
        final MutableState mutableState;
        Object objRememberedValue6;
        final MutableState mutableState2;
        boolean zChanged3;
        TimeClockHomeCardViewKt$TimeClockHomeCardView$2$1 timeClockHomeCardViewKt$TimeClockHomeCardView$2$1RememberedValue;
        boolean zChanged4;
        Object obj;
        boolean z2;
        MutableState mutableState3;
        MutableState mutableState4;
        final SelectPunchTypeViewModel value;
        int i4;
        String str;
        PunchInConfirmationModel value2;
        boolean zChangedInstance2;
        Object objRememberedValue7;
        PunchValidationErrorModel value3;
        boolean zChangedInstance3;
        Object objRememberedValue8;
        boolean zChangedInstance4;
        TimeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1 timeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1RememberedValue;
        int i5;
        boolean zChangedInstance5;
        Object objRememberedValue9;
        Object objRememberedValue10;
        final TimeClockHomeCardViewModel viewModel = timeClockHomeCardViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(2081706223);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockHomeCardView)N(viewModel,onOpenDetail)89@5059L2,91@5100L29,92@5185L29,93@5250L7,94@5276L63,95@5369L33,96@5425L24,97@5476L36,99@5549L108,102@5690L87,107@5915L34,109@6004L343,109@5955L392,121@6460L2186,121@6427L2219,200@10032L718,200@10018L732:TimeClockHomeCardView.kt#wxjvgx");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                function1 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 32 : 16;
            }
            if ((i3 & 19) != 18) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
            } else {
                if (i6 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -935076399, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function2 = (Function0) objRememberedValue10;
                } else {
                    function2 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2081706223, i3, -1, "com.cccis.cccone.views.home.timeclock.TimeClockHomeCardView (TimeClockHomeCardView.kt:90)");
                }
                stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                final State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getContentViewModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
                ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localAppDialog);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                applicationDialog = (ApplicationDialog) objConsume;
                int i7 = i3 & 14;
                timeClockPunchActionsRememberTimeClockPunchActions = TimeClockPunchActionsKt.rememberTimeClockPunchActions(viewModel, applicationDialog, composerStartRestartGroup, i7);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1168520582, "CC(koinInject)N(qualifier,scope)88@2750L18,90@2787L73:Inject.kt#8jjlyv");
                scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1961811197, "CC(remember):Inject.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(IGeoLocationService.class), null, null, 4, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                iGeoLocationService = (IGeoLocationService) objRememberedValue;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                coroutineScope = (CoroutineScope) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -935063021, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new LocationRecheckHandle();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                locationRecheckHandle = (LocationRecheckHandle) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -935060613, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(iGeoLocationService);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Boolean.valueOf(TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$4$0(iGeoLocationService));
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                function3 = (Function0) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -935056122, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(iGeoLocationService);
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(function3.invoke(), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -935048975, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                mutableState2 = (MutableState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Boolean boolValueOf = Boolean.valueOf(TimeClockHomeCardView$lambda$1(stateCollectAsStateWithLifecycle).getHasPastTimeCardActivePunch());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -935045818, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
                zChanged3 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(applicationDialog);
                timeClockHomeCardViewKt$TimeClockHomeCardView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged3 || timeClockHomeCardViewKt$TimeClockHomeCardView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    timeClockHomeCardViewKt$TimeClockHomeCardView$2$1RememberedValue = new TimeClockHomeCardViewKt$TimeClockHomeCardView$2$1(viewModel, applicationDialog, stateCollectAsStateWithLifecycle, null);
                    composerStartRestartGroup.updateRememberedValue(timeClockHomeCardViewKt$TimeClockHomeCardView$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) timeClockHomeCardViewKt$TimeClockHomeCardView$2$1RememberedValue, composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -935029383, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
                zChanged4 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(function3) | composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(locationRecheckHandle) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(iGeoLocationService);
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (!zChanged4 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    z2 = true;
                    obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$12$0(function3, timeClockHomeCardViewModel, locationRecheckHandle, coroutineScope, mutableState, mutableState2, iGeoLocationService, (LifecycleResumePauseEffectScope) obj2);
                        }
                    };
                    mutableState3 = mutableState;
                    mutableState4 = mutableState2;
                    composerStartRestartGroup.updateRememberedValue(obj);
                } else {
                    mutableState3 = mutableState;
                    obj = objRememberedValue11;
                    mutableState4 = mutableState2;
                    z2 = true;
                }
                Function1 function4 = (Function1) obj;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                viewModel = timeClockHomeCardViewModel;
                LifecycleEffectKt.LifecycleResumeEffect(viewModel, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) function4, composerStartRestartGroup, i7, 2);
                value = timeClockPunchActionsRememberTimeClockPunchActions.getSelectPunchTypeViewModel().getValue();
                if (value != null) {
                    composerStartRestartGroup.startReplaceGroup(1081076701);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "172@8794L45,175@8960L10,176@9011L36,179@9210L312,171@8748L774");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -934956836, r6);
                    zChangedInstance5 = composerStartRestartGroup.changedInstance(timeClockPunchActionsRememberTimeClockPunchActions);
                    objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance5 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$13$0(timeClockPunchActionsRememberTimeClockPunchActions);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    i4 = 0;
                    str = "CC(remember):TimeClockHomeCardView.kt#9igjgp";
                    CCCModalSheetKt.m10778CCCModalSheetvBC9BWo((Function0) objRememberedValue9, WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxHeight(Modifier.INSTANCE, 0.9f), WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)), null, null, 0L, 0L, StringResources_androidKt.stringResource(R.string.sheet_close, composerStartRestartGroup, r7), null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(-597475094, z2, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$14(value, timeClockPunchActionsRememberTimeClockPunchActions, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 0, 3078, 7100);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    i4 = r7;
                    str = r6;
                    composerStartRestartGroup.startReplaceGroup(1081835891);
                    composerStartRestartGroup.endReplaceGroup();
                }
                value2 = timeClockPunchActionsRememberTimeClockPunchActions.getConfirmationModel().getValue();
                if (value2 == null) {
                    composerStartRestartGroup.startReplaceGroup(1081880066);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*188@9689L38,186@9602L136");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 833222279, str);
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(timeClockPunchActionsRememberTimeClockPunchActions);
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$15$0$0(timeClockPunchActionsRememberTimeClockPunchActions);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    PunchInConfirmationViewKt.PunchInConfirmationDialog(value2, (Function0) objRememberedValue7, composerStartRestartGroup, i4);
                    Unit unit = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1081880065);
                    composerStartRestartGroup.endReplaceGroup();
                }
                value3 = timeClockPunchActionsRememberTimeClockPunchActions.getPunchValidationError().getValue();
                if (value3 == null) {
                    composerStartRestartGroup.startReplaceGroup(1082098833);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*195@9907L41,196@9972L23,193@9814L192");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1870570574, str);
                    zChangedInstance3 = composerStartRestartGroup.changedInstance(timeClockPunchActionsRememberTimeClockPunchActions);
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance3 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$16$0$0(timeClockPunchActionsRememberTimeClockPunchActions);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    Function0 function5 = (Function0) objRememberedValue8;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1870568512, str);
                    zChangedInstance4 = composerStartRestartGroup.changedInstance(timeClockPunchActionsRememberTimeClockPunchActions);
                    timeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance4 || timeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                        timeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1RememberedValue = new TimeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1(timeClockPunchActionsRememberTimeClockPunchActions);
                        composerStartRestartGroup.updateRememberedValue(timeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1RememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    i5 = 54;
                    TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorDialog(value3, function5, (Function0) ((KFunction) timeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1RememberedValue), composerStartRestartGroup, 0, 0);
                    Unit unit3 = Unit.INSTANCE;
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1082098832);
                    composerStartRestartGroup.endReplaceGroup();
                    i5 = 54;
                }
                final Function0<Unit> function6 = function2;
                final MutableState mutableState5 = mutableState3;
                final MutableState mutableState6 = mutableState4;
                TimeClockCard(ComposableLambdaKt.rememberComposableLambda(-983576139, z2, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$17(function6, timeClockPunchActionsRememberTimeClockPunchActions, stateCollectAsStateWithLifecycle, stateCollectAsStateWithLifecycle2, mutableState5, mutableState6, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, i5), composerStartRestartGroup, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function1 = function6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$18(viewModel, function1, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        function1 = function0;
        if ((i3 & 19) != 18) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i6 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -935076399, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function2 = (Function0) objRememberedValue10;
            } else {
                function2 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2081706223, i3, -1, "com.cccis.cccone.views.home.timeclock.TimeClockHomeCardView (TimeClockHomeCardView.kt:90)");
            }
            stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getContentViewModel(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog2 = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localAppDialog2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            applicationDialog = (ApplicationDialog) objConsume2;
            int i8 = i3 & 14;
            timeClockPunchActionsRememberTimeClockPunchActions = TimeClockPunchActionsKt.rememberTimeClockPunchActions(viewModel, applicationDialog, composerStartRestartGroup, i8);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1168520582, "CC(koinInject)N(qualifier,scope)88@2750L18,90@2787L73:Inject.kt#8jjlyv");
            scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1961811197, "CC(remember):Inject.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed((Object) null) | composerStartRestartGroup.changed(scopeCurrentKoinScope);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(IGeoLocationService.class), null, null, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = Scope.get$default(scopeCurrentKoinScope, Reflection.getOrCreateKotlinClass(IGeoLocationService.class), null, null, 4, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            iGeoLocationService = (IGeoLocationService) objRememberedValue;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            coroutineScope = (CoroutineScope) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -935063021, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new LocationRecheckHandle();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            locationRecheckHandle = (LocationRecheckHandle) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -935060613, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(iGeoLocationService);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (!zChangedInstance) {
                objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$4$0(iGeoLocationService));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$4$0(iGeoLocationService));
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            function3 = (Function0) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -935056122, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(iGeoLocationService);
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(function3.invoke(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(function3.invoke(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -935048975, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            mutableState2 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Boolean boolValueOf2 = Boolean.valueOf(TimeClockHomeCardView$lambda$1(stateCollectAsStateWithLifecycle).getHasPastTimeCardActivePunch());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -935045818, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
            zChanged3 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(applicationDialog);
            timeClockHomeCardViewKt$TimeClockHomeCardView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged3) {
                timeClockHomeCardViewKt$TimeClockHomeCardView$2$1RememberedValue = new TimeClockHomeCardViewKt$TimeClockHomeCardView$2$1(viewModel, applicationDialog, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(timeClockHomeCardViewKt$TimeClockHomeCardView$2$1RememberedValue);
            } else {
                timeClockHomeCardViewKt$TimeClockHomeCardView$2$1RememberedValue = new TimeClockHomeCardViewKt$TimeClockHomeCardView$2$1(viewModel, applicationDialog, stateCollectAsStateWithLifecycle, null);
                composerStartRestartGroup.updateRememberedValue(timeClockHomeCardViewKt$TimeClockHomeCardView$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) timeClockHomeCardViewKt$TimeClockHomeCardView$2$1RememberedValue, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -935029383, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
            zChanged4 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(function3) | composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(locationRecheckHandle) | composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(iGeoLocationService);
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (zChanged4) {
                z2 = true;
                obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$12$0(function3, timeClockHomeCardViewModel, locationRecheckHandle, coroutineScope, mutableState, mutableState2, iGeoLocationService, (LifecycleResumePauseEffectScope) obj2);
                    }
                };
                mutableState3 = mutableState;
                mutableState4 = mutableState2;
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                z2 = true;
                obj = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$12$0(function3, timeClockHomeCardViewModel, locationRecheckHandle, coroutineScope, mutableState, mutableState2, iGeoLocationService, (LifecycleResumePauseEffectScope) obj2);
                    }
                };
                mutableState3 = mutableState;
                mutableState4 = mutableState2;
                composerStartRestartGroup.updateRememberedValue(obj);
            }
            Function1 function7 = (Function1) obj;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            viewModel = timeClockHomeCardViewModel;
            LifecycleEffectKt.LifecycleResumeEffect(viewModel, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) function7, composerStartRestartGroup, i8, 2);
            value = timeClockPunchActionsRememberTimeClockPunchActions.getSelectPunchTypeViewModel().getValue();
            if (value != null) {
                composerStartRestartGroup.startReplaceGroup(1081076701);
                ComposerKt.sourceInformation(composerStartRestartGroup, "172@8794L45,175@8960L10,176@9011L36,179@9210L312,171@8748L774");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -934956836, r6);
                zChangedInstance5 = composerStartRestartGroup.changedInstance(timeClockPunchActionsRememberTimeClockPunchActions);
                objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance5) {
                    objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$13$0(timeClockPunchActionsRememberTimeClockPunchActions);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                } else {
                    objRememberedValue9 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$13$0(timeClockPunchActionsRememberTimeClockPunchActions);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                i4 = 0;
                str = "CC(remember):TimeClockHomeCardView.kt#9igjgp";
                CCCModalSheetKt.m10778CCCModalSheetvBC9BWo((Function0) objRememberedValue9, WindowInsetsPaddingKt.windowInsetsPadding(SizeKt.fillMaxHeight(Modifier.INSTANCE, 0.9f), WindowInsets_androidKt.getStatusBars(WindowInsets.INSTANCE, composerStartRestartGroup, 6)), null, null, 0L, 0L, StringResources_androidKt.stringResource(R.string.sheet_close, composerStartRestartGroup, r7), null, null, false, false, false, null, ComposableLambdaKt.rememberComposableLambda(-597475094, z2, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$14(value, timeClockPunchActionsRememberTimeClockPunchActions, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 0, 3078, 7100);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                i4 = r7;
                str = r6;
                composerStartRestartGroup.startReplaceGroup(1081835891);
                composerStartRestartGroup.endReplaceGroup();
            }
            value2 = timeClockPunchActionsRememberTimeClockPunchActions.getConfirmationModel().getValue();
            if (value2 == null) {
                composerStartRestartGroup.startReplaceGroup(1081880066);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*188@9689L38,186@9602L136");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 833222279, str);
                zChangedInstance2 = composerStartRestartGroup.changedInstance(timeClockPunchActionsRememberTimeClockPunchActions);
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2) {
                    objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$15$0$0(timeClockPunchActionsRememberTimeClockPunchActions);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    objRememberedValue7 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$15$0$0(timeClockPunchActionsRememberTimeClockPunchActions);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                PunchInConfirmationViewKt.PunchInConfirmationDialog(value2, (Function0) objRememberedValue7, composerStartRestartGroup, i4);
                Unit unit5 = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit6 = Unit.INSTANCE;
            } else {
                composerStartRestartGroup.startReplaceGroup(1081880065);
                composerStartRestartGroup.endReplaceGroup();
            }
            value3 = timeClockPunchActionsRememberTimeClockPunchActions.getPunchValidationError().getValue();
            if (value3 == null) {
                composerStartRestartGroup.startReplaceGroup(1082098833);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*195@9907L41,196@9972L23,193@9814L192");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1870570574, str);
                zChangedInstance3 = composerStartRestartGroup.changedInstance(timeClockPunchActionsRememberTimeClockPunchActions);
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance3) {
                    objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$16$0$0(timeClockPunchActionsRememberTimeClockPunchActions);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                } else {
                    objRememberedValue8 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$16$0$0(timeClockPunchActionsRememberTimeClockPunchActions);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                Function0 function8 = (Function0) objRememberedValue8;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1870568512, str);
                zChangedInstance4 = composerStartRestartGroup.changedInstance(timeClockPunchActionsRememberTimeClockPunchActions);
                timeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance4) {
                    timeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1RememberedValue = new TimeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1(timeClockPunchActionsRememberTimeClockPunchActions);
                    composerStartRestartGroup.updateRememberedValue(timeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1RememberedValue);
                } else {
                    timeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1RememberedValue = new TimeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1(timeClockPunchActionsRememberTimeClockPunchActions);
                    composerStartRestartGroup.updateRememberedValue(timeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                i5 = 54;
                TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorDialog(value3, function8, (Function0) ((KFunction) timeClockHomeCardViewKt$TimeClockHomeCardView$7$2$1RememberedValue), composerStartRestartGroup, 0, 0);
                Unit unit7 = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit8 = Unit.INSTANCE;
            } else {
                composerStartRestartGroup.startReplaceGroup(1082098832);
                composerStartRestartGroup.endReplaceGroup();
                i5 = 54;
            }
            final Function0 function9 = function2;
            final MutableState mutableState7 = mutableState3;
            final MutableState mutableState8 = mutableState4;
            TimeClockCard(ComposableLambdaKt.rememberComposableLambda(-983576139, z2, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$17(function9, timeClockPunchActionsRememberTimeClockPunchActions, stateCollectAsStateWithLifecycle, stateCollectAsStateWithLifecycle3, mutableState7, mutableState8, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, i5), composerStartRestartGroup, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function1 = function9;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return TimeClockHomeCardViewKt.TimeClockHomeCardView$lambda$18(viewModel, function1, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean TimeClockHomeCardView$lambda$4$0(IGeoLocationService iGeoLocationService) {
        GeoLocationServiceWrapper geoLocationServiceWrapper = iGeoLocationService instanceof GeoLocationServiceWrapper ? (GeoLocationServiceWrapper) iGeoLocationService : null;
        if (geoLocationServiceWrapper != null) {
            return geoLocationServiceWrapper.hasEverAskedLocationPermission();
        }
        return true;
    }

    private static final boolean TimeClockHomeCardView$lambda$6(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimeClockHomeCardView$lambda$7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TimeClockHomeCardView$lambda$10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean TimeClockHomeCardView$lambda$9(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult TimeClockHomeCardView$lambda$12$0(Function0 function0, TimeClockHomeCardViewModel timeClockHomeCardViewModel, LocationRecheckHandle locationRecheckHandle, CoroutineScope coroutineScope, MutableState mutableState, MutableState mutableState2, IGeoLocationService iGeoLocationService, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        TimeClockHomeCardView$lambda$7(mutableState, ((Boolean) function0.invoke()).booleanValue());
        TimeClockContentViewModelBase value = timeClockHomeCardViewModel.getContentViewModel().getValue();
        if ((value instanceof TimeClockGeofenceErrorContentViewModel) && ((TimeClockGeofenceErrorContentViewModel) value).isLocationError()) {
            Job job = locationRecheckHandle.getJob();
            if (job == null || !job.isActive()) {
                TimeClockHomeCardView$lambda$10(mutableState2, true);
                locationRecheckHandle.setJob(BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TimeClockHomeCardViewKt$TimeClockHomeCardView$3$1$1(iGeoLocationService, function0, timeClockHomeCardViewModel, mutableState, mutableState2, null), 3, null));
            }
        } else {
            timeClockHomeCardViewModel.refreshContentViewModel();
        }
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$TimeClockHomeCardView$lambda$12$0$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockHomeCardView$lambda$13$0(TimeClockPunchActions timeClockPunchActions) {
        timeClockPunchActions.setSelectPunchTypeViewModel(null);
        return Unit.INSTANCE;
    }

    static final Unit TimeClockHomeCardView$lambda$14(SelectPunchTypeViewModel selectPunchTypeViewModel, TimeClockPunchActions timeClockPunchActions, ColumnScope CCCModalSheet, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CCCModalSheet, "$this$CCCModalSheet");
        ComposerKt.sourceInformation(composer, "C181@9441L71:TimeClockHomeCardView.kt#wxjvgx");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-597475094, i, -1, "com.cccis.cccone.views.home.timeclock.TimeClockHomeCardView.<anonymous> (TimeClockHomeCardView.kt:181)");
            }
            TimeClockPunchFlowHostKt.TimeClockPunchFlowHost(selectPunchTypeViewModel, timeClockPunchActions, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockHomeCardView$lambda$15$0$0(TimeClockPunchActions timeClockPunchActions) {
        timeClockPunchActions.setConfirmationModel(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockHomeCardView$lambda$16$0$0(TimeClockPunchActions timeClockPunchActions) {
        timeClockPunchActions.setPunchValidationError(null);
        return Unit.INSTANCE;
    }

    static final Unit TimeClockHomeCardView$lambda$17(Function0 function0, TimeClockPunchActions timeClockPunchActions, State state, State state2, MutableState mutableState, MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C201@10042L157,208@10303L18,209@10348L19,210@10391L16,211@10432L17,212@10478L21,213@10525L18,206@10208L536:TimeClockHomeCardView.kt#wxjvgx");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-983576139, i, -1, "com.cccis.cccone.views.home.timeclock.TimeClockHomeCardView.<anonymous> (TimeClockHomeCardView.kt:201)");
            }
            TimeClockHeaderRow(null, TimeClockHomeCardView$lambda$1(state).getHeaderModel(), !TimeClockHomeCardView$lambda$1(state).isError(), function0, composer, 0, 1);
            TimeClockContentViewModelBase timeClockContentViewModelBaseTimeClockHomeCardView$lambda$2 = TimeClockHomeCardView$lambda$2(state2);
            ComposerKt.sourceInformationMarkerStart(composer, -323855769, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(timeClockPunchActions);
            TimeClockHomeCardViewKt$TimeClockHomeCardView$8$1$1 timeClockHomeCardViewKt$TimeClockHomeCardView$8$1$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance || timeClockHomeCardViewKt$TimeClockHomeCardView$8$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                timeClockHomeCardViewKt$TimeClockHomeCardView$8$1$1RememberedValue = new TimeClockHomeCardViewKt$TimeClockHomeCardView$8$1$1(timeClockPunchActions);
                composer.updateRememberedValue(timeClockHomeCardViewKt$TimeClockHomeCardView$8$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0 function1 = (Function0) ((KFunction) timeClockHomeCardViewKt$TimeClockHomeCardView$8$1$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -323854328, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(timeClockPunchActions);
            TimeClockHomeCardViewKt$TimeClockHomeCardView$8$2$1 timeClockHomeCardViewKt$TimeClockHomeCardView$8$2$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance2 || timeClockHomeCardViewKt$TimeClockHomeCardView$8$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                timeClockHomeCardViewKt$TimeClockHomeCardView$8$2$1RememberedValue = new TimeClockHomeCardViewKt$TimeClockHomeCardView$8$2$1(timeClockPunchActions);
                composer.updateRememberedValue(timeClockHomeCardViewKt$TimeClockHomeCardView$8$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0 function2 = (Function0) ((KFunction) timeClockHomeCardViewKt$TimeClockHomeCardView$8$2$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -323852955, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(timeClockPunchActions);
            TimeClockHomeCardViewKt$TimeClockHomeCardView$8$3$1 timeClockHomeCardViewKt$TimeClockHomeCardView$8$3$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance3 || timeClockHomeCardViewKt$TimeClockHomeCardView$8$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                timeClockHomeCardViewKt$TimeClockHomeCardView$8$3$1RememberedValue = new TimeClockHomeCardViewKt$TimeClockHomeCardView$8$3$1(timeClockPunchActions);
                composer.updateRememberedValue(timeClockHomeCardViewKt$TimeClockHomeCardView$8$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0 function3 = (Function0) ((KFunction) timeClockHomeCardViewKt$TimeClockHomeCardView$8$3$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -323851642, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
            boolean zChangedInstance4 = composer.changedInstance(timeClockPunchActions);
            TimeClockHomeCardViewKt$TimeClockHomeCardView$8$4$1 timeClockHomeCardViewKt$TimeClockHomeCardView$8$4$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance4 || timeClockHomeCardViewKt$TimeClockHomeCardView$8$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                timeClockHomeCardViewKt$TimeClockHomeCardView$8$4$1RememberedValue = new TimeClockHomeCardViewKt$TimeClockHomeCardView$8$4$1(timeClockPunchActions);
                composer.updateRememberedValue(timeClockHomeCardViewKt$TimeClockHomeCardView$8$4$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0 function4 = (Function0) ((KFunction) timeClockHomeCardViewKt$TimeClockHomeCardView$8$4$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -323850166, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
            boolean zChangedInstance5 = composer.changedInstance(timeClockPunchActions);
            TimeClockHomeCardViewKt$TimeClockHomeCardView$8$5$1 timeClockHomeCardViewKt$TimeClockHomeCardView$8$5$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance5 || timeClockHomeCardViewKt$TimeClockHomeCardView$8$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                timeClockHomeCardViewKt$TimeClockHomeCardView$8$5$1RememberedValue = new TimeClockHomeCardViewKt$TimeClockHomeCardView$8$5$1(timeClockPunchActions);
                composer.updateRememberedValue(timeClockHomeCardViewKt$TimeClockHomeCardView$8$5$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Function0 function5 = (Function0) ((KFunction) timeClockHomeCardViewKt$TimeClockHomeCardView$8$5$1RememberedValue);
            ComposerKt.sourceInformationMarkerStart(composer, -323848665, "CC(remember):TimeClockHomeCardView.kt#9igjgp");
            boolean zChangedInstance6 = composer.changedInstance(timeClockPunchActions);
            TimeClockHomeCardViewKt$TimeClockHomeCardView$8$6$1 timeClockHomeCardViewKt$TimeClockHomeCardView$8$6$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance6 || timeClockHomeCardViewKt$TimeClockHomeCardView$8$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                timeClockHomeCardViewKt$TimeClockHomeCardView$8$6$1RememberedValue = new TimeClockHomeCardViewKt$TimeClockHomeCardView$8$6$1(timeClockPunchActions);
                composer.updateRememberedValue(timeClockHomeCardViewKt$TimeClockHomeCardView$8$6$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            TimeClockContentSlot(timeClockContentViewModelBaseTimeClockHomeCardView$lambda$2, function1, function2, function3, function4, function5, (Function0) ((KFunction) timeClockHomeCardViewKt$TimeClockHomeCardView$8$6$1RememberedValue), true ^ TimeClockHomeCardView$lambda$1(state).getBreakPunchItems().isEmpty(), TimeClockHomeCardView$lambda$6(mutableState), TimeClockHomeCardView$lambda$9(mutableState2), composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void TimeClockCard(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(216782826);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockCard)N(content)228@11046L38,229@11092L142,223@10831L403:TimeClockHomeCardView.kt#wxjvgx");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(216782826, i2, -1, "com.cccis.cccone.views.home.timeclock.TimeClockCard (TimeClockHomeCardView.kt:222)");
            }
            CardKt.Card(PaddingKt.m2047paddingqDBjuR0(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(14.0f), Dp.m9424constructorimpl(1.0f), Dp.m9424constructorimpl(14.0f), Dp.m9424constructorimpl(10.0f)), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f)), null, CardDefaults.INSTANCE.m3370cardElevationaqJV_2Y(Dp.m9424constructorimpl(4.0f), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, composerStartRestartGroup, (CardDefaults.$stable << 18) | 6, 62), null, ComposableLambdaKt.rememberComposableLambda(-1557010248, true, new Function3() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TimeClockHomeCardViewKt.TimeClockCard$lambda$0(function2, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 20);
            composer2 = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockHomeCardViewKt.TimeClockCard$lambda$1(function2, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit TimeClockCard$lambda$0(Function2 function2, ColumnScope Card, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Card, "$this$Card");
        ComposerKt.sourceInformation(composer, "C230@11102L126:TimeClockHomeCardView.kt#wxjvgx");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1557010248, i, -1, "com.cccis.cccone.views.home.timeclock.TimeClockCard.<anonymous> (TimeClockHomeCardView.kt:230)");
            }
            Modifier modifierM1455backgroundbw27NRU$default = BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1455backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1760360808, "C233@11209L9:TimeClockHomeCardView.kt#wxjvgx");
            function2.invoke(composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void TimeClockHeaderRow(Modifier modifier, final TimeClockHomeCardHeaderModel model, final boolean z, final Function0<Unit> onShowDetail, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onShowDetail, "onShowDetail");
        Composer composerStartRestartGroup = composer.startRestartGroup(-265112491);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockHeaderRow)N(modifier,model,showDetailsButton,onShowDetail)245@11428L1438:TimeClockHomeCardView.kt#wxjvgx");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(model) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onShowDetail) ? 2048 : 1024;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-265112491, i3, -1, "com.cccis.cccone.views.home.timeclock.TimeClockHeaderRow (TimeClockHomeCardView.kt:244)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1423760789, "C246@11481L1379:TimeClockHomeCardView.kt#wxjvgx");
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(40.0f)), Dp.m9424constructorimpl(13.0f), 0.0f, Dp.m9424constructorimpl(0.0f), 0.0f, 10, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -318116148, "C253@11722L227,269@12291L38:TimeClockHomeCardView.kt#wxjvgx");
            Modifier modifier4 = companion;
            int i5 = i3;
            TextKt.m4297TextNvy7gAk(model.getTitle(), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(16.0f), 0.0f, 0.0f, 13, null), ColorKt.getGrey46(), null, TextUnitKt.getSp(12), null, FontWeight.INSTANCE.getMedium(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597872, 0, 262056);
            composerStartRestartGroup = composerStartRestartGroup;
            String totalTime = model.getTotalTime();
            if (totalTime != null) {
                composerStartRestartGroup.startReplaceGroup(-317886904);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*266@12238L7,261@12001L263");
                Modifier modifierM2048paddingqDBjuR0$default2 = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(13.0f), 0.0f, 0.0f, 13, null);
                long sp = TextUnitKt.getSp(16);
                FontWeight semiBold = FontWeight.INSTANCE.getSemiBold();
                ProvidableCompositionLocal<Color> localContentColor = ContentColorKt.getLocalContentColor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localContentColor);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                TextKt.m4297TextNvy7gAk(totalTime, modifierM2048paddingqDBjuR0$default2, ((Color) objConsume).m6597unboximpl(), null, sp, null, semiBold, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 1597488, 0, 262056);
                composerStartRestartGroup = composerStartRestartGroup;
                Unit unit = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            } else {
                composerStartRestartGroup.startReplaceGroup(-317886905);
                composerStartRestartGroup.endReplaceGroup();
            }
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            if (z) {
                composerStartRestartGroup.startReplaceGroup(-317481362);
                ComposerKt.sourceInformation(composerStartRestartGroup, "271@12383L453");
                IconButtonKt.IconButton(onShowDetail, rowScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterVertically()), false, null, null, null, ComposableSingletons$TimeClockHomeCardViewKt.INSTANCE.m11001getLambda$2086277464$androidApp(), composerStartRestartGroup, ((i5 >> 9) & 14) | 1572864, 60);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-317032141);
                composerStartRestartGroup.endReplaceGroup();
            }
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
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockHomeCardViewKt.TimeClockHeaderRow$lambda$1(modifier3, model, z, onShowDetail, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:108:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:110:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:113:0x0206  */
    /* JADX WARN: Code duplicated, block: B:115:0x020a  */
    /* JADX WARN: Code duplicated, block: B:116:0x023d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0244  */
    /* JADX WARN: Code duplicated, block: B:119:0x0263  */
    /* JADX WARN: Code duplicated, block: B:122:0x0288  */
    /* JADX WARN: Code duplicated, block: B:124:0x0290  */
    /* JADX WARN: Code duplicated, block: B:127:0x029f  */
    /* JADX WARN: Code duplicated, block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:82:0x0110  */
    /* JADX WARN: Code duplicated, block: B:83:0x0113  */
    /* JADX WARN: Code duplicated, block: B:86:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0120  */
    /* JADX WARN: Code duplicated, block: B:90:0x0124  */
    /* JADX WARN: Code duplicated, block: B:93:0x012c  */
    /* JADX WARN: Code duplicated, block: B:96:0x0139  */
    /* JADX WARN: Code duplicated, block: B:97:0x015c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0160  */
    public static final void TimeClockContentSlot(final TimeClockContentViewModelBase contentViewModel, final Function0<Unit> onClockIn, Function0<Unit> onClockOut, final Function0<Unit> onBreak, final Function0<Unit> onResume, final Function0<Unit> onSwitchWork, final Function0<Unit> onRefresh, final boolean z, boolean z2, boolean z3, Composer composer, final int i, final int i2) {
        int i3;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        boolean z6;
        final Function0<Unit> function0;
        Composer composer2;
        final boolean z7;
        final boolean z8;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z9;
        Composer composer3;
        TimeClockGeofenceErrorContentViewModel timeClockGeofenceErrorContentViewModel;
        Intrinsics.checkNotNullParameter(contentViewModel, "contentViewModel");
        Intrinsics.checkNotNullParameter(onClockIn, "onClockIn");
        Intrinsics.checkNotNullParameter(onClockOut, "onClockOut");
        Intrinsics.checkNotNullParameter(onBreak, "onBreak");
        Intrinsics.checkNotNullParameter(onResume, "onResume");
        Intrinsics.checkNotNullParameter(onSwitchWork, "onSwitchWork");
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        Composer composerStartRestartGroup = composer.startRestartGroup(2079423131);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockContentSlot)N(contentViewModel,onClockIn,onClockOut,onBreak,onResume,onSwitchWork,onRefresh,shouldShowBreak,hasEverAskedLocation,isLocationRecheckInFlight):TimeClockHomeCardView.kt#wxjvgx");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(contentViewModel) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClockIn) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClockOut) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBreak) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onResume) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onSwitchWork) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onRefresh) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 8388608 : 4194304;
        }
        int i6 = i2 & 256;
        if (i6 == 0) {
            if ((100663296 & i) == 0) {
                z4 = z2;
                i3 |= composerStartRestartGroup.changed(z4) ? 67108864 : GroupFlagsKt.HasAuxSlotFlag;
            }
            i4 = i2 & 512;
            if (i4 != 0) {
                i3 |= 805306368;
                z5 = z3;
            } else {
                z5 = z3;
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changed(z5)) {
                        i5 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i5 = 268435456;
                    }
                    i3 |= i5;
                }
            }
            if ((i3 & 306783379) != 306783378) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
                function0 = onClockOut;
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                z7 = z5;
                z8 = z4;
            } else {
                boolean z10 = i6 == 0 ? z4 : true;
                if (i4 != 0) {
                    z5 = false;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2079423131, i3, -1, "com.cccis.cccone.views.home.timeclock.TimeClockContentSlot (TimeClockHomeCardView.kt:300)");
                }
                if (contentViewModel instanceof TimeClockErrorContentViewModel) {
                    composerStartRestartGroup.startReplaceGroup(1165852529);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "302@13398L54");
                    TimeClockErrorContentViewKt.TimeClockErrorContentView((TimeClockErrorContentViewModel) contentViewModel, onRefresh, composerStartRestartGroup, (i3 & 14) | ((i3 >> 15) & 112));
                    composerStartRestartGroup.endReplaceGroup();
                    function0 = onClockOut;
                    z9 = z5;
                    composer2 = composerStartRestartGroup;
                } else {
                    if (contentViewModel instanceof TimeClockGeofenceErrorContentViewModel) {
                        composerStartRestartGroup.startReplaceGroup(1165859411);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "");
                        timeClockGeofenceErrorContentViewModel = (TimeClockGeofenceErrorContentViewModel) contentViewModel;
                        if (!timeClockGeofenceErrorContentViewModel.isLocationError() && (!z10 || z5)) {
                            composerStartRestartGroup.startReplaceGroup(1781990609);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "307@13713L214");
                            int i7 = (i3 & 14) | ((i3 >> 15) & 112) | ((i3 >> 21) & 896);
                            boolean z11 = z5;
                            TimeClockLocationPendingContentViewKt.TimeClockLocationPendingContentView(timeClockGeofenceErrorContentViewModel, onRefresh, z11, composerStartRestartGroup, i7, 0);
                            composer3 = composerStartRestartGroup;
                            z9 = z11;
                            composer3.endReplaceGroup();
                        } else {
                            z9 = z5;
                            composer3 = composerStartRestartGroup;
                            composer3.startReplaceGroup(1782235881);
                            ComposerKt.sourceInformation(composer3, "313@13965L62");
                            TimeClockLocationErrorContentViewKt.TimeClockLocationErrorContentView(timeClockGeofenceErrorContentViewModel, onRefresh, composer3, (i3 & 14) | ((i3 >> 15) & 112));
                            composer3.endReplaceGroup();
                        }
                        composer3.endReplaceGroup();
                    } else {
                        z9 = z5;
                        composer3 = composerStartRestartGroup;
                        if (contentViewModel instanceof ActiveClockedOutContentViewModel) {
                            composer3.startReplaceGroup(1165874739);
                            ComposerKt.sourceInformation(composer3, "316@14090L120");
                            ActiveClockedOutContentViewKt.ActiveClockedOutContentView((ActiveClockedOutContentViewModel) contentViewModel, onClockIn, z, composer3, (i3 & 126) | ((i3 >> 15) & 896));
                            composer3.endReplaceGroup();
                        } else if (contentViewModel instanceof ClockedOutContentViewModel) {
                            composer3.startReplaceGroup(1165879893);
                            ComposerKt.sourceInformation(composer3, "322@14253L58");
                            InactiveClockedOutContentViewKt.InactiveClockedOutContentView((ClockedOutContentViewModel) contentViewModel, onClockIn, composer3, i3 & 126);
                            composer3.endReplaceGroup();
                        } else if (contentViewModel instanceof ClockedInContentViewModel) {
                            composer3.startReplaceGroup(1165883168);
                            ComposerKt.sourceInformation(composer3, "323@14352L165");
                            int i8 = i3 >> 3;
                            ClockedInWorkContentViewKt.ClockedInWorkContentView((ClockedInContentViewModel) contentViewModel, onClockOut, onBreak, onSwitchWork, z, composer3, (i3 & 14) | (i8 & 112) | (i8 & 896) | ((i3 >> 6) & 7168) | (57344 & (i3 >> 9)));
                            function0 = onClockOut;
                            composer2 = composer3;
                            composer2.endReplaceGroup();
                        } else {
                            function0 = onClockOut;
                            composer2 = composer3;
                            if (contentViewModel instanceof OnBreakContentViewModel) {
                                composer2.startReplaceGroup(1165889621);
                                ComposerKt.sourceInformation(composer2, "331@14557L58");
                                OnBreakContentViewKt.OnBreakContentView((OnBreakContentViewModel) contentViewModel, onResume, function0, composer2, (i3 & 14) | ((i3 >> 9) & 112) | (i3 & 896));
                                composer2.endReplaceGroup();
                            } else {
                                composer2.startReplaceGroup(1165892003);
                                ComposerKt.sourceInformation(composer2, "332@14632L40");
                                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(0.0f)), composer2, 6);
                                composer2.endReplaceGroup();
                            }
                        }
                    }
                    function0 = onClockOut;
                    composer2 = composer3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z7 = z9;
                z8 = z10;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeClockHomeCardViewKt.TimeClockContentSlot$lambda$0(contentViewModel, onClockIn, function0, onBreak, onResume, onSwitchWork, onRefresh, z, z8, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 100663296;
        z4 = z2;
        i4 = i2 & 512;
        if (i4 != 0) {
            i3 |= 805306368;
            z5 = z3;
        } else {
            z5 = z3;
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changed(z5)) {
                    i5 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i5 = 268435456;
                }
                i3 |= i5;
            }
        }
        if ((i3 & 306783379) != 306783378) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z6, i3 & 1)) {
            function0 = onClockOut;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            z7 = z5;
            z8 = z4;
        } else {
            if (i6 == 0) {
            }
            if (i4 != 0) {
                z5 = false;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2079423131, i3, -1, "com.cccis.cccone.views.home.timeclock.TimeClockContentSlot (TimeClockHomeCardView.kt:300)");
            }
            if (contentViewModel instanceof TimeClockErrorContentViewModel) {
                composerStartRestartGroup.startReplaceGroup(1165852529);
                ComposerKt.sourceInformation(composerStartRestartGroup, "302@13398L54");
                TimeClockErrorContentViewKt.TimeClockErrorContentView((TimeClockErrorContentViewModel) contentViewModel, onRefresh, composerStartRestartGroup, (i3 & 14) | ((i3 >> 15) & 112));
                composerStartRestartGroup.endReplaceGroup();
                function0 = onClockOut;
                z9 = z5;
                composer2 = composerStartRestartGroup;
            } else {
                if (contentViewModel instanceof TimeClockGeofenceErrorContentViewModel) {
                    composerStartRestartGroup.startReplaceGroup(1165859411);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "");
                    timeClockGeofenceErrorContentViewModel = (TimeClockGeofenceErrorContentViewModel) contentViewModel;
                    if (!timeClockGeofenceErrorContentViewModel.isLocationError()) {
                        z9 = z5;
                        composer3 = composerStartRestartGroup;
                        composer3.startReplaceGroup(1782235881);
                        ComposerKt.sourceInformation(composer3, "313@13965L62");
                        TimeClockLocationErrorContentViewKt.TimeClockLocationErrorContentView(timeClockGeofenceErrorContentViewModel, onRefresh, composer3, (i3 & 14) | ((i3 >> 15) & 112));
                        composer3.endReplaceGroup();
                    } else {
                        z9 = z5;
                        composer3 = composerStartRestartGroup;
                        composer3.startReplaceGroup(1782235881);
                        ComposerKt.sourceInformation(composer3, "313@13965L62");
                        TimeClockLocationErrorContentViewKt.TimeClockLocationErrorContentView(timeClockGeofenceErrorContentViewModel, onRefresh, composer3, (i3 & 14) | ((i3 >> 15) & 112));
                        composer3.endReplaceGroup();
                    }
                    composer3.endReplaceGroup();
                } else {
                    z9 = z5;
                    composer3 = composerStartRestartGroup;
                    if (contentViewModel instanceof ActiveClockedOutContentViewModel) {
                        composer3.startReplaceGroup(1165874739);
                        ComposerKt.sourceInformation(composer3, "316@14090L120");
                        ActiveClockedOutContentViewKt.ActiveClockedOutContentView((ActiveClockedOutContentViewModel) contentViewModel, onClockIn, z, composer3, (i3 & 126) | ((i3 >> 15) & 896));
                        composer3.endReplaceGroup();
                    } else if (contentViewModel instanceof ClockedOutContentViewModel) {
                        composer3.startReplaceGroup(1165879893);
                        ComposerKt.sourceInformation(composer3, "322@14253L58");
                        InactiveClockedOutContentViewKt.InactiveClockedOutContentView((ClockedOutContentViewModel) contentViewModel, onClockIn, composer3, i3 & 126);
                        composer3.endReplaceGroup();
                    } else if (contentViewModel instanceof ClockedInContentViewModel) {
                        composer3.startReplaceGroup(1165883168);
                        ComposerKt.sourceInformation(composer3, "323@14352L165");
                        int i9 = i3 >> 3;
                        ClockedInWorkContentViewKt.ClockedInWorkContentView((ClockedInContentViewModel) contentViewModel, onClockOut, onBreak, onSwitchWork, z, composer3, (i3 & 14) | (i9 & 112) | (i9 & 896) | ((i3 >> 6) & 7168) | (57344 & (i3 >> 9)));
                        function0 = onClockOut;
                        composer2 = composer3;
                        composer2.endReplaceGroup();
                    } else {
                        function0 = onClockOut;
                        composer2 = composer3;
                        if (contentViewModel instanceof OnBreakContentViewModel) {
                            composer2.startReplaceGroup(1165889621);
                            ComposerKt.sourceInformation(composer2, "331@14557L58");
                            OnBreakContentViewKt.OnBreakContentView((OnBreakContentViewModel) contentViewModel, onResume, function0, composer2, (i3 & 14) | ((i3 >> 9) & 112) | (i3 & 896));
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(1165892003);
                            ComposerKt.sourceInformation(composer2, "332@14632L40");
                            SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(0.0f)), composer2, 6);
                            composer2.endReplaceGroup();
                        }
                    }
                }
                function0 = onClockOut;
                composer2 = composer3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z7 = z9;
            z8 = z10;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.TimeClockHomeCardViewKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockHomeCardViewKt.TimeClockContentSlot$lambda$0(contentViewModel, onClockIn, function0, onBreak, onResume, onSwitchWork, onRefresh, z, z8, z7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TimeClockHomeCardModel TimeClockHomeCardView$lambda$1(State<TimeClockHomeCardModel> state) {
        return state.getValue();
    }

    private static final TimeClockContentViewModelBase TimeClockHomeCardView$lambda$2(State<? extends TimeClockContentViewModelBase> state) {
        return state.getValue();
    }
}
