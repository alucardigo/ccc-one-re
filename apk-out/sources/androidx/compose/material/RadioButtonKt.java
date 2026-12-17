package androidx.compose.material;

import androidx.compose.animation.core.AnimateAsStateKt;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.selection.SelectableKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: RadioButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aO\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007¢\u0006\u0002\u0010\r\"\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T¢\u0006\u0002\n\u0000\"\u0010\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012\"\u0010\u0010\u0013\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012\"\u0010\u0010\u0014\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012\"\u0010\u0010\u0015\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012\"\u0010\u0010\u0016\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012\"\u0010\u0010\u0017\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0012¨\u0006\u0018"}, d2 = {"RadioButton", "", "selected", "", "onClick", "Lkotlin/Function0;", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "colors", "Landroidx/compose/material/RadioButtonColors;", "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/material/RadioButtonColors;Landroidx/compose/runtime/Composer;II)V", "RadioAnimationDuration", "", "RadioButtonRippleRadius", "Landroidx/compose/ui/unit/Dp;", "F", "RadioButtonPadding", "RadioButtonSize", "RadioRadius", "RadioButtonDotSize", "RadioStrokeWidth", "material"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RadioButtonKt {
    private static final int RadioAnimationDuration = 100;
    private static final float RadioButtonDotSize;
    private static final float RadioButtonSize;
    private static final float RadioRadius;
    private static final float RadioStrokeWidth;
    private static final float RadioButtonRippleRadius = Dp.m9424constructorimpl(24.0f);
    private static final float RadioButtonPadding = Dp.m9424constructorimpl(2.0f);

    static final Unit RadioButton$lambda$1(boolean z, Function0 function0, Modifier modifier, boolean z2, MutableInteractionSource mutableInteractionSource, RadioButtonColors radioButtonColors, int i, int i2, Composer composer, int i3) {
        RadioButton(z, function0, modifier, z2, mutableInteractionSource, radioButtonColors, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:102:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:105:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:107:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:110:0x020b  */
    /* JADX WARN: Code duplicated, block: B:112:0x0211  */
    /* JADX WARN: Code duplicated, block: B:115:0x021f  */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX WARN: Code duplicated, block: B:36:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:56:0x009a  */
    /* JADX WARN: Code duplicated, block: B:57:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:88:0x0100  */
    /* JADX WARN: Code duplicated, block: B:89:0x0120  */
    /* JADX WARN: Code duplicated, block: B:92:0x0132  */
    /* JADX WARN: Code duplicated, block: B:94:0x013d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0147  */
    /* JADX WARN: Code duplicated, block: B:98:0x0172  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a0  */
    public static final void RadioButton(final boolean z, final Function0<Unit> function0, Modifier modifier, boolean z2, MutableInteractionSource mutableInteractionSource, RadioButtonColors radioButtonColors, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        boolean z3;
        int i5;
        int i6;
        MutableInteractionSource mutableInteractionSource2;
        int i7;
        RadioButtonColors radioButtonColorsM3127colorsRGew2ao;
        boolean z4;
        final Modifier modifier3;
        final boolean z5;
        final MutableInteractionSource mutableInteractionSource3;
        final RadioButtonColors radioButtonColors2;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Easing easing;
        Modifier.Companion companion;
        boolean z6;
        MutableInteractionSource mutableInteractionSource4;
        MutableInteractionSource mutableInteractionSource5;
        int i8;
        float fM9424constructorimpl;
        final State<Dp> stateM1352animateDpAsStateAjpBEmI;
        final State<Color> stateRadioColor;
        Modifier.Companion companionM2314selectableO2vRcR0;
        Modifier.Companion companionMinimumInteractiveComponentSize;
        boolean zChanged;
        Object objRememberedValue;
        Composer composerStartRestartGroup = composer.startRestartGroup(1314435585);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RadioButton)N(selected,onClick,modifier,enabled,interactionSource,colors)82@3703L177,86@3909L29,113@4796L386,100@4389L793:RadioButton.kt#jmzs0o");
        char c = 2;
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    z3 = z2;
                    if (composerStartRestartGroup.changed(z3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        mutableInteractionSource2 = mutableInteractionSource;
                        if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    if ((196608 & i) == 0) {
                        if ((i2 & 32) == 0) {
                            radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                            int i10 = composerStartRestartGroup.changed(radioButtonColorsM3127colorsRGew2ao) ? 131072 : 65536;
                            i3 |= i10;
                        } else {
                            radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                        }
                        i3 |= i10;
                    } else {
                        radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                    }
                    if ((74899 & i3) != 74898) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (composerStartRestartGroup.shouldExecute(z4, i3 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "79@3661L8");
                        easing = null;
                        if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                            if (i9 != 0) {
                                companion = Modifier.INSTANCE;
                            } else {
                                companion = modifier2;
                            }
                            if (i4 != 0) {
                                z6 = true;
                            } else {
                                z6 = z3;
                            }
                            if (i6 != 0) {
                                mutableInteractionSource4 = null;
                            } else {
                                mutableInteractionSource4 = mutableInteractionSource2;
                            }
                            if ((i2 & 32) != 0) {
                                composerStartRestartGroup = composerStartRestartGroup;
                                easing = null;
                                c = 2;
                                z5 = z6;
                                mutableInteractionSource5 = mutableInteractionSource4;
                                i8 = i3 & (-458753);
                                radioButtonColorsM3127colorsRGew2ao = RadioButtonDefaults.INSTANCE.m3127colorsRGew2ao(0L, 0L, 0L, composerStartRestartGroup, 3072, 7);
                            } else {
                                z5 = z6;
                                mutableInteractionSource5 = mutableInteractionSource4;
                                i8 = i3;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1314435585, i8, -1, "androidx.compose.material.RadioButton (RadioButton.kt:80)");
                            }
                            if (z) {
                                fM9424constructorimpl = Dp.m9424constructorimpl(RadioButtonDotSize / 2.0f);
                            } else {
                                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                            }
                            stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl, AnimationSpecKt.tween$default(100, 0, easing, 6, easing), null, null, composerStartRestartGroup, 48, 12);
                            int i11 = i8 >> 9;
                            stateRadioColor = radioButtonColorsM3127colorsRGew2ao.radioColor(z5, z, composerStartRestartGroup, ((i8 << 3) & 112) | (i11 & 14) | (i11 & 896));
                            if (function0 != null) {
                                companionM2314selectableO2vRcR0 = SelectableKt.m2314selectableO2vRcR0(Modifier.INSTANCE, z, mutableInteractionSource5, RippleKt.m3132rippleH2RKhps$default(false, RadioButtonRippleRadius, 0L, 4, null), z5, Role.m8610boximpl(Role.INSTANCE.m8622getRadioButtono7Vup1c()), function0);
                            } else {
                                companionM2314selectableO2vRcR0 = Modifier.INSTANCE;
                            }
                            if (function0 != null) {
                                companionMinimumInteractiveComponentSize = InteractiveComponentSizeKt.minimumInteractiveComponentSize(Modifier.INSTANCE);
                            } else {
                                companionMinimumInteractiveComponentSize = Modifier.INSTANCE;
                            }
                            Modifier modifierM2082requiredSize3ABfNKs = SizeKt.m2082requiredSize3ABfNKs(PaddingKt.m2044padding3ABfNKs(SizeKt.wrapContentSize$default(companion.then(companionMinimumInteractiveComponentSize).then(companionM2314selectableO2vRcR0), Alignment.INSTANCE.getCenter(), r0, c, easing), RadioButtonPadding), RadioButtonSize);
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 452256579, "CC(remember):RadioButton.kt#9igjgp");
                            zChanged = composerStartRestartGroup.changed(stateRadioColor) | composerStartRestartGroup.changed(stateM1352animateDpAsStateAjpBEmI);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                                    }
                                };
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            CanvasKt.Canvas(modifierM2082requiredSize3ABfNKs, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            mutableInteractionSource3 = mutableInteractionSource5;
                            modifier3 = companion;
                        } else {
                            composerStartRestartGroup.skipToGroupEnd();
                            if ((i2 & 32) != 0) {
                                i3 &= -458753;
                            }
                            companion = modifier2;
                            z5 = z3;
                            mutableInteractionSource5 = mutableInteractionSource2;
                            i8 = i3;
                        }
                        radioButtonColorsM3127colorsRGew2ao = radioButtonColorsM3127colorsRGew2ao;
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1314435585, i8, -1, "androidx.compose.material.RadioButton (RadioButton.kt:80)");
                        }
                        if (z) {
                            fM9424constructorimpl = Dp.m9424constructorimpl(RadioButtonDotSize / 2.0f);
                        } else {
                            fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                        }
                        stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl, AnimationSpecKt.tween$default(100, 0, easing, 6, easing), null, null, composerStartRestartGroup, 48, 12);
                        int i12 = i8 >> 9;
                        stateRadioColor = radioButtonColorsM3127colorsRGew2ao.radioColor(z5, z, composerStartRestartGroup, ((i8 << 3) & 112) | (i12 & 14) | (i12 & 896));
                        if (function0 != null) {
                            companionM2314selectableO2vRcR0 = SelectableKt.m2314selectableO2vRcR0(Modifier.INSTANCE, z, mutableInteractionSource5, RippleKt.m3132rippleH2RKhps$default(false, RadioButtonRippleRadius, 0L, 4, null), z5, Role.m8610boximpl(Role.INSTANCE.m8622getRadioButtono7Vup1c()), function0);
                        } else {
                            companionM2314selectableO2vRcR0 = Modifier.INSTANCE;
                        }
                        if (function0 != null) {
                            companionMinimumInteractiveComponentSize = InteractiveComponentSizeKt.minimumInteractiveComponentSize(Modifier.INSTANCE);
                        } else {
                            companionMinimumInteractiveComponentSize = Modifier.INSTANCE;
                        }
                        Modifier modifierM2082requiredSize3ABfNKs2 = SizeKt.m2082requiredSize3ABfNKs(PaddingKt.m2044padding3ABfNKs(SizeKt.wrapContentSize$default(companion.then(companionMinimumInteractiveComponentSize).then(companionM2314selectableO2vRcR0), Alignment.INSTANCE.getCenter(), r0, c, easing), RadioButtonPadding), RadioButtonSize);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 452256579, "CC(remember):RadioButton.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(stateRadioColor) | composerStartRestartGroup.changed(stateM1352animateDpAsStateAjpBEmI);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged) {
                            objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        CanvasKt.Canvas(modifierM2082requiredSize3ABfNKs2, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        mutableInteractionSource3 = mutableInteractionSource5;
                        modifier3 = companion;
                    } else {
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.skipToGroupEnd();
                        modifier3 = modifier2;
                        z5 = z3;
                        mutableInteractionSource3 = mutableInteractionSource2;
                    }
                    radioButtonColors2 = radioButtonColorsM3127colorsRGew2ao;
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RadioButtonKt.RadioButton$lambda$1(z, function0, modifier3, z5, mutableInteractionSource3, radioButtonColors2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i3 |= 24576;
                mutableInteractionSource2 = mutableInteractionSource;
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                        if (composerStartRestartGroup.changed(radioButtonColorsM3127colorsRGew2ao)) {
                        }
                        i3 |= i10;
                    } else {
                        radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                    }
                    i3 |= i10;
                } else {
                    radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                }
                if ((74899 & i3) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z4, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "79@3661L8");
                    easing = null;
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 32) != 0) {
                            composerStartRestartGroup = composerStartRestartGroup;
                            easing = null;
                            c = 2;
                            z5 = z6;
                            mutableInteractionSource5 = mutableInteractionSource4;
                            i8 = i3 & (-458753);
                            radioButtonColorsM3127colorsRGew2ao = RadioButtonDefaults.INSTANCE.m3127colorsRGew2ao(0L, 0L, 0L, composerStartRestartGroup, 3072, 7);
                        } else {
                            z5 = z6;
                            mutableInteractionSource5 = mutableInteractionSource4;
                            i8 = i3;
                            radioButtonColorsM3127colorsRGew2ao = radioButtonColorsM3127colorsRGew2ao;
                        }
                    } else {
                        if (i9 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 32) != 0) {
                            composerStartRestartGroup = composerStartRestartGroup;
                            easing = null;
                            c = 2;
                            z5 = z6;
                            mutableInteractionSource5 = mutableInteractionSource4;
                            i8 = i3 & (-458753);
                            radioButtonColorsM3127colorsRGew2ao = RadioButtonDefaults.INSTANCE.m3127colorsRGew2ao(0L, 0L, 0L, composerStartRestartGroup, 3072, 7);
                        } else {
                            z5 = z6;
                            mutableInteractionSource5 = mutableInteractionSource4;
                            i8 = i3;
                            radioButtonColorsM3127colorsRGew2ao = radioButtonColorsM3127colorsRGew2ao;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1314435585, i8, -1, "androidx.compose.material.RadioButton (RadioButton.kt:80)");
                    }
                    if (z) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(RadioButtonDotSize / 2.0f);
                    } else {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    }
                    stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl, AnimationSpecKt.tween$default(100, 0, easing, 6, easing), null, null, composerStartRestartGroup, 48, 12);
                    int i13 = i8 >> 9;
                    stateRadioColor = radioButtonColorsM3127colorsRGew2ao.radioColor(z5, z, composerStartRestartGroup, ((i8 << 3) & 112) | (i13 & 14) | (i13 & 896));
                    if (function0 != null) {
                        companionM2314selectableO2vRcR0 = SelectableKt.m2314selectableO2vRcR0(Modifier.INSTANCE, z, mutableInteractionSource5, RippleKt.m3132rippleH2RKhps$default(false, RadioButtonRippleRadius, 0L, 4, null), z5, Role.m8610boximpl(Role.INSTANCE.m8622getRadioButtono7Vup1c()), function0);
                    } else {
                        companionM2314selectableO2vRcR0 = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        companionMinimumInteractiveComponentSize = InteractiveComponentSizeKt.minimumInteractiveComponentSize(Modifier.INSTANCE);
                    } else {
                        companionMinimumInteractiveComponentSize = Modifier.INSTANCE;
                    }
                    Modifier modifierM2082requiredSize3ABfNKs3 = SizeKt.m2082requiredSize3ABfNKs(PaddingKt.m2044padding3ABfNKs(SizeKt.wrapContentSize$default(companion.then(companionMinimumInteractiveComponentSize).then(companionM2314selectableO2vRcR0), Alignment.INSTANCE.getCenter(), r0, c, easing), RadioButtonPadding), RadioButtonSize);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 452256579, "CC(remember):RadioButton.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRadioColor) | composerStartRestartGroup.changed(stateM1352animateDpAsStateAjpBEmI);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CanvasKt.Canvas(modifierM2082requiredSize3ABfNKs3, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    mutableInteractionSource3 = mutableInteractionSource5;
                    modifier3 = companion;
                } else {
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z5 = z3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                radioButtonColors2 = radioButtonColorsM3127colorsRGew2ao;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RadioButtonKt.RadioButton$lambda$1(z, function0, modifier3, z5, mutableInteractionSource3, radioButtonColors2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 3072;
            z3 = z2;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                        if (composerStartRestartGroup.changed(radioButtonColorsM3127colorsRGew2ao)) {
                        }
                        i3 |= i10;
                    } else {
                        radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                    }
                    i3 |= i10;
                } else {
                    radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                }
                if ((74899 & i3) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z4, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "79@3661L8");
                    easing = null;
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 32) != 0) {
                            composerStartRestartGroup = composerStartRestartGroup;
                            easing = null;
                            c = 2;
                            z5 = z6;
                            mutableInteractionSource5 = mutableInteractionSource4;
                            i8 = i3 & (-458753);
                            radioButtonColorsM3127colorsRGew2ao = RadioButtonDefaults.INSTANCE.m3127colorsRGew2ao(0L, 0L, 0L, composerStartRestartGroup, 3072, 7);
                        } else {
                            z5 = z6;
                            mutableInteractionSource5 = mutableInteractionSource4;
                            i8 = i3;
                            radioButtonColorsM3127colorsRGew2ao = radioButtonColorsM3127colorsRGew2ao;
                        }
                    } else {
                        if (i9 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 32) != 0) {
                            composerStartRestartGroup = composerStartRestartGroup;
                            easing = null;
                            c = 2;
                            z5 = z6;
                            mutableInteractionSource5 = mutableInteractionSource4;
                            i8 = i3 & (-458753);
                            radioButtonColorsM3127colorsRGew2ao = RadioButtonDefaults.INSTANCE.m3127colorsRGew2ao(0L, 0L, 0L, composerStartRestartGroup, 3072, 7);
                        } else {
                            z5 = z6;
                            mutableInteractionSource5 = mutableInteractionSource4;
                            i8 = i3;
                            radioButtonColorsM3127colorsRGew2ao = radioButtonColorsM3127colorsRGew2ao;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1314435585, i8, -1, "androidx.compose.material.RadioButton (RadioButton.kt:80)");
                    }
                    if (z) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(RadioButtonDotSize / 2.0f);
                    } else {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    }
                    stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl, AnimationSpecKt.tween$default(100, 0, easing, 6, easing), null, null, composerStartRestartGroup, 48, 12);
                    int i14 = i8 >> 9;
                    stateRadioColor = radioButtonColorsM3127colorsRGew2ao.radioColor(z5, z, composerStartRestartGroup, ((i8 << 3) & 112) | (i14 & 14) | (i14 & 896));
                    if (function0 != null) {
                        companionM2314selectableO2vRcR0 = SelectableKt.m2314selectableO2vRcR0(Modifier.INSTANCE, z, mutableInteractionSource5, RippleKt.m3132rippleH2RKhps$default(false, RadioButtonRippleRadius, 0L, 4, null), z5, Role.m8610boximpl(Role.INSTANCE.m8622getRadioButtono7Vup1c()), function0);
                    } else {
                        companionM2314selectableO2vRcR0 = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        companionMinimumInteractiveComponentSize = InteractiveComponentSizeKt.minimumInteractiveComponentSize(Modifier.INSTANCE);
                    } else {
                        companionMinimumInteractiveComponentSize = Modifier.INSTANCE;
                    }
                    Modifier modifierM2082requiredSize3ABfNKs4 = SizeKt.m2082requiredSize3ABfNKs(PaddingKt.m2044padding3ABfNKs(SizeKt.wrapContentSize$default(companion.then(companionMinimumInteractiveComponentSize).then(companionM2314selectableO2vRcR0), Alignment.INSTANCE.getCenter(), r0, c, easing), RadioButtonPadding), RadioButtonSize);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 452256579, "CC(remember):RadioButton.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRadioColor) | composerStartRestartGroup.changed(stateM1352animateDpAsStateAjpBEmI);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CanvasKt.Canvas(modifierM2082requiredSize3ABfNKs4, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    mutableInteractionSource3 = mutableInteractionSource5;
                    modifier3 = companion;
                } else {
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z5 = z3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                radioButtonColors2 = radioButtonColorsM3127colorsRGew2ao;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RadioButtonKt.RadioButton$lambda$1(z, function0, modifier3, z5, mutableInteractionSource3, radioButtonColors2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                    if (composerStartRestartGroup.changed(radioButtonColorsM3127colorsRGew2ao)) {
                    }
                    i3 |= i10;
                } else {
                    radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                }
                i3 |= i10;
            } else {
                radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
            }
            if ((74899 & i3) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z4, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "79@3661L8");
                easing = null;
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource4 = null;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    if ((i2 & 32) != 0) {
                        composerStartRestartGroup = composerStartRestartGroup;
                        easing = null;
                        c = 2;
                        z5 = z6;
                        mutableInteractionSource5 = mutableInteractionSource4;
                        i8 = i3 & (-458753);
                        radioButtonColorsM3127colorsRGew2ao = RadioButtonDefaults.INSTANCE.m3127colorsRGew2ao(0L, 0L, 0L, composerStartRestartGroup, 3072, 7);
                    } else {
                        z5 = z6;
                        mutableInteractionSource5 = mutableInteractionSource4;
                        i8 = i3;
                        radioButtonColorsM3127colorsRGew2ao = radioButtonColorsM3127colorsRGew2ao;
                    }
                } else {
                    if (i9 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource4 = null;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    if ((i2 & 32) != 0) {
                        composerStartRestartGroup = composerStartRestartGroup;
                        easing = null;
                        c = 2;
                        z5 = z6;
                        mutableInteractionSource5 = mutableInteractionSource4;
                        i8 = i3 & (-458753);
                        radioButtonColorsM3127colorsRGew2ao = RadioButtonDefaults.INSTANCE.m3127colorsRGew2ao(0L, 0L, 0L, composerStartRestartGroup, 3072, 7);
                    } else {
                        z5 = z6;
                        mutableInteractionSource5 = mutableInteractionSource4;
                        i8 = i3;
                        radioButtonColorsM3127colorsRGew2ao = radioButtonColorsM3127colorsRGew2ao;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1314435585, i8, -1, "androidx.compose.material.RadioButton (RadioButton.kt:80)");
                }
                if (z) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(RadioButtonDotSize / 2.0f);
                } else {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                }
                stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl, AnimationSpecKt.tween$default(100, 0, easing, 6, easing), null, null, composerStartRestartGroup, 48, 12);
                int i15 = i8 >> 9;
                stateRadioColor = radioButtonColorsM3127colorsRGew2ao.radioColor(z5, z, composerStartRestartGroup, ((i8 << 3) & 112) | (i15 & 14) | (i15 & 896));
                if (function0 != null) {
                    companionM2314selectableO2vRcR0 = SelectableKt.m2314selectableO2vRcR0(Modifier.INSTANCE, z, mutableInteractionSource5, RippleKt.m3132rippleH2RKhps$default(false, RadioButtonRippleRadius, 0L, 4, null), z5, Role.m8610boximpl(Role.INSTANCE.m8622getRadioButtono7Vup1c()), function0);
                } else {
                    companionM2314selectableO2vRcR0 = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    companionMinimumInteractiveComponentSize = InteractiveComponentSizeKt.minimumInteractiveComponentSize(Modifier.INSTANCE);
                } else {
                    companionMinimumInteractiveComponentSize = Modifier.INSTANCE;
                }
                Modifier modifierM2082requiredSize3ABfNKs5 = SizeKt.m2082requiredSize3ABfNKs(PaddingKt.m2044padding3ABfNKs(SizeKt.wrapContentSize$default(companion.then(companionMinimumInteractiveComponentSize).then(companionM2314selectableO2vRcR0), Alignment.INSTANCE.getCenter(), r0, c, easing), RadioButtonPadding), RadioButtonSize);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 452256579, "CC(remember):RadioButton.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateRadioColor) | composerStartRestartGroup.changed(stateM1352animateDpAsStateAjpBEmI);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CanvasKt.Canvas(modifierM2082requiredSize3ABfNKs5, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                mutableInteractionSource3 = mutableInteractionSource5;
                modifier3 = companion;
            } else {
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                z5 = z3;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            radioButtonColors2 = radioButtonColorsM3127colorsRGew2ao;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RadioButtonKt.RadioButton$lambda$1(z, function0, modifier3, z5, mutableInteractionSource3, radioButtonColors2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                if (composerStartRestartGroup.changed(z3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    mutableInteractionSource2 = mutableInteractionSource;
                    if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                        if (composerStartRestartGroup.changed(radioButtonColorsM3127colorsRGew2ao)) {
                        }
                        i3 |= i10;
                    } else {
                        radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                    }
                    i3 |= i10;
                } else {
                    radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                }
                if ((74899 & i3) != 74898) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z4, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "79@3661L8");
                    easing = null;
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 32) != 0) {
                            composerStartRestartGroup = composerStartRestartGroup;
                            easing = null;
                            c = 2;
                            z5 = z6;
                            mutableInteractionSource5 = mutableInteractionSource4;
                            i8 = i3 & (-458753);
                            radioButtonColorsM3127colorsRGew2ao = RadioButtonDefaults.INSTANCE.m3127colorsRGew2ao(0L, 0L, 0L, composerStartRestartGroup, 3072, 7);
                        } else {
                            z5 = z6;
                            mutableInteractionSource5 = mutableInteractionSource4;
                            i8 = i3;
                            radioButtonColorsM3127colorsRGew2ao = radioButtonColorsM3127colorsRGew2ao;
                        }
                    } else {
                        if (i9 != 0) {
                            companion = Modifier.INSTANCE;
                        } else {
                            companion = modifier2;
                        }
                        if (i4 != 0) {
                            z6 = true;
                        } else {
                            z6 = z3;
                        }
                        if (i6 != 0) {
                            mutableInteractionSource4 = null;
                        } else {
                            mutableInteractionSource4 = mutableInteractionSource2;
                        }
                        if ((i2 & 32) != 0) {
                            composerStartRestartGroup = composerStartRestartGroup;
                            easing = null;
                            c = 2;
                            z5 = z6;
                            mutableInteractionSource5 = mutableInteractionSource4;
                            i8 = i3 & (-458753);
                            radioButtonColorsM3127colorsRGew2ao = RadioButtonDefaults.INSTANCE.m3127colorsRGew2ao(0L, 0L, 0L, composerStartRestartGroup, 3072, 7);
                        } else {
                            z5 = z6;
                            mutableInteractionSource5 = mutableInteractionSource4;
                            i8 = i3;
                            radioButtonColorsM3127colorsRGew2ao = radioButtonColorsM3127colorsRGew2ao;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1314435585, i8, -1, "androidx.compose.material.RadioButton (RadioButton.kt:80)");
                    }
                    if (z) {
                        fM9424constructorimpl = Dp.m9424constructorimpl(RadioButtonDotSize / 2.0f);
                    } else {
                        fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                    }
                    stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl, AnimationSpecKt.tween$default(100, 0, easing, 6, easing), null, null, composerStartRestartGroup, 48, 12);
                    int i16 = i8 >> 9;
                    stateRadioColor = radioButtonColorsM3127colorsRGew2ao.radioColor(z5, z, composerStartRestartGroup, ((i8 << 3) & 112) | (i16 & 14) | (i16 & 896));
                    if (function0 != null) {
                        companionM2314selectableO2vRcR0 = SelectableKt.m2314selectableO2vRcR0(Modifier.INSTANCE, z, mutableInteractionSource5, RippleKt.m3132rippleH2RKhps$default(false, RadioButtonRippleRadius, 0L, 4, null), z5, Role.m8610boximpl(Role.INSTANCE.m8622getRadioButtono7Vup1c()), function0);
                    } else {
                        companionM2314selectableO2vRcR0 = Modifier.INSTANCE;
                    }
                    if (function0 != null) {
                        companionMinimumInteractiveComponentSize = InteractiveComponentSizeKt.minimumInteractiveComponentSize(Modifier.INSTANCE);
                    } else {
                        companionMinimumInteractiveComponentSize = Modifier.INSTANCE;
                    }
                    Modifier modifierM2082requiredSize3ABfNKs6 = SizeKt.m2082requiredSize3ABfNKs(PaddingKt.m2044padding3ABfNKs(SizeKt.wrapContentSize$default(companion.then(companionMinimumInteractiveComponentSize).then(companionM2314selectableO2vRcR0), Alignment.INSTANCE.getCenter(), r0, c, easing), RadioButtonPadding), RadioButtonSize);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 452256579, "CC(remember):RadioButton.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(stateRadioColor) | composerStartRestartGroup.changed(stateM1352animateDpAsStateAjpBEmI);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged) {
                        objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CanvasKt.Canvas(modifierM2082requiredSize3ABfNKs6, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    mutableInteractionSource3 = mutableInteractionSource5;
                    modifier3 = companion;
                } else {
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.skipToGroupEnd();
                    modifier3 = modifier2;
                    z5 = z3;
                    mutableInteractionSource3 = mutableInteractionSource2;
                }
                radioButtonColors2 = radioButtonColorsM3127colorsRGew2ao;
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RadioButtonKt.RadioButton$lambda$1(z, function0, modifier3, z5, mutableInteractionSource3, radioButtonColors2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 24576;
            mutableInteractionSource2 = mutableInteractionSource;
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                    if (composerStartRestartGroup.changed(radioButtonColorsM3127colorsRGew2ao)) {
                    }
                    i3 |= i10;
                } else {
                    radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                }
                i3 |= i10;
            } else {
                radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
            }
            if ((74899 & i3) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z4, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "79@3661L8");
                easing = null;
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource4 = null;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    if ((i2 & 32) != 0) {
                        composerStartRestartGroup = composerStartRestartGroup;
                        easing = null;
                        c = 2;
                        z5 = z6;
                        mutableInteractionSource5 = mutableInteractionSource4;
                        i8 = i3 & (-458753);
                        radioButtonColorsM3127colorsRGew2ao = RadioButtonDefaults.INSTANCE.m3127colorsRGew2ao(0L, 0L, 0L, composerStartRestartGroup, 3072, 7);
                    } else {
                        z5 = z6;
                        mutableInteractionSource5 = mutableInteractionSource4;
                        i8 = i3;
                        radioButtonColorsM3127colorsRGew2ao = radioButtonColorsM3127colorsRGew2ao;
                    }
                } else {
                    if (i9 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource4 = null;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    if ((i2 & 32) != 0) {
                        composerStartRestartGroup = composerStartRestartGroup;
                        easing = null;
                        c = 2;
                        z5 = z6;
                        mutableInteractionSource5 = mutableInteractionSource4;
                        i8 = i3 & (-458753);
                        radioButtonColorsM3127colorsRGew2ao = RadioButtonDefaults.INSTANCE.m3127colorsRGew2ao(0L, 0L, 0L, composerStartRestartGroup, 3072, 7);
                    } else {
                        z5 = z6;
                        mutableInteractionSource5 = mutableInteractionSource4;
                        i8 = i3;
                        radioButtonColorsM3127colorsRGew2ao = radioButtonColorsM3127colorsRGew2ao;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1314435585, i8, -1, "androidx.compose.material.RadioButton (RadioButton.kt:80)");
                }
                if (z) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(RadioButtonDotSize / 2.0f);
                } else {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                }
                stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl, AnimationSpecKt.tween$default(100, 0, easing, 6, easing), null, null, composerStartRestartGroup, 48, 12);
                int i17 = i8 >> 9;
                stateRadioColor = radioButtonColorsM3127colorsRGew2ao.radioColor(z5, z, composerStartRestartGroup, ((i8 << 3) & 112) | (i17 & 14) | (i17 & 896));
                if (function0 != null) {
                    companionM2314selectableO2vRcR0 = SelectableKt.m2314selectableO2vRcR0(Modifier.INSTANCE, z, mutableInteractionSource5, RippleKt.m3132rippleH2RKhps$default(false, RadioButtonRippleRadius, 0L, 4, null), z5, Role.m8610boximpl(Role.INSTANCE.m8622getRadioButtono7Vup1c()), function0);
                } else {
                    companionM2314selectableO2vRcR0 = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    companionMinimumInteractiveComponentSize = InteractiveComponentSizeKt.minimumInteractiveComponentSize(Modifier.INSTANCE);
                } else {
                    companionMinimumInteractiveComponentSize = Modifier.INSTANCE;
                }
                Modifier modifierM2082requiredSize3ABfNKs7 = SizeKt.m2082requiredSize3ABfNKs(PaddingKt.m2044padding3ABfNKs(SizeKt.wrapContentSize$default(companion.then(companionMinimumInteractiveComponentSize).then(companionM2314selectableO2vRcR0), Alignment.INSTANCE.getCenter(), r0, c, easing), RadioButtonPadding), RadioButtonSize);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 452256579, "CC(remember):RadioButton.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateRadioColor) | composerStartRestartGroup.changed(stateM1352animateDpAsStateAjpBEmI);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CanvasKt.Canvas(modifierM2082requiredSize3ABfNKs7, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                mutableInteractionSource3 = mutableInteractionSource5;
                modifier3 = companion;
            } else {
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                z5 = z3;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            radioButtonColors2 = radioButtonColorsM3127colorsRGew2ao;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RadioButtonKt.RadioButton$lambda$1(z, function0, modifier3, z5, mutableInteractionSource3, radioButtonColors2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        z3 = z2;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                mutableInteractionSource2 = mutableInteractionSource;
                if (composerStartRestartGroup.changed(mutableInteractionSource2)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                    if (composerStartRestartGroup.changed(radioButtonColorsM3127colorsRGew2ao)) {
                    }
                    i3 |= i10;
                } else {
                    radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                }
                i3 |= i10;
            } else {
                radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
            }
            if ((74899 & i3) != 74898) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z4, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "79@3661L8");
                easing = null;
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource4 = null;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    if ((i2 & 32) != 0) {
                        composerStartRestartGroup = composerStartRestartGroup;
                        easing = null;
                        c = 2;
                        z5 = z6;
                        mutableInteractionSource5 = mutableInteractionSource4;
                        i8 = i3 & (-458753);
                        radioButtonColorsM3127colorsRGew2ao = RadioButtonDefaults.INSTANCE.m3127colorsRGew2ao(0L, 0L, 0L, composerStartRestartGroup, 3072, 7);
                    } else {
                        z5 = z6;
                        mutableInteractionSource5 = mutableInteractionSource4;
                        i8 = i3;
                        radioButtonColorsM3127colorsRGew2ao = radioButtonColorsM3127colorsRGew2ao;
                    }
                } else {
                    if (i9 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (i4 != 0) {
                        z6 = true;
                    } else {
                        z6 = z3;
                    }
                    if (i6 != 0) {
                        mutableInteractionSource4 = null;
                    } else {
                        mutableInteractionSource4 = mutableInteractionSource2;
                    }
                    if ((i2 & 32) != 0) {
                        composerStartRestartGroup = composerStartRestartGroup;
                        easing = null;
                        c = 2;
                        z5 = z6;
                        mutableInteractionSource5 = mutableInteractionSource4;
                        i8 = i3 & (-458753);
                        radioButtonColorsM3127colorsRGew2ao = RadioButtonDefaults.INSTANCE.m3127colorsRGew2ao(0L, 0L, 0L, composerStartRestartGroup, 3072, 7);
                    } else {
                        z5 = z6;
                        mutableInteractionSource5 = mutableInteractionSource4;
                        i8 = i3;
                        radioButtonColorsM3127colorsRGew2ao = radioButtonColorsM3127colorsRGew2ao;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1314435585, i8, -1, "androidx.compose.material.RadioButton (RadioButton.kt:80)");
                }
                if (z) {
                    fM9424constructorimpl = Dp.m9424constructorimpl(RadioButtonDotSize / 2.0f);
                } else {
                    fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
                }
                stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl, AnimationSpecKt.tween$default(100, 0, easing, 6, easing), null, null, composerStartRestartGroup, 48, 12);
                int i18 = i8 >> 9;
                stateRadioColor = radioButtonColorsM3127colorsRGew2ao.radioColor(z5, z, composerStartRestartGroup, ((i8 << 3) & 112) | (i18 & 14) | (i18 & 896));
                if (function0 != null) {
                    companionM2314selectableO2vRcR0 = SelectableKt.m2314selectableO2vRcR0(Modifier.INSTANCE, z, mutableInteractionSource5, RippleKt.m3132rippleH2RKhps$default(false, RadioButtonRippleRadius, 0L, 4, null), z5, Role.m8610boximpl(Role.INSTANCE.m8622getRadioButtono7Vup1c()), function0);
                } else {
                    companionM2314selectableO2vRcR0 = Modifier.INSTANCE;
                }
                if (function0 != null) {
                    companionMinimumInteractiveComponentSize = InteractiveComponentSizeKt.minimumInteractiveComponentSize(Modifier.INSTANCE);
                } else {
                    companionMinimumInteractiveComponentSize = Modifier.INSTANCE;
                }
                Modifier modifierM2082requiredSize3ABfNKs8 = SizeKt.m2082requiredSize3ABfNKs(PaddingKt.m2044padding3ABfNKs(SizeKt.wrapContentSize$default(companion.then(companionMinimumInteractiveComponentSize).then(companionM2314selectableO2vRcR0), Alignment.INSTANCE.getCenter(), r0, c, easing), RadioButtonPadding), RadioButtonSize);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 452256579, "CC(remember):RadioButton.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateRadioColor) | composerStartRestartGroup.changed(stateM1352animateDpAsStateAjpBEmI);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CanvasKt.Canvas(modifierM2082requiredSize3ABfNKs8, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                mutableInteractionSource3 = mutableInteractionSource5;
                modifier3 = companion;
            } else {
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.skipToGroupEnd();
                modifier3 = modifier2;
                z5 = z3;
                mutableInteractionSource3 = mutableInteractionSource2;
            }
            radioButtonColors2 = radioButtonColorsM3127colorsRGew2ao;
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RadioButtonKt.RadioButton$lambda$1(z, function0, modifier3, z5, mutableInteractionSource3, radioButtonColors2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 24576;
        mutableInteractionSource2 = mutableInteractionSource;
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
                if (composerStartRestartGroup.changed(radioButtonColorsM3127colorsRGew2ao)) {
                }
                i3 |= i10;
            } else {
                radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
            }
            i3 |= i10;
        } else {
            radioButtonColorsM3127colorsRGew2ao = radioButtonColors;
        }
        if ((74899 & i3) != 74898) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z4, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "79@3661L8");
            easing = null;
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i6 != 0) {
                    mutableInteractionSource4 = null;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource2;
                }
                if ((i2 & 32) != 0) {
                    composerStartRestartGroup = composerStartRestartGroup;
                    easing = null;
                    c = 2;
                    z5 = z6;
                    mutableInteractionSource5 = mutableInteractionSource4;
                    i8 = i3 & (-458753);
                    radioButtonColorsM3127colorsRGew2ao = RadioButtonDefaults.INSTANCE.m3127colorsRGew2ao(0L, 0L, 0L, composerStartRestartGroup, 3072, 7);
                } else {
                    z5 = z6;
                    mutableInteractionSource5 = mutableInteractionSource4;
                    i8 = i3;
                    radioButtonColorsM3127colorsRGew2ao = radioButtonColorsM3127colorsRGew2ao;
                }
            } else {
                if (i9 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (i4 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                if (i6 != 0) {
                    mutableInteractionSource4 = null;
                } else {
                    mutableInteractionSource4 = mutableInteractionSource2;
                }
                if ((i2 & 32) != 0) {
                    composerStartRestartGroup = composerStartRestartGroup;
                    easing = null;
                    c = 2;
                    z5 = z6;
                    mutableInteractionSource5 = mutableInteractionSource4;
                    i8 = i3 & (-458753);
                    radioButtonColorsM3127colorsRGew2ao = RadioButtonDefaults.INSTANCE.m3127colorsRGew2ao(0L, 0L, 0L, composerStartRestartGroup, 3072, 7);
                } else {
                    z5 = z6;
                    mutableInteractionSource5 = mutableInteractionSource4;
                    i8 = i3;
                    radioButtonColorsM3127colorsRGew2ao = radioButtonColorsM3127colorsRGew2ao;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1314435585, i8, -1, "androidx.compose.material.RadioButton (RadioButton.kt:80)");
            }
            if (z) {
                fM9424constructorimpl = Dp.m9424constructorimpl(RadioButtonDotSize / 2.0f);
            } else {
                fM9424constructorimpl = Dp.m9424constructorimpl(0.0f);
            }
            stateM1352animateDpAsStateAjpBEmI = AnimateAsStateKt.m1352animateDpAsStateAjpBEmI(fM9424constructorimpl, AnimationSpecKt.tween$default(100, 0, easing, 6, easing), null, null, composerStartRestartGroup, 48, 12);
            int i19 = i8 >> 9;
            stateRadioColor = radioButtonColorsM3127colorsRGew2ao.radioColor(z5, z, composerStartRestartGroup, ((i8 << 3) & 112) | (i19 & 14) | (i19 & 896));
            if (function0 != null) {
                companionM2314selectableO2vRcR0 = SelectableKt.m2314selectableO2vRcR0(Modifier.INSTANCE, z, mutableInteractionSource5, RippleKt.m3132rippleH2RKhps$default(false, RadioButtonRippleRadius, 0L, 4, null), z5, Role.m8610boximpl(Role.INSTANCE.m8622getRadioButtono7Vup1c()), function0);
            } else {
                companionM2314selectableO2vRcR0 = Modifier.INSTANCE;
            }
            if (function0 != null) {
                companionMinimumInteractiveComponentSize = InteractiveComponentSizeKt.minimumInteractiveComponentSize(Modifier.INSTANCE);
            } else {
                companionMinimumInteractiveComponentSize = Modifier.INSTANCE;
            }
            Modifier modifierM2082requiredSize3ABfNKs9 = SizeKt.m2082requiredSize3ABfNKs(PaddingKt.m2044padding3ABfNKs(SizeKt.wrapContentSize$default(companion.then(companionMinimumInteractiveComponentSize).then(companionM2314selectableO2vRcR0), Alignment.INSTANCE.getCenter(), r0, c, easing), RadioButtonPadding), RadioButtonSize);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 452256579, "CC(remember):RadioButton.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(stateRadioColor) | composerStartRestartGroup.changed(stateM1352animateDpAsStateAjpBEmI);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RadioButtonKt.RadioButton$lambda$0$0(stateRadioColor, stateM1352animateDpAsStateAjpBEmI, (DrawScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CanvasKt.Canvas(modifierM2082requiredSize3ABfNKs9, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            mutableInteractionSource3 = mutableInteractionSource5;
            modifier3 = companion;
        } else {
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.skipToGroupEnd();
            modifier3 = modifier2;
            z5 = z3;
            mutableInteractionSource3 = mutableInteractionSource2;
        }
        radioButtonColors2 = radioButtonColorsM3127colorsRGew2ao;
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material.RadioButtonKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RadioButtonKt.RadioButton$lambda$1(z, function0, modifier3, z5, mutableInteractionSource3, radioButtonColors2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadioButton$lambda$0$0(State state, State state2, DrawScope drawScope) {
        float f = drawScope.mo1631toPx0680j_4(RadioStrokeWidth);
        float f2 = f / 2.0f;
        DrawScope.m7142drawCircleVaOC9Bg$default(drawScope, ((Color) state.getValue()).m6597unboximpl(), drawScope.mo1631toPx0680j_4(RadioRadius) - f2, 0L, 0.0f, new Stroke(f, 0.0f, 0, 0, null, 30, null), null, 0, 108, null);
        if (Dp.m9423compareTo0680j_4(((Dp) state2.getValue()).m9438unboximpl(), Dp.m9424constructorimpl(0.0f)) > 0) {
            DrawScope.m7142drawCircleVaOC9Bg$default(drawScope, ((Color) state.getValue()).m6597unboximpl(), drawScope.mo1631toPx0680j_4(((Dp) state2.getValue()).m9438unboximpl()) - f2, 0L, 0.0f, Fill.INSTANCE, null, 0, 108, null);
        }
        return Unit.INSTANCE;
    }

    static {
        float fM9424constructorimpl = Dp.m9424constructorimpl(20.0f);
        RadioButtonSize = fM9424constructorimpl;
        RadioRadius = Dp.m9424constructorimpl(fM9424constructorimpl / 2.0f);
        RadioButtonDotSize = Dp.m9424constructorimpl(12.0f);
        RadioStrokeWidth = Dp.m9424constructorimpl(2.0f);
    }
}
