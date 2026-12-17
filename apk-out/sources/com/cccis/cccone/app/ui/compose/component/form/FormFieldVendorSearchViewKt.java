package com.cccis.cccone.app.ui.compose.component.form;

import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.livedata.LiveDataAdapterKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.SavedStateHandle;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavHostController;
import androidx.navigation.NavOptions;
import androidx.navigation.Navigator;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.rfmobilex.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewModel;
import com.cccis.cccone.views.parts.invoicing.NavigationRoutes;
import com.cccis.cccone.views.parts.invoicing.invoiceDetail.vendorSearch.VendorSearchViewKt;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.cccone.xrfmobile.common.vendor.VendorModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.framework.ui.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: FormFieldVendorSearchView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001aI\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00010\u000bH\u0007¢\u0006\u0002\u0010\f¨\u0006\r²\u0006\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\u000fX\u008a\u0084\u0002"}, d2 = {"FormFieldVendorSearchView", "", "T", "modifier", "Landroidx/compose/ui/Modifier;", "vendorSearchViewModel", "Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchViewModel;", "viewModel", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "Lcom/cccis/cccone/xrfmobile/common/vendor/VendorModel;", "onValueChanged", "Lkotlin/Function1;", "(Landroidx/compose/ui/Modifier;Lcom/cccis/cccone/rfmobilex/parts/invoicing/invoiceDetail/vendorSearch/VendorSearchViewModel;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "androidApp", "model", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FormFieldVendorSearchViewKt {
    static final Unit FormFieldVendorSearchView$lambda$5(Modifier modifier, VendorSearchViewModel vendorSearchViewModel, FormFieldPropertyViewModel formFieldPropertyViewModel, Function1 function1, int i, int i2, Composer composer, int i3) {
        FormFieldVendorSearchView(modifier, vendorSearchViewModel, formFieldPropertyViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final <T> void FormFieldVendorSearchView(Modifier modifier, final VendorSearchViewModel vendorSearchViewModel, final FormFieldPropertyViewModel<VendorModel> viewModel, final Function1<? super VendorModel, Unit> onValueChanged, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        State stateObserveAsState;
        long warningOrange;
        SavedStateHandle savedStateHandle;
        Intrinsics.checkNotNullParameter(vendorSearchViewModel, "vendorSearchViewModel");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onValueChanged, "onValueChanged");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1195851654);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FormFieldVendorSearchView)N(modifier,vendorSearchViewModel,viewModel,onValueChanged)35@1691L7,36@1732L16,44@1997L128,44@1962L163,62@2616L662,81@3300L315,89@3634L149,50@2131L1658:FormFieldVendorSearchView.kt#4no5a7");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(vendorSearchViewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(viewModel) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onValueChanged) ? 2048 : 1024;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1195851654, i3, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldVendorSearchView (FormFieldVendorSearchView.kt:34)");
            }
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume;
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            NavBackStackEntry currentBackStackEntry = navHostController.getCurrentBackStackEntry();
            MutableLiveData<T> liveData = (currentBackStackEntry == null || (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) == null) ? null : savedStateHandle.getLiveData(VendorSearchViewKt.SelectedVendorSavedStateKey);
            if (liveData == null) {
                composerStartRestartGroup.startReplaceGroup(1137600439);
                composerStartRestartGroup.endReplaceGroup();
                stateObserveAsState = null;
            } else {
                composerStartRestartGroup.startReplaceGroup(1837812106);
                ComposerKt.sourceInformation(composerStartRestartGroup, "42@1933L16");
                stateObserveAsState = LiveDataAdapterKt.observeAsState(liveData, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            String str = stateObserveAsState != null ? (String) stateObserveAsState.getValue() : null;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1837814266, "CC(remember):FormFieldVendorSearchView.kt#9igjgp");
            boolean zChanged = ((i3 & 7168) == 2048) | composerStartRestartGroup.changed(str);
            FormFieldVendorSearchViewKt$FormFieldVendorSearchView$1$1 formFieldVendorSearchViewKt$FormFieldVendorSearchView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || formFieldVendorSearchViewKt$FormFieldVendorSearchView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                formFieldVendorSearchViewKt$FormFieldVendorSearchView$1$1RememberedValue = new FormFieldVendorSearchViewKt$FormFieldVendorSearchView$1$1(str, onValueChanged, null);
                composerStartRestartGroup.updateRememberedValue(formFieldVendorSearchViewKt$FormFieldVendorSearchView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(str, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldVendorSearchViewKt$FormFieldVendorSearchView$1$1RememberedValue, composerStartRestartGroup, 0);
            String label = FormFieldVendorSearchView$lambda$0(stateCollectAsState).getLabel();
            boolean zIsEnabled = FormFieldVendorSearchView$lambda$0(stateCollectAsState).isEnabled();
            boolean zIsReadOnly = FormFieldVendorSearchView$lambda$0(stateCollectAsState).isReadOnly();
            boolean zIsFocused = FormFieldVendorSearchView$lambda$0(stateCollectAsState).isFocused();
            boolean hasRequiredFieldError = FormFieldVendorSearchView$lambda$0(stateCollectAsState).getHasRequiredFieldError();
            FormFieldValidationError validationError = FormFieldVendorSearchView$lambda$0(stateCollectAsState).getValidationError();
            String message = validationError != null ? validationError.getMessage() : null;
            if (FormFieldVendorSearchView$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                warningOrange = Color.INSTANCE.m6621getRed0d7_KjU();
            } else {
                warningOrange = FormFieldVendorSearchView$lambda$0(stateCollectAsState).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1258616521, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldVendorSearchViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FormFieldVendorSearchViewKt.FormFieldVendorSearchView$lambda$2(stateCollectAsState, (Dp) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1579566292, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldVendorSearchViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldVendorSearchViewKt.FormFieldVendorSearchView$lambda$3(stateCollectAsState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1837866671, "CC(remember):FormFieldVendorSearchView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(vendorSearchViewModel) | composerStartRestartGroup.changedInstance(navHostController);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldVendorSearchViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FormFieldVendorSearchViewKt.FormFieldVendorSearchView$lambda$4$0(vendorSearchViewModel, navHostController);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(companion, 0.0f, null, label, null, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, warningOrange, 0L, null, null, false, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, (Function0) objRememberedValue, composer2, i3 & 14, 14155776, 61494);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = companion;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldVendorSearchViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldVendorSearchViewKt.FormFieldVendorSearchView$lambda$5(modifier3, vendorSearchViewModel, viewModel, onValueChanged, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit FormFieldVendorSearchView$lambda$2(State state, Dp dp, Composer composer, int i) {
        long jM6586copywmQWz5c$default;
        ComposerKt.sourceInformation(composer, "CN(it:c#ui.unit.Dp):FormFieldVendorSearchView.kt#4no5a7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1258616521, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldVendorSearchView.<anonymous> (FormFieldVendorSearchView.kt:63)");
            }
            if (FormFieldVendorSearchView$lambda$0(state).getDisplay().length() > 0) {
                composer.startReplaceGroup(380352442);
                ComposerKt.sourceInformation(composer, "64@2680L191");
                TextKt.m4297TextNvy7gAk(FormFieldVendorSearchView$lambda$0(state).getDisplay(), null, Color.m6586copywmQWz5c$default(ColorKt.getPrimaryText(), FormFieldVendorSearchView$lambda$0(state).isEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24576, 0, 262122);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(380584384);
                ComposerKt.sourceInformation(composer, "70@2909L345");
                String placeholder = FormFieldVendorSearchView$lambda$0(state).getPlaceholder();
                if (placeholder == null) {
                    placeholder = "";
                }
                long sp = TextUnitKt.getSp(15);
                if (FormFieldVendorSearchView$lambda$0(state).isFocused()) {
                    jM6586copywmQWz5c$default = ColorsKt.getPrimaryBlue();
                } else {
                    jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(ColorKt.getLightGrey(), FormFieldVendorSearchView$lambda$0(state).isEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
                }
                TextKt.m4297TextNvy7gAk(placeholder, null, jM6586copywmQWz5c$default, null, sp, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24576, 0, 262122);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit FormFieldVendorSearchView$lambda$3(State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C83@3347L65,82@3314L291:FormFieldVendorSearchView.kt#4no5a7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1579566292, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldVendorSearchView.<anonymous> (FormFieldVendorSearchView.kt:82)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_search, composer, 0), (String) null, SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(14.0f)), (Alignment) null, (ContentScale) null, (!FormFieldVendorSearchView$lambda$0(state).isEnabled() || FormFieldVendorSearchView$lambda$0(state).isReadOnly()) ? 0.5f : 1.0f, (ColorFilter) null, composer, Painter.$stable | 432, 88);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldVendorSearchView$lambda$4$0(VendorSearchViewModel vendorSearchViewModel, NavHostController navHostController) {
        NavController.navigate$default(navHostController, new NavigationRoutes.VendorSearch(vendorSearchViewModel.getModel().getValue().toJson()), (NavOptions) null, (Navigator.Extras) null, 6, (Object) null);
        return Unit.INSTANCE;
    }

    private static final FormFieldProperty<VendorModel> FormFieldVendorSearchView$lambda$0(State<FormFieldProperty<VendorModel>> state) {
        return state.getValue();
    }
}
