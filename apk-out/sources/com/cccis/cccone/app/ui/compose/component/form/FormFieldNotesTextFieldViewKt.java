package com.cccis.cccone.app.ui.compose.component.form;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material.TextFieldColors;
import androidx.compose.material.TextFieldDefaults;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusChangedModifierKt;
import androidx.compose.ui.focus.FocusState;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.cccis.cccone.app.ui.compose.component.CCCCommentsTextFieldKt;
import com.cccis.cccone.app.ui.compose.theme.ColorKt;
import com.cccis.cccone.xrfmobile.ColorsKt;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldProperty;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldPropertyViewModel;
import com.cccis.cccone.xrfmobile.core.ui.componentModel.FormFieldValidationError;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.datetime.LocalDateTime;

/* JADX INFO: compiled from: FormFieldNotesTextFieldView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\u001a}\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00122\u0018\b\u0002\u0010\u0013\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\r\u0010\u0017\u001a\u00020\u0001H\u0003¢\u0006\u0002\u0010\u0018¨\u0006\u0019²\u0006\u0010\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u001bX\u008a\u0084\u0002"}, d2 = {"FormFieldNotesTextFieldView", "", "viewModel", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;", "", "modifier", "Landroidx/compose/ui/Modifier;", "height", "Landroidx/compose/ui/unit/Dp;", "maxLines", "", "supportingTextSize", "Landroidx/compose/ui/unit/TextUnit;", "keyboardOptions", "Landroidx/compose/foundation/text/KeyboardOptions;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "textFieldBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "onChange", "Lkotlin/Function1;", "FormFieldNotesTextFieldView-E-SYzSA", "(Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldPropertyViewModel;Landroidx/compose/ui/Modifier;FIJLandroidx/compose/foundation/text/KeyboardOptions;Landroidx/compose/ui/text/TextStyle;JLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "PreviewFormFieldNotesTextFieldView", "(Landroidx/compose/runtime/Composer;I)V", "androidApp", "property", "Lcom/cccis/cccone/xrfmobile/core/ui/componentModel/FormFieldProperty;"}, k = 2, mv = {2, 3, 0}, xi = 48)
public final class FormFieldNotesTextFieldViewKt {
    static final Unit FormFieldNotesTextFieldView_E_SYzSA$lambda$3(FormFieldPropertyViewModel formFieldPropertyViewModel, Modifier modifier, float f, int i, long j, KeyboardOptions keyboardOptions, TextStyle textStyle, long j2, Function1 function1, int i2, int i3, Composer composer, int i4) {
        m10735FormFieldNotesTextFieldViewESYzSA(formFieldPropertyViewModel, modifier, f, i, j, keyboardOptions, textStyle, j2, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i2 | 1), i3);
        return Unit.INSTANCE;
    }

    static final Unit PreviewFormFieldNotesTextFieldView$lambda$0(int i, Composer composer, int i2) {
        PreviewFormFieldNotesTextFieldView(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x012c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0135  */
    /* JADX WARN: Code duplicated, block: B:105:0x013f  */
    /* JADX WARN: Code duplicated, block: B:112:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x015e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0165  */
    /* JADX WARN: Code duplicated, block: B:117:0x016e  */
    /* JADX WARN: Code duplicated, block: B:119:0x0172  */
    /* JADX WARN: Code duplicated, block: B:120:0x0179  */
    /* JADX WARN: Code duplicated, block: B:123:0x017e  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:128:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:132:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:133:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:136:0x020d  */
    /* JADX WARN: Code duplicated, block: B:139:0x0230  */
    /* JADX WARN: Code duplicated, block: B:144:0x028a  */
    /* JADX WARN: Code duplicated, block: B:146:0x0297  */
    /* JADX WARN: Code duplicated, block: B:149:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0066  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:77:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:88:0x0102  */
    /* JADX WARN: Code duplicated, block: B:89:0x0105  */
    /* JADX WARN: Code duplicated, block: B:91:0x0109  */
    /* JADX WARN: Code duplicated, block: B:93:0x0113  */
    /* JADX WARN: Code duplicated, block: B:94:0x0116  */
    /* JADX WARN: Code duplicated, block: B:99:0x012a  */
    /* JADX INFO: renamed from: FormFieldNotesTextFieldView-E-SYzSA, reason: not valid java name */
    public static final void m10735FormFieldNotesTextFieldViewESYzSA(final FormFieldPropertyViewModel<String> viewModel, Modifier modifier, float f, int i, long j, KeyboardOptions keyboardOptions, TextStyle textStyle, long j2, Function1<? super String, Unit> function1, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        float fM9424constructorimpl;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        long j3;
        int i11;
        KeyboardOptions keyboardOptionsM2431copyINvB4aQ$default;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z;
        Composer composer2;
        final TextStyle textStyle2;
        final Modifier modifier3;
        final float f2;
        final int i20;
        final long j4;
        final KeyboardOptions keyboardOptions2;
        final long j5;
        final Function1<? super String, Unit> function2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        long sp;
        TextStyle textStyle3;
        long jM6622getTransparent0d7_KjU;
        final KeyboardOptions keyboardOptions3;
        final long j6;
        final Function1<? super String, Unit> function3;
        final int i21;
        int i22;
        final TextStyle textStyle4;
        String display;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Composer composerStartRestartGroup = composer.startRestartGroup(-510701062);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(FormFieldNotesTextFieldView)N(viewModel,modifier,height:c#ui.unit.Dp,maxLines,supportingTextSize:c#ui.unit.TextUnit,keyboardOptions,textStyle,textFieldBackgroundColor:c#ui.graphics.Color,onChange)54@2582L16,61@2890L3204,61@2807L3287:FormFieldNotesTextFieldView.kt#4no5a7");
        if ((i2 & 6) == 0) {
            i4 = (composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i23 = i3 & 2;
        if (i23 == 0) {
            if ((i2 & 48) == 0) {
                modifier2 = modifier;
                i4 |= composerStartRestartGroup.changed(modifier2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    fM9424constructorimpl = f;
                    if (composerStartRestartGroup.changed(fM9424constructorimpl)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 8;
                if (i7 != 0) {
                    if ((i2 & 3072) == 0) {
                        i8 = i;
                        if (composerStartRestartGroup.changed(i8)) {
                            i9 = 2048;
                        } else {
                            i9 = 1024;
                        }
                        i4 |= i9;
                    }
                    i10 = i3 & 16;
                    if (i10 != 0) {
                        if ((i2 & 24576) == 0) {
                            j3 = j;
                            if (composerStartRestartGroup.changed(j3)) {
                                i11 = 16384;
                            } else {
                                i11 = 8192;
                            }
                            i4 |= i11;
                        }
                        if ((196608 & i2) == 0) {
                            if ((i3 & 32) == 0) {
                                keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                                int i24 = composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default) ? 131072 : 65536;
                                i4 |= i24;
                            } else {
                                keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                            }
                            i4 |= i24;
                        } else {
                            keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                        }
                        i12 = i3 & 64;
                        if (i12 != 0) {
                            i4 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (composerStartRestartGroup.changed(textStyle)) {
                                i13 = 1048576;
                            } else {
                                i13 = 524288;
                            }
                            i4 |= i13;
                        }
                        i14 = i3 & 128;
                        if (i14 != 0) {
                            i16 = i4 | 12582912;
                        } else {
                            i15 = i4;
                            if ((i2 & 12582912) == 0) {
                                if (composerStartRestartGroup.changed(j2)) {
                                    i17 = 8388608;
                                } else {
                                    i17 = 4194304;
                                }
                                i16 = i15 | i17;
                            } else {
                                i16 = i15;
                            }
                        }
                        i18 = i3 & 256;
                        if (i18 != 0) {
                            if ((i2 & 100663296) == 0) {
                                if (composerStartRestartGroup.changedInstance(function1)) {
                                    i19 = 67108864;
                                } else {
                                    i19 = GroupFlagsKt.HasAuxSlotFlag;
                                }
                                i16 |= i19;
                            }
                            if ((i16 & 38347923) != 38347922) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                                composerStartRestartGroup.startDefaults();
                                if ((i2 & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    if (i23 != 0) {
                                        modifier2 = Modifier.INSTANCE;
                                    }
                                    if (i5 != 0) {
                                        fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                                    }
                                    if (i7 != 0) {
                                        i8 = 5;
                                    }
                                    if (i10 != 0) {
                                        sp = TextUnitKt.getSp(11);
                                    } else {
                                        sp = j3;
                                    }
                                    if ((i3 & 32) != 0) {
                                        i16 &= -458753;
                                        keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                                    }
                                    if (i12 != 0) {
                                        textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                                    } else {
                                        textStyle3 = textStyle;
                                    }
                                    if (i14 != 0) {
                                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                                    } else {
                                        jM6622getTransparent0d7_KjU = j2;
                                    }
                                    long j7 = sp;
                                    keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                                    j6 = j7;
                                    if (i18 != 0) {
                                        i21 = i8;
                                        i22 = i16;
                                        textStyle4 = textStyle3;
                                        function3 = null;
                                    } else {
                                        function3 = function1;
                                        i21 = i8;
                                        i22 = i16;
                                        textStyle4 = textStyle3;
                                    }
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i3 & 32) != 0) {
                                        i16 &= -458753;
                                    }
                                    jM6622getTransparent0d7_KjU = j2;
                                    function3 = function1;
                                    keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                                    i22 = i16;
                                    j6 = j3;
                                    i21 = i8;
                                    textStyle4 = textStyle;
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                                }
                                final State stateCollectAsState = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                                display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState).getDisplay();
                                if (display.length() == 0 && (display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState).getValue()) == null) {
                                    display = "";
                                }
                                final String str = display;
                                final float f3 = fM9424constructorimpl;
                                composer2 = composerStartRestartGroup;
                                final Modifier modifier4 = modifier2;
                                final long j8 = jM6622getTransparent0d7_KjU;
                                CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier4, f3, viewModel, j8, str, stateCollectAsState, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                f2 = f3;
                                keyboardOptions2 = keyboardOptions3;
                                modifier3 = modifier4;
                                int i25 = i21;
                                function2 = function3;
                                textStyle2 = textStyle4;
                                j5 = j8;
                                i20 = i25;
                                j4 = j6;
                            } else {
                                composer2 = composerStartRestartGroup;
                                composer2.skipToGroupEnd();
                                textStyle2 = textStyle;
                                modifier3 = modifier2;
                                f2 = fM9424constructorimpl;
                                i20 = i8;
                                j4 = j3;
                                keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                                j5 = j2;
                                function2 = function1;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i16 |= 100663296;
                        if ((i16 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i23 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i5 != 0) {
                                    fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                                }
                                if (i7 != 0) {
                                    i8 = 5;
                                }
                                if (i10 != 0) {
                                    sp = TextUnitKt.getSp(11);
                                } else {
                                    sp = j3;
                                }
                                if ((i3 & 32) != 0) {
                                    i16 &= -458753;
                                    keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                                }
                                if (i12 != 0) {
                                    textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                                } else {
                                    textStyle3 = textStyle;
                                }
                                if (i14 != 0) {
                                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                                } else {
                                    jM6622getTransparent0d7_KjU = j2;
                                }
                                long j9 = sp;
                                keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                                j6 = j9;
                                if (i18 != 0) {
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                }
                            } else {
                                if (i23 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i5 != 0) {
                                    fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                                }
                                if (i7 != 0) {
                                    i8 = 5;
                                }
                                if (i10 != 0) {
                                    sp = TextUnitKt.getSp(11);
                                } else {
                                    sp = j3;
                                }
                                if ((i3 & 32) != 0) {
                                    i16 &= -458753;
                                    keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                                }
                                if (i12 != 0) {
                                    textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                                } else {
                                    textStyle3 = textStyle;
                                }
                                if (i14 != 0) {
                                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                                } else {
                                    jM6622getTransparent0d7_KjU = j2;
                                }
                                long j10 = sp;
                                keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                                j6 = j10;
                                if (i18 != 0) {
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                            }
                            final State stateCollectAsState2 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                            display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState2).getDisplay();
                            if (display.length() == 0) {
                                display = "";
                            }
                            final String str2 = display;
                            final float f4 = fM9424constructorimpl;
                            composer2 = composerStartRestartGroup;
                            final Modifier modifier5 = modifier2;
                            final long j11 = jM6622getTransparent0d7_KjU;
                            CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier5, f4, viewModel, j11, str2, stateCollectAsState2, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            f2 = f4;
                            keyboardOptions2 = keyboardOptions3;
                            modifier3 = modifier5;
                            int i26 = i21;
                            function2 = function3;
                            textStyle2 = textStyle4;
                            j5 = j11;
                            i20 = i26;
                            j4 = j6;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            textStyle2 = textStyle;
                            modifier3 = modifier2;
                            f2 = fM9424constructorimpl;
                            i20 = i8;
                            j4 = j3;
                            keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                            j5 = j2;
                            function2 = function1;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 24576;
                    j3 = j;
                    if ((196608 & i2) == 0) {
                        if ((i3 & 32) == 0) {
                            keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                            if (composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default)) {
                            }
                            i4 |= i24;
                        } else {
                            keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                        }
                        i4 |= i24;
                    } else {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                    }
                    i12 = i3 & 64;
                    if (i12 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(textStyle)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                    i14 = i3 & 128;
                    if (i14 != 0) {
                        i16 = i4 | 12582912;
                    } else {
                        i15 = i4;
                        if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(j2)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i16 = i15 | i17;
                        } else {
                            i16 = i15;
                        }
                    }
                    i18 = i3 & 256;
                    if (i18 != 0) {
                        if ((i2 & 100663296) == 0) {
                            if (composerStartRestartGroup.changedInstance(function1)) {
                                i19 = 67108864;
                            } else {
                                i19 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i16 |= i19;
                        }
                        if ((i16 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i23 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i5 != 0) {
                                    fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                                }
                                if (i7 != 0) {
                                    i8 = 5;
                                }
                                if (i10 != 0) {
                                    sp = TextUnitKt.getSp(11);
                                } else {
                                    sp = j3;
                                }
                                if ((i3 & 32) != 0) {
                                    i16 &= -458753;
                                    keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                                }
                                if (i12 != 0) {
                                    textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                                } else {
                                    textStyle3 = textStyle;
                                }
                                if (i14 != 0) {
                                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                                } else {
                                    jM6622getTransparent0d7_KjU = j2;
                                }
                                long j12 = sp;
                                keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                                j6 = j12;
                                if (i18 != 0) {
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                }
                            } else {
                                if (i23 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i5 != 0) {
                                    fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                                }
                                if (i7 != 0) {
                                    i8 = 5;
                                }
                                if (i10 != 0) {
                                    sp = TextUnitKt.getSp(11);
                                } else {
                                    sp = j3;
                                }
                                if ((i3 & 32) != 0) {
                                    i16 &= -458753;
                                    keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                                }
                                if (i12 != 0) {
                                    textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                                } else {
                                    textStyle3 = textStyle;
                                }
                                if (i14 != 0) {
                                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                                } else {
                                    jM6622getTransparent0d7_KjU = j2;
                                }
                                long j13 = sp;
                                keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                                j6 = j13;
                                if (i18 != 0) {
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                            }
                            final State stateCollectAsState3 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                            display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState3).getDisplay();
                            if (display.length() == 0) {
                                display = "";
                            }
                            final String str3 = display;
                            final float f5 = fM9424constructorimpl;
                            composer2 = composerStartRestartGroup;
                            final Modifier modifier6 = modifier2;
                            final long j14 = jM6622getTransparent0d7_KjU;
                            CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier6, f5, viewModel, j14, str3, stateCollectAsState3, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            f2 = f5;
                            keyboardOptions2 = keyboardOptions3;
                            modifier3 = modifier6;
                            int i27 = i21;
                            function2 = function3;
                            textStyle2 = textStyle4;
                            j5 = j14;
                            i20 = i27;
                            j4 = j6;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            textStyle2 = textStyle;
                            modifier3 = modifier2;
                            f2 = fM9424constructorimpl;
                            i20 = i8;
                            j4 = j3;
                            keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                            j5 = j2;
                            function2 = function1;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i16 |= 100663296;
                    if ((i16 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j15 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j15;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        } else {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j16 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j16;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                        }
                        final State stateCollectAsState4 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                        display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState4).getDisplay();
                        if (display.length() == 0) {
                            display = "";
                        }
                        final String str4 = display;
                        final float f6 = fM9424constructorimpl;
                        composer2 = composerStartRestartGroup;
                        final Modifier modifier7 = modifier2;
                        final long j17 = jM6622getTransparent0d7_KjU;
                        CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier7, f6, viewModel, j17, str4, stateCollectAsState4, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f2 = f6;
                        keyboardOptions2 = keyboardOptions3;
                        modifier3 = modifier7;
                        int i28 = i21;
                        function2 = function3;
                        textStyle2 = textStyle4;
                        j5 = j17;
                        i20 = i28;
                        j4 = j6;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        textStyle2 = textStyle;
                        modifier3 = modifier2;
                        f2 = fM9424constructorimpl;
                        i20 = i8;
                        j4 = j3;
                        keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                        j5 = j2;
                        function2 = function1;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 3072;
                i8 = i;
                i10 = i3 & 16;
                if (i10 != 0) {
                    if ((i2 & 24576) == 0) {
                        j3 = j;
                        if (composerStartRestartGroup.changed(j3)) {
                            i11 = 16384;
                        } else {
                            i11 = 8192;
                        }
                        i4 |= i11;
                    }
                    if ((196608 & i2) == 0) {
                        if ((i3 & 32) == 0) {
                            keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                            if (composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default)) {
                            }
                            i4 |= i24;
                        } else {
                            keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                        }
                        i4 |= i24;
                    } else {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                    }
                    i12 = i3 & 64;
                    if (i12 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(textStyle)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                    i14 = i3 & 128;
                    if (i14 != 0) {
                        i16 = i4 | 12582912;
                    } else {
                        i15 = i4;
                        if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(j2)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i16 = i15 | i17;
                        } else {
                            i16 = i15;
                        }
                    }
                    i18 = i3 & 256;
                    if (i18 != 0) {
                        if ((i2 & 100663296) == 0) {
                            if (composerStartRestartGroup.changedInstance(function1)) {
                                i19 = 67108864;
                            } else {
                                i19 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i16 |= i19;
                        }
                        if ((i16 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i23 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i5 != 0) {
                                    fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                                }
                                if (i7 != 0) {
                                    i8 = 5;
                                }
                                if (i10 != 0) {
                                    sp = TextUnitKt.getSp(11);
                                } else {
                                    sp = j3;
                                }
                                if ((i3 & 32) != 0) {
                                    i16 &= -458753;
                                    keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                                }
                                if (i12 != 0) {
                                    textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                                } else {
                                    textStyle3 = textStyle;
                                }
                                if (i14 != 0) {
                                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                                } else {
                                    jM6622getTransparent0d7_KjU = j2;
                                }
                                long j18 = sp;
                                keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                                j6 = j18;
                                if (i18 != 0) {
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                }
                            } else {
                                if (i23 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i5 != 0) {
                                    fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                                }
                                if (i7 != 0) {
                                    i8 = 5;
                                }
                                if (i10 != 0) {
                                    sp = TextUnitKt.getSp(11);
                                } else {
                                    sp = j3;
                                }
                                if ((i3 & 32) != 0) {
                                    i16 &= -458753;
                                    keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                                }
                                if (i12 != 0) {
                                    textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                                } else {
                                    textStyle3 = textStyle;
                                }
                                if (i14 != 0) {
                                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                                } else {
                                    jM6622getTransparent0d7_KjU = j2;
                                }
                                long j19 = sp;
                                keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                                j6 = j19;
                                if (i18 != 0) {
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                            }
                            final State stateCollectAsState5 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                            display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState5).getDisplay();
                            if (display.length() == 0) {
                                display = "";
                            }
                            final String str5 = display;
                            final float f7 = fM9424constructorimpl;
                            composer2 = composerStartRestartGroup;
                            final Modifier modifier8 = modifier2;
                            final long j110 = jM6622getTransparent0d7_KjU;
                            CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier8, f7, viewModel, j110, str5, stateCollectAsState5, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            f2 = f7;
                            keyboardOptions2 = keyboardOptions3;
                            modifier3 = modifier8;
                            int i29 = i21;
                            function2 = function3;
                            textStyle2 = textStyle4;
                            j5 = j110;
                            i20 = i29;
                            j4 = j6;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            textStyle2 = textStyle;
                            modifier3 = modifier2;
                            f2 = fM9424constructorimpl;
                            i20 = i8;
                            j4 = j3;
                            keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                            j5 = j2;
                            function2 = function1;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i16 |= 100663296;
                    if ((i16 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j111 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j111;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        } else {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j112 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j112;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                        }
                        final State stateCollectAsState6 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                        display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState6).getDisplay();
                        if (display.length() == 0) {
                            display = "";
                        }
                        final String str6 = display;
                        final float f8 = fM9424constructorimpl;
                        composer2 = composerStartRestartGroup;
                        final Modifier modifier9 = modifier2;
                        final long j113 = jM6622getTransparent0d7_KjU;
                        CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier9, f8, viewModel, j113, str6, stateCollectAsState6, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f2 = f8;
                        keyboardOptions2 = keyboardOptions3;
                        modifier3 = modifier9;
                        int i210 = i21;
                        function2 = function3;
                        textStyle2 = textStyle4;
                        j5 = j113;
                        i20 = i210;
                        j4 = j6;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        textStyle2 = textStyle;
                        modifier3 = modifier2;
                        f2 = fM9424constructorimpl;
                        i20 = i8;
                        j4 = j3;
                        keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                        j5 = j2;
                        function2 = function1;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 24576;
                j3 = j;
                if ((196608 & i2) == 0) {
                    if ((i3 & 32) == 0) {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                        if (composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default)) {
                        }
                        i4 |= i24;
                    } else {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                    }
                    i4 |= i24;
                } else {
                    keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                }
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(textStyle)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 128;
                if (i14 != 0) {
                    i16 = i4 | 12582912;
                } else {
                    i15 = i4;
                    if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(j2)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i16 = i15 | i17;
                    } else {
                        i16 = i15;
                    }
                }
                i18 = i3 & 256;
                if (i18 != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i19 = 67108864;
                        } else {
                            i19 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i16 |= i19;
                    }
                    if ((i16 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j114 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j114;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        } else {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j115 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j115;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                        }
                        final State stateCollectAsState7 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                        display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState7).getDisplay();
                        if (display.length() == 0) {
                            display = "";
                        }
                        final String str7 = display;
                        final float f9 = fM9424constructorimpl;
                        composer2 = composerStartRestartGroup;
                        final Modifier modifier10 = modifier2;
                        final long j116 = jM6622getTransparent0d7_KjU;
                        CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier10, f9, viewModel, j116, str7, stateCollectAsState7, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f2 = f9;
                        keyboardOptions2 = keyboardOptions3;
                        modifier3 = modifier10;
                        int i211 = i21;
                        function2 = function3;
                        textStyle2 = textStyle4;
                        j5 = j116;
                        i20 = i211;
                        j4 = j6;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        textStyle2 = textStyle;
                        modifier3 = modifier2;
                        f2 = fM9424constructorimpl;
                        i20 = i8;
                        j4 = j3;
                        keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                        j5 = j2;
                        function2 = function1;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i16 |= 100663296;
                if ((i16 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j117 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j117;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j118 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j118;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                    }
                    final State stateCollectAsState8 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState8).getDisplay();
                    if (display.length() == 0) {
                        display = "";
                    }
                    final String str8 = display;
                    final float f10 = fM9424constructorimpl;
                    composer2 = composerStartRestartGroup;
                    final Modifier modifier11 = modifier2;
                    final long j119 = jM6622getTransparent0d7_KjU;
                    CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier11, f10, viewModel, j119, str8, stateCollectAsState8, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f2 = f10;
                    keyboardOptions2 = keyboardOptions3;
                    modifier3 = modifier11;
                    int i212 = i21;
                    function2 = function3;
                    textStyle2 = textStyle4;
                    j5 = j119;
                    i20 = i212;
                    j4 = j6;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    textStyle2 = textStyle;
                    modifier3 = modifier2;
                    f2 = fM9424constructorimpl;
                    i20 = i8;
                    j4 = j3;
                    keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                    j5 = j2;
                    function2 = function1;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 384;
            fM9424constructorimpl = f;
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    i8 = i;
                    if (composerStartRestartGroup.changed(i8)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i4 |= i9;
                }
                i10 = i3 & 16;
                if (i10 != 0) {
                    if ((i2 & 24576) == 0) {
                        j3 = j;
                        if (composerStartRestartGroup.changed(j3)) {
                            i11 = 16384;
                        } else {
                            i11 = 8192;
                        }
                        i4 |= i11;
                    }
                    if ((196608 & i2) == 0) {
                        if ((i3 & 32) == 0) {
                            keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                            if (composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default)) {
                            }
                            i4 |= i24;
                        } else {
                            keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                        }
                        i4 |= i24;
                    } else {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                    }
                    i12 = i3 & 64;
                    if (i12 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(textStyle)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                    i14 = i3 & 128;
                    if (i14 != 0) {
                        i16 = i4 | 12582912;
                    } else {
                        i15 = i4;
                        if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(j2)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i16 = i15 | i17;
                        } else {
                            i16 = i15;
                        }
                    }
                    i18 = i3 & 256;
                    if (i18 != 0) {
                        if ((i2 & 100663296) == 0) {
                            if (composerStartRestartGroup.changedInstance(function1)) {
                                i19 = 67108864;
                            } else {
                                i19 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i16 |= i19;
                        }
                        if ((i16 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i23 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i5 != 0) {
                                    fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                                }
                                if (i7 != 0) {
                                    i8 = 5;
                                }
                                if (i10 != 0) {
                                    sp = TextUnitKt.getSp(11);
                                } else {
                                    sp = j3;
                                }
                                if ((i3 & 32) != 0) {
                                    i16 &= -458753;
                                    keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                                }
                                if (i12 != 0) {
                                    textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                                } else {
                                    textStyle3 = textStyle;
                                }
                                if (i14 != 0) {
                                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                                } else {
                                    jM6622getTransparent0d7_KjU = j2;
                                }
                                long j1110 = sp;
                                keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                                j6 = j1110;
                                if (i18 != 0) {
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                }
                            } else {
                                if (i23 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i5 != 0) {
                                    fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                                }
                                if (i7 != 0) {
                                    i8 = 5;
                                }
                                if (i10 != 0) {
                                    sp = TextUnitKt.getSp(11);
                                } else {
                                    sp = j3;
                                }
                                if ((i3 & 32) != 0) {
                                    i16 &= -458753;
                                    keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                                }
                                if (i12 != 0) {
                                    textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                                } else {
                                    textStyle3 = textStyle;
                                }
                                if (i14 != 0) {
                                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                                } else {
                                    jM6622getTransparent0d7_KjU = j2;
                                }
                                long j1111 = sp;
                                keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                                j6 = j1111;
                                if (i18 != 0) {
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                            }
                            final State stateCollectAsState9 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                            display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState9).getDisplay();
                            if (display.length() == 0) {
                                display = "";
                            }
                            final String str9 = display;
                            final float f11 = fM9424constructorimpl;
                            composer2 = composerStartRestartGroup;
                            final Modifier modifier12 = modifier2;
                            final long j1112 = jM6622getTransparent0d7_KjU;
                            CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier12, f11, viewModel, j1112, str9, stateCollectAsState9, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            f2 = f11;
                            keyboardOptions2 = keyboardOptions3;
                            modifier3 = modifier12;
                            int i213 = i21;
                            function2 = function3;
                            textStyle2 = textStyle4;
                            j5 = j1112;
                            i20 = i213;
                            j4 = j6;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            textStyle2 = textStyle;
                            modifier3 = modifier2;
                            f2 = fM9424constructorimpl;
                            i20 = i8;
                            j4 = j3;
                            keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                            j5 = j2;
                            function2 = function1;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i16 |= 100663296;
                    if ((i16 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j1113 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j1113;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        } else {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j1114 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j1114;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                        }
                        final State stateCollectAsState10 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                        display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState10).getDisplay();
                        if (display.length() == 0) {
                            display = "";
                        }
                        final String str10 = display;
                        final float f12 = fM9424constructorimpl;
                        composer2 = composerStartRestartGroup;
                        final Modifier modifier13 = modifier2;
                        final long j1115 = jM6622getTransparent0d7_KjU;
                        CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier13, f12, viewModel, j1115, str10, stateCollectAsState10, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f2 = f12;
                        keyboardOptions2 = keyboardOptions3;
                        modifier3 = modifier13;
                        int i214 = i21;
                        function2 = function3;
                        textStyle2 = textStyle4;
                        j5 = j1115;
                        i20 = i214;
                        j4 = j6;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        textStyle2 = textStyle;
                        modifier3 = modifier2;
                        f2 = fM9424constructorimpl;
                        i20 = i8;
                        j4 = j3;
                        keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                        j5 = j2;
                        function2 = function1;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 24576;
                j3 = j;
                if ((196608 & i2) == 0) {
                    if ((i3 & 32) == 0) {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                        if (composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default)) {
                        }
                        i4 |= i24;
                    } else {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                    }
                    i4 |= i24;
                } else {
                    keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                }
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(textStyle)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 128;
                if (i14 != 0) {
                    i16 = i4 | 12582912;
                } else {
                    i15 = i4;
                    if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(j2)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i16 = i15 | i17;
                    } else {
                        i16 = i15;
                    }
                }
                i18 = i3 & 256;
                if (i18 != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i19 = 67108864;
                        } else {
                            i19 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i16 |= i19;
                    }
                    if ((i16 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j1116 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j1116;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        } else {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j1117 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j1117;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                        }
                        final State stateCollectAsState11 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                        display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState11).getDisplay();
                        if (display.length() == 0) {
                            display = "";
                        }
                        final String str11 = display;
                        final float f13 = fM9424constructorimpl;
                        composer2 = composerStartRestartGroup;
                        final Modifier modifier14 = modifier2;
                        final long j1118 = jM6622getTransparent0d7_KjU;
                        CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier14, f13, viewModel, j1118, str11, stateCollectAsState11, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f2 = f13;
                        keyboardOptions2 = keyboardOptions3;
                        modifier3 = modifier14;
                        int i215 = i21;
                        function2 = function3;
                        textStyle2 = textStyle4;
                        j5 = j1118;
                        i20 = i215;
                        j4 = j6;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        textStyle2 = textStyle;
                        modifier3 = modifier2;
                        f2 = fM9424constructorimpl;
                        i20 = i8;
                        j4 = j3;
                        keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                        j5 = j2;
                        function2 = function1;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i16 |= 100663296;
                if ((i16 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j1119 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j1119;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j11110 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j11110;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                    }
                    final State stateCollectAsState12 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState12).getDisplay();
                    if (display.length() == 0) {
                        display = "";
                    }
                    final String str12 = display;
                    final float f14 = fM9424constructorimpl;
                    composer2 = composerStartRestartGroup;
                    final Modifier modifier15 = modifier2;
                    final long j11111 = jM6622getTransparent0d7_KjU;
                    CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier15, f14, viewModel, j11111, str12, stateCollectAsState12, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f2 = f14;
                    keyboardOptions2 = keyboardOptions3;
                    modifier3 = modifier15;
                    int i216 = i21;
                    function2 = function3;
                    textStyle2 = textStyle4;
                    j5 = j11111;
                    i20 = i216;
                    j4 = j6;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    textStyle2 = textStyle;
                    modifier3 = modifier2;
                    f2 = fM9424constructorimpl;
                    i20 = i8;
                    j4 = j3;
                    keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                    j5 = j2;
                    function2 = function1;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            i8 = i;
            i10 = i3 & 16;
            if (i10 != 0) {
                if ((i2 & 24576) == 0) {
                    j3 = j;
                    if (composerStartRestartGroup.changed(j3)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i4 |= i11;
                }
                if ((196608 & i2) == 0) {
                    if ((i3 & 32) == 0) {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                        if (composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default)) {
                        }
                        i4 |= i24;
                    } else {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                    }
                    i4 |= i24;
                } else {
                    keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                }
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(textStyle)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 128;
                if (i14 != 0) {
                    i16 = i4 | 12582912;
                } else {
                    i15 = i4;
                    if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(j2)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i16 = i15 | i17;
                    } else {
                        i16 = i15;
                    }
                }
                i18 = i3 & 256;
                if (i18 != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i19 = 67108864;
                        } else {
                            i19 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i16 |= i19;
                    }
                    if ((i16 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j11112 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j11112;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        } else {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j11113 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j11113;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                        }
                        final State stateCollectAsState13 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                        display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState13).getDisplay();
                        if (display.length() == 0) {
                            display = "";
                        }
                        final String str13 = display;
                        final float f15 = fM9424constructorimpl;
                        composer2 = composerStartRestartGroup;
                        final Modifier modifier16 = modifier2;
                        final long j11114 = jM6622getTransparent0d7_KjU;
                        CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier16, f15, viewModel, j11114, str13, stateCollectAsState13, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f2 = f15;
                        keyboardOptions2 = keyboardOptions3;
                        modifier3 = modifier16;
                        int i217 = i21;
                        function2 = function3;
                        textStyle2 = textStyle4;
                        j5 = j11114;
                        i20 = i217;
                        j4 = j6;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        textStyle2 = textStyle;
                        modifier3 = modifier2;
                        f2 = fM9424constructorimpl;
                        i20 = i8;
                        j4 = j3;
                        keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                        j5 = j2;
                        function2 = function1;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i16 |= 100663296;
                if ((i16 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j11115 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j11115;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j11116 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j11116;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                    }
                    final State stateCollectAsState14 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState14).getDisplay();
                    if (display.length() == 0) {
                        display = "";
                    }
                    final String str14 = display;
                    final float f16 = fM9424constructorimpl;
                    composer2 = composerStartRestartGroup;
                    final Modifier modifier17 = modifier2;
                    final long j11117 = jM6622getTransparent0d7_KjU;
                    CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier17, f16, viewModel, j11117, str14, stateCollectAsState14, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f2 = f16;
                    keyboardOptions2 = keyboardOptions3;
                    modifier3 = modifier17;
                    int i218 = i21;
                    function2 = function3;
                    textStyle2 = textStyle4;
                    j5 = j11117;
                    i20 = i218;
                    j4 = j6;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    textStyle2 = textStyle;
                    modifier3 = modifier2;
                    f2 = fM9424constructorimpl;
                    i20 = i8;
                    j4 = j3;
                    keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                    j5 = j2;
                    function2 = function1;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            j3 = j;
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                    if (composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default)) {
                    }
                    i4 |= i24;
                } else {
                    keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                }
                i4 |= i24;
            } else {
                keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
            }
            i12 = i3 & 64;
            if (i12 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(textStyle)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
            i14 = i3 & 128;
            if (i14 != 0) {
                i16 = i4 | 12582912;
            } else {
                i15 = i4;
                if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(j2)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i16 = i15 | i17;
                } else {
                    i16 = i15;
                }
            }
            i18 = i3 & 256;
            if (i18 != 0) {
                if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i19 = 67108864;
                    } else {
                        i19 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i16 |= i19;
                }
                if ((i16 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j11118 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j11118;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j11119 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j11119;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                    }
                    final State stateCollectAsState15 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState15).getDisplay();
                    if (display.length() == 0) {
                        display = "";
                    }
                    final String str15 = display;
                    final float f17 = fM9424constructorimpl;
                    composer2 = composerStartRestartGroup;
                    final Modifier modifier18 = modifier2;
                    final long j111110 = jM6622getTransparent0d7_KjU;
                    CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier18, f17, viewModel, j111110, str15, stateCollectAsState15, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f2 = f17;
                    keyboardOptions2 = keyboardOptions3;
                    modifier3 = modifier18;
                    int i219 = i21;
                    function2 = function3;
                    textStyle2 = textStyle4;
                    j5 = j111110;
                    i20 = i219;
                    j4 = j6;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    textStyle2 = textStyle;
                    modifier3 = modifier2;
                    f2 = fM9424constructorimpl;
                    i20 = i8;
                    j4 = j3;
                    keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                    j5 = j2;
                    function2 = function1;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i16 |= 100663296;
            if ((i16 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i5 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                    }
                    if (i7 != 0) {
                        i8 = 5;
                    }
                    if (i10 != 0) {
                        sp = TextUnitKt.getSp(11);
                    } else {
                        sp = j3;
                    }
                    if ((i3 & 32) != 0) {
                        i16 &= -458753;
                        keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                    }
                    if (i12 != 0) {
                        textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                    } else {
                        textStyle3 = textStyle;
                    }
                    if (i14 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j2;
                    }
                    long j111111 = sp;
                    keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                    j6 = j111111;
                    if (i18 != 0) {
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                        function3 = null;
                    } else {
                        function3 = function1;
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                    }
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i5 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                    }
                    if (i7 != 0) {
                        i8 = 5;
                    }
                    if (i10 != 0) {
                        sp = TextUnitKt.getSp(11);
                    } else {
                        sp = j3;
                    }
                    if ((i3 & 32) != 0) {
                        i16 &= -458753;
                        keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                    }
                    if (i12 != 0) {
                        textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                    } else {
                        textStyle3 = textStyle;
                    }
                    if (i14 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j2;
                    }
                    long j111112 = sp;
                    keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                    j6 = j111112;
                    if (i18 != 0) {
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                        function3 = null;
                    } else {
                        function3 = function1;
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                }
                final State stateCollectAsState16 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState16).getDisplay();
                if (display.length() == 0) {
                    display = "";
                }
                final String str16 = display;
                final float f18 = fM9424constructorimpl;
                composer2 = composerStartRestartGroup;
                final Modifier modifier19 = modifier2;
                final long j111113 = jM6622getTransparent0d7_KjU;
                CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier19, f18, viewModel, j111113, str16, stateCollectAsState16, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f2 = f18;
                keyboardOptions2 = keyboardOptions3;
                modifier3 = modifier19;
                int i2110 = i21;
                function2 = function3;
                textStyle2 = textStyle4;
                j5 = j111113;
                i20 = i2110;
                j4 = j6;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                textStyle2 = textStyle;
                modifier3 = modifier2;
                f2 = fM9424constructorimpl;
                i20 = i8;
                j4 = j3;
                keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                j5 = j2;
                function2 = function1;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 48;
        modifier2 = modifier;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                fM9424constructorimpl = f;
                if (composerStartRestartGroup.changed(fM9424constructorimpl)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i3 & 8;
            if (i7 != 0) {
                if ((i2 & 3072) == 0) {
                    i8 = i;
                    if (composerStartRestartGroup.changed(i8)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i4 |= i9;
                }
                i10 = i3 & 16;
                if (i10 != 0) {
                    if ((i2 & 24576) == 0) {
                        j3 = j;
                        if (composerStartRestartGroup.changed(j3)) {
                            i11 = 16384;
                        } else {
                            i11 = 8192;
                        }
                        i4 |= i11;
                    }
                    if ((196608 & i2) == 0) {
                        if ((i3 & 32) == 0) {
                            keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                            if (composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default)) {
                            }
                            i4 |= i24;
                        } else {
                            keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                        }
                        i4 |= i24;
                    } else {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                    }
                    i12 = i3 & 64;
                    if (i12 != 0) {
                        i4 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(textStyle)) {
                            i13 = 1048576;
                        } else {
                            i13 = 524288;
                        }
                        i4 |= i13;
                    }
                    i14 = i3 & 128;
                    if (i14 != 0) {
                        i16 = i4 | 12582912;
                    } else {
                        i15 = i4;
                        if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(j2)) {
                                i17 = 8388608;
                            } else {
                                i17 = 4194304;
                            }
                            i16 = i15 | i17;
                        } else {
                            i16 = i15;
                        }
                    }
                    i18 = i3 & 256;
                    if (i18 != 0) {
                        if ((i2 & 100663296) == 0) {
                            if (composerStartRestartGroup.changedInstance(function1)) {
                                i19 = 67108864;
                            } else {
                                i19 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i16 |= i19;
                        }
                        if ((i16 & 38347923) != 38347922) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            if ((i2 & 1) != 0) {
                                if (i23 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i5 != 0) {
                                    fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                                }
                                if (i7 != 0) {
                                    i8 = 5;
                                }
                                if (i10 != 0) {
                                    sp = TextUnitKt.getSp(11);
                                } else {
                                    sp = j3;
                                }
                                if ((i3 & 32) != 0) {
                                    i16 &= -458753;
                                    keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                                }
                                if (i12 != 0) {
                                    textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                                } else {
                                    textStyle3 = textStyle;
                                }
                                if (i14 != 0) {
                                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                                } else {
                                    jM6622getTransparent0d7_KjU = j2;
                                }
                                long j111114 = sp;
                                keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                                j6 = j111114;
                                if (i18 != 0) {
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                }
                            } else {
                                if (i23 != 0) {
                                    modifier2 = Modifier.INSTANCE;
                                }
                                if (i5 != 0) {
                                    fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                                }
                                if (i7 != 0) {
                                    i8 = 5;
                                }
                                if (i10 != 0) {
                                    sp = TextUnitKt.getSp(11);
                                } else {
                                    sp = j3;
                                }
                                if ((i3 & 32) != 0) {
                                    i16 &= -458753;
                                    keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                                }
                                if (i12 != 0) {
                                    textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                                } else {
                                    textStyle3 = textStyle;
                                }
                                if (i14 != 0) {
                                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                                } else {
                                    jM6622getTransparent0d7_KjU = j2;
                                }
                                long j111115 = sp;
                                keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                                j6 = j111115;
                                if (i18 != 0) {
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                    function3 = null;
                                } else {
                                    function3 = function1;
                                    i21 = i8;
                                    i22 = i16;
                                    textStyle4 = textStyle3;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                            }
                            final State stateCollectAsState17 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                            display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState17).getDisplay();
                            if (display.length() == 0) {
                                display = "";
                            }
                            final String str17 = display;
                            final float f19 = fM9424constructorimpl;
                            composer2 = composerStartRestartGroup;
                            final Modifier modifier110 = modifier2;
                            final long j111116 = jM6622getTransparent0d7_KjU;
                            CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier110, f19, viewModel, j111116, str17, stateCollectAsState17, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            f2 = f19;
                            keyboardOptions2 = keyboardOptions3;
                            modifier3 = modifier110;
                            int i2111 = i21;
                            function2 = function3;
                            textStyle2 = textStyle4;
                            j5 = j111116;
                            i20 = i2111;
                            j4 = j6;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            textStyle2 = textStyle;
                            modifier3 = modifier2;
                            f2 = fM9424constructorimpl;
                            i20 = i8;
                            j4 = j3;
                            keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                            j5 = j2;
                            function2 = function1;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i16 |= 100663296;
                    if ((i16 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j111117 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j111117;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        } else {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j111118 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j111118;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                        }
                        final State stateCollectAsState18 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                        display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState18).getDisplay();
                        if (display.length() == 0) {
                            display = "";
                        }
                        final String str18 = display;
                        final float f110 = fM9424constructorimpl;
                        composer2 = composerStartRestartGroup;
                        final Modifier modifier111 = modifier2;
                        final long j111119 = jM6622getTransparent0d7_KjU;
                        CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier111, f110, viewModel, j111119, str18, stateCollectAsState18, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f2 = f110;
                        keyboardOptions2 = keyboardOptions3;
                        modifier3 = modifier111;
                        int i2112 = i21;
                        function2 = function3;
                        textStyle2 = textStyle4;
                        j5 = j111119;
                        i20 = i2112;
                        j4 = j6;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        textStyle2 = textStyle;
                        modifier3 = modifier2;
                        f2 = fM9424constructorimpl;
                        i20 = i8;
                        j4 = j3;
                        keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                        j5 = j2;
                        function2 = function1;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 24576;
                j3 = j;
                if ((196608 & i2) == 0) {
                    if ((i3 & 32) == 0) {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                        if (composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default)) {
                        }
                        i4 |= i24;
                    } else {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                    }
                    i4 |= i24;
                } else {
                    keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                }
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(textStyle)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 128;
                if (i14 != 0) {
                    i16 = i4 | 12582912;
                } else {
                    i15 = i4;
                    if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(j2)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i16 = i15 | i17;
                    } else {
                        i16 = i15;
                    }
                }
                i18 = i3 & 256;
                if (i18 != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i19 = 67108864;
                        } else {
                            i19 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i16 |= i19;
                    }
                    if ((i16 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j1111110 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j1111110;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        } else {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j1111111 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j1111111;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                        }
                        final State stateCollectAsState19 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                        display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState19).getDisplay();
                        if (display.length() == 0) {
                            display = "";
                        }
                        final String str19 = display;
                        final float f111 = fM9424constructorimpl;
                        composer2 = composerStartRestartGroup;
                        final Modifier modifier112 = modifier2;
                        final long j1111112 = jM6622getTransparent0d7_KjU;
                        CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier112, f111, viewModel, j1111112, str19, stateCollectAsState19, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f2 = f111;
                        keyboardOptions2 = keyboardOptions3;
                        modifier3 = modifier112;
                        int i2113 = i21;
                        function2 = function3;
                        textStyle2 = textStyle4;
                        j5 = j1111112;
                        i20 = i2113;
                        j4 = j6;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        textStyle2 = textStyle;
                        modifier3 = modifier2;
                        f2 = fM9424constructorimpl;
                        i20 = i8;
                        j4 = j3;
                        keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                        j5 = j2;
                        function2 = function1;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i16 |= 100663296;
                if ((i16 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j1111113 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j1111113;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j1111114 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j1111114;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                    }
                    final State stateCollectAsState110 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState110).getDisplay();
                    if (display.length() == 0) {
                        display = "";
                    }
                    final String str110 = display;
                    final float f112 = fM9424constructorimpl;
                    composer2 = composerStartRestartGroup;
                    final Modifier modifier113 = modifier2;
                    final long j1111115 = jM6622getTransparent0d7_KjU;
                    CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier113, f112, viewModel, j1111115, str110, stateCollectAsState110, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f2 = f112;
                    keyboardOptions2 = keyboardOptions3;
                    modifier3 = modifier113;
                    int i2114 = i21;
                    function2 = function3;
                    textStyle2 = textStyle4;
                    j5 = j1111115;
                    i20 = i2114;
                    j4 = j6;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    textStyle2 = textStyle;
                    modifier3 = modifier2;
                    f2 = fM9424constructorimpl;
                    i20 = i8;
                    j4 = j3;
                    keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                    j5 = j2;
                    function2 = function1;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            i8 = i;
            i10 = i3 & 16;
            if (i10 != 0) {
                if ((i2 & 24576) == 0) {
                    j3 = j;
                    if (composerStartRestartGroup.changed(j3)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i4 |= i11;
                }
                if ((196608 & i2) == 0) {
                    if ((i3 & 32) == 0) {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                        if (composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default)) {
                        }
                        i4 |= i24;
                    } else {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                    }
                    i4 |= i24;
                } else {
                    keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                }
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(textStyle)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 128;
                if (i14 != 0) {
                    i16 = i4 | 12582912;
                } else {
                    i15 = i4;
                    if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(j2)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i16 = i15 | i17;
                    } else {
                        i16 = i15;
                    }
                }
                i18 = i3 & 256;
                if (i18 != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i19 = 67108864;
                        } else {
                            i19 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i16 |= i19;
                    }
                    if ((i16 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j1111116 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j1111116;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        } else {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j1111117 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j1111117;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                        }
                        final State stateCollectAsState111 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                        display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState111).getDisplay();
                        if (display.length() == 0) {
                            display = "";
                        }
                        final String str111 = display;
                        final float f113 = fM9424constructorimpl;
                        composer2 = composerStartRestartGroup;
                        final Modifier modifier114 = modifier2;
                        final long j1111118 = jM6622getTransparent0d7_KjU;
                        CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier114, f113, viewModel, j1111118, str111, stateCollectAsState111, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f2 = f113;
                        keyboardOptions2 = keyboardOptions3;
                        modifier3 = modifier114;
                        int i2115 = i21;
                        function2 = function3;
                        textStyle2 = textStyle4;
                        j5 = j1111118;
                        i20 = i2115;
                        j4 = j6;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        textStyle2 = textStyle;
                        modifier3 = modifier2;
                        f2 = fM9424constructorimpl;
                        i20 = i8;
                        j4 = j3;
                        keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                        j5 = j2;
                        function2 = function1;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i16 |= 100663296;
                if ((i16 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j1111119 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j1111119;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j11111110 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j11111110;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                    }
                    final State stateCollectAsState112 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState112).getDisplay();
                    if (display.length() == 0) {
                        display = "";
                    }
                    final String str112 = display;
                    final float f114 = fM9424constructorimpl;
                    composer2 = composerStartRestartGroup;
                    final Modifier modifier115 = modifier2;
                    final long j11111111 = jM6622getTransparent0d7_KjU;
                    CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier115, f114, viewModel, j11111111, str112, stateCollectAsState112, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f2 = f114;
                    keyboardOptions2 = keyboardOptions3;
                    modifier3 = modifier115;
                    int i2116 = i21;
                    function2 = function3;
                    textStyle2 = textStyle4;
                    j5 = j11111111;
                    i20 = i2116;
                    j4 = j6;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    textStyle2 = textStyle;
                    modifier3 = modifier2;
                    f2 = fM9424constructorimpl;
                    i20 = i8;
                    j4 = j3;
                    keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                    j5 = j2;
                    function2 = function1;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            j3 = j;
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                    if (composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default)) {
                    }
                    i4 |= i24;
                } else {
                    keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                }
                i4 |= i24;
            } else {
                keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
            }
            i12 = i3 & 64;
            if (i12 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(textStyle)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
            i14 = i3 & 128;
            if (i14 != 0) {
                i16 = i4 | 12582912;
            } else {
                i15 = i4;
                if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(j2)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i16 = i15 | i17;
                } else {
                    i16 = i15;
                }
            }
            i18 = i3 & 256;
            if (i18 != 0) {
                if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i19 = 67108864;
                    } else {
                        i19 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i16 |= i19;
                }
                if ((i16 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j11111112 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j11111112;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j11111113 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j11111113;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                    }
                    final State stateCollectAsState113 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState113).getDisplay();
                    if (display.length() == 0) {
                        display = "";
                    }
                    final String str113 = display;
                    final float f115 = fM9424constructorimpl;
                    composer2 = composerStartRestartGroup;
                    final Modifier modifier116 = modifier2;
                    final long j11111114 = jM6622getTransparent0d7_KjU;
                    CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier116, f115, viewModel, j11111114, str113, stateCollectAsState113, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f2 = f115;
                    keyboardOptions2 = keyboardOptions3;
                    modifier3 = modifier116;
                    int i2117 = i21;
                    function2 = function3;
                    textStyle2 = textStyle4;
                    j5 = j11111114;
                    i20 = i2117;
                    j4 = j6;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    textStyle2 = textStyle;
                    modifier3 = modifier2;
                    f2 = fM9424constructorimpl;
                    i20 = i8;
                    j4 = j3;
                    keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                    j5 = j2;
                    function2 = function1;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i16 |= 100663296;
            if ((i16 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i5 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                    }
                    if (i7 != 0) {
                        i8 = 5;
                    }
                    if (i10 != 0) {
                        sp = TextUnitKt.getSp(11);
                    } else {
                        sp = j3;
                    }
                    if ((i3 & 32) != 0) {
                        i16 &= -458753;
                        keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                    }
                    if (i12 != 0) {
                        textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                    } else {
                        textStyle3 = textStyle;
                    }
                    if (i14 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j2;
                    }
                    long j11111115 = sp;
                    keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                    j6 = j11111115;
                    if (i18 != 0) {
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                        function3 = null;
                    } else {
                        function3 = function1;
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                    }
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i5 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                    }
                    if (i7 != 0) {
                        i8 = 5;
                    }
                    if (i10 != 0) {
                        sp = TextUnitKt.getSp(11);
                    } else {
                        sp = j3;
                    }
                    if ((i3 & 32) != 0) {
                        i16 &= -458753;
                        keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                    }
                    if (i12 != 0) {
                        textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                    } else {
                        textStyle3 = textStyle;
                    }
                    if (i14 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j2;
                    }
                    long j11111116 = sp;
                    keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                    j6 = j11111116;
                    if (i18 != 0) {
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                        function3 = null;
                    } else {
                        function3 = function1;
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                }
                final State stateCollectAsState114 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState114).getDisplay();
                if (display.length() == 0) {
                    display = "";
                }
                final String str114 = display;
                final float f116 = fM9424constructorimpl;
                composer2 = composerStartRestartGroup;
                final Modifier modifier117 = modifier2;
                final long j11111117 = jM6622getTransparent0d7_KjU;
                CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier117, f116, viewModel, j11111117, str114, stateCollectAsState114, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f2 = f116;
                keyboardOptions2 = keyboardOptions3;
                modifier3 = modifier117;
                int i2118 = i21;
                function2 = function3;
                textStyle2 = textStyle4;
                j5 = j11111117;
                i20 = i2118;
                j4 = j6;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                textStyle2 = textStyle;
                modifier3 = modifier2;
                f2 = fM9424constructorimpl;
                i20 = i8;
                j4 = j3;
                keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                j5 = j2;
                function2 = function1;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        fM9424constructorimpl = f;
        i7 = i3 & 8;
        if (i7 != 0) {
            if ((i2 & 3072) == 0) {
                i8 = i;
                if (composerStartRestartGroup.changed(i8)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i4 |= i9;
            }
            i10 = i3 & 16;
            if (i10 != 0) {
                if ((i2 & 24576) == 0) {
                    j3 = j;
                    if (composerStartRestartGroup.changed(j3)) {
                        i11 = 16384;
                    } else {
                        i11 = 8192;
                    }
                    i4 |= i11;
                }
                if ((196608 & i2) == 0) {
                    if ((i3 & 32) == 0) {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                        if (composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default)) {
                        }
                        i4 |= i24;
                    } else {
                        keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                    }
                    i4 |= i24;
                } else {
                    keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                }
                i12 = i3 & 64;
                if (i12 != 0) {
                    i4 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(textStyle)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 128;
                if (i14 != 0) {
                    i16 = i4 | 12582912;
                } else {
                    i15 = i4;
                    if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(j2)) {
                            i17 = 8388608;
                        } else {
                            i17 = 4194304;
                        }
                        i16 = i15 | i17;
                    } else {
                        i16 = i15;
                    }
                }
                i18 = i3 & 256;
                if (i18 != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(function1)) {
                            i19 = 67108864;
                        } else {
                            i19 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i16 |= i19;
                    }
                    if ((i16 & 38347923) != 38347922) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        if ((i2 & 1) != 0) {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j11111118 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j11111118;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        } else {
                            if (i23 != 0) {
                                modifier2 = Modifier.INSTANCE;
                            }
                            if (i5 != 0) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                            }
                            if (i7 != 0) {
                                i8 = 5;
                            }
                            if (i10 != 0) {
                                sp = TextUnitKt.getSp(11);
                            } else {
                                sp = j3;
                            }
                            if ((i3 & 32) != 0) {
                                i16 &= -458753;
                                keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                            }
                            if (i12 != 0) {
                                textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                            } else {
                                textStyle3 = textStyle;
                            }
                            if (i14 != 0) {
                                jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                            } else {
                                jM6622getTransparent0d7_KjU = j2;
                            }
                            long j11111119 = sp;
                            keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                            j6 = j11111119;
                            if (i18 != 0) {
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                                function3 = null;
                            } else {
                                function3 = function1;
                                i21 = i8;
                                i22 = i16;
                                textStyle4 = textStyle3;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                        }
                        final State stateCollectAsState115 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                        display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState115).getDisplay();
                        if (display.length() == 0) {
                            display = "";
                        }
                        final String str115 = display;
                        final float f117 = fM9424constructorimpl;
                        composer2 = composerStartRestartGroup;
                        final Modifier modifier118 = modifier2;
                        final long j111111110 = jM6622getTransparent0d7_KjU;
                        CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier118, f117, viewModel, j111111110, str115, stateCollectAsState115, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f2 = f117;
                        keyboardOptions2 = keyboardOptions3;
                        modifier3 = modifier118;
                        int i2119 = i21;
                        function2 = function3;
                        textStyle2 = textStyle4;
                        j5 = j111111110;
                        i20 = i2119;
                        j4 = j6;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        textStyle2 = textStyle;
                        modifier3 = modifier2;
                        f2 = fM9424constructorimpl;
                        i20 = i8;
                        j4 = j3;
                        keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                        j5 = j2;
                        function2 = function1;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i16 |= 100663296;
                if ((i16 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j111111111 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j111111111;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j111111112 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j111111112;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                    }
                    final State stateCollectAsState116 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState116).getDisplay();
                    if (display.length() == 0) {
                        display = "";
                    }
                    final String str116 = display;
                    final float f118 = fM9424constructorimpl;
                    composer2 = composerStartRestartGroup;
                    final Modifier modifier119 = modifier2;
                    final long j111111113 = jM6622getTransparent0d7_KjU;
                    CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier119, f118, viewModel, j111111113, str116, stateCollectAsState116, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f2 = f118;
                    keyboardOptions2 = keyboardOptions3;
                    modifier3 = modifier119;
                    int i21110 = i21;
                    function2 = function3;
                    textStyle2 = textStyle4;
                    j5 = j111111113;
                    i20 = i21110;
                    j4 = j6;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    textStyle2 = textStyle;
                    modifier3 = modifier2;
                    f2 = fM9424constructorimpl;
                    i20 = i8;
                    j4 = j3;
                    keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                    j5 = j2;
                    function2 = function1;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            j3 = j;
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                    if (composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default)) {
                    }
                    i4 |= i24;
                } else {
                    keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                }
                i4 |= i24;
            } else {
                keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
            }
            i12 = i3 & 64;
            if (i12 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(textStyle)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
            i14 = i3 & 128;
            if (i14 != 0) {
                i16 = i4 | 12582912;
            } else {
                i15 = i4;
                if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(j2)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i16 = i15 | i17;
                } else {
                    i16 = i15;
                }
            }
            i18 = i3 & 256;
            if (i18 != 0) {
                if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i19 = 67108864;
                    } else {
                        i19 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i16 |= i19;
                }
                if ((i16 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j111111114 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j111111114;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j111111115 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j111111115;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                    }
                    final State stateCollectAsState117 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState117).getDisplay();
                    if (display.length() == 0) {
                        display = "";
                    }
                    final String str117 = display;
                    final float f119 = fM9424constructorimpl;
                    composer2 = composerStartRestartGroup;
                    final Modifier modifier1110 = modifier2;
                    final long j111111116 = jM6622getTransparent0d7_KjU;
                    CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier1110, f119, viewModel, j111111116, str117, stateCollectAsState117, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f2 = f119;
                    keyboardOptions2 = keyboardOptions3;
                    modifier3 = modifier1110;
                    int i21111 = i21;
                    function2 = function3;
                    textStyle2 = textStyle4;
                    j5 = j111111116;
                    i20 = i21111;
                    j4 = j6;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    textStyle2 = textStyle;
                    modifier3 = modifier2;
                    f2 = fM9424constructorimpl;
                    i20 = i8;
                    j4 = j3;
                    keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                    j5 = j2;
                    function2 = function1;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i16 |= 100663296;
            if ((i16 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i5 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                    }
                    if (i7 != 0) {
                        i8 = 5;
                    }
                    if (i10 != 0) {
                        sp = TextUnitKt.getSp(11);
                    } else {
                        sp = j3;
                    }
                    if ((i3 & 32) != 0) {
                        i16 &= -458753;
                        keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                    }
                    if (i12 != 0) {
                        textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                    } else {
                        textStyle3 = textStyle;
                    }
                    if (i14 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j2;
                    }
                    long j111111117 = sp;
                    keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                    j6 = j111111117;
                    if (i18 != 0) {
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                        function3 = null;
                    } else {
                        function3 = function1;
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                    }
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i5 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                    }
                    if (i7 != 0) {
                        i8 = 5;
                    }
                    if (i10 != 0) {
                        sp = TextUnitKt.getSp(11);
                    } else {
                        sp = j3;
                    }
                    if ((i3 & 32) != 0) {
                        i16 &= -458753;
                        keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                    }
                    if (i12 != 0) {
                        textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                    } else {
                        textStyle3 = textStyle;
                    }
                    if (i14 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j2;
                    }
                    long j111111118 = sp;
                    keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                    j6 = j111111118;
                    if (i18 != 0) {
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                        function3 = null;
                    } else {
                        function3 = function1;
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                }
                final State stateCollectAsState118 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState118).getDisplay();
                if (display.length() == 0) {
                    display = "";
                }
                final String str118 = display;
                final float f1110 = fM9424constructorimpl;
                composer2 = composerStartRestartGroup;
                final Modifier modifier1111 = modifier2;
                final long j111111119 = jM6622getTransparent0d7_KjU;
                CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier1111, f1110, viewModel, j111111119, str118, stateCollectAsState118, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f2 = f1110;
                keyboardOptions2 = keyboardOptions3;
                modifier3 = modifier1111;
                int i21112 = i21;
                function2 = function3;
                textStyle2 = textStyle4;
                j5 = j111111119;
                i20 = i21112;
                j4 = j6;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                textStyle2 = textStyle;
                modifier3 = modifier2;
                f2 = fM9424constructorimpl;
                i20 = i8;
                j4 = j3;
                keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                j5 = j2;
                function2 = function1;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        i8 = i;
        i10 = i3 & 16;
        if (i10 != 0) {
            if ((i2 & 24576) == 0) {
                j3 = j;
                if (composerStartRestartGroup.changed(j3)) {
                    i11 = 16384;
                } else {
                    i11 = 8192;
                }
                i4 |= i11;
            }
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                    if (composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default)) {
                    }
                    i4 |= i24;
                } else {
                    keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                }
                i4 |= i24;
            } else {
                keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
            }
            i12 = i3 & 64;
            if (i12 != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changed(textStyle)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
            i14 = i3 & 128;
            if (i14 != 0) {
                i16 = i4 | 12582912;
            } else {
                i15 = i4;
                if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(j2)) {
                        i17 = 8388608;
                    } else {
                        i17 = 4194304;
                    }
                    i16 = i15 | i17;
                } else {
                    i16 = i15;
                }
            }
            i18 = i3 & 256;
            if (i18 != 0) {
                if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function1)) {
                        i19 = 67108864;
                    } else {
                        i19 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i16 |= i19;
                }
                if ((i16 & 38347923) != 38347922) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    if ((i2 & 1) != 0) {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j1111111110 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j1111111110;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    } else {
                        if (i23 != 0) {
                            modifier2 = Modifier.INSTANCE;
                        }
                        if (i5 != 0) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                        }
                        if (i7 != 0) {
                            i8 = 5;
                        }
                        if (i10 != 0) {
                            sp = TextUnitKt.getSp(11);
                        } else {
                            sp = j3;
                        }
                        if ((i3 & 32) != 0) {
                            i16 &= -458753;
                            keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                        }
                        if (i12 != 0) {
                            textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                        } else {
                            textStyle3 = textStyle;
                        }
                        if (i14 != 0) {
                            jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                        } else {
                            jM6622getTransparent0d7_KjU = j2;
                        }
                        long j1111111111 = sp;
                        keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                        j6 = j1111111111;
                        if (i18 != 0) {
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                            function3 = null;
                        } else {
                            function3 = function1;
                            i21 = i8;
                            i22 = i16;
                            textStyle4 = textStyle3;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                    }
                    final State stateCollectAsState119 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                    display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState119).getDisplay();
                    if (display.length() == 0) {
                        display = "";
                    }
                    final String str119 = display;
                    final float f1111 = fM9424constructorimpl;
                    composer2 = composerStartRestartGroup;
                    final Modifier modifier1112 = modifier2;
                    final long j1111111112 = jM6622getTransparent0d7_KjU;
                    CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier1112, f1111, viewModel, j1111111112, str119, stateCollectAsState119, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f2 = f1111;
                    keyboardOptions2 = keyboardOptions3;
                    modifier3 = modifier1112;
                    int i21113 = i21;
                    function2 = function3;
                    textStyle2 = textStyle4;
                    j5 = j1111111112;
                    i20 = i21113;
                    j4 = j6;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    textStyle2 = textStyle;
                    modifier3 = modifier2;
                    f2 = fM9424constructorimpl;
                    i20 = i8;
                    j4 = j3;
                    keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                    j5 = j2;
                    function2 = function1;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i16 |= 100663296;
            if ((i16 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i5 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                    }
                    if (i7 != 0) {
                        i8 = 5;
                    }
                    if (i10 != 0) {
                        sp = TextUnitKt.getSp(11);
                    } else {
                        sp = j3;
                    }
                    if ((i3 & 32) != 0) {
                        i16 &= -458753;
                        keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                    }
                    if (i12 != 0) {
                        textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                    } else {
                        textStyle3 = textStyle;
                    }
                    if (i14 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j2;
                    }
                    long j1111111113 = sp;
                    keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                    j6 = j1111111113;
                    if (i18 != 0) {
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                        function3 = null;
                    } else {
                        function3 = function1;
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                    }
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i5 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                    }
                    if (i7 != 0) {
                        i8 = 5;
                    }
                    if (i10 != 0) {
                        sp = TextUnitKt.getSp(11);
                    } else {
                        sp = j3;
                    }
                    if ((i3 & 32) != 0) {
                        i16 &= -458753;
                        keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                    }
                    if (i12 != 0) {
                        textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                    } else {
                        textStyle3 = textStyle;
                    }
                    if (i14 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j2;
                    }
                    long j1111111114 = sp;
                    keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                    j6 = j1111111114;
                    if (i18 != 0) {
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                        function3 = null;
                    } else {
                        function3 = function1;
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                }
                final State stateCollectAsState1110 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState1110).getDisplay();
                if (display.length() == 0) {
                    display = "";
                }
                final String str1110 = display;
                final float f1112 = fM9424constructorimpl;
                composer2 = composerStartRestartGroup;
                final Modifier modifier1113 = modifier2;
                final long j1111111115 = jM6622getTransparent0d7_KjU;
                CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier1113, f1112, viewModel, j1111111115, str1110, stateCollectAsState1110, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f2 = f1112;
                keyboardOptions2 = keyboardOptions3;
                modifier3 = modifier1113;
                int i21114 = i21;
                function2 = function3;
                textStyle2 = textStyle4;
                j5 = j1111111115;
                i20 = i21114;
                j4 = j6;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                textStyle2 = textStyle;
                modifier3 = modifier2;
                f2 = fM9424constructorimpl;
                i20 = i8;
                j4 = j3;
                keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                j5 = j2;
                function2 = function1;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        j3 = j;
        if ((196608 & i2) == 0) {
            if ((i3 & 32) == 0) {
                keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
                if (composerStartRestartGroup.changed(keyboardOptionsM2431copyINvB4aQ$default)) {
                }
                i4 |= i24;
            } else {
                keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
            }
            i4 |= i24;
        } else {
            keyboardOptionsM2431copyINvB4aQ$default = keyboardOptions;
        }
        i12 = i3 & 64;
        if (i12 != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (composerStartRestartGroup.changed(textStyle)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i4 |= i13;
        }
        i14 = i3 & 128;
        if (i14 != 0) {
            i16 = i4 | 12582912;
        } else {
            i15 = i4;
            if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(j2)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i16 = i15 | i17;
            } else {
                i16 = i15;
            }
        }
        i18 = i3 & 256;
        if (i18 != 0) {
            if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function1)) {
                    i19 = 67108864;
                } else {
                    i19 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i16 |= i19;
            }
            if ((i16 & 38347923) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
                composerStartRestartGroup.startDefaults();
                if ((i2 & 1) != 0) {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i5 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                    }
                    if (i7 != 0) {
                        i8 = 5;
                    }
                    if (i10 != 0) {
                        sp = TextUnitKt.getSp(11);
                    } else {
                        sp = j3;
                    }
                    if ((i3 & 32) != 0) {
                        i16 &= -458753;
                        keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                    }
                    if (i12 != 0) {
                        textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                    } else {
                        textStyle3 = textStyle;
                    }
                    if (i14 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j2;
                    }
                    long j1111111116 = sp;
                    keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                    j6 = j1111111116;
                    if (i18 != 0) {
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                        function3 = null;
                    } else {
                        function3 = function1;
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                    }
                } else {
                    if (i23 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i5 != 0) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                    }
                    if (i7 != 0) {
                        i8 = 5;
                    }
                    if (i10 != 0) {
                        sp = TextUnitKt.getSp(11);
                    } else {
                        sp = j3;
                    }
                    if ((i3 & 32) != 0) {
                        i16 &= -458753;
                        keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                    }
                    if (i12 != 0) {
                        textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                    } else {
                        textStyle3 = textStyle;
                    }
                    if (i14 != 0) {
                        jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                    } else {
                        jM6622getTransparent0d7_KjU = j2;
                    }
                    long j1111111117 = sp;
                    keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                    j6 = j1111111117;
                    if (i18 != 0) {
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                        function3 = null;
                    } else {
                        function3 = function1;
                        i21 = i8;
                        i22 = i16;
                        textStyle4 = textStyle3;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
                }
                final State stateCollectAsState1111 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
                display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState1111).getDisplay();
                if (display.length() == 0) {
                    display = "";
                }
                final String str1111 = display;
                final float f1113 = fM9424constructorimpl;
                composer2 = composerStartRestartGroup;
                final Modifier modifier1114 = modifier2;
                final long j1111111118 = jM6622getTransparent0d7_KjU;
                CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier1114, f1113, viewModel, j1111111118, str1111, stateCollectAsState1111, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f2 = f1113;
                keyboardOptions2 = keyboardOptions3;
                modifier3 = modifier1114;
                int i21115 = i21;
                function2 = function3;
                textStyle2 = textStyle4;
                j5 = j1111111118;
                i20 = i21115;
                j4 = j6;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                textStyle2 = textStyle;
                modifier3 = modifier2;
                f2 = fM9424constructorimpl;
                i20 = i8;
                j4 = j3;
                keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
                j5 = j2;
                function2 = function1;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i16 |= 100663296;
        if ((i16 & 38347923) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i16 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i2 & 1) != 0) {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i5 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                }
                if (i7 != 0) {
                    i8 = 5;
                }
                if (i10 != 0) {
                    sp = TextUnitKt.getSp(11);
                } else {
                    sp = j3;
                }
                if ((i3 & 32) != 0) {
                    i16 &= -458753;
                    keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                }
                if (i12 != 0) {
                    textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                } else {
                    textStyle3 = textStyle;
                }
                if (i14 != 0) {
                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                } else {
                    jM6622getTransparent0d7_KjU = j2;
                }
                long j1111111119 = sp;
                keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                j6 = j1111111119;
                if (i18 != 0) {
                    i21 = i8;
                    i22 = i16;
                    textStyle4 = textStyle3;
                    function3 = null;
                } else {
                    function3 = function1;
                    i21 = i8;
                    i22 = i16;
                    textStyle4 = textStyle3;
                }
            } else {
                if (i23 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if (i5 != 0) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(120.0f);
                }
                if (i7 != 0) {
                    i8 = 5;
                }
                if (i10 != 0) {
                    sp = TextUnitKt.getSp(11);
                } else {
                    sp = j3;
                }
                if ((i3 & 32) != 0) {
                    i16 &= -458753;
                    keyboardOptionsM2431copyINvB4aQ$default = KeyboardOptions.m2431copyINvB4aQ$default(KeyboardOptions.INSTANCE.getDefault(), 0, (Boolean) null, KeyboardType.INSTANCE.m9084getEmailPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (Object) null);
                }
                if (i12 != 0) {
                    textStyle3 = new TextStyle(0L, TextUnitKt.getSp(15), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, 0L, (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16777213, (DefaultConstructorMarker) null);
                } else {
                    textStyle3 = textStyle;
                }
                if (i14 != 0) {
                    jM6622getTransparent0d7_KjU = Color.INSTANCE.m6622getTransparent0d7_KjU();
                } else {
                    jM6622getTransparent0d7_KjU = j2;
                }
                long j11111111110 = sp;
                keyboardOptions3 = keyboardOptionsM2431copyINvB4aQ$default;
                j6 = j11111111110;
                if (i18 != 0) {
                    i21 = i8;
                    i22 = i16;
                    textStyle4 = textStyle3;
                    function3 = null;
                } else {
                    function3 = function1;
                    i21 = i8;
                    i22 = i16;
                    textStyle4 = textStyle3;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-510701062, i22, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:53)");
            }
            final State stateCollectAsState1112 = SnapshotStateKt.collectAsState(viewModel.getModel(), null, composerStartRestartGroup, 0, 1);
            display = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(stateCollectAsState1112).getDisplay();
            if (display.length() == 0) {
                display = "";
            }
            final String str1112 = display;
            final float f1114 = fM9424constructorimpl;
            composer2 = composerStartRestartGroup;
            final Modifier modifier1115 = modifier2;
            final long j11111111111 = jM6622getTransparent0d7_KjU;
            CompositionLocalKt.CompositionLocalProvider(TextSelectionColorsKt.getLocalTextSelectionColors().provides(new TextSelectionColors(ColorKt.getPrimaryBlue(), ColorKt.getPrimaryBlue(), null)), ComposableLambdaKt.rememberComposableLambda(632768186, true, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2(modifier1115, f1114, viewModel, j11111111111, str1112, stateCollectAsState1112, function3, textStyle4, keyboardOptions3, i21, j6, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54), composer2, ProvidedValue.$stable | 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f2 = f1114;
            keyboardOptions2 = keyboardOptions3;
            modifier3 = modifier1115;
            int i21116 = i21;
            function2 = function3;
            textStyle2 = textStyle4;
            j5 = j11111111111;
            i20 = i21116;
            j4 = j6;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            textStyle2 = textStyle;
            modifier3 = modifier2;
            f2 = fM9424constructorimpl;
            i20 = i8;
            j4 = j3;
            keyboardOptions2 = keyboardOptionsM2431copyINvB4aQ$default;
            j5 = j2;
            function2 = function1;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$3(viewModel, modifier3, f2, i20, j4, keyboardOptions2, textStyle2, j5, function2, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v17 */
    static final Unit FormFieldNotesTextFieldView_E_SYzSA$lambda$2(Modifier modifier, float f, final FormFieldPropertyViewModel formFieldPropertyViewModel, long j, String str, final State state, final Function1 function1, TextStyle textStyle, KeyboardOptions keyboardOptions, int i, long j2, Composer composer, int i2) {
        Object obj;
        ?? r1;
        String str2;
        float f2;
        String message;
        long warningOrange;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C62@2900L3188:FormFieldNotesTextFieldView.kt#4no5a7");
        if (composer2.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(632768186, i2, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView.<anonymous> (FormFieldNotesTextFieldView.kt:62)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(modifier, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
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
            Updater.m5697setimpl(composerM5689constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5697setimpl(composerM5689constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m5693initimpl(composerM5689constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m5695reconcileimpl(composerM5689constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m5697setimpl(composerM5689constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -61267582, "C82@3751L42,105@4777L573,75@3433L172,85@3919L496,73@3344L2020:FormFieldNotesTextFieldView.kt#4no5a7");
            String label = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(state).getLabel();
            if (label == null || label.length() <= 0) {
                label = null;
            }
            if (label == null) {
                composer2.startReplaceGroup(-61310488);
                composer2.endReplaceGroup();
                obj = null;
                r1 = 1;
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                f2 = 0.0f;
            } else {
                composer2.startReplaceGroup(-61310487);
                ComposerKt.sourceInformation(composer2, "*64@3023L293");
                obj = null;
                r1 = 1;
                str2 = "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp";
                f2 = 0.0f;
                TextKt.m3238Text4IGK_g(label, PaddingKt.m2048paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m9424constructorimpl(6.0f), 7, null), FormFieldNotesTextFieldView_E_SYzSA$lambda$0(state).getHasRequiredFieldError() ? Color.INSTANCE.m6621getRed0d7_KjU() : ColorKt.getMidGrey(), TextUnitKt.getSp(11), (FontStyle) null, FontWeight.INSTANCE.getBold(), (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 199728, 0, 131024);
                composer2 = composer;
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            }
            Modifier modifierM2076height3ABfNKs = SizeKt.m2076height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f2, r1, obj), f);
            ComposerKt.sourceInformationMarkerStart(composer2, -1387427366, "CC(remember):FormFieldNotesTextFieldView.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance(formFieldPropertyViewModel);
            Object objRememberedValue = composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2$0$2$0(formFieldPropertyViewModel, (FocusState) obj2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierOnFocusChanged = FocusChangedModifierKt.onFocusChanged(modifierM2076height3ABfNKs, (Function1) objRememberedValue);
            boolean zIsEnabled = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(state).isEnabled();
            boolean zIsReadOnly = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(state).isReadOnly();
            RoundedCornerShape roundedCornerShapeM2352RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m2352RoundedCornerShape0680j_4(Dp.m9424constructorimpl(2.0f));
            float fM9424constructorimpl = Dp.m9424constructorimpl(8.0f);
            float fM9424constructorimpl2 = Dp.m9424constructorimpl(8.0f);
            boolean hasRequiredFieldError = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(state).getHasRequiredFieldError();
            TextFieldColors textFieldColorsM3221outlinedTextFieldColorsdx8h9Zs = TextFieldDefaults.INSTANCE.m3221outlinedTextFieldColorsdx8h9Zs(0L, ColorKt.getLightText(), (!FormFieldNotesTextFieldView_E_SYzSA$lambda$0(state).isEnabled() || FormFieldNotesTextFieldView_E_SYzSA$lambda$0(state).isReadOnly()) ? Color.INSTANCE.m6622getTransparent0d7_KjU() : j, ColorKt.getPrimaryBlue(), ColorKt.getRed(), ColorKt.getPrimaryBlue(), Color.m6586copywmQWz5c$default(ColorsKt.getCheckmarkGrey(), FormFieldNotesTextFieldView_E_SYzSA$lambda$0(state).isEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null), 0L, ColorKt.getRed(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composer, 100887600, 0, 48, 2096769);
            ComposerKt.sourceInformationMarkerStart(composer, -1387437412, "CC(remember):FormFieldNotesTextFieldView.kt#9igjgp");
            boolean zChanged = composer.changed(state) | composer.changed(function1);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2$0$3$0(function1, state, (String) obj2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            CCCCommentsTextFieldKt.m10649CCCCommentsTextFieldNkOUn2c(str, (Function1) objRememberedValue2, modifierOnFocusChanged, zIsEnabled, zIsReadOnly, textStyle, null, ComposableLambdaKt.rememberComposableLambda(1579695098, r1, new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return FormFieldNotesTextFieldViewKt.FormFieldNotesTextFieldView_E_SYzSA$lambda$2$0$4(state, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), null, null, hasRequiredFieldError, null, keyboardOptions, null, false, i, 0, fM9424constructorimpl2, fM9424constructorimpl, null, roundedCornerShapeM2352RoundedCornerShape0680j_4, textFieldColorsM3221outlinedTextFieldColorsdx8h9Zs, composer, 12582912, 113246208, 0, 617280);
            FormFieldValidationError validationError = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(state).getValidationError();
            if (validationError == null || (message = validationError.getMessage()) == null || message.length() <= 0) {
                message = null;
            }
            if (message == null) {
                composer.startReplaceGroup(-58880460);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-58880459);
                ComposerKt.sourceInformation(composer, "*119@5463L600");
                Modifier modifierM2003offsetVpY3zN4 = OffsetKt.m2003offsetVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f2, r1, null), Dp.m9424constructorimpl(f2), Dp.m9424constructorimpl(f + Dp.m9424constructorimpl(4.0f)));
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)81@3355L27,84@3521L416:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM2003offsetVpY3zN4);
                Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, str2);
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
                Updater.m5697setimpl(composerM5689constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5697setimpl(composerM5689constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m5693initimpl(composerM5689constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m5695reconcileimpl(composerM5689constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m5697setimpl(composerM5689constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1177285492, "C124@5649L396:FormFieldNotesTextFieldView.kt#4no5a7");
                if (FormFieldNotesTextFieldView_E_SYzSA$lambda$0(state).getHasRequiredFieldError()) {
                    warningOrange = ColorKt.getRed();
                } else {
                    warningOrange = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(state).getHasWarning() ? ColorsKt.getWarningOrange() : ColorKt.getSecondaryText();
                }
                TextKt.m3238Text4IGK_g(message, (Modifier) null, warningOrange, j2, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, TextOverflow.INSTANCE.m9335getEllipsisgIe3tQ8(), false, 1, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 0, 3120, 120818);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                Unit unit3 = Unit.INSTANCE;
                composer.endReplaceGroup();
                Unit unit4 = Unit.INSTANCE;
            }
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
    public static final Unit FormFieldNotesTextFieldView_E_SYzSA$lambda$2$0$3$0(Function1 function1, State state, String newText) {
        String strTake;
        Intrinsics.checkNotNullParameter(newText, "newText");
        Integer maxLength = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(state).getMaxLength();
        if (maxLength != null && (strTake = StringsKt.take(newText, maxLength.intValue())) != null) {
            newText = strTake;
        }
        if (function1 != null) {
            function1.invoke(newText);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldNotesTextFieldView_E_SYzSA$lambda$2$0$2$0(FormFieldPropertyViewModel formFieldPropertyViewModel, FocusState it) {
        Intrinsics.checkNotNullParameter(it, "it");
        formFieldPropertyViewModel.onFocusChanged(it.isFocused());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FormFieldNotesTextFieldView_E_SYzSA$lambda$2$0$4(State state, Composer composer, int i) {
        long jM6586copywmQWz5c$default;
        ComposerKt.sourceInformation(composer, "C:FormFieldNotesTextFieldView.kt#4no5a7");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1579695098, i, -1, "com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldView.<anonymous>.<anonymous>.<anonymous> (FormFieldNotesTextFieldView.kt:86)");
            }
            String placeholder = FormFieldNotesTextFieldView_E_SYzSA$lambda$0(state).getPlaceholder();
            if (placeholder != null) {
                composer.startReplaceGroup(740059350);
                ComposerKt.sourceInformation(composer, "*87@3993L382");
                long sp = TextUnitKt.getSp(15);
                if (FormFieldNotesTextFieldView_E_SYzSA$lambda$0(state).isFocused()) {
                    jM6586copywmQWz5c$default = ColorKt.getPrimaryBlue();
                } else {
                    jM6586copywmQWz5c$default = Color.m6586copywmQWz5c$default(ColorKt.getLightGrey(), FormFieldNotesTextFieldView_E_SYzSA$lambda$0(state).isEnabled() ? 1.0f : 0.5f, 0.0f, 0.0f, 0.0f, 14, null);
                }
                TextKt.m3238Text4IGK_g(placeholder, (Modifier) null, jM6586copywmQWz5c$default, sp, (FontStyle) null, (FontWeight) null, (FontFamily) null, 0L, (TextDecoration) null, (TextAlign) null, 0L, 0, false, 0, 0, (Function1<? super TextLayoutResult, Unit>) null, (TextStyle) null, composer, 3072, 0, 131058);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(740059349);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void PreviewFormFieldNotesTextFieldView(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-1320145391);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PreviewFormFieldNotesTextFieldView)160@6622L43:FormFieldNotesTextFieldView.kt#4no5a7");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1320145391, i, -1, "com.cccis.cccone.app.ui.compose.component.form.PreviewFormFieldNotesTextFieldView (FormFieldNotesTextFieldView.kt:142)");
            }
            m10735FormFieldNotesTextFieldViewESYzSA(new FormFieldPropertyViewModel(new FormFieldProperty("notes", "Comments", (Object) "", "", "Comments", false, (Integer) 1000, (Object) null, (Object) null, true, false, false, true, (FormFieldValidationError) null, (LocalDateTime) null, true, (String) null, 90496, (DefaultConstructorMarker) null), null, 2, null), null, 0.0f, 0, 0L, null, null, 0L, null, composerStartRestartGroup, 0, TypedValues.PositionType.TYPE_POSITION_TYPE);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.cccis.cccone.app.ui.compose.component.form.FormFieldNotesTextFieldViewKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FormFieldNotesTextFieldViewKt.PreviewFormFieldNotesTextFieldView$lambda$0(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final FormFieldProperty<String> FormFieldNotesTextFieldView_E_SYzSA$lambda$0(State<FormFieldProperty<String>> state) {
        return state.getValue();
    }
}
