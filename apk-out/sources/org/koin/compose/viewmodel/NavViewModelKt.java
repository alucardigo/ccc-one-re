package org.koin.compose.viewmodel;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.FunctionKeyMeta;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.compose.KoinApplicationKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.viewmodel.CreationExtrasExtKt;
import org.koin.viewmodel.GetViewModelKt;

/* JADX INFO: compiled from: NavViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u001ak\u0010\u0000\u001a\u0002H\u0001\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0016\b\n\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0004\u0018\u0001`\u0010H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001a2\u0010\u0012\u001a\u0002H\u0013\"\n\b\u0000\u0010\u0013\u0018\u0001*\u00020\u0002*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0087\b¢\u0006\u0002\u0010\u0019\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u001a"}, d2 = {"koinNavViewModel", "T", "Landroidx/lifecycle/ViewModel;", "qualifier", "Lorg/koin/core/qualifier/Qualifier;", "viewModelStoreOwner", "Landroidx/lifecycle/ViewModelStoreOwner;", "key", "", "extras", "Landroidx/lifecycle/viewmodel/CreationExtras;", "scope", "Lorg/koin/core/scope/Scope;", "parameters", "Lkotlin/Function0;", "Lorg/koin/core/parameter/ParametersHolder;", "Lorg/koin/core/parameter/ParametersDefinition;", "(Lorg/koin/core/qualifier/Qualifier;Landroidx/lifecycle/ViewModelStoreOwner;Ljava/lang/String;Landroidx/lifecycle/viewmodel/CreationExtras;Lorg/koin/core/scope/Scope;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)Landroidx/lifecycle/ViewModel;", "sharedKoinViewModel", "VM", "Landroidx/navigation/NavBackStackEntry;", "navController", "Landroidx/navigation/NavController;", "navGraphRoute", "", "(Landroidx/navigation/NavBackStackEntry;Landroidx/navigation/NavController;Ljava/lang/Object;Landroidx/compose/runtime/Composer;II)Landroidx/lifecycle/ViewModel;", "koin-compose-viewmodel-navigation_release"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class NavViewModelKt {
    @FunctionKeyMeta(endOffset = 2569, key = -528326229, startOffset = 1988)
    @Deprecated(message = "koinNavViewModel is deprecated. Use koinViewModel instead with the same parameters.", replaceWith = @ReplaceWith(expression = "koinViewModel(qualifier, viewModelStoreOwner, key, extras, scope, parameters)", imports = {"org.koin.compose.viewmodel.koinViewModel"}))
    public static final /* synthetic */ <T extends ViewModel> T koinNavViewModel(Qualifier qualifier, ViewModelStoreOwner viewModelStoreOwner, String str, CreationExtras creationExtras, Scope scope, Function0<? extends ParametersHolder> function0, Composer composer, int i, int i2) {
        ComposerKt.sourceInformationMarkerStart(composer, -528326229, "CC(koinNavViewModel)N(qualifier,viewModelStoreOwner,key,extras,scope,parameters)58@2153L7,63@2355L18:NavViewModel.kt#7bazx");
        Qualifier qualifier2 = (i2 & 1) != 0 ? null : qualifier;
        if ((i2 & 2) != 0 && (viewModelStoreOwner = LocalViewModelStoreOwner.INSTANCE.getCurrent(composer, LocalViewModelStoreOwner.$stable)) == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
        }
        String str2 = (i2 & 4) != 0 ? null : str;
        if ((i2 & 8) != 0) {
            creationExtras = CreationExtrasExtKt.defaultExtras(viewModelStoreOwner);
        }
        CreationExtras creationExtras2 = creationExtras;
        if ((i2 & 16) != 0) {
            scope = KoinApplicationKt.currentKoinScope(composer, 0);
        }
        Scope scope2 = scope;
        Function0<? extends ParametersHolder> function1 = (i2 & 32) != 0 ? null : function0;
        Intrinsics.reifiedOperationMarker(4, "T");
        T t = (T) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ViewModel.class), viewModelStoreOwner.get$viewModelStore(), str2, creationExtras2, qualifier2, scope2, function1);
        ComposerKt.sourceInformationMarkerEnd(composer);
        return t;
    }

    @FunctionKeyMeta(endOffset = 3399, key = -1203713166, startOffset = 2859)
    public static final /* synthetic */ <VM extends ViewModel> VM sharedKoinViewModel(NavBackStackEntry navBackStackEntry, NavController navController, Object obj, Composer composer, int i, int i2) {
        Object route;
        NavBackStackEntry backStackEntry;
        VM vm;
        Intrinsics.checkNotNullParameter(navBackStackEntry, "<this>");
        Intrinsics.checkNotNullParameter(navController, "navController");
        composer.startReplaceGroup(-1203713166);
        ComposerKt.sourceInformation(composer, "CC(sharedKoinViewModel)N(navController,navGraphRoute)85@3117L206,92@3335L62:NavViewModel.kt#7bazx");
        if ((i2 & 2) != 0) {
            NavGraph parent = navBackStackEntry.getDestination().getParent();
            route = parent != null ? parent.getRoute() : null;
        } else {
            route = obj;
        }
        if (route != null) {
            composer.startReplaceGroup(-1422143715);
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerStart(composer, -1422141440, "CC(remember):NavViewModel.kt#9igjgp");
            boolean zChanged = composer.changed(navBackStackEntry);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                if (route instanceof String) {
                    backStackEntry = navController.getBackStackEntry((String) route);
                } else {
                    backStackEntry = navController.getBackStackEntry(route);
                }
                objRememberedValue = backStackEntry;
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            NavBackStackEntry navBackStackEntry2 = (NavBackStackEntry) objRememberedValue;
            ComposerKt.sourceInformationMarkerStart(composer, -924953623, "CC(koinViewModel)N(qualifier,viewModelStoreOwner,key,extras,scope,parameters)48@1587L7,51@1782L18:ViewModel.kt#7bazx");
            CreationExtras creationExtrasDefaultExtras = CreationExtrasExtKt.defaultExtras(navBackStackEntry2);
            Scope scopeCurrentKoinScope = KoinApplicationKt.currentKoinScope(composer, 0);
            Intrinsics.reifiedOperationMarker(4, "VM");
            vm = (VM) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ViewModel.class), navBackStackEntry2.get$viewModelStore(), null, creationExtrasDefaultExtras, null, scopeCurrentKoinScope, null);
            ComposerKt.sourceInformationMarkerEnd(composer);
        } else {
            composer.startReplaceGroup(-1136765866);
            ComposerKt.sourceInformation(composer, "84@3075L19");
            ComposerKt.sourceInformationMarkerStart(composer, -924953623, "CC(koinViewModel)N(qualifier,viewModelStoreOwner,key,extras,scope,parameters)48@1587L7,51@1782L18:ViewModel.kt#7bazx");
            ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composer, LocalViewModelStoreOwner.$stable);
            if (current == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
            }
            CreationExtras creationExtrasDefaultExtras2 = CreationExtrasExtKt.defaultExtras(current);
            Scope scopeCurrentKoinScope2 = KoinApplicationKt.currentKoinScope(composer, 0);
            Intrinsics.reifiedOperationMarker(4, "VM");
            vm = (VM) GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(ViewModel.class), current.get$viewModelStore(), null, creationExtrasDefaultExtras2, null, scopeCurrentKoinScope2, null);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endReplaceGroup();
        }
        composer.endReplaceGroup();
        return vm;
    }
}
