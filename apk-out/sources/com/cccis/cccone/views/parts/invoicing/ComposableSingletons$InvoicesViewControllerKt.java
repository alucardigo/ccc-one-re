package com.cccis.cccone.views.parts.invoicing;

import androidx.compose.animation.AnimatedContentScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavBackStackEntryKt;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchModel;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewModel;
import com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewKt;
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

/* JADX INFO: compiled from: InvoicesViewController.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComposableSingletons$InvoicesViewControllerKt {
    public static final ComposableSingletons$InvoicesViewControllerKt INSTANCE = new ComposableSingletons$InvoicesViewControllerKt();

    /* JADX INFO: renamed from: lambda$-535620824, reason: not valid java name */
    private static Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> f157lambda$535620824 = ComposableLambdaKt.composableLambdaInstance(-535620824, false, new Function4() { // from class: com.cccis.cccone.views.parts.invoicing.ComposableSingletons$InvoicesViewControllerKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return ComposableSingletons$InvoicesViewControllerKt.lambda__535620824$lambda$0((AnimatedContentScope) obj, (NavBackStackEntry) obj2, (Composer) obj3, ((Integer) obj4).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-535620824$androidApp, reason: not valid java name */
    public final Function4<AnimatedContentScope, NavBackStackEntry, Composer, Integer, Unit> m11195getLambda$535620824$androidApp() {
        return f157lambda$535620824;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ParametersHolder lambda__535620824$lambda$0$0$0(NavigationRoutes.VendorSearch vendorSearch) {
        return ParametersHolderKt.parametersOf(VendorSearchModel.INSTANCE.fromJson(vendorSearch.getModelJson()));
    }

    static final Unit lambda__535620824$lambda$0(AnimatedContentScope composable, NavBackStackEntry backStackEntry, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(composable, "$this$composable");
        Intrinsics.checkNotNullParameter(backStackEntry, "backStackEntry");
        ComposerKt.sourceInformation(composer, "CN(backStackEntry)176@10031L129,176@10017L143,180@10194L27:InvoicesViewController.kt#xr3c4h");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-535620824, i, -1, "com.cccis.cccone.views.parts.invoicing.ComposableSingletons$InvoicesViewControllerKt.lambda$-535620824.<anonymous> (InvoicesViewController.kt:173)");
        }
        final NavigationRoutes.VendorSearch vendorSearch = (NavigationRoutes.VendorSearch) NavBackStackEntryKt.toRoute(backStackEntry, Reflection.getOrCreateKotlinClass(NavigationRoutes.VendorSearch.class));
        ComposerKt.sourceInformationMarkerStart(composer, 664471529, "CC(remember):InvoicesViewController.kt#9igjgp");
        boolean zChanged = composer.changed(vendorSearch);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.parts.invoicing.ComposableSingletons$InvoicesViewControllerKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ComposableSingletons$InvoicesViewControllerKt.lambda__535620824$lambda$0$0$0(vendorSearch);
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
        ViewModel viewModelResolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(VendorSearchViewModel.class), current.get$viewModelStore(), null, CreationExtrasExtKt.defaultExtras(current), null, KoinApplicationKt.currentKoinScope(composer, 0), function0);
        ComposerKt.sourceInformationMarkerEnd(composer);
        VendorSearchViewKt.VendorSearchView((VendorSearchViewModel) viewModelResolveViewModel, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
