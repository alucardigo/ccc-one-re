package com.cccis.cccone.views.workFile.areas.tlValuation.request;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavBackStackEntryKt;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel;
import com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* JADX INFO: compiled from: TLValuationRequestActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$TLValuationRequestActivityKt {
    public static final ComposableSingletons$TLValuationRequestActivityKt INSTANCE = new ComposableSingletons$TLValuationRequestActivityKt();

    /* JADX INFO: renamed from: lambda$-345585437, reason: not valid java name */
    private static Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> f184lambda$345585437 = ComposableLambdaKt.composableLambdaInstance(-345585437, false, new Function4() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.ComposableSingletons$TLValuationRequestActivityKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return ComposableSingletons$TLValuationRequestActivityKt.lambda__345585437$lambda$0((AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-345585437$androidApp, reason: not valid java name */
    public final Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> m11419getLambda$345585437$androidApp() {
        return f184lambda$345585437;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder lambda__345585437$lambda$0$0$0(NavigationRoutes.RefurbishmentsDetailView refurbishmentsDetailView) {
        return ParametersHolderKt.parametersOf(TLValuationRefurbishmentDetailModel.INSTANCE.fromJson(refurbishmentsDetailView.getModelJson()));
    }

    static final Unit lambda__345585437$lambda$0(AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation(composer, "CN(backStackEntry)114@6055L336,114@6041L350,122@6425L45:TLValuationRequestActivity.kt#jgilq6");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-345585437, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.ComposableSingletons$TLValuationRequestActivityKt.lambda$-345585437.<anonymous> (TLValuationRequestActivity.kt:110)");
        }
        final NavigationRoutes.RefurbishmentsDetailView refurbishmentsDetailView = (NavigationRoutes.RefurbishmentsDetailView) NavBackStackEntryKt.toRoute(backStackEntry, Reflection.getOrCreateKotlinClass(NavigationRoutes.RefurbishmentsDetailView.class));
        ComposerKt.sourceInformationMarkerStart(composer, -1395112973, "CC(remember):TLValuationRequestActivity.kt#9igjgp");
        boolean zChanged = composer.changed(refurbishmentsDetailView);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.ComposableSingletons$TLValuationRequestActivityKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComposableSingletons$TLValuationRequestActivityKt.lambda__345585437$lambda$0$0$0(refurbishmentsDetailView);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function0 function0 = (Function0) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -924953623, "CC(koinViewModel)N(qualifier,viewModelStoreOwner,key,extras,scope,parameters)48@1587L7,51@1782L18:ViewModel.kt#7bazx");
        ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composer, LocalViewModelStoreOwner.$stable);
        if (current == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModel viewModelResolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(TLValuationRefurbishmentDetailViewModel.class), current.get$viewModelStore(), null, CreationExtrasExtKt.defaultExtras(current), null, KoinApplicationKt.currentKoinScope(composer, 0), function0);
        ComposerKt.sourceInformationMarkerEnd(composer);
        TLValuationRefurbishmentDetailViewKt.TLValuationRefurbishmentDetailView((TLValuationRefurbishmentDetailViewModel) viewModelResolveViewModel, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
