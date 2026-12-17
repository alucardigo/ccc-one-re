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
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import com.cccis.cccone.app.ui.compose.component.CCCTextFieldKt;
import com.cccis.cccone.app.ui.compose.component.TextBoxLabelPosition;
import com.cccis.cccone.app.ui.compose.component.TextBoxViewKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.app.ui.inputFilter.CCCDecimalNumberFormatter;
import com.cccis.cccone.app.ui.inputFilter.EmojiInputFilter;
import com.cccis.cccone.app.ui.inputFilter.ITextInputFilter;
import com.cccis.cccone.app.ui.inputFilter.InvalidCharacterInputFilter;
import com.cccis.cccone.app.ui.inputFilter.MaxLengthInputFilter;
import com.cccis.cccone.constants.EventNames;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.IFormFieldValidatable;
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
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: FormFieldTextFieldView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u009a\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0015\b\n\u0010\u001e\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u001f¢\u0006\u0002\b 2\u0018\b\n\u0010!\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0004\u0012\u00020\u0001\u0018\u00010\"2\u001e\b\n\u0010#\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u0001\u0018\u00010$H\u0087\bø\u0001\u0000¢\u0006\u0004\b&\u0010'\u001a\u001e\u0010(\u001a\u00020%2\n\u0010)\u001a\u0006\u0012\u0002\b\u00030*2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0001\u001a!\u0010+\u001a\u00020,2\n\u0010)\u001a\u0006\u0012\u0002\b\u00030*2\u0006\u0010-\u001a\u00020%H\u0001¢\u0006\u0002\u0010.\u001a\u0014\u0010/\u001a\u000200*\u0002002\u0006\u00101\u001a\u00020%H\u0001\u001a\u001c\u00102\u001a\u0004\u0018\u0001H\u0002\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u00020%H\u0086\b¢\u0006\u0002\u00103\u001a \u00104\u001a\u0004\u0018\u0001H\u0002\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020%H\u0086\b¢\u0006\u0002\u00103\u001a\r\u00105\u001a\u00020\u0001H\u0007¢\u0006\u0002\u00106\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u00067²\u0006\u001c\u0010)\u001a\b\u0012\u0004\u0012\u0002H\u00020*\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003X\u008a\u0084\u0002²\u0006\n\u00108\u001a\u000200X\u008a\u008e\u0002²\u0006\n\u00109\u001a\u00020\u0011X\u008a\u008e\u0002²\u0006\n\u0010:\u001a\u00020\u0011X\u008a\u008e\u0002"}, d2 = {"FormFieldTextFieldView", "", "T", "", "modifier", "Landroidx/compose/ui/Modifier;", "width", "Landroidx/compose/ui/unit/Dp;", "viewModel", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "height", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "labelPosition", "Lcom/cccis/cccone/app/ui/compose/component/TextBoxLabelPosition;", "borderWidth", "isErrorIgnored", "", "supportingTextSize", "Landroidx/compose/ui/unit/TextUnit;", "numberFormatter", "Lcom/cccis/cccone/app/ui/inputFilter/CCCDecimalNumberFormatter;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "textFieldBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "readOnlyTextColor", "readOnlyBackgroundColor", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "rightView", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "onChange", "Lkotlin/Function1;", "onChangeOfValueAndText", "Lkotlin/Function2;", "", "FormFieldTextFieldView-wUVbmXQ", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/unit/Dp;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;FILcom/cccis/cccone/app/ui/compose/component/TextBoxLabelPosition;Landroidx/compose/ui/unit/Dp;ZJLcom/cccis/cccone/app/ui/inputFilter/CCCDecimalNumberFormatter;Landroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Landroidx/compose/ui/text/input/VisualTransformation;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "formFieldText", "property", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "formFieldInitialSelection", "Landroidx/compose/ui/text/TextRange;", "text", "(Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;Ljava/lang/String;)J", "withFormFieldText", "Landroidx/compose/ui/text/input/TextFieldValue;", "newText", "convertToNumberOrString", "(Ljava/lang/String;)Ljava/lang/Object;", "toNumber", "PreviewFormFieldTextFieldView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "textFieldValueState", "hadFocus", "caretToEndPending"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FormFieldTextFieldViewKt {
    static final Unit PreviewFormFieldTextFieldView$lambda$2(int i, Composer composer, int i2) {
        PreviewFormFieldTextFieldView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r37v0 */
    /* JADX WARN: Type inference failed for: r37v1 */
    /* JADX WARN: Type inference failed for: r37v2 */
    /* JADX WARN: Type inference failed for: r60v0, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r9v11, types: [boolean] */
    /* JADX INFO: renamed from: FormFieldTextFieldView-wUVbmXQ, reason: not valid java name */
    public static final /* synthetic */ <T> void m10749FormFieldTextFieldViewwUVbmXQ(Modifier modifier, Dp dp, final FormFieldPropertyViewModel<T> viewModel, float f, int i, TextBoxLabelPosition textBoxLabelPosition, Dp dp2, boolean z, long j, CCCDecimalNumberFormatter cCCDecimalNumberFormatter, KeyboardOptions keyboardOptions, Color color, Color color2, Color color3, VisualTransformation visualTransformation, Function2<? super Composer, ? super Integer, Unit> function2, Function1<? super T, Unit> function1, Function2<? super T, ? super String, Unit> function3, Composer composer, int i2, int i3, int i4) {
        final String str;
        int i5;
        FormFieldValidationError validationError;
        long warningOrange;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
        Modifier modifier2 = (i4 & 1) != 0 ? Modifier.INSTANCE : modifier;
        Dp dp3 = (i4 & 2) != 0 ? null : dp;
        float fM9424constructorimpl = (i4 & 8) != 0 ? Dp.m9424constructorimpl(38.0f) : f;
        final int iM9282getStarte0LSkKk = (i4 & 16) != 0 ? TextAlign.INSTANCE.m9282getStarte0LSkKk() : i;
        TextBoxLabelPosition textBoxLabelPosition2 = (i4 & 32) != 0 ? TextBoxLabelPosition.Top : textBoxLabelPosition;
        Dp dp4 = (i4 & 64) != 0 ? null : dp2;
        boolean z2 = (i4 & 128) != 0 ? false : z;
        long sp = (i4 & 256) != 0 ? TextUnitKt.getSp(11) : j;
        final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = (i4 & 512) != 0 ? null : cCCDecimalNumberFormatter;
        final KeyboardOptions keyboardOptions2 = (i4 & 1024) != 0 ? null : keyboardOptions;
        Color color4 = (i4 & 2048) != 0 ? null : color;
        Color color5 = (i4 & 4096) != 0 ? null : color2;
        Color color6 = (i4 & 8192) != 0 ? null : color3;
        final VisualTransformation visualTransformation2 = (i4 & 16384) != 0 ? null : visualTransformation;
        final Function2<? super Composer, ? super Integer, Unit> function4 = (32768 & i4) != 0 ? null : function2;
        final Function1<? super T, Unit> function5 = (65536 & i4) != 0 ? null : function1;
        final Function2<? super T, ? super String, Unit> function6 = (i4 & 131072) != 0 ? null : function3;
        ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
        Object objRememberedValue = composer.rememberedValue();
        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
            objRememberedValue = new FocusRequester();
            composer.updateRememberedValue(objRememberedValue);
        }
        final FocusRequester focusRequester = (FocusRequester) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composer, 0, 1);
        String strFormFieldText = formFieldText(m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), visualTransformation2);
        ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
        final float f2 = fM9424constructorimpl;
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localFocusManager);
        ComposerKt.sourceInformationMarkerEnd(composer);
        FocusManager focusManager = (FocusManager) objConsume;
        final long jFormFieldInitialSelection = formFieldInitialSelection(m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), strFormFieldText);
        ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText, strFormFieldText.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
            composer.updateRememberedValue(objRememberedValue2);
        }
        final MutableState mutableState = (MutableState) objRememberedValue2;
        ComposerKt.sourceInformationMarkerEnd(composer);
        ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
        Object objRememberedValue3 = composer.rememberedValue();
        if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
            MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            composer.updateRememberedValue(mutableStateMutableStateOf$default);
            objRememberedValue3 = mutableStateMutableStateOf$default;
        }
        final MutableState mutableState2 = (MutableState) objRememberedValue3;
        ComposerKt.sourceInformationMarkerEnd(composer);
        boolean z3 = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9281getRighte0LSkKk());
        ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
        Object objRememberedValue4 = composer.rememberedValue();
        final boolean z4 = z3;
        if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
            objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
            composer.updateRememberedValue(objRememberedValue4);
        }
        final MutableState mutableState3 = (MutableState) objRememberedValue4;
        ComposerKt.sourceInformationMarkerEnd(composer);
        Boolean boolValueOf = Boolean.valueOf(m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState3));
        ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
        FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1 formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue = composer.rememberedValue();
        final Color color7 = color5;
        if (formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue = new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState3, null);
            composer.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$1$1RememberedValue, (Composer) composer, 0);
        FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1 = m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState);
        ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
        boolean zChanged = composer.changed(r45) | composer.changed(stateCollectAsState) | composer.changedInstance(focusManager) | composer.changedInstance(viewModel) | ((((i3 & 57344) ^ 24576) > 16384 && composer.changed(visualTransformation2)) || (i3 & 24576) == 16384);
        FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1 formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = composer.rememberedValue();
        if (zChanged || formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
            FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1 formFieldTextFieldViewKt$FormFieldTextFieldView$2$1 = new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(r45, focusManager, viewModel, visualTransformation2, stateCollectAsState, mutableState, null);
            str = r45;
            i5 = 0;
            formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue = formFieldTextFieldViewKt$FormFieldTextFieldView$2$1;
            composer.updateRememberedValue(formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue);
        } else {
            str = strFormFieldText;
            i5 = 0;
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldTextFieldViewKt$FormFieldTextFieldView$2$1RememberedValue, (Composer) composer, i5);
        String label = m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getLabel();
        boolean zIsEnabled = m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isEnabled();
        boolean zIsReadOnly = m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isReadOnly();
        boolean zIsFocused = m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isFocused();
        ?? hasRequiredFieldError = z2 != 0 ? i5 : m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasRequiredFieldError();
        String message = (z2 == 0 && (validationError = m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getValidationError()) != null) ? validationError.getMessage() : null;
        if (m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasRequiredFieldError()) {
            warningOrange = ColorKt.getRed();
        } else {
            warningOrange = m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
        }
        long j2 = warningOrange;
        Intrinsics.needClassReification();
        final boolean z5 = z2;
        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Dp dp5, Composer composer2, Integer num) {
                m10764invoke8Feqmps(dp5.m9438unboximpl(), composer2, num.intValue());
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
            public final void m10764invoke8Feqmps(float f3, Composer composer2, int i6) {
                final FormFieldPropertyViewModel formFieldPropertyViewModel;
                KeyboardOptions keyboardOptions3;
                ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                if (!composer2.shouldExecute((i6 & 17) != 16, i6 & 1)) {
                    composer2.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1649212286, i6, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                }
                Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2);
                Alignment center = Alignment.INSTANCE.getCenter();
                float f4 = f2;
                FocusRequester focusRequester2 = focusRequester;
                FormFieldPropertyViewModel formFieldPropertyViewModel2 = viewModel;
                final String str2 = str;
                final long j3 = jFormFieldInitialSelection;
                final boolean z6 = z4;
                boolean z7 = z5;
                Color color8 = color7;
                int i7 = iM9282getStarte0LSkKk;
                KeyboardOptions keyboardOptions4 = keyboardOptions2;
                final VisualTransformation visualTransformation3 = visualTransformation2;
                final CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                final State<FormFieldProperty<T>> state = stateCollectAsState;
                final Function2<T, String, Unit> function7 = function6;
                final Function1<T, Unit> function8 = function5;
                Function2<Composer, Integer, Unit> function9 = function4;
                final MutableState<Boolean> mutableState4 = mutableState2;
                final MutableState<TextFieldValue> mutableState5 = mutableState;
                final MutableState<Boolean> mutableState6 = mutableState3;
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
                ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f4), focusRequester2);
                ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(formFieldPropertyViewModel2) | composer2.changed(str2) | composer2.changed(j3) | composer2.changed(z6);
                Object objRememberedValue5 = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    formFieldPropertyViewModel = formFieldPropertyViewModel2;
                    objRememberedValue5 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$3$1$1$1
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
                            formFieldPropertyViewModel.onFocusChanged(focusState.isFocused());
                            if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState4)) {
                                MutableState<TextFieldValue> mutableState7 = mutableState5;
                                mutableState7.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState7), str2, j3, (TextRange) null, 4, (Object) null));
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, z6);
                            } else if (!focusState.isFocused()) {
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                            }
                            FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState4, focusState.isFocused());
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue5);
                } else {
                    formFieldPropertyViewModel = formFieldPropertyViewModel2;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue5);
                boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isEnabled();
                boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly();
                TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getInvalidCharacterSet())});
                boolean hasRequiredFieldError2 = z7 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasRequiredFieldError();
                boolean z8 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isMultiLine();
                boolean z9 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isMultiLine();
                TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly() || color8 == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color8.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i7, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                if (keyboardOptions4 == null) {
                    Intrinsics.reifiedOperationMarker(4, "T");
                    keyboardOptions3 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(Object.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                } else {
                    keyboardOptions3 = keyboardOptions4;
                }
                VisualTransformation none = visualTransformation3 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation3;
                final FormFieldPropertyViewModel formFieldPropertyViewModel3 = formFieldPropertyViewModel;
                TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly() || color8 == null) ? ColorKt.getLightText() : color8.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                boolean zChangedInstance2 = composer2.changedInstance(cCCDecimalNumberFormatter3) | composer2.changed(state) | composer2.changed(function7) | composer2.changed(function8) | composer2.changedInstance(formFieldPropertyViewModel3) | composer2.changed(visualTransformation3);
                Object objRememberedValue6 = composer2.rememberedValue();
                if (zChangedInstance2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    Intrinsics.needClassReification();
                    objRememberedValue6 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$FormFieldTextFieldView$3$1$2$1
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
                        public final void invoke2(TextFieldValue changedValue) {
                            String str3;
                            Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                            TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState6) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                            FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                            String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                            CCCDecimalNumberFormatter cCCDecimalNumberFormatter4 = cCCDecimalNumberFormatter3;
                            String str4 = (cCCDecimalNumberFormatter4 == null || (str3 = cCCDecimalNumberFormatter4.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getDisplay())) == null) ? text : str3;
                            MutableState<TextFieldValue> mutableState7 = mutableState5;
                            if (!Intrinsics.areEqual(str4, text)) {
                                textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str4);
                            }
                            mutableState7.setValue(textFieldValueM9092copy3r_uNRQ$default);
                            Function2<T, String, Unit> function10 = function7;
                            String str5 = null;
                            if (function10 == 0) {
                                Function1<T, Unit> function11 = function8;
                                if (function11 != 0) {
                                    Intrinsics.reifiedOperationMarker(4, "T?");
                                    if (Number.class.isAssignableFrom(Object.class)) {
                                        String strReplace$default = StringsKt.replace$default(str4, ",", "", false, 4, (Object) null);
                                        Intrinsics.reifiedOperationMarker(4, "T?");
                                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
                                        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                            Object intOrNull = StringsKt.toIntOrNull(strReplace$default);
                                            Intrinsics.reifiedOperationMarker(1, "T?");
                                            str5 = intOrNull;
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                            Object longOrNull = StringsKt.toLongOrNull(strReplace$default);
                                            Intrinsics.reifiedOperationMarker(1, "T?");
                                            str5 = longOrNull;
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                            Object floatOrNull = StringsKt.toFloatOrNull(strReplace$default);
                                            Intrinsics.reifiedOperationMarker(1, "T?");
                                            str5 = floatOrNull;
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                            Object doubleOrNull = StringsKt.toDoubleOrNull(strReplace$default);
                                            Intrinsics.reifiedOperationMarker(1, "T?");
                                            str5 = doubleOrNull;
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                            Object shortOrNull = StringsKt.toShortOrNull(strReplace$default);
                                            Intrinsics.reifiedOperationMarker(1, "T?");
                                            str5 = shortOrNull;
                                        } else if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                            Object byteOrNull = StringsKt.toByteOrNull(strReplace$default);
                                            Intrinsics.reifiedOperationMarker(1, "T?");
                                            str5 = byteOrNull;
                                        }
                                    } else {
                                        Intrinsics.reifiedOperationMarker(4, "T?");
                                        if (Object.class == String.class) {
                                            Intrinsics.reifiedOperationMarker(1, "T?");
                                            str5 = str4;
                                        }
                                    }
                                    function11.invoke(str5);
                                }
                            } else {
                                Intrinsics.reifiedOperationMarker(4, "T?");
                                if (Number.class.isAssignableFrom(Object.class)) {
                                    String strReplace$default2 = StringsKt.replace$default(str4, ",", "", false, 4, (Object) null);
                                    Intrinsics.reifiedOperationMarker(4, "T?");
                                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(Object.class);
                                    if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                                        Object intOrNull2 = StringsKt.toIntOrNull(strReplace$default2);
                                        Intrinsics.reifiedOperationMarker(1, "T?");
                                        str5 = intOrNull2;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                                        Object longOrNull2 = StringsKt.toLongOrNull(strReplace$default2);
                                        Intrinsics.reifiedOperationMarker(1, "T?");
                                        str5 = longOrNull2;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                                        Object floatOrNull2 = StringsKt.toFloatOrNull(strReplace$default2);
                                        Intrinsics.reifiedOperationMarker(1, "T?");
                                        str5 = floatOrNull2;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                                        Object doubleOrNull2 = StringsKt.toDoubleOrNull(strReplace$default2);
                                        Intrinsics.reifiedOperationMarker(1, "T?");
                                        str5 = doubleOrNull2;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                                        Object shortOrNull2 = StringsKt.toShortOrNull(strReplace$default2);
                                        Intrinsics.reifiedOperationMarker(1, "T?");
                                        str5 = shortOrNull2;
                                    } else if (Intrinsics.areEqual(orCreateKotlinClass2, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                                        Object byteOrNull2 = StringsKt.toByteOrNull(strReplace$default2);
                                        Intrinsics.reifiedOperationMarker(1, "T?");
                                        str5 = byteOrNull2;
                                    }
                                } else {
                                    Intrinsics.reifiedOperationMarker(4, "T?");
                                    if (Object.class == String.class) {
                                        Intrinsics.reifiedOperationMarker(1, "T?");
                                        str5 = str4;
                                    }
                                }
                                function10.invoke(str5, str4);
                            }
                            String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel3.getModel().getValue(), visualTransformation3);
                            if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText())) {
                                return;
                            }
                            MutableState<TextFieldValue> mutableState8 = mutableState5;
                            mutableState8.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState8), strFormFieldText2));
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue6, modifierOnFocusChanged, zIsEnabled2, zIsReadOnly2, false, textStyle, null, null, null, function9, null, null, null, hasRequiredFieldError2, none, keyboardOptions3, null, z8, 0, 0, true, z9, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
        }, composer, 54);
        int i6 = i2 >> 3;
        TextBoxViewKt.m10702TextBoxViewGst9eN8(modifier2, f2, dp3, label, textBoxLabelPosition2, dp4, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, j2, sp, color4, color6, true, composableLambdaRememberComposableLambda, null, null, composer, (i2 & 14) | ((i2 >> 6) & 112) | ((i2 << 3) & 896) | (i6 & 57344) | (i6 & 458752), ((i2 >> 18) & 896) | 1769472 | ((i3 << 6) & 7168) | ((i3 << 3) & 57344), 393216);
        ComposerKt.sourceInformationMarkerEnd(composer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: FormFieldTextFieldView_wUVbmXQ$lambda-3, reason: not valid java name */
    public static final TextFieldValue m10752FormFieldTextFieldView_wUVbmXQ$lambda3(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: FormFieldTextFieldView_wUVbmXQ$lambda-6, reason: not valid java name */
    public static final boolean m10754FormFieldTextFieldView_wUVbmXQ$lambda6(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: FormFieldTextFieldView_wUVbmXQ$lambda-7, reason: not valid java name */
    public static final void m10755FormFieldTextFieldView_wUVbmXQ$lambda7(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: FormFieldTextFieldView_wUVbmXQ$lambda-10, reason: not valid java name */
    public static final void m10751FormFieldTextFieldView_wUVbmXQ$lambda10(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: FormFieldTextFieldView_wUVbmXQ$lambda-9, reason: not valid java name */
    public static final boolean m10756FormFieldTextFieldView_wUVbmXQ$lambda9(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    public static final String formFieldText(FormFieldProperty<?> property, VisualTransformation visualTransformation) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(property, "property");
        Object value = property.getValue();
        if ((value instanceof String) && ((CharSequence) value).length() > 0) {
            strValueOf = (String) value;
        } else if (value instanceof Number) {
            strValueOf = ((Number) value).toString();
        } else {
            strValueOf = (property.getPlaceholder() == null || property.isFocused()) ? "" : String.valueOf(property.getPlaceholder());
        }
        if (visualTransformation != null && !Intrinsics.areEqual(visualTransformation, VisualTransformation.INSTANCE.getNone())) {
            return strValueOf;
        }
        String display = property.getDisplay();
        if (display.length() != 0) {
            strValueOf = display;
        }
        return strValueOf;
    }

    public static final long formFieldInitialSelection(FormFieldProperty<?> property, String text) {
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(text, "text");
        if (!property.isEnabled() || property.isReadOnly() || text.length() == 0) {
            return TextRange.INSTANCE.m8852getZerod9O1mEE();
        }
        return TextRangeKt.TextRange(text.length(), text.length());
    }

    public static final TextFieldValue withFormFieldText(TextFieldValue textFieldValue, String newText) {
        long jTextRange;
        Intrinsics.checkNotNullParameter(textFieldValue, "<this>");
        Intrinsics.checkNotNullParameter(newText, "newText");
        if (TextRange.m8841getCollapsedimpl(textFieldValue.getSelection()) && TextRange.m8847getStartimpl(textFieldValue.getSelection()) == textFieldValue.getText().length()) {
            jTextRange = TextRangeKt.TextRange(newText.length());
        } else {
            jTextRange = TextRangeKt.TextRange(RangesKt.coerceAtMost(TextRange.m8847getStartimpl(textFieldValue.getSelection()), newText.length()), RangesKt.coerceAtMost(TextRange.m8842getEndimpl(textFieldValue.getSelection()), newText.length()));
        }
        return new TextFieldValue(newText, jTextRange, (TextRange) null, 4, (DefaultConstructorMarker) null);
    }

    public static final /* synthetic */ <T> T convertToNumberOrString(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.reifiedOperationMarker(4, "T");
        if (Number.class.isAssignableFrom(Object.class)) {
            String strReplace$default = StringsKt.replace$default(str, ",", "", false, 4, (Object) null);
            Intrinsics.reifiedOperationMarker(4, "T");
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                Object intOrNull = StringsKt.toIntOrNull(strReplace$default);
                Intrinsics.reifiedOperationMarker(1, "T?");
                return (T) intOrNull;
            }
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                Object longOrNull = StringsKt.toLongOrNull(strReplace$default);
                Intrinsics.reifiedOperationMarker(1, "T?");
                return (T) longOrNull;
            }
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                Object floatOrNull = StringsKt.toFloatOrNull(strReplace$default);
                Intrinsics.reifiedOperationMarker(1, "T?");
                return (T) floatOrNull;
            }
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                Object doubleOrNull = StringsKt.toDoubleOrNull(strReplace$default);
                Intrinsics.reifiedOperationMarker(1, "T?");
                return (T) doubleOrNull;
            }
            if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                Object shortOrNull = StringsKt.toShortOrNull(strReplace$default);
                Intrinsics.reifiedOperationMarker(1, "T?");
                return (T) shortOrNull;
            }
            if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                return null;
            }
            Object byteOrNull = StringsKt.toByteOrNull(strReplace$default);
            Intrinsics.reifiedOperationMarker(1, "T?");
            return (T) byteOrNull;
        }
        Intrinsics.reifiedOperationMarker(4, "T");
        if (Object.class != String.class) {
            return null;
        }
        Intrinsics.reifiedOperationMarker(1, "T");
        return (T) str;
    }

    public static final /* synthetic */ <T> T toNumber(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.reifiedOperationMarker(4, "T");
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(Object.class);
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
            Object intOrNull = StringsKt.toIntOrNull(str);
            Intrinsics.reifiedOperationMarker(1, "T?");
            return (T) intOrNull;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
            Object longOrNull = StringsKt.toLongOrNull(str);
            Intrinsics.reifiedOperationMarker(1, "T?");
            return (T) longOrNull;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
            Object floatOrNull = StringsKt.toFloatOrNull(str);
            Intrinsics.reifiedOperationMarker(1, "T?");
            return (T) floatOrNull;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
            Object doubleOrNull = StringsKt.toDoubleOrNull(str);
            Intrinsics.reifiedOperationMarker(1, "T?");
            return (T) doubleOrNull;
        }
        if (Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
            Object shortOrNull = StringsKt.toShortOrNull(str);
            Intrinsics.reifiedOperationMarker(1, "T?");
            return (T) shortOrNull;
        }
        if (!Intrinsics.areEqual(orCreateKotlinClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
            return null;
        }
        Object byteOrNull = StringsKt.toByteOrNull(str);
        Intrinsics.reifiedOperationMarker(1, "T?");
        return (T) byteOrNull;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void PreviewFormFieldTextFieldView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-235470013);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PreviewFormFieldTextFieldView)336@14885L385,332@14777L493:FormFieldTextFieldView.kt#4no5a7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-235470013, i, -1, "com.cccis.cccone.app.ui.compose.component.form.PreviewFormFieldTextFieldView (FormFieldTextFieldView.kt:318)");
            }
            final FormFieldPropertyViewModel formFieldPropertyViewModel = new FormFieldPropertyViewModel(new FormFieldProperty("notes", (String) null, (Object) "Form Value 12345", (String) null, EventNames.Categories.EVENT_CATEGORY_NAME_NOTES, false, (Integer) 250, (Object) null, (Object) null, false, true, false, true, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 92554, (DefaultConstructorMarker) null), null, 2, null == true ? 1 : 0);
            IFormFieldValidatable.validate$default(formFieldPropertyViewModel, false, 1, null);
            SurfaceKt.m4154SurfaceT9BRK9s(PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(10.0f)), null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(963354718, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldTextFieldViewKt.PreviewFormFieldTextFieldView$lambda$1(formFieldPropertyViewModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582918, 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldTextFieldViewKt.PreviewFormFieldTextFieldView$lambda$2(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFormFieldTextFieldView$lambda$1$0$0(FormFieldPropertyViewModel formFieldPropertyViewModel, String str) {
        formFieldPropertyViewModel.onValueChanged(str, str == null ? "" : str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: FormFieldTextFieldView_wUVbmXQ$lambda-1, reason: not valid java name */
    public static final FormFieldProperty<T> m10750FormFieldTextFieldView_wUVbmXQ$lambda1(State<FormFieldProperty<T>> state) {
        return (FormFieldProperty) state.getValue();
    }

    static final Unit PreviewFormFieldTextFieldView$lambda$1(final FormFieldPropertyViewModel formFieldPropertyViewModel, Composer composer, int i) {
        String str;
        long warningOrange;
        ComposerKt.sourceInformation(composer, "C343@15146L108,337@14895L369:FormFieldTextFieldView.kt#4no5a7");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(963354718, i, -1, "com.cccis.cccone.app.ui.compose.component.form.PreviewFormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:337)");
            }
            final float fM9424constructorimpl = Dp.m9424constructorimpl(64.0f);
            long jM6625getYellow0d7_KjU = Color.INSTANCE.m6625getYellow0d7_KjU();
            long jM6614getBlue0d7_KjU = Color.INSTANCE.m6614getBlue0d7_KjU();
            long jM6618getGreen0d7_KjU = Color.INSTANCE.m6618getGreen0d7_KjU();
            Color colorM6577boximpl = Color.m6577boximpl(jM6625getYellow0d7_KjU);
            final Color colorM6577boximpl2 = Color.m6577boximpl(jM6614getBlue0d7_KjU);
            Color colorM6577boximpl3 = Color.m6577boximpl(jM6618getGreen0d7_KjU);
            ComposerKt.sourceInformationMarkerStart(composer, -1929043478, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(formFieldPropertyViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FormFieldTextFieldViewKt.PreviewFormFieldTextFieldView$lambda$1$0$0(formFieldPropertyViewModel, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            final Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 389985199, "CC(FormFieldTextFieldView)N(modifier,width:c#ui.unit.Dp,viewModel,height:c#ui.unit.Dp,textAlign:c#ui.text.style.TextAlign,labelPosition,borderWidth:c#ui.unit.Dp,isErrorIgnored,supportingTextSize:c#ui.unit.TextUnit,numberFormatter,keyboardOptions,textFieldBackgroundColor:c#ui.graphics.Color,readOnlyTextColor:c#ui.graphics.Color,readOnlyBackgroundColor:c#ui.graphics.Color,visualTransformation,rightView,onChange,onChangeOfValueAndText)74@3532L29,75@3598L16,77@3717L7,80@3823L253,91@4098L34,98@4549L34,99@4622L119,99@4588L153,106@4772L854,106@4747L879,148@6519L5578,128@5633L6470:FormFieldTextFieldView.kt#4no5a7");
            Modifier.Companion companion = Modifier.INSTANCE;
            final int iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
            TextBoxLabelPosition textBoxLabelPosition = TextBoxLabelPosition.Top;
            long sp = TextUnitKt.getSp(11);
            ComposerKt.sourceInformationMarkerStart(composer, 1113651788, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new FocusRequester();
                composer.updateRememberedValue(objRememberedValue2);
            }
            final FocusRequester focusRequester = (FocusRequester) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            final State stateCollectAsState = SnapshotStateKt.collectAsState(formFieldPropertyViewModel.getModel(), null, composer, 0, 1);
            String strFormFieldText = formFieldText(m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), null);
            ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localFocusManager);
            ComposerKt.sourceInformationMarkerEnd(composer);
            FocusManager focusManager = (FocusManager) objConsume;
            final long jFormFieldInitialSelection = formFieldInitialSelection(m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState), strFormFieldText);
            ComposerKt.sourceInformationMarkerStart(composer, 1113661324, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(strFormFieldText, strFormFieldText.length() == 0 ? TextRange.INSTANCE.m8852getZerod9O1mEE() : jFormFieldInitialSelection, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composer.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1113669905, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            boolean z = TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9278getEnde0LSkKk()) || TextAlign.m9273equalsimpl0(iM9282getStarte0LSkKk, TextAlign.INSTANCE.m9281getRighte0LSkKk());
            ComposerKt.sourceInformationMarkerStart(composer, 1113684337, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue5 = composer.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composer.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            Boolean boolValueOf = Boolean.valueOf(m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState3));
            ComposerKt.sourceInformationMarkerStart(composer, 1113686758, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            Object objRememberedValue6 = composer.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$1$1(mutableState3, null);
                composer.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(boolValueOf, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue6, composer, 0);
            FormFieldProperty formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1 = m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState);
            ComposerKt.sourceInformationMarkerStart(composer, 1113692293, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
            final VisualTransformation visualTransformation = null;
            boolean zChanged = composer.changed(strFormFieldText) | composer.changed(stateCollectAsState) | composer.changedInstance(focusManager) | composer.changedInstance(formFieldPropertyViewModel) | composer.changed((Object) null);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChanged || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                str = strFormFieldText;
                objRememberedValue7 = (Function2) new FormFieldTextFieldViewKt$FormFieldTextFieldView$2$1(str, focusManager, formFieldPropertyViewModel, null, stateCollectAsState, mutableState, null);
                composer.updateRememberedValue(objRememberedValue7);
            } else {
                str = strFormFieldText;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            EffectsKt.LaunchedEffect(formFieldPropertyM10750FormFieldTextFieldView_wUVbmXQ$lambda1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) objRememberedValue7, composer, 0);
            String label = m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getLabel();
            boolean zIsEnabled = m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isEnabled();
            boolean zIsReadOnly = m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isReadOnly();
            boolean zIsFocused = m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).isFocused();
            boolean hasRequiredFieldError = m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasRequiredFieldError();
            FormFieldValidationError validationError = m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getValidationError();
            String message = validationError != null ? validationError.getMessage() : null;
            if (m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasRequiredFieldError()) {
                warningOrange = ColorKt.getRed();
            } else {
                warningOrange = m10750FormFieldTextFieldView_wUVbmXQ$lambda1(stateCollectAsState).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
            }
            final boolean z2 = false;
            final boolean z3 = z;
            final String str2 = str;
            final KeyboardOptions keyboardOptions = null;
            final CCCDecimalNumberFormatter cCCDecimalNumberFormatter = null;
            final Function2 function2 = null;
            final Function2 function3 = null;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(companion, fM9424constructorimpl, null, label, textBoxLabelPosition, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, warningOrange, sp, colorM6577boximpl, colorM6577boximpl3, true, ComposableLambdaKt.rememberComposableLambda(1649212286, true, new Function3<Dp, Composer, Integer, Unit>() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$PreviewFormFieldTextFieldView$lambda$1$$inlined$FormFieldTextFieldView-wUVbmXQ$1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Dp dp, Composer composer2, Integer num) {
                    m10765invoke8Feqmps(dp.m9438unboximpl(), composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke-8Feqmps, reason: not valid java name */
                public final void m10765invoke8Feqmps(float f, Composer composer2, int i2) {
                    final FormFieldPropertyViewModel formFieldPropertyViewModel2;
                    KeyboardOptions keyboardOptions2;
                    ComposerKt.sourceInformation(composer2, "CN(it:c#ui.unit.Dp)149@6533L5554:FormFieldTextFieldView.kt#4no5a7");
                    if (!composer2.shouldExecute((i2 & 17) != 16, i2 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1649212286, i2, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldView.<anonymous> (FormFieldTextFieldView.kt:149)");
                    }
                    Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), fM9424constructorimpl);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    float f2 = fM9424constructorimpl;
                    FocusRequester focusRequester2 = focusRequester;
                    FormFieldPropertyViewModel formFieldPropertyViewModel3 = formFieldPropertyViewModel;
                    final String str3 = str2;
                    final long j = jFormFieldInitialSelection;
                    final boolean z4 = z3;
                    boolean z5 = z2;
                    Color color = colorM6577boximpl2;
                    int i3 = iM9282getStarte0LSkKk;
                    KeyboardOptions keyboardOptions3 = keyboardOptions;
                    final VisualTransformation visualTransformation2 = visualTransformation;
                    final CCCDecimalNumberFormatter cCCDecimalNumberFormatter2 = cCCDecimalNumberFormatter;
                    final State state = stateCollectAsState;
                    final Function2 function4 = function2;
                    final Function1 function5 = function1;
                    Function2 function6 = function3;
                    final MutableState mutableState4 = mutableState2;
                    final MutableState mutableState5 = mutableState;
                    final MutableState mutableState6 = mutableState3;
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
                    ComposerKt.sourceInformationMarkerStart(composer2, 1031910774, "C161@6996L706,236@11168L887,178@7891L1814,155@6720L5353:FormFieldTextFieldView.kt#4no5a7");
                    Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), f2), focusRequester2);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864575622, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance2 = composer2.changedInstance(formFieldPropertyViewModel3) | composer2.changed(str3) | composer2.changed(j) | composer2.changed(z4);
                    Object objRememberedValue8 = composer2.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                        objRememberedValue8 = (Function1) new Function1<FocusState, Unit>() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$PreviewFormFieldTextFieldView$lambda$1$$inlined$FormFieldTextFieldView-wUVbmXQ$1.1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(FocusState focusState) {
                                invoke2(focusState);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(FocusState focusState) {
                                Intrinsics.checkNotNullParameter(focusState, "focusState");
                                formFieldPropertyViewModel2.onFocusChanged(focusState.isFocused());
                                if (focusState.isFocused() && !FormFieldTextFieldViewKt.m10754FormFieldTextFieldView_wUVbmXQ$lambda6(mutableState4)) {
                                    MutableState mutableState7 = mutableState5;
                                    mutableState7.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState7), str3, j, (TextRange) null, 4, (Object) null));
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, z4);
                                } else if (!focusState.isFocused()) {
                                    FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                }
                                FormFieldTextFieldViewKt.m10755FormFieldTextFieldView_wUVbmXQ$lambda7(mutableState4, focusState.isFocused());
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue8);
                    } else {
                        formFieldPropertyViewModel2 = formFieldPropertyViewModel3;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue8);
                    boolean zIsEnabled2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isEnabled();
                    boolean zIsReadOnly2 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly();
                    TextFieldValue textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3 = FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(r17);
                    List listListOf = CollectionsKt.listOf((Object[]) new ITextInputFilter[]{new EmojiInputFilter(), new MaxLengthInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getMaxLength()), new InvalidCharacterInputFilter(FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getInvalidCharacterSet())});
                    boolean hasRequiredFieldError2 = z5 ? false : FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getHasRequiredFieldError();
                    boolean z6 = !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isMultiLine();
                    boolean z7 = FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getPlaceholder() != null && !FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isFocused() && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getValue() == null && FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isMultiLine();
                    TextStyle textStyle = new TextStyle((!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly() || color == null) ? Color.INSTANCE.m6623getUnspecified0d7_KjU() : color.m6597unboximpl(), TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i3, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744444, (DefaultConstructorMarker) null);
                    if (keyboardOptions3 == null) {
                        keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, Number.class.isAssignableFrom(String.class) ? KeyboardType.INSTANCE.m9085getNumberPjHm6EE() : KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                    } else {
                        keyboardOptions2 = keyboardOptions3;
                    }
                    VisualTransformation none = visualTransformation2 == null ? VisualTransformation.INSTANCE.getNone() : visualTransformation2;
                    final FormFieldPropertyViewModel formFieldPropertyViewModel4 = formFieldPropertyViewModel2;
                    TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, (!FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).isReadOnly() || color == null) ? ColorKt.getLightText() : color.m6597unboximpl(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), ColorKt.getRed(), new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer2, 920346624, 28086, 0, 0, 3072, 2147450891, 4095);
                    ComposerKt.sourceInformationMarkerStart(composer2, 864605370, "CC(remember):FormFieldTextFieldView.kt#9igjgp");
                    boolean zChangedInstance3 = composer2.changedInstance(cCCDecimalNumberFormatter2) | composer2.changed(state) | composer2.changed(function4) | composer2.changed(function5) | composer2.changedInstance(formFieldPropertyViewModel4) | composer2.changed(visualTransformation2);
                    Object objRememberedValue9 = composer2.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = (Function1) new Function1<TextFieldValue, Unit>() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldTextFieldViewKt$PreviewFormFieldTextFieldView$lambda$1$$inlined$FormFieldTextFieldView-wUVbmXQ$1.2
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldValue textFieldValue) {
                                invoke2(textFieldValue);
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(TextFieldValue changedValue) {
                                String str4;
                                Intrinsics.checkNotNullParameter(changedValue, "changedValue");
                                TextFieldValue textFieldValueM9092copy3r_uNRQ$default = (FormFieldTextFieldViewKt.m10756FormFieldTextFieldView_wUVbmXQ$lambda9(mutableState6) && Intrinsics.areEqual(changedValue.getText(), FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText()) && TextRange.m8841getCollapsedimpl(changedValue.getSelection())) ? TextFieldValue.m9092copy3r_uNRQ$default(changedValue, (AnnotatedString) null, TextRangeKt.TextRange(changedValue.getText().length()), (TextRange) null, 5, (Object) null) : changedValue;
                                FormFieldTextFieldViewKt.m10751FormFieldTextFieldView_wUVbmXQ$lambda10(mutableState6, false);
                                String text = textFieldValueM9092copy3r_uNRQ$default.getText();
                                CCCDecimalNumberFormatter cCCDecimalNumberFormatter3 = cCCDecimalNumberFormatter2;
                                String str5 = (cCCDecimalNumberFormatter3 == null || (str4 = cCCDecimalNumberFormatter3.format(text, FormFieldTextFieldViewKt.m10750FormFieldTextFieldView_wUVbmXQ$lambda1(state).getDisplay())) == null) ? text : str4;
                                MutableState mutableState7 = mutableState5;
                                if (!Intrinsics.areEqual(str5, text)) {
                                    textFieldValueM9092copy3r_uNRQ$default = FormFieldTextFieldViewKt.withFormFieldText(textFieldValueM9092copy3r_uNRQ$default, str5);
                                }
                                mutableState7.setValue(textFieldValueM9092copy3r_uNRQ$default);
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
                                String strFormFieldText2 = FormFieldTextFieldViewKt.formFieldText((FormFieldProperty) formFieldPropertyViewModel4.getModel().getValue(), visualTransformation2);
                                if (Intrinsics.areEqual(strFormFieldText2, FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState5).getText())) {
                                    return;
                                }
                                MutableState mutableState8 = mutableState5;
                                mutableState8.setValue(FormFieldTextFieldViewKt.withFormFieldText(FormFieldTextFieldViewKt.m10752FormFieldTextFieldView_wUVbmXQ$lambda3(mutableState8), strFormFieldText2));
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    CCCTextFieldKt.CCCTextField(textFieldValueM10752FormFieldTextFieldView_wUVbmXQ$lambda3, (Function1) objRememberedValue9, modifierOnFocusChanged, zIsEnabled2, zIsReadOnly2, false, textStyle, null, null, null, function6, null, null, null, hasRequiredFieldError2, none, keyboardOptions2, null, z6, 0, 0, true, z7, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer2, 0, 0, 48, 119159712);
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
            }, composer, 54), null, null, composer, 48, 1797120, 393216);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
