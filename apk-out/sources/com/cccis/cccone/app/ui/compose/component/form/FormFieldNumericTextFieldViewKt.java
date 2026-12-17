package com.cccis.cccone.app.ui.compose.component.form;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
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
import com.cccis.cccone.app.ui.compose.component.CCCTextFieldKt;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.inputFilter.CCCDecimalNumberFormatter;
import com.cccis.cccone.app.ui.inputFilter.EmojiInputFilter;
import com.cccis.cccone.app.ui.inputFilter.ITextInputFilter;
import com.cccis.cccone.app.ui.inputFilter.NumericRangeInputFilter;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.IFormFieldValidatable;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.NumericFormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.NumericFormFieldPropertyViewModel;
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
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: FormFieldNumericTextFieldView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000d\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000f\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001aÔ\u0001\u0010\u0000\u001a\u00020\u0001\"\u0014\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u0003*\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0015\b\n\u0010\u0014\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0015¢\u0006\u0002\b\u00162\u0018\b\n\u0010\u0017\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00182\u001e\b\n\u0010\u0019\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001aH\u0087\bø\u0001\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\r\u0010\u001e\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u001f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 ²\u0006&\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u00020\"\"\u0014\b\u0000\u0010\u0002\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u0003*\u00020\u0004X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020$X\u008a\u008e\u0002"}, d2 = {"FormFieldNumericTextFieldView", "", "T", "", "", "modifier", "Landroidx/compose/ui/Modifier;", "width", "Landroidx/compose/ui/unit/Dp;", "viewModel", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldPropertyViewModel;", "height", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "isErrorIgnored", "", "numberFormatter", "Lcom/cccis/cccone/app/ui/inputFilter/CCCDecimalNumberFormatter;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "rightView", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "onChange", "Lkotlin/Function1;", "onChangeOfValueAndText", "Lkotlin/Function2;", "", "FormFieldNumericTextFieldView-QKbqJNY", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/unit/Dp;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldPropertyViewModel;FIZLcom/cccis/cccone/app/ui/inputFilter/CCCDecimalNumberFormatter;Landroidx/compose/foundation/text/KeyboardOptions;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "PreviewFormFieldNumericTextFieldView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "property", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/NumericFormFieldProperty;", "textFieldValueState", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FormFieldNumericTextFieldViewKt {
    static final Unit PreviewFormFieldNumericTextFieldView$lambda$2(int i, Composer composer, int i2) {
        PreviewFormFieldNumericTextFieldView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: FormFieldNumericTextFieldView-QKbqJNY, reason: not valid java name */
    public static final /* synthetic */ <T extends Number & Comparable<? super T>> void m10737FormFieldNumericTextFieldViewQKbqJNY(Modifier modifier, Dp dp, final NumericFormFieldPropertyViewModel<T> viewModel, float f, int i, boolean z, CCCDecimalNumberFormatter cCCDecimalNumberFormatter, KeyboardOptions keyboardOptions, Function2<? super Composer, ? super Integer, Unit> function2, Function1<? super T, Unit> function1, Function2<? super T, ? super String, Unit> function3, Composer composer, int i2, int i3, int i4) {
        final String str;
        FormFieldValidationError validationError;
        long warningOrange;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ComposerKt.sourceInformationMarkerStart(composer, -1845743762, "CC(FormFieldNumericTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,isErrorIgnored,numberFormatter,keyboardOptions,rightView,onChange,onChangeOfValueAndText)65@3127L29,66@3193L16,77@3571L7,79@3611L275,90@3917L356,90@3892L381,120@4925L3557,105@4280L4208:FormFieldNumericTextFieldView.kt#4no5a7");
        Modifier.Companion companion = (i4 & 1) != 0 ? Modifier.INSTANCE : modifier;
        Dp dp2 = (i4 & 2) != 0 ? null : dp;
        float fM9424constructorimpl = (i4 & 8) != 0 ? Dp.m9424constructorimpl(38.0f) : f;
        final int iM9282getStarte0LSkKk = (i4 & 16) != 0 ? TextAlign.INSTANCE.m9282getStarte0LSkKk() : i;
        final boolean z2 = (i4 & 32) != 0 ? false : z;
        final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = (i4 & 64) != 0 ? null : cCCDecimalNumberFormatter;
        final KeyboardOptions keyboardOptions2 = (i4 & 128) != 0 ? null : keyboardOptions;
        final Function2<? super Composer, ? super Integer, Unit> function4 = (i4 & 256) != 0 ? null : function2;
        final Function1<? super T, Unit> function5 = (i4 & 512) != 0 ? null : function1;
        final Function2<? super T, ? super String, Unit> function6 = (i4 & 1024) != 0 ? null : function3;
        ComposerKt.sourceInformationMarkerStart(composer, 61759371, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new FocusRequester();
            composer.updateRememberedValue(objRememberedValue);
        }
        final FocusRequester focusRequester = (FocusRequester) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composer, 0, 1);
        String display = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).getDisplay();
        if (display.length() == 0) {
            if (m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).getValue() != null) {
                display = String.valueOf(m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).getValue());
            } else {
                display = (m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).getPlaceholder() == null || m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).isFocused()) ? "" : String.valueOf(m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).getPlaceholder());
            }
        }
        String str2 = display;
        ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localFocusManager);
        ComposerKt.sourceInformationMarkerEnd(composer);
        FocusManager focusManager = (FocusManager) objConsume;
        ComposerKt.sourceInformationMarkerStart(composer, 61775105, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            str = str2;
            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(str2, str2.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : TextRangeKt.TextRange(str2.length(), str2.length()), (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
            composer.updateRememberedValue(objRememberedValue2);
        } else {
            companion = companion;
            str = str2;
        }
        final MutableState mutableState = (MutableState) objRememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        NumericFormFieldProperty numericFormFieldPropertyM10738FormFieldNumericTextFieldView_QKbqJNY$lambda1 = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState);
        ComposerKt.sourceInformationMarkerStart(composer, 61784978, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
        boolean zChanged = composer.changed(str) | composer.changed(stateCollectAsState) | composer.changedInstance(focusManager);
        Object objRememberedValue3 = composer.rememberedValue();
        if (zChanged || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue3 = (Function2) new FormFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1(str, focusManager, stateCollectAsState, mutableState, null);
            composer.updateRememberedValue(objRememberedValue3);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(numericFormFieldPropertyM10738FormFieldNumericTextFieldView_QKbqJNY$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue3, composer, 0);
        String label = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).getLabel();
        boolean zIsEnabled = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).isEnabled();
        boolean zIsReadOnly = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).isReadOnly();
        boolean zIsFocused = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).isFocused();
        boolean hasRequiredFieldError = z2 ? false : m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).getHasRequiredFieldError();
        String message = (z2 || (validationError = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).getValidationError()) == null) ? null : validationError.getMessage();
        if (m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).getHasRequiredFieldError()) {
            warningOrange = ColorKt.getRed();
        } else {
            warningOrange = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
        }
        Intrinsics.needClassReification();
        final float f2 = fM9424constructorimpl;
        TextBoxViewKt.m10702TextBoxViewGst9eN8(companion, f2, dp2, label, null, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, warningOrange, 0L, null, null, true, ComposableLambdaKt.rememberComposableLambda(1589401599, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Dp dp3, Composer composer2, Integer num) {
                m10744invoke8Feqmps(dp3.m9438unboximpl(), composer2, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
            public final void m10744invoke8Feqmps(float f3, Composer composer2, int i5) {
                KeyboardOptions keyboardOptions3;
                ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)121@4939L3533:FormFieldNumericTextFieldView.kt#4no5a7");
                if (!composer2.shouldExecute((i5 & 17) != 16, i5 & 1)) {
                    composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1589401599, i5, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNumericTextFieldView.<anonymous> (FormFieldNumericTextFieldView.kt:121)");
                }
                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2);
                Alignment center = Alignment.INSTANCE.getCenter();
                float f4 = f2;
                FocusRequester focusRequester2 = focusRequester;
                final NumericFormFieldPropertyViewModel<T> numericFormFieldPropertyViewModel = viewModel;
                final String str3 = str;
                boolean z3 = z2;
                int i6 = iM9282getStarte0LSkKk;
                KeyboardOptions keyboardOptions4 = keyboardOptions2;
                final CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                final State<NumericFormFieldProperty<T>> state = stateCollectAsState;
                final Function2<T, String, Unit> function7 = function6;
                final Function1<T, Unit> function8 = function5;
                Function2<Composer, Integer, Unit> function9 = function4;
                final MutableState<TextFieldValue> mutableState2 = mutableState;
                ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor);
                } else {
                    composer2.useNode();
                }
                Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer2);
                Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 204021606, "C133@5402L395,174@7629L811,145@5986L503,127@5126L3332:FormFieldNumericTextFieldView.kt#4no5a7");
                Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f4), focusRequester2);
                ComposerKt.sourceInformationMarkerStart(composer2, -1101791420, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(numericFormFieldPropertyViewModel) | composer2.changed(str3);
                Object objRememberedValue4 = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$2$1$1$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                            invoke2(focusState);
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(FocusState focusState) {
                            Intrinsics.checkNotNullParameter(focusState, "focusState");
                            numericFormFieldPropertyViewModel.onFocusChanged(focusState.isFocused());
                            if (focusState.isFocused()) {
                                MutableState<TextFieldValue> mutableState3 = mutableState2;
                                TextFieldValue textFieldValueM10739FormFieldNumericTextFieldView_QKbqJNY$lambda4 = FormFieldNumericTextFieldViewKt.m10739FormFieldNumericTextFieldView_QKbqJNY$lambda4(mutableState3);
                                String str4 = str3;
                                mutableState3.setValue(TextFieldValue.m9093copy3r_uNRQ$default(textFieldValueM10739FormFieldNumericTextFieldView_QKbqJNY$lambda4, str4, TextRangeKt.TextRange(str4.length(), str3.length()), (TextRange) null, 4, (Object) null));
                            }
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue4);
                boolean zIsEnabled2 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).isEnabled();
                boolean zIsReadOnly2 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).isReadOnly();
                TextFieldValue textFieldValueM10739FormFieldNumericTextFieldView_QKbqJNY$lambda4 = FormFieldNumericTextFieldViewKt.m10739FormFieldNumericTextFieldView_QKbqJNY$lambda4(mutableState2);
                List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new NumericRangeInputFilter(FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).getMinValue(), FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).getMaxValue())});
                boolean hasRequiredFieldError2 = z3 ? false : FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).getHasRequiredFieldError();
                boolean z4 = !FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).isMultiLine();
                boolean z5 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).getPlaceholder() != null && !FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).isFocused() && FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).getValue() == null && FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).isMultiLine();
                TextStyle textStyle = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i6, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744445, (DefaultConstructorMarker) null);
                if (keyboardOptions4 == null) {
                    Intrinsics.reifiedOperationMarker(4, "T");
                    keyboardOptions3 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(Number.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                } else {
                    keyboardOptions3 = keyboardOptions4;
                }
                TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, ColorKt.getLightText(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorsKt.getDisabledBackground(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920347008, 28086, 0, 0, 3072, 2147450891, 4095);
                ComposerKt.sourceInformationMarkerStart(composer2, -1101772624, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
                boolean zChangedInstance2 = composer2.changedInstance(cCCDecimalNumberFormatter3) | composer2.changed(state) | composer2.changed(function7) | composer2.changed(function8);
                Object objRememberedValue5 = composer2.rememberedValue();
                if (zChangedInstance2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    Intrinsics.needClassReification();
                    objRememberedValue5 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$2$1$2$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                            invoke2(textFieldValue);
                            return Unit.INSTANCE;
                        }

                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(TextFieldValue newValue) {
                            Object obj;
                            Object obj2;
                            String str4;
                            Intrinsics.checkNotNullParameter(newValue, "newValue");
                            String text = newValue.getText();
                            CCCDecimalNumberFormatter cCCDecimalNumberFormatter4 = cCCDecimalNumberFormatter3;
                            String str5 = (cCCDecimalNumberFormatter4 == null || (str4 = cCCDecimalNumberFormatter4.format(text, FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).getDisplay())) == null) ? text : str4;
                            Function2<T, String, Unit> function10 = function7;
                            String str6 = null;
                            if (function10 == 0) {
                                Function1<T, Unit> function11 = function8;
                                if (function11 != 0) {
                                    Intrinsics.reifiedOperationMarker(4, "T?");
                                    if (Number.class.isAssignableFrom(Object.class)) {
                                        String strReplace$default = StringsKt.replace$default(str5, ",", "", false, 4, (Object) null);
                                        Intrinsics.reifiedOperationMarker(4, "T?");
                                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            Object intOrNull = StringsKt.toIntOrNull(strReplace$default);
                                            Intrinsics.reifiedOperationMarker(1, "T?");
                                            obj = intOrNull;
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            Object longOrNull = StringsKt.toLongOrNull(strReplace$default);
                                            Intrinsics.reifiedOperationMarker(1, "T?");
                                            obj = longOrNull;
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            Object floatOrNull = StringsKt.toFloatOrNull(strReplace$default);
                                            Intrinsics.reifiedOperationMarker(1, "T?");
                                            obj = floatOrNull;
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            Object doubleOrNull = StringsKt.toDoubleOrNull(strReplace$default);
                                            Intrinsics.reifiedOperationMarker(1, "T?");
                                            obj = doubleOrNull;
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            Object shortOrNull = StringsKt.toShortOrNull(strReplace$default);
                                            Intrinsics.reifiedOperationMarker(1, "T?");
                                            obj = shortOrNull;
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            Object byteOrNull = StringsKt.toByteOrNull(strReplace$default);
                                            Intrinsics.reifiedOperationMarker(1, "T?");
                                            obj = byteOrNull;
                                        }
                                        str6 = obj;
                                    } else {
                                        Intrinsics.reifiedOperationMarker(4, "T?");
                                        if (Object.class == String.class) {
                                            Intrinsics.reifiedOperationMarker(1, "T?");
                                            str6 = str5;
                                        }
                                    }
                                    function11.invoke(str6);
                                    return;
                                }
                                return;
                            }
                            Intrinsics.reifiedOperationMarker(4, "T?");
                            if (Number.class.isAssignableFrom(Object.class)) {
                                String strReplace$default2 = StringsKt.replace$default(str5, ",", "", false, 4, (Object) null);
                                Intrinsics.reifiedOperationMarker(4, "T?");
                                KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                                if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                    Object intOrNull2 = StringsKt.toIntOrNull(strReplace$default2);
                                    Intrinsics.reifiedOperationMarker(1, "T?");
                                    obj2 = intOrNull2;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                    Object longOrNull2 = StringsKt.toLongOrNull(strReplace$default2);
                                    Intrinsics.reifiedOperationMarker(1, "T?");
                                    obj2 = longOrNull2;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                    Object floatOrNull2 = StringsKt.toFloatOrNull(strReplace$default2);
                                    Intrinsics.reifiedOperationMarker(1, "T?");
                                    obj2 = floatOrNull2;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                    Object doubleOrNull2 = StringsKt.toDoubleOrNull(strReplace$default2);
                                    Intrinsics.reifiedOperationMarker(1, "T?");
                                    obj2 = doubleOrNull2;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                    Object shortOrNull2 = StringsKt.toShortOrNull(strReplace$default2);
                                    Intrinsics.reifiedOperationMarker(1, "T?");
                                    obj2 = shortOrNull2;
                                } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                    Object byteOrNull2 = StringsKt.toByteOrNull(strReplace$default2);
                                    Intrinsics.reifiedOperationMarker(1, "T?");
                                    obj2 = byteOrNull2;
                                }
                                str6 = obj2;
                            } else {
                                Intrinsics.reifiedOperationMarker(4, "T?");
                                if (Object.class == String.class) {
                                    Intrinsics.reifiedOperationMarker(1, "T?");
                                    str6 = str5;
                                }
                            }
                            function10.invoke(str6, str5);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                CCCTextFieldKt.CCCTextField(textFieldValueM10739FormFieldNumericTextFieldView_QKbqJNY$lambda4, (Function1) objRememberedValue5, modifierOnFocusChanged, zIsEnabled2, zIsReadOnly2, false, textStyle, null, null, null, function9, null, null, null, hasRequiredFieldError2, null, keyboardOptions3, null, z4, 0, 0, true, z5, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119192480);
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
        }, composer, 54), null, null, composer, (i2 & 14) | ((i2 >> 6) & 112) | ((i2 << 3) & 896), 1769472, 421936);
        ComposerKt.sourceInformationMarkerEnd(composer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: FormFieldNumericTextFieldView_QKbqJNY$lambda-4, reason: not valid java name */
    public static final TextFieldValue m10739FormFieldNumericTextFieldView_QKbqJNY$lambda4(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void PreviewFormFieldNumericTextFieldView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-363959063);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PreviewFormFieldNumericTextFieldView)214@9024L249,210@8916L357:FormFieldNumericTextFieldView.kt#4no5a7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-363959063, i, -1, "com.cccis.cccone.app.ui.compose.component.form.PreviewFormFieldNumericTextFieldView (FormFieldNumericTextFieldView.kt:197)");
            }
            final NumericFormFieldPropertyViewModel numericFormFieldPropertyViewModel = new NumericFormFieldPropertyViewModel(new NumericFormFieldProperty("notes", (String) null, (Number) null, (String) null, EventNames.Categories.EVENT_CATEGORY_NAME_NOTES, false, (Number) 0, (Number) null, false, false, false, true, (FormFieldValidationError) null, (LocalDateTime) null, true, 14218, (DefaultConstructorMarker) null), null, 2, null == true ? 1 : 0);
            IFormFieldValidatable.validate$default(numericFormFieldPropertyViewModel, false, 1, null);
            SurfaceKt.m4154SurfaceT9BRK9s(PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(10.0f)), null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(554729156, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNumericTextFieldViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldNumericTextFieldViewKt.PreviewFormFieldNumericTextFieldView$lambda$1(numericFormFieldPropertyViewModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582918, 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNumericTextFieldViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldNumericTextFieldViewKt.PreviewFormFieldNumericTextFieldView$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFormFieldNumericTextFieldView$lambda$1$0$0(NumericFormFieldPropertyViewModel numericFormFieldPropertyViewModel, Integer num) {
        numericFormFieldPropertyViewModel.onValueChanged(num, String.valueOf(num));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: FormFieldNumericTextFieldView_QKbqJNY$lambda-1, reason: not valid java name */
    public static final NumericFormFieldProperty<T> m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(State<NumericFormFieldProperty<T>> state) {
        return (NumericFormFieldProperty) state.getValue();
    }

    static final Unit PreviewFormFieldNumericTextFieldView$lambda$1(final NumericFormFieldPropertyViewModel numericFormFieldPropertyViewModel, Composer composer, int i) {
        State state;
        String str;
        long warningOrange;
        ComposerKt.sourceInformation(composer, "C218@9144L113,215@9034L233:FormFieldNumericTextFieldView.kt#4no5a7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(554729156, i, -1, "com.cccis.cccone.app.ui.compose.component.form.PreviewFormFieldNumericTextFieldView.<anonymous> (FormFieldNumericTextFieldView.kt:215)");
            }
            final float fM9424constructorimpl = Dp.m9424constructorimpl(64.0f);
            ComposerKt.sourceInformationMarkerStart(composer, 518778165, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(numericFormFieldPropertyViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNumericTextFieldViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FormFieldNumericTextFieldViewKt.PreviewFormFieldNumericTextFieldView$lambda$1$0$0(numericFormFieldPropertyViewModel, (Integer) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            final Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, -1845743762, "CC(FormFieldNumericTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,isErrorIgnored,numberFormatter,keyboardOptions,rightView,onChange,onChangeOfValueAndText)65@3127L29,66@3193L16,77@3571L7,79@3611L275,90@3917L356,90@3892L381,120@4925L3557,105@4280L4208:FormFieldNumericTextFieldView.kt#4no5a7");
            Modifier.Companion companion = Modifier.INSTANCE;
            final int iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            ComposerKt.sourceInformationMarkerStart(composer, 61759371, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue2);
            }
            final FocusRequester focusRequester = (FocusRequester) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            State stateCollectAsState = SnapshotStateKt.collectAsState(numericFormFieldPropertyViewModel.getModel(), null, composer, 0, 1);
            String display = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).getDisplay();
            if (display.length() == 0) {
                if (m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).getValue() != null) {
                    display = String.valueOf(m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).getValue());
                } else {
                    display = (m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).getPlaceholder() == null || m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).isFocused()) ? "" : String.valueOf(m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState).getPlaceholder());
                }
            }
            String str2 = display;
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager = (FocusManager) objConsume;
            ComposerKt.sourceInformationMarkerStart(composer, 61775105, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(str2, str2.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : TextRangeKt.TextRange(str2.length(), str2.length()), (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            NumericFormFieldProperty numericFormFieldPropertyM10738FormFieldNumericTextFieldView_QKbqJNY$lambda1 = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(stateCollectAsState);
            ComposerKt.sourceInformationMarkerStart(composer, 61784978, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
            boolean zChanged = composer.changed(str2) | composer.changed(stateCollectAsState) | composer.changedInstance(focusManager);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                state = stateCollectAsState;
                str = str2;
                objRememberedValue4 = (Function2) new FormFieldNumericTextFieldViewKt$FormFieldNumericTextFieldView$1$1(str, focusManager, state, mutableState, null);
                composer.updateRememberedValue(objRememberedValue4);
            } else {
                state = stateCollectAsState;
                str = str2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(numericFormFieldPropertyM10738FormFieldNumericTextFieldView_QKbqJNY$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue4, composer, 0);
            String label = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).getLabel();
            boolean zIsEnabled = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).isEnabled();
            boolean zIsReadOnly = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).isReadOnly();
            boolean zIsFocused = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).isFocused();
            boolean hasRequiredFieldError = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).getHasRequiredFieldError();
            FormFieldValidationError validationError = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).getValidationError();
            String message = validationError != null ? validationError.getMessage() : null;
            if (m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).getHasRequiredFieldError()) {
                warningOrange = ColorKt.getRed();
            } else {
                warningOrange = m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            long j = warningOrange;
            final boolean z = false;
            final KeyboardOptions keyboardOptions = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter = null;
            final Function2 function2 = null;
            final Function2 function3 = null;
            final String str3 = str;
            final State state2 = state;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(companion, fM9424constructorimpl, null, label, null, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, j, 0L, null, null, true, ComposableLambdaKt.rememberComposableLambda(1589401599, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNumericTextFieldViewKt$PreviewFormFieldNumericTextFieldView$lambda$1$$inlined$FormFieldNumericTextFieldView-QKbqJNY$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m10745invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m10745invoke8Feqmps(float f, Composer composer2, int i2) {
                    KeyboardOptions keyboardOptions2;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)121@4939L3533:FormFieldNumericTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i2 & 17) != 16, i2 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1589401599, i2, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNumericTextFieldView.<anonymous> (FormFieldNumericTextFieldView.kt:121)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl;
                    FocusRequester focusRequester2 = focusRequester;
                    final NumericFormFieldPropertyViewModel numericFormFieldPropertyViewModel2 = numericFormFieldPropertyViewModel;
                    final String str4 = str3;
                    boolean z2 = z;
                    int i3 = iM9282getStarte0LSkKk;
                    KeyboardOptions keyboardOptions3 = keyboardOptions;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = cCCDecimalNumberFormatter;
                    final State state3 = state2;
                    final Function2 function4 = function2;
                    final Function1 function5 = function1;
                    Function2 function6 = function3;
                    final MutableState mutableState2 = mutableState;
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM2076height3ABfNKs);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM5689constructorimpl = Updater.m5689constructorimpl(composer2);
                    Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 204021606, "C133@5402L395,174@7629L811,145@5986L503,127@5126L3332:FormFieldNumericTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester2);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1101791420, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(numericFormFieldPropertyViewModel2) | composer2.changed(str4);
                    Object objRememberedValue5 = composer2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNumericTextFieldViewKt$PreviewFormFieldNumericTextFieldView$lambda$1$$inlined$FormFieldNumericTextFieldView-QKbqJNY$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                numericFormFieldPropertyViewModel2.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused()) {
                                    MutableState mutableState3 = mutableState2;
                                    TextFieldValue textFieldValueM10739FormFieldNumericTextFieldView_QKbqJNY$lambda4 = FormFieldNumericTextFieldViewKt.m10739FormFieldNumericTextFieldView_QKbqJNY$lambda4(mutableState3);
                                    String str5 = str4;
                                    mutableState3.setValue(TextFieldValue.m9093copy3r_uNRQ$default(textFieldValueM10739FormFieldNumericTextFieldView_QKbqJNY$lambda4, str5, TextRangeKt.TextRange(str5.length(), str4.length()), (TextRange) null, 4, (Object) null));
                                }
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue5);
                    boolean zIsEnabled2 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state3).isEnabled();
                    boolean zIsReadOnly2 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state3).isReadOnly();
                    TextFieldValue textFieldValueM10739FormFieldNumericTextFieldView_QKbqJNY$lambda4 = FormFieldNumericTextFieldViewKt.m10739FormFieldNumericTextFieldView_QKbqJNY$lambda4(mutableState2);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new NumericRangeInputFilter(FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state3).getMinValue(), FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state3).getMaxValue())});
                    boolean hasRequiredFieldError2 = z2 ? false : FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state3).getHasRequiredFieldError();
                    boolean z3 = !FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state3).isMultiLine();
                    boolean z4 = FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state3).getPlaceholder() != null && !FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state3).isFocused() && FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state3).getValue() == null && FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state3).isMultiLine();
                    TextStyle textStyle = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i3, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744445, (DefaultConstructorMarker) null);
                    if (keyboardOptions3 == null) {
                        keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(Integer.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions2 = keyboardOptions3;
                    }
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, ColorKt.getLightText(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorsKt.getDisabledBackground(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920347008, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1101772624, "CC(remember):FormFieldNumericTextFieldView.kt#9igjgp");
                    boolean zChangedInstance3 = composer2.changedInstance(cCCDecimalNumberFormatter2) | composer2.changed(state3) | composer2.changed(function4) | composer2.changed(function5);
                    Object objRememberedValue6 = composer2.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNumericTextFieldViewKt$PreviewFormFieldNumericTextFieldView$lambda$1$$inlined$FormFieldNumericTextFieldView-QKbqJNY$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue newValue) {
                                Integer intOrNull;
                                Integer intOrNull2;
                                String str5;
                                Intrinsics.checkNotNullParameter(newValue, "newValue");
                                String text = newValue.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                                String str6 = (cCCDecimalNumberFormatter3 == null || (str5 = cCCDecimalNumberFormatter3.format(text, FormFieldNumericTextFieldViewKt.m10738FormFieldNumericTextFieldView_QKbqJNY$lambda1(state3).getDisplay())) == null) ? text : str5;
                                Function2 function7 = function4;
                                Integer num = null;
                                if (function7 == null) {
                                    Function1 function8 = function5;
                                    if (function8 != null) {
                                        if (Number.class.isAssignableFrom(Integer.class)) {
                                            String strReplace$default = StringsKt.replace$default(str6, ",", "", false, 4, (Object) null);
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
                                            num = intOrNull;
                                        } else if (Integer.class == String.class) {
                                            num = (Integer) str6;
                                        }
                                        function8.invoke(num);
                                        return;
                                    }
                                    return;
                                }
                                if (Number.class.isAssignableFrom(Integer.class)) {
                                    String strReplace$default2 = StringsKt.replace$default(str6, ",", "", false, 4, (Object) null);
                                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Integer.class);
                                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                        intOrNull2 = StringsKt.toIntOrNull(strReplace$default2);
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                        intOrNull2 = (Integer) StringsKt.toLongOrNull(strReplace$default2);
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                        intOrNull2 = (Integer) StringsKt.toFloatOrNull(strReplace$default2);
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                        intOrNull2 = (Integer) StringsKt.toDoubleOrNull(strReplace$default2);
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                        intOrNull2 = (Integer) StringsKt.toShortOrNull(strReplace$default2);
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                        intOrNull2 = (Integer) StringsKt.toByteOrNull(strReplace$default2);
                                    }
                                    num = intOrNull2;
                                } else if (Integer.class == String.class) {
                                    num = (Integer) str6;
                                }
                                function7.invoke(num, str6);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10739FormFieldNumericTextFieldView_QKbqJNY$lambda4, (Function1) objRememberedValue6, modifierOnFocusChanged, zIsEnabled2, zIsReadOnly2, false, textStyle, null, null, null, function6, null, null, null, hasRequiredFieldError2, null, keyboardOptions2, null, z3, 0, 0, true, z4, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119192480);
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
            }, composer, 54), null, null, composer, 48, 1769472, 421936);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
