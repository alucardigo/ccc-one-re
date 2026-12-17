package com.cccis.cccone.views.workFile.areas.tlValuation.claim;

import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextFieldDefaults;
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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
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
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.ViewModelKt;
import androidx.navigation.NavHostController;
import com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt;
import com.cccis.cccone.app.ui.compose.component.CCCTextFieldKt;
import com.cccis.cccone.app.ui.compose.component.PhoneNumberVisualTransformation;
import com.cccis.cccone.app.ui.compose.component.TextBoxLabelPosition;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeViewKt;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.compose.utils.ComposeNavigationUtilsKt;
import com.cccis.cccone.app.ui.inputFilter.CCCDecimalNumberFormatter;
import com.cccis.cccone.app.ui.inputFilter.EmojiInputFilter;
import com.cccis.cccone.app.ui.inputFilter.ITextInputFilter;
import com.cccis.cccone.app.ui.inputFilter.InvalidCharacterInputFilter;
import com.cccis.cccone.app.ui.inputFilter.MaxLengthInputFilter;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.domainObjects.eaas.contact.ModernPhoneType;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.claim.TLValuationClaimViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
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
import kotlin.reflect.KFunction;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: TLValuationClaimView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005²\u0006\n\u0010\u0006\u001a\u00020\u0007X\u008a\u0084\u0002"}, d2 = {"TLValuationClaimView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimViewModel;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimViewModel;Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/claim/TLValuationClaimModel;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationClaimViewKt {
    static final Unit TLValuationClaimView$lambda$7(TLValuationClaimViewModel tLValuationClaimViewModel, int i, Composer composer, int i2) {
        TLValuationClaimView(tLValuationClaimViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TLValuationClaimView(final TLValuationClaimViewModel viewModel, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(1694772068);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TLValuationClaimView)N(viewModel)54@2948L16,55@3008L7,56@3051L7,57@3100L7,58@3139L7,59@3170L34,62@3236L236,127@5455L94,127@5417L132,135@5625L174,142@5856L303,152@6161L3531,133@5555L4137:TLValuationClaimView.kt#7ryzmz");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1694772068, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimView (TLValuationClaimView.kt:53)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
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
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FocusManager focusManager = (FocusManager) objConsume3;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume4;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 883362438, "CC(remember):TLValuationClaimView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 883364752, "CC(remember):TLValuationClaimView.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                objRememberedValue2 = LoadingViewController.Companion.create$default(companion, (Activity) context, TLValuationRequestViewModel.INSTANCE.getSavePromptTitle(), TLValuationRequestViewModel.INSTANCE.getSavePromptMessage(), false, 8, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final LoadingViewController loadingViewController = (LoadingViewController) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            StateFlow<Boolean> stateFlowIsActivated = viewModel.isActivated();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 883435618, "CC(remember):TLValuationClaimView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(viewModel);
            TLValuationClaimViewKt$TLValuationClaimView$1$1 tLValuationClaimViewKt$TLValuationClaimView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || tLValuationClaimViewKt$TLValuationClaimView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                tLValuationClaimViewKt$TLValuationClaimView$1$1RememberedValue = new TLValuationClaimViewKt$TLValuationClaimView$1$1(viewModel, null);
                composerStartRestartGroup.updateRememberedValue(tLValuationClaimViewKt$TLValuationClaimView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(stateFlowIsActivated, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) tLValuationClaimViewKt$TLValuationClaimView$1$1RememberedValue, composerStartRestartGroup, 0);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 883441138, "CC(remember):TLValuationClaimView.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager);
            TLValuationClaimViewKt$TLValuationClaimView$2$1 tLValuationClaimViewKt$TLValuationClaimView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || tLValuationClaimViewKt$TLValuationClaimView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                tLValuationClaimViewKt$TLValuationClaimView$2$1RememberedValue = new TLValuationClaimViewKt$TLValuationClaimView$2$1(context, focusManager);
                composerStartRestartGroup.updateRememberedValue(tLValuationClaimViewKt$TLValuationClaimView$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m3990ScaffoldTvnljyQ(SuspendingPointerInputFilterKt.pointerInput(companion2, unit, (PointerInputEventHandler) tLValuationClaimViewKt$TLValuationClaimView$2$1RememberedValue), ComposableLambdaKt.rememberComposableLambda(2098542112, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationClaimViewKt.TLValuationClaimView$lambda$5(viewModel, navHostController, loadingViewController, context, applicationDialog, stateCollectAsState, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, null, 0, Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, null, ComposableLambdaKt.rememberComposableLambda(-262305803, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TLValuationClaimViewKt.TLValuationClaimView$lambda$6(viewModel, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 806879280, 444);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationClaimViewKt.TLValuationClaimView$lambda$7(viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TLValuationClaimView$onSave(TLValuationClaimViewModel tLValuationClaimViewModel, MutableState<Boolean> mutableState, NavHostController navHostController, LoadingViewController loadingViewController, Context context, ApplicationDialog applicationDialog) {
        if (tLValuationClaimViewModel.isDirty()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationClaimViewModel), null, null, new TLValuationClaimViewKt$TLValuationClaimView$onSave$1(loadingViewController, tLValuationClaimViewModel, mutableState, navHostController, context, applicationDialog, null), 3, null);
        } else {
            ComposeNavigationUtilsKt.dismiss(mutableState, navHostController);
        }
    }

    static final Unit TLValuationClaimView$lambda$5(final TLValuationClaimViewModel tLValuationClaimViewModel, final NavHostController navHostController, final LoadingViewController loadingViewController, final Context context, final ApplicationDialog applicationDialog, State state, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C149@6109L40,143@5870L279:TLValuationClaimView.kt#7ryzmz");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2098542112, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimView.<anonymous> (TLValuationClaimView.kt:143)");
            }
            String title = TLValuationClaimView$lambda$0(state).getTitle();
            ComposerKt.sourceInformationMarkerStart(composer, -1935651352, "CC(remember):TLValuationClaimView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(tLValuationClaimViewModel) | composer.changedInstance(navHostController) | composer.changedInstance(loadingViewController) | composer.changedInstance(context) | composer.changedInstance(applicationDialog);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationClaimViewKt.TLValuationClaimView$lambda$5$0$0(tLValuationClaimViewModel, mutableState, navHostController, loadingViewController, context, applicationDialog);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCNavigationHeaderViewKt.m10664CCCNavigationHeaderViewV95POc(title, false, false, true, true, true, 0.0f, null, (Function0) objRememberedValue, composer, 224640, 194);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationClaimView$lambda$5$0$0(TLValuationClaimViewModel tLValuationClaimViewModel, MutableState mutableState, NavHostController navHostController, LoadingViewController loadingViewController, Context context, ApplicationDialog applicationDialog) {
        TLValuationClaimView$onSave(tLValuationClaimViewModel, mutableState, navHostController, loadingViewController, context, applicationDialog);
        return Unit.INSTANCE;
    }

    static final Unit TLValuationClaimView$lambda$6(TLValuationClaimViewModel tLValuationClaimViewModel, PaddingValues padding, Composer composer, int i) {
        int i2;
        String str;
        State state;
        final String str2;
        final FormFieldPropertyViewModel<String> formFieldPropertyViewModel;
        final VisualTransformation visualTransformation;
        long warningOrange;
        int i3;
        FormFieldProperty formFieldProperty;
        MutableState mutableState;
        final FormFieldPropertyViewModel<String> formFieldPropertyViewModel2;
        final VisualTransformation visualTransformation2;
        final State state2;
        Object obj;
        long warningOrange2;
        int i4;
        String str3;
        VisualTransformation visualTransformation3;
        int i5;
        long warningOrange3;
        final MutableState mutableState2;
        int i6;
        String str4;
        final VisualTransformation visualTransformation4;
        final State state3;
        long warningOrange4;
        int i7;
        VisualTransformation visualTransformation5;
        Object obj2;
        long warningOrange5;
        int i8;
        String str5;
        MutableState mutableState3;
        String str6;
        final FormFieldPropertyViewModel<String> formFieldPropertyViewModel3;
        final VisualTransformation visualTransformation6;
        long warningOrange6;
        int i9;
        String str7;
        String str8;
        final FormFieldPropertyViewModel<String> formFieldPropertyViewModel4;
        final VisualTransformation visualTransformation7;
        long warningOrange7;
        String str9;
        int i10;
        String str10;
        State state4;
        String str11;
        MutableState mutableState4;
        String str12;
        final FormFieldPropertyViewModel<String> formFieldPropertyViewModel5;
        Object obj3;
        long warningOrange8;
        int i11;
        final State state5;
        String str13;
        String str14;
        final VisualTransformation visualTransformation8;
        long warningOrange9;
        int i12;
        String str15;
        final VisualTransformation visualTransformation9;
        long warningOrange10;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)153@6182L3504:TLValuationClaimView.kt#7ryzmz");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-262305803, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimView.<anonymous> (TLValuationClaimView.kt:153)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -214923594, "C160@6555L21,154@6234L3442:TLValuationClaimView.kt#7ryzmz");
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(30.0f));
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(PaddingKt.m2046paddingVpY3zN4$default(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(Dp.m9424constructorimpl(20.0f) + padding.getTop()), 0.0f, Dp.m9424constructorimpl(20.0f), 5, null), Dp.m9424constructorimpl(30.0f), 0.0f, 2, null), 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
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
            ComposerKt.sourceInformationMarkerStart(composer, -397898042, "C162@6610L62,164@6690L599,179@7307L57,181@7382L594,194@7994L781,211@8905L33,209@8793L163,214@8974L54,216@9046L560,229@9624L38:TLValuationClaimView.kt#7ryzmz");
            FormFieldPropertyViewModel<String> insuranceCompany = tLValuationClaimViewModel.getInsuranceCompany();
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            Modifier.Companion companion = Modifier.INSTANCE;
            final float fM9424constructorimpl = Dp.m9424constructorimpl(38.0f);
            final int iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition = TextBoxLabelPosition.Top;
            long sp = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue);
            }
            final FocusRequester focusRequester = (FocusRequester) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            State stateCollectAsState = SnapshotStateKt.collectAsState(insuranceCompany.getModel(), null, composer, 0, 1);
            String strFormFieldText = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager = (FocusManager) objConsume;
            final long jFormFieldInitialSelection = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), strFormFieldText);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                str = strFormFieldText;
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText, strFormFieldText.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue2);
            } else {
                str = strFormFieldText;
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final boolean z = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState7 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState7));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue5 = composer.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState7, null);
                composer.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue5, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            boolean zChanged = composer.changed(str) | composer.changed(stateCollectAsState) | composer.changedInstance(focusManager) | composer.changedInstance(insuranceCompany) | composer.changed((Object) null);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChanged || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                state = stateCollectAsState;
                String str16 = str;
                str2 = str16;
                formFieldPropertyViewModel = insuranceCompany;
                visualTransformation = null;
                objRememberedValue6 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str16, focusManager, insuranceCompany, null, state, mutableState5, null);
                composer.updateRememberedValue(objRememberedValue6);
            } else {
                formFieldPropertyViewModel = insuranceCompany;
                state = stateCollectAsState;
                str2 = str;
                visualTransformation = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue6, composer, 0);
            String label = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getLabel();
            boolean zIsEnabled = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isEnabled();
            boolean zIsReadOnly = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly();
            boolean zIsFocused = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isFocused();
            boolean hasRequiredFieldError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasRequiredFieldError();
            FormFieldValidationError validationError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getValidationError();
            String message = validationError != null ? validationError.getMessage() : null;
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasRequiredFieldError()) {
                warningOrange = ColorKt.getRed();
            } else {
                warningOrange = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            final boolean z2 = false;
            final Color color = null;
            final KeyboardOptions keyboardOptions = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter = null;
            final Function2 function2 = null;
            final Function1 function1 = null;
            final Function2 function3 = null;
            final State state6 = state;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(companion, fM9424constructorimpl, null, label, textBoxLabelPosition, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, warningOrange, sp, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11394invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11394invoke8Feqmps(float f, Composer composer2, int i13) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel6;
                    KeyboardOptions keyboardOptions2;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i13 & 17) != 16, i13 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i13, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl;
                    FocusRequester focusRequester2 = focusRequester;
                    FormFieldPropertyViewModel formFieldPropertyViewModel7 = formFieldPropertyViewModel;
                    final String str17 = str2;
                    final long j = jFormFieldInitialSelection;
                    final boolean z3 = z;
                    boolean z4 = z2;
                    Color color2 = color;
                    int i14 = iM9282getStarte0LSkKk;
                    KeyboardOptions keyboardOptions3 = keyboardOptions;
                    final VisualTransformation visualTransformation10 = visualTransformation;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = cCCDecimalNumberFormatter;
                    final State state7 = state6;
                    final Function2 function4 = function2;
                    final Function1 function5 = function1;
                    Function2 function6 = function3;
                    final MutableState mutableState8 = mutableState6;
                    final MutableState mutableState9 = mutableState5;
                    final MutableState mutableState10 = mutableState7;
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
                    boolean zChangedInstance = composer2.changedInstance(formFieldPropertyViewModel7) | composer2.changed(str17) | composer2.changed(j) | composer2.changed(z3);
                    Object objRememberedValue7 = composer2.rememberedValue();
                    if (zChangedInstance || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                        objRememberedValue7 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel6.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState8)) {
                                    MutableState mutableState11 = mutableState9;
                                    mutableState11.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState11), str17, j, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState10, z3);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState10, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState8, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue7);
                    } else {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue7);
                    boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isEnabled();
                    boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError2 = z4 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getHasRequiredFieldError();
                    boolean z5 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isMultiLine();
                    boolean z6 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isReadOnly() || color2 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color2.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i14, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions3 == null) {
                        keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions2 = keyboardOptions3;
                    }
                    VisualTransformation none = visualTransformation10 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation10;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel8 = formFieldPropertyViewModel6;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isReadOnly() || color2 == null) ? ColorKt.getLightText() : color2.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(cCCDecimalNumberFormatter2) | composer2.changed(state7) | composer2.changed(function4) | composer2.changed(function5) | composer2.changedInstance(formFieldPropertyViewModel8) | composer2.changed(visualTransformation10);
                    Object objRememberedValue8 = composer2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str18;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState10) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState9).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState10, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                                String str19 = (cCCDecimalNumberFormatter3 == null || (str18 = cCCDecimalNumberFormatter3.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getDisplay())) == null) ? text : str18;
                                MutableState mutableState11 = mutableState9;
                                if (!Intrinsics.areEqual(str19, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str19);
                                }
                                mutableState11.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function7 = function4;
                                String str20 = null;
                                if (function7 == null) {
                                    Function1 function8 = function5;
                                    if (function8 != null) {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default = StringsKt.replace$default(str19, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str20 = (String) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str20 = (String) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str20 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str20 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str20 = (String) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str20 = (String) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else {
                                            if (String.class != String.class) {
                                            }
                                            function8.invoke(str19);
                                        }
                                        str19 = str20;
                                        function8.invoke(str19);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(String.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str19, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            str20 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            str20 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            str20 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            str20 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            str20 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            str20 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (String.class == String.class) {
                                        str20 = str19;
                                    }
                                    function7.invoke(str20, str19);
                                }
                                String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel8.getModel().getValue(), visualTransformation10);
                                if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState9).getText())) {
                                    return;
                                }
                                MutableState mutableState12 = mutableState9;
                                mutableState12.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState12), strFormFieldText2));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue8, modifierOnFocusChanged, zIsEnabled2, zIsReadOnly2, false, textStyle, null, null, null, function6, null, null, null, hasRequiredFieldError2, none, keyboardOptions2, null, z5, 0, 0, true, z6, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
            }, composer, 54), null, null, composer, 0, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_5 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -2014085480, "C165@6769L152,169@6942L155,173@7118L153:TLValuationClaimView.kt#7ryzmz");
            FormFieldPropertyViewModel<String> city = tLValuationClaimViewModel.getCity();
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            final float fM9424constructorimpl2 = Dp.m9424constructorimpl(38.0f);
            final int iM9282getStarte0LSkKk2 = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition2 = TextBoxLabelPosition.Top;
            long sp2 = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue7 = composer.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue7);
            }
            final FocusRequester focusRequester2 = (FocusRequester) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composer);
            State stateCollectAsState2 = SnapshotStateKt.collectAsState(city.getModel(), null, composer, 0, 1);
            String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState2), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composer.consume(localFocusManager2);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager2 = (FocusManager) objConsume2;
            final long jFormFieldInitialSelection2 = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState2), strFormFieldText2);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue8 = composer.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                i3 = 2;
                objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText2, strFormFieldText2.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection2, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue8);
            } else {
                i3 = 2;
            }
            MutableState mutableState8 = (MutableState) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue9 = composer.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i3, null);
                composer.updateRememberedValue(objRememberedValue9);
            }
            final MutableState mutableState9 = (MutableState) objRememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final boolean z3 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk2, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk2, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue10 = composer.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i3, null);
                composer.updateRememberedValue(objRememberedValue10);
            }
            final MutableState mutableState10 = (MutableState) objRememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf2 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState10));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue11 = composer.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                Object obj4 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState10, null);
                composer.updateRememberedValue(obj4);
                objRememberedValue11 = obj4;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue11, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState2);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            boolean zChanged2 = composer.changed(strFormFieldText2) | composer.changed(stateCollectAsState2) | composer.changedInstance(focusManager2) | composer.changedInstance(city) | composer.changed((Object) null);
            Object objRememberedValue12 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                formFieldProperty = formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda2;
                mutableState = mutableState8;
                Object formFieldTextFieldViewKt$FormFieldTextFieldView$2$1 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(strFormFieldText2, focusManager2, city, null, stateCollectAsState2, mutableState, null);
                formFieldPropertyViewModel2 = city;
                visualTransformation2 = null;
                state2 = stateCollectAsState2;
                strFormFieldText2 = strFormFieldText2;
                obj = (Function2) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1;
                composer.updateRememberedValue(obj);
            } else {
                formFieldPropertyViewModel2 = city;
                formFieldProperty = formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda2;
                state2 = stateCollectAsState2;
                obj = objRememberedValue12;
                mutableState = mutableState8;
                visualTransformation2 = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldProperty, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) obj, composer, 0);
            String label2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getLabel();
            boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isEnabled();
            boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly();
            boolean zIsFocused2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isFocused();
            boolean hasRequiredFieldError2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getHasRequiredFieldError();
            FormFieldValidationError validationError2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getValidationError();
            String message2 = validationError2 != null ? validationError2.getMessage() : null;
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getHasRequiredFieldError()) {
                warningOrange2 = ColorKt.getRed();
            } else {
                warningOrange2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            final boolean z4 = false;
            final Color color2 = null;
            final KeyboardOptions keyboardOptions2 = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = null;
            final Function2 function4 = null;
            final Function1 function5 = null;
            final Function2 function6 = null;
            final String str17 = strFormFieldText2;
            final MutableState mutableState11 = mutableState;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierWeight$default, fM9424constructorimpl2, null, label2, textBoxLabelPosition2, null, zIsEnabled2, zIsReadOnly2, zIsFocused2, hasRequiredFieldError2, message2, warningOrange2, sp2, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11398invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11398invoke8Feqmps(float f, Composer composer2, int i13) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel6;
                    KeyboardOptions keyboardOptions3;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i13 & 17) != 16, i13 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i13, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl2);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl2;
                    FocusRequester focusRequester3 = focusRequester2;
                    FormFieldPropertyViewModel formFieldPropertyViewModel7 = formFieldPropertyViewModel2;
                    final String str18 = str17;
                    final long j = jFormFieldInitialSelection2;
                    final boolean z5 = z3;
                    boolean z6 = z4;
                    Color color3 = color2;
                    int i14 = iM9282getStarte0LSkKk2;
                    KeyboardOptions keyboardOptions4 = keyboardOptions2;
                    final VisualTransformation visualTransformation10 = visualTransformation2;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                    final State state7 = state2;
                    final Function2 function7 = function4;
                    final Function1 function8 = function5;
                    Function2 function9 = function6;
                    final MutableState mutableState12 = mutableState9;
                    final MutableState mutableState13 = mutableState11;
                    final MutableState mutableState14 = mutableState10;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor4);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester3);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance = composer2.changedInstance(formFieldPropertyViewModel7) | composer2.changed(str18) | composer2.changed(j) | composer2.changed(z5);
                    Object objRememberedValue13 = composer2.rememberedValue();
                    if (zChangedInstance || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                        objRememberedValue13 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel6.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState12)) {
                                    MutableState mutableState15 = mutableState13;
                                    mutableState15.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState15), str18, j, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState14, z5);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState14, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState12, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue13);
                    } else {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue13);
                    boolean zIsEnabled3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isEnabled();
                    boolean zIsReadOnly3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError3 = z6 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getHasRequiredFieldError();
                    boolean z7 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isMultiLine();
                    boolean z8 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isReadOnly() || color3 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color3.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i14, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions4 == null) {
                        keyboardOptions3 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions3 = keyboardOptions4;
                    }
                    VisualTransformation none = visualTransformation10 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation10;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel8 = formFieldPropertyViewModel6;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isReadOnly() || color3 == null) ? ColorKt.getLightText() : color3.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(cCCDecimalNumberFormatter3) | composer2.changed(state7) | composer2.changed(function7) | composer2.changed(function8) | composer2.changedInstance(formFieldPropertyViewModel8) | composer2.changed(visualTransformation10);
                    Object objRememberedValue14 = composer2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue14 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str19;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState14) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState13).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState14, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter4 = cCCDecimalNumberFormatter3;
                                String str20 = (cCCDecimalNumberFormatter4 == null || (str19 = cCCDecimalNumberFormatter4.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getDisplay())) == null) ? text : str19;
                                MutableState mutableState15 = mutableState13;
                                if (!Intrinsics.areEqual(str20, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str20);
                                }
                                mutableState15.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function10 = function7;
                                String str21 = null;
                                if (function10 == null) {
                                    Function1 function11 = function8;
                                    if (function11 != null) {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default = StringsKt.replace$default(str20, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str21 = (String) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str21 = (String) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str21 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str21 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str21 = (String) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str21 = (String) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else {
                                            if (String.class != String.class) {
                                            }
                                            function11.invoke(str20);
                                        }
                                        str20 = str21;
                                        function11.invoke(str20);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(String.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str20, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            str21 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            str21 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            str21 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            str21 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            str21 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            str21 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (String.class == String.class) {
                                        str21 = str20;
                                    }
                                    function10.invoke(str21, str20);
                                }
                                String strFormFieldText3 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel8.getModel().getValue(), visualTransformation10);
                                if (Intrinsics.areEqual(strFormFieldText3, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState13).getText())) {
                                    return;
                                }
                                MutableState mutableState16 = mutableState13;
                                mutableState16.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState16), strFormFieldText3));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue14);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue14, modifierOnFocusChanged, zIsEnabled3, zIsReadOnly3, false, textStyle, null, null, null, function9, null, null, null, hasRequiredFieldError3, none, keyboardOptions3, null, z7, 0, 0, true, z8, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
            }, composer, 54), null, null, composer, 0, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final FormFieldPropertyViewModel<String> state7 = tLValuationClaimViewModel.getState();
            Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(50.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            final float fM9424constructorimpl3 = Dp.m9424constructorimpl(38.0f);
            final int iM9282getStarte0LSkKk3 = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition3 = TextBoxLabelPosition.Top;
            long sp3 = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue13 = composer.rememberedValue();
            if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue13 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue13);
            }
            final FocusRequester focusRequester3 = (FocusRequester) objRememberedValue13;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final State stateCollectAsState3 = SnapshotStateKt.collectAsState(state7.getModel(), null, composer, 0, 1);
            String strFormFieldText3 = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager3 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composer.consume(localFocusManager3);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager3 = (FocusManager) objConsume3;
            final long jFormFieldInitialSelection3 = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3), strFormFieldText3);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue14 = composer.rememberedValue();
            if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                i4 = 2;
                objRememberedValue14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText3, strFormFieldText3.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection3, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue14);
            } else {
                i4 = 2;
            }
            final MutableState mutableState12 = (MutableState) objRememberedValue14;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue15 = composer.rememberedValue();
            if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i4, null);
                composer.updateRememberedValue(objRememberedValue15);
            }
            final MutableState mutableState13 = (MutableState) objRememberedValue15;
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean z5 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk3, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk3, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue16 = composer.rememberedValue();
            if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i4, null);
                composer.updateRememberedValue(objRememberedValue16);
            }
            final MutableState mutableState14 = (MutableState) objRememberedValue16;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf3 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState14));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue17 = composer.rememberedValue();
            if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue17 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState14, null);
                composer.updateRememberedValue(objRememberedValue17);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue17, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            boolean zChanged3 = composer.changed(strFormFieldText3) | composer.changed(stateCollectAsState3) | composer.changedInstance(focusManager3) | composer.changedInstance(state7) | composer.changed((Object) null);
            Object objRememberedValue18 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                str3 = "CC(<get-current>):CompositionLocal.kt#9igjgp";
                visualTransformation3 = null;
                i5 = 0;
                Object formFieldTextFieldViewKt$FormFieldTextFieldView$2$2 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(strFormFieldText3, focusManager3, state7, null, stateCollectAsState3, mutableState12, null);
                strFormFieldText3 = strFormFieldText3;
                objRememberedValue18 = (Function2) formFieldTextFieldViewKt$FormFieldTextFieldView$2$2;
                composer.updateRememberedValue(objRememberedValue18);
            } else {
                str3 = "CC(<get-current>):CompositionLocal.kt#9igjgp";
                visualTransformation3 = null;
                i5 = 0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue18, composer, i5);
            String label3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3).getLabel();
            boolean zIsEnabled3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3).isEnabled();
            boolean zIsReadOnly3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3).isReadOnly();
            boolean zIsFocused3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3).isFocused();
            boolean hasRequiredFieldError3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3).getHasRequiredFieldError();
            FormFieldValidationError validationError3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3).getValidationError();
            String message3 = validationError3 != null ? validationError3.getMessage() : null;
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3).getHasRequiredFieldError()) {
                warningOrange3 = ColorKt.getRed();
            } else {
                warningOrange3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            long j = warningOrange3;
            final String str18 = strFormFieldText3;
            final boolean z6 = false;
            final Color color3 = null;
            final KeyboardOptions keyboardOptions3 = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = null;
            final Function2 function7 = null;
            final Function1 function8 = null;
            final Function2 function9 = null;
            final boolean z7 = z5;
            final VisualTransformation visualTransformation10 = visualTransformation3;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierM2095width3ABfNKs, fM9424constructorimpl3, null, label3, textBoxLabelPosition3, null, zIsEnabled3, zIsReadOnly3, zIsFocused3, hasRequiredFieldError3, message3, j, sp3, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11399invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11399invoke8Feqmps(float f, Composer composer2, int i13) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel6;
                    KeyboardOptions keyboardOptions4;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i13 & 17) != 16, i13 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i13, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl3);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl3;
                    FocusRequester focusRequester4 = focusRequester3;
                    FormFieldPropertyViewModel formFieldPropertyViewModel7 = state7;
                    final String str19 = str18;
                    final long j2 = jFormFieldInitialSelection3;
                    final boolean z8 = z7;
                    boolean z9 = z6;
                    Color color4 = color3;
                    int i14 = iM9282getStarte0LSkKk3;
                    KeyboardOptions keyboardOptions5 = keyboardOptions3;
                    final VisualTransformation visualTransformation11 = visualTransformation10;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter4 = cCCDecimalNumberFormatter3;
                    final State state8 = stateCollectAsState3;
                    final Function2 function10 = function7;
                    final Function1 function11 = function8;
                    Function2 function12 = function9;
                    final MutableState mutableState15 = mutableState13;
                    final MutableState mutableState16 = mutableState12;
                    final MutableState mutableState17 = mutableState14;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor4);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester4);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance = composer2.changedInstance(formFieldPropertyViewModel7) | composer2.changed(str19) | composer2.changed(j2) | composer2.changed(z8);
                    Object objRememberedValue19 = composer2.rememberedValue();
                    if (zChangedInstance || objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                        objRememberedValue19 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$2.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel6.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState15)) {
                                    MutableState mutableState18 = mutableState16;
                                    mutableState18.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState18), str19, j2, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState17, z8);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState17, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState15, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue19);
                    } else {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue19);
                    boolean zIsEnabled4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isEnabled();
                    boolean zIsReadOnly4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError4 = z9 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getHasRequiredFieldError();
                    boolean z10 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isMultiLine();
                    boolean z11 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly() || color4 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color4.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i14, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions5 == null) {
                        keyboardOptions4 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions4 = keyboardOptions5;
                    }
                    VisualTransformation none = visualTransformation11 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation11;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel8 = formFieldPropertyViewModel6;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly() || color4 == null) ? ColorKt.getLightText() : color4.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(cCCDecimalNumberFormatter4) | composer2.changed(state8) | composer2.changed(function10) | composer2.changed(function11) | composer2.changedInstance(formFieldPropertyViewModel8) | composer2.changed(visualTransformation11);
                    Object objRememberedValue20 = composer2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue20 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$2.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str20;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState17) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState16).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState17, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter5 = cCCDecimalNumberFormatter4;
                                String str21 = (cCCDecimalNumberFormatter5 == null || (str20 = cCCDecimalNumberFormatter5.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getDisplay())) == null) ? text : str20;
                                MutableState mutableState18 = mutableState16;
                                if (!Intrinsics.areEqual(str21, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str21);
                                }
                                mutableState18.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function13 = function10;
                                String str22 = null;
                                if (function13 == null) {
                                    Function1 function14 = function11;
                                    if (function14 != null) {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default = StringsKt.replace$default(str21, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str22 = (String) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str22 = (String) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str22 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str22 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str22 = (String) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str22 = (String) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else {
                                            if (String.class != String.class) {
                                            }
                                            function14.invoke(str21);
                                        }
                                        str21 = str22;
                                        function14.invoke(str21);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(String.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str21, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            str22 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            str22 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            str22 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            str22 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            str22 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            str22 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (String.class == String.class) {
                                        str22 = str21;
                                    }
                                    function13.invoke(str22, str21);
                                }
                                String strFormFieldText4 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel8.getModel().getValue(), visualTransformation11);
                                if (Intrinsics.areEqual(strFormFieldText4, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState16).getText())) {
                                    return;
                                }
                                MutableState mutableState19 = mutableState16;
                                mutableState19.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState19), strFormFieldText4));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue20);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue20, modifierOnFocusChanged, zIsEnabled4, zIsReadOnly4, false, textStyle, null, null, null, function12, null, null, null, hasRequiredFieldError4, none, keyboardOptions4, null, z10, 0, 0, true, z11, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
            ComposerKt.sourceInformationMarkerEnd(composer);
            final FormFieldPropertyViewModel<String> zip = tLValuationClaimViewModel.getZip();
            Modifier modifierM2095width3ABfNKs2 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(80.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            final float fM9424constructorimpl4 = Dp.m9424constructorimpl(38.0f);
            final int iM9282getStarte0LSkKk4 = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition4 = TextBoxLabelPosition.Top;
            long sp4 = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue19 = composer.rememberedValue();
            if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue19 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue19);
            }
            final FocusRequester focusRequester4 = (FocusRequester) objRememberedValue19;
            ComposerKt.sourceInformationMarkerEnd(composer);
            State stateCollectAsState4 = SnapshotStateKt.collectAsState(zip.getModel(), null, composer, 0, 1);
            String strFormFieldText4 = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState4), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager4 = CompositionLocalsKt.getLocalFocusManager();
            String str19 = str3;
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, str19);
            Object objConsume4 = composer.consume(localFocusManager4);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager4 = (FocusManager) objConsume4;
            final long jFormFieldInitialSelection4 = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState4), strFormFieldText4);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue20 = composer.rememberedValue();
            if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue20 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText4, strFormFieldText4.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection4, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue20);
            }
            final MutableState mutableState15 = (MutableState) objRememberedValue20;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue21 = composer.rememberedValue();
            if (objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue21 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue21);
            }
            final MutableState mutableState16 = (MutableState) objRememberedValue21;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final boolean z8 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk4, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk4, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue22 = composer.rememberedValue();
            if (objRememberedValue22 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objMutableStateOf$default);
                objRememberedValue22 = objMutableStateOf$default;
            }
            MutableState mutableState17 = (MutableState) objRememberedValue22;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf4 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState17));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue23 = composer.rememberedValue();
            if (objRememberedValue23 == Composer.INSTANCE.getEmpty()) {
                Object obj5 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState17, null);
                composer.updateRememberedValue(obj5);
                objRememberedValue23 = obj5;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue23, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState4);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            boolean zChanged4 = composer.changed(strFormFieldText4) | composer.changed(stateCollectAsState4) | composer.changedInstance(focusManager4) | composer.changedInstance(zip) | composer.changed((Object) null);
            Object objRememberedValue24 = composer.rememberedValue();
            if (zChanged4 || objRememberedValue24 == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState17;
                i6 = 0;
                str4 = strFormFieldText4;
                visualTransformation4 = null;
                state3 = stateCollectAsState4;
                objRememberedValue24 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(strFormFieldText4, focusManager4, zip, null, stateCollectAsState4, mutableState15, null);
                composer.updateRememberedValue(objRememberedValue24);
            } else {
                mutableState2 = mutableState17;
                state3 = stateCollectAsState4;
                str4 = strFormFieldText4;
                i6 = 0;
                visualTransformation4 = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue24, composer, i6);
            String label4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getLabel();
            boolean zIsEnabled4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isEnabled();
            boolean zIsReadOnly4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isReadOnly();
            boolean zIsFocused4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isFocused();
            boolean hasRequiredFieldError4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getHasRequiredFieldError();
            FormFieldValidationError validationError4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getValidationError();
            String message4 = validationError4 != null ? validationError4.getMessage() : null;
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getHasRequiredFieldError()) {
                warningOrange4 = ColorKt.getRed();
            } else {
                warningOrange4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            final boolean z9 = false;
            final Color color4 = null;
            final KeyboardOptions keyboardOptions4 = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter4 = null;
            final Function2 function10 = null;
            final Function1 function11 = null;
            final Function2 function12 = null;
            final String str20 = str4;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierM2095width3ABfNKs2, fM9424constructorimpl4, null, label4, textBoxLabelPosition4, null, zIsEnabled4, zIsReadOnly4, zIsFocused4, hasRequiredFieldError4, message4, warningOrange4, sp4, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11400invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11400invoke8Feqmps(float f, Composer composer2, int i13) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel6;
                    KeyboardOptions keyboardOptions5;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i13 & 17) != 16, i13 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i13, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl4);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl4;
                    FocusRequester focusRequester5 = focusRequester4;
                    FormFieldPropertyViewModel formFieldPropertyViewModel7 = zip;
                    final String str21 = str20;
                    final long j2 = jFormFieldInitialSelection4;
                    final boolean z10 = z8;
                    boolean z11 = z9;
                    Color color5 = color4;
                    int i14 = iM9282getStarte0LSkKk4;
                    KeyboardOptions keyboardOptions6 = keyboardOptions4;
                    final VisualTransformation visualTransformation11 = visualTransformation4;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter5 = cCCDecimalNumberFormatter4;
                    final State state8 = state3;
                    final Function2 function13 = function10;
                    final Function1 function14 = function11;
                    Function2 function15 = function12;
                    final MutableState mutableState18 = mutableState16;
                    final MutableState mutableState19 = mutableState15;
                    final MutableState mutableState20 = mutableState2;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor4);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester5);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance = composer2.changedInstance(formFieldPropertyViewModel7) | composer2.changed(str21) | composer2.changed(j2) | composer2.changed(z10);
                    Object objRememberedValue25 = composer2.rememberedValue();
                    if (zChangedInstance || objRememberedValue25 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                        objRememberedValue25 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$3.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel6.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState18)) {
                                    MutableState mutableState21 = mutableState19;
                                    mutableState21.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState21), str21, j2, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState20, z10);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState20, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState18, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue25);
                    } else {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue25);
                    boolean zIsEnabled5 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isEnabled();
                    boolean zIsReadOnly5 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError5 = z11 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getHasRequiredFieldError();
                    boolean z12 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isMultiLine();
                    boolean z13 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly() || color5 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color5.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i14, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions6 == null) {
                        keyboardOptions5 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions5 = keyboardOptions6;
                    }
                    VisualTransformation none = visualTransformation11 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation11;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel8 = formFieldPropertyViewModel6;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly() || color5 == null) ? ColorKt.getLightText() : color5.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(cCCDecimalNumberFormatter5) | composer2.changed(state8) | composer2.changed(function13) | composer2.changed(function14) | composer2.changedInstance(formFieldPropertyViewModel8) | composer2.changed(visualTransformation11);
                    Object objRememberedValue26 = composer2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue26 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue26 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$3.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str22;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState20) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState19).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState20, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter6 = cCCDecimalNumberFormatter5;
                                String str23 = (cCCDecimalNumberFormatter6 == null || (str22 = cCCDecimalNumberFormatter6.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getDisplay())) == null) ? text : str22;
                                MutableState mutableState21 = mutableState19;
                                if (!Intrinsics.areEqual(str23, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str23);
                                }
                                mutableState21.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function16 = function13;
                                String str24 = null;
                                if (function16 == null) {
                                    Function1 function17 = function14;
                                    if (function17 != null) {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default = StringsKt.replace$default(str23, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str24 = (String) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str24 = (String) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str24 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str24 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str24 = (String) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str24 = (String) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else {
                                            if (String.class != String.class) {
                                            }
                                            function17.invoke(str23);
                                        }
                                        str23 = str24;
                                        function17.invoke(str23);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(String.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str23, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            str24 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            str24 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            str24 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            str24 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            str24 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            str24 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (String.class == String.class) {
                                        str24 = str23;
                                    }
                                    function16.invoke(str24, str23);
                                }
                                String strFormFieldText5 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel8.getModel().getValue(), visualTransformation11);
                                if (Intrinsics.areEqual(strFormFieldText5, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState19).getText())) {
                                    return;
                                }
                                MutableState mutableState22 = mutableState19;
                                mutableState22.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState22), strFormFieldText5));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue26);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue26, modifierOnFocusChanged, zIsEnabled5, zIsReadOnly5, false, textStyle, null, null, null, function15, null, null, null, hasRequiredFieldError5, none, keyboardOptions5, null, z12, 0, 0, true, z13, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final FormFieldPropertyViewModel<String> claimNumber = tLValuationClaimViewModel.getClaimNumber();
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            final float fM9424constructorimpl5 = Dp.m9424constructorimpl(38.0f);
            final int iM9282getStarte0LSkKk5 = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition5 = TextBoxLabelPosition.Top;
            long sp5 = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue25 = composer.rememberedValue();
            if (objRememberedValue25 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue25 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue25);
            }
            final FocusRequester focusRequester5 = (FocusRequester) objRememberedValue25;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final State stateCollectAsState5 = SnapshotStateKt.collectAsState(claimNumber.getModel(), null, composer, 0, 1);
            String strFormFieldText5 = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState5), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager5 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, str19);
            Object objConsume5 = composer.consume(localFocusManager5);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager5 = (FocusManager) objConsume5;
            final long jFormFieldInitialSelection5 = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState5), strFormFieldText5);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue26 = composer.rememberedValue();
            if (objRememberedValue26 == Composer.INSTANCE.getEmpty()) {
                i7 = 2;
                objRememberedValue26 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText5, strFormFieldText5.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection5, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue26);
            } else {
                i7 = 2;
            }
            final MutableState mutableState18 = (MutableState) objRememberedValue26;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue27 = composer.rememberedValue();
            if (objRememberedValue27 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue27 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i7, null);
                composer.updateRememberedValue(objRememberedValue27);
            }
            final MutableState mutableState19 = (MutableState) objRememberedValue27;
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean z10 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk5, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk5, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue28 = composer.rememberedValue();
            if (objRememberedValue28 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue28 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i7, null);
                composer.updateRememberedValue(objRememberedValue28);
            }
            final MutableState mutableState20 = (MutableState) objRememberedValue28;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf5 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState20));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue29 = composer.rememberedValue();
            if (objRememberedValue29 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue29 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState20, null);
                composer.updateRememberedValue(objRememberedValue29);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf5, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue29, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda5 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState5);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            boolean zChanged5 = composer.changed(strFormFieldText5) | composer.changed(stateCollectAsState5) | composer.changedInstance(focusManager5) | composer.changedInstance(claimNumber) | composer.changed((Object) null);
            Object objRememberedValue30 = composer.rememberedValue();
            if (zChanged5 || objRememberedValue30 == Composer.INSTANCE.getEmpty()) {
                visualTransformation5 = null;
                Object formFieldTextFieldViewKt$FormFieldTextFieldView$2$3 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(strFormFieldText5, focusManager5, claimNumber, null, stateCollectAsState5, mutableState18, null);
                strFormFieldText5 = strFormFieldText5;
                obj2 = (Function2) formFieldTextFieldViewKt$FormFieldTextFieldView$2$3;
                composer.updateRememberedValue(obj2);
            } else {
                obj2 = objRememberedValue30;
                visualTransformation5 = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda5, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) obj2, composer, 0);
            String label5 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState5).getLabel();
            boolean zIsEnabled5 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState5).isEnabled();
            boolean zIsReadOnly5 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState5).isReadOnly();
            boolean zIsFocused5 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState5).isFocused();
            boolean hasRequiredFieldError5 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState5).getHasRequiredFieldError();
            FormFieldValidationError validationError5 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState5).getValidationError();
            String message5 = validationError5 != null ? validationError5.getMessage() : null;
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState5).getHasRequiredFieldError()) {
                warningOrange5 = ColorKt.getRed();
            } else {
                warningOrange5 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState5).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            long j2 = warningOrange5;
            final String str21 = strFormFieldText5;
            final boolean z11 = false;
            final Color color5 = null;
            final KeyboardOptions keyboardOptions5 = null;
            final VisualTransformation visualTransformation11 = visualTransformation5;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter5 = null;
            final Function2 function13 = null;
            final Function1 function14 = null;
            final Function2 function15 = null;
            final boolean z12 = z10;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(companion3, fM9424constructorimpl5, null, label5, textBoxLabelPosition5, null, zIsEnabled5, zIsReadOnly5, zIsFocused5, hasRequiredFieldError5, message5, j2, sp5, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11395invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11395invoke8Feqmps(float f, Composer composer2, int i13) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel6;
                    KeyboardOptions keyboardOptions6;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i13 & 17) != 16, i13 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i13, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl5);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl5;
                    FocusRequester focusRequester6 = focusRequester5;
                    FormFieldPropertyViewModel formFieldPropertyViewModel7 = claimNumber;
                    final String str22 = str21;
                    final long j3 = jFormFieldInitialSelection5;
                    final boolean z13 = z12;
                    boolean z14 = z11;
                    Color color6 = color5;
                    int i14 = iM9282getStarte0LSkKk5;
                    KeyboardOptions keyboardOptions7 = keyboardOptions5;
                    final VisualTransformation visualTransformation12 = visualTransformation11;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter6 = cCCDecimalNumberFormatter5;
                    final State state8 = stateCollectAsState5;
                    final Function2 function16 = function13;
                    final Function1 function17 = function14;
                    Function2 function18 = function15;
                    final MutableState mutableState21 = mutableState19;
                    final MutableState mutableState22 = mutableState18;
                    final MutableState mutableState23 = mutableState20;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor4);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester6);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance = composer2.changedInstance(formFieldPropertyViewModel7) | composer2.changed(str22) | composer2.changed(j3) | composer2.changed(z13);
                    Object objRememberedValue31 = composer2.rememberedValue();
                    if (zChangedInstance || objRememberedValue31 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                        objRememberedValue31 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$2.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel6.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState21)) {
                                    MutableState mutableState24 = mutableState22;
                                    mutableState24.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState24), str22, j3, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState23, z13);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState23, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState21, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue31);
                    } else {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue31);
                    boolean zIsEnabled6 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isEnabled();
                    boolean zIsReadOnly6 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError6 = z14 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getHasRequiredFieldError();
                    boolean z15 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isMultiLine();
                    boolean z16 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly() || color6 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color6.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i14, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions7 == null) {
                        keyboardOptions6 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions6 = keyboardOptions7;
                    }
                    VisualTransformation none = visualTransformation12 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation12;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel8 = formFieldPropertyViewModel6;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly() || color6 == null) ? ColorKt.getLightText() : color6.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(cCCDecimalNumberFormatter6) | composer2.changed(state8) | composer2.changed(function16) | composer2.changed(function17) | composer2.changedInstance(formFieldPropertyViewModel8) | composer2.changed(visualTransformation12);
                    Object objRememberedValue32 = composer2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue32 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue32 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$2.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str23;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState23) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState22).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState23, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter7 = cCCDecimalNumberFormatter6;
                                String str24 = (cCCDecimalNumberFormatter7 == null || (str23 = cCCDecimalNumberFormatter7.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getDisplay())) == null) ? text : str23;
                                MutableState mutableState24 = mutableState22;
                                if (!Intrinsics.areEqual(str24, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str24);
                                }
                                mutableState24.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function19 = function16;
                                String str25 = null;
                                if (function19 == null) {
                                    Function1 function20 = function17;
                                    if (function20 != null) {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default = StringsKt.replace$default(str24, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str25 = (String) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str25 = (String) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str25 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str25 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str25 = (String) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str25 = (String) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else {
                                            if (String.class != String.class) {
                                            }
                                            function20.invoke(str24);
                                        }
                                        str24 = str25;
                                        function20.invoke(str24);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(String.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str24, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            str25 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            str25 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            str25 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            str25 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            str25 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            str25 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (String.class == String.class) {
                                        str25 = str24;
                                    }
                                    function19.invoke(str25, str24);
                                }
                                String strFormFieldText6 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel8.getModel().getValue(), visualTransformation12);
                                if (Intrinsics.areEqual(strFormFieldText6, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState22).getText())) {
                                    return;
                                }
                                MutableState mutableState25 = mutableState22;
                                mutableState25.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState25), strFormFieldText6));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue32);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue32, modifierOnFocusChanged, zIsEnabled6, zIsReadOnly6, false, textStyle, null, null, null, function18, null, null, null, hasRequiredFieldError6, none, keyboardOptions6, null, z15, 0, 0, true, z16, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
            }, composer, 54), null, null, composer, 0, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_6 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion4 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, companion4);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1093075738, "C185@7641L37,182@7461L239,190@7900L36,187@7721L237:TLValuationClaimView.kt#7ryzmz");
            FormFieldPropertyViewModel<String> adjusterFirstName = tLValuationClaimViewModel.getAdjusterFirstName();
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 796028785, "CC(remember):TLValuationClaimView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(tLValuationClaimViewModel);
            Object objRememberedValue31 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue31 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue31 = (KFunction) new TLValuationClaimViewKt$TLValuationClaimView$4$1$1$2$1$1(tLValuationClaimViewModel);
                composer.updateRememberedValue(objRememberedValue31);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            final Function1 function16 = (Function1) ((KFunction) objRememberedValue31);
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            final float fM9424constructorimpl6 = Dp.m9424constructorimpl(38.0f);
            final int iM9282getStarte0LSkKk6 = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition6 = TextBoxLabelPosition.Top;
            long sp6 = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue32 = composer.rememberedValue();
            if (objRememberedValue32 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue32 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue32);
            }
            final FocusRequester focusRequester6 = (FocusRequester) objRememberedValue32;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final State stateCollectAsState6 = SnapshotStateKt.collectAsState(adjusterFirstName.getModel(), null, composer, 0, 1);
            String strFormFieldText6 = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState6), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager6 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, str19);
            Object objConsume6 = composer.consume(localFocusManager6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager6 = (FocusManager) objConsume6;
            final long jFormFieldInitialSelection6 = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState6), strFormFieldText6);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue33 = composer.rememberedValue();
            if (objRememberedValue33 == Composer.INSTANCE.getEmpty()) {
                i8 = 2;
                objRememberedValue33 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText6, strFormFieldText6.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection6, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue33);
            } else {
                i8 = 2;
            }
            MutableState mutableState21 = (MutableState) objRememberedValue33;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue34 = composer.rememberedValue();
            if (objRememberedValue34 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue34 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i8, null);
                composer.updateRememberedValue(objRememberedValue34);
            }
            final MutableState mutableState22 = (MutableState) objRememberedValue34;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final boolean z13 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk6, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk6, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue35 = composer.rememberedValue();
            if (objRememberedValue35 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i8, null);
                composer.updateRememberedValue(objMutableStateOf$default2);
                objRememberedValue35 = objMutableStateOf$default2;
            }
            final MutableState mutableState23 = (MutableState) objRememberedValue35;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf6 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState23));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue36 = composer.rememberedValue();
            if (objRememberedValue36 == Composer.INSTANCE.getEmpty()) {
                Object obj6 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState23, null);
                composer.updateRememberedValue(obj6);
                str5 = null;
                objRememberedValue36 = obj6;
            } else {
                str5 = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf6, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue36, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda6 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState6);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            boolean zChanged6 = composer.changed(strFormFieldText6) | composer.changed(stateCollectAsState6) | composer.changedInstance(focusManager6) | composer.changedInstance(adjusterFirstName) | composer.changed((Object) null);
            Object objRememberedValue37 = composer.rememberedValue();
            if (zChanged6 || objRememberedValue37 == Composer.INSTANCE.getEmpty()) {
                mutableState3 = mutableState21;
                str6 = strFormFieldText6;
                formFieldPropertyViewModel3 = adjusterFirstName;
                visualTransformation6 = null;
                objRememberedValue37 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(strFormFieldText6, focusManager6, adjusterFirstName, null, stateCollectAsState6, mutableState3, null);
                composer.updateRememberedValue(objRememberedValue37);
            } else {
                formFieldPropertyViewModel3 = adjusterFirstName;
                str6 = strFormFieldText6;
                mutableState3 = mutableState21;
                visualTransformation6 = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda6, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue37, composer, 0);
            String label6 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState6).getLabel();
            boolean zIsEnabled6 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState6).isEnabled();
            boolean zIsReadOnly6 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState6).isReadOnly();
            boolean zIsFocused6 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState6).isFocused();
            boolean hasRequiredFieldError6 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState6).getHasRequiredFieldError();
            FormFieldValidationError validationError6 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState6).getValidationError();
            String message6 = validationError6 != null ? validationError6.getMessage() : str5;
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState6).getHasRequiredFieldError()) {
                warningOrange6 = ColorKt.getRed();
            } else {
                warningOrange6 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState6).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            final boolean z14 = false;
            final Color color6 = null;
            final KeyboardOptions keyboardOptions6 = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter6 = null;
            final Function2 function17 = null;
            final Function2 function18 = null;
            final MutableState mutableState24 = mutableState3;
            final String str22 = str6;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierWeight$default2, fM9424constructorimpl6, null, label6, textBoxLabelPosition6, null, zIsEnabled6, zIsReadOnly6, zIsFocused6, hasRequiredFieldError6, message6, warningOrange6, sp6, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$1$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11401invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11401invoke8Feqmps(float f, Composer composer2, int i13) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel6;
                    KeyboardOptions keyboardOptions7;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i13 & 17) != 16, i13 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i13, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl6);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl6;
                    FocusRequester focusRequester7 = focusRequester6;
                    FormFieldPropertyViewModel formFieldPropertyViewModel7 = formFieldPropertyViewModel3;
                    final String str23 = str22;
                    final long j3 = jFormFieldInitialSelection6;
                    final boolean z15 = z13;
                    boolean z16 = z14;
                    Color color7 = color6;
                    int i14 = iM9282getStarte0LSkKk6;
                    KeyboardOptions keyboardOptions8 = keyboardOptions6;
                    final VisualTransformation visualTransformation12 = visualTransformation6;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter7 = cCCDecimalNumberFormatter6;
                    final State state8 = stateCollectAsState6;
                    final Function2 function19 = function17;
                    final Function1 function20 = function16;
                    Function2 function21 = function18;
                    final MutableState mutableState25 = mutableState22;
                    final MutableState mutableState26 = mutableState24;
                    final MutableState mutableState27 = mutableState23;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor5);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester7);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(formFieldPropertyViewModel7) | composer2.changed(str23) | composer2.changed(j3) | composer2.changed(z15);
                    Object objRememberedValue38 = composer2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue38 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                        objRememberedValue38 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$1$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel6.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState25)) {
                                    MutableState mutableState28 = mutableState26;
                                    mutableState28.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState28), str23, j3, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState27, z15);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState27, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState25, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue38);
                    } else {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue38);
                    boolean zIsEnabled7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isEnabled();
                    boolean zIsReadOnly7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError7 = z16 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getHasRequiredFieldError();
                    boolean z17 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isMultiLine();
                    boolean z18 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly() || color7 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color7.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i14, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions8 == null) {
                        keyboardOptions7 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions7 = keyboardOptions8;
                    }
                    VisualTransformation none = visualTransformation12 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation12;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel8 = formFieldPropertyViewModel6;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly() || color7 == null) ? ColorKt.getLightText() : color7.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance3 = composer2.changedInstance(cCCDecimalNumberFormatter7) | composer2.changed(state8) | composer2.changed(function19) | composer2.changed(function20) | composer2.changedInstance(formFieldPropertyViewModel8) | composer2.changed(visualTransformation12);
                    Object objRememberedValue39 = composer2.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue39 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue39 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$1$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str24;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState27) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState26).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState27, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter8 = cCCDecimalNumberFormatter7;
                                String str25 = (cCCDecimalNumberFormatter8 == null || (str24 = cCCDecimalNumberFormatter8.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getDisplay())) == null) ? text : str24;
                                MutableState mutableState28 = mutableState26;
                                if (!Intrinsics.areEqual(str25, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str25);
                                }
                                mutableState28.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function22 = function19;
                                String str26 = null;
                                if (function22 == null) {
                                    Function1 function23 = function20;
                                    if (function23 != null) {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default = StringsKt.replace$default(str25, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str26 = (String) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str26 = (String) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str26 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str26 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str26 = (String) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str26 = (String) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else {
                                            if (String.class != String.class) {
                                            }
                                            function23.invoke(str25);
                                        }
                                        str25 = str26;
                                        function23.invoke(str25);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(String.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str25, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            str26 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            str26 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            str26 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            str26 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            str26 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            str26 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (String.class == String.class) {
                                        str26 = str25;
                                    }
                                    function22.invoke(str26, str25);
                                }
                                String strFormFieldText7 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel8.getModel().getValue(), visualTransformation12);
                                if (Intrinsics.areEqual(strFormFieldText7, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState26).getText())) {
                                    return;
                                }
                                MutableState mutableState29 = mutableState26;
                                mutableState29.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState29), strFormFieldText7));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue39);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue39, modifierOnFocusChanged, zIsEnabled7, zIsReadOnly7, false, textStyle, null, null, null, function21, null, null, null, hasRequiredFieldError7, none, keyboardOptions7, null, z17, 0, 0, true, z18, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
            }, composer, 54), null, null, composer, 0, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldPropertyViewModel<String> adjusterLastName = tLValuationClaimViewModel.getAdjusterLastName();
            Modifier modifierWeight$default3 = RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 796037072, "CC(remember):TLValuationClaimView.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(tLValuationClaimViewModel);
            Object objRememberedValue38 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue38 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue38 = (KFunction) new TLValuationClaimViewKt$TLValuationClaimView$4$1$1$2$2$1(tLValuationClaimViewModel);
                composer.updateRememberedValue(objRememberedValue38);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            final Function1 function19 = (Function1) ((KFunction) objRememberedValue38);
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            final float fM9424constructorimpl7 = Dp.m9424constructorimpl(38.0f);
            final int iM9282getStarte0LSkKk7 = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition7 = TextBoxLabelPosition.Top;
            long sp7 = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue39 = composer.rememberedValue();
            if (objRememberedValue39 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue39 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue39);
            }
            final FocusRequester focusRequester7 = (FocusRequester) objRememberedValue39;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final State stateCollectAsState7 = SnapshotStateKt.collectAsState(adjusterLastName.getModel(), null, composer, 0, 1);
            String strFormFieldText7 = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState7), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager7 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, str19);
            Object objConsume7 = composer.consume(localFocusManager7);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager7 = (FocusManager) objConsume7;
            final long jFormFieldInitialSelection7 = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState7), strFormFieldText7);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue40 = composer.rememberedValue();
            if (objRememberedValue40 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText7, strFormFieldText7.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection7, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objMutableStateOf$default3);
                objRememberedValue40 = objMutableStateOf$default3;
                i9 = 2;
            } else {
                i9 = 2;
            }
            final MutableState mutableState25 = (MutableState) objRememberedValue40;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue41 = composer.rememberedValue();
            if (objRememberedValue41 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i9, null);
                composer.updateRememberedValue(objMutableStateOf$default4);
                objRememberedValue41 = objMutableStateOf$default4;
            }
            final MutableState mutableState26 = (MutableState) objRememberedValue41;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final boolean z15 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk7, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk7, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue42 = composer.rememberedValue();
            if (objRememberedValue42 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i9, null);
                composer.updateRememberedValue(objMutableStateOf$default5);
                objRememberedValue42 = objMutableStateOf$default5;
            }
            final MutableState mutableState27 = (MutableState) objRememberedValue42;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf7 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState27));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue43 = composer.rememberedValue();
            if (objRememberedValue43 == Composer.INSTANCE.getEmpty()) {
                Object obj7 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState27, null);
                composer.updateRememberedValue(obj7);
                str7 = null;
                objRememberedValue43 = obj7;
            } else {
                str7 = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf7, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue43, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState7);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            boolean zChanged7 = composer.changed(strFormFieldText7) | composer.changed(stateCollectAsState7) | composer.changedInstance(focusManager7) | composer.changedInstance(adjusterLastName) | composer.changed((Object) null);
            Object objRememberedValue44 = composer.rememberedValue();
            if (zChanged7 || objRememberedValue44 == Composer.INSTANCE.getEmpty()) {
                str8 = strFormFieldText7;
                formFieldPropertyViewModel4 = adjusterLastName;
                visualTransformation7 = null;
                objRememberedValue44 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str8, focusManager7, adjusterLastName, null, stateCollectAsState7, mutableState25, null);
                composer.updateRememberedValue(objRememberedValue44);
            } else {
                formFieldPropertyViewModel4 = adjusterLastName;
                str8 = strFormFieldText7;
                visualTransformation7 = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda7, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue44, composer, 0);
            String label7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState7).getLabel();
            boolean zIsEnabled7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState7).isEnabled();
            boolean zIsReadOnly7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState7).isReadOnly();
            boolean zIsFocused7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState7).isFocused();
            boolean hasRequiredFieldError7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState7).getHasRequiredFieldError();
            FormFieldValidationError validationError7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState7).getValidationError();
            String message7 = validationError7 != null ? validationError7.getMessage() : str7;
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState7).getHasRequiredFieldError()) {
                warningOrange7 = ColorKt.getRed();
            } else {
                warningOrange7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState7).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            final boolean z16 = false;
            final Color color7 = null;
            final KeyboardOptions keyboardOptions7 = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter7 = null;
            final Function2 function20 = null;
            final Function2 function21 = null;
            final String str23 = str8;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierWeight$default3, fM9424constructorimpl7, null, label7, textBoxLabelPosition7, null, zIsEnabled7, zIsReadOnly7, zIsFocused7, hasRequiredFieldError7, message7, warningOrange7, sp7, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$1$$inlined$FormFieldTextFieldView-wUVbmXQ$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11402invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11402invoke8Feqmps(float f, Composer composer2, int i13) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel6;
                    KeyboardOptions keyboardOptions8;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i13 & 17) != 16, i13 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i13, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl7);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl7;
                    FocusRequester focusRequester8 = focusRequester7;
                    FormFieldPropertyViewModel formFieldPropertyViewModel7 = formFieldPropertyViewModel4;
                    final String str24 = str23;
                    final long j3 = jFormFieldInitialSelection7;
                    final boolean z17 = z15;
                    boolean z18 = z16;
                    Color color8 = color7;
                    int i14 = iM9282getStarte0LSkKk7;
                    KeyboardOptions keyboardOptions9 = keyboardOptions7;
                    final VisualTransformation visualTransformation12 = visualTransformation7;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter8 = cCCDecimalNumberFormatter7;
                    final State state8 = stateCollectAsState7;
                    final Function2 function22 = function20;
                    final Function1 function23 = function19;
                    Function2 function24 = function21;
                    final MutableState mutableState28 = mutableState26;
                    final MutableState mutableState29 = mutableState25;
                    final MutableState mutableState30 = mutableState27;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor5);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester8);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance3 = composer2.changedInstance(formFieldPropertyViewModel7) | composer2.changed(str24) | composer2.changed(j3) | composer2.changed(z17);
                    Object objRememberedValue45 = composer2.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue45 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                        objRememberedValue45 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$1$$inlined$FormFieldTextFieldView-wUVbmXQ$2.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel6.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState28)) {
                                    MutableState mutableState31 = mutableState29;
                                    mutableState31.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState31), str24, j3, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState30, z17);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState30, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState28, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue45);
                    } else {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue45);
                    boolean zIsEnabled8 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isEnabled();
                    boolean zIsReadOnly8 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError8 = z18 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getHasRequiredFieldError();
                    boolean z19 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isMultiLine();
                    boolean z20 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly() || color8 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color8.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i14, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions9 == null) {
                        keyboardOptions8 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions8 = keyboardOptions9;
                    }
                    VisualTransformation none = visualTransformation12 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation12;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel8 = formFieldPropertyViewModel6;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly() || color8 == null) ? ColorKt.getLightText() : color8.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance4 = composer2.changedInstance(cCCDecimalNumberFormatter8) | composer2.changed(state8) | composer2.changed(function22) | composer2.changed(function23) | composer2.changedInstance(formFieldPropertyViewModel8) | composer2.changed(visualTransformation12);
                    Object objRememberedValue46 = composer2.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue46 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue46 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$1$$inlined$FormFieldTextFieldView-wUVbmXQ$2.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str25;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState30) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState29).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState30, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter9 = cCCDecimalNumberFormatter8;
                                String str26 = (cCCDecimalNumberFormatter9 == null || (str25 = cCCDecimalNumberFormatter9.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getDisplay())) == null) ? text : str25;
                                MutableState mutableState31 = mutableState29;
                                if (!Intrinsics.areEqual(str26, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str26);
                                }
                                mutableState31.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function25 = function22;
                                String str27 = null;
                                if (function25 == null) {
                                    Function1 function26 = function23;
                                    if (function26 != null) {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default = StringsKt.replace$default(str26, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str27 = (String) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str27 = (String) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str27 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str27 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str27 = (String) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str27 = (String) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else {
                                            if (String.class != String.class) {
                                            }
                                            function26.invoke(str26);
                                        }
                                        str26 = str27;
                                        function26.invoke(str26);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(String.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str26, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            str27 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            str27 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            str27 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            str27 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            str27 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            str27 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (String.class == String.class) {
                                        str27 = str26;
                                    }
                                    function25.invoke(str27, str26);
                                }
                                String strFormFieldText8 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel8.getModel().getValue(), visualTransformation12);
                                if (Intrinsics.areEqual(strFormFieldText8, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState29).getText())) {
                                    return;
                                }
                                MutableState mutableState32 = mutableState29;
                                mutableState32.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState32), strFormFieldText8));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue46);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue46, modifierOnFocusChanged, zIsEnabled8, zIsReadOnly8, false, textStyle, null, null, null, function24, null, null, null, hasRequiredFieldError8, none, keyboardOptions8, null, z19, 0, 0, true, z20, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
            }, composer, 54), null, null, composer, 0, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_7 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion5 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_7, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer, companion5);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor5);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl5 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1390330154, "C200@8431L39,195@8073L419,205@8698L37,202@8513L244:TLValuationClaimView.kt#7ryzmz");
            FormFieldPropertyViewModel<String> adjusterPhoneNumber = tLValuationClaimViewModel.getAdjusterPhoneNumber();
            Modifier modifierWeight$default4 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
            final KeyboardOptions keyboardOptions8 = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9088getPhonePjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            PhoneNumberVisualTransformation phoneNumberVisualTransformation = new PhoneNumberVisualTransformation();
            ComposerKt.sourceInformationMarkerStart(composer, 1430333492, "CC(remember):TLValuationClaimView.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(tLValuationClaimViewModel);
            Object objRememberedValue45 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue45 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue45 = (KFunction) new TLValuationClaimViewKt$TLValuationClaimView$4$1$1$3$1$1(tLValuationClaimViewModel);
                composer.updateRememberedValue(objRememberedValue45);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            final PhoneNumberVisualTransformation phoneNumberVisualTransformation2 = phoneNumberVisualTransformation;
            final Function1 function22 = (Function1) ((KFunction) objRememberedValue45);
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            final float fM9424constructorimpl8 = Dp.m9424constructorimpl(38.0f);
            final int iM9282getStarte0LSkKk8 = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition8 = TextBoxLabelPosition.Top;
            long sp8 = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue46 = composer.rememberedValue();
            if (objRememberedValue46 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue46 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue46);
            }
            final FocusRequester focusRequester8 = (FocusRequester) objRememberedValue46;
            ComposerKt.sourceInformationMarkerEnd(composer);
            State stateCollectAsState8 = SnapshotStateKt.collectAsState(adjusterPhoneNumber.getModel(), null, composer, 0, 1);
            String strFormFieldText8 = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState8), phoneNumberVisualTransformation2);
            ProvidableCompositionLocal<FocusManager> localFocusManager8 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, str19);
            Object objConsume8 = composer.consume(localFocusManager8);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager8 = (FocusManager) objConsume8;
            final long jFormFieldInitialSelection8 = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState8), strFormFieldText8);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue47 = composer.rememberedValue();
            if (objRememberedValue47 == Composer.INSTANCE.getEmpty()) {
                TextFieldValue textFieldValue = new TextFieldValue(strFormFieldText8, strFormFieldText8.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection8, (TextRange) null, 4, (DefaultConstructorMarker) null);
                str9 = strFormFieldText8;
                i10 = 2;
                objRememberedValue47 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(textFieldValue, null, 2, null);
                composer.updateRememberedValue(objRememberedValue47);
            } else {
                str9 = strFormFieldText8;
                i10 = 2;
            }
            MutableState mutableState28 = (MutableState) objRememberedValue47;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue48 = composer.rememberedValue();
            if (objRememberedValue48 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i10, null);
                composer.updateRememberedValue(objMutableStateOf$default6);
                objRememberedValue48 = objMutableStateOf$default6;
            }
            final MutableState mutableState29 = (MutableState) objRememberedValue48;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final boolean z17 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk8, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk8, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue49 = composer.rememberedValue();
            if (objRememberedValue49 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i10, null);
                composer.updateRememberedValue(objMutableStateOf$default7);
                objRememberedValue49 = objMutableStateOf$default7;
            }
            final MutableState mutableState30 = (MutableState) objRememberedValue49;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf8 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState30));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue50 = composer.rememberedValue();
            if (objRememberedValue50 == Composer.INSTANCE.getEmpty()) {
                Object obj8 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState30, null);
                composer.updateRememberedValue(obj8);
                str10 = null;
                objRememberedValue50 = obj8;
            } else {
                str10 = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf8, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue50, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda8 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState8);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            boolean zChanged8 = composer.changed(str9) | composer.changed(stateCollectAsState8) | composer.changedInstance(focusManager8) | composer.changedInstance(adjusterPhoneNumber) | composer.changed(phoneNumberVisualTransformation2);
            Object objRememberedValue51 = composer.rememberedValue();
            if (zChanged8 || objRememberedValue51 == Composer.INSTANCE.getEmpty()) {
                state4 = stateCollectAsState8;
                str11 = "CC(remember):FormFieldTextFieldView.kt#9igjgp";
                mutableState4 = mutableState28;
                String str24 = str9;
                str12 = str24;
                formFieldPropertyViewModel5 = adjusterPhoneNumber;
                obj3 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str24, focusManager8, adjusterPhoneNumber, phoneNumberVisualTransformation2, state4, mutableState4, null);
                composer.updateRememberedValue(obj3);
            } else {
                formFieldPropertyViewModel5 = adjusterPhoneNumber;
                str12 = str9;
                str11 = "CC(remember):FormFieldTextFieldView.kt#9igjgp";
                state4 = stateCollectAsState8;
                obj3 = objRememberedValue51;
                mutableState4 = mutableState28;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda8, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) obj3, composer, 0);
            String label8 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getLabel();
            boolean zIsEnabled8 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isEnabled();
            boolean zIsReadOnly8 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isReadOnly();
            boolean zIsFocused8 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isFocused();
            boolean hasRequiredFieldError8 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getHasRequiredFieldError();
            FormFieldValidationError validationError8 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getValidationError();
            String message8 = validationError8 != null ? validationError8.getMessage() : str10;
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getHasRequiredFieldError()) {
                warningOrange8 = ColorKt.getRed();
            } else {
                warningOrange8 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            final boolean z18 = false;
            final Color color8 = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter8 = null;
            final Function2 function23 = null;
            final Function2 function24 = null;
            final State state8 = state4;
            final MutableState mutableState31 = mutableState4;
            final String str25 = str12;
            String str26 = str11;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierWeight$default4, fM9424constructorimpl8, null, label8, textBoxLabelPosition8, null, zIsEnabled8, zIsReadOnly8, zIsFocused8, hasRequiredFieldError8, message8, warningOrange8, sp8, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$2$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11403invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11403invoke8Feqmps(float f, Composer composer2, int i13) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel6;
                    KeyboardOptions keyboardOptions9;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i13 & 17) != 16, i13 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i13, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl8);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl8;
                    FocusRequester focusRequester9 = focusRequester8;
                    FormFieldPropertyViewModel formFieldPropertyViewModel7 = formFieldPropertyViewModel5;
                    final String str27 = str25;
                    final long j3 = jFormFieldInitialSelection8;
                    final boolean z19 = z17;
                    boolean z20 = z18;
                    Color color9 = color8;
                    int i14 = iM9282getStarte0LSkKk8;
                    KeyboardOptions keyboardOptions10 = keyboardOptions8;
                    final VisualTransformation visualTransformation12 = phoneNumberVisualTransformation2;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter9 = cCCDecimalNumberFormatter8;
                    final State state9 = state8;
                    final Function2 function25 = function23;
                    final Function1 function26 = function22;
                    Function2 function27 = function24;
                    final MutableState mutableState32 = mutableState29;
                    final MutableState mutableState33 = mutableState31;
                    final MutableState mutableState34 = mutableState30;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor6);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester9);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance4 = composer2.changedInstance(formFieldPropertyViewModel7) | composer2.changed(str27) | composer2.changed(j3) | composer2.changed(z19);
                    Object objRememberedValue52 = composer2.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue52 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                        objRememberedValue52 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$2$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel6.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState32)) {
                                    MutableState mutableState35 = mutableState33;
                                    mutableState35.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState35), str27, j3, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState34, z19);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState34, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState32, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue52);
                    } else {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue52);
                    boolean zIsEnabled9 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isEnabled();
                    boolean zIsReadOnly9 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError9 = z20 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getHasRequiredFieldError();
                    boolean z21 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isMultiLine();
                    boolean z22 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isReadOnly() || color9 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color9.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i14, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions10 == null) {
                        keyboardOptions9 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions9 = keyboardOptions10;
                    }
                    VisualTransformation none = visualTransformation12 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation12;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel8 = formFieldPropertyViewModel6;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isReadOnly() || color9 == null) ? ColorKt.getLightText() : color9.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance5 = composer2.changedInstance(cCCDecimalNumberFormatter9) | composer2.changed(state9) | composer2.changed(function25) | composer2.changed(function26) | composer2.changedInstance(formFieldPropertyViewModel8) | composer2.changed(visualTransformation12);
                    Object objRememberedValue53 = composer2.rememberedValue();
                    if (zChangedInstance5 || objRememberedValue53 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue53 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$2$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue2) {
                                invoke2(textFieldValue2);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str28;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState34) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState33).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState34, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter10 = cCCDecimalNumberFormatter9;
                                String str29 = (cCCDecimalNumberFormatter10 == null || (str28 = cCCDecimalNumberFormatter10.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getDisplay())) == null) ? text : str28;
                                MutableState mutableState35 = mutableState33;
                                if (!Intrinsics.areEqual(str29, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str29);
                                }
                                mutableState35.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function28 = function25;
                                String str30 = null;
                                if (function28 == null) {
                                    Function1 function29 = function26;
                                    if (function29 != null) {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default = StringsKt.replace$default(str29, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str30 = (String) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str30 = (String) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str30 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str30 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str30 = (String) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str30 = (String) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else {
                                            if (String.class != String.class) {
                                            }
                                            function29.invoke(str29);
                                        }
                                        str29 = str30;
                                        function29.invoke(str29);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(String.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str29, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            str30 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            str30 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            str30 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            str30 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            str30 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            str30 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (String.class == String.class) {
                                        str30 = str29;
                                    }
                                    function28.invoke(str30, str29);
                                }
                                String strFormFieldText9 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel8.getModel().getValue(), visualTransformation12);
                                if (Intrinsics.areEqual(strFormFieldText9, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState33).getText())) {
                                    return;
                                }
                                MutableState mutableState36 = mutableState33;
                                mutableState36.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState36), strFormFieldText9));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue53);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue53, modifierOnFocusChanged, zIsEnabled9, zIsReadOnly9, false, textStyle, null, null, null, function27, null, null, null, hasRequiredFieldError9, none, keyboardOptions9, null, z21, 0, 0, true, z22, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
            }, composer, 54), null, null, composer, 0, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            DropDownFormFieldPropertyViewModel<ModernPhoneType> adjusterPhoneType = tLValuationClaimViewModel.getAdjusterPhoneType();
            Modifier modifierWeight$default5 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1430342034, "CC(remember):TLValuationClaimView.kt#9igjgp");
            boolean zChangedInstance4 = composer.changedInstance(tLValuationClaimViewModel);
            Object objRememberedValue52 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue52 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue52 = (KFunction) new TLValuationClaimViewKt$TLValuationClaimView$4$1$1$3$2$1(tLValuationClaimViewModel);
                composer.updateRememberedValue(objRememberedValue52);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldDropDownViewKt.m10733FormFieldDropDownViewyqfXm3s(modifierWeight$default5, adjusterPhoneType, null, null, null, false, false, 0, 0.0f, (Function1) ((KFunction) objRememberedValue52), composer, 0, TypedValues.PositionType.TYPE_CURVE_FIT);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final FormFieldPropertyViewModel<String> adjusterEmail = tLValuationClaimViewModel.getAdjusterEmail();
            ComposerKt.sourceInformationMarkerStart(composer, 1926897650, "CC(remember):TLValuationClaimView.kt#9igjgp");
            boolean zChangedInstance5 = composer.changedInstance(tLValuationClaimViewModel);
            Object objRememberedValue53 = composer.rememberedValue();
            if (zChangedInstance5 || objRememberedValue53 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue53 = (KFunction) new TLValuationClaimViewKt$TLValuationClaimView$4$1$1$4$1(tLValuationClaimViewModel);
                composer.updateRememberedValue(objRememberedValue53);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            final Function1 function25 = (Function1) ((KFunction) objRememberedValue53);
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            Modifier.Companion companion6 = Modifier.INSTANCE;
            final float fM9424constructorimpl9 = Dp.m9424constructorimpl(38.0f);
            final int iM9282getStarte0LSkKk9 = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition9 = TextBoxLabelPosition.Top;
            long sp9 = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, str26);
            Object objRememberedValue54 = composer.rememberedValue();
            if (objRememberedValue54 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue54 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue54);
            }
            final FocusRequester focusRequester9 = (FocusRequester) objRememberedValue54;
            ComposerKt.sourceInformationMarkerEnd(composer);
            State stateCollectAsState9 = SnapshotStateKt.collectAsState(adjusterEmail.getModel(), null, composer, 0, 1);
            String strFormFieldText9 = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState9), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager9 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, str19);
            Object objConsume9 = composer.consume(localFocusManager9);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager9 = (FocusManager) objConsume9;
            final long jFormFieldInitialSelection9 = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState9), strFormFieldText9);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, str26);
            Object objRememberedValue55 = composer.rememberedValue();
            if (objRememberedValue55 == Composer.INSTANCE.getEmpty()) {
                i11 = 2;
                objRememberedValue55 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText9, strFormFieldText9.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection9, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue55);
            } else {
                i11 = 2;
            }
            final MutableState mutableState32 = (MutableState) objRememberedValue55;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, str26);
            Object objRememberedValue56 = composer.rememberedValue();
            if (objRememberedValue56 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i11, null);
                composer.updateRememberedValue(objMutableStateOf$default8);
                objRememberedValue56 = objMutableStateOf$default8;
            }
            final MutableState mutableState33 = (MutableState) objRememberedValue56;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final boolean z19 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk9, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk9, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, str26);
            Object objRememberedValue57 = composer.rememberedValue();
            if (objRememberedValue57 == Composer.INSTANCE.getEmpty()) {
                Object objMutableStateOf$default9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i11, null);
                composer.updateRememberedValue(objMutableStateOf$default9);
                objRememberedValue57 = objMutableStateOf$default9;
            }
            final MutableState mutableState34 = (MutableState) objRememberedValue57;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf9 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState34));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, str26);
            Object objRememberedValue58 = composer.rememberedValue();
            if (objRememberedValue58 == Composer.INSTANCE.getEmpty()) {
                Object obj9 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState34, null);
                composer.updateRememberedValue(obj9);
                objRememberedValue58 = obj9;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf9, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue58, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda9 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState9);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, str26);
            boolean zChanged9 = composer.changed(strFormFieldText9) | composer.changed(stateCollectAsState9) | composer.changedInstance(focusManager9) | composer.changedInstance(adjusterEmail) | composer.changed((Object) null);
            Object objRememberedValue59 = composer.rememberedValue();
            if (zChanged9 || objRememberedValue59 == Composer.INSTANCE.getEmpty()) {
                state5 = stateCollectAsState9;
                str13 = str19;
                str14 = strFormFieldText9;
                visualTransformation8 = null;
                objRememberedValue59 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(strFormFieldText9, focusManager9, adjusterEmail, null, state5, mutableState32, null);
                composer.updateRememberedValue(objRememberedValue59);
            } else {
                state5 = stateCollectAsState9;
                str14 = strFormFieldText9;
                str13 = str19;
                visualTransformation8 = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda9, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue59, composer, 0);
            String label9 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).getLabel();
            boolean zIsEnabled9 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).isEnabled();
            boolean zIsReadOnly9 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).isReadOnly();
            boolean zIsFocused9 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).isFocused();
            boolean hasRequiredFieldError9 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).getHasRequiredFieldError();
            FormFieldValidationError validationError9 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).getValidationError();
            String message9 = validationError9 != null ? validationError9.getMessage() : null;
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).getHasRequiredFieldError()) {
                warningOrange9 = ColorKt.getRed();
            } else {
                warningOrange9 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            final boolean z20 = false;
            final Color color9 = null;
            final KeyboardOptions keyboardOptions9 = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter9 = null;
            final Function2 function26 = null;
            final Function2 function27 = null;
            final String str27 = str14;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(companion6, fM9424constructorimpl9, null, label9, textBoxLabelPosition9, null, zIsEnabled9, zIsReadOnly9, zIsFocused9, hasRequiredFieldError9, message9, warningOrange9, sp9, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$3
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11396invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11396invoke8Feqmps(float f, Composer composer2, int i13) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel6;
                    KeyboardOptions keyboardOptions10;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i13 & 17) != 16, i13 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i13, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl9);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl9;
                    FocusRequester focusRequester10 = focusRequester9;
                    FormFieldPropertyViewModel formFieldPropertyViewModel7 = adjusterEmail;
                    final String str28 = str27;
                    final long j3 = jFormFieldInitialSelection9;
                    final boolean z21 = z19;
                    boolean z22 = z20;
                    Color color10 = color9;
                    int i14 = iM9282getStarte0LSkKk9;
                    KeyboardOptions keyboardOptions11 = keyboardOptions9;
                    final VisualTransformation visualTransformation12 = visualTransformation8;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter10 = cCCDecimalNumberFormatter9;
                    final State state9 = state5;
                    final Function2 function28 = function26;
                    final Function1 function29 = function25;
                    Function2 function30 = function27;
                    final MutableState mutableState35 = mutableState33;
                    final MutableState mutableState36 = mutableState32;
                    final MutableState mutableState37 = mutableState34;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor6);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester10);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance6 = composer2.changedInstance(formFieldPropertyViewModel7) | composer2.changed(str28) | composer2.changed(j3) | composer2.changed(z21);
                    Object objRememberedValue60 = composer2.rememberedValue();
                    if (zChangedInstance6 || objRememberedValue60 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                        objRememberedValue60 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$3.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel6.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState35)) {
                                    MutableState mutableState38 = mutableState36;
                                    mutableState38.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState38), str28, j3, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState37, z21);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState37, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState35, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue60);
                    } else {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue60);
                    boolean zIsEnabled10 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isEnabled();
                    boolean zIsReadOnly10 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError10 = z22 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getHasRequiredFieldError();
                    boolean z23 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isMultiLine();
                    boolean z24 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isReadOnly() || color10 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color10.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i14, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions11 == null) {
                        keyboardOptions10 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions10 = keyboardOptions11;
                    }
                    VisualTransformation none = visualTransformation12 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation12;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel8 = formFieldPropertyViewModel6;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isReadOnly() || color10 == null) ? ColorKt.getLightText() : color10.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance7 = composer2.changedInstance(cCCDecimalNumberFormatter10) | composer2.changed(state9) | composer2.changed(function28) | composer2.changed(function29) | composer2.changedInstance(formFieldPropertyViewModel8) | composer2.changed(visualTransformation12);
                    Object objRememberedValue61 = composer2.rememberedValue();
                    if (zChangedInstance7 || objRememberedValue61 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue61 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$3.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue2) {
                                invoke2(textFieldValue2);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str29;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState37) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState36).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState37, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter11 = cCCDecimalNumberFormatter10;
                                String str30 = (cCCDecimalNumberFormatter11 == null || (str29 = cCCDecimalNumberFormatter11.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getDisplay())) == null) ? text : str29;
                                MutableState mutableState38 = mutableState36;
                                if (!Intrinsics.areEqual(str30, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str30);
                                }
                                mutableState38.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function31 = function28;
                                String str31 = null;
                                if (function31 == null) {
                                    Function1 function32 = function29;
                                    if (function32 != null) {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default = StringsKt.replace$default(str30, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str31 = (String) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str31 = (String) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str31 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str31 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str31 = (String) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str31 = (String) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else {
                                            if (String.class != String.class) {
                                            }
                                            function32.invoke(str30);
                                        }
                                        str30 = str31;
                                        function32.invoke(str30);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(String.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str30, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            str31 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            str31 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            str31 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            str31 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            str31 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            str31 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (String.class == String.class) {
                                        str31 = str30;
                                    }
                                    function31.invoke(str31, str30);
                                }
                                String strFormFieldText10 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel8.getModel().getValue(), visualTransformation12);
                                if (Intrinsics.areEqual(strFormFieldText10, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState36).getText())) {
                                    return;
                                }
                                MutableState mutableState39 = mutableState36;
                                mutableState39.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState39), strFormFieldText10));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue61);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue61, modifierOnFocusChanged, zIsEnabled10, zIsReadOnly10, false, textStyle, null, null, null, function30, null, null, null, hasRequiredFieldError10, none, keyboardOptions10, null, z23, 0, 0, true, z24, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
            }, composer, 54), null, null, composer, 0, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            final FormFieldPropertyViewModel<String> lossType = tLValuationClaimViewModel.getLossType();
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            Modifier.Companion companion7 = Modifier.INSTANCE;
            final float fM9424constructorimpl10 = Dp.m9424constructorimpl(38.0f);
            final int iM9282getStarte0LSkKk10 = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition10 = TextBoxLabelPosition.Top;
            long sp10 = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, str26);
            Object objRememberedValue60 = composer.rememberedValue();
            if (objRememberedValue60 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue60 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue60);
            }
            final FocusRequester focusRequester10 = (FocusRequester) objRememberedValue60;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final State stateCollectAsState10 = SnapshotStateKt.collectAsState(lossType.getModel(), null, composer, 0, 1);
            String strFormFieldText10 = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState10), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager10 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, str13);
            Object objConsume10 = composer.consume(localFocusManager10);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager10 = (FocusManager) objConsume10;
            final long jFormFieldInitialSelection10 = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState10), strFormFieldText10);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, str26);
            Object objRememberedValue61 = composer.rememberedValue();
            if (objRememberedValue61 == Composer.INSTANCE.getEmpty()) {
                i12 = 2;
                objRememberedValue61 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText10, strFormFieldText10.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection10, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue61);
            } else {
                i12 = 2;
            }
            final MutableState mutableState35 = (MutableState) objRememberedValue61;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, str26);
            Object objRememberedValue62 = composer.rememberedValue();
            if (objRememberedValue62 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue62 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i12, null);
                composer.updateRememberedValue(objRememberedValue62);
            }
            final MutableState mutableState36 = (MutableState) objRememberedValue62;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final boolean z21 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk10, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk10, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, str26);
            Object objRememberedValue63 = composer.rememberedValue();
            if (objRememberedValue63 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue63 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i12, null);
                composer.updateRememberedValue(objRememberedValue63);
            }
            final MutableState mutableState37 = (MutableState) objRememberedValue63;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf10 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState37));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, str26);
            Object objRememberedValue64 = composer.rememberedValue();
            if (objRememberedValue64 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue64 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState37, null);
                composer.updateRememberedValue(objRememberedValue64);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf10, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue64, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda10 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState10);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, str26);
            boolean zChanged10 = composer.changed(strFormFieldText10) | composer.changed(stateCollectAsState10) | composer.changedInstance(focusManager10) | composer.changedInstance(lossType) | composer.changed((Object) null);
            Object objRememberedValue65 = composer.rememberedValue();
            if (zChanged10 || objRememberedValue65 == Composer.INSTANCE.getEmpty()) {
                str15 = strFormFieldText10;
                visualTransformation9 = null;
                objRememberedValue65 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str15, focusManager10, lossType, null, stateCollectAsState10, mutableState35, null);
                composer.updateRememberedValue(objRememberedValue65);
            } else {
                str15 = strFormFieldText10;
                visualTransformation9 = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda10, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue65, composer, 0);
            String label10 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState10).getLabel();
            boolean zIsEnabled10 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState10).isEnabled();
            boolean zIsReadOnly10 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState10).isReadOnly();
            boolean zIsFocused10 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState10).isFocused();
            boolean hasRequiredFieldError10 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState10).getHasRequiredFieldError();
            FormFieldValidationError validationError10 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState10).getValidationError();
            String message10 = validationError10 != null ? validationError10.getMessage() : null;
            if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState10).getHasRequiredFieldError()) {
                warningOrange10 = ColorKt.getRed();
            } else {
                warningOrange10 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState10).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            final boolean z22 = false;
            final Color color10 = null;
            final KeyboardOptions keyboardOptions10 = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter10 = null;
            final Function2 function28 = null;
            final Function1 function29 = null;
            final Function2 function30 = null;
            final String str28 = str15;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(companion7, fM9424constructorimpl10, null, label10, textBoxLabelPosition10, null, zIsEnabled10, zIsReadOnly10, zIsFocused10, hasRequiredFieldError10, message10, warningOrange10, sp10, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$4
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m11397invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m11397invoke8Feqmps(float f, Composer composer2, int i13) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel6;
                    KeyboardOptions keyboardOptions11;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i13 & 17) != 16, i13 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i13, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl10);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl10;
                    FocusRequester focusRequester11 = focusRequester10;
                    FormFieldPropertyViewModel formFieldPropertyViewModel7 = lossType;
                    final String str29 = str28;
                    final long j3 = jFormFieldInitialSelection10;
                    final boolean z23 = z21;
                    boolean z24 = z22;
                    Color color11 = color10;
                    int i14 = iM9282getStarte0LSkKk10;
                    KeyboardOptions keyboardOptions12 = keyboardOptions10;
                    final VisualTransformation visualTransformation12 = visualTransformation9;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter11 = cCCDecimalNumberFormatter10;
                    final State state9 = stateCollectAsState10;
                    final Function2 function31 = function28;
                    final Function1 function32 = function29;
                    Function2 function33 = function30;
                    final MutableState mutableState38 = mutableState36;
                    final MutableState mutableState39 = mutableState35;
                    final MutableState mutableState40 = mutableState37;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor6);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester11);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance6 = composer2.changedInstance(formFieldPropertyViewModel7) | composer2.changed(str29) | composer2.changed(j3) | composer2.changed(z23);
                    Object objRememberedValue66 = composer2.rememberedValue();
                    if (zChangedInstance6 || objRememberedValue66 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                        objRememberedValue66 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$4.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel6.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState38)) {
                                    MutableState mutableState41 = mutableState39;
                                    mutableState41.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState41), str29, j3, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState40, z23);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState40, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState38, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue66);
                    } else {
                        formFieldPropertyViewModel6 = formFieldPropertyViewModel7;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue66);
                    boolean zIsEnabled11 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isEnabled();
                    boolean zIsReadOnly11 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError11 = z24 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getHasRequiredFieldError();
                    boolean z25 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isMultiLine();
                    boolean z26 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isReadOnly() || color11 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color11.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i14, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions12 == null) {
                        keyboardOptions11 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions11 = keyboardOptions12;
                    }
                    VisualTransformation none = visualTransformation12 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation12;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel8 = formFieldPropertyViewModel6;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).isReadOnly() || color11 == null) ? ColorKt.getLightText() : color11.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance7 = composer2.changedInstance(cCCDecimalNumberFormatter11) | composer2.changed(state9) | composer2.changed(function31) | composer2.changed(function32) | composer2.changedInstance(formFieldPropertyViewModel8) | composer2.changed(visualTransformation12);
                    Object objRememberedValue67 = composer2.rememberedValue();
                    if (zChangedInstance7 || objRememberedValue67 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue67 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.claim.TLValuationClaimViewKt$TLValuationClaimView$lambda$6$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$4.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue2) {
                                invoke2(textFieldValue2);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str30;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState40) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState39).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState40, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter12 = cCCDecimalNumberFormatter11;
                                String str31 = (cCCDecimalNumberFormatter12 == null || (str30 = cCCDecimalNumberFormatter12.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state9).getDisplay())) == null) ? text : str30;
                                MutableState mutableState41 = mutableState39;
                                if (!Intrinsics.areEqual(str31, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str31);
                                }
                                mutableState41.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                Function2 function34 = function31;
                                String str32 = null;
                                if (function34 == null) {
                                    Function1 function35 = function32;
                                    if (function35 != null) {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default = StringsKt.replace$default(str31, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str32 = (String) StringsKt.toIntOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str32 = (String) StringsKt.toLongOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str32 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str32 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str32 = (String) StringsKt.toShortOrNull(strReplace$default);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str32 = (String) StringsKt.toByteOrNull(strReplace$default);
                                            }
                                        } else {
                                            if (String.class != String.class) {
                                            }
                                            function35.invoke(str31);
                                        }
                                        str31 = str32;
                                        function35.invoke(str31);
                                    }
                                } else {
                                    if (Number.class.isAssignableFrom(String.class)) {
                                        String strReplace$default2 = StringsKt.replace$default(str31, ",", "", false, 4, (Object) null);
                                        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            str32 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            str32 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            str32 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            str32 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            str32 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            str32 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                        }
                                    } else if (String.class == String.class) {
                                        str32 = str31;
                                    }
                                    function34.invoke(str32, str31);
                                }
                                String strFormFieldText11 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel8.getModel().getValue(), visualTransformation12);
                                if (Intrinsics.areEqual(strFormFieldText11, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState39).getText())) {
                                    return;
                                }
                                MutableState mutableState42 = mutableState39;
                                mutableState42.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState42), strFormFieldText11));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue67);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue67, modifierOnFocusChanged, zIsEnabled11, zIsReadOnly11, false, textStyle, null, null, null, function33, null, null, null, hasRequiredFieldError11, none, keyboardOptions11, null, z25, 0, 0, true, z26, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
            }, composer, 54), null, null, composer, 0, 1769472, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_8 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion8 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_8, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer, companion8);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor6);
            } else {
                composer.useNode();
            }
            Composer composerM5689constructorimpl6 = Updater.m5689constructorimpl(composer);
            Updater.m5697setimpl(composerM5689constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -421243898, "C220@9296L28,217@9125L221,225@9538L28,222@9367L221:TLValuationClaimView.kt#7ryzmz");
            FormFieldPropertyViewModel<LocalDateTime> lossDate = tLValuationClaimViewModel.getLossDate();
            Modifier modifierWeight$default6 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 2064626506, "CC(remember):TLValuationClaimView.kt#9igjgp");
            boolean zChangedInstance6 = composer.changedInstance(tLValuationClaimViewModel);
            Object objRememberedValue66 = composer.rememberedValue();
            if (zChangedInstance6 || objRememberedValue66 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue66 = (KFunction) new TLValuationClaimViewKt$TLValuationClaimView$4$1$1$5$1$1(tLValuationClaimViewModel);
                composer.updateRememberedValue(objRememberedValue66);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldDateViewKt.m10728FormFieldDateViewZfJ5j_A(modifierWeight$default6, null, lossDate, (Function1) ((KFunction) objRememberedValue66), composer, 0, 2);
            FormFieldPropertyViewModel<LocalDateTime> lossTime = tLValuationClaimViewModel.getLossTime();
            Modifier modifierWeight$default7 = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 2064634250, "CC(remember):TLValuationClaimView.kt#9igjgp");
            boolean zChangedInstance7 = composer.changedInstance(tLValuationClaimViewModel);
            Object objRememberedValue67 = composer.rememberedValue();
            if (zChangedInstance7 || objRememberedValue67 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue67 = (KFunction) new TLValuationClaimViewKt$TLValuationClaimView$4$1$1$5$2$1(tLValuationClaimViewModel);
                composer.updateRememberedValue(objRememberedValue67);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldTimeViewKt.FormFieldTimeView(modifierWeight$default7, lossTime, (Function1) ((KFunction) objRememberedValue67), composer, 0, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    private static final TLValuationClaimModel TLValuationClaimView$lambda$0(State<TLValuationClaimModel> state) {
        return state.getValue();
    }
}
