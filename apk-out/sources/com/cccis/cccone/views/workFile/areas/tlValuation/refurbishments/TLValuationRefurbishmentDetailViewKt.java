package com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments;

import android.app.Activity;
import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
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
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.WarningKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.ui.graphics.RectangleShapeKt;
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
import com.cccis.cccone.app.ui.compose.ComposeRememberingKt;
import com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt;
import com.cccis.cccone.app.ui.compose.component.CCCTextFieldKt;
import com.cccis.cccone.app.ui.compose.component.TextBoxLabelPosition;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldDropDownViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1;
import com.cccis.cccone.app.ui.compose.compositionLocal.LocalAppDialogCompositionKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.compose.utils.ComposeNavigationUtilsKt;
import com.cccis.cccone.app.ui.inputFilter.CCCDecimalNumberFormatter;
import com.cccis.cccone.app.ui.inputFilter.EmojiInputFilter;
import com.cccis.cccone.app.ui.inputFilter.ITextInputFilter;
import com.cccis.cccone.app.ui.inputFilter.InvalidCharacterInputFilter;
import com.cccis.cccone.app.ui.inputFilter.MaxLengthInputFilter;
import com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController;
import com.cccis.cccone.rfmobilex.tlvaluation.domainObjects.TLValuationRefurbishmentCategory;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.request.TLValuationRequestViewModel;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.DropDownFormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.framework.ui.android.ApplicationDialog;
import com.google.firebase.perf.util.Constants;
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

/* JADX INFO: compiled from: TLValuationRefurbishmentDetailView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004\u001a\u0015\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010\b\u001a%\u0010\t\u001a\u00020\u00012\b\b\u0002\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0007¢\u0006\u0002\u0010\u000e\u001a\u001b\u0010\u000f\u001a\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00010\rH\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0012²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u0084\u0002"}, d2 = {"TLValuationRefurbishmentDetailView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailViewModel;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailViewModel;Landroidx/compose/runtime/Composer;I)V", "WarningTextView", "message", "", "(Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "DeleteButtonView", Constants.ENABLE_DISABLE, "", "onClick", "Lkotlin/Function0;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "SaveButtonView", "action", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "androidApp", "model", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/refurbishments/detail/TLValuationRefurbishmentDetailModel;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationRefurbishmentDetailViewKt {
    static final Unit DeleteButtonView$lambda$1(boolean z, Function0 function0, int i, int i2, Composer composer, int i3) {
        DeleteButtonView(z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit SaveButtonView$lambda$0(Function0 function0, int i, Composer composer, int i2) {
        SaveButtonView(function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TLValuationRefurbishmentDetailView$lambda$12(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, int i, Composer composer, int i2) {
        TLValuationRefurbishmentDetailView(tLValuationRefurbishmentDetailViewModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit WarningTextView$lambda$1(String str, int i, Composer composer, int i2) {
        WarningTextView(str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TLValuationRefurbishmentDetailView(final TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, Composer composer, final int i) {
        int i2;
        Composer composer2;
        final LoadingViewController loadingViewController;
        final NavHostController navHostController;
        Context context;
        final ApplicationDialog applicationDialog;
        final TLValuationRefurbishmentDetailViewModel viewModel = tLValuationRefurbishmentDetailViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1251324494);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TLValuationRefurbishmentDetailView)N(viewModel)71@3726L16,72@3786L7,73@3829L7,74@3878L7,75@3917L7,77@3983L34,80@4068L227,80@4049L246,183@7120L255,183@7082L293,194@7427L22,194@7415L34,200@7525L174,207@7756L307,217@8065L4735,198@7455L5345:TLValuationRefurbishmentDetailView.kt#vluofu");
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
                ComposerKt.traceEventStart(-1251324494, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailView (TLValuationRefurbishmentDetailView.kt:70)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            NavHostController navHostController2 = (NavHostController) objConsume;
            ProvidableCompositionLocal<ApplicationDialog> localAppDialog = LocalAppDialogCompositionKt.getLocalAppDialog();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localAppDialog);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ApplicationDialog applicationDialog2 = (ApplicationDialog) objConsume2;
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FocusManager focusManager = (FocusManager) objConsume3;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context2 = (Context) objConsume4;
            final float fM9424constructorimpl = Dp.m9424constructorimpl(170.0f);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 68016436, "CC(remember):TLValuationRefurbishmentDetailView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 68019349, "CC(remember):TLValuationRefurbishmentDetailView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context2);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationRefurbishmentDetailViewKt.TLValuationRefurbishmentDetailView$lambda$2$0(context2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LoadingViewController loadingViewController2 = (LoadingViewController) ComposeRememberingKt.rememberDisposable((Function0) objRememberedValue2, composerStartRestartGroup, 0);
            StateFlow<Boolean> stateFlowIsActivated = viewModel.isActivated();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 68117041, "CC(remember):TLValuationRefurbishmentDetailView.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
            TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$1$1 tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$1$1RememberedValue = new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$1$1(viewModel, null);
                composerStartRestartGroup.updateRememberedValue(tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(stateFlowIsActivated, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$1$1RememberedValue, composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 68126632, "CC(remember):TLValuationRefurbishmentDetailView.kt#9igjgp");
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(viewModel) | composerStartRestartGroup.changedInstance(loadingViewController2) | composerStartRestartGroup.changedInstance(navHostController2) | composerStartRestartGroup.changedInstance(context2) | composerStartRestartGroup.changedInstance(applicationDialog2);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                loadingViewController = loadingViewController2;
                navHostController = navHostController2;
                Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationRefurbishmentDetailViewKt.TLValuationRefurbishmentDetailView$lambda$8$0(viewModel, loadingViewController, mutableState, navHostController, context2, applicationDialog2);
                    }
                };
                context = context2;
                applicationDialog = applicationDialog2;
                composerStartRestartGroup.updateRememberedValue(function0);
                objRememberedValue3 = function0;
            } else {
                loadingViewController = loadingViewController2;
                applicationDialog = applicationDialog2;
                context = context2;
                navHostController = navHostController2;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            BackHandlerKt.BackHandler(false, (Function0) objRememberedValue3, composerStartRestartGroup, 0, 1);
            Modifier.Companion companion = Modifier.INSTANCE;
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 68129920, "CC(remember):TLValuationRefurbishmentDetailView.kt#9igjgp");
            boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager);
            TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$3$1 tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$3$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance4 || tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$3$1RememberedValue = new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$3$1(context, focusManager);
                composerStartRestartGroup.updateRememberedValue(tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$3$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(companion, unit, (PointerInputEventHandler) tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$3$1RememberedValue);
            long jM6624getWhite0d7_KjU = Color.INSTANCE.m6624getWhite0d7_KjU();
            final Context context3 = context;
            final NavHostController navHostController3 = navHostController;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-19766922, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRefurbishmentDetailViewKt.TLValuationRefurbishmentDetailView$lambda$10(tLValuationRefurbishmentDetailViewModel, loadingViewController, navHostController3, context3, applicationDialog, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            viewModel = tLValuationRefurbishmentDetailViewModel;
            final ApplicationDialog applicationDialog3 = applicationDialog;
            final LoadingViewController loadingViewController3 = loadingViewController;
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m3990ScaffoldTvnljyQ(modifierPointerInput, composableLambdaRememberComposableLambda, null, null, null, 0, jM6624getWhite0d7_KjU, 0L, null, ComposableLambdaKt.rememberComposableLambda(-996482687, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TLValuationRefurbishmentDetailViewKt.TLValuationRefurbishmentDetailView$lambda$11(viewModel, fM9424constructorimpl, stateCollectAsState, loadingViewController3, navHostController3, context3, applicationDialog3, mutableState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 806879280, 444);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRefurbishmentDetailViewKt.TLValuationRefurbishmentDetailView$lambda$12(viewModel, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LoadingViewController TLValuationRefurbishmentDetailView$lambda$2$0(Context context) {
        LoadingViewController.Companion companion = LoadingViewController.INSTANCE;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        return LoadingViewController.Companion.create$default(companion, (Activity) context, TLValuationRequestViewModel.INSTANCE.getSavePromptTitle(), TLValuationRequestViewModel.INSTANCE.getSavePromptMessage(), false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void TLValuationRefurbishmentDetailView$onDismissed(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, MutableState<Boolean> mutableState, NavHostController navHostController, ApplicationDialog applicationDialog, Context context) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationRefurbishmentDetailViewModel), null, null, new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$onDismissed$1(tLValuationRefurbishmentDetailViewModel, mutableState, navHostController, applicationDialog, context, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x011e: MOVE (r8 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:24:0x011d */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x012a: MOVE (r8 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:26:0x0129 */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x0136: MOVE (r8 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:28:0x0135 */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0121: MOVE (r7 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:24:0x011d */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x012d: MOVE (r7 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:26:0x0129 */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0139: MOVE (r7 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:28:0x0135 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0123: MOVE (r13 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:24:0x011d */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x012f: MOVE (r13 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:26:0x0129 */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x013b: MOVE (r13 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:28:0x0135 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0120: MOVE (r13 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:24:0x011d */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x012c: MOVE (r13 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:26:0x0129 */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0138: MOVE (r13 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:28:0x0135 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x011d: MOVE (r13 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:24:0x011d */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0129: MOVE (r13 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:26:0x0129 */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x0135: MOVE (r13 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:28:0x0135 */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 7501. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final java.lang.Object TLValuationRefurbishmentDetailView$save(com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel r14, com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController r15, androidx.compose.runtime.MutableState<java.lang.Boolean> r16, androidx.navigation.NavHostController r17, android.content.Context r18, com.cccis.framework.ui.android.ApplicationDialog r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            Method dump skipped, instruction units count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt.TLValuationRefurbishmentDetailView$save(com.cccis.cccone.rfmobilex.tlvaluation.viewModel.refurbishments.detail.TLValuationRefurbishmentDetailViewModel, com.cccis.cccone.app.ui.views.alerts.loading.LoadingViewController, androidx.compose.runtime.MutableState, androidx.navigation.NavHostController, android.content.Context, com.cccis.framework.ui.android.ApplicationDialog, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static final Unit TLValuationRefurbishmentDetailView$save$lambda$3(LoadingViewController loadingViewController) {
        loadingViewController.show();
        return Unit.INSTANCE;
    }

    static final Unit TLValuationRefurbishmentDetailView$save$lambda$4(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, MutableState mutableState, NavHostController navHostController) {
        tLValuationRefurbishmentDetailViewModel.onResetAndDismiss();
        ComposeNavigationUtilsKt.dismiss(mutableState, navHostController);
        return Unit.INSTANCE;
    }

    static final Unit TLValuationRefurbishmentDetailView$save$lambda$5(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, LoadingViewController loadingViewController, MutableState mutableState, NavHostController navHostController, Context context, ApplicationDialog applicationDialog) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationRefurbishmentDetailViewModel), null, null, new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$save$6$1(tLValuationRefurbishmentDetailViewModel, loadingViewController, mutableState, navHostController, context, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit TLValuationRefurbishmentDetailView$save$lambda$6(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, MutableState mutableState, NavHostController navHostController) {
        tLValuationRefurbishmentDetailViewModel.onResetAndDismiss();
        ComposeNavigationUtilsKt.dismiss(mutableState, navHostController);
        return Unit.INSTANCE;
    }

    private static final void TLValuationRefurbishmentDetailView$back(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, LoadingViewController loadingViewController, MutableState<Boolean> mutableState, NavHostController navHostController, Context context, ApplicationDialog applicationDialog) {
        if (tLValuationRefurbishmentDetailViewModel.isDirty()) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationRefurbishmentDetailViewModel), null, null, new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$back$1(tLValuationRefurbishmentDetailViewModel, loadingViewController, mutableState, navHostController, context, applicationDialog, null), 3, null);
        } else {
            TLValuationRefurbishmentDetailView$onDismissed(tLValuationRefurbishmentDetailViewModel, mutableState, navHostController, applicationDialog, context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationRefurbishmentDetailView$lambda$8$0(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, LoadingViewController loadingViewController, MutableState mutableState, NavHostController navHostController, Context context, ApplicationDialog applicationDialog) {
        TLValuationRefurbishmentDetailView$back(tLValuationRefurbishmentDetailViewModel, loadingViewController, mutableState, navHostController, context, applicationDialog);
        return Unit.INSTANCE;
    }

    static final Unit TLValuationRefurbishmentDetailView$lambda$10(final TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, final LoadingViewController loadingViewController, final NavHostController navHostController, final Context context, final ApplicationDialog applicationDialog, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C214@8015L38,208@7770L283:TLValuationRefurbishmentDetailView.kt#vluofu");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-19766922, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailView.<anonymous> (TLValuationRefurbishmentDetailView.kt:208)");
            }
            String navTitle = tLValuationRefurbishmentDetailViewModel.getNavTitle();
            ComposerKt.sourceInformationMarkerStart(composer, -1816134532, "CC(remember):TLValuationRefurbishmentDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(tLValuationRefurbishmentDetailViewModel) | composer.changedInstance(loadingViewController) | composer.changedInstance(navHostController) | composer.changedInstance(context) | composer.changedInstance(applicationDialog);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationRefurbishmentDetailViewKt.TLValuationRefurbishmentDetailView$lambda$10$0$0(tLValuationRefurbishmentDetailViewModel, loadingViewController, mutableState, navHostController, context, applicationDialog);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCNavigationHeaderViewKt.m10664CCCNavigationHeaderViewV95POc(navTitle, false, true, true, true, true, 0.0f, null, (Function0) objRememberedValue, composer, 224640, 194);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationRefurbishmentDetailView$lambda$10$0$0(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, LoadingViewController loadingViewController, MutableState mutableState, NavHostController navHostController, Context context, ApplicationDialog applicationDialog) {
        TLValuationRefurbishmentDetailView$back(tLValuationRefurbishmentDetailViewModel, loadingViewController, mutableState, navHostController, context, applicationDialog);
        return Unit.INSTANCE;
    }

    static final Unit TLValuationRefurbishmentDetailView$lambda$11(final TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, float f, State state, final LoadingViewController loadingViewController, final NavHostController navHostController, final Context context, final ApplicationDialog applicationDialog, final MutableState mutableState, PaddingValues padding, Composer composer, int i) {
        int i2;
        String str;
        String str2;
        int i3;
        String str3;
        State state2;
        String message;
        long warningOrange;
        final State state3;
        final VisualTransformation visualTransformation;
        long warningOrange2;
        int i4;
        final State state4;
        char c;
        final VisualTransformation visualTransformation2;
        long warningOrange3;
        String str4;
        int i5;
        String str5;
        State state5;
        final FormFieldPropertyViewModel<Integer> formFieldPropertyViewModel;
        final VisualTransformation visualTransformation3;
        long warningOrange4;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)219@8087L4707:TLValuationRefurbishmentDetailView.kt#vluofu");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(padding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-996482687, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailView.<anonymous> (TLValuationRefurbishmentDetailView.kt:219)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1130947165, "C230@8554L21,220@8139L4645:TLValuationRefurbishmentDetailView.kt#vluofu");
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(PaddingKt.m2047paddingqDBjuR0(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(Dp.m9424constructorimpl(20.0f) + padding.getTop()), Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(20.0f)), 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(spaceBetween, Alignment.INSTANCE.getStart(), composer, 6);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1290615421, "C232@8609L2833,296@11460L1310:TLValuationRefurbishmentDetailView.kt#vluofu");
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(30.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2078537285, "C235@8822L41,233@8689L196,286@11033L391:TLValuationRefurbishmentDetailView.kt#vluofu");
            DropDownFormFieldPropertyViewModel<TLValuationRefurbishmentCategory> refurbishmentCategory = tLValuationRefurbishmentDetailViewModel.getRefurbishmentCategory();
            ComposerKt.sourceInformationMarkerStart(composer, 344145816, "CC(remember):TLValuationRefurbishmentDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(tLValuationRefurbishmentDetailViewModel);
            TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$1$1 tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$1$1RememberedValue = composer.rememberedValue();
            if (zChangedInstance || tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$1$1RememberedValue = new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$1$1(tLValuationRefurbishmentDetailViewModel);
                composer.updateRememberedValue(tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FormFieldDropDownViewKt.m10733FormFieldDropDownViewyqfXm3s(null, refurbishmentCategory, null, null, null, false, false, 0, 0.0f, (Function1) ((KFunction) tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$1$1RememberedValue), composer, 0, 509);
            Composer composer2 = composer;
            if (TLValuationRefurbishmentDetailView$lambda$0(state).getPrice().isVisible()) {
                composer2.startReplaceGroup(2078728337);
                ComposerKt.sourceInformation(composer2, "241@9080L25,239@8960L226");
                FormFieldPropertyViewModel<Integer> price = tLValuationRefurbishmentDetailViewModel.getPrice();
                ComposerKt.sourceInformationMarkerStart(composer2, 344154056, "CC(remember):TLValuationRefurbishmentDetailView.kt#9igjgp");
                boolean zChangedInstance2 = composer2.changedInstance(tLValuationRefurbishmentDetailViewModel);
                TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$2$1 tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$2$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance2 || tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$2$1RememberedValue = new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$2$1(tLValuationRefurbishmentDetailViewModel);
                    composer2.updateRememberedValue(tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$2$1RememberedValue);
                }
                KFunction kFunction = (KFunction) tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$2$1RememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Dp dpM9422boximpl = Dp.m9422boximpl(f);
                final Function1 function1 = (Function1) kFunction;
                ComposerKt.sourceInformationMarkerStart(composer2, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                final float fM9424constructorimpl = Dp.m9424constructorimpl(38.0f);
                final int iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
                TextBoxLabelPosition textBoxLabelPosition = TextBoxLabelPosition.Top;
                long sp = TextUnitKt.getSp(11);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                Object objRememberedValue = composer2.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new FocusRequester();
                    composer2.updateRememberedValue(objRememberedValue);
                }
                final FocusRequester focusRequester = (FocusRequester) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                State stateCollectAsState = SnapshotStateKt.collectAsState(price.getModel(), null, composer2, 0, 1);
                String strFormFieldText = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), null);
                ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composer2.consume(localFocusManager);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FocusManager focusManager = (FocusManager) objConsume;
                final long jFormFieldInitialSelection = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), strFormFieldText);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                Object objRememberedValue2 = composer2.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    TextFieldValue textFieldValue = new TextFieldValue(strFormFieldText, strFormFieldText.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection, (TextRange) null, 4, (DefaultConstructorMarker) null);
                    str4 = strFormFieldText;
                    i5 = 2;
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(textFieldValue, null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue2);
                } else {
                    str4 = strFormFieldText;
                    i5 = 2;
                }
                final MutableState mutableState2 = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                Object objRememberedValue3 = composer2.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i5, null);
                    composer2.updateRememberedValue(mutableStateMutableStateOf$default);
                    objRememberedValue3 = mutableStateMutableStateOf$default;
                }
                final MutableState mutableState3 = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                final boolean z = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9281getRighte0LSkKk());
                ComposerKt.sourceInformationMarkerStart(composer2, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                Object objRememberedValue4 = composer2.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i5, null);
                    composer2.updateRememberedValue(objRememberedValue4);
                }
                final MutableState mutableState4 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Boolean boolValueOf = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState4));
                ComposerKt.sourceInformationMarkerStart(composer2, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1 formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue = composer2.rememberedValue();
                if (formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue = new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState4, null);
                    composer2.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue, composer2, 0);
                FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                boolean zChanged = composer2.changed(str4) | composer2.changed(stateCollectAsState) | composer2.changedInstance(focusManager) | composer2.changedInstance(price) | composer2.changed((Object) null);
                FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1 formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = composer2.rememberedValue();
                if (zChanged || formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    str5 = str4;
                    state5 = stateCollectAsState;
                    formFieldPropertyViewModel = price;
                    visualTransformation3 = null;
                    formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str5, focusManager, price, null, state5, mutableState2, null);
                    composer2.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue);
                } else {
                    formFieldPropertyViewModel = price;
                    str5 = str4;
                    state5 = stateCollectAsState;
                    visualTransformation3 = null;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue, composer2, 0);
                String label = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).getLabel();
                boolean zIsEnabled = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).isEnabled();
                boolean zIsReadOnly = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).isReadOnly();
                boolean zIsFocused = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).isFocused();
                boolean hasRequiredFieldError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).getHasRequiredFieldError();
                FormFieldValidationError validationError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).getValidationError();
                String message2 = validationError != null ? validationError.getMessage() : null;
                if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).getHasRequiredFieldError()) {
                    warningOrange4 = ColorKt.getRed();
                } else {
                    warningOrange4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state5).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
                }
                final boolean z2 = false;
                final Color color = null;
                final KeyboardOptions keyboardOptions = null;
                final CCCDecimalNumberFormatter cCCDecimalNumberFormatter = null;
                final Function2 function2 = null;
                final Function2 function3 = null;
                final String str6 = str5;
                final State state6 = state5;
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$lambda$11$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer3, Integer num) {
                        m11413invoke8Feqmps(dp.m9438unboximpl(), composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                    public final void m11413invoke8Feqmps(float f2, Composer composer3, int i6) {
                        final FormFieldPropertyViewModel formFieldPropertyViewModel2;
                        KeyboardOptions keyboardOptions2;
                        ComposerKt.sourceInformation(composer3, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                        if (!composer3.shouldExecute((i6 & 17) != 16, i6 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1649212286, i6, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                        }
                        Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        float f3 = fM9424constructorimpl;
                        FocusRequester focusRequester2 = focusRequester;
                        FormFieldPropertyViewModel formFieldPropertyViewModel3 = formFieldPropertyViewModel;
                        final String str7 = str6;
                        final long j = jFormFieldInitialSelection;
                        final boolean z3 = z;
                        boolean z4 = z2;
                        Color color2 = color;
                        int i7 = iM9282getStarte0LSkKk;
                        KeyboardOptions keyboardOptions3 = keyboardOptions;
                        final VisualTransformation visualTransformation4 = visualTransformation3;
                        final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = cCCDecimalNumberFormatter;
                        final State state7 = state6;
                        final Function2 function4 = function2;
                        final Function1 function5 = function1;
                        Function2 function6 = function3;
                        final MutableState mutableState5 = mutableState3;
                        final MutableState mutableState6 = mutableState2;
                        final MutableState mutableState7 = mutableState4;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, modifierM2076height3ABfNKs);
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
                        Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                        Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f3), focusRequester2);
                        ComposerKt.sourceInformationMarkerStart(composer3, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                        boolean zChangedInstance3 = composer3.changedInstance(formFieldPropertyViewModel3) | composer3.changed(str7) | composer3.changed(j) | composer3.changed(z3);
                        Object objRememberedValue5 = composer3.rememberedValue();
                        if (zChangedInstance3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                            objRememberedValue5 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$lambda$11$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                    invoke2(focusState);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(FocusState focusState) {
                                    Intrinsics.checkNotNullParameter(focusState, "focusState");
                                    formFieldPropertyViewModel2.onFocusChanged(focusState.isFocused());
                                    if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState5)) {
                                        MutableState mutableState8 = mutableState6;
                                        mutableState8.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState8), str7, j, (TextRange) null, 4, (Object) null));
                                        FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState7, z3);
                                    } else if (!focusState.isFocused()) {
                                        FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState7, false);
                                    }
                                    FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState5, focusState.isFocused());
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue5);
                        } else {
                            formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue5);
                        boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isEnabled();
                        boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isReadOnly();
                        TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                        List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getInvalidCharacterSet())});
                        boolean hasRequiredFieldError2 = z4 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getHasRequiredFieldError();
                        boolean z5 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isMultiLine();
                        boolean z6 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isMultiLine();
                        TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isReadOnly() || color2 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color2.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i7, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                        if (keyboardOptions3 == null) {
                            keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(Integer.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                        } else {
                            keyboardOptions2 = keyboardOptions3;
                        }
                        VisualTransformation none = visualTransformation4 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation4;
                        final FormFieldPropertyViewModel formFieldPropertyViewModel4 = formFieldPropertyViewModel2;
                        TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isReadOnly() || color2 == null) ? ColorKt.getLightText() : color2.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer3, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                        ComposerKt.sourceInformationMarkerStart(composer3, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                        boolean zChangedInstance4 = composer3.changedInstance(cCCDecimalNumberFormatter2) | composer3.changed(state7) | composer3.changed(function4) | composer3.changed(function5) | composer3.changedInstance(formFieldPropertyViewModel4) | composer3.changed(visualTransformation4);
                        Object objRememberedValue6 = composer3.rememberedValue();
                        if (zChangedInstance4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue6 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$lambda$11$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue2) {
                                    invoke2(textFieldValue2);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(TextFieldValue changedValue) {
                                    String str8;
                                    Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                    TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState7) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState6).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState7, false);
                                    String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                    CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                                    String str9 = (cCCDecimalNumberFormatter3 == null || (str8 = cCCDecimalNumberFormatter3.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getDisplay())) == null) ? text : str8;
                                    MutableState mutableState8 = mutableState6;
                                    if (!Intrinsics.areEqual(str9, text)) {
                                        textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str9);
                                    }
                                    mutableState8.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                    Function2 function7 = function4;
                                    Integer intOrNull = null;
                                    if (function7 == null) {
                                        Function1 function8 = function5;
                                        if (function8 != null) {
                                            if (Number.class.isAssignableFrom(Integer.class)) {
                                                String strReplace$default = StringsKt.replace$default(str9, ",", "", false, 4, (Object) null);
                                                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Integer.class);
                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                    intOrNull = StringsKt.toIntOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                    intOrNull = (Integer) StringsKt.toLongOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                    intOrNull = (Integer) StringsKt.toFloatOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                    intOrNull = (Integer) StringsKt.toDoubleOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                    intOrNull = (Integer) StringsKt.toShortOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                    intOrNull = (Integer) StringsKt.toByteOrNull(strReplace$default);
                                                }
                                            } else if (Integer.class == String.class) {
                                                intOrNull = (Integer) str9;
                                            }
                                            function8.invoke(intOrNull);
                                        }
                                    } else {
                                        if (Number.class.isAssignableFrom(Integer.class)) {
                                            String strReplace$default2 = StringsKt.replace$default(str9, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Integer.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                intOrNull = StringsKt.toIntOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                intOrNull = (Integer) StringsKt.toLongOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                intOrNull = (Integer) StringsKt.toFloatOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                intOrNull = (Integer) StringsKt.toDoubleOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                intOrNull = (Integer) StringsKt.toShortOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                intOrNull = (Integer) StringsKt.toByteOrNull(strReplace$default2);
                                            }
                                        } else if (Integer.class == String.class) {
                                            intOrNull = (Integer) str9;
                                        }
                                        function7.invoke(intOrNull, str9);
                                    }
                                    String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel4.getModel().getValue(), visualTransformation4);
                                    if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState6).getText())) {
                                        return;
                                    }
                                    MutableState mutableState9 = mutableState6;
                                    mutableState9.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState9), strFormFieldText2));
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue6);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue6, modifierOnFocusChanged, zIsEnabled2, zIsReadOnly2, false, textStyle, null, null, null, function6, null, null, null, hasRequiredFieldError2, none, keyboardOptions2, null, z5, 0, 0, true, z6, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer3, 0, 0, 48, 119159712);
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
                }, composer2, 54);
                str2 = "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7";
                i3 = 389985199;
                str = "CC(<get-current>):CompositionLocal.kt#9igjgp";
                TextBoxViewKt.m10702TextBoxViewGst9eN8(companion2, fM9424constructorimpl, dpM9422boximpl, label, textBoxLabelPosition, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message2, warningOrange4, sp, null, null, true, composableLambdaRememberComposableLambda, null, null, composer, 384, 1769472, 393216);
                composer2 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                str = "CC(<get-current>):CompositionLocal.kt#9igjgp";
                str2 = "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7";
                i3 = 389985199;
                composer2.startReplaceGroup(2078967347);
                composer2.endReplaceGroup();
            }
            if (TLValuationRefurbishmentDetailView$lambda$0(state).getNumberOfTires().isVisible()) {
                composer2.startReplaceGroup(2079059510);
                ComposerKt.sourceInformation(composer2, "249@9419L33,247@9291L317");
                final FormFieldPropertyViewModel<Short> numberOfTires = tLValuationRefurbishmentDetailViewModel.getNumberOfTires();
                ComposerKt.sourceInformationMarkerStart(composer2, 344164912, "CC(remember):TLValuationRefurbishmentDetailView.kt#9igjgp");
                boolean zChangedInstance3 = composer2.changedInstance(tLValuationRefurbishmentDetailViewModel);
                TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$3$1 tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$3$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance3 || tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$3$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$3$1RememberedValue = new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$3$1(tLValuationRefurbishmentDetailViewModel);
                    composer2.updateRememberedValue(tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$3$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierM2095width3ABfNKs = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, f);
                long sp2 = TextUnitKt.getSp(10);
                final Function1 function4 = (Function1) ((KFunction) tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$3$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer2, i3, str2);
                final float fM9424constructorimpl2 = Dp.m9424constructorimpl(38.0f);
                final int iM9282getStarte0LSkKk2 = TextAlign.INSTANCE.m9282getStarte0LSkKk();
                TextBoxLabelPosition textBoxLabelPosition2 = TextBoxLabelPosition.Top;
                ComposerKt.sourceInformationMarkerStart(composer2, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                Object objRememberedValue5 = composer2.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new FocusRequester();
                    composer2.updateRememberedValue(objRememberedValue5);
                }
                final FocusRequester focusRequester2 = (FocusRequester) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                State stateCollectAsState2 = SnapshotStateKt.collectAsState(numberOfTires.getModel(), null, composer2, 0, 1);
                final String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState2), null);
                ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, str);
                Object objConsume2 = composer2.consume(localFocusManager2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FocusManager focusManager2 = (FocusManager) objConsume2;
                final long jFormFieldInitialSelection2 = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState2), strFormFieldText2);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                Object objRememberedValue6 = composer2.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    i4 = 2;
                    objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText2, strFormFieldText2.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection2, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue6);
                } else {
                    i4 = 2;
                }
                final MutableState mutableState5 = (MutableState) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                Object objRememberedValue7 = composer2.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i4, null);
                    composer2.updateRememberedValue(objRememberedValue7);
                }
                final MutableState mutableState6 = (MutableState) objRememberedValue7;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                final boolean z3 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk2, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk2, TextAlign.INSTANCE.m9281getRighte0LSkKk());
                ComposerKt.sourceInformationMarkerStart(composer2, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                Object objRememberedValue8 = composer2.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i4, null);
                    composer2.updateRememberedValue(objRememberedValue8);
                }
                final MutableState mutableState7 = (MutableState) objRememberedValue8;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Boolean boolValueOf2 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState7));
                ComposerKt.sourceInformationMarkerStart(composer2, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1 formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue2 = composer2.rememberedValue();
                if (formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue2 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState7, null);
                    composer2.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EffectsKt.LaunchedEffect(boolValueOf2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue2, composer2, 0);
                FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState2);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                boolean zChanged2 = composer2.changed(strFormFieldText2) | composer2.changed(stateCollectAsState2) | composer2.changedInstance(focusManager2) | composer2.changedInstance(numberOfTires) | composer2.changed((Object) null);
                FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1 formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue2 = composer2.rememberedValue();
                if (zChanged2 || formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    state4 = stateCollectAsState2;
                    c = 2;
                    visualTransformation2 = null;
                    formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue2 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(strFormFieldText2, focusManager2, numberOfTires, null, state4, mutableState5, null);
                    composer2.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue2);
                } else {
                    state4 = stateCollectAsState2;
                    c = 2;
                    visualTransformation2 = null;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue2, composer2, 0);
                String label2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getLabel();
                boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isEnabled();
                boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isReadOnly();
                boolean zIsFocused2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).isFocused();
                boolean hasRequiredFieldError2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getHasRequiredFieldError();
                FormFieldValidationError validationError2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getValidationError();
                String message3 = validationError2 != null ? validationError2.getMessage() : null;
                if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getHasRequiredFieldError()) {
                    warningOrange3 = ColorKt.getRed();
                } else {
                    warningOrange3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state4).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
                }
                final boolean z4 = false;
                final Color color2 = null;
                final KeyboardOptions keyboardOptions2 = null;
                final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = null;
                final Function2 function5 = null;
                final Function2 function6 = null;
                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$lambda$11$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$2
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer3, Integer num) {
                        m11414invoke8Feqmps(dp.m9438unboximpl(), composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                    public final void m11414invoke8Feqmps(float f2, Composer composer3, int i6) {
                        final FormFieldPropertyViewModel formFieldPropertyViewModel2;
                        KeyboardOptions keyboardOptions3;
                        ComposerKt.sourceInformation(composer3, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                        if (!composer3.shouldExecute((i6 & 17) != 16, i6 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1649212286, i6, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                        }
                        Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl2);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        float f3 = fM9424constructorimpl2;
                        FocusRequester focusRequester3 = focusRequester2;
                        FormFieldPropertyViewModel formFieldPropertyViewModel3 = numberOfTires;
                        final String str7 = strFormFieldText2;
                        final long j = jFormFieldInitialSelection2;
                        final boolean z5 = z3;
                        boolean z6 = z4;
                        Color color3 = color2;
                        int i7 = iM9282getStarte0LSkKk2;
                        KeyboardOptions keyboardOptions4 = keyboardOptions2;
                        final VisualTransformation visualTransformation4 = visualTransformation2;
                        final CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                        final State state7 = state4;
                        final Function2 function7 = function5;
                        final Function1 function8 = function4;
                        Function2 function9 = function6;
                        final MutableState mutableState8 = mutableState6;
                        final MutableState mutableState9 = mutableState5;
                        final MutableState mutableState10 = mutableState7;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, modifierM2076height3ABfNKs);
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
                        Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                        Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f3), focusRequester3);
                        ComposerKt.sourceInformationMarkerStart(composer3, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                        boolean zChangedInstance4 = composer3.changedInstance(formFieldPropertyViewModel3) | composer3.changed(str7) | composer3.changed(j) | composer3.changed(z5);
                        Object objRememberedValue9 = composer3.rememberedValue();
                        if (zChangedInstance4 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                            objRememberedValue9 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$lambda$11$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$2.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                    invoke2(focusState);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(FocusState focusState) {
                                    Intrinsics.checkNotNullParameter(focusState, "focusState");
                                    formFieldPropertyViewModel2.onFocusChanged(focusState.isFocused());
                                    if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState8)) {
                                        MutableState mutableState11 = mutableState9;
                                        mutableState11.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState11), str7, j, (TextRange) null, 4, (Object) null));
                                        FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState10, z5);
                                    } else if (!focusState.isFocused()) {
                                        FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState10, false);
                                    }
                                    FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState8, focusState.isFocused());
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue9);
                        } else {
                            formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue9);
                        boolean zIsEnabled3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isEnabled();
                        boolean zIsReadOnly3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isReadOnly();
                        TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                        List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getInvalidCharacterSet())});
                        boolean hasRequiredFieldError3 = z6 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getHasRequiredFieldError();
                        boolean z7 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isMultiLine();
                        boolean z8 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isMultiLine();
                        TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isReadOnly() || color3 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color3.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i7, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                        if (keyboardOptions4 == null) {
                            keyboardOptions3 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(Short.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                        } else {
                            keyboardOptions3 = keyboardOptions4;
                        }
                        VisualTransformation none = visualTransformation4 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation4;
                        final FormFieldPropertyViewModel formFieldPropertyViewModel4 = formFieldPropertyViewModel2;
                        TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isReadOnly() || color3 == null) ? ColorKt.getLightText() : color3.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer3, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                        ComposerKt.sourceInformationMarkerStart(composer3, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                        boolean zChangedInstance5 = composer3.changedInstance(cCCDecimalNumberFormatter3) | composer3.changed(state7) | composer3.changed(function7) | composer3.changed(function8) | composer3.changedInstance(formFieldPropertyViewModel4) | composer3.changed(visualTransformation4);
                        Object objRememberedValue10 = composer3.rememberedValue();
                        if (zChangedInstance5 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue10 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$lambda$11$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$2.2
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue2) {
                                    invoke2(textFieldValue2);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(TextFieldValue changedValue) {
                                    String str8;
                                    Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                    TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState10) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState9).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState10, false);
                                    String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                    CCCDecimalNumberFormatter cCCDecimalNumberFormatter4 = cCCDecimalNumberFormatter3;
                                    String str9 = (cCCDecimalNumberFormatter4 == null || (str8 = cCCDecimalNumberFormatter4.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getDisplay())) == null) ? text : str8;
                                    MutableState mutableState11 = mutableState9;
                                    if (!Intrinsics.areEqual(str9, text)) {
                                        textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str9);
                                    }
                                    mutableState11.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                    Function2 function10 = function7;
                                    Short shortOrNull = null;
                                    if (function10 == null) {
                                        Function1 function11 = function8;
                                        if (function11 != null) {
                                            if (Number.class.isAssignableFrom(Short.class)) {
                                                String strReplace$default = StringsKt.replace$default(str9, ",", "", false, 4, (Object) null);
                                                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Short.class);
                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                    shortOrNull = (Short) StringsKt.toIntOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                    shortOrNull = (Short) StringsKt.toLongOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                    shortOrNull = (Short) StringsKt.toFloatOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                    shortOrNull = (Short) StringsKt.toDoubleOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                    shortOrNull = StringsKt.toShortOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                    shortOrNull = (Short) StringsKt.toByteOrNull(strReplace$default);
                                                }
                                            } else if (Short.class == String.class) {
                                                shortOrNull = (Short) str9;
                                            }
                                            function11.invoke(shortOrNull);
                                        }
                                    } else {
                                        if (Number.class.isAssignableFrom(Short.class)) {
                                            String strReplace$default2 = StringsKt.replace$default(str9, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Short.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                shortOrNull = (Short) StringsKt.toIntOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                shortOrNull = (Short) StringsKt.toLongOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                shortOrNull = (Short) StringsKt.toFloatOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                shortOrNull = (Short) StringsKt.toDoubleOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                shortOrNull = StringsKt.toShortOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                shortOrNull = (Short) StringsKt.toByteOrNull(strReplace$default2);
                                            }
                                        } else if (Short.class == String.class) {
                                            shortOrNull = (Short) str9;
                                        }
                                        function10.invoke(shortOrNull, str9);
                                    }
                                    String strFormFieldText3 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel4.getModel().getValue(), visualTransformation4);
                                    if (Intrinsics.areEqual(strFormFieldText3, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState9).getText())) {
                                        return;
                                    }
                                    MutableState mutableState12 = mutableState9;
                                    mutableState12.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState12), strFormFieldText3));
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue10);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue10, modifierOnFocusChanged, zIsEnabled3, zIsReadOnly3, false, textStyle, null, null, null, function9, null, null, null, hasRequiredFieldError3, none, keyboardOptions3, null, z7, 0, 0, true, z8, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer3, 0, 0, 48, 119159712);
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
                }, composer2, 54);
                str3 = "CC(remember):FormFieldTextFieldView.kt#9igjgp";
                TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierM2095width3ABfNKs, fM9424constructorimpl2, null, label2, textBoxLabelPosition2, null, zIsEnabled2, zIsReadOnly2, zIsFocused2, hasRequiredFieldError2, message3, warningOrange3, sp2, null, null, true, composableLambdaRememberComposableLambda2, null, null, composer, 6, 1769856, 393216);
                composer2 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                str3 = r15;
                composer2.startReplaceGroup(2079385971);
                composer2.endReplaceGroup();
            }
            if (TLValuationRefurbishmentDetailView$lambda$0(state).getRefurbishmentDate().isVisible()) {
                composer2.startReplaceGroup(2079479622);
                ComposerKt.sourceInformation(composer2, "258@9849L24,256@9717L237");
                FormFieldPropertyViewModel<LocalDateTime> refurbishmentDate = tLValuationRefurbishmentDetailViewModel.getRefurbishmentDate();
                ComposerKt.sourceInformationMarkerStart(composer2, 344178663, "CC(remember):TLValuationRefurbishmentDetailView.kt#9igjgp");
                boolean zChangedInstance4 = composer2.changedInstance(tLValuationRefurbishmentDetailViewModel);
                TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$4$1 tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$4$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance4 || tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$4$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$4$1RememberedValue = new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$4$1(tLValuationRefurbishmentDetailViewModel);
                    composer2.updateRememberedValue(tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$4$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FormFieldDateViewKt.m10728FormFieldDateViewZfJ5j_A(null, Dp.m9422boximpl(f), refurbishmentDate, (Function1) ((KFunction) tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$4$1RememberedValue), composer2, 48, 1);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(2079729203);
                composer2.endReplaceGroup();
            }
            if (TLValuationRefurbishmentDetailView$lambda$0(state).getRefurbishmentType().isVisible()) {
                composer2.startReplaceGroup(2079797403);
                ComposerKt.sourceInformation(composer2, "266@10200L37,264@10063L200");
                DropDownFormFieldPropertyViewModel<Integer> refurbishmentType = tLValuationRefurbishmentDetailViewModel.getRefurbishmentType();
                ComposerKt.sourceInformationMarkerStart(composer2, 344189908, "CC(remember):TLValuationRefurbishmentDetailView.kt#9igjgp");
                boolean zChangedInstance5 = composer2.changedInstance(tLValuationRefurbishmentDetailViewModel);
                TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$5$1 tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$5$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance5 || tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$5$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$5$1RememberedValue = new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$5$1(tLValuationRefurbishmentDetailViewModel);
                    composer2.updateRememberedValue(tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$5$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FormFieldDropDownViewKt.m10733FormFieldDropDownViewyqfXm3s(null, refurbishmentType, null, null, null, false, false, 0, 0.0f, (Function1) ((KFunction) tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$5$1RememberedValue), composer, 0, 509);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(2080035731);
                composer2.endReplaceGroup();
            }
            if (TLValuationRefurbishmentDetailView$lambda$0(state).getMileage().isVisible()) {
                composer2.startReplaceGroup(2080119834);
                ComposerKt.sourceInformation(composer2, "273@10484L27,271@10362L249");
                final FormFieldPropertyViewModel<Integer> mileage = tLValuationRefurbishmentDetailViewModel.getMileage();
                ComposerKt.sourceInformationMarkerStart(composer2, 344198986, "CC(remember):TLValuationRefurbishmentDetailView.kt#9igjgp");
                boolean zChangedInstance6 = composer2.changedInstance(tLValuationRefurbishmentDetailViewModel);
                TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$6$1 tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$6$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance6 || tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$6$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$6$1RememberedValue = new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$6$1(tLValuationRefurbishmentDetailViewModel);
                    composer2.updateRememberedValue(tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$6$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierM2095width3ABfNKs2 = SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, f);
                final Function1 function7 = (Function1) ((KFunction) tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$6$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer2, 389985199, str2);
                final float fM9424constructorimpl3 = Dp.m9424constructorimpl(38.0f);
                final int iM9282getStarte0LSkKk3 = TextAlign.INSTANCE.m9282getStarte0LSkKk();
                TextBoxLabelPosition textBoxLabelPosition3 = TextBoxLabelPosition.Top;
                long sp3 = TextUnitKt.getSp(11);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113651788, str3);
                Object objRememberedValue9 = composer2.rememberedValue();
                if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new FocusRequester();
                    composer2.updateRememberedValue(objRememberedValue9);
                }
                final FocusRequester focusRequester3 = (FocusRequester) objRememberedValue9;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                State stateCollectAsState3 = SnapshotStateKt.collectAsState(mileage.getModel(), null, composer2, 0, 1);
                final String strFormFieldText3 = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3), null);
                ProvidableCompositionLocal<FocusManager> localFocusManager3 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, str);
                Object objConsume3 = composer2.consume(localFocusManager3);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FocusManager focusManager3 = (FocusManager) objConsume3;
                final long jFormFieldInitialSelection3 = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3), strFormFieldText3);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113661324, str3);
                Object objRememberedValue10 = composer2.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText3, strFormFieldText3.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection3, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue10);
                }
                final MutableState mutableState8 = (MutableState) objRememberedValue10;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113669905, str3);
                Object objRememberedValue11 = composer2.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue11);
                }
                final MutableState mutableState9 = (MutableState) objRememberedValue11;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                final boolean z5 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk3, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk3, TextAlign.INSTANCE.m9281getRighte0LSkKk());
                ComposerKt.sourceInformationMarkerStart(composer2, 1113684337, str3);
                Object objRememberedValue12 = composer2.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue12);
                }
                final MutableState mutableState10 = (MutableState) objRememberedValue12;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Boolean boolValueOf3 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState10));
                ComposerKt.sourceInformationMarkerStart(composer2, 1113686758, str3);
                FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1 formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue3 = composer2.rememberedValue();
                if (formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue3 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState10, null);
                    composer2.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EffectsKt.LaunchedEffect(boolValueOf3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue3, composer2, 0);
                FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState3);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113692293, str3);
                boolean zChanged3 = composer2.changed(strFormFieldText3) | composer2.changed(stateCollectAsState3) | composer2.changedInstance(focusManager3) | composer2.changedInstance(mileage) | composer2.changed((Object) null);
                FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1 formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue3 = composer2.rememberedValue();
                if (zChanged3 || formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    state3 = stateCollectAsState3;
                    visualTransformation = null;
                    formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue3 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(strFormFieldText3, focusManager3, mileage, null, state3, mutableState8, null);
                    composer2.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue3);
                } else {
                    state3 = stateCollectAsState3;
                    visualTransformation = null;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue3, composer2, 0);
                String label3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getLabel();
                boolean zIsEnabled3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isEnabled();
                boolean zIsReadOnly3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isReadOnly();
                boolean zIsFocused3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).isFocused();
                boolean hasRequiredFieldError3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getHasRequiredFieldError();
                FormFieldValidationError validationError3 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getValidationError();
                String message4 = validationError3 != null ? validationError3.getMessage() : null;
                if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getHasRequiredFieldError()) {
                    warningOrange2 = ColorKt.getRed();
                } else {
                    warningOrange2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state3).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
                }
                final boolean z6 = false;
                final Color color3 = null;
                final KeyboardOptions keyboardOptions3 = null;
                final CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = null;
                final Function2 function8 = null;
                final Function2 function9 = null;
                TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierM2095width3ABfNKs2, fM9424constructorimpl3, null, label3, textBoxLabelPosition3, null, zIsEnabled3, zIsReadOnly3, zIsFocused3, hasRequiredFieldError3, message4, warningOrange2, sp3, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$lambda$11$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$3
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer3, Integer num) {
                        m11415invoke8Feqmps(dp.m9438unboximpl(), composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                    public final void m11415invoke8Feqmps(float f2, Composer composer3, int i6) {
                        final FormFieldPropertyViewModel formFieldPropertyViewModel2;
                        KeyboardOptions keyboardOptions4;
                        ComposerKt.sourceInformation(composer3, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                        if (!composer3.shouldExecute((i6 & 17) != 16, i6 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1649212286, i6, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                        }
                        Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl3);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        float f3 = fM9424constructorimpl3;
                        FocusRequester focusRequester4 = focusRequester3;
                        FormFieldPropertyViewModel formFieldPropertyViewModel3 = mileage;
                        final String str7 = strFormFieldText3;
                        final long j = jFormFieldInitialSelection3;
                        final boolean z7 = z5;
                        boolean z8 = z6;
                        Color color4 = color3;
                        int i7 = iM9282getStarte0LSkKk3;
                        KeyboardOptions keyboardOptions5 = keyboardOptions3;
                        final VisualTransformation visualTransformation4 = visualTransformation;
                        final CCCDecimalNumberFormatter cCCDecimalNumberFormatter4 = cCCDecimalNumberFormatter3;
                        final State state7 = state3;
                        final Function2 function10 = function8;
                        final Function1 function11 = function7;
                        Function2 function12 = function9;
                        final MutableState mutableState11 = mutableState9;
                        final MutableState mutableState12 = mutableState8;
                        final MutableState mutableState13 = mutableState10;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer3, modifierM2076height3ABfNKs);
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
                        Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                        Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f3), focusRequester4);
                        ComposerKt.sourceInformationMarkerStart(composer3, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                        boolean zChangedInstance7 = composer3.changedInstance(formFieldPropertyViewModel3) | composer3.changed(str7) | composer3.changed(j) | composer3.changed(z7);
                        Object objRememberedValue13 = composer3.rememberedValue();
                        if (zChangedInstance7 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                            formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                            objRememberedValue13 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$lambda$11$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$3.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                    invoke2(focusState);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(FocusState focusState) {
                                    Intrinsics.checkNotNullParameter(focusState, "focusState");
                                    formFieldPropertyViewModel2.onFocusChanged(focusState.isFocused());
                                    if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState11)) {
                                        MutableState mutableState14 = mutableState12;
                                        mutableState14.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState14), str7, j, (TextRange) null, 4, (Object) null));
                                        FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState13, z7);
                                    } else if (!focusState.isFocused()) {
                                        FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState13, false);
                                    }
                                    FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState11, focusState.isFocused());
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue13);
                        } else {
                            formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue13);
                        boolean zIsEnabled4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isEnabled();
                        boolean zIsReadOnly4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isReadOnly();
                        TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                        List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getInvalidCharacterSet())});
                        boolean hasRequiredFieldError4 = z8 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getHasRequiredFieldError();
                        boolean z9 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isMultiLine();
                        boolean z10 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isMultiLine();
                        TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isReadOnly() || color4 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color4.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i7, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                        if (keyboardOptions5 == null) {
                            keyboardOptions4 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(Integer.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                        } else {
                            keyboardOptions4 = keyboardOptions5;
                        }
                        VisualTransformation none = visualTransformation4 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation4;
                        final FormFieldPropertyViewModel formFieldPropertyViewModel4 = formFieldPropertyViewModel2;
                        TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).isReadOnly() || color4 == null) ? ColorKt.getLightText() : color4.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer3, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                        ComposerKt.sourceInformationMarkerStart(composer3, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                        boolean zChangedInstance8 = composer3.changedInstance(cCCDecimalNumberFormatter4) | composer3.changed(state7) | composer3.changed(function10) | composer3.changed(function11) | composer3.changedInstance(formFieldPropertyViewModel4) | composer3.changed(visualTransformation4);
                        Object objRememberedValue14 = composer3.rememberedValue();
                        if (zChangedInstance8 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue14 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$lambda$11$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$3.2
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue2) {
                                    invoke2(textFieldValue2);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(TextFieldValue changedValue) {
                                    String str8;
                                    Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                    TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState13) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState12).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState13, false);
                                    String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                    CCCDecimalNumberFormatter cCCDecimalNumberFormatter5 = cCCDecimalNumberFormatter4;
                                    String str9 = (cCCDecimalNumberFormatter5 == null || (str8 = cCCDecimalNumberFormatter5.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state7).getDisplay())) == null) ? text : str8;
                                    MutableState mutableState14 = mutableState12;
                                    if (!Intrinsics.areEqual(str9, text)) {
                                        textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str9);
                                    }
                                    mutableState14.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                    Function2 function13 = function10;
                                    Integer intOrNull = null;
                                    if (function13 == null) {
                                        Function1 function14 = function11;
                                        if (function14 != null) {
                                            if (Number.class.isAssignableFrom(Integer.class)) {
                                                String strReplace$default = StringsKt.replace$default(str9, ",", "", false, 4, (Object) null);
                                                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Integer.class);
                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                    intOrNull = StringsKt.toIntOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                    intOrNull = (Integer) StringsKt.toLongOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                    intOrNull = (Integer) StringsKt.toFloatOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                    intOrNull = (Integer) StringsKt.toDoubleOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                    intOrNull = (Integer) StringsKt.toShortOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                    intOrNull = (Integer) StringsKt.toByteOrNull(strReplace$default);
                                                }
                                            } else if (Integer.class == String.class) {
                                                intOrNull = (Integer) str9;
                                            }
                                            function14.invoke(intOrNull);
                                        }
                                    } else {
                                        if (Number.class.isAssignableFrom(Integer.class)) {
                                            String strReplace$default2 = StringsKt.replace$default(str9, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Integer.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                intOrNull = StringsKt.toIntOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                intOrNull = (Integer) StringsKt.toLongOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                intOrNull = (Integer) StringsKt.toFloatOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                intOrNull = (Integer) StringsKt.toDoubleOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                intOrNull = (Integer) StringsKt.toShortOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                intOrNull = (Integer) StringsKt.toByteOrNull(strReplace$default2);
                                            }
                                        } else if (Integer.class == String.class) {
                                            intOrNull = (Integer) str9;
                                        }
                                        function13.invoke(intOrNull, str9);
                                    }
                                    String strFormFieldText4 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel4.getModel().getValue(), visualTransformation4);
                                    if (Intrinsics.areEqual(strFormFieldText4, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState12).getText())) {
                                        return;
                                    }
                                    MutableState mutableState15 = mutableState12;
                                    mutableState15.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState15), strFormFieldText4));
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue14);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue14, modifierOnFocusChanged, zIsEnabled4, zIsReadOnly4, false, textStyle, null, null, null, function12, null, null, null, hasRequiredFieldError4, none, keyboardOptions4, null, z9, 0, 0, true, z10, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer3, 0, 0, 48, 119159712);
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
                }, composer2, 54), null, null, composer, 6, 1769472, 393216);
                composer2 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(2080380947);
                composer2.endReplaceGroup();
            }
            if (TLValuationRefurbishmentDetailView$lambda$0(state).getRefurbishmentDescription().isVisible()) {
                composer2.startReplaceGroup(2080458013);
                ComposerKt.sourceInformation(composer2, "282@10932L31,280@10793L196");
                final FormFieldPropertyViewModel<String> refurbishmentDescription = tLValuationRefurbishmentDetailViewModel.getRefurbishmentDescription();
                ComposerKt.sourceInformationMarkerStart(composer2, 344213326, "CC(remember):TLValuationRefurbishmentDetailView.kt#9igjgp");
                boolean zChangedInstance7 = composer2.changedInstance(tLValuationRefurbishmentDetailViewModel);
                TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$7$1 tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$7$1RememberedValue = composer2.rememberedValue();
                if (zChangedInstance7 || tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$7$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$7$1RememberedValue = new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$7$1(tLValuationRefurbishmentDetailViewModel);
                    composer2.updateRememberedValue(tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$7$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                final Function1 function10 = (Function1) ((KFunction) tLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$1$7$1RememberedValue);
                ComposerKt.sourceInformationMarkerStart(composer2, 389985199, str2);
                Modifier.Companion companion3 = Modifier.INSTANCE;
                final float fM9424constructorimpl4 = Dp.m9424constructorimpl(38.0f);
                final int iM9282getStarte0LSkKk4 = TextAlign.INSTANCE.m9282getStarte0LSkKk();
                TextBoxLabelPosition textBoxLabelPosition4 = TextBoxLabelPosition.Top;
                long sp4 = TextUnitKt.getSp(11);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113651788, str3);
                Object objRememberedValue13 = composer2.rememberedValue();
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue13 = new FocusRequester();
                    composer2.updateRememberedValue(objRememberedValue13);
                }
                final FocusRequester focusRequester4 = (FocusRequester) objRememberedValue13;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                State stateCollectAsState4 = SnapshotStateKt.collectAsState(refurbishmentDescription.getModel(), null, composer2, 0, 1);
                final String strFormFieldText4 = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState4), null);
                ProvidableCompositionLocal<FocusManager> localFocusManager4 = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, str);
                Object objConsume4 = composer2.consume(localFocusManager4);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FocusManager focusManager4 = (FocusManager) objConsume4;
                final long jFormFieldInitialSelection4 = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState4), strFormFieldText4);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113661324, str3);
                Object objRememberedValue14 = composer2.rememberedValue();
                if (objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue14 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText4, strFormFieldText4.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection4, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue14);
                }
                final MutableState mutableState11 = (MutableState) objRememberedValue14;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113669905, str3);
                Object objRememberedValue15 = composer2.rememberedValue();
                if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue15 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue15);
                }
                final MutableState mutableState12 = (MutableState) objRememberedValue15;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                final boolean z7 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk4, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk4, TextAlign.INSTANCE.m9281getRighte0LSkKk());
                ComposerKt.sourceInformationMarkerStart(composer2, 1113684337, str3);
                Object objRememberedValue16 = composer2.rememberedValue();
                if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue16);
                }
                final MutableState mutableState13 = (MutableState) objRememberedValue16;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Boolean boolValueOf4 = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState13));
                ComposerKt.sourceInformationMarkerStart(composer2, 1113686758, str3);
                FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1 formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue4 = composer2.rememberedValue();
                if (formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue4 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState13, null);
                    composer2.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EffectsKt.LaunchedEffect(boolValueOf4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue4, composer2, 0);
                FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState4);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113692293, str3);
                final VisualTransformation visualTransformation4 = null;
                boolean zChanged4 = composer2.changed(strFormFieldText4) | composer2.changed(stateCollectAsState4) | composer2.changedInstance(focusManager4) | composer2.changedInstance(refurbishmentDescription) | composer2.changed((Object) null);
                FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1 formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue4 = composer2.rememberedValue();
                if (zChanged4 || formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    state2 = stateCollectAsState4;
                    message = null;
                    formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue4 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(strFormFieldText4, focusManager4, refurbishmentDescription, null, state2, mutableState11, null);
                    composer2.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue4);
                } else {
                    state2 = stateCollectAsState4;
                    message = null;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda4, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue4, composer2, 0);
                String label4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getLabel();
                boolean zIsEnabled4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isEnabled();
                boolean zIsReadOnly4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly();
                boolean zIsFocused4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isFocused();
                boolean hasRequiredFieldError4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getHasRequiredFieldError();
                FormFieldValidationError validationError4 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getValidationError();
                if (validationError4 != null) {
                    message = validationError4.getMessage();
                }
                if (FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getHasRequiredFieldError()) {
                    warningOrange = ColorKt.getRed();
                } else {
                    warningOrange = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
                }
                final boolean z8 = false;
                final Color color4 = null;
                final KeyboardOptions keyboardOptions4 = null;
                final CCCDecimalNumberFormatter cCCDecimalNumberFormatter4 = null;
                final Function2 function11 = null;
                final Function2 function12 = null;
                final State state7 = state2;
                Composer composer3 = composer2;
                TextBoxViewKt.m10702TextBoxViewGst9eN8(companion3, fM9424constructorimpl4, null, label4, textBoxLabelPosition4, null, zIsEnabled4, zIsReadOnly4, zIsFocused4, hasRequiredFieldError4, message, warningOrange, sp4, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$lambda$11$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$4
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer4, Integer num) {
                        m11416invoke8Feqmps(dp.m9438unboximpl(), composer4, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                    public final void m11416invoke8Feqmps(float f2, Composer composer4, int i6) {
                        final FormFieldPropertyViewModel formFieldPropertyViewModel2;
                        KeyboardOptions keyboardOptions5;
                        ComposerKt.sourceInformation(composer4, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                        if (!composer4.shouldExecute((i6 & 17) != 16, i6 & 1)) {
                            composer4.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1649212286, i6, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                        }
                        Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl4);
                        Alignment center = Alignment.INSTANCE.getCenter();
                        float f3 = fM9424constructorimpl4;
                        FocusRequester focusRequester5 = focusRequester4;
                        FormFieldPropertyViewModel formFieldPropertyViewModel3 = refurbishmentDescription;
                        final String str7 = strFormFieldText4;
                        final long j = jFormFieldInitialSelection4;
                        final boolean z9 = z7;
                        boolean z10 = z8;
                        Color color5 = color4;
                        int i7 = iM9282getStarte0LSkKk4;
                        KeyboardOptions keyboardOptions6 = keyboardOptions4;
                        final VisualTransformation visualTransformation5 = visualTransformation4;
                        final CCCDecimalNumberFormatter cCCDecimalNumberFormatter5 = cCCDecimalNumberFormatter4;
                        final State state8 = state7;
                        final Function2 function13 = function11;
                        final Function1 function14 = function10;
                        Function2 function15 = function12;
                        final MutableState mutableState14 = mutableState12;
                        final MutableState mutableState15 = mutableState11;
                        final MutableState mutableState16 = mutableState13;
                        ComposerKt.sourceInformationMarkerStart(composer4, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composer4.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer4, modifierM2076height3ABfNKs);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer4, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                        if (!(composer4.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer4.startReusableNode();
                        if (composer4.getInserting()) {
                            composer4.createNode(constructor4);
                        } else {
                            composer4.useNode();
                        }
                        Composer composerM5689constructorimpl4 = Updater.m5689constructorimpl(composer4);
                        Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer4, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer4, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                        Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f3), focusRequester5);
                        ComposerKt.sourceInformationMarkerStart(composer4, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                        boolean zChangedInstance8 = composer4.changedInstance(formFieldPropertyViewModel3) | composer4.changed(str7) | composer4.changed(j) | composer4.changed(z9);
                        Object objRememberedValue17 = composer4.rememberedValue();
                        if (zChangedInstance8 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                            formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                            objRememberedValue17 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$lambda$11$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$4.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                    invoke2(focusState);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(FocusState focusState) {
                                    Intrinsics.checkNotNullParameter(focusState, "focusState");
                                    formFieldPropertyViewModel2.onFocusChanged(focusState.isFocused());
                                    if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState14)) {
                                        MutableState mutableState17 = mutableState15;
                                        mutableState17.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState17), str7, j, (TextRange) null, 4, (Object) null));
                                        FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState16, z9);
                                    } else if (!focusState.isFocused()) {
                                        FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState16, false);
                                    }
                                    FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState14, focusState.isFocused());
                                }
                            };
                            composer4.updateRememberedValue(objRememberedValue17);
                        } else {
                            formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue17);
                        boolean zIsEnabled5 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isEnabled();
                        boolean zIsReadOnly5 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly();
                        TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                        List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getInvalidCharacterSet())});
                        boolean hasRequiredFieldError5 = z10 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getHasRequiredFieldError();
                        boolean z11 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isMultiLine();
                        boolean z12 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isMultiLine();
                        TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly() || color5 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color5.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i7, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                        if (keyboardOptions6 == null) {
                            keyboardOptions5 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                        } else {
                            keyboardOptions5 = keyboardOptions6;
                        }
                        VisualTransformation none = visualTransformation5 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation5;
                        final FormFieldPropertyViewModel formFieldPropertyViewModel4 = formFieldPropertyViewModel2;
                        TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).isReadOnly() || color5 == null) ? ColorKt.getLightText() : color5.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer4, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                        ComposerKt.sourceInformationMarkerStart(composer4, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                        boolean zChangedInstance9 = composer4.changedInstance(cCCDecimalNumberFormatter5) | composer4.changed(state8) | composer4.changed(function13) | composer4.changed(function14) | composer4.changedInstance(formFieldPropertyViewModel4) | composer4.changed(visualTransformation5);
                        Object objRememberedValue18 = composer4.rememberedValue();
                        if (zChangedInstance9 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue18 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$lambda$11$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$4.2
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue2) {
                                    invoke2(textFieldValue2);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(TextFieldValue changedValue) {
                                    String str8;
                                    Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                    TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState16) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState15).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState16, false);
                                    String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                    CCCDecimalNumberFormatter cCCDecimalNumberFormatter6 = cCCDecimalNumberFormatter5;
                                    String str9 = (cCCDecimalNumberFormatter6 == null || (str8 = cCCDecimalNumberFormatter6.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state8).getDisplay())) == null) ? text : str8;
                                    MutableState mutableState17 = mutableState15;
                                    if (!Intrinsics.areEqual(str9, text)) {
                                        textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str9);
                                    }
                                    mutableState17.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                    Function2 function16 = function13;
                                    String str10 = null;
                                    if (function16 == null) {
                                        Function1 function17 = function14;
                                        if (function17 != null) {
                                            if (Number.class.isAssignableFrom(String.class)) {
                                                String strReplace$default = StringsKt.replace$default(str9, ",", "", false, 4, (Object) null);
                                                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                    str10 = (String) StringsKt.toIntOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                    str10 = (String) StringsKt.toLongOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                    str10 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                    str10 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                    str10 = (String) StringsKt.toShortOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                    str10 = (String) StringsKt.toByteOrNull(strReplace$default);
                                                }
                                            } else {
                                                if (String.class != String.class) {
                                                }
                                                function17.invoke(str9);
                                            }
                                            str9 = str10;
                                            function17.invoke(str9);
                                        }
                                    } else {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default2 = StringsKt.replace$default(str9, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str10 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str10 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str10 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str10 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str10 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str10 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                            }
                                        } else if (String.class == String.class) {
                                            str10 = str9;
                                        }
                                        function16.invoke(str10, str9);
                                    }
                                    String strFormFieldText5 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel4.getModel().getValue(), visualTransformation5);
                                    if (Intrinsics.areEqual(strFormFieldText5, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState15).getText())) {
                                        return;
                                    }
                                    MutableState mutableState18 = mutableState15;
                                    mutableState18.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState18), strFormFieldText5));
                                }
                            };
                            composer4.updateRememberedValue(objRememberedValue18);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue18, modifierOnFocusChanged, zIsEnabled5, zIsReadOnly5, false, textStyle, null, null, null, function15, null, null, null, hasRequiredFieldError5, none, keyboardOptions5, null, z11, 0, 0, true, z12, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer4, 0, 0, 48, 119159712);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        composer4.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        ComposerKt.sourceInformationMarkerEnd(composer4);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer2, 54), null, null, composer3, 0, 1769472, 393216);
                composer2 = composer3;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(2080755923);
                composer2.endReplaceGroup();
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_5 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion4 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, companion4);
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
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -792410355, "C:TLValuationRefurbishmentDetailView.kt#vluofu");
            FormFieldValidationError instantValuationWarning = TLValuationRefurbishmentDetailView$lambda$0(state).getInstantValuationWarning();
            if (instantValuationWarning == null) {
                composer2.startReplaceGroup(-792385433);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-792385432);
                ComposerKt.sourceInformation(composer2, "*288@11182L37");
                WarningTextView(instantValuationWarning.getMessage(), composer2, 0);
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            FormFieldValidationError restoredVehiclePriceWarning = TLValuationRefurbishmentDetailView$lambda$0(state).getRestoredVehiclePriceWarning();
            if (restoredVehiclePriceWarning == null) {
                composer2.startReplaceGroup(-792229689);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-792229688);
                ComposerKt.sourceInformation(composer2, "*291@11339L37");
                WarningTextView(restoredVehiclePriceWarning.getMessage(), composer2, 0);
                Unit unit3 = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion5 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, companion5);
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
            Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1551832580, "C:TLValuationRefurbishmentDetailView.kt#vluofu");
            if (TLValuationRefurbishmentDetailView$lambda$0(state).isNew()) {
                composer2.startReplaceGroup(-1551848019);
                ComposerKt.sourceInformation(composer2, "298@11547L158,298@11532L173");
                ComposerKt.sourceInformationMarkerStart(composer2, -1574079018, "CC(remember):TLValuationRefurbishmentDetailView.kt#9igjgp");
                boolean zChangedInstance8 = composer2.changedInstance(tLValuationRefurbishmentDetailViewModel) | composer2.changedInstance(loadingViewController) | composer2.changedInstance(navHostController) | composer2.changedInstance(context) | composer2.changedInstance(applicationDialog);
                Object objRememberedValue17 = composer2.rememberedValue();
                if (zChangedInstance8 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                    Function0 function0 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TLValuationRefurbishmentDetailViewKt.TLValuationRefurbishmentDetailView$lambda$11$0$0$1$0$0(tLValuationRefurbishmentDetailViewModel, loadingViewController, mutableState, navHostController, context, applicationDialog);
                        }
                    };
                    composer2.updateRememberedValue(function0);
                    objRememberedValue17 = function0;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                SaveButtonView((Function0) objRememberedValue17, composer2, 0);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1551598097);
                ComposerKt.sourceInformation(composer2, "304@11807L923,304@11759L971");
                boolean z9 = !TLValuationRefurbishmentDetailView$lambda$0(state).isReadOnly();
                ComposerKt.sourceInformationMarkerStart(composer2, -1574069933, "CC(remember):TLValuationRefurbishmentDetailView.kt#9igjgp");
                boolean zChangedInstance9 = composer2.changedInstance(tLValuationRefurbishmentDetailViewModel) | composer2.changedInstance(loadingViewController) | composer2.changedInstance(navHostController) | composer2.changedInstance(applicationDialog);
                Object objRememberedValue18 = composer2.rememberedValue();
                if (zChangedInstance9 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                    Function0 function13 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TLValuationRefurbishmentDetailViewKt.TLValuationRefurbishmentDetailView$lambda$11$0$0$1$1$0(tLValuationRefurbishmentDetailViewModel, loadingViewController, mutableState, navHostController, applicationDialog);
                        }
                    };
                    composer2.updateRememberedValue(function13);
                    objRememberedValue18 = function13;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                DeleteButtonView(z9, (Function0) objRememberedValue18, composer2, 0, 0);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationRefurbishmentDetailView$lambda$11$0$0$1$0$0(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, LoadingViewController loadingViewController, MutableState mutableState, NavHostController navHostController, Context context, ApplicationDialog applicationDialog) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationRefurbishmentDetailViewModel), null, null, new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$2$1$1$1(tLValuationRefurbishmentDetailViewModel, loadingViewController, mutableState, navHostController, context, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationRefurbishmentDetailView$lambda$11$0$0$1$1$0(TLValuationRefurbishmentDetailViewModel tLValuationRefurbishmentDetailViewModel, LoadingViewController loadingViewController, MutableState mutableState, NavHostController navHostController, ApplicationDialog applicationDialog) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(tLValuationRefurbishmentDetailViewModel), null, null, new TLValuationRefurbishmentDetailViewKt$TLValuationRefurbishmentDetailView$5$1$1$2$2$1$1(loadingViewController, tLValuationRefurbishmentDetailViewModel, mutableState, navHostController, applicationDialog, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final void WarningTextView(final String message, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(message, "message");
        Composer composerStartRestartGroup = composer.startRestartGroup(1403511976);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(WarningTextView)N(message)333@12860L349:TLValuationRefurbishmentDetailView.kt#vluofu");
        if ((i & 6) == 0) {
            i2 = i | (composerStartRestartGroup.changed(message) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1403511976, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.WarningTextView (TLValuationRefurbishmentDetailView.kt:332)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 371604040, "C337@12996L167,343@13172L31:TLValuationRefurbishmentDetailView.kt#vluofu");
            IconKt.m3745Iconww6aTOc(WarningKt.getWarning(Icons.INSTANCE.getDefault()), (String) null, SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(18.0f)), ColorsKt.getWarningOrange(), composerStartRestartGroup, 3504, 0);
            composer2 = composerStartRestartGroup;
            TextKt.m4297TextNvy7gAk(message, null, 0L, null, TextUnitKt.getSp(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, (i2 & 14) | 24576, 0, 262126);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRefurbishmentDetailViewKt.WarningTextView$lambda$1(message, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void DeleteButtonView(boolean z, final Function0<Unit> onClick, Composer composer, final int i, final int i2) {
        boolean z2;
        int i3;
        final boolean z3;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Composer composerStartRestartGroup = composer.startRestartGroup(-109515003);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DeleteButtonView)N(isEnabled,onClick)349@13300L806:TLValuationRefurbishmentDetailView.kt#vluofu");
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            z2 = z;
        } else if ((i & 6) == 0) {
            z2 = z;
            i3 = (composerStartRestartGroup.changed(z2) ? 4 : 2) | i;
        } else {
            z2 = z;
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onClick) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            z3 = z2;
        } else {
            z3 = i4 != 0 ? true : z2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-109515003, i3, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.DeleteButtonView (TLValuationRefurbishmentDetailView.kt:348)");
            }
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m9424constructorimpl(36.0f), 0.0f, 0.0f, 13, null);
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2048paddingqDBjuR0$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1941971165, "C355@13463L637:TLValuationRefurbishmentDetailView.kt#vluofu");
            ButtonKt.TextButton(onClick, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), z3, null, null, null, null, null, null, ComposableSingletons$TLValuationRefurbishmentDetailViewKt.INSTANCE.getLambda$1862303526$androidApp(), composerStartRestartGroup, ((i3 >> 3) & 14) | 805306416 | ((i3 << 6) & 896), TypedValues.PositionType.TYPE_PERCENT_HEIGHT);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRefurbishmentDetailViewKt.DeleteButtonView$lambda$1(z3, onClick, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void SaveButtonView(final Function0<Unit> action, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(action, "action");
        Composer composerStartRestartGroup = composer.startRestartGroup(-980714033);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SaveButtonView)N(action)382@14265L42,379@14167L351:TLValuationRefurbishmentDetailView.kt#vluofu");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(action) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-980714033, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.SaveButtonView (TLValuationRefurbishmentDetailView.kt:378)");
            }
            composer2 = composerStartRestartGroup;
            ButtonKt.Button(action, SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(40.0f)), false, RectangleShapeKt.getRectangleShape(), ButtonDefaults.INSTANCE.m3349buttonColorsro_MJ88(ColorsKt.getPrimaryBlue(), 0L, 0L, 0L, composer2, (ButtonDefaults.$stable << 12) | 6, 14), null, null, null, null, ComposableSingletons$TLValuationRefurbishmentDetailViewKt.INSTANCE.m11409getLambda$832604737$androidApp(), composerStartRestartGroup, (i2 & 14) | 805309488, 484);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.refurbishments.TLValuationRefurbishmentDetailViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationRefurbishmentDetailViewKt.SaveButtonView$lambda$0(action, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final TLValuationRefurbishmentDetailModel TLValuationRefurbishmentDetailView$lambda$0(State<TLValuationRefurbishmentDetailModel> state) {
        return state.getValue();
    }
}
