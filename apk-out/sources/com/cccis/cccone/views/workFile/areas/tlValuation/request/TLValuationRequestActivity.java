package com.cccis.cccone.views.workFile.areas.tlValuation.request;

import android.os.Bundle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.animation.AnimatedContentTransitionScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.SizeTransform;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavBackStackEntryKt;
import androidx.navigation.NavDeepLink;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.NavType;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import androidx.navigation.compose.NavHostKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.TLValuationConditionCategoryModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailViewModel;
import com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt;
import com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt;
import com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentsViewKt;
import com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationConditionCategoryViewKt;
import com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt;
import com.cccis.cccone.views.workFile.common.WorkfileActivityBase;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.google.accompanist.insets.WindowInsetsKt;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;
import sdk.pendo.io.Pendo;

/* JADX INFO: compiled from: TLValuationRequestActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/tlValuation/request/TLValuationRequestActivity;", "Lcom/cccis/cccone/views/workFile/common/WorkfileActivityBase;", "<init>", "()V", "navHostController", "Landroidx/navigation/NavHostController;", "requestVM", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/request/TLValuationRequestViewModel;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRequestActivity extends WorkfileActivityBase {
    public static final int $stable = 8;
    private NavHostController navHostController;
    private TLValuationRequestViewModel requestVM;

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(1551159232, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TLValuationRequestActivity.onCreate$lambda$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
        EdgeToEdgeUtil.configureComposeSystemBarColorAndPadding$default(EdgeToEdgeUtil.INSTANCE, this, R.color.white, false, null, 12, null);
    }

    static final Unit onCreate$lambda$0(final TLValuationRequestActivity tLValuationRequestActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C50@2802L3778,50@2790L3790:TLValuationRequestActivity.kt#jgilq6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1551159232, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity.onCreate.<anonymous> (TLValuationRequestActivity.kt:50)");
            }
            ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(-1009816218, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRequestActivity.onCreate$lambda$0$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0(final TLValuationRequestActivity tLValuationRequestActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C51@2840L23,54@2981L224,54@2953L252,62@3243L3323,62@3223L3343:TLValuationRequestActivity.kt#jgilq6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1009816218, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity.onCreate.<anonymous>.<anonymous> (TLValuationRequestActivity.kt:51)");
            }
            NavHostController navHostControllerRememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
            tLValuationRequestActivity.navHostController = navHostControllerRememberNavController;
            if (navHostControllerRememberNavController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostControllerRememberNavController = null;
            }
            Pendo.setComposeNavigationController(navHostControllerRememberNavController);
            ComposerKt.sourceInformationMarkerStart(composer, 229229350, "CC(remember):TLValuationRequestActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(tLValuationRequestActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TLValuationRequestActivity.onCreate$lambda$0$0$0$0(this.f$0, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LifecycleEffectKt.LifecycleResumeEffect((Object) null, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue, composer, 6, 2);
            WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(3326400, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRequestActivity.onCreate$lambda$0$0$1(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult onCreate$lambda$0$0$0$0(TLValuationRequestActivity tLValuationRequestActivity, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        NavHostController navHostController = tLValuationRequestActivity.navHostController;
        if (navHostController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navHostController");
            navHostController = null;
        }
        Pendo.setComposeNavigationController(navHostController);
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity$onCreate$lambda$0$0$0$0$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
                Pendo.setComposeNavigationController(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1(final TLValuationRequestActivity tLValuationRequestActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C66@3443L3105,63@3265L3283:TLValuationRequestActivity.kt#jgilq6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(3326400, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (TLValuationRequestActivity.kt:63)");
            }
            ProvidedValue[] providedValueArr = new ProvidedValue[2];
            providedValueArr[0] = LocalAppDialogCompositionKt.getLocalAppDialog().provides(tLValuationRequestActivity.getAppDialog());
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            NavHostController navHostController = tLValuationRequestActivity.navHostController;
            if (navHostController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostController = null;
            }
            providedValueArr[1] = localNavController.provides(navHostController);
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, ComposableLambdaKt.rememberComposableLambda(886093056, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRequestActivity.onCreate$lambda$0$0$1$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0(final TLValuationRequestActivity tLValuationRequestActivity, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C67@3526L3000,67@3469L3057:TLValuationRequestActivity.kt#jgilq6");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(886093056, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TLValuationRequestActivity.kt:67)");
            }
            NavHostController navHostController = tLValuationRequestActivity.navHostController;
            if (navHostController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostController = null;
            }
            NavigationRoutes.RequestView requestView = NavigationRoutes.RequestView.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1131907864, "CC(remember):TLValuationRequestActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(tLValuationRequestActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TLValuationRequestActivity.onCreate$lambda$0$0$1$0$0$0(this.f$0, (NavGraphBuilder) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NavHostKt.NavHost(navHostController, requestView, (Modifier) null, (Alignment) null, (KClass<?>) null, (Map<KType, NavType<?>>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, (Function1<? super NavGraphBuilder, Unit>) objRememberedValue, composer, 0, 0, 2044);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$0(final TLValuationRequestActivity tLValuationRequestActivity, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        ComposableLambda composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(-1916117729, true, new Function4() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TLValuationRequestActivity.onCreate$lambda$0$0$1$0$0$0$0(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.RequestView.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaComposableLambdaInstance);
        ComposableLambda composableLambdaComposableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(-696418616, true, new Function4() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TLValuationRequestActivity.onCreate$lambda$0$0$1$0$0$0$1(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.InsuranceView.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaComposableLambdaInstance2);
        ComposableLambda composableLambdaComposableLambdaInstance3 = ComposableLambdaKt.composableLambdaInstance(232741479, true, new Function4() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TLValuationRequestActivity.onCreate$lambda$0$0$1$0$0$0$2(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.ValuationDetailsView.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaComposableLambdaInstance3);
        ComposableLambda composableLambdaComposableLambdaInstance4 = ComposableLambdaKt.composableLambdaInstance(1161901574, true, new Function4() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TLValuationRequestActivity.onCreate$lambda$0$0$1$0$0$0$3(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.VehicleConditionView.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaComposableLambdaInstance4);
        ComposableLambda composableLambdaComposableLambdaInstance5 = ComposableLambdaKt.composableLambdaInstance(2091061669, true, new Function4() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TLValuationRequestActivity.onCreate$lambda$0$0$1$0$0$0$4(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.VehicleConditionDetailView.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaComposableLambdaInstance5);
        ComposableLambda composableLambdaComposableLambdaInstance6 = ComposableLambdaKt.composableLambdaInstance(-1274745532, true, new Function4() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return TLValuationRequestActivity.onCreate$lambda$0$0$1$0$0$0$5(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.RefurbishmentsView.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaComposableLambdaInstance6);
        Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> function4M11419getLambda$345585437$androidApp = ComposableSingletons$TLValuationRequestActivityKt.INSTANCE.m11419getLambda$345585437$androidApp();
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.RefurbishmentsDetailView.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, function4M11419getLambda$345585437$androidApp);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$0$0(TLValuationRequestActivity tLValuationRequestActivity, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it):TLValuationRequestActivity.kt#jgilq6");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1916117729, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TLValuationRequestActivity.kt:70)");
        }
        final String stringExtra = tLValuationRequestActivity.getIntent().getStringExtra(TLValuationRequestActivityKt.EXTRA_TL_VALUATION_MODEL_JSON);
        if (stringExtra == null) {
            composer.startReplaceGroup(1347166039);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(1347166040);
            ComposerKt.sourceInformation(composer, "*71@3815L130,71@3801L144,77@4042L33");
            ComposerKt.sourceInformationMarkerStart(composer, 61775039, "CC(remember):TLValuationRequestActivity.kt#9igjgp");
            boolean zChanged = composer.changed(stringExtra);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationRequestActivity.onCreate$lambda$0$0$1$0$0$0$0$0$0$0(stringExtra);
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
            ViewModel viewModelResolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(TLValuationRequestViewModel.class), current.getViewModelStore(), null, CreationExtrasExtKt.defaultExtras(current), null, KoinApplicationKt.currentKoinScope(composer, 0), function0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TLValuationRequestViewModel tLValuationRequestViewModel = (TLValuationRequestViewModel) viewModelResolveViewModel;
            tLValuationRequestActivity.requestVM = tLValuationRequestViewModel;
            TLValuationRequestViewKt.TLValuationRequestView(tLValuationRequestViewModel, composer, 0);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder onCreate$lambda$0$0$1$0$0$0$0$0$0$0(String str) {
        return ParametersHolderKt.parametersOf(TLValuationRequestModel.INSTANCE.fromJson(str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$0$1(TLValuationRequestActivity tLValuationRequestActivity, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)82@4246L46:TLValuationRequestActivity.kt#jgilq6");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-696418616, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TLValuationRequestActivity.kt:82)");
        }
        TLValuationRequestViewModel tLValuationRequestViewModel = tLValuationRequestActivity.requestVM;
        if (tLValuationRequestViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestVM");
            tLValuationRequestViewModel = null;
        }
        TLValuationClaimViewKt.TLValuationClaimView(tLValuationRequestViewModel.getClaimViewModel(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$0$2(TLValuationRequestActivity tLValuationRequestActivity, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)86@4436L58:TLValuationRequestActivity.kt#jgilq6");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(232741479, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TLValuationRequestActivity.kt:86)");
        }
        TLValuationRequestViewModel tLValuationRequestViewModel = tLValuationRequestActivity.requestVM;
        if (tLValuationRequestViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestVM");
            tLValuationRequestViewModel = null;
        }
        TLValuationDetailViewKt.TLValuationDetailView(tLValuationRequestViewModel.getValuationDetailsViewModel(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$0$3(TLValuationRequestActivity tLValuationRequestActivity, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)90@4638L69:TLValuationRequestActivity.kt#jgilq6");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1161901574, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TLValuationRequestActivity.kt:90)");
        }
        TLValuationRequestViewModel tLValuationRequestViewModel = tLValuationRequestActivity.requestVM;
        if (tLValuationRequestViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestVM");
            tLValuationRequestViewModel = null;
        }
        TLValuationConditionCategoryViewKt.TLValuationConditionCategoryView(tLValuationRequestViewModel.getVehicleConditionViewModel(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder onCreate$lambda$0$0$1$0$0$0$4$0$0(NavigationRoutes.VehicleConditionDetailView vehicleConditionDetailView) {
        return ParametersHolderKt.parametersOf(VehicleConditionDetailModel.INSTANCE.fromJson(vehicleConditionDetailView.getModelJson()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$0$5(TLValuationRequestActivity tLValuationRequestActivity, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)106@5569L64:TLValuationRequestActivity.kt#jgilq6");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1274745532, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TLValuationRequestActivity.kt:106)");
        }
        TLValuationRequestViewModel tLValuationRequestViewModel = tLValuationRequestActivity.requestVM;
        if (tLValuationRequestViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestVM");
            tLValuationRequestViewModel = null;
        }
        TLValuationRefurbishmentsViewKt.TLValuationRefurbishmentsView(tLValuationRequestViewModel.getRefurbishmentsViewModel(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$0$4(TLValuationRequestActivity tLValuationRequestActivity, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation(composer, "CN(backStackEntry)96@5053L139,96@5039L153,102@5398L16,100@5226L201:TLValuationRequestActivity.kt#jgilq6");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2091061669, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TLValuationRequestActivity.kt:94)");
        }
        final NavigationRoutes.VehicleConditionDetailView vehicleConditionDetailView = (NavigationRoutes.VehicleConditionDetailView) NavBackStackEntryKt.toRoute(backStackEntry, Reflection.getOrCreateKotlinClass(NavigationRoutes.VehicleConditionDetailView.class));
        ComposerKt.sourceInformationMarkerStart(composer, -534423120, "CC(remember):TLValuationRequestActivity.kt#9igjgp");
        boolean zChanged = composer.changed(vehicleConditionDetailView);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.request.TLValuationRequestActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TLValuationRequestActivity.onCreate$lambda$0$0$1$0$0$0$4$0$0(vehicleConditionDetailView);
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
        ViewModel viewModelResolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(VehicleConditionDetailViewModel.class), current.getViewModelStore(), null, CreationExtrasExtKt.defaultExtras(current), null, KoinApplicationKt.currentKoinScope(composer, 0), function0);
        ComposerKt.sourceInformationMarkerEnd(composer);
        VehicleConditionDetailViewModel vehicleConditionDetailViewModel = (VehicleConditionDetailViewModel) viewModelResolveViewModel;
        TLValuationRequestViewModel tLValuationRequestViewModel = tLValuationRequestActivity.requestVM;
        if (tLValuationRequestViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("requestVM");
            tLValuationRequestViewModel = null;
        }
        TLValuationVehicleConditionDetailViewKt.TLValuationVehicleConditionDetailView(vehicleConditionDetailViewModel, ((TLValuationConditionCategoryModel) SnapshotStateKt.collectAsState(tLValuationRequestViewModel.getVehicleConditionViewModel().getModel(), null, composer, 0, 1).getValue()).getTitle(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
