package com.cccis.cccone.app.ui.compose.component.form;

import android.content.Context;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DatePickerDialog_androidKt;
import androidx.compose.material3.DatePickerKt;
import androidx.compose.material3.DatePickerState;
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
import com.cccis.cccone.R;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.Instant;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.OverloadMarker;
import kotlinx.datetime.TimeZone;
import kotlinx.datetime.TimeZoneKt;
import kotlinx.datetime.TimeZoneKt__TimeZoneJvmKt;

/* JADX INFO: compiled from: FormFieldDateView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\u001aI\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u00010\nH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r²\u0006\u0010\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fX\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u008e\u0002"}, d2 = {"FormFieldDateView", "", "modifier", "Landroidx/compose/ui/Modifier;", "width", "Landroidx/compose/ui/unit/Dp;", "viewModel", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "Lkotlinx/datetime/LocalDateTime;", "onDateChanged", "Lkotlin/Function1;", "FormFieldDateView-ZfJ5j_A", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/unit/Dp;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "androidApp", "model", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "showPicker", ""}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FormFieldDateViewKt {
    static final Unit FormFieldDateView_ZfJ5j_A$lambda$5(Modifier modifier, Dp dp, FormFieldPropertyViewModel formFieldPropertyViewModel, Function1 function1, int i, int i2, Composer composer, int i3) {
        m10728FormFieldDateViewZfJ5j_A(modifier, dp, formFieldPropertyViewModel, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:104:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:107:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0074  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    /* JADX WARN: Code duplicated, block: B:41:0x0084  */
    /* JADX WARN: Code duplicated, block: B:44:0x008d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x008f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:50:0x009b  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:59:0x0129  */
    /* JADX WARN: Code duplicated, block: B:65:0x015e  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x024e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0253  */
    /* JADX WARN: Code duplicated, block: B:79:0x025e  */
    /* JADX WARN: Code duplicated, block: B:80:0x0265  */
    /* JADX WARN: Code duplicated, block: B:82:0x026f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0274  */
    /* JADX WARN: Code duplicated, block: B:90:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:93:0x031f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0342  */
    /* JADX WARN: Code duplicated, block: B:99:0x0397  */
    /* JADX INFO: renamed from: FormFieldDateView-ZfJ5j_A, reason: not valid java name */
    public static final void m10728FormFieldDateViewZfJ5j_A(Modifier modifier, Dp dp, final FormFieldPropertyViewModel<LocalDateTime> formFieldPropertyViewModel, Function1<? super LocalDateTime, Unit> onDateChanged, Composer composer, final int i, final int i2) {
        Modifier modifier2;
        int i3;
        Dp dp2;
        boolean z;
        final Function1<? super LocalDateTime, Unit> function1;
        final Modifier modifier3;
        final Dp dp3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        Dp dp4;
        final Context context;
        final FocusManager focusManager;
        final State stateCollectAsState;
        Object objRememberedValue;
        final CoroutineScope coroutineScope;
        Object objRememberedValue2;
        MutableState mutableState;
        LocalDateTime value;
        Long lValueOf;
        final DatePickerState datePickerStateM3580rememberDatePickerStateEU0dCGE;
        Function0<ComposeUiNode> constructor;
        FormFieldValidationError validationError;
        String message;
        long secondaryText;
        boolean zChangedInstance;
        Object objRememberedValue3;
        final MutableState mutableState2;
        boolean zChangedInstance2;
        Object objRememberedValue4;
        Instant instant$default;
        int i4;
        int i5;
        final FormFieldPropertyViewModel<LocalDateTime> viewModel = formFieldPropertyViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onDateChanged, "onDateChanged");
        Composer composerStartRestartGroup = composer.startRestartGroup(472137202);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FormFieldDateView)N(modifier,width:c#ui.unit.Dp,viewModel,onDateChanged)52@2198L7,53@2247L7,54@2288L16,56@2350L24,57@2397L34,58@2458L126,62@2590L3116:FormFieldDateView.kt#4no5a7");
        int i6 = i2 & 1;
        if (i6 != 0) {
            i3 = i | 6;
            modifier2 = modifier;
        } else if ((i & 6) == 0) {
            modifier2 = modifier;
            i3 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i;
        } else {
            modifier2 = modifier;
            i3 = i;
        }
        int i7 = i2 & 2;
        if (i7 == 0) {
            if ((i & 48) == 0) {
                dp2 = dp;
                i3 |= composerStartRestartGroup.changed(dp2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(viewModel)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(onDateChanged)) {
                    i4 = 2048;
                } else {
                    i4 = 1024;
                }
                i3 |= i4;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                function1 = onDateChanged;
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                dp3 = dp2;
            } else {
                if (i6 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i7 != 0) {
                    dp4 = null;
                } else {
                    dp4 = dp2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(472137202, i3, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDateView (FormFieldDateView.kt:51)");
                }
                ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localContext);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume;
                ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localFocusManager);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                focusManager = (FocusManager) objConsume2;
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                final String display = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).getDisplay();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1542666892, "CC(remember):FormFieldDateView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                value = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).getValue();
                if (value != null || (instant$default = TimeZoneKt__TimeZoneJvmKt.toInstant$default(value, TimeZone.INSTANCE.getUTC(), (OverloadMarker) null, 2, (Object) null)) == null) {
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(instant$default.toEpochMilliseconds());
                }
                int i8 = i3;
                datePickerStateM3580rememberDatePickerStateEU0dCGE = DatePickerKt.m3580rememberDatePickerStateEU0dCGE(lValueOf, null, null, 0, null, composerStartRestartGroup, 0, 30);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1079665524, "C75@3152L664,94@3842L330,102@4195L383,63@2625L1963:FormFieldDateView.kt#4no5a7");
                String label = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).getLabel();
                boolean zIsEnabled = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).isEnabled();
                boolean zIsReadOnly = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).isReadOnly();
                boolean zIsFocused = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).isFocused();
                boolean hasRequiredFieldError = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).getHasRequiredFieldError();
                validationError = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).getValidationError();
                if (validationError != null) {
                    message = validationError.getMessage();
                } else {
                    message = null;
                }
                if (FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                    secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                } else if (FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).getHasWarning()) {
                    secondaryText = ColorsKt.getWarningOrange();
                } else {
                    secondaryText = ColorKt.getSecondaryText();
                }
                Modifier modifier4 = companion;
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-367506819, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$0(display, stateCollectAsState, (Dp) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-1118021742, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$1(stateCollectAsState, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1073503189, "CC(remember):FormFieldDateView.kt#9igjgp");
                zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changedInstance(viewModel);
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    mutableState2 = mutableState;
                    Function0 function0 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$2$0(coroutineScope, context, focusManager, formFieldPropertyViewModel, mutableState2);
                        }
                    };
                    viewModel = formFieldPropertyViewModel;
                    composerStartRestartGroup.updateRememberedValue(function0);
                    objRememberedValue3 = function0;
                } else {
                    mutableState2 = mutableState;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                int i9 = (i8 << 3) & 896;
                String str = message;
                Dp dp5 = dp4;
                TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, dp5, label, null, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, str, secondaryText, 0L, null, null, false, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, (Function0) objRememberedValue3, composerStartRestartGroup, i9, 14155776, 61491);
                composerStartRestartGroup = composerStartRestartGroup;
                if (FormFieldDateView_ZfJ5j_A$lambda$2(mutableState2)) {
                    composerStartRestartGroup.startReplaceGroup(1081576952);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "115@4681L110,119@4825L506,131@5365L243,139@5623L67,114@4628L1062");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1073487910, "CC(remember):FormFieldDateView.kt#9igjgp");
                    zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChangedInstance2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$3$0(viewModel, mutableState2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    Function0 function2 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function1 = onDateChanged;
                    DatePickerDialog_androidKt.m3572DatePickerDialogGmEhDVc(function2, ComposableLambdaKt.rememberComposableLambda(218533983, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$4(datePickerStateM3580rememberDatePickerStateEU0dCGE, function1, viewModel, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1199284765, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$5(viewModel, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(-269218584, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$6(datePickerStateM3580rememberDatePickerStateEU0dCGE, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 100666416, 244);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    function1 = onDateChanged;
                    composerStartRestartGroup.startReplaceGroup(1082620598);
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
                dp3 = dp5;
                modifier3 = modifier4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                final Function1<? super LocalDateTime, Unit> function3 = function1;
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$5(modifier3, dp3, viewModel, function3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        dp2 = dp;
        if ((i & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(viewModel)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i3 |= i5;
        }
        if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changedInstance(onDateChanged)) {
                i4 = 2048;
            } else {
                i4 = 1024;
            }
            i3 |= i4;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            function1 = onDateChanged;
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            dp3 = dp2;
        } else {
            if (i6 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (i7 != 0) {
                dp4 = null;
            } else {
                dp4 = dp2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(472137202, i3, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDateView (FormFieldDateView.kt:51)");
            }
            ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume3 = composerStartRestartGroup.consume(localContext2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume3;
            ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localFocusManager2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            focusManager = (FocusManager) objConsume4;
            stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            final String display2 = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).getDisplay();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1542666892, "CC(remember):FormFieldDateView.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            value = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).getValue();
            if (value != null) {
                lValueOf = null;
            } else {
                lValueOf = null;
            }
            int i10 = i3;
            datePickerStateM3580rememberDatePickerStateEU0dCGE = DatePickerKt.m3580rememberDatePickerStateEU0dCGE(lValueOf, null, null, 0, null, composerStartRestartGroup, 0, 30);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM5689constructorimpl2 = Updater.m5689constructorimpl(composerStartRestartGroup);
            Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1079665524, "C75@3152L664,94@3842L330,102@4195L383,63@2625L1963:FormFieldDateView.kt#4no5a7");
            String label2 = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).getLabel();
            boolean zIsEnabled2 = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).isEnabled();
            boolean zIsReadOnly2 = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).isReadOnly();
            boolean zIsFocused2 = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).isFocused();
            boolean hasRequiredFieldError2 = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).getHasRequiredFieldError();
            validationError = FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).getValidationError();
            if (validationError != null) {
                message = validationError.getMessage();
            } else {
                message = null;
            }
            if (FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).getHasRequiredFieldError()) {
                secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
            } else if (FormFieldDateView_ZfJ5j_A$lambda$0(stateCollectAsState).getHasWarning()) {
                secondaryText = ColorsKt.getWarningOrange();
            } else {
                secondaryText = ColorKt.getSecondaryText();
            }
            Modifier modifier5 = companion;
            ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-367506819, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$0(display2, stateCollectAsState, (Dp) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-1118021742, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$1(stateCollectAsState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1073503189, "CC(remember):FormFieldDateView.kt#9igjgp");
            zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(focusManager) | composerStartRestartGroup.changedInstance(viewModel);
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance) {
                mutableState2 = mutableState;
                Function0 function4 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$2$0(coroutineScope, context, focusManager, formFieldPropertyViewModel, mutableState2);
                    }
                };
                viewModel = formFieldPropertyViewModel;
                composerStartRestartGroup.updateRememberedValue(function4);
                objRememberedValue3 = function4;
            } else {
                mutableState2 = mutableState;
                Function0 function5 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$2$0(coroutineScope, context, focusManager, formFieldPropertyViewModel, mutableState2);
                    }
                };
                viewModel = formFieldPropertyViewModel;
                composerStartRestartGroup.updateRememberedValue(function5);
                objRememberedValue3 = function5;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i11 = (i10 << 3) & 896;
            String str2 = message;
            Dp dp6 = dp4;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(null, 0.0f, dp6, label2, null, null, zIsEnabled2, zIsReadOnly2, zIsFocused2, hasRequiredFieldError2, str2, secondaryText, 0L, null, null, false, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda4, (Function0) objRememberedValue3, composerStartRestartGroup, i11, 14155776, 61491);
            composerStartRestartGroup = composerStartRestartGroup;
            if (FormFieldDateView_ZfJ5j_A$lambda$2(mutableState2)) {
                composerStartRestartGroup.startReplaceGroup(1081576952);
                ComposerKt.sourceInformation(composerStartRestartGroup, "115@4681L110,119@4825L506,131@5365L243,139@5623L67,114@4628L1062");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1073487910, "CC(remember):FormFieldDateView.kt#9igjgp");
                zChangedInstance2 = composerStartRestartGroup.changedInstance(viewModel);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChangedInstance2) {
                    objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$3$0(viewModel, mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$3$0(viewModel, mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                Function0 function6 = (Function0) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function1 = onDateChanged;
                DatePickerDialog_androidKt.m3572DatePickerDialogGmEhDVc(function6, ComposableLambdaKt.rememberComposableLambda(218533983, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$4(datePickerStateM3580rememberDatePickerStateEU0dCGE, function1, viewModel, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1199284765, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$5(viewModel, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(-269218584, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$6(datePickerStateM3580rememberDatePickerStateEU0dCGE, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 100666416, 244);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                function1 = onDateChanged;
                composerStartRestartGroup.startReplaceGroup(1082620598);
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
            dp3 = dp6;
            modifier3 = modifier5;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1 function7 = function1;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$5(modifier3, dp3, viewModel, function7, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean FormFieldDateView_ZfJ5j_A$lambda$2(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void FormFieldDateView_ZfJ5j_A$lambda$3(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldDateView_ZfJ5j_A$lambda$4$0(String str, State state, Dp dp, Composer composer, int i) {
        long jM6586copywmQWz5c$default;
        ComposerKt.sourceInformation(composer, "CN(it:c#ui.unit.Dp):FormFieldDateView.kt#4no5a7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-367506819, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDateView.<anonymous>.<anonymous> (FormFieldDateView.kt:76)");
            }
            if (!StringsKt.isBlank(str)) {
                composer.startReplaceGroup(-523940177);
                ComposerKt.sourceInformation(composer, "77@3215L150");
                TextKt.m4297TextNvy7gAk(str, null, ColorKt.getPrimaryText(), null, TextUnitKt.getSp(15), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 24960, 0, 262122);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-523738832);
                ComposerKt.sourceInformation(composer, "83@3411L373");
                String placeholder = FormFieldDateView_ZfJ5j_A$lambda$0(state).getPlaceholder();
                if (placeholder == null) {
                    placeholder = "";
                }
                long sp = TextUnitKt.getSp(15);
                if (FormFieldDateView_ZfJ5j_A$lambda$0(state).isFocused()) {
                    jM6586copywmQWz5c$default = ColorsKt.getPrimaryBlue();
                } else {
                    jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(ColorKt.getLightGrey(), FormFieldDateView_ZfJ5j_A$lambda$0(state).isEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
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
    public static final Unit FormFieldDateView_ZfJ5j_A$lambda$4$1(State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C96@3897L52,95@3860L298:FormFieldDateView.kt#4no5a7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1118021742, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDateView.<anonymous>.<anonymous> (FormFieldDateView.kt:95)");
            }
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.ic_account_calendar, composer, 0), (String) null, SizeKt.m2092sizeVpY3zN4(Modifier.INSTANCE, Dp.m9424constructorimpl(20.0f), Dp.m9424constructorimpl(14.0f)), (Alignment) null, (ContentScale) null, (!FormFieldDateView_ZfJ5j_A$lambda$0(state).isEnabled() || FormFieldDateView_ZfJ5j_A$lambda$0(state).isReadOnly()) ? 0.5f : 1.0f, (ColorFilter) null, composer, Painter.$stable | 432, 88);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldDateView_ZfJ5j_A$lambda$4$2$0(CoroutineScope coroutineScope, Context context, FocusManager focusManager, FormFieldPropertyViewModel formFieldPropertyViewModel, MutableState mutableState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FormFieldDateViewKt$FormFieldDateView$1$3$1$1(context, focusManager, formFieldPropertyViewModel, mutableState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldDateView_ZfJ5j_A$lambda$4$3$0(FormFieldPropertyViewModel formFieldPropertyViewModel, MutableState mutableState) {
        formFieldPropertyViewModel.onFocusChanged(false);
        FormFieldDateView_ZfJ5j_A$lambda$3(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldDateView_ZfJ5j_A$lambda$4$4(final DatePickerState datePickerState, final Function1 function1, final FormFieldPropertyViewModel formFieldPropertyViewModel, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C120@4864L389,120@4847L466:FormFieldDateView.kt#4no5a7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(218533983, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDateView.<anonymous>.<anonymous> (FormFieldDateView.kt:120)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -442238204, "CC(remember):FormFieldDateView.kt#9igjgp");
            boolean zChanged = composer.changed(datePickerState) | composer.changed(function1) | composer.changedInstance(formFieldPropertyViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$4$0$0(datePickerState, function1, formFieldPropertyViewModel, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.Button((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FormFieldDateViewKt.INSTANCE.getLambda$850310767$androidApp(), composer, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldDateView_ZfJ5j_A$lambda$4$4$0$0(DatePickerState datePickerState, Function1 function1, FormFieldPropertyViewModel formFieldPropertyViewModel, MutableState mutableState) {
        Long selectedDateMillis = datePickerState.getSelectedDateMillis();
        if (selectedDateMillis != null) {
            function1.invoke(TimeZoneKt.toLocalDateTime(Instant.INSTANCE.fromEpochMilliseconds(selectedDateMillis.longValue()), TimeZone.INSTANCE.getUTC()));
        }
        formFieldPropertyViewModel.onFocusChanged(false);
        FormFieldDateView_ZfJ5j_A$lambda$3(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldDateView_ZfJ5j_A$lambda$4$5(final FormFieldPropertyViewModel formFieldPropertyViewModel, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C132@5404L122,132@5387L203:FormFieldDateView.kt#4no5a7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1199284765, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDateView.<anonymous>.<anonymous> (FormFieldDateView.kt:132)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1461425207, "CC(remember):FormFieldDateView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(formFieldPropertyViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldDateViewKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FormFieldDateViewKt.FormFieldDateView_ZfJ5j_A$lambda$4$5$0$0(formFieldPropertyViewModel, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.Button((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$FormFieldDateViewKt.INSTANCE.getLambda$1831061549$androidApp(), composer, 805306368, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldDateView_ZfJ5j_A$lambda$4$5$0$0(FormFieldPropertyViewModel formFieldPropertyViewModel, MutableState mutableState) {
        formFieldPropertyViewModel.onFocusChanged(false);
        FormFieldDateView_ZfJ5j_A$lambda$3(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldDateView_ZfJ5j_A$lambda$4$6(DatePickerState datePickerState, ColumnScope DatePickerDialog, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(DatePickerDialog, "$this$DatePickerDialog");
        ComposerKt.sourceInformation(composer, "C140@5641L35:FormFieldDateView.kt#4no5a7");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-269218584, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldDateView.<anonymous>.<anonymous> (FormFieldDateView.kt:140)");
            }
            DatePickerKt.DatePicker(datePickerState, null, null, null, null, null, false, null, composer, 0, 254);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final FormFieldProperty<LocalDateTime> FormFieldDateView_ZfJ5j_A$lambda$0(State<FormFieldProperty<LocalDateTime>> state) {
        return state.getValue();
    }
}
