package com.cccis.cccone.app.ui.compose.component.form;

import android.content.Context;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.TimePickerDialogKt;
import androidx.compose.material3.TimePickerKt;
import androidx.compose.material3.TimePickerState;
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
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.core.date.DateTime_ExtKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.services.WorkfileSearchServiceWrapperKt;
import com.cccis.framework.core.android.net.HttpStatusCodes;
import com.cccis.framework.ui.R;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.LocalTime;

/* JADX INFO: compiled from: FormFieldTimeView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u001a;\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00010\bH\u0007¢\u0006\u0002\u0010\t¨\u0006\n²\u0006\u0010\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\fX\u008a\u0084\u0002²\u0006\n\u0010\r\u001a\u00020\u000eX\u008a\u008e\u0002"}, d2 = {"FormFieldTimeView", "", "modifier", "Landroidx/compose/ui/Modifier;", "viewModel", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "Lkotlinx/datetime/LocalDateTime;", "onTimeChanged", "Lkotlin/Function1;", "(Landroidx/compose/ui/Modifier;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "androidApp", "model", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "showPicker", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FormFieldTimeViewKt {
    static final Unit FormFieldTimeView$lambda$5(Modifier modifier, FormFieldPropertyViewModel formFieldPropertyViewModel, Function1 function1, int i, int i2, Composer composer, int i3) {
        FormFieldTimeView(modifier, formFieldPropertyViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void FormFieldTimeView(Modifier modifier, final FormFieldPropertyViewModel<LocalDateTime> formFieldPropertyViewModel, final Function1<? super LocalDateTime, Unit> onTimeChanged, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        final Modifier modifier3;
        LocalTime localTimeNow;
        LocalTime localTimeNow2;
        long warningOrange;
        Object obj;
        final MutableState mutableState;
        final FormFieldPropertyViewModel<LocalDateTime> viewModel = formFieldPropertyViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onTimeChanged, "onTimeChanged");
        Composer composerStartRestartGroup = composer.startRestartGroup(1380823650);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FormFieldTimeView)N(modifier,viewModel,onTimeChanged)52@2228L7,53@2277L7,54@2318L16,56@2380L24,57@2427L34,58@2488L177,63@2671L3257:FormFieldTimeView.kt#4no5a7");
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
            i3 |= composerStartRestartGroup.changedInstance(onTimeChanged) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            Modifier.Companion companion = i4 != 0 ? Modifier.INSTANCE : modifier2;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1380823650, i3, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeView (FormFieldTimeView.kt:51)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final FocusManager focusManager = (FocusManager) objConsume2;
            final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            final String display = FormFieldTimeView$lambda$0(stateCollectAsState).getDisplay();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -173354268, "CC(remember):FormFieldTimeView.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LocalDateTime value = FormFieldTimeView$lambda$0(stateCollectAsState).getValue();
            if (value == null || (localTimeNow = value.getTime()) == null) {
                localTimeNow = DateTime_ExtKt.now(LocalTime.INSTANCE);
            }
            int hour = localTimeNow.getHour();
            LocalDateTime value2 = FormFieldTimeView$lambda$0(stateCollectAsState).getValue();
            if (value2 == null || (localTimeNow2 = value2.getTime()) == null) {
                localTimeNow2 = DateTime_ExtKt.now(LocalTime.INSTANCE);
            }
            final TimePickerState timePickerStateRememberTimePickerState = TimePickerKt.rememberTimePickerState(hour, localTimeNow2.getMinute(), false, composerStartRestartGroup, 0, 4);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            Modifier modifier4 = companion;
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1857503435, "C75@3206L664,94@3896L347,102@4266L383,64@2706L1953:FormFieldTimeView.kt#4no5a7");
            String label = FormFieldTimeView$lambda$0(stateCollectAsState).getLabel();
            boolean zIsEnabled = FormFieldTimeView$lambda$0(stateCollectAsState).isEnabled();
            boolean zIsReadOnly = FormFieldTimeView$lambda$0(stateCollectAsState).isReadOnly();
            boolean zIsFocused = FormFieldTimeView$lambda$0(stateCollectAsState).isFocused();
            boolean hasRequiredFieldError = FormFieldTimeView$lambda$0(stateCollectAsState).getHasRequiredFieldError();
            FormFieldValidationError validationError = FormFieldTimeView$lambda$0(stateCollectAsState).getValidationError();
            String message = validationError != null ? validationError.getMessage() : null;
            if (FormFieldTimeView$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                warningOrange = Color.INSTANCE.m6621getRed0d7_KjU();
            } else {
                warningOrange = FormFieldTimeView$lambda$0(stateCollectAsState).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1734284873, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return FormFieldTimeViewKt.FormFieldTimeView$lambda$4$0(display, stateCollectAsState, (Dp) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(864353474, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FormFieldTimeViewKt.FormFieldTimeView$lambda$4$1(stateCollectAsState, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1602601433, "CC(remember):FormFieldTimeView.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changedInstance(viewModel);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState2;
                obj = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FormFieldTimeViewKt.FormFieldTimeView$lambda$4$2$0(coroutineScope, context, focusManager, formFieldPropertyViewModel, mutableState);
                    }
                };
                viewModel = formFieldPropertyViewModel;
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                mutableState = mutableState2;
                obj = objRememberedValue3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, null, label, null, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, warningOrange, 0L, null, null, false, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, (Function0) obj, composerStartRestartGroup, 0, 14155776, 61495);
            composerStartRestartGroup = composerStartRestartGroup;
            if (FormFieldTimeView$lambda$2(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(1859405253);
                ComposerKt.sourceInformation(composerStartRestartGroup, "116@4856L22,117@4912L641,134@5587L204,141@5845L67,114@4699L1213");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1602582914, "CC(remember):FormFieldTimeView.kt#9igjgp");
                Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldTimeViewKt.FormFieldTimeView$lambda$4$3$0(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                TimePickerDialogKt.m4326TimePickerDialogFItCLgY((Function0) objRememberedValue4, ComposableLambdaKt.rememberComposableLambda(244089204, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldTimeViewKt.FormFieldTimeView$lambda$4$4(timePickerStateRememberTimePickerState, onTimeChanged, viewModel, mutableState, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), ComposableSingletons$FormFieldTimeViewKt.INSTANCE.getLambda$1797176565$androidApp(), null, null, ComposableSingletons$FormFieldTimeViewKt.INSTANCE.m10722getLambda$2133495944$androidApp(), ComposableLambdaKt.rememberComposableLambda(-580408583, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return FormFieldTimeViewKt.FormFieldTimeView$lambda$4$5(mutableState, viewModel, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), null, 0L, ComposableLambdaKt.rememberComposableLambda(-2108115700, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return FormFieldTimeViewKt.FormFieldTimeView$lambda$4$6(timePickerStateRememberTimePickerState, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 807076278, HttpStatusCodes.RequestTimeout);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1860594010);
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
            modifier3 = modifier4;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeViewKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FormFieldTimeViewKt.FormFieldTimeView$lambda$5(modifier3, viewModel, onTimeChanged, i, i2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final boolean FormFieldTimeView$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FormFieldTimeView$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldTimeView$lambda$4$0(String str, State state, Dp dp, Composer composer, int i) {
        long jM6586copywmQWz5c$default;
        ComposerKt.sourceInformation(composer, "CN(it:c#ui.unit.Dp):FormFieldTimeView.kt#4no5a7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1734284873, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeView.<anonymous>.<anonymous> (FormFieldTimeView.kt:76)");
            }
            if (!StringsKt.isBlank(str)) {
                composer.startReplaceGroup(-1918980811);
                ComposerKt.sourceInformation(composer, "77@3269L150");
                TextKt.m4297TextNvy7gAk(str, null, ColorKt.getPrimaryText(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24960, 0, 262122);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1918779466);
                ComposerKt.sourceInformation(composer, "83@3465L373");
                String placeholder = FormFieldTimeView$lambda$0(state).getPlaceholder();
                if (placeholder == null) {
                    placeholder = "";
                }
                long sp = TextUnitKt.getSp(15);
                if (FormFieldTimeView$lambda$0(state).isFocused()) {
                    jM6586copywmQWz5c$default = ColorsKt.getPrimaryBlue();
                } else {
                    jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(ColorKt.getLightGrey(), FormFieldTimeView$lambda$0(state).isEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldTimeView$lambda$4$1(State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C96@3951L69,95@3914L315:FormFieldTimeView.kt#4no5a7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(864353474, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeView.<anonymous>.<anonymous> (FormFieldTimeView.kt:95)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_task_clock, composer, 0), (String) null, SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(14.0f)), (Alignment) null, (ContentScale) null, (!FormFieldTimeView$lambda$0(state).isEnabled() || FormFieldTimeView$lambda$0(state).isReadOnly()) ? 0.5f : 1.0f, (ColorFilter) null, composer, Painter.$stable | 432, 88);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldTimeView$lambda$4$2$0(CoroutineScope coroutineScope, Context context, FocusManager focusManager, FormFieldPropertyViewModel formFieldPropertyViewModel, MutableState mutableState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FormFieldTimeViewKt$FormFieldTimeView$1$3$1$1(context, focusManager, formFieldPropertyViewModel, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldTimeView$lambda$4$3$0(MutableState mutableState) {
        FormFieldTimeView$lambda$3(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldTimeView$lambda$4$4(final TimePickerState timePickerState, final Function1 function1, final FormFieldPropertyViewModel formFieldPropertyViewModel, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C119@4980L474,118@4934L601:FormFieldTimeView.kt#4no5a7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(244089204, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeView.<anonymous>.<anonymous> (FormFieldTimeView.kt:118)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1653473586, "CC(remember):FormFieldTimeView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(timePickerState) | composer.changed(function1) | composer.changedInstance(formFieldPropertyViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FormFieldTimeViewKt.FormFieldTimeView$lambda$4$4$0$0(timePickerState, function1, formFieldPropertyViewModel, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FormFieldTimeViewKt.INSTANCE.m10721getLambda$1731812751$androidApp(), composer, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldTimeView$lambda$4$4$0$0(TimePickerState timePickerState, Function1 function1, FormFieldPropertyViewModel formFieldPropertyViewModel, MutableState mutableState) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, timePickerState.getHour());
        calendar.set(12, timePickerState.getMinute());
        calendar.setLenient(false);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        function1.invoke(WorkfileSearchServiceWrapperKt.toLocalDateTime(time));
        formFieldPropertyViewModel.onFocusChanged(false);
        FormFieldTimeView$lambda$3(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldTimeView$lambda$4$5(final MutableState mutableState, final FormFieldPropertyViewModel formFieldPropertyViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C135@5630L22,135@5655L118,135@5609L164:FormFieldTimeView.kt#4no5a7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-580408583, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeView.<anonymous>.<anonymous> (FormFieldTimeView.kt:135)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 573101615, "CC(remember):FormFieldTimeView.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FormFieldTimeViewKt.FormFieldTimeView$lambda$4$5$0$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1738656758, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FormFieldTimeViewKt.FormFieldTimeView$lambda$4$5$1(formFieldPropertyViewModel, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306374, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldTimeView$lambda$4$5$0$0(MutableState mutableState) {
        FormFieldTimeView$lambda$3(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldTimeView$lambda$4$5$1(FormFieldPropertyViewModel formFieldPropertyViewModel, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C137@5737L14:FormFieldTimeView.kt#4no5a7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1738656758, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeView.<anonymous>.<anonymous>.<anonymous> (FormFieldTimeView.kt:136)");
            }
            formFieldPropertyViewModel.onFocusChanged(false);
            TextKt.m4297TextNvy7gAk("Cancel", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 6, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldTimeView$lambda$4$6(TimePickerState timePickerState, ColumnScope TimePickerDialog, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TimePickerDialog, "$this$TimePickerDialog");
        ComposerKt.sourceInformation(composer, "C142@5863L35:FormFieldTimeView.kt#4no5a7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2108115700, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTimeView.<anonymous>.<anonymous> (FormFieldTimeView.kt:142)");
            }
            TimePickerKt.m4337TimePickermT9BvqQ(timePickerState, null, null, 0, composer, 0, 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final FormFieldProperty<LocalDateTime> FormFieldTimeView$lambda$0(State<FormFieldProperty<LocalDateTime>> state) {
        return state.getValue();
    }
}
