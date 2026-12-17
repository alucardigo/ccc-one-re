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
import com.cccis.cccone.app.ui.inputFilter.CurrencyInputFilter;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.CurrencyModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import java.io.IOException;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: FormFieldCurrencyView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001aS\u0010\u0000\u001a\u00020\u00012\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\r\u0012\u0004\u0012\u00020\u00010\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\r\u0010\u0010\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0011¨\u0006\u0012²\u0006\u0010\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0014X\u008a\u0084\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0016X\u008a\u008e\u0002"}, d2 = {"FormFieldCurrencyView", "", "modifier", "Landroidx/compose/ui/Modifier;", "width", "Landroidx/compose/ui/unit/Dp;", "viewModel", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/CurrencyModel;", "textAlign", "Landroidx/compose/ui/text/style/TextAlign;", "onValueChanged", "Lkotlin/Function1;", "", "FormFieldCurrencyView-lD080Zs", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/unit/Dp;Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PreviewFormCurrency", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "property", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;", "textFieldValueState", "Landroidx/compose/ui/text/input/TextFieldValue;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FormFieldCurrencyViewKt {
    static final Unit FormFieldCurrencyView_lD080Zs$lambda$7(Modifier modifier, Dp dp, FormFieldPropertyViewModel formFieldPropertyViewModel, int i, Function1 function1, int i2, int i3, Composer composer, int i4) {
        m10724FormFieldCurrencyViewlD080Zs(modifier, dp, formFieldPropertyViewModel, i, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    static final Unit PreviewFormCurrency$lambda$1(int i, Composer composer, int i2) {
        PreviewFormCurrency(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0214  */
    /* JADX WARN: Code duplicated, block: B:105:0x0222  */
    /* JADX WARN: Code duplicated, block: B:107:0x022c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0236  */
    /* JADX WARN: Code duplicated, block: B:110:0x023b  */
    /* JADX WARN: Code duplicated, block: B:113:0x028a  */
    /* JADX WARN: Code duplicated, block: B:115:0x0290  */
    /* JADX WARN: Code duplicated, block: B:118:0x029e  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:35:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x007d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x0089  */
    /* JADX WARN: Code duplicated, block: B:46:0x008f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00df  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:79:0x0106  */
    /* JADX WARN: Code duplicated, block: B:84:0x012d  */
    /* JADX WARN: Code duplicated, block: B:87:0x015a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0166  */
    /* JADX WARN: Code duplicated, block: B:90:0x016d  */
    /* JADX WARN: Code duplicated, block: B:92:0x0190  */
    /* JADX WARN: Code duplicated, block: B:99:0x01c5  */
    /* JADX WARN: Instruction removed from duplicated block: B:55:0x00a8, please report this as an issue */
    /* JADX INFO: renamed from: FormFieldCurrencyView-lD080Zs, reason: not valid java name */
    public static final void m10724FormFieldCurrencyViewlD080Zs(Modifier modifier, Dp dp, final FormFieldPropertyViewModel<CurrencyModel> viewModel, int i, final Function1<? super Double, Unit> onValueChanged, Composer composer, final int i2, final int i3) {
        Modifier modifier2;
        int i4;
        Dp dp2;
        int i5;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        final Dp dp3;
        final int iM9282getStarte0LSkKk;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        int i6;
        Dp dp4;
        Modifier modifier4;
        Object objRememberedValue;
        State stateCollectAsState;
        CurrencyModel value;
        String display;
        String str;
        FocusManager focusManager;
        Object objRememberedValue2;
        final MutableState mutableState;
        boolean zChanged;
        FormFieldCurrencyViewKt$FormFieldCurrencyView$1$1 formFieldCurrencyViewKt$FormFieldCurrencyView$1$1RememberedValue;
        State state;
        String str2;
        long secondaryText;
        long jTextRange;
        int i7;
        int i8;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onValueChanged, "onValueChanged");
        Composer composerStartRestartGroup = composer.startRestartGroup(-875975048);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FormFieldCurrencyView)N(modifier,width:c#ui.unit.Dp,viewModel,textAlign:c#ui.text.style.TextAlign,onValueChanged)56@2649L29,57@2715L16,59@2818L7,61@2858L275,72@3164L322,72@3139L347,98@4057L2523,84@3492L3094:FormFieldCurrencyView.kt#4no5a7");
        int i9 = i3 & 1;
        if (i9 != 0) {
            i4 = i2 | 6;
            modifier2 = modifier;
        } else if ((i2 & 6) == 0) {
            modifier2 = modifier;
            i4 = (composerStartRestartGroup.changed(modifier2) ? 4 : 2) | i2;
        } else {
            modifier2 = modifier;
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 == 0) {
            if ((i2 & 48) == 0) {
                dp2 = dp;
                i4 |= composerStartRestartGroup.changed(dp2) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(viewModel)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i4 |= i8;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    i5 = i;
                    int i11 = composerStartRestartGroup.changed(i5) ? 2048 : 1024;
                    i4 |= i11;
                } else {
                    i5 = i;
                }
                i4 |= i11;
            } else {
                i5 = i;
            }
            if ((i2 & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(onValueChanged)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i4 |= i7;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i9 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i10 != 0) {
                        dp2 = null;
                    }
                    if ((i3 & 8) != 0) {
                        iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
                        i6 = i4 & (-7169);
                    } else {
                        i6 = i4;
                        iM9282getStarte0LSkKk = i5;
                    }
                    dp4 = dp2;
                    modifier4 = companion;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i3 & 8) != 0) {
                        i4 &= -7169;
                    }
                    Dp dp5 = dp2;
                    modifier4 = modifier2;
                    iM9282getStarte0LSkKk = i5;
                    dp4 = dp5;
                    i6 = i4;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-875975048, i6, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldCurrencyView (FormFieldCurrencyView.kt:55)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1579125, "CC(remember):FormFieldCurrencyView.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new FocusRequester();
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                final FocusRequester focusRequester = (FocusRequester) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                value = FormFieldCurrencyView_lD080Zs$lambda$1(stateCollectAsState).getValue();
                if (value != null || (display = value.getDisplay()) == null) {
                    display = "";
                }
                str = display;
                ProvidableCompositionLocal<FocusManager> localFocusManager = CompositionLocalsKt.getLocalFocusManager();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume = composerStartRestartGroup.consume(localFocusManager);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                focusManager = (FocusManager) objConsume;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1586059, "CC(remember):FormFieldCurrencyView.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 != Composer.INSTANCE.getEmpty()) {
                    if (str.length() == 0) {
                        jTextRange = TextRange.INSTANCE.m8852getZerod9O1mEE();
                    } else {
                        jTextRange = TextRangeKt.TextRange(str.length(), str.length());
                    }
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(str, jTextRange, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                FormFieldProperty<CurrencyModel> formFieldPropertyFormFieldCurrencyView_lD080Zs$lambda$1 = FormFieldCurrencyView_lD080Zs$lambda$1(stateCollectAsState);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1595898, "CC(remember):FormFieldCurrencyView.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(str) | composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(focusManager);
                formFieldCurrencyViewKt$FormFieldCurrencyView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged || formFieldCurrencyViewKt$FormFieldCurrencyView$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    state = stateCollectAsState;
                    str2 = str;
                    formFieldCurrencyViewKt$FormFieldCurrencyView$1$1RememberedValue = new FormFieldCurrencyViewKt$FormFieldCurrencyView$1$1(str2, focusManager, state, mutableState, null);
                    composerStartRestartGroup.updateRememberedValue(formFieldCurrencyViewKt$FormFieldCurrencyView$1$1RememberedValue);
                } else {
                    state = stateCollectAsState;
                    str2 = str;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(formFieldPropertyFormFieldCurrencyView_lD080Zs$lambda$1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldCurrencyViewKt$FormFieldCurrencyView$1$1RememberedValue, composerStartRestartGroup, 0);
                String label = FormFieldCurrencyView_lD080Zs$lambda$1(state).getLabel();
                boolean zIsEnabled = FormFieldCurrencyView_lD080Zs$lambda$1(state).isEnabled();
                boolean zIsReadOnly = FormFieldCurrencyView_lD080Zs$lambda$1(state).isReadOnly();
                boolean zIsFocused = FormFieldCurrencyView_lD080Zs$lambda$1(state).isFocused();
                boolean hasRequiredFieldError = FormFieldCurrencyView_lD080Zs$lambda$1(state).getHasRequiredFieldError();
                FormFieldValidationError validationError = FormFieldCurrencyView_lD080Zs$lambda$1(state).getValidationError();
                String message = validationError != null ? validationError.getMessage() : null;
                if (FormFieldCurrencyView_lD080Zs$lambda$1(state).getHasRequiredFieldError()) {
                    secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
                } else if (FormFieldCurrencyView_lD080Zs$lambda$1(state).getHasWarning()) {
                    secondaryText = ColorsKt.getWarningOrange();
                } else {
                    secondaryText = ColorKt.getSecondaryText();
                }
                final String str3 = str2;
                final State state2 = state;
                composer2 = composerStartRestartGroup;
                Modifier modifier5 = modifier4;
                TextBoxViewKt.m10702TextBoxViewGst9eN8(modifier5, 0.0f, dp4, label, null, null, zIsEnabled, zIsReadOnly, zIsFocused, hasRequiredFieldError, message, secondaryText, 0L, null, null, true, ComposableLambdaKt.rememberComposableLambda(620868681, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldCurrencyViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return FormFieldCurrencyViewKt.FormFieldCurrencyView_lD080Zs$lambda$6(focusRequester, viewModel, str3, iM9282getStarte0LSkKk, onValueChanged, mutableState, state2, (Dp) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), null, null, composer2, (i6 & 14) | ((i6 << 3) & 896), 1769472, 421938);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                modifier3 = modifier5;
                dp3 = dp4;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                dp3 = dp2;
                iM9282getStarte0LSkKk = i5;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldCurrencyViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FormFieldCurrencyViewKt.FormFieldCurrencyView_lD080Zs$lambda$7(modifier3, dp3, viewModel, iM9282getStarte0LSkKk, onValueChanged, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 48;
        dp2 = dp;
        if ((i2 & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(viewModel)) {
                i8 = 256;
            } else {
                i8 = 128;
            }
            i4 |= i8;
        }
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                i5 = i;
                if (composerStartRestartGroup.changed(i5)) {
                }
                i4 |= i11;
            } else {
                i5 = i;
            }
            i4 |= i11;
        } else {
            i5 = i;
        }
        if ((i2 & 24576) == 0) {
            if (composerStartRestartGroup.changedInstance(onValueChanged)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i4 |= i7;
        }
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i4 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i9 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i10 != 0) {
                    dp2 = null;
                }
                if ((i3 & 8) != 0) {
                    iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
                    i6 = i4 & (-7169);
                } else {
                    i6 = i4;
                    iM9282getStarte0LSkKk = i5;
                }
                dp4 = dp2;
                modifier4 = companion;
            } else {
                if (i9 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i10 != 0) {
                    dp2 = null;
                }
                if ((i3 & 8) != 0) {
                    iM9282getStarte0LSkKk = TextAlign.INSTANCE.m9282getStarte0LSkKk();
                    i6 = i4 & (-7169);
                } else {
                    i6 = i4;
                    iM9282getStarte0LSkKk = i5;
                }
                dp4 = dp2;
                modifier4 = companion;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-875975048, i6, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldCurrencyView (FormFieldCurrencyView.kt:55)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1579125, "CC(remember):FormFieldCurrencyView.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new FocusRequester();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final FocusRequester focusRequester2 = (FocusRequester) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            value = FormFieldCurrencyView_lD080Zs$lambda$1(stateCollectAsState).getValue();
            if (value != null) {
                display = "";
            } else {
                display = "";
            }
            str = display;
            ProvidableCompositionLocal<FocusManager> localFocusManager2 = CompositionLocalsKt.getLocalFocusManager();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localFocusManager2);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            focusManager = (FocusManager) objConsume2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1586059, "CC(remember):FormFieldCurrencyView.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 != Composer.INSTANCE.getEmpty()) {
                if (str.length() == 0) {
                    jTextRange = TextRange.INSTANCE.m8852getZerod9O1mEE();
                } else {
                    jTextRange = TextRangeKt.TextRange(str.length(), str.length());
                }
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new TextFieldValue(str, jTextRange, (TextRange) null, 4, (DefaultConstructorMarker) null), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            FormFieldProperty<CurrencyModel> formFieldPropertyFormFieldCurrencyView_lD080Zs$lambda$2 = FormFieldCurrencyView_lD080Zs$lambda$1(stateCollectAsState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1595898, "CC(remember):FormFieldCurrencyView.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(str) | composerStartRestartGroup.changed(stateCollectAsState) | composerStartRestartGroup.changedInstance(focusManager);
            formFieldCurrencyViewKt$FormFieldCurrencyView$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                state = stateCollectAsState;
                str2 = str;
                formFieldCurrencyViewKt$FormFieldCurrencyView$1$1RememberedValue = new FormFieldCurrencyViewKt$FormFieldCurrencyView$1$1(str2, focusManager, state, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(formFieldCurrencyViewKt$FormFieldCurrencyView$1$1RememberedValue);
            } else {
                state = stateCollectAsState;
                str2 = str;
                formFieldCurrencyViewKt$FormFieldCurrencyView$1$1RememberedValue = new FormFieldCurrencyViewKt$FormFieldCurrencyView$1$1(str2, focusManager, state, mutableState, null);
                composerStartRestartGroup.updateRememberedValue(formFieldCurrencyViewKt$FormFieldCurrencyView$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(formFieldPropertyFormFieldCurrencyView_lD080Zs$lambda$2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) formFieldCurrencyViewKt$FormFieldCurrencyView$1$1RememberedValue, composerStartRestartGroup, 0);
            String label2 = FormFieldCurrencyView_lD080Zs$lambda$1(state).getLabel();
            boolean zIsEnabled2 = FormFieldCurrencyView_lD080Zs$lambda$1(state).isEnabled();
            boolean zIsReadOnly2 = FormFieldCurrencyView_lD080Zs$lambda$1(state).isReadOnly();
            boolean zIsFocused2 = FormFieldCurrencyView_lD080Zs$lambda$1(state).isFocused();
            boolean hasRequiredFieldError2 = FormFieldCurrencyView_lD080Zs$lambda$1(state).getHasRequiredFieldError();
            FormFieldValidationError validationError2 = FormFieldCurrencyView_lD080Zs$lambda$1(state).getValidationError();
            if (validationError2 != null) {
            }
            if (FormFieldCurrencyView_lD080Zs$lambda$1(state).getHasRequiredFieldError()) {
                secondaryText = Color.INSTANCE.m6621getRed0d7_KjU();
            } else if (FormFieldCurrencyView_lD080Zs$lambda$1(state).getHasWarning()) {
                secondaryText = ColorsKt.getWarningOrange();
            } else {
                secondaryText = ColorKt.getSecondaryText();
            }
            final String str4 = str2;
            final State state3 = state;
            composer2 = composerStartRestartGroup;
            Modifier modifier6 = modifier4;
            TextBoxViewKt.m10702TextBoxViewGst9eN8(modifier6, 0.0f, dp4, label2, null, null, zIsEnabled2, zIsReadOnly2, zIsFocused2, hasRequiredFieldError2, message, secondaryText, 0L, null, null, true, ComposableLambdaKt.rememberComposableLambda(620868681, true, new Function3() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldCurrencyViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return FormFieldCurrencyViewKt.FormFieldCurrencyView_lD080Zs$lambda$6(focusRequester2, viewModel, str4, iM9282getStarte0LSkKk, onValueChanged, mutableState, state3, (Dp) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), null, null, composer2, (i6 & 14) | ((i6 << 3) & 896), 1769472, 421938);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier3 = modifier6;
            dp3 = dp4;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
            dp3 = dp2;
            iM9282getStarte0LSkKk = i5;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldCurrencyViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldCurrencyViewKt.FormFieldCurrencyView_lD080Zs$lambda$7(modifier3, dp3, viewModel, iM9282getStarte0LSkKk, onValueChanged, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextFieldValue FormFieldCurrencyView_lD080Zs$lambda$3(MutableState<TextFieldValue> mutableState) {
        return mutableState.getValue();
    }

    static final Unit FormFieldCurrencyView_lD080Zs$lambda$6(FocusRequester focusRequester, final FormFieldPropertyViewModel formFieldPropertyViewModel, final String str, int i, final Function1 function1, MutableState mutableState, State state, Dp dp, Composer composer, int i2) {
        final MutableState mutableState2;
        ComposerKt.sourceInformation(composer, "CN(it:c#ui.unit.Dp)99@4071L2499:FormFieldCurrencyView.kt#4no5a7");
        if (!composer.shouldExecute((i2 & 17) != 16, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(620868681, i2, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldCurrencyView.<anonymous> (FormFieldCurrencyView.kt:99)");
            }
            Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(38.0f));
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM2076height3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1515880773, "C110@4486L395,135@5839L699,122@5070L346,105@4257L2299:FormFieldCurrencyView.kt#4no5a7");
            Modifier modifierFocusRequester = FocusRequesterModifierKt.focusRequester(SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m9424constructorimpl(38.0f)), focusRequester);
            ComposerKt.sourceInformationMarkerStart(composer, -1752210514, "CC(remember):FormFieldCurrencyView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(formFieldPropertyViewModel) | composer.changed(str);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState;
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldCurrencyViewKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FormFieldCurrencyViewKt.FormFieldCurrencyView_lD080Zs$lambda$6$0$0$0(formFieldPropertyViewModel, str, mutableState2, (FocusState) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            } else {
                mutableState2 = mutableState;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierFocusRequester, (Function1) objRememberedValue);
            boolean zIsEnabled = FormFieldCurrencyView_lD080Zs$lambda$1(state).isEnabled();
            boolean zIsReadOnly = FormFieldCurrencyView_lD080Zs$lambda$1(state).isReadOnly();
            TextFieldValue textFieldValueFormFieldCurrencyView_lD080Zs$lambda$3 = FormFieldCurrencyView_lD080Zs$lambda$3(mutableState2);
            CurrencyModel value = FormFieldCurrencyView_lD080Zs$lambda$1(state).getValue();
            Double minValue = value != null ? value.getMinValue() : null;
            CurrencyModel value2 = FormFieldCurrencyView_lD080Zs$lambda$1(state).getValue();
            List listListOf = CollectionsKt.listOf(new CurrencyInputFilter(minValue, value2 != null ? value2.getMaxValue() : null));
            TextStyle textStyle = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, i, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16744445, (DefaultConstructorMarker) null);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m9085getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            TextFieldColors textFieldColorsM4277colors0hiis_0 = TextFieldDefaults.INSTANCE.m4277colors0hiis_0(0L, 0L, ColorKt.getPrimaryText(), 0L, Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorsKt.getDisabledBackground(), Color.INSTANCE.m6622getTransparent0d7_KjU(), ColorKt.getPrimaryBlue(), 0L, new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), Color.INSTANCE.m6622getTransparent0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 115040640, 3510, 0, 0, 3072, 2147467787, 4095);
            ComposerKt.sourceInformationMarkerStart(composer, -1752191875, "CC(remember):FormFieldCurrencyView.kt#9igjgp");
            boolean zChanged = composer.changed(function1);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldCurrencyViewKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FormFieldCurrencyViewKt.FormFieldCurrencyView_lD080Zs$lambda$6$0$1$0(function1, (TextFieldValue) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCTextFieldKt.CCCTextField(textFieldValueFormFieldCurrencyView_lD080Zs$lambda$3, (Function1) objRememberedValue2, modifierOnFocusChanged, zIsEnabled, zIsReadOnly, false, textStyle, null, null, null, null, null, null, null, false, null, keyboardOptions, null, true, 0, 0, true, false, listListOf, null, null, null, textFieldColorsM4277colors0hiis_0, composer, 0, 102236160, 48, 123404192);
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
    public static final Unit FormFieldCurrencyView_lD080Zs$lambda$6$0$0$0(FormFieldPropertyViewModel formFieldPropertyViewModel, String str, MutableState mutableState, FocusState focusState) {
        Intrinsics.checkNotNullParameter(focusState, "focusState");
        formFieldPropertyViewModel.onFocusChanged(focusState.isFocused());
        if (focusState.isFocused()) {
            mutableState.setValue(TextFieldValue.m9093copy3r_uNRQ$default(FormFieldCurrencyView_lD080Zs$lambda$3(mutableState), str, TextRangeKt.TextRange(str.length(), str.length()), (TextRange) null, 4, (Object) null));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldCurrencyView_lD080Zs$lambda$6$0$1$0(Function1 function1, TextFieldValue newValue) throws IOException {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        if (newValue.getText().length() > 0) {
            String text = newValue.getText();
            StringBuilder sb = new StringBuilder();
            int length = text.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = text.charAt(i);
                if (Character.isDigit(cCharAt)) {
                    sb.append(cCharAt);
                }
            }
            function1.invoke(Double.valueOf(Double.parseDouble(sb.toString()) / 100.0d));
        } else {
            function1.invoke(null);
        }
        return Unit.INSTANCE;
    }

    public static final void PreviewFormCurrency(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-905781942);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PreviewFormCurrency)169@6998L247,165@6890L355:FormFieldCurrencyView.kt#4no5a7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-905781942, i, -1, "com.cccis.cccone.app.ui.compose.component.form.PreviewFormCurrency (FormFieldCurrencyView.kt:155)");
            }
            CurrencyModel currencyModelFromDouble = CurrencyModel.INSTANCE.fromDouble(Double.valueOf(0.0d));
            final FormFieldPropertyViewModel formFieldPropertyViewModel = new FormFieldPropertyViewModel(new FormFieldProperty("01", "Invoice Total $", (Object) currencyModelFromDouble, currencyModelFromDouble.getDisplay(), (String) null, false, (Integer) null, (Object) null, (Object) null, false, false, false, false, (FormFieldValidationError) null, (LocalDateTime) null, false, (String) null, 131056, (DefaultConstructorMarker) null), null, 2, null);
            SurfaceKt.m4154SurfaceT9BRK9s(PaddingKt.m2044padding3ABfNKs(BackgroundKt.m1455backgroundbw27NRU$default(Modifier.INSTANCE, Color.INSTANCE.m6624getWhite0d7_KjU(), null, 2, null), Dp.m9424constructorimpl(10.0f)), null, 0L, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-487759089, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldCurrencyViewKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldCurrencyViewKt.PreviewFormCurrency$lambda$0(formFieldPropertyViewModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582918, 126);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldCurrencyViewKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldCurrencyViewKt.PreviewFormCurrency$lambda$1(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PreviewFormCurrency$lambda$0(final FormFieldPropertyViewModel formFieldPropertyViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C172@7088L141,170@7008L231:FormFieldCurrencyView.kt#4no5a7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-487759089, i, -1, "com.cccis.cccone.app.ui.compose.component.form.PreviewFormCurrency.<anonymous> (FormFieldCurrencyView.kt:170)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -585046244, "CC(remember):FormFieldCurrencyView.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(formFieldPropertyViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldCurrencyViewKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FormFieldCurrencyViewKt.PreviewFormCurrency$lambda$0$0$0(formFieldPropertyViewModel, (Double) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m10724FormFieldCurrencyViewlD080Zs(null, null, formFieldPropertyViewModel, 0, (Function1) objRememberedValue, composer, 0, 11);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewFormCurrency$lambda$0$0$0(FormFieldPropertyViewModel formFieldPropertyViewModel, Double d) {
        CurrencyModel currencyModelFromDouble = CurrencyModel.INSTANCE.fromDouble(d);
        formFieldPropertyViewModel.onValueChanged(currencyModelFromDouble, currencyModelFromDouble.getDisplay());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FormFieldProperty<CurrencyModel> FormFieldCurrencyView_lD080Zs$lambda$1(State<FormFieldProperty<CurrencyModel>> state) {
        return state.getValue();
    }
}
