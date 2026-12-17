package com.cccis.cccone.views.home.timeclock.actions;

import android.app.Activity;
import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.cccis.cccone.app.ui.compose.Context_ExtKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.errors.PunchErrorReason;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.service.errors.TimeClockError;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.viewModel.TimeClockHomeCardViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TimeClockPunchActions.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007¢\u0006\u0002\u0010\u0014\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0018\u0010\t\u001a\u00020\n*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0015"}, d2 = {"DEFAULT_LOADING_TITLE", "", "CLOCKING_IN_TITLE", "MSG_LOAD_PUNCH_OPTIONS", "MSG_RESUME", "MSG_SWITCH", "MSG_CLOCK_OUT", "MSG_REFRESH", "MSG_PUNCH_IN", "shouldRefreshTimeCard", "", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/errors/TimeClockError;", "getShouldRefreshTimeCard", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/service/errors/TimeClockError;)Z", "rememberTimeClockPunchActions", "Lcom/cccis/cccone/views/home/timeclock/actions/TimeClockPunchActions;", "viewModel", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardViewModel;", "appDialog", "Lcom/cccis/framework/ui/android/ApplicationDialog;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/viewModel/TimeClockHomeCardViewModel;Lcom/cccis/framework/ui/android/ApplicationDialog;Landroidx/compose/runtime/Composer;I)Lcom/cccis/cccone/views/home/timeclock/actions/TimeClockPunchActions;", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockPunchActionsKt {
    private static final String CLOCKING_IN_TITLE = "Clocking In ...";
    private static final String DEFAULT_LOADING_TITLE = "Loading ...";
    private static final String MSG_CLOCK_OUT = "Unable to clock out at the moment.";
    private static final String MSG_LOAD_PUNCH_OPTIONS = "Unable to load punch options.";
    private static final String MSG_PUNCH_IN = "Unable to clock in at the moment.";
    private static final String MSG_REFRESH = "Unable to refresh data.";
    private static final String MSG_RESUME = "Unable to resume work.";
    private static final String MSG_SWITCH = "Unable to switch work.";

    /* JADX INFO: compiled from: TimeClockPunchActions.kt */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PunchErrorReason.values().length];
            try {
                iArr[PunchErrorReason.AlreadyPunchedOut.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PunchErrorReason.PunchNotOnTimecardDay.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PunchErrorReason.PunchOutBeforePunchIn.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PunchErrorReason.NoActivePunch.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PunchErrorReason.NoPunchId.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PunchErrorReason.InvalidPunchStatus.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PunchErrorReason.TimecardAlreadyExists.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[PunchErrorReason.GenericError.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean getShouldRefreshTimeCard(TimeClockError timeClockError) {
        switch (WhenMappings.$EnumSwitchMapping$0[timeClockError.getReason().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    public static final TimeClockPunchActions rememberTimeClockPunchActions(TimeClockHomeCardViewModel viewModel, ApplicationDialog appDialog, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(appDialog, "appDialog");
        ComposerKt.sourceInformationMarkerStart(composer, 1562582769, "C(rememberTimeClockPunchActions)N(viewModel,appDialog)273@11555L7,276@11685L24,277@11728L322,286@12081L43,286@12055L69:TimeClockPunchActions.kt#h0htdq");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1562582769, i, -1, "com.cccis.cccone.views.home.timeclock.actions.rememberTimeClockPunchActions (TimeClockPunchActions.kt:272)");
        }
        ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localContext);
        ComposerKt.sourceInformationMarkerEnd(composer);
        Context context = (Context) objConsume;
        Activity activity = Context_ExtKt.activity(context);
        if (activity == null) {
            throw new IllegalStateException("TimeClockPunchActions requires an Activity host".toString());
        }
        ComposerKt.sourceInformationMarkerStart(composer, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
        ComposerKt.sourceInformationMarkerStart(composer, 683736516, "CC(remember):Effects.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composer);
            composer.updateRememberedValue(objRememberedValue);
        }
        CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1596501293, "CC(remember):TimeClockPunchActions.kt#9igjgp");
        boolean zChanged = composer.changed(viewModel) | composer.changed(appDialog);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new TimeClockPunchActions(viewModel, LoadingViewController.INSTANCE.create(activity, DEFAULT_LOADING_TITLE), appDialog, coroutineScope, null, Context_ExtKt.analyticsService(context), 16, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        final TimeClockPunchActions timeClockPunchActions = (TimeClockPunchActions) objRememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1596490276, "CC(remember):TimeClockPunchActions.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(timeClockPunchActions);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActionsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TimeClockPunchActionsKt.rememberTimeClockPunchActions$lambda$1$0(timeClockPunchActions, (DisposableEffectScope) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.DisposableEffect(timeClockPunchActions, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue3, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return timeClockPunchActions;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult rememberTimeClockPunchActions$lambda$1$0(final TimeClockPunchActions timeClockPunchActions, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.cccis.cccone.views.home.timeclock.actions.TimeClockPunchActionsKt$rememberTimeClockPunchActions$lambda$1$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                timeClockPunchActions.dispose();
            }
        };
    }
}
