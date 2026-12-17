package com.cccis.cccone.views.home.timeclock.punchFlow;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.CardKt;
import androidx.compose.material.TextKt;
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
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.compose.ui.window.AndroidDialog_androidKt;
import androidx.compose.ui.window.DialogProperties;
import androidx.compose.ui.window.DialogWindowProvider;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.CCCDefaultButtonKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchValidationErrorModel;
import com.cccis.cccone.rfmobilex.timemanagement.timecards.util.PunchValidationFailureReason;
import com.cccis.cccone.views.home.timeclock.location.LocationAccessData;
import com.cccis.cccone.views.home.timeclock.location.LocationAccessRoute;
import com.cccis.cccone.views.home.timeclock.location.LocationAccessRoutingKt;
import com.cccis.cccone.xrfmobile.services.location.IGeoLocationService;
import com.cccis.cccone.xrfmobile.services.location.LocationPermissionStatus;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.scope.Scope;

/* JADX INFO: compiled from: TimeClockPunchValidationErrorView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0001¢\u0006\u0002\u0010\u0007\u001a?\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0002\u0010\u000b\u001a\r\u0010\f\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\r\u001a\r\u0010\u000e\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\r¨\u0006\u000f²\u0006\f\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u008a\u008e\u0002"}, d2 = {"TimeClockPunchValidationErrorDialog", "", "model", "Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/util/PunchValidationErrorModel;", "onDismiss", "Lkotlin/Function0;", "onRetry", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/util/PunchValidationErrorModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "TimeClockPunchValidationErrorView", "geoLocationService", "Lcom/cccis/cccone/xrfmobile/services/location/IGeoLocationService;", "(Lcom/cccis/cccone/rfmobilex/timemanagement/timecards/util/PunchValidationErrorModel;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/cccis/cccone/xrfmobile/services/location/IGeoLocationService;Landroidx/compose/runtime/Composer;II)V", "TimeClockPunchValidationErrorViewLocationErrorPreview", "(Landroidx/compose/runtime/Composer;I)V", "TimeClockPunchValidationErrorViewRefreshPreview", "androidApp", "route", "Lcom/cccis/cccone/views/home/timeclock/location/LocationAccessRoute;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TimeClockPunchValidationErrorViewKt {
    static final Unit TimeClockPunchValidationErrorDialog$lambda$2(PunchValidationErrorModel punchValidationErrorModel, Function0 function0, Function0 function1, int i, int i2, Composer composer, int i3) {
        TimeClockPunchValidationErrorDialog(punchValidationErrorModel, function0, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit TimeClockPunchValidationErrorView$lambda$6(PunchValidationErrorModel punchValidationErrorModel, Function0 function0, Function0 function1, IGeoLocationService iGeoLocationService, int i, int i2, Composer composer, int i3) {
        TimeClockPunchValidationErrorView(punchValidationErrorModel, function0, function1, iGeoLocationService, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit TimeClockPunchValidationErrorViewLocationErrorPreview$lambda$1(int i, Composer composer, int i2) {
        TimeClockPunchValidationErrorViewLocationErrorPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TimeClockPunchValidationErrorViewRefreshPreview$lambda$1(int i, Composer composer, int i2) {
        TimeClockPunchValidationErrorViewRefreshPreview(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0083  */
    /* JADX WARN: Code duplicated, block: B:39:0x0092  */
    /* JADX WARN: Code duplicated, block: B:42:0x0099  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:50:0x0113  */
    /* JADX WARN: Code duplicated, block: B:52:0x0118  */
    /* JADX WARN: Code duplicated, block: B:55:0x0122  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public static final void TimeClockPunchValidationErrorDialog(final PunchValidationErrorModel model, final Function0<Unit> onDismiss, Function0<Unit> function0, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        boolean z;
        final Function0<Unit> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final Function0<Unit> function3;
        Scope scopeCurrentKoinScope;
        boolean zChanged;
        Object objRememberedValue;
        Object objRememberedValue2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(1610454072);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockPunchValidationErrorDialog)N(model,onDismiss,onRetry)63@3186L2,65@3223L33,70@3386L485,67@3262L609:TimeClockPunchValidationErrorView.kt#7hypj7");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(model) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDismiss) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                function1 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                function2 = function1;
            } else {
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1458140858, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function3 = (Function0) objRememberedValue2;
                } else {
                    function3 = function1;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1610454072, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorDialog (TimeClockPunchValidationErrorView.kt:64)");
                }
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
                final IGeoLocationService iGeoLocationService = (IGeoLocationService) objRememberedValue;
                AndroidDialog_androidKt.Dialog(onDismiss, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-804179135, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorDialog$lambda$1(model, onDismiss, function3, iGeoLocationService, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 14) | 432, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function2 = function3;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorDialog$lambda$2(model, onDismiss, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function1 = function0;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            function2 = function1;
        } else {
            if (i4 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1458140858, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function3 = (Function0) objRememberedValue2;
            } else {
                function3 = function1;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1610454072, i3, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorDialog (TimeClockPunchValidationErrorView.kt:64)");
            }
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
            final IGeoLocationService iGeoLocationService2 = (IGeoLocationService) objRememberedValue;
            AndroidDialog_androidKt.Dialog(onDismiss, new DialogProperties(false, false, false, 3, (DefaultConstructorMarker) null), ComposableLambdaKt.rememberComposableLambda(-804179135, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorDialog$lambda$1(model, onDismiss, function3, iGeoLocationService2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 14) | 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function2 = function3;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorDialog$lambda$2(model, onDismiss, function2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit TimeClockPunchValidationErrorDialog$lambda$1(PunchValidationErrorModel punchValidationErrorModel, Function0 function0, Function0 function1, IGeoLocationService iGeoLocationService, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@3423L7,72@3450L216,72@3439L227,78@3675L190:TimeClockPunchValidationErrorView.kt#7hypj7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-804179135, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorDialog.<anonymous> (TimeClockPunchValidationErrorView.kt:71)");
            }
            ProvidableCompositionLocal<View> localView = AndroidCompositionLocals_androidKt.getLocalView();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localView);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final View view = (View) objConsume;
            ComposerKt.sourceInformationMarkerStart(composer, 277966809, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(view);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorDialog$lambda$1$0$0(view);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.SideEffect((Function0) objRememberedValue, composer, 0);
            TimeClockPunchValidationErrorView(punchValidationErrorModel, function0, function1, iGeoLocationService, composer, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockPunchValidationErrorDialog$lambda$1$0$0(View view) {
        Window window;
        ViewParent parent = view.getParent();
        DialogWindowProvider dialogWindowProvider = parent instanceof DialogWindowProvider ? (DialogWindowProvider) parent : null;
        if (dialogWindowProvider != null && (window = dialogWindowProvider.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0062  */
    /* JADX WARN: Code duplicated, block: B:33:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0071  */
    /* JADX WARN: Code duplicated, block: B:41:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x0082  */
    /* JADX WARN: Code duplicated, block: B:45:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x008f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:64:0x0122  */
    /* JADX WARN: Code duplicated, block: B:66:0x012a  */
    /* JADX WARN: Code duplicated, block: B:69:0x015a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0168  */
    /* JADX WARN: Code duplicated, block: B:76:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:79:0x0208  */
    /* JADX WARN: Code duplicated, block: B:80:0x020c  */
    /* JADX WARN: Code duplicated, block: B:83:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:85:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:88:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void TimeClockPunchValidationErrorView(final PunchValidationErrorModel model, final Function0<Unit> onDismiss, Function0<Unit> function0, IGeoLocationService iGeoLocationService, Composer composer, final int i, final int i2) {
        int i3;
        Function0<Unit> function1;
        int i4;
        IGeoLocationService iGeoLocationService2;
        int i5;
        int i6;
        boolean z;
        final Function0<Unit> function2;
        final IGeoLocationService iGeoLocationService3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function0<Unit> function3;
        IGeoLocationService iGeoLocationService4;
        Function0<LocationAccessData> function0RememberLocationAccessData;
        Object objRememberedValue;
        boolean zChanged;
        Object objRememberedValue2;
        MutableState mutableState;
        boolean zChanged2;
        IGeoLocationService iGeoLocationService5;
        Function0<LocationAccessData> function4;
        MutableState mutableState2;
        TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1 timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1;
        Function0<ComposeUiNode> constructor;
        Object objRememberedValue3;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Composer composerStartRestartGroup = composer.startRestartGroup(329519183);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockPunchValidationErrorView)N(model,onDismiss,onRetry,geoLocationService)91@4026L2,94@4118L7,95@4155L28,96@4209L24,97@4251L62,109@4787L166,109@4718L235,117@4959L4492:TimeClockPunchValidationErrorView.kt#7hypj7");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(model) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onDismiss) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                function1 = function0;
                i3 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    iGeoLocationService2 = iGeoLocationService;
                    if (composerStartRestartGroup.changedInstance(iGeoLocationService2)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i3;
                if ((i6 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    function2 = function1;
                    iGeoLocationService3 = iGeoLocationService2;
                } else {
                    if (i7 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159640879, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
                        objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda9
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return Unit.INSTANCE;
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function3 = (Function0) objRememberedValue3;
                    } else {
                        function3 = function1;
                    }
                    if (i4 != 0) {
                        iGeoLocationService4 = null;
                    } else {
                        iGeoLocationService4 = iGeoLocationService2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(329519183, i6, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorView (TimeClockPunchValidationErrorView.kt:93)");
                    }
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final Context context = (Context) objConsume;
                    function0RememberLocationAccessData = LocationAccessRoutingKt.rememberLocationAccessData(composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159633619, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(model);
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    PunchValidationFailureReason reason = model.getReason();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159616363, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(model) | composerStartRestartGroup.changedInstance(iGeoLocationService4) | composerStartRestartGroup.changed(function0RememberLocationAccessData);
                    Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        iGeoLocationService5 = iGeoLocationService4;
                        function4 = function0RememberLocationAccessData;
                        mutableState2 = mutableState;
                        timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1 = new TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1(model, iGeoLocationService5, function4, mutableState2, null);
                        composerStartRestartGroup.updateRememberedValue(timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1);
                    } else {
                        timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1 = objRememberedValue4;
                        iGeoLocationService5 = iGeoLocationService4;
                        function4 = function0RememberLocationAccessData;
                        mutableState2 = mutableState;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final IGeoLocationService iGeoLocationService6 = iGeoLocationService5;
                    EffectsKt.LaunchedEffect(reason, iGeoLocationService6, function4, (Function2) timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1, composerStartRestartGroup, (i6 >> 6) & 112);
                    Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m9424constructorimpl(13.0f), 0.0f, 2, null);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default);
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
                    Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2030110001, "C128@5331L4114,124@5178L4267:TimeClockPunchValidationErrorView.kt#7hypj7");
                    final Function0<Unit> function5 = function3;
                    final MutableState mutableState3 = mutableState2;
                    final Function0<LocationAccessData> function6 = function4;
                    CardKt.m2963CardFjzlyU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1097139270, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorView$lambda$5$0(model, coroutineScope, iGeoLocationService6, function6, context, onDismiss, function5, mutableState3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 1573254, 56);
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
                    iGeoLocationService3 = iGeoLocationService6;
                    function2 = function5;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorView$lambda$6(model, onDismiss, function2, iGeoLocationService3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            iGeoLocationService2 = iGeoLocationService;
            i6 = i3;
            if ((i6 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                function2 = function1;
                iGeoLocationService3 = iGeoLocationService2;
            } else {
                if (i7 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159640879, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function3 = (Function0) objRememberedValue3;
                } else {
                    function3 = function1;
                }
                if (i4 != 0) {
                    iGeoLocationService4 = null;
                } else {
                    iGeoLocationService4 = iGeoLocationService2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(329519183, i6, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorView (TimeClockPunchValidationErrorView.kt:93)");
                }
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Context context2 = (Context) objConsume2;
                function0RememberLocationAccessData = LocationAccessRoutingKt.rememberLocationAccessData(composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final CoroutineScope coroutineScope2 = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159633619, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(model);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                PunchValidationFailureReason reason2 = model.getReason();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159616363, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(model) | composerStartRestartGroup.changedInstance(iGeoLocationService4) | composerStartRestartGroup.changed(function0RememberLocationAccessData);
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    iGeoLocationService5 = iGeoLocationService4;
                    function4 = function0RememberLocationAccessData;
                    mutableState2 = mutableState;
                    timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1 = new TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1(model, iGeoLocationService5, function4, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1);
                } else {
                    iGeoLocationService5 = iGeoLocationService4;
                    function4 = function0RememberLocationAccessData;
                    mutableState2 = mutableState;
                    timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1 = new TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1(model, iGeoLocationService5, function4, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final IGeoLocationService iGeoLocationService7 = iGeoLocationService5;
                EffectsKt.LaunchedEffect(reason2, iGeoLocationService7, function4, (Function2) timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1, composerStartRestartGroup, (i6 >> 6) & 112);
                Modifier modifierM2046paddingVpY3zN4$default2 = PaddingKt.m2046paddingVpY3zN4$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m9424constructorimpl(13.0f), 0.0f, 2, null);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default2);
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
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2030110001, "C128@5331L4114,124@5178L4267:TimeClockPunchValidationErrorView.kt#7hypj7");
                final Function0 function7 = function3;
                final MutableState mutableState4 = mutableState2;
                final Function0 function8 = function4;
                CardKt.m2963CardFjzlyU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1097139270, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorView$lambda$5$0(model, coroutineScope2, iGeoLocationService7, function8, context2, onDismiss, function7, mutableState4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 1573254, 56);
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
                iGeoLocationService3 = iGeoLocationService7;
                function2 = function7;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorView$lambda$6(model, onDismiss, function2, iGeoLocationService3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function1 = function0;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                iGeoLocationService2 = iGeoLocationService;
                if (composerStartRestartGroup.changedInstance(iGeoLocationService2)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i3;
            if ((i6 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                function2 = function1;
                iGeoLocationService3 = iGeoLocationService2;
            } else {
                if (i7 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159640879, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Unit.INSTANCE;
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function3 = (Function0) objRememberedValue3;
                } else {
                    function3 = function1;
                }
                if (i4 != 0) {
                    iGeoLocationService4 = null;
                } else {
                    iGeoLocationService4 = iGeoLocationService2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(329519183, i6, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorView (TimeClockPunchValidationErrorView.kt:93)");
                }
                ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localContext3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final Context context3 = (Context) objConsume3;
                function0RememberLocationAccessData = LocationAccessRoutingKt.rememberLocationAccessData(composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final CoroutineScope coroutineScope3 = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159633619, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(model);
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                PunchValidationFailureReason reason3 = model.getReason();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159616363, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(model) | composerStartRestartGroup.changedInstance(iGeoLocationService4) | composerStartRestartGroup.changed(function0RememberLocationAccessData);
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (zChanged2) {
                    iGeoLocationService5 = iGeoLocationService4;
                    function4 = function0RememberLocationAccessData;
                    mutableState2 = mutableState;
                    timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1 = new TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1(model, iGeoLocationService5, function4, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1);
                } else {
                    iGeoLocationService5 = iGeoLocationService4;
                    function4 = function0RememberLocationAccessData;
                    mutableState2 = mutableState;
                    timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1 = new TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1(model, iGeoLocationService5, function4, mutableState2, null);
                    composerStartRestartGroup.updateRememberedValue(timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final IGeoLocationService iGeoLocationService8 = iGeoLocationService5;
                EffectsKt.LaunchedEffect(reason3, iGeoLocationService8, function4, (Function2) timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1, composerStartRestartGroup, (i6 >> 6) & 112);
                Modifier modifierM2046paddingVpY3zN4$default3 = PaddingKt.m2046paddingVpY3zN4$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m9424constructorimpl(13.0f), 0.0f, 2, null);
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default3);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2030110001, "C128@5331L4114,124@5178L4267:TimeClockPunchValidationErrorView.kt#7hypj7");
                final Function0 function9 = function3;
                final MutableState mutableState5 = mutableState2;
                final Function0 function10 = function4;
                CardKt.m2963CardFjzlyU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1097139270, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorView$lambda$5$0(model, coroutineScope3, iGeoLocationService8, function10, context3, onDismiss, function9, mutableState5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 1573254, 56);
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
                iGeoLocationService3 = iGeoLocationService8;
                function2 = function9;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorView$lambda$6(model, onDismiss, function2, iGeoLocationService3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        iGeoLocationService2 = iGeoLocationService;
        i6 = i3;
        if ((i6 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i6 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            function2 = function1;
            iGeoLocationService3 = iGeoLocationService2;
        } else {
            if (i7 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159640879, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function3 = (Function0) objRememberedValue3;
            } else {
                function3 = function1;
            }
            if (i4 != 0) {
                iGeoLocationService4 = null;
            } else {
                iGeoLocationService4 = iGeoLocationService2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(329519183, i6, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorView (TimeClockPunchValidationErrorView.kt:93)");
            }
            ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localContext4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context4 = (Context) objConsume4;
            function0RememberLocationAccessData = LocationAccessRoutingKt.rememberLocationAccessData(composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope4 = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159633619, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(model);
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            PunchValidationFailureReason reason4 = model.getReason();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159616363, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(model) | composerStartRestartGroup.changedInstance(iGeoLocationService4) | composerStartRestartGroup.changed(function0RememberLocationAccessData);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged2) {
                iGeoLocationService5 = iGeoLocationService4;
                function4 = function0RememberLocationAccessData;
                mutableState2 = mutableState;
                timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1 = new TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1(model, iGeoLocationService5, function4, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1);
            } else {
                iGeoLocationService5 = iGeoLocationService4;
                function4 = function0RememberLocationAccessData;
                mutableState2 = mutableState;
                timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1 = new TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1(model, iGeoLocationService5, function4, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final IGeoLocationService iGeoLocationService9 = iGeoLocationService5;
            EffectsKt.LaunchedEffect(reason4, iGeoLocationService9, function4, (Function2) timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$2$1, composerStartRestartGroup, (i6 >> 6) & 112);
            Modifier modifierM2046paddingVpY3zN4$default4 = PaddingKt.m2046paddingVpY3zN4$default(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m6586copywmQWz5c$default(Color.INSTANCE.m6613getBlack0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m9424constructorimpl(13.0f), 0.0f, 2, null);
            Alignment center4 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default4);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2030110001, "C128@5331L4114,124@5178L4267:TimeClockPunchValidationErrorView.kt#7hypj7");
            final Function0 function11 = function3;
            final MutableState mutableState6 = mutableState2;
            final Function0 function12 = function4;
            CardKt.m2963CardFjzlyU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(8.0f)), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, null, 0.0f, ComposableLambdaKt.rememberComposableLambda(1097139270, true, new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorView$lambda$5$0(model, coroutineScope4, iGeoLocationService9, function12, context4, onDismiss, function11, mutableState6, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 1573254, 56);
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
            iGeoLocationService3 = iGeoLocationService9;
            function2 = function11;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorView$lambda$6(model, onDismiss, function2, iGeoLocationService3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final LocationAccessRoute TimeClockPunchValidationErrorView$lambda$2(MutableState<LocationAccessRoute> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public static final Object TimeClockPunchValidationErrorView$resolveRoute(IGeoLocationService iGeoLocationService, Function0<LocationAccessData> function0, Continuation<? super LocationAccessRoute> continuation) {
        TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1 timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1;
        LocationAccessData locationAccessData;
        boolean z;
        if (continuation instanceof TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1) {
            timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1 = (TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1) continuation;
            if ((timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1.label & Integer.MIN_VALUE) != 0) {
                timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1.label -= Integer.MIN_VALUE;
            } else {
                timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1 = new TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1(continuation);
            }
        } else {
            timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1 = new TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1(continuation);
        }
        Object obj = timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (iGeoLocationService == null) {
                return null;
            }
            LocationAccessData locationAccessDataInvoke = function0.invoke();
            boolean zIsDeviceLocationEnabled = locationAccessDataInvoke.isDeviceLocationEnabled();
            timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1.L$0 = SpillingKt.nullOutSpilledVariable(iGeoLocationService);
            timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1.L$1 = SpillingKt.nullOutSpilledVariable(function0);
            timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1.L$2 = SpillingKt.nullOutSpilledVariable(iGeoLocationService);
            timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1.L$3 = locationAccessDataInvoke;
            timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1.Z$0 = zIsDeviceLocationEnabled;
            timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1.label = 1;
            Object permissionStatus = iGeoLocationService.getPermissionStatus(timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1);
            if (permissionStatus == coroutine_suspended) {
                return coroutine_suspended;
            }
            locationAccessData = locationAccessDataInvoke;
            obj = permissionStatus;
            z = zIsDeviceLocationEnabled;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1.Z$0;
            locationAccessData = (LocationAccessData) timeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$resolveRoute$1.L$3;
            ResultKt.throwOnFailure(obj);
        }
        return LocationAccessRoutingKt.locationAccessRoute(z, (LocationPermissionStatus) obj, locationAccessData.getShouldShowRationale());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockPunchValidationErrorView$lambda$5$0(final PunchValidationErrorModel punchValidationErrorModel, final CoroutineScope coroutineScope, final IGeoLocationService iGeoLocationService, final Function0 function0, final Context context, final Function0 function1, final Function0 function2, final MutableState mutableState, Composer composer, int i) {
        String buttonTitle;
        ComposerKt.sourceInformation(composer, "C129@5345L4090:TimeClockPunchValidationErrorView.kt#7hypj7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1097139270, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorView.<anonymous>.<anonymous> (TimeClockPunchValidationErrorView.kt:129)");
            }
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(25.0f), 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2046paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -246801393, "C130@5417L4004:TimeClockPunchValidationErrorView.kt#7hypj7");
            Modifier modifierM2046paddingVpY3zN4$default2 = PaddingKt.m2046paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(20.0f), 0.0f, 2, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(24.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, centerHorizontally, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM2046paddingVpY3zN4$default2);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 683144828, "C138@5783L46,137@5742L219,142@5982L784,165@7073L2307,160@6787L2616:TimeClockPunchValidationErrorView.kt#7hypj7");
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.geo_location_error, composer, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(166.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer, Painter.$stable | 432, 120);
            Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_5 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_5, centerHorizontally2, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2111853427, "C146@6188L295,153@6508L236:TimeClockPunchValidationErrorView.kt#7hypj7");
            TextKt.m3238Text4IGK_g(punchValidationErrorModel.getTitle(), (Modifier) null, ColorKt.getErrorRedOrange(), TextUnitKt.getSp(18), (FontStyle) null, FontWeight.INSTANCE.getMedium(), (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 200064, 0, 130514);
            TextKt.m3238Text4IGK_g(punchValidationErrorModel.getMessage(), (Modifier) null, ColorKt.getSecondaryText(), TextUnitKt.getSp(18), (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, TextAlign.m9270boximpl(TextAlign.INSTANCE.m9277getCentere0LSkKk()), 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3456, 0, 130546);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            LocationAccessRoute locationAccessRouteTimeClockPunchValidationErrorView$lambda$2 = TimeClockPunchValidationErrorView$lambda$2(mutableState);
            if (locationAccessRouteTimeClockPunchValidationErrorView$lambda$2 == null || (buttonTitle = LocationAccessRoutingKt.buttonTitle(locationAccessRouteTimeClockPunchValidationErrorView$lambda$2)) == null) {
                buttonTitle = punchValidationErrorModel.getButtonTitle();
            }
            String str = buttonTitle;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            long primaryBg = ColorKt.getPrimaryBg();
            long midGrey = ColorKt.getMidGrey();
            ComposerKt.sourceInformationMarkerStart(composer, 1269004157, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(punchValidationErrorModel) | composer.changedInstance(coroutineScope) | composer.changedInstance(iGeoLocationService) | composer.changed(function0) | composer.changedInstance(context) | composer.changed(function1) | composer.changed(function2) | composer.changed(mutableState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function3 = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorView$lambda$5$0$0$0$1$0(punchValidationErrorModel, coroutineScope, function1, context, iGeoLocationService, function2, function0, mutableState);
                    }
                };
                composer.updateRememberedValue(function3);
                objRememberedValue = function3;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCDefaultButtonKt.m10651CCCDefaultButtonA6OwG0Y(modifierFillMaxWidth$default, str, false, primaryBg, midGrey, 0L, 0L, null, 0.0f, (Function0) objRememberedValue, composer, 27654, 484);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TimeClockPunchValidationErrorView$lambda$5$0$0$0$1$0(PunchValidationErrorModel punchValidationErrorModel, CoroutineScope coroutineScope, Function0 function0, Context context, IGeoLocationService iGeoLocationService, Function0 function1, Function0 function2, MutableState mutableState) {
        if (punchValidationErrorModel.getReason() == PunchValidationFailureReason.LocationAccessError) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new TimeClockPunchValidationErrorViewKt$TimeClockPunchValidationErrorView$3$1$1$1$2$1$1(context, function0, iGeoLocationService, function1, function2, mutableState, null), 3, null);
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    private static final void TimeClockPunchValidationErrorViewLocationErrorPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-2140467278);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockPunchValidationErrorViewLocationErrorPreview)219@9954L2,212@9604L359:TimeClockPunchValidationErrorView.kt#7hypj7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2140467278, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewLocationErrorPreview (TimeClockPunchValidationErrorView.kt:211)");
            }
            PunchValidationErrorModel punchValidationErrorModel = new PunchValidationErrorModel("LOCATION DISABLED", "Turn on Location Access in device settings to punch.", "SETUP LOCATION ACCESS", PunchValidationFailureReason.LocationAccessError);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 300293940, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeClockPunchValidationErrorView(punchValidationErrorModel, (Function0) objRememberedValue, null, null, composerStartRestartGroup, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorViewLocationErrorPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final void TimeClockPunchValidationErrorViewRefreshPreview(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-8422934);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TimeClockPunchValidationErrorViewRefreshPreview)233@10433L2,226@10110L332:TimeClockPunchValidationErrorView.kt#7hypj7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-8422934, i, -1, "com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewRefreshPreview (TimeClockPunchValidationErrorView.kt:225)");
            }
            PunchValidationErrorModel punchValidationErrorModel = new PunchValidationErrorModel("OUTSIDE GEOFENCE", "Move into the approved work area to punch.", "REFRESH", PunchValidationFailureReason.OutOfGeofenceArea);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 495507276, "CC(remember):TimeClockPunchValidationErrorView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TimeClockPunchValidationErrorView(punchValidationErrorModel, (Function0) objRememberedValue, null, null, composerStartRestartGroup, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.home.timeclock.punchFlow.TimeClockPunchValidationErrorViewKt$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TimeClockPunchValidationErrorViewKt.TimeClockPunchValidationErrorViewRefreshPreview$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
