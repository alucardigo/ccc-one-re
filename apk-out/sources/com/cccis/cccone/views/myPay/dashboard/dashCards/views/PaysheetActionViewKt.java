package com.cccis.cccone.views.myPay.dashboard.dashCards.views;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.views.myPay.dashboard.dashCards.MyPayDashboardViewModel;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.IPayCardAction;
import com.cccis.cccone.views.myPay.dashboard.dashCards.models.PaysheetCardAction;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: PaysheetActionView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a3\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0010¨\u0006\u0011"}, d2 = {"PaysheetActionView", "", "model", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PaysheetCardAction;", "dashVM", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel;", "(Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/PaysheetCardAction;Lcom/cccis/cccone/views/myPay/dashboard/dashCards/MyPayDashboardViewModel;Landroidx/compose/runtime/Composer;I)V", "PayCardActionButtonView", "scope", "Lkotlinx/coroutines/CoroutineScope;", "loadingView", "Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;", "action", "Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardAction;", "onViewPayDetails", "Lkotlin/Function0;", "(Lkotlinx/coroutines/CoroutineScope;Lcom/cccis/cccone/app/ui/views/alerts/loading/LoadingViewController;Lcom/cccis/cccone/views/myPay/dashboard/dashCards/models/IPayCardAction;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "androidApp"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class PaysheetActionViewKt {
    static final Unit PayCardActionButtonView$lambda$2(CoroutineScope coroutineScope, LoadingViewController loadingViewController, IPayCardAction iPayCardAction, Function0 function0, int i, Composer composer, int i2) {
        PayCardActionButtonView(coroutineScope, loadingViewController, iPayCardAction, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PaysheetActionView$lambda$2(PaysheetCardAction paysheetCardAction, MyPayDashboardViewModel myPayDashboardViewModel, int i, Composer composer, int i2) {
        PaysheetActionView(paysheetCardAction, myPayDashboardViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void PaysheetActionView(final PaysheetCardAction model, final MyPayDashboardViewModel dashVM, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(dashVM, "dashVM");
        Composer composerStartRestartGroup = composer.startRestartGroup(714784595);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PaysheetActionView)N(model,dashVM)26@1177L24,27@1233L7,33@1444L71,33@1421L94,39@1572L44,39@1521L95:PaysheetActionView.kt#uf0rjs");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(model) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(dashVM) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(714784595, i2, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.views.PaysheetActionView (PaysheetActionView.kt:25)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume;
            LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            final LoadingViewController loadingViewControllerCreate = companion.create((Activity) context, model.getIsPaysheet() ? "Downloading paysheet..." : "Downloading worksheet...");
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -286759718, "CC(remember):PaysheetActionView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(loadingViewControllerCreate);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.views.PaysheetActionViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PaysheetActionViewKt.PaysheetActionView$lambda$0$0(loadingViewControllerCreate, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue2, composerStartRestartGroup, 6);
            PaysheetCardAction paysheetCardAction = model;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -286755649, "CC(remember):PaysheetActionView.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(dashVM) | composerStartRestartGroup.changedInstance(model);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.views.PaysheetActionViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PaysheetActionViewKt.PaysheetActionView$lambda$1$0(dashVM, model);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            PayCardActionButtonView(coroutineScope, loadingViewControllerCreate, paysheetCardAction, (Function0) objRememberedValue3, composerStartRestartGroup, (i2 << 6) & 896);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.views.PaysheetActionViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaysheetActionViewKt.PaysheetActionView$lambda$2(model, dashVM, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PaysheetActionView$lambda$1$0(MyPayDashboardViewModel myPayDashboardViewModel, PaysheetCardAction paysheetCardAction) {
        myPayDashboardViewModel.onViewPaySheet(paysheetCardAction);
        return Unit.INSTANCE;
    }

    public static final void PayCardActionButtonView(final CoroutineScope scope, final LoadingViewController loadingView, final IPayCardAction action, final Function0<Unit> onViewPayDetails, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(loadingView, "loadingView");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onViewPayDetails, "onViewPayDetails");
        Composer composerStartRestartGroup = composer.startRestartGroup(-928775079);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PayCardActionButtonView)N(scope,loadingView,action,onViewPayDetails)52@1823L373,71@2341L104,75@2452L151,51@1797L806:PaysheetActionView.kt#uf0rjs");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(scope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(loadingView) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? composerStartRestartGroup.changed(action) : composerStartRestartGroup.changedInstance(action) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onViewPayDetails) ? 2048 : 1024;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-928775079, i2, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.views.PayCardActionButtonView (PaysheetActionView.kt:50)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 800353134, "CC(remember):PaysheetActionView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(scope) | composerStartRestartGroup.changedInstance(loadingView) | ((i2 & 896) == 256 || ((i2 & 512) != 0 && composerStartRestartGroup.changedInstance(action))) | ((i2 & 7168) == 2048);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.views.PaysheetActionViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PaysheetActionViewKt.PayCardActionButtonView$lambda$0$0(scope, loadingView, action, onViewPayDetails);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.Button((Function0) objRememberedValue, SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(40.0f)), false, RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(0.0f)), ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorKt.getPrimaryBlue(), Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, 0L, composerStartRestartGroup, (ButtonDefaults.$stable << 12) | 54, 12), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(832145001, true, new Function3() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.views.PaysheetActionViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PaysheetActionViewKt.PayCardActionButtonView$lambda$1(action, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 484);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.views.PaysheetActionViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PaysheetActionViewKt.PayCardActionButtonView$lambda$2(scope, loadingView, action, onViewPayDetails, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PayCardActionButtonView$lambda$0$0(CoroutineScope coroutineScope, LoadingViewController loadingViewController, IPayCardAction iPayCardAction, Function0 function0) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new PaysheetActionViewKt$PayCardActionButtonView$1$1$1(loadingViewController, iPayCardAction, function0, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit PayCardActionButtonView$lambda$1(IPayCardAction iPayCardAction, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C76@2462L135:PaysheetActionView.kt#uf0rjs");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(832145001, i, -1, "com.cccis.cccone.views.myPay.dashboard.dashCards.views.PayCardActionButtonView.<anonymous> (PaysheetActionView.kt:76)");
            }
            TextKt.m4297TextNvy7gAk(iPayCardAction.getActionDescription(), null, 0L, null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1597440, 0, 262062);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult PaysheetActionView$lambda$0$0(final LoadingViewController loadingViewController, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new DisposableEffectResult() { // from class: com.cccis.cccone.views.myPay.dashboard.dashCards.views.PaysheetActionViewKt$PaysheetActionView$lambda$0$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                loadingViewController.dispose();
            }
        };
    }
}
