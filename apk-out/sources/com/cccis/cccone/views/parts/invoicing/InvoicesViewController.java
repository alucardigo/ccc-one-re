package com.cccis.cccone.views.parts.invoicing;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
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
import com.cccis.cccone.app.pendo.IAndroidPendoService;
import com.cccis.cccone.app.photoCapture.PhotoPicker;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalDrawerControllerCompositionKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalPhotoPickerCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ThemeKt;
import com.cccis.cccone.app.ui.edgeToEdge.EdgeToEdgeUtil;
import com.cccis.cccone.app.ui.viewControllers.ActivityViewController;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.InvoiceDetailViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.orphanItems.LinkableRepairOrderPartsModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceList.InvoicesViewModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceScan.InvoicePreviewViewModel;
import com.cccis.cccone.services.attachment.AttachmentService;
import com.cccis.cccone.views.AuthenticatedViewControllerComponent;
import com.cccis.cccone.views.main.navigation.RootNavigator;
import com.cccis.cccone.views.navigationHub.NavigationHubComponent;
import com.cccis.cccone.views.parts.invoicing.invoiceCapture.InvoicePreviewViewKt;
import com.cccis.cccone.views.parts.invoicing.invoiceDetail.InvoiceDetailViewKt;
import com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.InvoiceItemsViewKt;
import com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.orphanItems.RepairOrderPartsViewKt;
import com.cccis.cccone.views.parts.invoicing.invoiceDetail.invoiceItems.partDetail.PartDetailViewKt;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.cccone.xrfmobile.core.tracing.ITracer;
import com.cccis.cccone.xrfmobile.core.tracing.TracerKt;
import com.cccis.framework.core.common.dependencyInjection.IDaggerComponent;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.cccis.framework.ui.android.BaseActivity;
import com.cccis.framework.ui.android.INavigationController;
import com.cccis.framework.ui.widget.IDrawerController;
import com.google.accompanist.insets.WindowInsetsKt;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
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
import org.koin.core.error.ScopeNotCreatedException;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;
import sdk.pendo.io.Pendo;

/* JADX INFO: compiled from: InvoicesViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\b\u0010#\u001a\u00020$H\u0014J\b\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020$H\u0014J\u001a\u0010(\u001a\u00020$2\u0006\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0014\u0010-\u001a\u0004\u0018\u00010,2\b\u0010.\u001a\u0004\u0018\u00010,H\u0016R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/cccis/cccone/views/parts/invoicing/InvoicesViewController;", "Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;", "Landroid/app/Activity;", "Landroid/view/View;", "activity", "Lcom/cccis/framework/ui/android/BaseActivity;", "navigator", "Lcom/cccis/framework/ui/android/INavigationController;", "parent", "rootNavigator", "Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "<init>", "(Lcom/cccis/framework/ui/android/BaseActivity;Lcom/cccis/framework/ui/android/INavigationController;Lcom/cccis/cccone/app/ui/viewControllers/ActivityViewController;Lcom/cccis/cccone/views/main/navigation/RootNavigator;)V", "getRootNavigator", "()Lcom/cccis/cccone/views/main/navigation/RootNavigator;", "attachmentService", "Lcom/cccis/cccone/services/attachment/AttachmentService;", "getAttachmentService", "()Lcom/cccis/cccone/services/attachment/AttachmentService;", "setAttachmentService", "(Lcom/cccis/cccone/services/attachment/AttachmentService;)V", "pendoService", "Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "getPendoService", "()Lcom/cccis/cccone/app/pendo/IAndroidPendoService;", "setPendoService", "(Lcom/cccis/cccone/app/pendo/IAndroidPendoService;)V", "photoPicker", "Lcom/cccis/cccone/app/photoCapture/PhotoPicker;", "navHostController", "Landroidx/navigation/NavHostController;", "invoicesVM", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceList/InvoicesViewModel;", "invoiceItemsVM", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/invoiceItems/InvoiceItemsViewModel;", "run", "", "onBackPressed", "", "onActivated", "inject", "instance", "", "component", "Lcom/cccis/framework/core/common/dependencyInjection/IDaggerComponent;", "createComponent", "parentComponent", "androidApp"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class InvoicesViewController extends ActivityViewController<Activity, View> {
    public static final int $stable = 8;

    @Inject
    public AttachmentService attachmentService;
    private InvoiceItemsViewModel invoiceItemsVM;
    private InvoicesViewModel invoicesVM;
    private NavHostController navHostController;

    @Inject
    public IAndroidPendoService pendoService;
    private PhotoPicker photoPicker;
    private final RootNavigator rootNavigator;

    public final RootNavigator getRootNavigator() {
        return this.rootNavigator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvoicesViewController(BaseActivity activity, INavigationController navigator, ActivityViewController<?, ?> parent, RootNavigator rootNavigator) {
        super(activity, R.layout.base_compose, navigator, parent);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(rootNavigator, "rootNavigator");
        this.rootNavigator = rootNavigator;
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

    public final IAndroidPendoService getPendoService() {
        IAndroidPendoService iAndroidPendoService = this.pendoService;
        if (iAndroidPendoService != null) {
            return iAndroidPendoService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pendoService");
        return null;
    }

    public final void setPendoService(IAndroidPendoService iAndroidPendoService) {
        Intrinsics.checkNotNullParameter(iAndroidPendoService, "<set-?>");
        this.pendoService = iAndroidPendoService;
    }

    @Override // com.cccis.framework.ui.android.ViewController
    protected void run() {
        Context activity = this.activity;
        Intrinsics.checkNotNullExpressionValue(activity, "activity");
        PhotoPicker photoPicker = new PhotoPicker(activity, this);
        this.photoPicker = photoPicker;
        photoPicker.initialize();
        ((ComposeView) this.view.findViewById(R.id.view_composable)).setContent(ComposableLambdaKt.composableLambdaInstance(-1584762204, true, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return InvoicesViewController.run$lambda$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
            }
        }));
    }

    static final Unit run$lambda$0(final InvoicesViewController invoicesViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C75@4443L6292,75@4431L6304:InvoicesViewController.kt#xr3c4h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1584762204, i, -1, "com.cccis.cccone.views.parts.invoicing.InvoicesViewController.run.<anonymous> (InvoicesViewController.kt:75)");
            }
            ThemeKt.CCCOneTheme(false, ComposableLambdaKt.rememberComposableLambda(1679809738, true, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoicesViewController.run$lambda$0$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0(final InvoicesViewController invoicesViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C76@4481L23,79@4622L223,79@4594L251,88@4993L5728,88@4973L5748:InvoicesViewController.kt#xr3c4h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1679809738, i, -1, "com.cccis.cccone.views.parts.invoicing.InvoicesViewController.run.<anonymous>.<anonymous> (InvoicesViewController.kt:76)");
            }
            NavHostController navHostControllerRememberNavController = NavHostControllerKt.rememberNavController(new Navigator[0], composer, 0);
            invoicesViewController.navHostController = navHostControllerRememberNavController;
            if (navHostControllerRememberNavController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostControllerRememberNavController = null;
            }
            Pendo.setComposeNavigationController(navHostControllerRememberNavController);
            ComposerKt.sourceInformationMarkerStart(composer, -610539127, "CC(remember):InvoicesViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(invoicesViewController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InvoicesViewController.run$lambda$0$0$0$0(this.f$0, (LifecycleResumePauseEffectScope) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LifecycleEffectKt.LifecycleResumeEffect((Object) null, (LifecycleOwner) null, (Function1<? super LifecycleResumePauseEffectScope, ? extends LifecyclePauseOrDisposeEffectResult>) objRememberedValue, composer, 6, 2);
            EdgeToEdgeUtil edgeToEdgeUtil = EdgeToEdgeUtil.INSTANCE;
            TActivity activity = invoicesViewController.activity;
            Intrinsics.checkNotNullExpressionValue(activity, "activity");
            EdgeToEdgeUtil.configureSystemBarsColor$default(edgeToEdgeUtil, activity, R.color.white, false, 4, null);
            WindowInsetsKt.ProvideWindowInsets(false, false, ComposableLambdaKt.rememberComposableLambda(-647109468, true, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoicesViewController.run$lambda$0$0$1(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 384, 3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LifecyclePauseOrDisposeEffectResult run$lambda$0$0$0$0(InvoicesViewController invoicesViewController, final LifecycleResumePauseEffectScope LifecycleResumeEffect) {
        Intrinsics.checkNotNullParameter(LifecycleResumeEffect, "$this$LifecycleResumeEffect");
        NavHostController navHostController = invoicesViewController.navHostController;
        if (navHostController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navHostController");
            navHostController = null;
        }
        Pendo.setComposeNavigationController(navHostController);
        return new LifecyclePauseOrDisposeEffectResult() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$run$lambda$0$0$0$0$$inlined$onPauseOrDispose$1
            @Override // androidx.lifecycle.compose.LifecyclePauseOrDisposeEffectResult
            public void runPauseOrOnDisposeEffect() {
                LifecycleResumePauseEffectScope lifecycleResumePauseEffectScope = LifecycleResumeEffect;
                Pendo.setComposeNavigationController(null);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1(final InvoicesViewController invoicesViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C94@5329L5374,89@5015L5688:InvoicesViewController.kt#xr3c4h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-647109468, i, -1, "com.cccis.cccone.views.parts.invoicing.InvoicesViewController.run.<anonymous>.<anonymous>.<anonymous> (InvoicesViewController.kt:89)");
            }
            ProvidedValue[] providedValueArr = new ProvidedValue[4];
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
            ApplicationDialog appDialog = invoicesViewController.appDialog;
            Intrinsics.checkNotNullExpressionValue(appDialog, "appDialog");
            providedValueArr[0] = localAppDialog.provides(appDialog);
            ProvidableCompositionLocal<PhotoPicker> localPhotoPicker = LocalPhotoPickerCompositionKt.getLocalPhotoPicker();
            PhotoPicker photoPicker = invoicesViewController.photoPicker;
            NavHostController navHostController = null;
            if (photoPicker == null) {
                Intrinsics.throwUninitializedPropertyAccessException("photoPicker");
                photoPicker = null;
            }
            providedValueArr[1] = localPhotoPicker.provides(photoPicker);
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            NavHostController navHostController2 = invoicesViewController.navHostController;
            if (navHostController2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
            } else {
                navHostController = navHostController2;
            }
            providedValueArr[2] = localNavController.provides(navHostController);
            ProvidableCompositionLocal<IDrawerController> localDrawerController = LocalDrawerControllerCompositionKt.getLocalDrawerController();
            IDrawerController drawerNavigator = invoicesViewController.getDrawerNavigator();
            Intrinsics.checkNotNull(drawerNavigator);
            providedValueArr[3] = localDrawerController.provides(drawerNavigator);
            CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) providedValueArr, ComposableLambdaKt.rememberComposableLambda(800081892, true, new Function2() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return InvoicesViewController.run$lambda$0$0$1$0(this.f$0, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0(final InvoicesViewController invoicesViewController, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C98@5510L5171,95@5355L5326:InvoicesViewController.kt#xr3c4h");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(800081892, i, -1, "com.cccis.cccone.views.parts.invoicing.InvoicesViewController.run.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InvoicesViewController.kt:95)");
            }
            NavHostController navHostController = invoicesViewController.navHostController;
            if (navHostController == null) {
                Intrinsics.throwUninitializedPropertyAccessException("navHostController");
                navHostController = null;
            }
            NavigationRoutes.Invoices invoices = NavigationRoutes.Invoices.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 79563191, "CC(remember):InvoicesViewController.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(invoicesViewController);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InvoicesViewController.run$lambda$0$0$1$0$0$0(this.f$0, (NavGraphBuilder) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NavHostKt.NavHost(navHostController, invoices, (Modifier) null, (Alignment) null, (KClass<?>) null, (Map<KType, NavType<?>>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, (Function1<? super NavGraphBuilder, Unit>) objRememberedValue, composer, 0, 0, 2044);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0$0(final InvoicesViewController invoicesViewController, NavGraphBuilder NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        ComposableLambda composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(165900099, true, new Function4() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return InvoicesViewController.run$lambda$0$0$1$0$0$0$0(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.Invoices.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaComposableLambdaInstance);
        ComposableLambda composableLambdaComposableLambdaInstance2 = ComposableLambdaKt.composableLambdaInstance(146483116, true, new Function4() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return InvoicesViewController.run$lambda$0$0$1$0$0$0$1(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.InvoiceDetail.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaComposableLambdaInstance2);
        ComposableLambda composableLambdaComposableLambdaInstance3 = ComposableLambdaKt.composableLambdaInstance(1049698955, true, new Function4() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return InvoicesViewController.run$lambda$0$0$1$0$0$0$2(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.InvoiceItems.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaComposableLambdaInstance3);
        ComposableLambda composableLambdaComposableLambdaInstance4 = ComposableLambdaKt.composableLambdaInstance(1952914794, true, new Function4() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return InvoicesViewController.run$lambda$0$0$1$0$0$0$3(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.InvoicePartDetail.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaComposableLambdaInstance4);
        ComposableLambda composableLambdaComposableLambdaInstance5 = ComposableLambdaKt.composableLambdaInstance(-1438836663, true, new Function4() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return InvoicesViewController.run$lambda$0$0$1$0$0$0$4(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.InvoicePreview.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaComposableLambdaInstance5);
        Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> function4M11195getLambda$535620824$androidApp = ComposableSingletons$InvoicesViewControllerKt.INSTANCE.m11195getLambda$535620824$androidApp();
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.VendorSearch.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, function4M11195getLambda$535620824$androidApp);
        ComposableLambda composableLambdaComposableLambdaInstance6 = ComposableLambdaKt.composableLambdaInstance(367595015, true, new Function4() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return InvoicesViewController.run$lambda$0$0$1$0$0$0$5(this.f$0, (AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
            }
        });
        NavGraphBuilderKt.composable(NavHost, Reflection.getOrCreateKotlinClass(NavigationRoutes.RepairOrderParts.class), (Map<KType, NavType<?>>) MapsKt.emptyMap(), (List<NavDeepLink>) CollectionsKt.emptyList(), (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, EnterTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, ExitTransition>) null, (Function1<? super AnimatedContentTransitionScope<NavBackStackEntry>, SizeTransform>) null, composableLambdaComposableLambdaInstance6);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0$0$0(final InvoicesViewController invoicesViewController, AnimatedContentScope composable, NavBackStackEntry it, Composer composer, int i) {
        InvoicesViewModel invoicesViewModel;
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(it, "it");
        ComposerKt.sourceInformation(composer, "CN(it)100@5647L15,102@5791L146,106@5971L37:InvoicesViewController.kt#xr3c4h");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(165900099, i, -1, "com.cccis.cccone.views.parts.invoicing.InvoicesViewController.run.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InvoicesViewController.kt:100)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, -924953623, "CC(koinViewModel)N(qualifier,viewModelStoreOwner,key,extras,scope,parameters)48@1587L7,51@1782L18:ViewModel.kt#7bazx");
        ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composer, LocalViewModelStoreOwner.$stable);
        if (current == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        ViewModel viewModelResolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(InvoicesViewModel.class), current.getViewModelStore(), null, CreationExtrasExtKt.defaultExtras(current), null, KoinApplicationKt.currentKoinScope(composer, 0), null);
        ComposerKt.sourceInformationMarkerEnd(composer);
        InvoicesViewModel invoicesViewModel2 = (InvoicesViewModel) viewModelResolveViewModel;
        invoicesViewController.invoicesVM = invoicesViewModel2;
        if (invoicesViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invoicesVM");
            invoicesViewModel = null;
        } else {
            invoicesViewModel = invoicesViewModel2;
        }
        ComposerKt.sourceInformationMarkerStart(composer, 516212149, "CC(remember):InvoicesViewController.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(invoicesViewController);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return InvoicesViewController.run$lambda$0$0$1$0$0$0$0$0$0(this.f$0, (Throwable) obj);
                }
            };
            composer.updateRememberedValue(objRememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        invoicesViewModel.setLocationChangedErrorHandler((Function1) objRememberedValue);
        InvoicesViewKt.InvoicesView(invoicesViewModel2, invoicesViewController.getPendoService(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0$0$0$0$0(InvoicesViewController invoicesViewController, Throwable err) {
        Intrinsics.checkNotNullParameter(err, "err");
        invoicesViewController.appDialog.displayError(err, "Failed to change location");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder run$lambda$0$0$1$0$0$0$1$0$0(NavigationRoutes.InvoiceDetail invoiceDetail) {
        return ParametersHolderKt.parametersOf(InvoiceDetailModel.INSTANCE.fromJson(invoiceDetail.getInvoiceDetailStateJson()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0$0$1$1$0(InvoicesViewController invoicesViewController) {
        InvoicesViewModel invoicesViewModel = invoicesViewController.invoicesVM;
        if (invoicesViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("invoicesVM");
            invoicesViewModel = null;
        }
        invoicesViewModel.onInvoiceDetailClosed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder run$lambda$0$0$1$0$0$0$2$0$0(NavigationRoutes.InvoiceItems invoiceItems) {
        return ParametersHolderKt.parametersOf(InvoiceItemsModel.INSTANCE.fromJson(invoiceItems.getInvoiceItemsStateJson()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder run$lambda$0$0$1$0$0$0$3$0$0(NavigationRoutes.InvoicePartDetail invoicePartDetail, InvoicesViewController invoicesViewController) {
        return ParametersHolderKt.parametersOf(PartDetailModel.INSTANCE.fromJson(invoicePartDetail.getItemDetailStateJson()), invoicesViewController.invoiceItemsVM, Boolean.valueOf(invoicePartDetail.isNewPart()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0$0$4$0$0$0(long j) {
        ITracer.traceDebug$default(TracerKt.getTracerX(), "Successfully uploaded invoice with id: " + j, null, 2, null);
        return Unit.INSTANCE;
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController
    public boolean onBackPressed() {
        NavHostController navHostController = this.navHostController;
        if (navHostController == null) {
            Intrinsics.throwUninitializedPropertyAccessException("navHostController");
            navHostController = null;
        }
        return navHostController.popBackStack();
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.ui.android.ViewController
    protected void onActivated() {
        super.onActivated();
        this.view.setVisibility(0);
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public void inject(Object instance, IDaggerComponent component) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        super.inject(instance, component);
        if (component instanceof NavigationHubComponent) {
            NavigationHubComponent.INSTANCE.inject(instance, (NavigationHubComponent) component);
        }
    }

    @Override // com.cccis.cccone.app.ui.viewControllers.ActivityViewController, com.cccis.framework.core.common.dependencyInjection.IInjector
    public IDaggerComponent createComponent(IDaggerComponent parentComponent) {
        if (parentComponent instanceof AuthenticatedViewControllerComponent) {
            return ((AuthenticatedViewControllerComponent) parentComponent).getNavHubComponentFactory().create();
        }
        return super.createComponent(parentComponent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0$0$1(final InvoicesViewController invoicesViewController, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation(composer, "CN(backStackEntry)114@6671L143,114@6657L157,118@6891L106,118@6848L149:InvoicesViewController.kt#xr3c4h");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(146483116, i, -1, "com.cccis.cccone.views.parts.invoicing.InvoicesViewController.run.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InvoicesViewController.kt:113)");
        }
        final NavigationRoutes.InvoiceDetail invoiceDetail = (NavigationRoutes.InvoiceDetail) NavBackStackEntryKt.toRoute(backStackEntry, Reflection.getOrCreateKotlinClass(NavigationRoutes.InvoiceDetail.class));
        ComposerKt.sourceInformationMarkerStart(composer, -963639525, "CC(remember):InvoicesViewController.kt#9igjgp");
        boolean zChanged = composer.changed(invoiceDetail);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoicesViewController.run$lambda$0$0$1$0$0$0$1$0$0(invoiceDetail);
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
        ViewModel viewModelResolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(InvoiceDetailViewModel.class), current.getViewModelStore(), null, CreationExtrasExtKt.defaultExtras(current), null, KoinApplicationKt.currentKoinScope(composer, 0), function0);
        ComposerKt.sourceInformationMarkerEnd(composer);
        InvoiceDetailViewModel invoiceDetailViewModel = (InvoiceDetailViewModel) viewModelResolveViewModel;
        IAndroidPendoService pendoService = invoicesViewController.getPendoService();
        ComposerKt.sourceInformationMarkerStart(composer, -963632522, "CC(remember):InvoicesViewController.kt#9igjgp");
        boolean zChangedInstance = composer.changedInstance(invoicesViewController);
        Object objRememberedValue2 = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoicesViewController.run$lambda$0$0$1$0$0$0$1$1$0(this.f$0);
                }
            };
            composer.updateRememberedValue(objRememberedValue2);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        InvoiceDetailViewKt.InvoiceDetailView(invoiceDetailViewModel, pendoService, (Function0) objRememberedValue2, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0$0$2(InvoicesViewController invoicesViewController, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) throws ScopeNotCreatedException {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation(composer, "CN(backStackEntry)125@7270L9,126@7404L141,126@7375L170,132@7639L41:InvoicesViewController.kt#xr3c4h");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1049698955, i, -1, "com.cccis.cccone.views.parts.invoicing.InvoicesViewController.run.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InvoicesViewController.kt:124)");
        }
        final NavigationRoutes.InvoiceItems invoiceItems = (NavigationRoutes.InvoiceItems) NavBackStackEntryKt.toRoute(backStackEntry, Reflection.getOrCreateKotlinClass(NavigationRoutes.InvoiceItems.class));
        Scope scope = KoinApplicationKt.getKoin(composer, 0).getScope(invoiceItems.getScopeId());
        ComposerKt.sourceInformationMarkerStart(composer, -556608904, "CC(remember):InvoicesViewController.kt#9igjgp");
        boolean zChanged = composer.changed(invoiceItems);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoicesViewController.run$lambda$0$0$1$0$0$0$2$0$0(invoiceItems);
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
        ViewModel viewModelResolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(InvoiceItemsViewModel.class), current.getViewModelStore(), null, CreationExtrasExtKt.defaultExtras(current), null, scope, function0);
        ComposerKt.sourceInformationMarkerEnd(composer);
        InvoiceItemsViewModel invoiceItemsViewModel = (InvoiceItemsViewModel) viewModelResolveViewModel;
        invoicesViewController.invoiceItemsVM = invoiceItemsViewModel;
        InvoiceItemsViewKt.InvoiceItemsView(invoiceItemsViewModel, invoicesViewController.getPendoService(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0$0$3(final InvoicesViewController invoicesViewController, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) throws ScopeNotCreatedException {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation(composer, "CN(backStackEntry)137@7963L9,138@8096L328,138@8067L357,146@8458L39:InvoicesViewController.kt#xr3c4h");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1952914794, i, -1, "com.cccis.cccone.views.parts.invoicing.InvoicesViewController.run.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InvoicesViewController.kt:136)");
        }
        final NavigationRoutes.InvoicePartDetail invoicePartDetail = (NavigationRoutes.InvoicePartDetail) NavBackStackEntryKt.toRoute(backStackEntry, Reflection.getOrCreateKotlinClass(NavigationRoutes.InvoicePartDetail.class));
        Scope scope = KoinApplicationKt.getKoin(composer, 0).getScope(invoicePartDetail.getScopeId());
        ComposerKt.sourceInformationMarkerStart(composer, -149581102, "CC(remember):InvoicesViewController.kt#9igjgp");
        boolean zChanged = composer.changed(invoicePartDetail) | composer.changedInstance(invoicesViewController);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return InvoicesViewController.run$lambda$0$0$1$0$0$0$3$0$0(invoicePartDetail, invoicesViewController);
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
        ViewModel viewModelResolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(PartDetailViewModel.class), current.getViewModelStore(), null, CreationExtrasExtKt.defaultExtras(current), null, scope, function0);
        ComposerKt.sourceInformationMarkerEnd(composer);
        PartDetailViewKt.PartDetailView((PartDetailViewModel) viewModelResolveViewModel, invoicesViewController.getPendoService(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0$0$4(InvoicesViewController invoicesViewController, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation(composer, "CN(backStackEntry):InvoicesViewController.kt#xr3c4h");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1438836663, i, -1, "com.cccis.cccone.views.parts.invoicing.InvoicesViewController.run.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InvoicesViewController.kt:150)");
        }
        InvoicesViewModel invoicesViewModel = null;
        Bitmap cachedBitmap = invoicesViewController.getAttachmentService().getCachedBitmap(((NavigationRoutes.InvoicePreview) NavBackStackEntryKt.toRoute(backStackEntry, Reflection.getOrCreateKotlinClass(NavigationRoutes.InvoicePreview.class))).getImageGUID(), false, null);
        if (cachedBitmap == null) {
            composer.startReplaceGroup(-608934743);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-608934742);
            ComposerKt.sourceInformation(composer, "*166@9509L144,160@9106L547");
            List listListOf = CollectionsKt.listOf(cachedBitmap);
            InvoicesViewModel invoicesViewModel2 = invoicesViewController.invoicesVM;
            if (invoicesViewModel2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("invoicesVM");
            } else {
                invoicesViewModel = invoicesViewModel2;
            }
            InvoicePreviewViewModel invoicePreviewViewModel = new InvoicePreviewViewModel(listListOf, invoicesViewModel.getModel().getValue().getMaxInvoicePages());
            IAndroidPendoService pendoService = invoicesViewController.getPendoService();
            ComposerKt.sourceInformationMarkerStart(composer, -1395613799, "CC(remember):InvoicesViewController.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.parts.invoicing.InvoicesViewController$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InvoicesViewController.run$lambda$0$0$1$0$0$0$4$0$0$0(((Long) obj).longValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            InvoicePreviewViewKt.InvoicePreviewView(invoicePreviewViewModel, pendoService, (Function1) objRememberedValue, composer, 384);
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit run$lambda$0$0$1$0$0$0$5(InvoicesViewController invoicesViewController, AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation(composer, "CN(backStackEntry)187@10584L41:InvoicesViewController.kt#xr3c4h");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(367595015, i, -1, "com.cccis.cccone.views.parts.invoicing.InvoicesViewController.run.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (InvoicesViewController.kt:184)");
        }
        RepairOrderPartsViewKt.RepairOrderPartsView(LinkableRepairOrderPartsModel.INSTANCE.fromJson(((NavigationRoutes.RepairOrderParts) NavBackStackEntryKt.toRoute(backStackEntry, Reflection.getOrCreateKotlinClass(NavigationRoutes.RepairOrderParts.class))).getModelJson()), invoicesViewController.getPendoService(), composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
