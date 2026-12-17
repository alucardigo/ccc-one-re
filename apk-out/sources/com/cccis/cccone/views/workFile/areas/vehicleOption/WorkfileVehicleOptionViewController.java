package com.cccis.cccone.views.workFile.areas.vehicleOption;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.os.Bundle;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.core.view.PointerIconCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LifecycleEffectKt;
import androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult;
import androidx.lifecycle.compose.LifecycleResumePauseEffectScope;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavGraphBuilder;
import androidx.navigation.NavHostController;
import androidx.navigation.Navigator;
import androidx.navigation.compose.NavGraphBuilderKt;
import androidx.navigation.compose.NavHostControllerKt;
import androidx.navigation.compose.NavHostKt;
import com.cccis.cccone.R;
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.views.vinScan.AddVinToWorkfileSource;
import com.cccis.cccone.views.vinScan.VinScannerActivity;
import com.cccis.cccone.views.vinScan.vinCapture.VinScannerMode;
import com.cccis.cccone.views.workFile.IWorkfileAreaViewController;
import com.cccis.cccone.views.workFile.WorkfileTabItemIdentifier;
import com.cccis.cccone.views.workFile.WorkfileViewController;
import com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.BuildSheetUtil;
import com.cccis.cccone.views.workFile.areas.vehicleOption.viewModels.WorkfileVehicleOptionsViewModel;
import com.cccis.cccone.views.workFile.areas.vehicleOption.views.VehicleOptionsViewKt;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.android.UINavigator;
import com.google.accompanist.insets.WindowInsetsKt;
import java.lang.reflect.Field;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import sdk.pendo.io.Pendo;

/* JADX INFO: compiled from: WorkfileVehicleOptionViewController.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\b\u0010#\u001a\u00020$H\u0014J\r\u0010%\u001a\u00020$H\u0007¢\u0006\u0002\u0010&J\b\u0010'\u001a\u00020$H\u0002J\b\u0010(\u001a\u00020$H\u0014J\u0010\u0010)\u001a\u00020$2\b\b\u0002\u0010*\u001a\u00020\"R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\f8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u00020\u00188\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u001eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/cccis/cccone/views/workFile/areas/vehicleOption/WorkfileVehicleOptionViewController;", "Lcom/cccis/cccone/views/workFile/areas/common/tab/WorkfileTabViewController;", "Lcom/cccis/cccone/views/workFile/IWorkfileAreaViewController;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "vehicleOptionViewModel", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/WorkfileVehicleOptionsViewModel;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/WorkfileVehicleOptionsViewModel;)V", "uiNavigator", "Lcom/cccis/framework/ui/android/UINavigator;", "getUiNavigator$androidApp", "()Lcom/cccis/framework/ui/android/UINavigator;", "setUiNavigator$androidApp", "(Lcom/cccis/framework/ui/android/UINavigator;)V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "buildSheetUtil", "Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "getBuildSheetUtil", "()Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;", "setBuildSheetUtil", "(Lcom/cccis/cccone/views/workFile/areas/vehicleOption/viewModels/BuildSheetUtil;)V", "tabId", "Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "getTabId", "()Lcom/cccis/cccone/views/workFile/WorkfileTabItemIdentifier;", "didLoadContent", "", "run", "", "VehicleOptionsTabContent", "(Landroidx/compose/runtime/Composer;I)V", "showVinScan", "onActivated", "refresh", "shouldRetry", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WorkfileVehicleOptionViewController extends WorkfileTabViewController implements IWorkfileAreaViewController {
    public static final int $stable = 8;

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public BuildSheetUtil buildSheetUtil;
    private boolean didLoadContent;
    private final WorkfileTabItemIdentifier tabId;

    @Inject
    public UINavigator uiNavigator;
    private final WorkfileVehicleOptionsViewModel vehicleOptionViewModel;

    static final Unit VehicleOptionsTabContent$lambda$2(WorkfileVehicleOptionViewController workfileVehicleOptionViewController, int i, Composer composer, int i2) {
        workfileVehicleOptionViewController.VehicleOptionsTabContent(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkfileVehicleOptionViewController(BaseActivity activity, INavigationController iNavigationController, WorkfileVehicleOptionsViewModel vehicleOptionViewModel) {
        super(activity, R.layout.workfile_tab_compose, iNavigationController, (WorkfileViewController) null, 8, (DefaultConstructorMarker) null);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(vehicleOptionViewModel, "vehicleOptionViewModel");
        this.vehicleOptionViewModel = vehicleOptionViewModel;
        this.tabId = WorkfileTabItemIdentifier.Options;
        this.title = getTabId().title();
    }

    public final UINavigator getUiNavigator$androidApp() {
        UINavigator uINavigator = this.uiNavigator;
        if (uINavigator != null) {
            return uINavigator;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uiNavigator");
        return null;
    }

    public final void setUiNavigator$androidApp(UINavigator uINavigator) {
        Intrinsics.checkNotNullParameter(uINavigator, "<set-?>");
        this.uiNavigator = uINavigator;
    }

    public final AppViewModel getAppViewModel() {
        AppViewModel appViewModel = this.appViewModel;
        if (appViewModel != null) {
            return appViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("appViewModel");
        return null;
    }

    public final void setAppViewModel(AppViewModel appViewModel) {
        Intrinsics.checkNotNullParameter(appViewModel, "<set-?>");
        this.appViewModel = appViewModel;
    }

    public final BuildSheetUtil getBuildSheetUtil() {
        BuildSheetUtil buildSheetUtil = this.buildSheetUtil;
        if (buildSheetUtil != null) {
            return buildSheetUtil;
        }
        Intrinsics.throwUninitializedPropertyAccessException("buildSheetUtil");
        return null;
    }

    public final void setBuildSheetUtil(BuildSheetUtil buildSheetUtil) {
        Intrinsics.checkNotNullParameter(buildSheetUtil, "<set-?>");
        this.buildSheetUtil = buildSheetUtil;
    }

    @Override // com.cccis.cccone.views.workFile.IWorkfileAreaViewController
    public WorkfileTabItemIdentifier getTabId() {
        return this.tabId;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        try {
            Field declaredField = Class.forName("androidx.compose.material.TabRowKt").getDeclaredField("ScrollableTabRowMinimumTabWidth");
            declaredField.setAccessible(true);
            declaredField.set(this, Float.valueOf(0.0f));
        } catch (Exception e) {
            e.printStackTrace();
        }
        ((ComposeView) this.view.findViewById(R.id.view_composable)).setContent(ComposableLambdaKt.composableLambdaInstance(1259165344, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return WorkfileVehicleOptionViewController.run$lambda$1(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    static final Unit run$lambda$1(final WorkfileVehicleOptionViewController workfileVehicleOptionViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C70@3181L728,70@3169L740:WorkfileVehicleOptionViewController.kt#uw4d6z");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1259165344, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController.run.<anonymous> (WorkfileVehicleOptionViewController.kt:70)");
            }
            ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(-821662278, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfileVehicleOptionViewController.run$lambda$1$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$1$0(final WorkfileVehicleOptionViewController workfileVehicleOptionViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C71@3223L23,74@3364L223,74@3336L251,81@3625L270,81@3605L290:WorkfileVehicleOptionViewController.kt#uw4d6z");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-821662278, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController.run.<anonymous>.<anonymous> (WorkfileVehicleOptionViewController.kt:71)");
            }
            final NavHostController navHostControllerRememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
            Pendo.setComposeNavigationController(navHostControllerRememberNavController);
            ComposerKt.sourceInformationMarkerStart(composer, 656539385, "CC(remember):WorkfileVehicleOptionViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(navHostControllerRememberNavController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorkfileVehicleOptionViewController.run$lambda$1$0$0$0(navHostControllerRememberNavController, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LifecycleEffectKt.LifecycleResumeEffect((Object) null, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue, composer, 6, 2);
            WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(520987808, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfileVehicleOptionViewController.run$lambda$1$0$1(navHostControllerRememberNavController, workfileVehicleOptionViewController, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult run$lambda$1$0$0$0(NavHostController navHostController, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        Pendo.setComposeNavigationController(navHostController);
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$run$lambda$1$0$0$0$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
                Pendo.setComposeNavigationController(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$1$0$1(NavHostController navHostController, final WorkfileVehicleOptionViewController workfileVehicleOptionViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C82@3715L162,82@3647L230:WorkfileVehicleOptionViewController.kt#uw4d6z");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(520987808, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController.run.<anonymous>.<anonymous>.<anonymous> (WorkfileVehicleOptionViewController.kt:82)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1841887102, "CC(remember):WorkfileVehicleOptionViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(workfileVehicleOptionViewController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WorkfileVehicleOptionViewController.run$lambda$1$0$1$0$0(this.f$0, (NavGraphBuilder) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NavHostKt.NavHost(navHostController, "VehicleOptionsTab", null, null, null, null, null, null, null, null, (Function1) objRememberedValue, composer, 48, 0, PointerIconCompat.TYPE_GRAB);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$1$0$1$0$0(final WorkfileVehicleOptionViewController workfileVehicleOptionViewController, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        NavGraphBuilderKt.composable$default(NavHost, "VehicleOptionsTab", (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-700216765, true, new Function4() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return WorkfileVehicleOptionViewController.run$lambda$1$0$1$0$0$0(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$1$0$1$0$0$0(WorkfileVehicleOptionViewController workfileVehicleOptionViewController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)84@3803L26:WorkfileVehicleOptionViewController.kt#uw4d6z");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-700216765, i, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController.run.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (WorkfileVehicleOptionViewController.kt:84)");
        }
        workfileVehicleOptionViewController.VehicleOptionsTabContent(composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    public final void VehicleOptionsTabContent(Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1069098237);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VehicleOptionsTabContent)94@4049L15,94@4066L66,94@3988L144:WorkfileVehicleOptionViewController.kt#uw4d6z");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1069098237, i2, -1, "com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController.VehicleOptionsTabContent (WorkfileVehicleOptionViewController.kt:93)");
            }
            WorkfileVehicleOptionsViewModel workfileVehicleOptionsViewModel = this.vehicleOptionViewModel;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -906218734, "CC(remember):WorkfileVehicleOptionViewController.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return WorkfileVehicleOptionViewController.VehicleOptionsTabContent$lambda$0$0(this.f$0);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -906218139, "CC(remember):WorkfileVehicleOptionViewController.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(this);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return WorkfileVehicleOptionViewController.VehicleOptionsTabContent$lambda$1$0(this.f$0, (Exception) obj, (String) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            VehicleOptionsViewKt.VehicleOptionsView(workfileVehicleOptionsViewModel, function0, (Function2) objRememberedValue2, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.vehicleOption.WorkfileVehicleOptionViewController$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return WorkfileVehicleOptionViewController.VehicleOptionsTabContent$lambda$2(this.f$0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleOptionsTabContent$lambda$0$0(WorkfileVehicleOptionViewController workfileVehicleOptionViewController) {
        workfileVehicleOptionViewController.showVinScan();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleOptionsTabContent$lambda$1$0(WorkfileVehicleOptionViewController workfileVehicleOptionViewController, Exception ex, String msg) {
        Intrinsics.checkNotNullParameter(ex, "ex");
        Intrinsics.checkNotNullParameter(msg, "msg");
        workfileVehicleOptionViewController.appDialog.displayError(ex, msg);
        return Unit.INSTANCE;
    }

    private final void showVinScan() {
        UINavigator subsequentTransitions = getUiNavigator$androidApp().setNextUI(VinScannerActivity.class).setExitTransitionResourceId(com.cccis.framework.ui.R.anim.hold).setEnterTransitionResourceId(com.cccis.framework.ui.R.anim.slide_in_bottom).setSubsequentTransitions(com.cccis.framework.ui.R.anim.hold, com.cccis.framework.ui.R.anim.slide_out_bottom);
        Bundle bundle = new Bundle();
        bundle.putInt(VinScannerActivity.modeKey, VinScannerMode.AddVehicle.ordinal());
        bundle.putInt(VinScannerActivity.sourceKey, AddVinToWorkfileSource.OptionTab.ordinal());
        bundle.putLong(VinScannerActivity.wfIdToUpdateKey, this.vehicleOptionViewModel.getWorkFileID());
        subsequentTransitions.showNextUI(bundle);
    }

    @Override // com.cccis.cccone.views.workFile.areas.common.tab.WorkfileTabViewController, com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        refresh$default(this, false, 1, null);
    }

    public static /* synthetic */ void refresh$default(WorkfileVehicleOptionViewController workfileVehicleOptionViewController, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        workfileVehicleOptionViewController.refresh(z);
    }

    public final void refresh(boolean shouldRetry) {
        boolean z = this.didLoadContent;
        WorkfileVehicleOptionsViewModel workfileVehicleOptionsViewModel = this.vehicleOptionViewModel;
        if (z) {
            workfileVehicleOptionsViewModel.checkAvailability();
            return;
        }
        if (workfileVehicleOptionsViewModel.shouldCallOptions()) {
            LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
            Activity activity = this.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            LoadingViewController loadingViewControllerCreate = companion.create(activity, "Loading Vehicle Options");
            try {
                LoadingViewController loadingViewController = loadingViewControllerCreate;
                loadingViewController.show();
                ComponentCallbacks2 activity2 = loadingViewController.getActivity();
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type kotlinx.coroutines.CoroutineScope");
                BuildersKt__Builders_commonKt.launch$default((CoroutineScope) activity2, null, null, new WorkfileVehicleOptionViewController$refresh$1$1(this, loadingViewController, shouldRetry, null), 3, null);
            } finally {
                loadingViewControllerCreate.dispose();
            }
        }
    }
}
