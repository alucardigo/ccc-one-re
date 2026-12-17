package com.cccis.cccone.views.workFile.areas.tlValuation.detail;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextFieldDefaults;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.NavHostController;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.ComposeRememberingKt;
import com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt;
import com.cccis.cccone.app.ui.compose.component.CCCTextFieldKt;
import com.cccis.cccone.app.ui.compose.component.TextBoxLabelPosition;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldNumericTextFieldViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldToggleSwitchViewKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.inputFilter.CCCDecimalNumberFormatter;
import com.cccis.cccone.app.ui.inputFilter.EmojiInputFilter;
import com.cccis.cccone.app.ui.inputFilter.ITextInputFilter;
import com.cccis.cccone.app.ui.inputFilter.InvalidCharacterInputFilter;
import com.cccis.cccone.app.ui.inputFilter.MaxLengthInputFilter;
import com.cccis.cccone.app.ui.inputFilter.NumericRangeInputFilter;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossCalculationTaxType;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TotalLossIdResponse;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.detail.TLValuationDetailViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.NumericFormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.NumericFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.PickerItem;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.ToggleSwitchFormFieldPropertyViewModel;
import com.cccis.framework.ui.android.ApplicationDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: TLValuationDetailView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u0084\u0002"}, d2 = {"TLValuationDetailView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailViewModel;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailViewModel;Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/detail/TLValuationDetailModel;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationDetailViewKt {
    static final Unit TLValuationDetailView$lambda$9(TLValuationDetailViewModel tLValuationDetailViewModel, int i, Composer composer, int i2) {
        TLValuationDetailView(tLValuationDetailViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TLValuationDetailView(TLValuationDetailViewModel tLValuationDetailViewModel, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final TLValuationDetailViewModel viewModel = tLValuationDetailViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2104750240);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TLValuationDetailView)N(viewModel)67@3461L7,68@3504L7,69@3543L7,70@3592L7,71@3633L16,72@3673L34,75@3758L137,75@3739L156,83@3952L227,83@3933L246,91@4208L145,183@7467L396,183@7446L417,199@7939L174,206@8170L1053,235@9230L5765,197@7869L7126:TLValuationDetailView.kt#sdbjwi");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            Composer composer3 = composerStartRestartGroup;
            composer3.skipToGroupEnd();
            composer2 = composer3;
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2104750240, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailView (TLValuationDetailView.kt:66)");
            }
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume;
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localAppDialog);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ApplicationDialog applicationDialog = (ApplicationDialog) objConsume2;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume3;
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FocusManager focusManager = (FocusManager) objConsume4;
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 264626306, "CC(remember):TLValuationDetailView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 264629129, "CC(remember):TLValuationDetailView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationDetailViewKt.TLValuationDetailView$lambda$2$0(context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final LoadingViewController loadingViewController = (LoadingViewController) ComposeRememberingKt.rememberDisposable((Function0) objRememberedValue2, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 264635427, "CC(remember):TLValuationDetailView.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationDetailViewKt.TLValuationDetailView$lambda$3$0(context);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final LoadingViewController loadingViewController2 = (LoadingViewController) ComposeRememberingKt.rememberDisposable((Function0) objRememberedValue3, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 264643537, "CC(remember):TLValuationDetailView.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            Object obj = objRememberedValue4;
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                CCCDecimalNumberFormatter cCCDecimalNumberFormatter = new CCCDecimalNumberFormatter(0, 0, 3, null);
                cCCDecimalNumberFormatter.setMaximumIntegerDigits(2);
                cCCDecimalNumberFormatter.setMaximumFractionDigits(4);
                composerStartRestartGroup.updateRememberedValue(cCCDecimalNumberFormatter);
                obj = cCCDecimalNumberFormatter;
            }
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = (CCCDecimalNumberFormatter) obj;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 264748076, "CC(remember):TLValuationDetailView.kt#9igjgp");
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(applicationDialog);
            TLValuationDetailViewKt$TLValuationDetailView$1$1 tLValuationDetailViewKt$TLValuationDetailView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || tLValuationDetailViewKt$TLValuationDetailView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                tLValuationDetailViewKt$TLValuationDetailView$1$1RememberedValue = new TLValuationDetailViewKt$TLValuationDetailView$1$1(viewModel, applicationDialog, null);
                composerStartRestartGroup.updateRememberedValue(tLValuationDetailViewKt$TLValuationDetailView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(unit, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) tLValuationDetailViewKt$TLValuationDetailView$1$1RememberedValue, composerStartRestartGroup, 6);
            Modifier.Companion companion = Modifier.INSTANCE;
            Unit unit2 = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 264762958, "CC(remember):TLValuationDetailView.kt#9igjgp");
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager);
            TLValuationDetailViewKt$TLValuationDetailView$2$1 tLValuationDetailViewKt$TLValuationDetailView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || tLValuationDetailViewKt$TLValuationDetailView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                tLValuationDetailViewKt$TLValuationDetailView$2$1RememberedValue = new TLValuationDetailViewKt$TLValuationDetailView$2$1(context, focusManager);
                composerStartRestartGroup.updateRememberedValue(tLValuationDetailViewKt$TLValuationDetailView$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, unit2, (PointerInputEventHandler) tLValuationDetailViewKt$TLValuationDetailView$2$1RememberedValue);
            long jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1050584036, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return TLValuationDetailViewKt.TLValuationDetailView$lambda$7(viewModel, navHostController, applicationDialog, loadingViewController2, context, mutableState, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            viewModel = tLValuationDetailViewModel;
            Composer composer4 = composerStartRestartGroup;
            ScaffoldKt.m3990ScaffoldTvnljyQ(modifierPointerInput, composableLambdaRememberComposableLambda, null, null, null, 0, jM6624getWhite0d7_KjU, 0L, null, ComposableLambdaKt.rememberComposableLambda(-774718607, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return TLValuationDetailViewKt.TLValuationDetailView$lambda$8(viewModel, applicationDialog, stateCollectAsState, loadingViewController, cCCDecimalNumberFormatter2, (PaddingValues) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54), composer4, 806879280, 444);
            composer2 = composer4;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
                composer2 = composer4;
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return TLValuationDetailViewKt.TLValuationDetailView$lambda$9(viewModel, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoadingViewController TLValuationDetailView$lambda$2$0(Context context) {
        LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return companion.create((Activity) context, "Please wait...");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoadingViewController TLValuationDetailView$lambda$3$0(Context context) {
        LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return LoadingViewController.Companion.create$default(companion, (Activity) context, TLValuationRequestViewModel.INSTANCE.getSavePromptTitle(), TLValuationRequestViewModel.INSTANCE.getSavePromptMessage(), false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TLValuationDetailView$onSave(TLValuationDetailViewModel tLValuationDetailViewModel, LoadingViewController loadingViewController, MutableState<Boolean> mutableState, NavHostController navHostController, Context context, ApplicationDialog applicationDialog) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationDetailViewModel), null, null, new TLValuationDetailViewKt$TLValuationDetailView$onSave$1(tLValuationDetailViewModel, loadingViewController, mutableState, navHostController, context, applicationDialog, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationDetailView$lambda$7$0$0(TLValuationDetailViewModel tLValuationDetailViewModel, MutableState mutableState, NavHostController navHostController, ApplicationDialog applicationDialog, LoadingViewController loadingViewController, Context context) {
        if (!tLValuationDetailViewModel.isDirty()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationDetailViewModel), null, null, new TLValuationDetailViewKt$TLValuationDetailView$3$1$1$1(tLValuationDetailViewModel, mutableState, navHostController, applicationDialog, null), 3, null);
        } else {
            TLValuationDetailView$onSave(tLValuationDetailViewModel, loadingViewController, mutableState, navHostController, context, applicationDialog);
        }
        return Unit.INSTANCE;
    }

    static final Unit TLValuationDetailView$lambda$8(final TLValuationDetailViewModel tLValuationDetailViewModel, final ApplicationDialog applicationDialog, final State state, final LoadingViewController loadingViewController, final CCCDecimalNumberFormatter cCCDecimalNumberFormatter, PaddingValues padding, Composer composer, int i) {
        int i2;
        int i3;
        MutableState mutableState;
        int i4;
        final VisualTransformation visualTransformation;
        FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1 formFieldTextFieldViewKt$FormFieldTextFieldView$2$1;
        long warningOrange;
        int i5;
        String str;
        String message;
        final String str2;
        State state2;
        long warningOrange2;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)237@9252L5737:TLValuationDetailView.kt#sdbjwi");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-774718607, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailView.<anonymous> (TLValuationDetailView.kt:237)");
            }
            Modifier modifierImePadding = WindowInsetsPadding_androidKt.imePadding(Modifier.INSTANCE);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierImePadding);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 726496033, "C243@9581L21,238@9304L5675:TLValuationDetailView.kt#sdbjwi");
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(30.0f));
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(PaddingKt.m2047paddingqDBjuR0(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(Dp.m9424constructorimpl(25.0f) + padding.getTop()), Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(25.0f)), 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 85494661, "C247@9752L371,255@10162L1298,245@9636L1842,289@11757L60,285@11496L339,313@12695L1024,339@13898L48,336@13737L227,345@14146L51,342@13982L233:TLValuationDetailView.kt#sdbjwi");
            DropDownFormFieldPropertyViewModel<TotalLossIdResponse> valuationUserId = tLValuationDetailViewModel.getValuationUserId();
            ComposerKt.sourceInformationMarkerStart(composer, 1942419296, "CC(remember):TLValuationDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(tLValuationDetailViewModel) | composer.changedInstance(applicationDialog) | composer.changed(state);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationDetailViewKt.TLValuationDetailView$lambda$8$0$0$0$0(tLValuationDetailViewModel, applicationDialog, state);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function0 function0 = (Function0) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1942433343, "CC(remember):TLValuationDetailView.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(tLValuationDetailViewModel) | composer.changedInstance(loadingViewController) | composer.changedInstance(applicationDialog);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TLValuationDetailViewKt.TLValuationDetailView$lambda$8$0$0$1$0(tLValuationDetailViewModel, loadingViewController, applicationDialog, (PickerItem) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldDropDownViewKt.m10733FormFieldDropDownViewyqfXm3s(null, valuationUserId, null, null, function0, false, false, 0, 0.0f, (Function1) objRememberedValue2, composer, 0, 493);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            final FormFieldPropertyViewModel<String> zipWhereGaraged = tLValuationDetailViewModel.getZipWhereGaraged();
            final KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9085getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            ComposerKt.sourceInformationMarkerStart(composer, 1942483145, "CC(remember):TLValuationDetailView.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(tLValuationDetailViewModel);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TLValuationDetailViewKt.TLValuationDetailView$lambda$8$0$0$2$0(tLValuationDetailViewModel, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            final Function1 function1 = (Function1) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            final float fM9424constructorimpl = Dp.m9424constructorimpl(38.0f);
            final int iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition = TextBoxLabelPosition.Top;
            long sp = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue4);
            }
            final FocusRequester focusRequester = (FocusRequester) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final State stateCollectAsState = SnapshotStateKt.collectAsState(zipWhereGaraged.getModel(), null, composer, 0, 1);
            final String strFormFieldText = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager = (FocusManager) objConsume;
            final long jFormFieldInitialSelection = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), strFormFieldText);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue5 = composer.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                i3 = 2;
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText, strFormFieldText.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue5);
            } else {
                i3 = 2;
            }
            MutableState mutableState2 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue6 = composer.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i3, null);
                composer.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final boolean z = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue7 = composer.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i3, null);
                composer.updateRememberedValue(objRememberedValue7);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState4));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1 formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue = composer.rememberedValue();
            if (formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue = new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState4, null);
                composer.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            boolean zChanged = composer.changed(strFormFieldText) | composer.changed(stateCollectAsState) | composer.changedInstance(focusManager) | composer.changedInstance(zipWhereGaraged) | composer.changed((Object) null);
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChanged || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState2;
                i4 = 0;
                visualTransformation = null;
                formFieldTextFieldViewKt$FormFieldTextFieldView$2$1 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(strFormFieldText, focusManager, zipWhereGaraged, null, stateCollectAsState, mutableState, null);
                composer.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1);
            } else {
                visualTransformation = null;
                mutableState = mutableState2;
                i4 = 0;
                formFieldTextFieldViewKt$FormFieldTextFieldView$2$1 = objRememberedValue8;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1, composer, i4);
            String label = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getLabel();
            boolean zIsEnabled = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isEnabled();
            boolean zIsReadOnly = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isReadOnly();
            boolean zIsFocused = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isFocused();
            boolean hasRequiredFieldError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasRequiredFieldError();
            FormFieldValidationError validationError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getValidationError();
            String message2 = validationError != null ? validationError.getMessage() : null;
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasRequiredFieldError()) {
                warningOrange = ColorKt.getRed();
            } else {
                warningOrange = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            final boolean z2 = false;
            final Color color = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = null;
            final Function2 function2 = null;
            final Function2 function3 = null;
            final MutableState mutableState5 = mutableState;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierFillMaxWidth$default, fM9424constructorimpl, null, label, textBoxLabelPosition, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message2, warningOrange, sp, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$TLValuationDetailView$lambda$8$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11408invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11408invoke8Feqmps(float f, Composer composer2, int i6) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel;
                    KeyboardOptions keyboardOptions2;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i6 & 17) != 16, i6 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i6, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl;
                    FocusRequester focusRequester2 = focusRequester;
                    FormFieldPropertyViewModel formFieldPropertyViewModel2 = zipWhereGaraged;
                    final String str3 = strFormFieldText;
                    final long j = jFormFieldInitialSelection;
                    final boolean z3 = z;
                    boolean z4 = z2;
                    Color color2 = color;
                    int i7 = iM9282getStarte0LSkKk;
                    KeyboardOptions keyboardOptions3 = keyboardOptions;
                    final VisualTransformation visualTransformation2 = visualTransformation;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                    final State state3 = stateCollectAsState;
                    final Function2 function4 = function2;
                    final Function1 function5 = function1;
                    Function2 function6 = function3;
                    final MutableState mutableState6 = mutableState3;
                    final MutableState mutableState7 = mutableState5;
                    final MutableState mutableState8 = mutableState4;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor3);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester2);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance4 = composer2.changedInstance(formFieldPropertyViewModel2) | composer2.changed(str3) | composer2.changed(j) | composer2.changed(z3);
                    Object objRememberedValue9 = composer2.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel = formFieldPropertyViewModel2;
                        objRememberedValue9 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$TLValuationDetailView$lambda$8$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState6)) {
                                    MutableState mutableState9 = mutableState7;
                                    mutableState9.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState9), str3, j, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState8, z3);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState8, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState6, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue9);
                    } else {
                        formFieldPropertyViewModel = formFieldPropertyViewModel2;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue9);
                    boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isEnabled();
                    boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError2 = z4 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getHasRequiredFieldError();
                    boolean z5 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isMultiLine();
                    boolean z6 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isReadOnly() || color2 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color2.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i7, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions3 == null) {
                        keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions2 = keyboardOptions3;
                    }
                    VisualTransformation none = visualTransformation2 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation2;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel3 = formFieldPropertyViewModel;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isReadOnly() || color2 == null) ? ColorKt.getLightText() : color2.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance5 = composer2.changedInstance(cCCDecimalNumberFormatter3) | composer2.changed(state3) | composer2.changed(function4) | composer2.changed(function5) | composer2.changedInstance(formFieldPropertyViewModel3) | composer2.changed(visualTransformation2);
                    Object objRememberedValue10 = composer2.rememberedValue();
                    if (zChangedInstance5 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$TLValuationDetailView$lambda$8$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str4;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState8) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState7).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState8, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter4 = cCCDecimalNumberFormatter3;
                                String str5 = (cCCDecimalNumberFormatter4 == null || (str4 = cCCDecimalNumberFormatter4.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getDisplay())) == null) ? text : str4;
                                MutableState mutableState9 = mutableState7;
                                if (!Intrinsics.areEqual(str5, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str5);
                                }
                                mutableState9.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function7 = function4;
                                String str6 = null;
                                if (function7 == null) {
                                    Function1 function8 = function5;
                                    if (function8 != null) {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default = StringsKt.replace$default(str5, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str6 = (String) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str6 = (String) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str6 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str6 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str6 = (String) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str6 = (String) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else {
                                            if (String.class != String.class) {
                                            }
                                            function8.invoke(str5);
                                        }
                                        str5 = str6;
                                        function8.invoke(str5);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(String.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str5, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            str6 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            str6 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            str6 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            str6 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            str6 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            str6 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (String.class == String.class) {
                                        str6 = str5;
                                    }
                                    function7.invoke(str6, str5);
                                }
                                String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel3.getModel().getValue(), visualTransformation2);
                                if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState7).getText())) {
                                    return;
                                }
                                MutableState mutableState10 = mutableState7;
                                mutableState10.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState10), strFormFieldText2));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue10, modifierOnFocusChanged, zIsEnabled2, zIsReadOnly2, false, textStyle, null, null, null, function6, null, null, null, hasRequiredFieldError2, none, keyboardOptions2, null, z5, 0, 0, true, z6, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54), null, null, composer, 6, 1769472, 393216);
            Composer composer2 = composer;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (TLValuationDetailView$lambda$0(state).getTaxType().isVisible()) {
                composer2.startReplaceGroup(87564158);
                ComposerKt.sourceInformation(composer2, "295@12023L34,293@11904L175");
                DropDownFormFieldPropertyViewModel<TotalLossCalculationTaxType> taxType = tLValuationDetailViewModel.getTaxType();
                ComposerKt.sourceInformationMarkerStart(composer2, 1942491631, "CC(remember):TLValuationDetailView.kt#9igjgp");
                boolean zChangedInstance4 = composer2.changedInstance(tLValuationDetailViewModel);
                Object objRememberedValue9 = composer2.rememberedValue();
                if (zChangedInstance4 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TLValuationDetailViewKt.TLValuationDetailView$lambda$8$0$0$3$0(tLValuationDetailViewModel, (PickerItem) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FormFieldDropDownViewKt.m10733FormFieldDropDownViewyqfXm3s(null, taxType, null, null, null, false, false, 0, 0.0f, (Function1) objRememberedValue9, composer2, 0, 509);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(87770773);
                composer2.endReplaceGroup();
            }
            if (TLValuationDetailView$lambda$0(state).getTaxRate().isVisible()) {
                composer2.startReplaceGroup(87833920);
                ComposerKt.sourceInformation(composer2, "304@12421L216,300@12166L493");
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                final NumericFormFieldPropertyViewModel<Double> taxRate = tLValuationDetailViewModel.getTaxRate();
                ComposerKt.sourceInformationMarkerStart(composer2, 1942504549, "CC(remember):TLValuationDetailView.kt#9igjgp");
                boolean zChangedInstance5 = composer2.changedInstance(tLValuationDetailViewModel);
                Object objRememberedValue10 = composer2.rememberedValue();
                if (zChangedInstance5 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TLValuationDetailViewKt.TLValuationDetailView$lambda$8$0$0$4$0(tLValuationDetailViewModel, (Double) obj, (String) obj2);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                }
                final Function2 function4 = (Function2) objRememberedValue10;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, -1845743762, "CC(FormFieldNumericTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,isErrorIgnored,numberFormatter,keyboardOptions,rightView,onChange,onChangeOfValueAndText)65@3127L29,66@3193L16,77@3571L7,79@3611L275,90@3917L356,90@3892L381,120@4925L3557,105@4280L4208:FormFieldNumericTextFieldView.kt#4no5a7");
                final float fM9424constructorimpl2 = Dp.m9424constructorimpl(38.0f);
                final int iM9282getStarte0LSkKk2 = TextAlign.INSTANCE.m9282getStarte0LSkKk();
                ComposerKt.sourceInformationMarkerStart(composer2, 61759371, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
                Object objRememberedValue11 = composer2.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new FocusRequester();
                    composer2.updateRememberedValue(objRememberedValue11);
                }
                final FocusRequester focusRequester2 = (FocusRequester) objRememberedValue11;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                State stateCollectAsState2 = SnapshotStateKt.collectAsState(taxRate.getModel(), null, composer2, 0, 1);
                String display = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState2).getDisplay();
                if (display.length() == 0) {
                    if (FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState2).getValue() != null) {
                        display = String.valueOf(FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState2).getValue());
                    } else {
                        display = (FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState2).getPlaceholder() == null || FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState2).isFocused()) ? "" : String.valueOf(FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState2).getPlaceholder());
                    }
                }
                String str3 = display;
                ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composer2.consume(localFocusManager2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FocusManager focusManager2 = (FocusManager) objConsume2;
                ComposerKt.sourceInformationMarkerStart(composer2, 61775105, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
                Object objRememberedValue12 = composer2.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    str = str3;
                    message = null;
                    objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(str, str3.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : TextRangeKt.TextRange(str3.length(), str3.length()), (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue12);
                } else {
                    str = str3;
                    message = null;
                }
                final MutableState mutableState6 = (MutableState) objRememberedValue12;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                NumericFormFieldProperty numericFormFieldPropertyM10738FormFieldNumericTextFieldView_QKbqJNY$lambda1 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState2);
                ComposerKt.sourceInformationMarkerStart(composer2, 61784978, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
                boolean zChanged2 = composer2.changed(str) | composer2.changed(stateCollectAsState2) | composer2.changedInstance(focusManager2);
                FormFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1 formFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1RememberedValue = composer2.rememberedValue();
                if (zChanged2 || formFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    str2 = str;
                    state2 = stateCollectAsState2;
                    formFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1RememberedValue = new FormFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1(str2, focusManager2, state2, mutableState6, null);
                    composer2.updateRememberedValue(formFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1RememberedValue);
                } else {
                    state2 = stateCollectAsState2;
                    str2 = str;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EffectsKt.LaunchedEffect(numericFormFieldPropertyM10738FormFieldNumericTextFieldView_QKbqJNY$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1RememberedValue, composer2, 0);
                String label2 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state2).getLabel();
                boolean zIsEnabled2 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state2).isEnabled();
                boolean zIsReadOnly2 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state2).isReadOnly();
                boolean zIsFocused2 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state2).isFocused();
                boolean hasRequiredFieldError2 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state2).getHasRequiredFieldError();
                FormFieldValidationError validationError2 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state2).getValidationError();
                if (validationError2 != null) {
                    message = validationError2.getMessage();
                }
                if (FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state2).getHasRequiredFieldError()) {
                    warningOrange2 = ColorKt.getRed();
                } else {
                    warningOrange2 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state2).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
                }
                final boolean z3 = false;
                final KeyboardOptions keyboardOptions2 = null;
                final Function1 function5 = null;
                final Function2 function6 = null;
                final State state3 = state2;
                i5 = 54;
                TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierFillMaxWidth$default2, fM9424constructorimpl2, null, label2, null, null, zIsEnabled2, zIsReadOnly2, zIsFocused2, hasRequiredFieldError2, message, warningOrange2, 0L, null, null, true, ComposableLambdaKt.rememberComposableLambda(1589401599, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$TLValuationDetailView$lambda$8$0$0$$inlined$FormFieldNumericTextFieldView-QKbqJNY$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer3, Integer num) {
                        m11407invoke8Feqmps(dp.m9438unboximpl(), composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                    public final void m11407invoke8Feqmps(float f, Composer composer3, int i6) {
                        KeyboardOptions keyboardOptions3;
                        ComposerKt.sourceInformation(composer3, "CN(it:c#ui.unit.Dp)121@4939L3533:FormFieldNumericTextFieldView.kt#4no5a7");
                        if (!composer3.shouldExecute((i6 & 17) != 16, i6 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1589401599, i6, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNumericTextFieldView.<anonymous> (FormFieldNumericTextFieldView.kt:121)");
                        }
                        Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl2);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        float f2 = fM9424constructorimpl2;
                        FocusRequester focusRequester3 = focusRequester2;
                        final NumericFormFieldPropertyViewModel numericFormFieldPropertyViewModel = taxRate;
                        final String str4 = str2;
                        boolean z4 = z3;
                        int i7 = iM9282getStarte0LSkKk2;
                        KeyboardOptions keyboardOptions4 = keyboardOptions2;
                        final CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter;
                        final State state4 = state3;
                        final Function2 function7 = function4;
                        final Function1 function8 = function5;
                        Function2 function9 = function6;
                        final MutableState mutableState7 = mutableState6;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierM2076height3ABfNKs);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer3.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer3.startReusableNode();
                        if (composer3.getInserting()) {
                            composer3.createNode(constructor3);
                        } else {
                            composer3.useNode();
                        }
                        Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer3);
                        Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 204021606, "C133@5402L395,174@7629L811,145@5986L503,127@5126L3332:FormFieldNumericTextFieldView.kt#4no5a7");
                        Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester3);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1101791420, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
                        boolean zChangedInstance6 = composer3.changedInstance(numericFormFieldPropertyViewModel) | composer3.changed(str4);
                        Object objRememberedValue13 = composer3.rememberedValue();
                        if (zChangedInstance6 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue13 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$TLValuationDetailView$lambda$8$0$0$$inlined$FormFieldNumericTextFieldView-QKbqJNY$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                    invoke2(focusState);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(FocusState focusState) {
                                    Intrinsics.checkNotNullParameter(focusState, "focusState");
                                    numericFormFieldPropertyViewModel.onFocusChanged(focusState.isFocused());
                                    if (focusState.isFocused()) {
                                        MutableState mutableState8 = mutableState7;
                                        TextFieldValue textFieldValueM10739FormFieldNumericTextFieldView_QKbqJNY$lambda4 = FormFieldNumericTextFieldViewKt.m10739FormFieldNumericTextFieldView_QKbqJNY$lambda4(mutableState8);
                                        String str5 = str4;
                                        mutableState8.setValue(TextFieldValue.m9093copy3r_uNRQ$default(textFieldValueM10739FormFieldNumericTextFieldView_QKbqJNY$lambda4, str5, TextRangeKt.TextRange(str5.length(), str4.length()), (TextRange) null, 4, (Object) null));
                                    }
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue13);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue13);
                        boolean zIsEnabled3 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state4).isEnabled();
                        boolean zIsReadOnly3 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state4).isReadOnly();
                        TextFieldValue textFieldValueM10739FormFieldNumericTextFieldView_QKbqJNY$lambda4 = FormFieldNumericTextFieldViewKt.m10739FormFieldNumericTextFieldView_QKbqJNY$lambda4(mutableState7);
                        List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new NumericRangeInputFilter(FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state4).getMinValue(), FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state4).getMaxValue())});
                        boolean hasRequiredFieldError3 = z4 ? false : FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state4).getHasRequiredFieldError();
                        boolean z5 = !FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state4).isMultiLine();
                        boolean z6 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state4).getPlaceholder() != null && !FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state4).isFocused() && FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state4).getValue() == null && FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state4).isMultiLine();
                        TextStyle textStyle = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i7, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744445, (DefaultConstructorMarker) null);
                        if (keyboardOptions4 == null) {
                            keyboardOptions3 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(Double.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                        } else {
                            keyboardOptions3 = keyboardOptions4;
                        }
                        TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, ColorKt.getLightText(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorsKt.getDisabledBackground(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer3, 920347008, 28086, 0, 0, 3072, 2147450891, 4095);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1101772624, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
                        boolean zChangedInstance7 = composer3.changedInstance(cCCDecimalNumberFormatter3) | composer3.changed(state4) | composer3.changed(function7) | composer3.changed(function8);
                        Object objRememberedValue14 = composer3.rememberedValue();
                        if (zChangedInstance7 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue14 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$TLValuationDetailView$lambda$8$0$0$$inlined$FormFieldNumericTextFieldView-QKbqJNY$1.2
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                    invoke2(textFieldValue);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(TextFieldValue newValue) {
                                    Double doubleOrNull;
                                    Double doubleOrNull2;
                                    String str5;
                                    Intrinsics.checkNotNullParameter(newValue, "newValue");
                                    String text = newValue.getText();
                                    CCCDecimalNumberFormatter cCCDecimalNumberFormatter4 = cCCDecimalNumberFormatter3;
                                    String str6 = (cCCDecimalNumberFormatter4 == null || (str5 = cCCDecimalNumberFormatter4.format(text, FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state4).getDisplay())) == null) ? text : str5;
                                    Function2 function10 = function7;
                                    Double d = null;
                                    if (function10 == null) {
                                        Function1 function11 = function8;
                                        if (function11 != null) {
                                            if (Number.class.isAssignableFrom(Double.class)) {
                                                String strReplace$default = StringsKt.replace$default(str6, ",", "", false, 4, (Object) null);
                                                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Double.class);
                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                    doubleOrNull = (Double) StringsKt.toIntOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                    doubleOrNull = (Double) StringsKt.toLongOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                    doubleOrNull = (Double) StringsKt.toFloatOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                    doubleOrNull = StringsKt.toDoubleOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                    doubleOrNull = (Double) StringsKt.toShortOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                    doubleOrNull = (Double) StringsKt.toByteOrNull(strReplace$default);
                                                }
                                                d = doubleOrNull;
                                            } else if (Double.class == String.class) {
                                                d = (Double) str6;
                                            }
                                            function11.invoke(d);
                                            return;
                                        }
                                        return;
                                    }
                                    if (Number.class.isAssignableFrom(Double.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str6, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Double.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            doubleOrNull2 = (Double) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            doubleOrNull2 = (Double) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            doubleOrNull2 = (Double) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            doubleOrNull2 = StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            doubleOrNull2 = (Double) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            doubleOrNull2 = (Double) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                        d = doubleOrNull2;
                                    } else if (Double.class == String.class) {
                                        d = (Double) str6;
                                    }
                                    function10.invoke(d, str6);
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue14);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        CCCTextFieldKt.CCCTextField(textFieldValueM10739FormFieldNumericTextFieldView_QKbqJNY$lambda4, (Function1) objRememberedValue14, modifierOnFocusChanged, zIsEnabled3, zIsReadOnly3, false, textStyle, null, null, null, function9, null, null, null, hasRequiredFieldError3, null, keyboardOptions3, null, z5, 0, 0, true, z6, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer3, 0, 0, 48, 119192480);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), null, null, composer, 6, 1769472, 421936);
                composer2 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                i5 = 54;
                composer2.startReplaceGroup(88346133);
                composer2.endReplaceGroup();
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_5 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, companion);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor3);
            } else {
                composer2.useNode();
            }
            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer2);
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 106743714, "C:TLValuationDetailView.kt#sdbjwi");
            if (TLValuationDetailView$lambda$0(state).isLeasedVehicle().isVisible()) {
                composer2.startReplaceGroup(106759430);
                ComposerKt.sourceInformation(composer2, "317@12971L42,315@12838L201");
                ToggleSwitchFormFieldPropertyViewModel isLeasedVehicle = tLValuationDetailViewModel.getIsLeasedVehicle();
                ComposerKt.sourceInformationMarkerStart(composer2, -550740595, "CC(remember):TLValuationDetailView.kt#9igjgp");
                boolean zChangedInstance6 = composer2.changedInstance(tLValuationDetailViewModel);
                Object objRememberedValue13 = composer2.rememberedValue();
                if (zChangedInstance6 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue13 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TLValuationDetailViewKt.TLValuationDetailView$lambda$8$0$0$5$0$0(tLValuationDetailViewModel, ((Boolean) obj).booleanValue());
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue13);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FormFieldToggleSwitchViewKt.FormFieldToggleSwitchView(isLeasedVehicle, (Function1) objRememberedValue13, composer2, 0);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(106998719);
                composer2.endReplaceGroup();
            }
            if (TLValuationDetailView$lambda$0(state).isThirdParty().isVisible()) {
                composer2.startReplaceGroup(107061804);
                ComposerKt.sourceInformation(composer2, "324@13273L39,322@13143L195");
                ToggleSwitchFormFieldPropertyViewModel isThirdParty = tLValuationDetailViewModel.getIsThirdParty();
                ComposerKt.sourceInformationMarkerStart(composer2, -550730934, "CC(remember):TLValuationDetailView.kt#9igjgp");
                boolean zChangedInstance7 = composer2.changedInstance(tLValuationDetailViewModel);
                Object objRememberedValue14 = composer2.rememberedValue();
                if (zChangedInstance7 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue14 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TLValuationDetailViewKt.TLValuationDetailView$lambda$8$0$0$5$1$0(tLValuationDetailViewModel, ((Boolean) obj).booleanValue());
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue14);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FormFieldToggleSwitchViewKt.FormFieldToggleSwitchView(isThirdParty, (Function1) objRememberedValue14, composer2, 0);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(107295327);
                composer2.endReplaceGroup();
            }
            if (TLValuationDetailView$lambda$0(state).getSendDeductibleAsAdjustment().isVisible()) {
                composer2.startReplaceGroup(107373168);
                ComposerKt.sourceInformation(composer2, "331@13600L53,329@13456L223");
                ToggleSwitchFormFieldPropertyViewModel sendDeductibleAsAdjustment = tLValuationDetailViewModel.getSendDeductibleAsAdjustment();
                ComposerKt.sourceInformationMarkerStart(composer2, -550720456, "CC(remember):TLValuationDetailView.kt#9igjgp");
                boolean zChangedInstance8 = composer2.changedInstance(tLValuationDetailViewModel);
                Object objRememberedValue15 = composer2.rememberedValue();
                if (zChangedInstance8 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue15 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TLValuationDetailViewKt.TLValuationDetailView$lambda$8$0$0$5$2$0(tLValuationDetailViewModel, ((Boolean) obj).booleanValue());
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue15);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FormFieldToggleSwitchViewKt.FormFieldToggleSwitchView(sendDeductibleAsAdjustment, (Function1) objRememberedValue15, composer2, 0);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(107633599);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            FormFieldPropertyViewModel<String> valuationRequestNotes = tLValuationDetailViewModel.getValuationRequestNotes();
            float fM9424constructorimpl3 = Dp.m9424constructorimpl(64.0f);
            ComposerKt.sourceInformationMarkerStart(composer2, 1942551645, "CC(remember):TLValuationDetailView.kt#9igjgp");
            boolean zChangedInstance9 = composer2.changedInstance(tLValuationDetailViewModel);
            Object objRememberedValue16 = composer2.rememberedValue();
            if (zChangedInstance9 || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue16 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TLValuationDetailViewKt.TLValuationDetailView$lambda$8$0$0$6$0(tLValuationDetailViewModel, (String) obj);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue16);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            FormFieldNotesTextFieldViewKt.m10735FormFieldNotesTextFieldViewESYzSA(valuationRequestNotes, null, fM9424constructorimpl3, 0, 0L, null, null, 0L, (Function1) objRememberedValue16, composer, 384, 250);
            FormFieldPropertyViewModel<String> specialInstructionsToCCC = tLValuationDetailViewModel.getSpecialInstructionsToCCC();
            float fM9424constructorimpl4 = Dp.m9424constructorimpl(64.0f);
            ComposerKt.sourceInformationMarkerStart(composer, 1942559584, "CC(remember):TLValuationDetailView.kt#9igjgp");
            boolean zChangedInstance10 = composer.changedInstance(tLValuationDetailViewModel);
            Object objRememberedValue17 = composer.rememberedValue();
            if (zChangedInstance10 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue17 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TLValuationDetailViewKt.TLValuationDetailView$lambda$8$0$0$7$0(tLValuationDetailViewModel, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue17);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldNotesTextFieldViewKt.m10735FormFieldNotesTextFieldViewESYzSA(specialInstructionsToCCC, null, fM9424constructorimpl4, 0, 0L, null, null, 0L, (Function1) objRememberedValue17, composer, 384, 250);
            Composer composer3 = composer;
            if (TLValuationDetailView$lambda$0(state).getShowDisclaimer()) {
                composer3.startReplaceGroup(89957947);
                ComposerKt.sourceInformation(composer3, "349@14281L666");
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_6 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_6, centerVertically, composer3, i5);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, companion2);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor4);
                } else {
                    composer3.useNode();
                }
                Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer3);
                Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, 1254585604, "C354@14527L51,353@14482L238,358@14745L180:TLValuationDetailView.kt#sdbjwi");
                ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_valuation_disclaimer, composer3, 0), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f)), (Alignment) null, (ContentScale) null, 0.0f, (ColorFilter) null, composer3, Painter.$stable | 432, 120);
                TextKt.m4297TextNvy7gAk(TLValuationDetailView$lambda$0(state).getDisclaimer(), null, ColorsKt.getSecondaryText(), null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24960, 0, 262122);
                composer3 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endReplaceGroup();
            } else {
                composer3.startReplaceGroup(90615829);
                composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationDetailView$lambda$8$0$0$0$0(TLValuationDetailViewModel tLValuationDetailViewModel, ApplicationDialog applicationDialog, State state) {
        tLValuationDetailViewModel.onEmptyIdMenuPrompted();
        applicationDialog.displayOkAlert("No valuation IDs configured for " + TLValuationDetailView$lambda$0(state).getClaimInfoName() + ". Please configure in cccone.com and try again.", "No Valuation IDs", (DialogInterface.OnClickListener) null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationDetailView$lambda$8$0$0$1$0(final TLValuationDetailViewModel tLValuationDetailViewModel, final LoadingViewController loadingViewController, final ApplicationDialog applicationDialog, PickerItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        tLValuationDetailViewModel.onValuationUserIdChanged(it, new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TLValuationDetailViewKt.TLValuationDetailView$lambda$8$0$0$1$0$0(loadingViewController);
            }
        }, new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TLValuationDetailViewKt.TLValuationDetailView$lambda$8$0$0$1$0$1(tLValuationDetailViewModel, loadingViewController, applicationDialog, (Exception) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationDetailView$lambda$8$0$0$1$0$0(LoadingViewController loadingViewController) {
        loadingViewController.show();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationDetailView$lambda$8$0$0$1$0$1(TLValuationDetailViewModel tLValuationDetailViewModel, LoadingViewController loadingViewController, ApplicationDialog applicationDialog, Exception exc) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationDetailViewModel), null, null, new TLValuationDetailViewKt$TLValuationDetailView$4$1$1$2$1$2$1(loadingViewController, exc, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationDetailView$lambda$8$0$0$2$0(TLValuationDetailViewModel tLValuationDetailViewModel, String str) {
        tLValuationDetailViewModel.onZipWhereGaragedChanged(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationDetailView$lambda$8$0$0$3$0(TLValuationDetailViewModel tLValuationDetailViewModel, PickerItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        tLValuationDetailViewModel.onTaxTypeChanged(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationDetailView$lambda$8$0$0$4$0(TLValuationDetailViewModel tLValuationDetailViewModel, Double d, String newText) {
        Intrinsics.checkNotNullParameter(newText, "newText");
        tLValuationDetailViewModel.onTaxRateChanged(d, newText);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationDetailView$lambda$8$0$0$5$0$0(TLValuationDetailViewModel tLValuationDetailViewModel, boolean z) {
        tLValuationDetailViewModel.onIsLeasedVehicleChanged(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationDetailView$lambda$8$0$0$5$1$0(TLValuationDetailViewModel tLValuationDetailViewModel, boolean z) {
        tLValuationDetailViewModel.onIsThirdPartyChanged(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationDetailView$lambda$8$0$0$5$2$0(TLValuationDetailViewModel tLValuationDetailViewModel, boolean z) {
        tLValuationDetailViewModel.onSendDeductibleAsAdjustmentChanged(z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationDetailView$lambda$8$0$0$6$0(TLValuationDetailViewModel tLValuationDetailViewModel, String str) {
        tLValuationDetailViewModel.onValuationRequestNotesChanged(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationDetailView$lambda$8$0$0$7$0(TLValuationDetailViewModel tLValuationDetailViewModel, String str) {
        tLValuationDetailViewModel.onSpecialInstructionsToCCCChanged(str);
        return Unit.INSTANCE;
    }

    private static final TLValuationDetailModel TLValuationDetailView$lambda$0(State<TLValuationDetailModel> state) {
        return state.getValue();
    }

    static final Unit TLValuationDetailView$lambda$7(final TLValuationDetailViewModel tLValuationDetailViewModel, final NavHostController navHostController, final ApplicationDialog applicationDialog, final LoadingViewController loadingViewController, final Context context, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C213@8433L780,207@8184L1029:TLValuationDetailView.kt#sdbjwi");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1050584036, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailView.<anonymous> (TLValuationDetailView.kt:207)");
            }
            float fM9424constructorimpl = Dp.m9424constructorimpl(1.0f);
            ComposerKt.sourceInformationMarkerStart(composer, -293934840, "CC(remember):TLValuationDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(tLValuationDetailViewModel) | composer.changedInstance(navHostController) | composer.changedInstance(applicationDialog) | composer.changedInstance(loadingViewController) | composer.changedInstance(context);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.detail.TLValuationDetailViewKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationDetailViewKt.TLValuationDetailView$lambda$7$0$0(tLValuationDetailViewModel, mutableState, navHostController, applicationDialog, loadingViewController, context);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCNavigationHeaderViewKt.m10664CCCNavigationHeaderViewV95POc("Valuation Details", false, true, true, false, true, fM9424constructorimpl, null, (Function0) objRememberedValue, composer, 1772934, 146);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
