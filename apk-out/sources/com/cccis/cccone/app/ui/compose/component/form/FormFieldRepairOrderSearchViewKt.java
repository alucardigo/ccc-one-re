package com.cccis.cccone.app.ui.compose.component.form;

import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.views.common.roSearch.RoSearchActivityContract;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.common.repairOrder.RepairOrderDetails;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.framework.ui.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: FormFieldRepairOrderSearchView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\u001aA\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\u00010\tH\u0007¢\u0006\u0002\u0010\n\u001a\r\u0010\u000b\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\f¨\u0006\r²\u0006\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u000fX\u008a\u0084\u0002"}, d2 = {"FormFieldRepairOrderSearchView", "", "T", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "Lcom/cccis/cccone/xrfmobile/common/repairOrder/RepairOrderDetails;", "onValueChanged", "Lkotlin/Function1;", "(Landroidx/compose/ui/Modifier;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "Preview_FormFieldMissingRO", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "property", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FormFieldRepairOrderSearchViewKt {
    static final Unit FormFieldRepairOrderSearchView$lambda$5(Modifier modifier, FormFieldPropertyViewModel formFieldPropertyViewModel, Function1 function1, int i, int i2, Composer composer, int i3) {
        FormFieldRepairOrderSearchView(modifier, formFieldPropertyViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Preview_FormFieldMissingRO$lambda$0(int i, Composer composer, int i2) {
        Preview_FormFieldMissingRO(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final <T> void FormFieldRepairOrderSearchView(Modifier modifier, final FormFieldPropertyViewModel<RepairOrderDetails> viewModel, final Function1<? super RepairOrderDetails, Unit> onValueChanged, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Composer composer2;
        final Modifier modifier3;
        long warningOrange;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onValueChanged, "onValueChanged");
        Composer composerStartRestartGroup = composer.startRestartGroup(230957280);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FormFieldRepairOrderSearchView)N(modifier,viewModel,onValueChanged)37@1661L16,39@1786L47,39@1713L120,55@2348L707,74@3077L321,82@3417L73,43@1839L1657:FormFieldRepairOrderSearchView.kt#4no5a7");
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
            i3 |= composerStartRestartGroup.changedInstance(viewModel) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onValueChanged) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(230957280, i3, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldRepairOrderSearchView (FormFieldRepairOrderSearchView.kt:36)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            RoSearchActivityContract roSearchActivityContract = new RoSearchActivityContract();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1388341969, "CC(remember):FormFieldRepairOrderSearchView.kt#9igjgp");
            boolean z = (i3 & 896) == 256;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldRepairOrderSearchViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FormFieldRepairOrderSearchViewKt.FormFieldRepairOrderSearchView$lambda$1$0(onValueChanged, (RepairOrderDetails) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(roSearchActivityContract, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            String label = FormFieldRepairOrderSearchView$lambda$0(stateCollectAsState).getLabel();
            boolean zIsEnabled = FormFieldRepairOrderSearchView$lambda$0(stateCollectAsState).isEnabled();
            boolean zIsReadOnly = FormFieldRepairOrderSearchView$lambda$0(stateCollectAsState).isReadOnly();
            boolean zIsFocused = FormFieldRepairOrderSearchView$lambda$0(stateCollectAsState).isFocused();
            boolean hasRequiredFieldError = FormFieldRepairOrderSearchView$lambda$0(stateCollectAsState).getHasRequiredFieldError();
            FormFieldValidationError validationError = FormFieldRepairOrderSearchView$lambda$0(stateCollectAsState).getValidationError();
            String message = validationError != null ? validationError.getMessage() : null;
            if (FormFieldRepairOrderSearchView$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                warningOrange = Color.INSTANCE.m6621getRed0d7_KjU();
            } else {
                warningOrange = FormFieldRepairOrderSearchView$lambda$0(stateCollectAsState).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1536420433, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldRepairOrderSearchViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FormFieldRepairOrderSearchViewKt.FormFieldRepairOrderSearchView$lambda$2(stateCollectAsState, (Dp) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-421405638, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldRepairOrderSearchViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldRepairOrderSearchViewKt.FormFieldRepairOrderSearchView$lambda$3(stateCollectAsState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1388289751, "CC(remember):FormFieldRepairOrderSearchView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult) | composerStartRestartGroup.changed(stateCollectAsState);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldRepairOrderSearchViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FormFieldRepairOrderSearchViewKt.FormFieldRepairOrderSearchView$lambda$4$0(managedActivityResultLauncherRememberLauncherForActivityResult, stateCollectAsState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(companion, 0.0f, null, label, null, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, warningOrange, 0L, null, null, false, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, (Function0) objRememberedValue2, composer2, i3 & 14, 14155776, 61494);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = companion;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldRepairOrderSearchViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldRepairOrderSearchViewKt.FormFieldRepairOrderSearchView$lambda$5(modifier3, viewModel, onValueChanged, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldRepairOrderSearchView$lambda$1$0(Function1 function1, RepairOrderDetails repairOrderDetails) {
        if (repairOrderDetails != null) {
            function1.invoke(repairOrderDetails);
        }
        return Unit.INSTANCE;
    }

    static final Unit FormFieldRepairOrderSearchView$lambda$2(State state, Dp dp, Composer composer, int i) {
        long jM6586copywmQWz5c$default;
        String roNumber;
        ComposerKt.sourceInformation(composer, "CN(it:c#ui.unit.Dp):FormFieldRepairOrderSearchView.kt#4no5a7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1536420433, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldRepairOrderSearchView.<anonymous> (FormFieldRepairOrderSearchView.kt:56)");
            }
            RepairOrderDetails value = FormFieldRepairOrderSearchView$lambda$0(state).getValue();
            if (value != null && (roNumber = value.getRoNumber()) != null && (!StringsKt.isBlank(roNumber))) {
                composer.startReplaceGroup(-34556284);
                ComposerKt.sourceInformation(composer, "57@2432L207");
                RepairOrderDetails value2 = FormFieldRepairOrderSearchView$lambda$0(state).getValue();
                String roNumber2 = value2 != null ? value2.getRoNumber() : null;
                Intrinsics.checkNotNull(roNumber2);
                TextKt.m4297TextNvy7gAk(roNumber2, null, Color.m6586copywmQWz5c$default(ColorKt.getPrimaryText(), FormFieldRepairOrderSearchView$lambda$0(state).isEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24576, 0, 262122);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-34308687);
                ComposerKt.sourceInformation(composer, "63@2677L354");
                String placeholder = FormFieldRepairOrderSearchView$lambda$0(state).getPlaceholder();
                if (placeholder == null) {
                    placeholder = "";
                }
                long sp = TextUnitKt.getSp(15);
                if (FormFieldRepairOrderSearchView$lambda$0(state).isFocused()) {
                    jM6586copywmQWz5c$default = ColorsKt.getPrimaryBlue();
                } else {
                    jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(ColorKt.getLightGrey(), FormFieldRepairOrderSearchView$lambda$0(state).isEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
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

    static final Unit FormFieldRepairOrderSearchView$lambda$3(State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C76@3124L65,75@3091L297:FormFieldRepairOrderSearchView.kt#4no5a7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-421405638, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldRepairOrderSearchView.<anonymous> (FormFieldRepairOrderSearchView.kt:75)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_search, composer, 0), (String) null, SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(14.0f)), (Alignment) null, (ContentScale) null, (!FormFieldRepairOrderSearchView$lambda$0(state).isEnabled() || FormFieldRepairOrderSearchView$lambda$0(state).isReadOnly()) ? 0.5f : 1.0f, (ColorFilter) null, composer, Painter.$stable | 432, 88);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldRepairOrderSearchView$lambda$4$0(ManagedActivityResultLauncher managedActivityResultLauncher, State state) {
        RepairOrderDetails value = FormFieldRepairOrderSearchView$lambda$0(state).getValue();
        managedActivityResultLauncher.launch(value != null ? value.getRoNumber() : null);
        return Unit.INSTANCE;
    }

    public static final void Preview_FormFieldMissingRO(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-620301053);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Preview_FormFieldMissingRO)91@3583L765:FormFieldRepairOrderSearchView.kt#4no5a7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-620301053, i, -1, "com.cccis.cccone.app.ui.compose.component.form.Preview_FormFieldMissingRO (FormFieldRepairOrderSearchView.kt:90)");
            }
            SurfaceKt.m4154SurfaceT9BRK9s(PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(10.0f)), null, 0L, 0L, 0.0f, 0.0f, null, ComposableSingletons$FormFieldRepairOrderSearchViewKt.INSTANCE.getLambda$855593160$androidApp(), composerStartRestartGroup, 12582918, 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldRepairOrderSearchViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldRepairOrderSearchViewKt.Preview_FormFieldMissingRO$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final FormFieldProperty<RepairOrderDetails> FormFieldRepairOrderSearchView$lambda$0(State<FormFieldProperty<RepairOrderDetails>> state) {
        return state.getValue();
    }
}
