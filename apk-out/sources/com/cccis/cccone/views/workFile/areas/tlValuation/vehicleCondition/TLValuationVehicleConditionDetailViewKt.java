package com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition;

import android.content.Context;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CheckCircleKt;
import androidx.compose.material.icons.filled.RadioButtonUncheckedKt;
import androidx.compose.material3.DividerKt;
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
import androidx.compose.ui.draw.RotateKt;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.focus.FocusRequesterModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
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
import androidx.navigation.NavHostController;
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.CCCNavigationHeaderViewKt;
import com.cccis.cccone.app.ui.compose.component.CCCTextFieldKt;
import com.cccis.cccone.app.ui.compose.component.TextBoxLabelPosition;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1;
import com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.compose.utils.ComposeNavigationUtilsKt;
import com.cccis.cccone.app.ui.inputFilter.CCCDecimalNumberFormatter;
import com.cccis.cccone.app.ui.inputFilter.EmojiInputFilter;
import com.cccis.cccone.app.ui.inputFilter.ITextInputFilter;
import com.cccis.cccone.app.ui.inputFilter.InvalidCharacterInputFilter;
import com.cccis.cccone.app.ui.inputFilter.MaxLengthInputFilter;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionDetailViewModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRatingDescriptionModel;
import com.cccis.cccone.rfmobilex.tlvaluation.viewModel.vehicleCondition.detail.VehicleConditionRatingModel;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.app.composeUI.LocalNavControllerKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.google.firebase.perf.util.Constants;
import io.ktor.http.LinkHeader;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: TLValuationVehicleConditionDetailView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006\u001a\u0015\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\u0010\n\u001a1\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0011\u001a;\u0010\u0012\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0011\u0010\u0013\u001a\r\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u00152\u0011\u0010\u0016\u001a\r\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0002\b\u0015H\u0007¢\u0006\u0002\u0010\u0017\u001a#\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0007¢\u0006\u0002\u0010\u001b\u001a+\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u00102\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014H\u0007¢\u0006\u0002\u0010 \u001a3\u0010!\u001a\u00020\u00012\u0006\u0010\"\u001a\u00020\u00102\b\b\u0002\u0010\u001e\u001a\u00020\u00102\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u000fH\u0007¢\u0006\u0002\u0010$\u001a\u001e\u0010%\u001a\u00020\u00012\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00100'2\u0006\u0010(\u001a\u00020)H\u0002¨\u0006*²\u0006\n\u0010\b\u001a\u00020+X\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0010X\u008a\u008e\u0002"}, d2 = {"TLValuationVehicleConditionDetailView", "", "viewModel", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailViewModel;", LinkHeader.Parameters.Title, "", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailViewModel;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "VehicleConditionRatingDescriptionView", "model", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRatingModel;", "(Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRatingModel;Landroidx/compose/runtime/Composer;I)V", "RatingItemView", "modifier", "Landroidx/compose/ui/Modifier;", "onSelected", "Lkotlin/Function1;", "", "(Landroidx/compose/ui/Modifier;Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionRatingModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ExpandableContainerView", "titleContent", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "content", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;I)V", "ExpandableButtonView", "isExpanded", "onToggle", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "RatingNavigationButtonView", "isUp", Constants.ENABLE_DISABLE, "onTapped", "(ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "RadioButtonView", "isSelected", "onToggled", "(ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "dismiss", "isNavigating", "Landroidx/compose/runtime/MutableState;", "navController", "Landroidx/navigation/NavHostController;", "androidApp", "Lcom/cccis/cccone/rfmobilex/tlvaluation/viewModel/vehicleCondition/detail/VehicleConditionDetailModel;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class TLValuationVehicleConditionDetailViewKt {
    static final Unit ExpandableButtonView$lambda$2(boolean z, Function0 function0, int i, Composer composer, int i2) {
        ExpandableButtonView(z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ExpandableContainerView$lambda$4(Modifier modifier, Function2 function2, Function2 function3, int i, Composer composer, int i2) {
        ExpandableContainerView(modifier, function2, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit RadioButtonView$lambda$1(boolean z, boolean z2, Function1 function1, int i, int i2, Composer composer, int i3) {
        RadioButtonView(z, z2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit RatingItemView$lambda$1(Modifier modifier, VehicleConditionRatingModel vehicleConditionRatingModel, Function1 function1, int i, Composer composer, int i2) {
        RatingItemView(modifier, vehicleConditionRatingModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit RatingNavigationButtonView$lambda$2(boolean z, boolean z2, Function0 function0, int i, Composer composer, int i2) {
        RatingNavigationButtonView(z, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TLValuationVehicleConditionDetailView$lambda$6(VehicleConditionDetailViewModel vehicleConditionDetailViewModel, String str, int i, Composer composer, int i2) {
        TLValuationVehicleConditionDetailView(vehicleConditionDetailViewModel, str, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit VehicleConditionRatingDescriptionView$lambda$1(VehicleConditionRatingModel vehicleConditionRatingModel, int i, Composer composer, int i2) {
        VehicleConditionRatingDescriptionView(vehicleConditionRatingModel, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void TLValuationVehicleConditionDetailView(final VehicleConditionDetailViewModel viewModel, final String title, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(title, "title");
        Composer composerStartRestartGroup = composer.startRestartGroup(1508446735);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TLValuationVehicleConditionDetailView)N(viewModel,title)67@3199L16,68@3259L7,69@3308L7,70@3347L7,71@3378L34,73@3456L94,73@3418L132,80@3625L174,87@3856L1196,116@5054L3285,78@3555L4784:TLValuationVehicleConditionDetailView.kt#y91tc0");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(title) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1508446735, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailView (TLValuationVehicleConditionDetailView.kt:66)");
            }
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            ProvidableCompositionLocal<NavHostController> localNavController = LocalNavControllerKt.getLocalNavController();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localNavController);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final NavHostController navHostController = (NavHostController) objConsume;
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FocusManager focusManager = (FocusManager) objConsume2;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context = (Context) objConsume3;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2081623279, "CC(remember):TLValuationVehicleConditionDetailView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            StateFlow<Boolean> stateFlowIsActivated = viewModel.isActivated();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2081620723, "CC(remember):TLValuationVehicleConditionDetailView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(viewModel);
            TLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$1$1 tLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || tLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                tLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$1$1RememberedValue = new TLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$1$1(viewModel, null);
                composerStartRestartGroup.updateRememberedValue(tLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(stateFlowIsActivated, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) tLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$1$1RememberedValue, composerStartRestartGroup, 0);
            Modifier.Companion companion = Modifier.INSTANCE;
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2081615235, "CC(remember):TLValuationVehicleConditionDetailView.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager);
            TLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$2$1 tLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || tLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                tLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$2$1RememberedValue = new TLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$2$1(context, focusManager);
                composerStartRestartGroup.updateRememberedValue(tLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composer2 = composerStartRestartGroup;
            ScaffoldKt.m3990ScaffoldTvnljyQ(SuspendingPointerInputFilterKt.pointerInput(companion, unit, (PointerInputEventHandler) tLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$2$1RememberedValue), ComposableLambdaKt.rememberComposableLambda(1782315467, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationVehicleConditionDetailViewKt.TLValuationVehicleConditionDetailView$lambda$4(title, navHostController, viewModel, stateCollectAsState, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, null, 0, Color.INSTANCE.m6624getWhite0d7_KjU(), 0L, null, ComposableLambdaKt.rememberComposableLambda(546334560, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TLValuationVehicleConditionDetailViewKt.TLValuationVehicleConditionDetailView$lambda$5(viewModel, stateCollectAsState, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 806879280, 444);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationVehicleConditionDetailViewKt.TLValuationVehicleConditionDetailView$lambda$6(viewModel, title, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit TLValuationVehicleConditionDetailView$lambda$4(String str, final NavHostController navHostController, final VehicleConditionDetailViewModel vehicleConditionDetailViewModel, final State state, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C94@4116L744,109@4876L166,88@3870L1172:TLValuationVehicleConditionDetailView.kt#y91tc0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1782315467, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailView.<anonymous> (TLValuationVehicleConditionDetailView.kt:88)");
            }
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-485153540, true, new Function3() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return TLValuationVehicleConditionDetailViewKt.TLValuationVehicleConditionDetailView$lambda$4$0(vehicleConditionDetailViewModel, state, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -886754511, "CC(remember):TLValuationVehicleConditionDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(navHostController) | composer.changedInstance(vehicleConditionDetailViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationVehicleConditionDetailViewKt.TLValuationVehicleConditionDetailView$lambda$4$1$0(mutableState, navHostController, vehicleConditionDetailViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCNavigationHeaderViewKt.m10664CCCNavigationHeaderViewV95POc(str, false, true, true, false, true, 0.0f, composableLambdaRememberComposableLambda, (Function0) objRememberedValue, composer, 12807552, 66);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationVehicleConditionDetailView$lambda$4$0(final VehicleConditionDetailViewModel vehicleConditionDetailViewModel, State state, RowScope CCCNavigationHeaderView, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(CCCNavigationHeaderView, "$this$CCCNavigationHeaderView");
        ComposerKt.sourceInformation(composer, "C95@4138L704:TLValuationVehicleConditionDetailView.kt#y91tc0");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-485153540, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailView.<anonymous>.<anonymous> (TLValuationVehicleConditionDetailView.kt:95)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(3.0f));
            Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m9424constructorimpl(18.0f), 0.0f, 11, null);
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2048paddingqDBjuR0$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -147085483, "C100@4462L54,97@4286L256,105@4744L50,102@4567L253:TLValuationVehicleConditionDetailView.kt#y91tc0");
            boolean canViewPrevCondition = TLValuationVehicleConditionDetailView$lambda$0(state).getCanViewPrevCondition();
            ComposerKt.sourceInformationMarkerStart(composer, -974570866, "CC(remember):TLValuationVehicleConditionDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(vehicleConditionDetailViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationVehicleConditionDetailViewKt.TLValuationVehicleConditionDetailView$lambda$4$0$0$0$0(vehicleConditionDetailViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RatingNavigationButtonView(true, canViewPrevCondition, (Function0) objRememberedValue, composer, 6);
            boolean canViewNextCondition = TLValuationVehicleConditionDetailView$lambda$0(state).getCanViewNextCondition();
            ComposerKt.sourceInformationMarkerStart(composer, -974561846, "CC(remember):TLValuationVehicleConditionDetailView.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(vehicleConditionDetailViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationVehicleConditionDetailViewKt.TLValuationVehicleConditionDetailView$lambda$4$0$0$1$0(vehicleConditionDetailViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RatingNavigationButtonView(false, canViewNextCondition, (Function0) objRememberedValue2, composer, 6);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationVehicleConditionDetailView$lambda$4$0$0$0$0(VehicleConditionDetailViewModel vehicleConditionDetailViewModel) {
        vehicleConditionDetailViewModel.onViewPreviousVehicleConditionCategory();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationVehicleConditionDetailView$lambda$4$0$0$1$0(VehicleConditionDetailViewModel vehicleConditionDetailViewModel) {
        vehicleConditionDetailViewModel.onViewNextVehicleConditionCategory();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationVehicleConditionDetailView$lambda$4$1$0(MutableState mutableState, NavHostController navHostController, VehicleConditionDetailViewModel vehicleConditionDetailViewModel) {
        ComposeNavigationUtilsKt.dismiss(mutableState, navHostController);
        vehicleConditionDetailViewModel.onDismissed();
        return Unit.INSTANCE;
    }

    static final Unit TLValuationVehicleConditionDetailView$lambda$5(final VehicleConditionDetailViewModel vehicleConditionDetailViewModel, State state, PaddingValues padding, Composer composer, int i) {
        int i2;
        boolean z;
        String str;
        int i3;
        String str2;
        final VisualTransformation visualTransformation;
        int i4;
        FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1 formFieldTextFieldViewKt$FormFieldTextFieldView$2$1;
        Intrinsics.checkNotNullParameter(padding, "padding");
        ComposerKt.sourceInformation(composer, "CN(padding)123@5327L21,118@5076L3257:TLValuationVehicleConditionDetailView.kt#y91tc0");
        int i5 = (i & 6) == 0 ? i | (composer.changed(padding) ? 4 : 2) : i;
        if (composer.shouldExecute((i5 & 19) != 18, i5 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(546334560, i5, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailView.<anonymous> (TLValuationVehicleConditionDetailView.kt:118)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(0.0f));
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(Dp.m9424constructorimpl(20.0f) + padding.getTop()), 0.0f, Dp.m9424constructorimpl(20.0f), 5, null), 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1092075320, "C125@5374L2949:TLValuationVehicleConditionDetailView.kt#y91tc0");
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 2019369817, "C126@5399L1173,156@6590L59,158@6667L1642:TLValuationVehicleConditionDetailView.kt#y91tc0");
            Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierM2046paddingVpY3zN4$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -617366612, "C127@5477L226:TLValuationVehicleConditionDetailView.kt#y91tc0");
            TextKt.m4297TextNvy7gAk(TLValuationVehicleConditionDetailView$lambda$0(state).getDetailName(), PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(23.0f), 7, null), ColorsKt.getGrey46(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 25008, 0, 262120);
            Composer composer2 = composer;
            String componentDescription = TLValuationVehicleConditionDetailView$lambda$0(state).getComponentDescription();
            if (componentDescription == null) {
                composer2.startReplaceGroup(-617118893);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-617118892);
                ComposerKt.sourceInformation(composer2, "*135@5798L169");
                TextKt.m4297TextNvy7gAk(componentDescription, null, ColorKt.getMidGrey(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24960, 0, 262122);
                composer2 = composer;
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            String str3 = "CC(remember):TLValuationVehicleConditionDetailView.kt#9igjgp";
            if (TLValuationVehicleConditionDetailView$lambda$0(state).getNotes().isVisible()) {
                composer2.startReplaceGroup(-616827492);
                ComposerKt.sourceInformation(composer2, "149@6396L110,143@6064L468");
                Modifier modifierM2048paddingqDBjuR0$default = PaddingKt.m2048paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m9424constructorimpl(10.0f), 0.0f, Dp.m9424constructorimpl(15.0f), 5, null);
                final FormFieldPropertyViewModel<String> notes = vehicleConditionDetailViewModel.getNotes();
                final float fM9424constructorimpl = Dp.m9424constructorimpl(109.0f);
                ComposerKt.sourceInformationMarkerStart(composer2, -989717936, "CC(remember):TLValuationVehicleConditionDetailView.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(vehicleConditionDetailViewModel);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return TLValuationVehicleConditionDetailViewKt.TLValuationVehicleConditionDetailView$lambda$5$0$0$0$1$0(vehicleConditionDetailViewModel, (String) obj);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                final Function1 function1 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
                final int iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
                TextBoxLabelPosition textBoxLabelPosition = TextBoxLabelPosition.Top;
                long sp = TextUnitKt.getSp(11);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                Object objRememberedValue2 = composer2.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new FocusRequester();
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                final FocusRequester focusRequester = (FocusRequester) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                final State stateCollectAsState = SnapshotStateKt.collectAsState(notes.getModel(), null, composer2, 0, 1);
                String strFormFieldText = FormFieldTextFieldViewKt.formFieldText(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), null);
                ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composer2, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composer2.consume(localFocusManager);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                FocusManager focusManager = (FocusManager) objConsume;
                final long jFormFieldInitialSelection = FormFieldTextFieldViewKt.formFieldInitialSelection(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), strFormFieldText);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                Object objRememberedValue3 = composer2.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    i3 = 2;
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText, strFormFieldText.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    composer2.updateRememberedValue(objRememberedValue3);
                } else {
                    i3 = 2;
                }
                final MutableState mutableState = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                Object objRememberedValue4 = composer2.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i3, null);
                    composer2.updateRememberedValue(objRememberedValue4);
                }
                final MutableState mutableState2 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                final boolean z2 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9281getRighte0LSkKk());
                ComposerKt.sourceInformationMarkerStart(composer2, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                Object objRememberedValue5 = composer2.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, i3, null);
                    composer2.updateRememberedValue(objRememberedValue5);
                }
                final MutableState mutableState3 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Boolean boolValueOf = Boolean.valueOf(FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState3));
                ComposerKt.sourceInformationMarkerStart(composer2, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1 formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue = composer2.rememberedValue();
                if (formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue = new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState3, null);
                    composer2.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue, composer2, 0);
                FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState);
                ComposerKt.sourceInformationMarkerStart(composer2, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                boolean zChanged = composer2.changed(strFormFieldText) | composer2.changed(stateCollectAsState) | composer2.changedInstance(focusManager) | composer2.changedInstance(notes) | composer2.changed((Object) null);
                Object objRememberedValue6 = composer2.rememberedValue();
                if (zChanged || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    str2 = strFormFieldText;
                    visualTransformation = null;
                    i4 = 0;
                    formFieldTextFieldViewKt$FormFieldTextFieldView$2$1 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str2, focusManager, notes, null, stateCollectAsState, mutableState, null);
                    composer2.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1);
                } else {
                    str2 = strFormFieldText;
                    i4 = 0;
                    visualTransformation = null;
                    formFieldTextFieldViewKt$FormFieldTextFieldView$2$1 = objRememberedValue6;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1, composer2, i4);
                String label = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getLabel();
                boolean zIsEnabled = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isEnabled();
                boolean zIsReadOnly = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isReadOnly();
                boolean zIsFocused = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isFocused();
                boolean hasRequiredFieldError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasRequiredFieldError();
                FormFieldValidationError validationError = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getValidationError();
                final boolean z3 = false;
                final Color color = null;
                final KeyboardOptions keyboardOptions = null;
                final CCCDecimalNumberFormatter cCCDecimalNumberFormatter = null;
                final Function2 function2 = null;
                final Function2 function3 = null;
                final String str4 = str2;
                i2 = i4;
                TextBoxViewKt.m10702TextBoxViewGst9eN8(modifierM2048paddingqDBjuR0$default, fM9424constructorimpl, null, label, textBoxLabelPosition, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, validationError != null ? validationError.getMessage() : null, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasRequiredFieldError() ? ColorKt.getRed() : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText(), sp, null, null, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$lambda$5$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer3, Integer num) {
                        m11443invoke8Feqmps(dp.m9438unboximpl(), composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                    public final void m11443invoke8Feqmps(float f, Composer composer3, int i6) {
                        final FormFieldPropertyViewModel formFieldPropertyViewModel;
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
                        float f2 = fM9424constructorimpl;
                        FocusRequester focusRequester2 = focusRequester;
                        FormFieldPropertyViewModel formFieldPropertyViewModel2 = notes;
                        final String str5 = str4;
                        final long j = jFormFieldInitialSelection;
                        final boolean z4 = z2;
                        boolean z5 = z3;
                        Color color2 = color;
                        int i7 = iM9282getStarte0LSkKk;
                        KeyboardOptions keyboardOptions3 = keyboardOptions;
                        final VisualTransformation visualTransformation2 = visualTransformation;
                        final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = cCCDecimalNumberFormatter;
                        final State state2 = stateCollectAsState;
                        final Function2 function4 = function2;
                        final Function1 function5 = function1;
                        Function2 function6 = function3;
                        final MutableState mutableState4 = mutableState2;
                        final MutableState mutableState5 = mutableState;
                        final MutableState mutableState6 = mutableState3;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
                        Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                        Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester2);
                        ComposerKt.sourceInformationMarkerStart(composer3, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                        boolean zChangedInstance2 = composer3.changedInstance(formFieldPropertyViewModel2) | composer3.changed(str5) | composer3.changed(j) | composer3.changed(z4);
                        Object objRememberedValue7 = composer3.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                            formFieldPropertyViewModel = formFieldPropertyViewModel2;
                            objRememberedValue7 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$lambda$5$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                    invoke2(focusState);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(FocusState focusState) {
                                    Intrinsics.checkNotNullParameter(focusState, "focusState");
                                    formFieldPropertyViewModel.onFocusChanged(focusState.isFocused());
                                    if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState4)) {
                                        MutableState mutableState7 = mutableState5;
                                        mutableState7.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState7), str5, j, (TextRange) null, 4, (Object) null));
                                        FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, z4);
                                    } else if (!focusState.isFocused()) {
                                        FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                    }
                                    FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState4, focusState.isFocused());
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue7);
                        } else {
                            formFieldPropertyViewModel = formFieldPropertyViewModel2;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue7);
                        boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isEnabled();
                        boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly();
                        TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                        List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getInvalidCharacterSet())});
                        boolean hasRequiredFieldError2 = z5 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getHasRequiredFieldError();
                        boolean z6 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isMultiLine();
                        boolean z7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isMultiLine();
                        TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly() || color2 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color2.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i7, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                        if (keyboardOptions3 == null) {
                            keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                        } else {
                            keyboardOptions2 = keyboardOptions3;
                        }
                        VisualTransformation none = visualTransformation2 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation2;
                        final FormFieldPropertyViewModel formFieldPropertyViewModel3 = formFieldPropertyViewModel;
                        TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).isReadOnly() || color2 == null) ? ColorKt.getLightText() : color2.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer3, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                        ComposerKt.sourceInformationMarkerStart(composer3, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                        boolean zChangedInstance3 = composer3.changedInstance(cCCDecimalNumberFormatter2) | composer3.changed(state2) | composer3.changed(function4) | composer3.changed(function5) | composer3.changedInstance(formFieldPropertyViewModel3) | composer3.changed(visualTransformation2);
                        Object objRememberedValue8 = composer3.rememberedValue();
                        if (zChangedInstance3 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$TLValuationVehicleConditionDetailView$lambda$5$0$0$0$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                    invoke2(textFieldValue);
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2(TextFieldValue changedValue) {
                                    String str6;
                                    Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                    TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState6) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                    String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                    CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                                    String str7 = (cCCDecimalNumberFormatter3 == null || (str6 = cCCDecimalNumberFormatter3.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state2).getDisplay())) == null) ? text : str6;
                                    MutableState mutableState7 = mutableState5;
                                    if (!Intrinsics.areEqual(str7, text)) {
                                        textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str7);
                                    }
                                    mutableState7.setValue(textFieldValueM9092copy3r_uNRQ$default);
                                    Function2 function7 = function4;
                                    String str8 = null;
                                    if (function7 == null) {
                                        Function1 function8 = function5;
                                        if (function8 != null) {
                                            if (Number.class.isAssignableFrom(String.class)) {
                                                String strReplace$default = StringsKt.replace$default(str7, ",", "", false, 4, (Object) null);
                                                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                                                if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                    str8 = (String) StringsKt.toIntOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                    str8 = (String) StringsKt.toLongOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                    str8 = (String) StringsKt.toFloatOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                    str8 = (String) StringsKt.toDoubleOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                    str8 = (String) StringsKt.toShortOrNull(strReplace$default);
                                                } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                    str8 = (String) StringsKt.toByteOrNull(strReplace$default);
                                                }
                                            } else {
                                                if (String.class != String.class) {
                                                }
                                                function8.invoke(str7);
                                            }
                                            str7 = str8;
                                            function8.invoke(str7);
                                        }
                                    } else {
                                        if (Number.class.isAssignableFrom(String.class)) {
                                            String strReplace$default2 = StringsKt.replace$default(str7, ",", "", false, 4, (Object) null);
                                            KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(String.class);
                                            if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                                str8 = (String) StringsKt.toIntOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                                str8 = (String) StringsKt.toLongOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                                str8 = (String) StringsKt.toFloatOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                                str8 = (String) StringsKt.toDoubleOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                                str8 = (String) StringsKt.toShortOrNull(strReplace$default2);
                                            } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                                str8 = (String) StringsKt.toByteOrNull(strReplace$default2);
                                            }
                                        } else if (String.class == String.class) {
                                            str8 = str7;
                                        }
                                        function7.invoke(str8, str7);
                                    }
                                    String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel3.getModel().getValue(), visualTransformation2);
                                    if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText())) {
                                        return;
                                    }
                                    MutableState mutableState8 = mutableState5;
                                    mutableState8.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState8), strFormFieldText2));
                                }
                            };
                            composer3.updateRememberedValue(objRememberedValue8);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue8, modifierOnFocusChanged, zIsEnabled2, zIsReadOnly2, false, textStyle, null, null, null, function6, null, null, null, hasRequiredFieldError2, none, keyboardOptions2, null, z6, 0, 0, true, z7, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer3, 0, 0, 48, 119159712);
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
                }, composer2, 54), null, null, composer, 54, 1769472, 393216);
                composer2 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                i2 = 0;
                composer2.startReplaceGroup(-616331616);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            DividerKt.m3624HorizontalDivider9IZ8Weo(PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(30.0f), 0.0f, 0.0f, 13, null), 0.0f, 0L, composer2, 6, 6);
            int i6 = 1341605231;
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, i2);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i2));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, companion2);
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
            Updater.m5697setimpl(composerM5689constructorimpl4, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1700266545, "C:TLValuationVehicleConditionDetailView.kt#y91tc0");
            composer2.startReplaceGroup(-54846874);
            ComposerKt.sourceInformation(composer2, "*160@6752L1517");
            for (final VehicleConditionRatingModel vehicleConditionRatingModel : TLValuationVehicleConditionDetailView$lambda$0(state).getRatings()) {
                ComposerKt.sourceInformationMarkerStart(composer2, i6, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                Modifier.Companion companion3 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy5 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, i2);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i2));
                CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, companion3);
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
                Updater.m5697setimpl(composerM5689constructorimpl5, measurePolicyColumnMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance5 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -983257248, "C187@8224L19:TLValuationVehicleConditionDetailView.kt#y91tc0");
                if (TLValuationVehicleConditionDetailView$lambda$0(state).getDisplayRatingDescriptions()) {
                    composer2.startReplaceGroup(-983237161);
                    ComposerKt.sourceInformation(composer2, "164@7039L462,173@7549L131,162@6860L854");
                    z = true;
                    ExpandableContainerView(PaddingKt.m2045paddingVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(22.0f)), ComposableLambdaKt.rememberComposableLambda(1338962326, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TLValuationVehicleConditionDetailViewKt.TLValuationVehicleConditionDetailView$lambda$5$0$0$1$0$0$0(vehicleConditionRatingModel, vehicleConditionDetailViewModel, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), ComposableLambdaKt.rememberComposableLambda(-2000931467, true, new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TLValuationVehicleConditionDetailViewKt.TLValuationVehicleConditionDetailView$lambda$5$0$0$1$0$0$1(vehicleConditionRatingModel, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer2, 432);
                    composer2.endReplaceGroup();
                    str = str3;
                } else {
                    z = true;
                    composer2.startReplaceGroup(-982335247);
                    ComposerKt.sourceInformation(composer2, "181@8002L128,178@7784L380");
                    Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(22.0f));
                    str = str3;
                    ComposerKt.sourceInformationMarkerStart(composer2, -1278606475, str);
                    boolean zChangedInstance2 = composer2.changedInstance(vehicleConditionDetailViewModel) | composer2.changedInstance(vehicleConditionRatingModel);
                    Object objRememberedValue7 = composer2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TLValuationVehicleConditionDetailViewKt.TLValuationVehicleConditionDetailView$lambda$5$0$0$1$0$0$2$0(vehicleConditionDetailViewModel, vehicleConditionRatingModel, ((Boolean) obj).booleanValue());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    RatingItemView(modifierM2045paddingVpY3zN4, vehicleConditionRatingModel, (Function1) objRememberedValue7, composer2, i2);
                    composer2.endReplaceGroup();
                }
                str3 = str;
                DividerKt.m3624HorizontalDivider9IZ8Weo(null, 0.0f, 0L, composer2, 0, 7);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer2 = composer;
                i6 = 1341605231;
            }
            composer.endReplaceGroup();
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationVehicleConditionDetailView$lambda$5$0$0$0$1$0(VehicleConditionDetailViewModel vehicleConditionDetailViewModel, String str) {
        vehicleConditionDetailViewModel.onNotesChanged(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationVehicleConditionDetailView$lambda$5$0$0$1$0$0$0(final VehicleConditionRatingModel vehicleConditionRatingModel, final VehicleConditionDetailViewModel vehicleConditionDetailViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C168@7277L144,165@7081L382:TLValuationVehicleConditionDetailView.kt#y91tc0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1338962326, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TLValuationVehicleConditionDetailView.kt:165)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1747385754, "CC(remember):TLValuationVehicleConditionDetailView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(vehicleConditionDetailViewModel) | composer.changedInstance(vehicleConditionRatingModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return TLValuationVehicleConditionDetailViewKt.TLValuationVehicleConditionDetailView$lambda$5$0$0$1$0$0$0$0$0(vehicleConditionDetailViewModel, vehicleConditionRatingModel, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RatingItemView(companion, vehicleConditionRatingModel, (Function1) objRememberedValue, composer, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationVehicleConditionDetailView$lambda$5$0$0$1$0$0$0$0$0(VehicleConditionDetailViewModel vehicleConditionDetailViewModel, VehicleConditionRatingModel vehicleConditionRatingModel, boolean z) {
        vehicleConditionDetailViewModel.onRatingSelected(vehicleConditionRatingModel, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationVehicleConditionDetailView$lambda$5$0$0$1$0$0$1(VehicleConditionRatingModel vehicleConditionRatingModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C174@7591L51:TLValuationVehicleConditionDetailView.kt#y91tc0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2000931467, i, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TLValuationVehicleConditionDetailView.kt:174)");
            }
            VehicleConditionRatingDescriptionView(vehicleConditionRatingModel, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TLValuationVehicleConditionDetailView$lambda$5$0$0$1$0$0$2$0(VehicleConditionDetailViewModel vehicleConditionDetailViewModel, VehicleConditionRatingModel vehicleConditionRatingModel, boolean z) {
        vehicleConditionDetailViewModel.onRatingSelected(vehicleConditionRatingModel, z);
        return Unit.INSTANCE;
    }

    public static final void VehicleConditionRatingDescriptionView(final VehicleConditionRatingModel model, Composer composer, final int i) {
        Composer composer2;
        Intrinsics.checkNotNullParameter(model, "model");
        Composer composerStartRestartGroup = composer.startRestartGroup(-5183190);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VehicleConditionRatingDescriptionView)N(model)198@8439L1149:TLValuationVehicleConditionDetailView.kt#y91tc0");
        int i2 = (i & 6) == 0 ? i | (composerStartRestartGroup.changedInstance(model) ? 4 : 2) : i;
        int i3 = 0;
        if (!composerStartRestartGroup.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-5183190, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.VehicleConditionRatingDescriptionView (TLValuationVehicleConditionDetailView.kt:197)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM1914spacedBy0680j_4 = Arrangement.INSTANCE.m1914spacedBy0680j_4(Dp.m9424constructorimpl(16.0f));
            int i4 = 1341605231;
            String str = "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM1914spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            int i5 = -1159599143;
            String str2 = "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i6 = -553112988;
            String str3 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            int i7 = 2093002350;
            String str4 = "C89@4557L9:Column.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1029044944, "C:TLValuationVehicleConditionDetailView.kt#y91tc0");
            composerStartRestartGroup.startReplaceGroup(1003027098);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*200@8569L1003");
            for (VehicleConditionRatingDescriptionModel vehicleConditionRatingDescriptionModel : model.getRatingDescriptions()) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i4, str);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, i3);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i5, str2);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, i3));
                CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i6, str3);
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor2);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i7, str4);
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1427863325, "C201@8594L202:TLValuationVehicleConditionDetailView.kt#y91tc0");
                Composer composer3 = composerStartRestartGroup;
                String str5 = str;
                String str6 = str4;
                String str7 = str3;
                String str8 = str2;
                TextKt.m4297TextNvy7gAk(vehicleConditionRatingDescriptionModel.getHeader(), null, ColorsKt.getPrimaryText(), null, TextUnitKt.getSp(14), null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 1597824, 0, 262058);
                composerStartRestartGroup = composer3;
                composerStartRestartGroup.startReplaceGroup(-1200858318);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*208@8880L660");
                for (String str9 : vehicleConditionRatingDescriptionModel.getBulletedList()) {
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Modifier modifierM2046paddingVpY3zN4$default = PaddingKt.m2046paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m9424constructorimpl(8.0f), 1, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, str8);
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2046paddingVpY3zN4$default);
                    Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, str7);
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor3);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
                    Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1191683439, "C212@9074L185,217@9284L39,218@9348L170:TLValuationVehicleConditionDetailView.kt#y91tc0");
                    BoxKt.Box(BackgroundKt.m1455backgroundbw27NRU$default(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(6.0f)), androidx.compose.ui.graphics.ColorKt.Color(4292467161L), null, 2, null), composerStartRestartGroup, 6);
                    SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composerStartRestartGroup, 6);
                    Composer composer4 = composerStartRestartGroup;
                    TextKt.m4297TextNvy7gAk(str9, null, ColorsKt.getPrimaryText(), null, TextUnitKt.getSp(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer4, 24960, 0, 262122);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composer4.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    composerStartRestartGroup = composer4;
                }
                Composer composer5 = composerStartRestartGroup;
                composer5.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                composer5.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                ComposerKt.sourceInformationMarkerEnd(composer5);
                str2 = str8;
                str3 = str7;
                i4 = 1341605231;
                i3 = 0;
                str4 = str6;
                str = str5;
                i5 = -1159599143;
                i6 = -553112988;
                i7 = 2093002350;
            }
            composer2 = composerStartRestartGroup;
            composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationVehicleConditionDetailViewKt.VehicleConditionRatingDescriptionView$lambda$1(model, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void RatingItemView(final Modifier modifier, final VehicleConditionRatingModel model, final Function1<? super Boolean, Unit> onSelected, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(onSelected, "onSelected");
        Composer composerStartRestartGroup = composer.startRestartGroup(1360932808);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RatingItemView)N(modifier,model,onSelected)236@9730L435:TLValuationVehicleConditionDetailView.kt#y91tc0");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(model) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onSelected) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1360932808, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.RatingItemView (TLValuationVehicleConditionDetailView.kt:235)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1096028798, "C240@9850L108,245@9967L38,246@10014L145:TLValuationVehicleConditionDetailView.kt#y91tc0");
            TextKt.m4297TextNvy7gAk(model.getName(), null, Color.INSTANCE.m6613getBlack0d7_KjU(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 24960, 0, 262122);
            SpacerKt.Spacer(RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            RadioButtonView(model.isSelected(), model.isEnabled(), onSelected, composerStartRestartGroup, i2 & 896, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationVehicleConditionDetailViewKt.RatingItemView$lambda$1(modifier, model, onSelected, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void ExpandableContainerView(final Modifier modifier, final Function2<? super Composer, ? super Integer, Unit> titleContent, final Function2<? super Composer, ? super Integer, Unit> content, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(titleContent, "titleContent");
        Intrinsics.checkNotNullParameter(content, "content");
        Composer composerStartRestartGroup = composer.startRestartGroup(1835913191);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ExpandableContainerView)N(modifier,titleContent,content)260@10338L34,261@10377L546:TLValuationVehicleConditionDetailView.kt#y91tc0");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(titleContent) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(content) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1835913191, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.ExpandableContainerView (TLValuationVehicleConditionDetailView.kt:259)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -918977047, "CC(remember):TLValuationVehicleConditionDetailView.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -749532228, "C262@10415L288:TLValuationVehicleConditionDetailView.kt#y91tc0");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1609736574, "C265@10571L28,263@10481L132,267@10626L40,268@10679L14:TLValuationVehicleConditionDetailView.kt#y91tc0");
            boolean zExpandableContainerView$lambda$1 = ExpandableContainerView$lambda$1(mutableState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -744660951, "CC(remember):TLValuationVehicleConditionDetailView.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationVehicleConditionDetailViewKt.ExpandableContainerView$lambda$3$0$0$0(mutableState);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ExpandableButtonView(zExpandableContainerView$lambda$1, (Function0) objRememberedValue2, composerStartRestartGroup, 48);
            SpacerKt.Spacer(SizeKt.m2095width3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(13.0f)), composerStartRestartGroup, 6);
            titleContent.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 3) & 14));
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ExpandableContainerView$lambda$1(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(-749231436);
                ComposerKt.sourceInformation(composerStartRestartGroup, "271@10742L40,272@10795L112");
                SpacerKt.Spacer(SizeKt.m2076height3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(8.0f)), composerStartRestartGroup, 6);
                Modifier modifierM2045paddingVpY3zN4 = PaddingKt.m2045paddingVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f), Dp.m9424constructorimpl(16.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM2045paddingVpY3zN4);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor3);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM5689constructorimpl3 = Updater.m5689constructorimpl(composerStartRestartGroup);
                Updater.m5697setimpl(composerM5689constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 399283946, "C273@10884L9:TLValuationVehicleConditionDetailView.kt#y91tc0");
                content.invoke(composerStartRestartGroup, Integer.valueOf((i2 >> 6) & 14));
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-749049807);
                composerStartRestartGroup.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationVehicleConditionDetailViewKt.ExpandableContainerView$lambda$4(modifier, titleContent, content, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean ExpandableContainerView$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ExpandableContainerView$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExpandableContainerView$lambda$3$0$0$0(MutableState mutableState) {
        ExpandableContainerView$lambda$2(mutableState, !ExpandableContainerView$lambda$1(mutableState));
        return Unit.INSTANCE;
    }

    public static final void ExpandableButtonView(final boolean z, final Function0<Unit> onToggle, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(onToggle, "onToggle");
        Composer composerStartRestartGroup = composer.startRestartGroup(-975914125);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ExpandableButtonView)N(isExpanded,onToggle)287@11128L14,284@11023L462:TLValuationVehicleConditionDetailView.kt#y91tc0");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onToggle) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-975914125, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.ExpandableButtonView (TLValuationVehicleConditionDetailView.kt:283)");
            }
            Modifier modifierM2092sizeVpY3zN4 = SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(15.0f), Dp.m9424constructorimpl(20.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1550597535, "CC(remember):TLValuationVehicleConditionDetailView.kt#9igjgp");
            boolean z2 = (i2 & 112) == 32;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationVehicleConditionDetailViewKt.ExpandableButtonView$lambda$0$0(onToggle);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2092sizeVpY3zN4, false, null, null, null, (Function0) objRememberedValue, 15, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1490clickableoSLSa3U$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1445920323, "C291@11232L43,290@11204L275:TLValuationVehicleConditionDetailView.kt#y91tc0");
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_chevron_thin, composerStartRestartGroup, 0), (String) null, RotateKt.rotate(SizeKt.m2082requiredSize3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(24.0f)), z ? 90.0f : 0.0f), ColorKt.getPrimaryBlue(), composerStartRestartGroup, Painter.$stable | 3120, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationVehicleConditionDetailViewKt.ExpandableButtonView$lambda$2(z, onToggle, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExpandableButtonView$lambda$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final void RatingNavigationButtonView(final boolean z, final boolean z2, final Function0<Unit> onTapped, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(onTapped, "onTapped");
        Composer composerStartRestartGroup = composer.startRestartGroup(652321836);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RatingNavigationButtonView)N(isUp,isEnabled,onTapped)310@11711L14,307@11609L480:TLValuationVehicleConditionDetailView.kt#y91tc0");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onTapped) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(652321836, i2, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.RatingNavigationButtonView (TLValuationVehicleConditionDetailView.kt:306)");
            }
            Modifier modifierM2090size3ABfNKs = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(30.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -183934086, "CC(remember):TLValuationVehicleConditionDetailView.kt#9igjgp");
            boolean z3 = (i2 & 896) == 256;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TLValuationVehicleConditionDetailViewKt.RatingNavigationButtonView$lambda$0$0(onTapped);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(modifierM2090size3ABfNKs, z2, null, null, null, (Function0) objRememberedValue, 14, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1490clickableoSLSa3U$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2085794059, "C314@11815L43,313@11787L296:TLValuationVehicleConditionDetailView.kt#y91tc0");
            composer2 = composerStartRestartGroup;
            IconKt.m3744Iconww6aTOc(PainterResources_androidKt.painterResource(R.drawable.ic_chevron_thin, composerStartRestartGroup, 0), (String) null, RotateKt.rotate(SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(24.0f)), z ? -90.0f : 90.0f), z2 ? ColorKt.getPrimaryBlue() : ColorsKt.getDisabledGrey(), composer2, Painter.$stable | 48, 0);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationVehicleConditionDetailViewKt.RatingNavigationButtonView$lambda$2(z, z2, onTapped, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RatingNavigationButtonView$lambda$0$0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:26:0x0054  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:34:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:45:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x008e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00be  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:66:0x011c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0121  */
    /* JADX WARN: Code duplicated, block: B:71:0x012b  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    public static final void RadioButtonView(final boolean z, boolean z2, final Function1<? super Boolean, Unit> onToggled, Composer composer, final int i, final int i2) {
        int i3;
        boolean z3;
        boolean z4;
        final boolean z5;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        boolean z6;
        Icons.Filled filled;
        ImageVector radioButtonUnchecked;
        long grey62;
        Modifier.Companion companionM1490clickableoSLSa3U$default;
        boolean z7;
        boolean z8;
        boolean z9;
        Object objRememberedValue;
        int i4;
        Intrinsics.checkNotNullParameter(onToggled, "onToggled");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1124608965);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RadioButtonView)N(isSelected,isEnabled,onToggled)330@12223L352:TLValuationVehicleConditionDetailView.kt#y91tc0");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 == 0) {
            if ((i & 48) == 0) {
                z3 = z2;
                i3 |= composerStartRestartGroup.changed(z3) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(onToggled)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            if ((i3 & 147) != 146) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z4, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                z5 = z3;
            } else {
                if (i5 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1124608965, i3, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.RadioButtonView (TLValuationVehicleConditionDetailView.kt:329)");
                }
                filled = Icons.Filled.INSTANCE;
                if (z) {
                    radioButtonUnchecked = CheckCircleKt.getCheckCircle(filled);
                } else {
                    radioButtonUnchecked = RadioButtonUncheckedKt.getRadioButtonUnchecked(filled);
                }
                if (z) {
                    grey62 = ColorKt.getPrimaryBlue();
                } else {
                    grey62 = ColorsKt.getGrey62();
                }
                Modifier modifierM2090size3ABfNKs = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f));
                if (z6) {
                    composerStartRestartGroup.startReplaceGroup(1582556479);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "336@12528L26");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1582556789, "CC(remember):TLValuationVehicleConditionDetailView.kt#9igjgp");
                    if ((i3 & 896) == 256) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if ((i3 & 14) == 4) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    z9 = z7 | z8;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z9 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return TLValuationVehicleConditionDetailViewKt.RadioButtonView$lambda$0$0(onToggled, z);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    companionM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(companion, false, null, null, null, (Function0) objRememberedValue, 15, null);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1582557795);
                    composerStartRestartGroup.endReplaceGroup();
                    companionM1490clickableoSLSa3U$default = Modifier.INSTANCE;
                }
                IconKt.m3745Iconww6aTOc(radioButtonUnchecked, (String) null, modifierM2090size3ABfNKs.then(companionM1490clickableoSLSa3U$default), grey62, composerStartRestartGroup, 48, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                z5 = z6;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TLValuationVehicleConditionDetailViewKt.RadioButtonView$lambda$1(z, z5, onToggled, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z3 = z2;
        if ((i & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(onToggled)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            i3 |= i4;
        }
        if ((i3 & 147) != 146) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z4, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            z5 = z3;
        } else {
            if (i5 != 0) {
                z6 = true;
            } else {
                z6 = z3;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1124608965, i3, -1, "com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.RadioButtonView (TLValuationVehicleConditionDetailView.kt:329)");
            }
            filled = Icons.Filled.INSTANCE;
            if (z) {
                radioButtonUnchecked = CheckCircleKt.getCheckCircle(filled);
            } else {
                radioButtonUnchecked = RadioButtonUncheckedKt.getRadioButtonUnchecked(filled);
            }
            if (z) {
                grey62 = ColorKt.getPrimaryBlue();
            } else {
                grey62 = ColorsKt.getGrey62();
            }
            Modifier modifierM2090size3ABfNKs2 = SizeKt.m2090size3ABfNKs(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f));
            if (z6) {
                composerStartRestartGroup.startReplaceGroup(1582556479);
                ComposerKt.sourceInformation(composerStartRestartGroup, "336@12528L26");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1582556789, "CC(remember):TLValuationVehicleConditionDetailView.kt#9igjgp");
                if ((i3 & 896) == 256) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if ((i3 & 14) == 4) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                z9 = z7 | z8;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z9) {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TLValuationVehicleConditionDetailViewKt.RadioButtonView$lambda$0$0(onToggled, z);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TLValuationVehicleConditionDetailViewKt.RadioButtonView$lambda$0$0(onToggled, z);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                companionM1490clickableoSLSa3U$default = ClickableKt.m1490clickableoSLSa3U$default(companion2, false, null, null, null, (Function0) objRememberedValue, 15, null);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1582557795);
                composerStartRestartGroup.endReplaceGroup();
                companionM1490clickableoSLSa3U$default = Modifier.INSTANCE;
            }
            IconKt.m3745Iconww6aTOc(radioButtonUnchecked, (String) null, modifierM2090size3ABfNKs2.then(companionM1490clickableoSLSa3U$default), grey62, composerStartRestartGroup, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            z5 = z6;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.views.workFile.areas.tlValuation.vehicleCondition.TLValuationVehicleConditionDetailViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TLValuationVehicleConditionDetailViewKt.RadioButtonView$lambda$1(z, z5, onToggled, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioButtonView$lambda$0$0(Function1 function1, boolean z) {
        function1.invoke(Boolean.valueOf(!z));
        return Unit.INSTANCE;
    }

    private static final void dismiss(MutableState<Boolean> mutableState, NavHostController navHostController) {
        if (mutableState.getValue().booleanValue()) {
            return;
        }
        mutableState.setValue(true);
        navHostController.popBackStack();
    }

    private static final VehicleConditionDetailModel TLValuationVehicleConditionDetailView$lambda$0(State<VehicleConditionDetailModel> state) {
        return state.getValue();
    }
}
