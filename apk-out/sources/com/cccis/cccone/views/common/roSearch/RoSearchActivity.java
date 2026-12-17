package com.cccis.cccone.views.common.roSearch;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.compose.ComponentActivityKt;
import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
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
import com.cccis.cccone.app.AppViewModel;
import com.cccis.cccone.app.BaseRFActivity;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.p002domainobjects.WorkfileSearchResult;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.services.workfile.IWorkfileSearchService;
import com.cccis.cccone.views.AuthenticatedActivityComponent;
import com.cccis.cccone.views.home.home_main.quickSearch.QuickSearchViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkFileSearchItemViewModel;
import com.cccis.cccone.views.home.workfileSearch.viewModels.WorkfileSearchViewModel;
import com.cccis.cccone.views.myPay.paySheet.NavPaths;
import com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceRoSearchUtilKt;
import com.cccis.cccone.views.roSearch.RepairOrderSearchViewModel;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.google.accompanist.insets.WindowInsetsKt;
import com.google.accompanist.systemuicontroller.SystemUiController;
import com.google.accompanist.systemuicontroller.SystemUiControllerKt;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.serialization.json.Json;
import sdk.pendo.io.Pendo;

/* JADX INFO: compiled from: RoSearchActivity.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 32\u00020\u0001:\u00013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0014J\u0010\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020%H\u0002J\u001a\u0010,\u001a\u00020%2\u0006\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0014\u00101\u001a\u0004\u0018\u0001002\b\u00102\u001a\u0004\u0018\u000100H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020#X\u0082.¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/cccis/cccone/views/common/roSearch/RoSearchActivity;", "Lcom/cccis/cccone/app/BaseRFActivity;", "<init>", "()V", "appViewModel", "Lcom/cccis/cccone/app/AppViewModel;", "getAppViewModel", "()Lcom/cccis/cccone/app/AppViewModel;", "setAppViewModel", "(Lcom/cccis/cccone/app/AppViewModel;)V", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/services/attachment/AttachmentService;", "setAttachmentService", "(Lcom/cccis/cccone/services/attachment/AttachmentService;)V", "searchViewModel", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;", "getSearchViewModel", "()Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;", "setSearchViewModel", "(Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkfileSearchViewModel;)V", "quickSearchViewModel", "Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel;", "getQuickSearchViewModel", "()Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel;", "setQuickSearchViewModel", "(Lcom/cccis/cccone/views/home/home_main/quickSearch/QuickSearchViewModel;)V", "workfileSearchService", "Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "getWorkfileSearchService", "()Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;", "setWorkfileSearchService", "(Lcom/cccis/cccone/services/workfile/IWorkfileSearchService;)V", "navHostController", "Landroidx/navigation/NavHostController;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setSearchResult", "wfSearchResultItem", "Lcom/cccis/cccone/views/home/workfileSearch/viewModels/WorkFileSearchItemViewModel;", "quitWithoutResult", "inject", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "Companion", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class RoSearchActivity extends BaseRFActivity {
    public static final String RO_NUMBER_EXTRA_KEY = "RO_NUMBER_EXTRA_KEY";
    public static final String WF_RO_DETAILS_JSON_KEY = "WF_RO_DETAILS_KEY";

    @Inject
    public AppViewModel appViewModel;

    @Inject
    public AttachmentService attachmentService;
    private NavHostController navHostController;

    @Inject
    public QuickSearchViewModel quickSearchViewModel;

    @Inject
    public WorkfileSearchViewModel searchViewModel;

    @Inject
    public IWorkfileSearchService workfileSearchService;
    public static final int $stable = 8;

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

    public final AttachmentService getAttachmentService() {
        AttachmentService attachmentService = this.attachmentService;
        if (attachmentService != null) {
            return attachmentService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("attachmentService");
        return null;
    }

    public final void setAttachmentService(AttachmentService attachmentService) {
        Intrinsics.checkNotNullParameter(attachmentService, "<set-?>");
        this.attachmentService = attachmentService;
    }

    public final WorkfileSearchViewModel getSearchViewModel() {
        WorkfileSearchViewModel workfileSearchViewModel = this.searchViewModel;
        if (workfileSearchViewModel != null) {
            return workfileSearchViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("searchViewModel");
        return null;
    }

    public final void setSearchViewModel(WorkfileSearchViewModel workfileSearchViewModel) {
        Intrinsics.checkNotNullParameter(workfileSearchViewModel, "<set-?>");
        this.searchViewModel = workfileSearchViewModel;
    }

    public final QuickSearchViewModel getQuickSearchViewModel() {
        QuickSearchViewModel quickSearchViewModel = this.quickSearchViewModel;
        if (quickSearchViewModel != null) {
            return quickSearchViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("quickSearchViewModel");
        return null;
    }

    public final void setQuickSearchViewModel(QuickSearchViewModel quickSearchViewModel) {
        Intrinsics.checkNotNullParameter(quickSearchViewModel, "<set-?>");
        this.quickSearchViewModel = quickSearchViewModel;
    }

    public final IWorkfileSearchService getWorkfileSearchService() {
        IWorkfileSearchService iWorkfileSearchService = this.workfileSearchService;
        if (iWorkfileSearchService != null) {
            return iWorkfileSearchService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("workfileSearchService");
        return null;
    }

    public final void setWorkfileSearchService(IWorkfileSearchService iWorkfileSearchService) {
        Intrinsics.checkNotNullParameter(iWorkfileSearchService, "<set-?>");
        this.workfileSearchService = iWorkfileSearchService;
    }

    @Override // com.cccis.cccone.app.BaseRFActivity, com.cccis.framework.ui.android.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        final RepairOrderSearchViewModel repairOrderSearchViewModel = new RepairOrderSearchViewModel(getAppViewModel(), getAnalyticsService(), getWorkfileSearchService());
        ComponentActivityKt.setContent$default(this, null, ComposableLambdaKt.composableLambdaInstance(248436055, true, new Function2() { // from class: com.cccis.cccone.views.common.roSearch.RoSearchActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return RoSearchActivity.onCreate$lambda$0(this.f$0, repairOrderSearchViewModel, (Composer) obj, ((Integer) obj2).intValue());
            }
        }), 1, null);
    }

    static final Unit onCreate$lambda$0(final RoSearchActivity roSearchActivity, final RepairOrderSearchViewModel repairOrderSearchViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C55@2607L1686,55@2595L1698:RoSearchActivity.kt#lk97v");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(248436055, i, -1, "com.cccis.cccone.views.common.roSearch.RoSearchActivity.onCreate.<anonymous> (RoSearchActivity.kt:55)");
            }
            ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(-2140107151, true, new Function2() { // from class: com.cccis.cccone.views.common.roSearch.RoSearchActivity$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RoSearchActivity.onCreate$lambda$0$0(this.f$0, repairOrderSearchViewModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0(final RoSearchActivity roSearchActivity, final RepairOrderSearchViewModel repairOrderSearchViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C56@2650L28,59@2788L23,62@2929L223,62@2901L251,69@3190L1089,69@3170L1109:RoSearchActivity.kt#lk97v");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2140107151, i, -1, "com.cccis.cccone.views.common.roSearch.RoSearchActivity.onCreate.<anonymous>.<anonymous> (RoSearchActivity.kt:56)");
            }
            SystemUiController.m11583setStatusBarColorek8zF_U$default(SystemUiControllerKt.rememberSystemUiController(composer, 0), Color.INSTANCE.m6624getWhite0d7_KjU(), true, null, 4, null);
            NavHostController navHostControllerRememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
            roSearchActivity.navHostController = navHostControllerRememberNavController;
            if (navHostControllerRememberNavController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostControllerRememberNavController = null;
            }
            Pendo.setComposeNavigationController(navHostControllerRememberNavController);
            ComposerKt.sourceInformationMarkerStart(composer, 646373200, "CC(remember):RoSearchActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(roSearchActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.common.roSearch.RoSearchActivity$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RoSearchActivity.onCreate$lambda$0$0$0$0(this.f$0, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LifecycleEffectKt.LifecycleResumeEffect((Object) null, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue, composer, 6, 2);
            WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(1941250903, true, new Function2() { // from class: com.cccis.cccone.views.common.roSearch.RoSearchActivity$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RoSearchActivity.onCreate$lambda$0$0$1(this.f$0, repairOrderSearchViewModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult onCreate$lambda$0$0$0$0(RoSearchActivity roSearchActivity, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        NavHostController navHostController = roSearchActivity.navHostController;
        if (navHostController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navHostController");
            navHostController = null;
        }
        Pendo.setComposeNavigationController(navHostController);
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.common.roSearch.RoSearchActivity$onCreate$lambda$0$0$0$0$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
                Pendo.setComposeNavigationController(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1(final RoSearchActivity roSearchActivity, final RepairOrderSearchViewModel repairOrderSearchViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C74@3390L871,71@3213L1048:RoSearchActivity.kt#lk97v");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1941250903, i, -1, "com.cccis.cccone.views.common.roSearch.RoSearchActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (RoSearchActivity.kt:71)");
            }
            ProvidedValue[] providedValueArr = new ProvidedValue[2];
            providedValueArr[0] = LocalAppDialogCompositionKt.getLocalAppDialog().provides(roSearchActivity.getAppDialog());
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            NavHostController navHostController = roSearchActivity.navHostController;
            if (navHostController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostController = null;
            }
            providedValueArr[1] = localNavController.provides(navHostController);
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, ComposableLambdaKt.rememberComposableLambda(1710839831, true, new Function2() { // from class: com.cccis.cccone.views.common.roSearch.RoSearchActivity$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RoSearchActivity.onCreate$lambda$0$0$1$0(this.f$0, repairOrderSearchViewModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0(final RoSearchActivity roSearchActivity, final RepairOrderSearchViewModel repairOrderSearchViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C79@3564L675,76@3417L822:RoSearchActivity.kt#lk97v");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1710839831, i, -1, "com.cccis.cccone.views.common.roSearch.RoSearchActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RoSearchActivity.kt:76)");
            }
            NavHostController navHostController = roSearchActivity.navHostController;
            if (navHostController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostController = null;
            }
            ComposerKt.sourceInformationMarkerStart(composer, -855390534, "CC(remember):RoSearchActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(repairOrderSearchViewModel) | composer.changedInstance(roSearchActivity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.common.roSearch.RoSearchActivity$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RoSearchActivity.onCreate$lambda$0$0$1$0$0$0(repairOrderSearchViewModel, roSearchActivity, (NavGraphBuilder) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NavHostKt.NavHost(navHostController, NavPaths.RoSearch, null, null, null, null, null, null, null, null, (Function1) objRememberedValue, composer, 48, 0, PointerIconCompat.TYPE_GRAB);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$0(final RepairOrderSearchViewModel repairOrderSearchViewModel, final RoSearchActivity roSearchActivity, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        NavGraphBuilderKt.composable$default(NavHost, NavPaths.RoSearch, (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, ComposableLambdaKt.composableLambdaInstance(-153339142, true, new Function4() { // from class: com.cccis.cccone.views.common.roSearch.RoSearchActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return RoSearchActivity.onCreate$lambda$0$0$1$0$0$0$0(repairOrderSearchViewModel, roSearchActivity, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        }), 254, (Object) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$0$0(RepairOrderSearchViewModel repairOrderSearchViewModel, final RoSearchActivity roSearchActivity, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)84@3866L210,88@4129L19,81@3658L525:RoSearchActivity.kt#lk97v");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-153339142, i, -1, "com.cccis.cccone.views.common.roSearch.RoSearchActivity.onCreate.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RoSearchActivity.kt:81)");
        }
        RepairOrderSearchViewModel repairOrderSearchViewModel2 = repairOrderSearchViewModel;
        AttachmentService attachmentService = roSearchActivity.getAttachmentService();
        ComposerKt.sourceInformationMarkerStart(composer, -1330019444, "CC(remember):RoSearchActivity.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(roSearchActivity);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.common.roSearch.RoSearchActivity$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RoSearchActivity.onCreate$lambda$0$0$1$0$0$0$0$0$0(this.f$0, (WorkFileSearchItemViewModel) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        Function1 function1 = (Function1) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, -1330011219, "CC(remember):RoSearchActivity.kt#9igjgp");
        boolean zChangedInstance2 = composer.changedInstance(roSearchActivity);
        RoSearchActivity$onCreate$1$1$2$1$1$1$1$2$1 roSearchActivity$onCreate$1$1$2$1$1$1$1$2$1RememberedValue = composer.rememberedValue();
        if (zChangedInstance2 || roSearchActivity$onCreate$1$1$2$1$1$1$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            roSearchActivity$onCreate$1$1$2$1$1$1$1$2$1RememberedValue = new RoSearchActivity$onCreate$1$1$2$1$1$1$1$2$1(roSearchActivity);
            composer.updateRememberedValue(roSearchActivity$onCreate$1$1$2$1$1$1$1$2$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        RoSearchViewKt.RoSearchView(repairOrderSearchViewModel2, attachmentService, function1, (Function0) ((KFunction) roSearchActivity$onCreate$1$1$2$1$1$1$1$2$1RememberedValue), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0$0$1$0$0$0$0$0$0(RoSearchActivity roSearchActivity, WorkFileSearchItemViewModel wfSearchResult) {
        Intrinsics.checkNotNullParameter(wfSearchResult, "wfSearchResult");
        roSearchActivity.setSearchResult(wfSearchResult);
        return Unit.INSTANCE;
    }

    private final void setSearchResult(WorkFileSearchItemViewModel wfSearchResultItem) {
        WorkfileSearchResult searchResult = wfSearchResultItem.searchResult;
        Intrinsics.checkNotNullExpressionValue(searchResult, "searchResult");
        String strEncodeToString = Json.INSTANCE.encodeToString(RepairOrderDetails.INSTANCE.serializer(), InvoiceRoSearchUtilKt.toRepairOrderDetails(searchResult));
        Intent intent = new Intent();
        intent.putExtra(WF_RO_DETAILS_JSON_KEY, strEncodeToString);
        setResult(-1, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void quitWithoutResult() {
        setResult(0);
        finishAfterTransition();
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof RoSearchComponent) {
            RoSearchComponent.INSTANCE.inject(instance, (RoSearchComponent) component);
        }
    }

    @Override // com.cccis.framework.ui.android.BaseActivity, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if (parentComponent instanceof AuthenticatedActivityComponent) {
            return ((AuthenticatedActivityComponent) parentComponent).getRoSearchComponentFactory().create();
        }
        return super.createComponent(parentComponent);
    }
}
